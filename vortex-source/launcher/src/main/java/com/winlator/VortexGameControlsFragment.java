package com.winlator;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.preference.PreferenceManager;

import com.winlator.container.Container;
import com.winlator.container.ContainerManager;
import com.winlator.container.Shortcut;
import com.winlator.contentdialog.ContentDialog;
import com.winlator.inputcontrols.ControlsProfile;
import com.winlator.inputcontrols.ExternalController;
import com.winlator.inputcontrols.InputControlsManager;
import com.winlator.widget.InputControlsView;
import com.winlator.winhandler.GamepadHandler;

import java.io.File;
import java.util.ArrayList;

/**
 * Per-game controls. One screen for everything that decides how a single game is controlled:
 *  - which touch-controls profile it uses (saved in the game's shortcut as "controlsProfile", like upstream),
 *    plus create / duplicate / delete profile and the layout editor;
 *  - gamepad mode seen by the game ("dinputMapperType": XInput or Standard, like upstream);
 *  - mouse settings of the chosen profile (cursor speed, disable mouse input);
 *  - global button opacity;
 *  - bindings of connected gamepads for the chosen profile.
 * Every change is saved at once. Profiles are shared between games: editing a profile changes it for every game that uses it.
 */
public class VortexGameControlsFragment extends Fragment {
    private static final String ARG_CONTAINER = "container_id";
    private static final String ARG_PATH = "shortcut_path";

    public static VortexGameControlsFragment create(int containerId, String shortcutPath) {
        VortexGameControlsFragment fragment = new VortexGameControlsFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_CONTAINER, containerId);
        args.putString(ARG_PATH, shortcutPath);
        fragment.setArguments(args);
        return fragment;
    }

    private Shortcut shortcut;
    private InputControlsManager manager;
    private ControlsProfile current;
    private boolean ru;
    private LinearLayout profileList;
    private LinearLayout mapperRow;
    private LinearLayout profileSettings;
    private LinearLayout controllersList;

    private String tr(String en, String rus) { return ru ? rus : en; }

    @Override
    public void onResume() {
        super.onResume();
        androidx.appcompat.app.ActionBar bar = ((AppCompatActivity)requireActivity()).getSupportActionBar();
        if (bar != null) bar.setTitle(tr("Game controls", "Управление в игре"));
        if (shortcut != null) refresh();
    }

    private static int parseInt(String value, int fallback) {
        try { return Integer.parseInt(value); }
        catch (Exception e) { return fallback; }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, @Nullable Bundle state) {
        final Context c = requireContext();
        ru = VortexUi.isRussian(c);
        VortexUi.installCrashLogger(c);

        Bundle args = getArguments();
        Container container = args != null ? new ContainerManager(c).getContainerById(args.getInt(ARG_CONTAINER)) : null;
        String path = args != null ? args.getString(ARG_PATH) : null;
        File file = path != null ? new File(path) : null;
        if (container == null || file == null || !file.isFile()) {
            LinearLayout box = new LinearLayout(c);
            int p = VortexUi.dp(c, 20);
            box.setPadding(p, p, p, p);
            box.addView(VortexUi.text(c, tr("This game was not found. Go back and open it again.", "Игра не найдена. Вернись назад и открой её заново."), 14, VortexUi.TEXT_DIM, false));
            return box;
        }

        shortcut = new Shortcut(container, file);
        manager = new InputControlsManager(c);
        manager.getProfiles(true);
        int profileId = parseInt(shortcut.getExtra("controlsProfile", "0"), 0);
        current = profileId > 0 ? manager.getProfile(profileId) : null;

        LinearLayout root = new LinearLayout(c);
        root.setOrientation(LinearLayout.VERTICAL);
        int pad = VortexUi.dp(c, 14);
        root.setPadding(pad, pad, pad, pad);

        LinearLayout top = new LinearLayout(c);
        top.setGravity(Gravity.CENTER_VERTICAL);
        top.addView(VortexUi.button(c, "←", false, v -> requireActivity().onBackPressed()), VortexUi.lp(c, -2, -2, 0, 0, 0, 10, 0));
        LinearLayout titles = new LinearLayout(c);
        titles.setOrientation(LinearLayout.VERTICAL);
        TextView title = VortexUi.text(c, shortcut.name, 20, VortexUi.TEXT, true);
        title.setMaxLines(1);
        titles.addView(title);
        titles.addView(VortexUi.text(c, tr("Controls for this game. Changes are saved at once.", "Управление для этой игры. Изменения сохраняются сразу."), 12, VortexUi.TEXT_DIM, false));
        top.addView(titles, VortexUi.lp(c, 0, -2, 1, 0, 0, 0, 0));
        root.addView(top);

        ScrollView scroll = new ScrollView(c);
        scroll.setVerticalScrollBarEnabled(false);
        LinearLayout columns = new LinearLayout(c);
        scroll.addView(columns, new ViewGroup.LayoutParams(-1, -2));
        root.addView(scroll, VortexUi.lp(c, -1, 0, 1, 0, 12, 0, 0));

        // ---------- left column: profile ----------
        LinearLayout left = new LinearLayout(c);
        left.setOrientation(LinearLayout.VERTICAL);
        columns.addView(left, VortexUi.lp(c, 0, -2, 1, 0, 0, 6, 0));

        LinearLayout profileCard = VortexUi.card(c);
        profileCard.addView(VortexUi.text(c, tr("TOUCH CONTROLS PROFILE", "ПРОФИЛЬ ЭКРАННЫХ КНОПОК"), 11, VortexUi.CYAN, true));
        profileCard.addView(VortexUi.text(c, tr("The layout shown on screen in this game.", "Раскладка, которая показывается на экране в этой игре."), 11, VortexUi.TEXT_DIM, false), VortexUi.lp(c, -2, -2, 0, 0, 2, 0, 8));
        profileList = new LinearLayout(c);
        profileList.setOrientation(LinearLayout.VERTICAL);
        profileCard.addView(profileList);

        LinearLayout actions = new LinearLayout(c);
        actions.addView(VortexUi.button(c, tr("Edit layout", "Редактор раскладки"), true, v -> openEditor()), VortexUi.lp(c, 0, -2, 2, 0, 0, 4, 0));
        actions.addView(VortexUi.button(c, tr("New", "Новый"), false, v -> createProfile()), VortexUi.lp(c, 0, -2, 1, 4, 0, 4, 0));
        profileCard.addView(actions, VortexUi.lp(c, -1, -2, 0, 0, 10, 0, 0));
        LinearLayout actions2 = new LinearLayout(c);
        actions2.addView(VortexUi.button(c, tr("Duplicate", "Копия"), false, v -> duplicateProfile()), VortexUi.lp(c, 0, -2, 1, 0, 0, 4, 0));
        actions2.addView(VortexUi.button(c, tr("Delete", "Удалить"), false, v -> removeProfile()), VortexUi.lp(c, 0, -2, 1, 4, 0, 0, 0));
        profileCard.addView(actions2, VortexUi.lp(c, -1, -2, 0, 0, 6, 0, 0));
        left.addView(profileCard);

        // ---------- right column ----------
        LinearLayout right = new LinearLayout(c);
        right.setOrientation(LinearLayout.VERTICAL);
        columns.addView(right, VortexUi.lp(c, 0, -2, 1, 6, 0, 0, 0));

        LinearLayout mapperCard = VortexUi.card(c);
        mapperCard.addView(VortexUi.text(c, tr("GAMEPAD MODE IN THE GAME", "РЕЖИМ ГЕЙМПАДА В ИГРЕ"), 11, VortexUi.CYAN, true));
        mapperCard.addView(VortexUi.text(c, tr("XInput suits most modern games. Standard (DirectInput) is for old games that do not see an Xbox pad.", "XInput подходит большинству новых игр. Standard (DirectInput) — для старых игр, которые не видят геймпад Xbox."), 11, VortexUi.TEXT_DIM, false), VortexUi.lp(c, -2, -2, 0, 0, 2, 0, 8));
        mapperRow = new LinearLayout(c);
        mapperCard.addView(mapperRow);
        right.addView(mapperCard, VortexUi.lp(c, -1, -2, 0, 0, 0, 0, 10));

        LinearLayout mouseCard = VortexUi.card(c);
        mouseCard.addView(VortexUi.text(c, tr("MOUSE AND BUTTONS", "МЫШЬ И КНОПКИ"), 11, VortexUi.CYAN, true));
        profileSettings = new LinearLayout(c);
        profileSettings.setOrientation(LinearLayout.VERTICAL);
        mouseCard.addView(profileSettings, VortexUi.lp(c, -1, -2, 0, 0, 6, 0, 0));
        right.addView(mouseCard, VortexUi.lp(c, -1, -2, 0, 0, 0, 0, 10));

        LinearLayout padCard = VortexUi.card(c);
        padCard.addView(VortexUi.text(c, tr("CONNECTED GAMEPADS", "ПОДКЛЮЧЁННЫЕ ГЕЙМПАДЫ"), 11, VortexUi.CYAN, true));
        padCard.addView(VortexUi.text(c, tr("Tap a gamepad to set which button does what in this profile.", "Нажми на геймпад, чтобы назначить кнопки в этом профиле."), 11, VortexUi.TEXT_DIM, false), VortexUi.lp(c, -2, -2, 0, 0, 2, 0, 6));
        controllersList = new LinearLayout(c);
        controllersList.setOrientation(LinearLayout.VERTICAL);
        padCard.addView(controllersList);
        right.addView(padCard);

        refresh();
        return root;
    }

    private TextView chip(String label, boolean selected, View.OnClickListener listener) {
        Context c = requireContext();
        TextView t = VortexUi.text(c, label, 13, selected ? VortexUi.TEXT : VortexUi.TEXT_DIM, true);
        int h = VortexUi.dp(c, 12), v = VortexUi.dp(c, 10);
        t.setPadding(h, v, h, v);
        t.setBackground(VortexUi.shape(c, selected ? VortexUi.PRIMARY : VortexUi.BG, selected ? VortexUi.CYAN : VortexUi.STROKE, 10));
        t.setOnClickListener(listener);
        return t;
    }

    private void refresh() {
        if (!isAdded() || shortcut == null) return;
        refreshProfiles();
        refreshMapper();
        refreshProfileSettings();
        refreshControllers();
    }

    private void selectProfile(@Nullable ControlsProfile profile) {
        current = profile;
        shortcut.putExtra("controlsProfile", profile != null ? String.valueOf(profile.id) : null);
        shortcut.saveData();
        refresh();
    }

    private void refreshProfiles() {
        Context c = requireContext();
        profileList.removeAllViews();
        profileList.addView(chip(tr("No profile (no on-screen buttons)", "Без профиля (без кнопок на экране)"), current == null, v -> selectProfile(null)), VortexUi.lp(c, -1, -2, 0, 0, 0, 0, 6));
        for (final ControlsProfile profile : manager.getProfiles(true)) {
            boolean selected = current != null && current.id == profile.id;
            profileList.addView(chip(profile.getName(), selected, v -> selectProfile(profile)), VortexUi.lp(c, -1, -2, 0, 0, 0, 0, 6));
        }
    }

    private void openEditor() {
        if (current == null) {
            Toast.makeText(requireContext(), tr("Choose a profile first.", "Сначала выбери профиль."), Toast.LENGTH_SHORT).show();
            return;
        }
        Intent intent = new Intent(requireContext(), ControlsEditorActivity.class);
        intent.putExtra("profile_id", current.id);
        startActivity(intent);
    }

    private void createProfile() {
        ContentDialog.prompt(requireContext(), R.string.profile_name, null, (name) -> {
            ControlsProfile profile = manager.createProfile(name);
            selectProfile(profile);
        });
    }

    private void duplicateProfile() {
        if (current == null) {
            Toast.makeText(requireContext(), tr("Choose a profile first.", "Сначала выбери профиль."), Toast.LENGTH_SHORT).show();
            return;
        }
        ContentDialog.confirm(requireContext(), R.string.do_you_want_to_duplicate_this_profile, () -> {
            ControlsProfile copy = manager.duplicateProfile(current);
            if (copy != null) selectProfile(copy);
        });
    }

    private void removeProfile() {
        if (current == null) {
            Toast.makeText(requireContext(), tr("Choose a profile first.", "Сначала выбери профиль."), Toast.LENGTH_SHORT).show();
            return;
        }
        ContentDialog.confirm(requireContext(), R.string.do_you_want_to_remove_this_profile, () -> {
            manager.removeProfile(current);
            selectProfile(null);
        });
    }

    private void refreshMapper() {
        Context c = requireContext();
        mapperRow.removeAllViews();
        final int xinput = GamepadHandler.DINPUT_MAPPER_TYPE_XINPUT;
        final int standard = GamepadHandler.DINPUT_MAPPER_TYPE_STANDARD;
        int mapper = parseInt(shortcut.getExtra("dinputMapperType", String.valueOf(xinput)), xinput);
        mapperRow.addView(chip("XInput", mapper == xinput, v -> setMapper(xinput)), VortexUi.lp(c, 0, -2, 1, 0, 0, 4, 0));
        mapperRow.addView(chip("Standard", mapper == standard, v -> setMapper(standard)), VortexUi.lp(c, 0, -2, 1, 4, 0, 0, 0));
    }

    private void setMapper(int value) {
        shortcut.putExtra("dinputMapperType", value != GamepadHandler.DINPUT_MAPPER_TYPE_XINPUT ? String.valueOf(value) : null);
        shortcut.saveData();
        refreshMapper();
    }

    private void styleSeekBar(SeekBar bar) {
        bar.setProgressTintList(ColorStateList.valueOf(VortexUi.CYAN));
        bar.setThumbTintList(ColorStateList.valueOf(VortexUi.CYAN));
    }

    private void refreshProfileSettings() {
        final Context c = requireContext();
        profileSettings.removeAllViews();

        if (current == null) {
            profileSettings.addView(VortexUi.text(c, tr("Choose a profile to set cursor speed and mouse input.", "Выбери профиль, чтобы настроить скорость курсора и ввод мыши."), 12, VortexUi.TEXT_DIM, false));
        }
        else {
            final ControlsProfile profile = current;
            float speed = profile.getCursorSpeed();
            if (Float.isNaN(speed) || speed <= 0) speed = 1.0f;
            int percent = Math.max(10, Math.min(200, Math.round(speed * 100)));

            final TextView speedLabel = VortexUi.text(c, tr("Cursor speed: ", "Скорость курсора: ") + percent + "%", 12, VortexUi.TEXT_DIM, false);
            profileSettings.addView(speedLabel);
            SeekBar speedBar = new SeekBar(c);
            speedBar.setMax(190);
            speedBar.setProgress(percent - 10);
            styleSeekBar(speedBar);
            speedBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
                @Override public void onProgressChanged(SeekBar bar, int progress, boolean fromUser) {
                    speedLabel.setText(tr("Cursor speed: ", "Скорость курсора: ") + (progress + 10) + "%");
                }
                @Override public void onStartTrackingTouch(SeekBar bar) {}
                @Override public void onStopTrackingTouch(SeekBar bar) {
                    profile.setCursorSpeed((bar.getProgress() + 10) / 100.0f);
                    profile.save();
                }
            });
            profileSettings.addView(speedBar, VortexUi.lp(c, -1, -2, 0, 0, 0, 0, 6));

            CheckBox disableMouse = new CheckBox(c);
            disableMouse.setText(tr("Disable mouse input", "Отключить ввод мыши"));
            disableMouse.setTextColor(VortexUi.TEXT);
            disableMouse.setTextSize(14);
            disableMouse.setButtonTintList(ColorStateList.valueOf(VortexUi.CYAN));
            disableMouse.setChecked(profile.isDisableMouseInput());
            disableMouse.setOnCheckedChangeListener((button, checked) -> {
                profile.setDisableMouseInput(checked);
                profile.save();
            });
            profileSettings.addView(disableMouse);
            profileSettings.addView(VortexUi.text(c, tr("These two settings belong to the profile and apply to every game that uses it.", "Эти две настройки хранятся в профиле и действуют во всех играх с этим профилем."), 10, VortexUi.TEXT_DIM, false));
        }

        // Global button opacity (same preference upstream uses)
        final SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(c);
        int opacity = Math.max(10, Math.min(100, Math.round(preferences.getFloat("overlay_opacity", InputControlsView.DEFAULT_OVERLAY_OPACITY) * 100)));
        final TextView opacityLabel = VortexUi.text(c, tr("Button opacity (all games): ", "Прозрачность кнопок (все игры): ") + opacity + "%", 12, VortexUi.TEXT_DIM, false);
        profileSettings.addView(opacityLabel, VortexUi.lp(c, -2, -2, 0, 0, 10, 0, 0));
        SeekBar opacityBar = new SeekBar(c);
        opacityBar.setMax(90);
        opacityBar.setProgress(opacity - 10);
        styleSeekBar(opacityBar);
        opacityBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override public void onProgressChanged(SeekBar bar, int progress, boolean fromUser) {
                opacityLabel.setText(tr("Button opacity (all games): ", "Прозрачность кнопок (все игры): ") + (progress + 10) + "%");
            }
            @Override public void onStartTrackingTouch(SeekBar bar) {}
            @Override public void onStopTrackingTouch(SeekBar bar) {
                preferences.edit().putFloat("overlay_opacity", (bar.getProgress() + 10) / 100.0f).apply();
            }
        });
        profileSettings.addView(opacityBar);
    }

    private void refreshControllers() {
        Context c = requireContext();
        controllersList.removeAllViews();

        ArrayList<ExternalController> controllers = current != null ? current.loadControllers() : new ArrayList<>();
        for (ExternalController connected : ExternalController.getControllers()) {
            if (!controllers.contains(connected)) controllers.add(connected);
        }

        if (controllers.isEmpty()) {
            controllersList.addView(VortexUi.text(c, tr("No gamepads connected.", "Геймпады не подключены."), 12, VortexUi.TEXT_DIM, false));
            return;
        }

        for (final ExternalController controller : controllers) {
            LinearLayout row = new LinearLayout(c);
            row.setOrientation(LinearLayout.VERTICAL);
            int h = VortexUi.dp(c, 12), v = VortexUi.dp(c, 8);
            row.setPadding(h, v, h, v);
            row.setBackground(VortexUi.shape(c, VortexUi.BG, VortexUi.STROKE, 10));
            TextView name = VortexUi.text(c, controller.getName(), 13, VortexUi.TEXT, true);
            name.setMaxLines(1);
            row.addView(name);
            String state = controller.isConnected() ? tr("connected", "подключён") : tr("not connected", "не подключён");
            row.addView(VortexUi.text(c, state + " · " + controller.getControllerBindingCount() + " " + tr("bindings", "назначений"), 11, controller.isConnected() ? VortexUi.CYAN : VortexUi.TEXT_DIM, false));
            row.setOnClickListener(x -> {
                if (current == null) {
                    Toast.makeText(requireContext(), tr("Choose a profile first.", "Сначала выбери профиль."), Toast.LENGTH_SHORT).show();
                    return;
                }
                Intent intent = new Intent(requireContext(), ExternalControllerBindingsActivity.class);
                intent.putExtra("profile_id", current.id);
                intent.putExtra("controller_id", controller.getId());
                startActivity(intent);
            });
            controllersList.addView(row, VortexUi.lp(c, -1, -2, 0, 0, 0, 0, 6));
        }
    }
}
