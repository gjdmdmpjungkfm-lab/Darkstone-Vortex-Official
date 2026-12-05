package com.winlator;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Environment;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.format.Formatter;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.preference.PreferenceManager;

import com.winlator.box64.Box64Preset;
import com.winlator.container.Container;
import com.winlator.container.ContainerManager;
import com.winlator.container.Drive;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Locale;

/**
 * Run a .exe (installer, unpacker, game) straight from phone storage, without the Windows desktop.
 * Landscape two-pane layout: container + places on the left, compact file browser on the right.
 * Uses the engine's own "exec_path" launch mode of XServerDisplayActivity.
 *
 * Installer mode (per container):
 *  - startup selection "Normal": Winlator's Essential/Aggressive selections set the RpcSs service to
 *    DISABLED, which makes old InstallShield setups fail with 1608 / 0x800706BA (RPC server unavailable).
 *  - Box64 preset "Stability": the safest dynarec settings, which avoids hangs in old installers.
 *    The previous preset is remembered and restored when installer mode is turned off.
 * Short path: when installer mode is on, or the folder path has non-ASCII characters (old ANSI-based
 *  installers cannot handle them), the exe's folder is mapped as drive V: so Windows sees V:\setup.exe.
 * Wine log: turns on the engine's own Wine debug log (Logs entry in the in-game menu).
 */
public class VortexRunExeFragment extends Fragment {
    private static final String PREV_PRESET = "vortexPrevBox64Preset";
    private static final String RUN_DRIVE = "V";
    private ArrayList<Container> containers = new ArrayList<>();
    private TextView[] containerViews = new TextView[0];
    private int selIndex = 0;
    private File current;
    private LinearLayout listLayout;
    private TextView pathView;
    private TextView toggleState;
    private TextView logState;
    private EditText searchBox;
    private boolean installerMode = false;
    private boolean logEnabled = false;
    private boolean ru;
    private SharedPreferences prefs;
    private SharedPreferences enginePrefs;

    private String tr(String en, String rus) { return ru ? rus : en; }

    @Override
    public void onResume() {
        super.onResume();
        androidx.appcompat.app.ActionBar bar = ((AppCompatActivity)requireActivity()).getSupportActionBar();
        if (bar != null) bar.setTitle(tr("Run .exe", "Запуск .exe"));
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, @Nullable Bundle state) {
        final Context c = requireContext();
        ru = VortexUi.isRussian(c);
        prefs = c.getSharedPreferences("vortex_ui", 0);
        enginePrefs = PreferenceManager.getDefaultSharedPreferences(c);
        logEnabled = enginePrefs.getBoolean("enable_wine_debug", false);
        VortexUi.installCrashLogger(c);
        try { containers = new ContainerManager(c).getContainers(); } catch (Exception e) { containers = new ArrayList<>(); }

        if (containers.isEmpty()) {
            LinearLayout box = new LinearLayout(c);
            box.setOrientation(LinearLayout.VERTICAL);
            int p = VortexUi.dp(c, 16);
            box.setPadding(p, p, p, p);
            LinearLayout empty = VortexUi.card(c);
            empty.addView(VortexUi.text(c, tr("Create a container first: programs run inside one.", "Сначала создайте контейнер: программы запускаются внутри него."), 14, VortexUi.TEXT_DIM, false));
            empty.addView(VortexUi.button(c, tr("Open Containers", "Открыть контейнеры"), true, v -> ((MainActivity)requireActivity()).openSection(MainActivity.SECTION_CONTAINERS)), VortexUi.lp(c, -2, -2, 0, 0, 12, 0, 0));
            box.addView(empty);
            return box;
        }

        LinearLayout root = new LinearLayout(c);
        root.setOrientation(LinearLayout.HORIZONTAL);
        int pad = VortexUi.dp(c, 10);
        root.setPadding(pad, pad, pad, pad);

        // ---------- left pane: container, installer mode, log, places ----------
        ScrollView leftScroll = new ScrollView(c);
        leftScroll.setVerticalScrollBarEnabled(false);
        LinearLayout left = new LinearLayout(c);
        left.setOrientation(LinearLayout.VERTICAL);
        leftScroll.addView(left, new ViewGroup.LayoutParams(-1, -2));
        root.addView(leftScroll, new LinearLayout.LayoutParams(VortexUi.dp(c, 190), -1));

        left.addView(VortexUi.text(c, tr("Container", "Контейнер"), 11, VortexUi.CYAN, true));
        containerViews = new TextView[containers.size()];
        int savedId = prefs.getInt("exe_container", -1);
        for (int i = 0; i < containers.size(); i++) {
            final int ix = i;
            if (containers.get(i).id == savedId) selIndex = i;
            TextView chip = VortexUi.text(c, containers.get(i).getName(), 13, VortexUi.TEXT, true);
            chip.setMaxLines(1);
            int h = VortexUi.dp(c, 12), v = VortexUi.dp(c, 8);
            chip.setPadding(h, v, h, v);
            chip.setOnClickListener(x -> selectContainer(ix));
            containerViews[i] = chip;
            left.addView(chip, VortexUi.lp(c, -1, -2, 0, 0, 4, 0, 0));
        }


        LinearLayout toggle = VortexUi.card(c);
        toggle.setPadding(VortexUi.dp(c, 10), VortexUi.dp(c, 8), VortexUi.dp(c, 10), VortexUi.dp(c, 8));
        toggle.addView(VortexUi.text(c, tr("Installer mode", "Режим установщика"), 13, VortexUi.TEXT, true));
        toggleState = VortexUi.text(c, "", 12, VortexUi.CYAN, true);
        toggle.addView(toggleState);
        toggle.addView(VortexUi.text(c, tr("For old setups (InstallShield): Windows services on, safest Box64 preset, short path V:\\.", "Для старых установщиков (InstallShield): службы Windows, безопасный пресет Box64, короткий путь V:\\."), 10, VortexUi.TEXT_DIM, false), VortexUi.lp(c, -2, -2, 0, 0, 2, 0, 0));
        toggle.setOnClickListener(x -> { installerMode = !installerMode; updateToggle(); });
        left.addView(toggle, VortexUi.lp(c, -1, -2, 0, 0, 8, 0, 0));

        LinearLayout logCard = VortexUi.card(c);
        logCard.setPadding(VortexUi.dp(c, 10), VortexUi.dp(c, 8), VortexUi.dp(c, 10), VortexUi.dp(c, 8));
        logCard.addView(VortexUi.text(c, tr("Wine log", "Лог Wine"), 13, VortexUi.TEXT, true));
        logState = VortexUi.text(c, "", 12, VortexUi.CYAN, true);
        logCard.addView(logState);
        logCard.addView(VortexUi.text(c, tr("Diagnostics. In the game, press Back and open Logs.", "Диагностика. В игре нажмите «Назад» и откройте «Журнал»."), 10, VortexUi.TEXT_DIM, false), VortexUi.lp(c, -2, -2, 0, 0, 2, 0, 0));
        logCard.setOnClickListener(x -> toggleLog());
        left.addView(logCard, VortexUi.lp(c, -1, -2, 0, 0, 8, 0, 0));
        updateLogState();

        left.addView(VortexUi.text(c, tr("Places", "Места"), 11, VortexUi.CYAN, true), VortexUi.lp(c, -2, -2, 0, 0, 12, 0, 0));
        addPlace(left, tr("Downloads", "Загрузки"), Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS));
        addPlace(left, tr("Phone storage", "Память телефона"), Environment.getExternalStorageDirectory());
        File[] volumes = new File("/storage").listFiles();
        if (volumes != null) for (File vol : volumes) {
            String n = vol.getName();
            if (!n.equals("emulated") && !n.equals("self") && vol.isDirectory()) addPlace(left, "SD: " + n, vol);
        }
        String last = prefs.getString("exe_dir", null);
        if (last != null) addPlace(left, tr("Last folder", "Последняя папка"), new File(last));

        // ---------- right pane: path, search, files ----------
        LinearLayout right = new LinearLayout(c);
        right.setOrientation(LinearLayout.VERTICAL);
        root.addView(right, VortexUi.lp(c, 0, -1, 1, 10, 0, 0, 0));

        LinearLayout bar = new LinearLayout(c);
        bar.setGravity(Gravity.CENTER_VERTICAL);
        TextView up = VortexUi.button(c, "↑", false, v -> {
            if (current != null && current.getParentFile() != null) { current = current.getParentFile(); searchBox.setText(""); render(); }
        });
        int uh = VortexUi.dp(c, 14), uv = VortexUi.dp(c, 6);
        up.setPadding(uh, uv, uh, uv);
        bar.addView(up);
        pathView = VortexUi.text(c, "", 11, VortexUi.TEXT_DIM, false);
        pathView.setMaxLines(1);
        pathView.setEllipsize(android.text.TextUtils.TruncateAt.START);
        bar.addView(pathView, VortexUi.lp(c, 0, -2, 1, 8, 0, 0, 0));
        right.addView(bar);

        searchBox = new EditText(c);
        searchBox.setSingleLine(true);
        searchBox.setTextSize(13);
        searchBox.setHint(tr("Search in this folder…", "Поиск в этой папке…"));
        searchBox.setHintTextColor(VortexUi.TEXT_DIM);
        searchBox.setTextColor(VortexUi.TEXT);
        int sh = VortexUi.dp(c, 12);
        searchBox.setPadding(sh, 0, sh, 0);
        searchBox.setBackground(VortexUi.shape(c, VortexUi.SURFACE, VortexUi.STROKE, 10));
        right.addView(searchBox, VortexUi.lp(c, -1, VortexUi.dp(c, 36), 0, 0, 6, 0, 6));
        searchBox.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int a, int b, int d) {}
            public void onTextChanged(CharSequence s, int a, int b, int d) { render(); }
            public void afterTextChanged(Editable e) {}
        });

        ScrollView scroll = new ScrollView(c);
        scroll.setVerticalScrollBarEnabled(false);
        listLayout = new LinearLayout(c);
        listLayout.setOrientation(LinearLayout.VERTICAL);
        scroll.addView(listLayout);
        right.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1));

        File start = last != null && new File(last).isDirectory() ? new File(last) : Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
        current = start != null && start.isDirectory() ? start : Environment.getExternalStorageDirectory();
        selectContainer(Math.min(selIndex, containers.size() - 1));
        render();
        return root;
    }

    private void addPlace(LinearLayout left, String label, final File dir) {
        if (dir == null || !dir.isDirectory()) return;
        Context c = requireContext();
        TextView b = VortexUi.button(c, label, false, v -> { current = dir; searchBox.setText(""); render(); });
        b.setGravity(Gravity.START | Gravity.CENTER_VERTICAL);
        b.setPadding(VortexUi.dp(c, 12), VortexUi.dp(c, 7), VortexUi.dp(c, 12), VortexUi.dp(c, 7));
        left.addView(b, VortexUi.lp(c, -1, -2, 0, 0, 4, 0, 0));
    }

    private void selectContainer(int index) {
        Context c = requireContext();
        selIndex = index;
        for (int k = 0; k < containerViews.length; k++) {
            containerViews[k].setBackground(VortexUi.shape(c, VortexUi.SURFACE, k == selIndex ? VortexUi.CYAN : VortexUi.STROKE, 10));
        }
        installerMode = containers.get(selIndex).getStartupSelection() == Container.STARTUP_SELECTION_NORMAL;
        updateToggle();
        prefs.edit().putInt("exe_container", containers.get(selIndex).id).apply();
    }

    private void updateToggle() {
        if (toggleState != null) toggleState.setText(installerMode ? tr("ON", "ВКЛ") : tr("OFF", "ВЫКЛ"));
    }


    private void updateLogState() {
        if (logState != null) logState.setText(logEnabled ? tr("ON", "ВКЛ") : tr("OFF", "ВЫКЛ"));
    }

    private void toggleLog() {
        logEnabled = !logEnabled;
        SharedPreferences.Editor editor = enginePrefs.edit();
        editor.putBoolean("enable_wine_debug", logEnabled);
        if (logEnabled && enginePrefs.getString("wine_debug_channels", "").isEmpty()) {
            editor.putString("wine_debug_channels", SettingsFragment.DEFAULT_WINE_DEBUG_CHANNELS);
        }
        editor.apply();
        updateLogState();
    }

    private void render() {
        final Context c = requireContext();
        listLayout.removeAllViews();
        pathView.setText(current.getPath());
        prefs.edit().putString("exe_dir", current.getPath()).apply();
        File[] files = null;
        try { files = current.listFiles(); } catch (Exception e) {}
        if (files == null) {
            listLayout.addView(VortexUi.text(c, tr("Cannot open this folder (no access).", "Не удаётся открыть папку (нет доступа)."), 13, VortexUi.TEXT_DIM, false));
            return;
        }
        Arrays.sort(files, new Comparator<File>() {
            @Override
            public int compare(File a, File b) {
                if (a.isDirectory() != b.isDirectory()) return a.isDirectory() ? -1 : 1;
                return a.getName().compareToIgnoreCase(b.getName());
            }
        });
        String query = searchBox == null ? "" : searchBox.getText().toString().trim().toLowerCase(Locale.ROOT);
        int shown = 0;
        for (final File f : files) {
            String lower = f.getName().toLowerCase(Locale.ROOT);
            boolean dir = f.isDirectory();
            boolean exe = lower.endsWith(".exe") || lower.endsWith(".bat");
            if (f.getName().startsWith(".") || (!dir && !exe)) continue;
            if (!query.isEmpty() && !lower.contains(query)) continue;
            LinearLayout row = new LinearLayout(c);
            row.setGravity(Gravity.CENTER_VERTICAL);
            row.setPadding(VortexUi.dp(c, 10), VortexUi.dp(c, 8), VortexUi.dp(c, 10), VortexUi.dp(c, 8));
            row.setBackground(VortexUi.shape(c, dir ? VortexUi.BG : VortexUi.SURFACE, VortexUi.STROKE, 10));
            row.addView(VortexUi.text(c, dir ? "▸" : "▶", 13, dir ? VortexUi.TEXT_DIM : VortexUi.CYAN, true), VortexUi.lp(c, VortexUi.dp(c, 20), -2, 0, 0, 0, 6, 0));
            TextView name = VortexUi.text(c, f.getName(), 13, VortexUi.TEXT, !dir);
            name.setMaxLines(1);
            name.setEllipsize(android.text.TextUtils.TruncateAt.MIDDLE);
            row.addView(name, VortexUi.lp(c, 0, -2, 1, 0, 0, 0, 0));
            if (exe) row.addView(VortexUi.text(c, Formatter.formatShortFileSize(c, f.length()), 11, VortexUi.TEXT_DIM, false), VortexUi.lp(c, -2, -2, 0, 8, 0, 0, 0));
            row.setOnClickListener(v -> { if (f.isDirectory()) { current = f; searchBox.setText(""); render(); } else run(f); });
            listLayout.addView(row, VortexUi.lp(c, -1, -2, 0, 0, 0, 0, 4));
            shown++;
        }
        if (shown == 0) listLayout.addView(VortexUi.text(c, tr("No folders or .exe files here.", "Здесь нет папок и .exe файлов."), 13, VortexUi.TEXT_DIM, false));
    }

    private static boolean hasNonAscii(String s) {
        for (int i = 0; i < s.length(); i++) if (s.charAt(i) > 127) return true;
        return false;
    }

    /** Makes sure the folder is reachable from Windows: adds a drive letter if no existing drive covers it. */
    private void ensureDrive(Container container, File dir) {
        String p = dir.getPath();
        String used = "";
        int count = 0;
        for (Drive drive : container.drivesIterator()) {
            count++;
            used += drive.letter;
            String base = drive.path.endsWith("/") ? drive.path : drive.path + "/";
            if (p.equals(drive.path) || (p + "/").startsWith(base)) return;
        }
        if (count >= Container.MAX_DRIVE_LETTERS) throw new IllegalStateException(tr("No free drive letters in this container.", "В этом контейнере нет свободных букв дисков."));
        String letters = "DEFGHIJKLMNOPQRSTUWXY";
        for (int i = 0; i < letters.length(); i++) {
            String letter = String.valueOf(letters.charAt(i));
            if (!used.contains(letter)) {
                container.setDrives(container.getDrives() + letter + ":" + p);
                container.saveData();
                return;
            }
        }
    }

    /**
     * Maps the exe's folder as drive V: and puts it first, so Windows sees V:\setup.exe instead of a long
     * path with non-ASCII characters. V: is reserved for this and is re-pointed on every such launch.
     */
    private void mapRunDrive(Container container, File dir) {
        StringBuilder sb = new StringBuilder();
        sb.append(RUN_DRIVE).append(":").append(dir.getPath());
        int count = 1;
        for (Drive drive : container.drivesIterator()) {
            if (drive.letter.equals(RUN_DRIVE)) continue;
            sb.append(drive.letter).append(":").append(drive.path);
            count++;
        }
        if (count > Container.MAX_DRIVE_LETTERS) throw new IllegalStateException(tr("No free drive letters in this container.", "В этом контейнере нет свободных букв дисков."));
        String newDrives = sb.toString();
        if (!newDrives.equals(container.getDrives())) {
            container.setDrives(newDrives);
            container.saveData();
        }
    }

    /** Applies the installer-mode choice to the container (only writes when something actually changes). */
    private void applyInstallerMode(Container container) {
        boolean isNormal = container.getStartupSelection() == Container.STARTUP_SELECTION_NORMAL;
        boolean changed = false;
        if (installerMode) {
            if (!isNormal) {
                container.setStartupSelection(Container.STARTUP_SELECTION_NORMAL);
                changed = true;
            }
            if (!Box64Preset.STABILITY.equals(container.getBox64Preset())) {
                if (container.getExtra(PREV_PRESET).isEmpty()) container.putExtra(PREV_PRESET, container.getBox64Preset());
                container.setBox64Preset(Box64Preset.STABILITY);
                changed = true;
            }
        }
        else {
            if (isNormal) {
                container.setStartupSelection(Container.STARTUP_SELECTION_ESSENTIAL);
                changed = true;
            }
            String previous = container.getExtra(PREV_PRESET);
            if (!previous.isEmpty()) {
                container.setBox64Preset(previous);
                container.putExtra(PREV_PRESET, null);
                changed = true;
            }
        }
        if (changed) container.saveData();
    }

    private void startPlain(Container container, File exe) {
        Intent intent = new Intent(requireActivity(), XServerDisplayActivity.class);
        intent.putExtra("container_id", container.id);
        intent.putExtra("exec_path", exe.getPath());
        startActivity(intent);
    }

    private void run(File exe) {
        Context c = requireContext();
        try {
            final Container container = containers.get(selIndex);
            String lower = exe.getName().toLowerCase(Locale.ROOT);
            if (!installerMode && (lower.contains("setup") || lower.contains("install") || lower.equals("autorun.exe"))) {
                installerMode = true;
                updateToggle();
                Toast.makeText(c, tr("Installer mode turned on for this setup.", "Режим установщика включён для этой установки."), Toast.LENGTH_SHORT).show();
            }
            applyInstallerMode(container);
            File dir = exe.getParentFile();
            if (installerMode || hasNonAscii(dir.getPath())) mapRunDrive(container, dir);
            else ensureDrive(container, dir);
            startPlain(container, exe);
        }
        catch (Exception e) {
            Toast.makeText(c, tr("Could not start: ", "Не удалось запустить: ") + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}
