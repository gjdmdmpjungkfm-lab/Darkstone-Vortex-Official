package com.winlator;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.winlator.container.ContainerManager;
import com.winlator.container.Shortcut;

import java.util.ArrayList;
import java.util.Locale;

/** Game Library section. Navigation lives in the global sidebar; no nested rails. */
public class VortexLauncherFragment extends Fragment {
    private ContainerManager manager;
    private LinearLayout gameGrid;
    private EditText searchBox;
    private ArrayList<Shortcut> games = new ArrayList<>();
    private boolean russian;

    private String tr(String en, String ru) { return russian ? ru : en; }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, @Nullable Bundle state) {
        final Context c = requireContext();
        final MainActivity activity = (MainActivity)requireActivity();
        VortexUi.installCrashLogger(c);
        manager = new ContainerManager(c);
        russian = c.getSharedPreferences("vortex_ui", 0).getBoolean("russian", false);

        LinearLayout content = new LinearLayout(c);
        content.setOrientation(LinearLayout.VERTICAL);
        int p = VortexUi.dp(c, 20);
        content.setPadding(p, p, p, p);

        LinearLayout top = new LinearLayout(c);
        top.setGravity(Gravity.CENTER_VERTICAL);
        LinearLayout titles = new LinearLayout(c);
        titles.setOrientation(LinearLayout.VERTICAL);
        titles.addView(VortexUi.text(c, tr("Game Library", "Библиотека игр"), 22, VortexUi.TEXT, true));
        titles.addView(VortexUi.text(c, tr("Games from your container shortcuts", "Игры из ярлыков контейнеров"), 13, VortexUi.TEXT_DIM, false));
        top.addView(titles, VortexUi.lp(c, 0, -2, 1, 0, 0, 0, 0));
        top.addView(VortexUi.button(c, russian ? "EN" : "RU", false, v -> {
            c.getSharedPreferences("vortex_ui", 0).edit().putBoolean("russian", !russian).apply();
            activity.openSection(MainActivity.SECTION_LIBRARY);
        }), VortexUi.lp(c, -2, -2, 0, 0, 0, 8, 0));
        top.addView(VortexUi.button(c, tr("+ Add game", "+ Добавить игру"), true, v -> activity.openSection(MainActivity.SECTION_CONTAINERS)));
        content.addView(top);

        searchBox = new EditText(c);
        searchBox.setSingleLine(true);
        searchBox.setTextSize(14);
        searchBox.setHint(tr("Search installed games…", "Поиск установленных игр…"));
        searchBox.setHintTextColor(VortexUi.TEXT_DIM);
        searchBox.setTextColor(VortexUi.TEXT);
        int h = VortexUi.dp(c, 14);
        searchBox.setPadding(h, 0, h, 0);
        searchBox.setBackground(VortexUi.shape(c, VortexUi.SURFACE, VortexUi.STROKE, 13));
        content.addView(searchBox, VortexUi.lp(c, -1, VortexUi.dp(c, 42), 0, 0, 12, 0, 0));

        ScrollView scroll = new ScrollView(c);
        scroll.setVerticalScrollBarEnabled(false);
        gameGrid = new LinearLayout(c);
        gameGrid.setOrientation(LinearLayout.VERTICAL);
        scroll.addView(gameGrid);
        content.addView(scroll, VortexUi.lp(c, -1, 0, 1, 0, 12, 0, 0));

        searchBox.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int a, int b, int d) {}
            public void onTextChanged(CharSequence s, int a, int b, int d) { renderGames(s.toString()); }
            public void afterTextChanged(Editable e) {}
        });
        loadGames();
        return content;
    }

    private void loadGames() {
        games = manager.loadShortcuts(null);
        renderGames(searchBox == null ? "" : searchBox.getText().toString());
    }

    private void renderGames(String query) {
        if (gameGrid == null || getContext() == null) return;
        Context c = requireContext();
        gameGrid.removeAllViews();
        String q = query.trim().toLowerCase(Locale.ROOT);
        ArrayList<Shortcut> filtered = new ArrayList<>();
        for (Shortcut s : games) if (!s.file.isDirectory() && (q.isEmpty() || s.name.toLowerCase(Locale.ROOT).contains(q))) filtered.add(s);
        if (filtered.isEmpty()) {
            LinearLayout empty = VortexUi.card(c);
            empty.addView(VortexUi.text(c, games.isEmpty() ? tr("No games added yet. Start by creating a container.", "Пока игр нет. Начни с создания контейнера.") : tr("No results for this search.", "По запросу ничего не найдено."), 14, VortexUi.TEXT_DIM, false));
            gameGrid.addView(empty);
            return;
        }
        float widthDp = getResources().getDisplayMetrics().widthPixels / getResources().getDisplayMetrics().density;
        int columns = Math.max(1, Math.min(4, (int)((widthDp - 280) / 240)));
        for (int i = 0; i < filtered.size(); i += columns) {
            LinearLayout line = new LinearLayout(c);
            gameGrid.addView(line, VortexUi.lp(c, -1, -2, 0, 0, 0, 0, 10));
            for (int j = 0; j < columns; j++) {
                if (i + j >= filtered.size()) {
                    line.addView(new View(c), new LinearLayout.LayoutParams(0, 1, 1));
                    continue;
                }
                line.addView(gameCard(filtered.get(i + j)), VortexUi.lp(c, 0, -2, 1, j > 0 ? 10 : 0, 0, 0, 0));
            }
        }
    }

    private View gameCard(final Shortcut sh) {
        Context c = requireContext();
        LinearLayout card = VortexUi.card(c);
        LinearLayout head = new LinearLayout(c);
        head.setGravity(Gravity.CENTER_VERTICAL);
        ImageView icon = new ImageView(c);
        icon.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        Bitmap b = sh.icon;
        if (b != null) icon.setImageBitmap(b); else icon.setImageResource(R.drawable.container_file_link);
        head.addView(icon, new LinearLayout.LayoutParams(VortexUi.dp(c, 46), VortexUi.dp(c, 46)));
        LinearLayout details = new LinearLayout(c);
        details.setOrientation(LinearLayout.VERTICAL);
        TextView name = VortexUi.text(c, sh.name, 14, VortexUi.TEXT, true);
        name.setMaxLines(2);
        details.addView(name);
        details.addView(VortexUi.text(c, sh.container.getName(), 11, VortexUi.TEXT_DIM, false));
        head.addView(details, VortexUi.lp(c, 0, -2, 1, 10, 0, 0, 0));
        card.addView(head);
        card.addView(VortexUi.button(c, tr("▶  Play", "▶  Запуск"), true, v -> launch(sh)), VortexUi.lp(c, -1, -2, 0, 0, 10, 0, 0));
        card.addView(VortexUi.button(c, tr("Controls", "Управление"), false, v -> openControls(sh)), VortexUi.lp(c, -1, -2, 0, 0, 6, 0, 0));
        return card;
    }

    private void launch(Shortcut s) {
        if (s.file.isDirectory()) return;
        Intent i = new Intent(requireActivity(), XServerDisplayActivity.class);
        i.putExtra("container_id", s.container.id);
        i.putExtra("shortcut_path", s.file.getPath());
        startActivity(i);
    }

    private void openControls(Shortcut s) {
        if (s.file.isDirectory()) return;
        getParentFragmentManager().beginTransaction().addToBackStack(null)
            .replace(R.id.FLFragmentContainer, VortexGameControlsFragment.create(s.container.id, s.file.getPath())).commit();
    }

    @Override
    public void onResume() {
        super.onResume();
        if (manager != null) loadGames();
    }
}
