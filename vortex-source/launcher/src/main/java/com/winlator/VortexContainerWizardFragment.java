package com.winlator;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.preference.PreferenceManager;

import com.winlator.box64.Box64Preset;
import com.winlator.xenvironment.RootFS;

/** Step 1 of container creation: pick a profile. Compact: fits landscape, footer always visible. */
public class VortexContainerWizardFragment extends Fragment {
    private int selected = 1;
    private final LinearLayout[] cards = new LinearLayout[3];

    private void choose(int index) {
        selected = index;
        for (int i = 0; i < cards.length; i++) {
            if (cards[i] != null) cards[i].setBackground(VortexUi.shape(requireContext(), VortexUi.SURFACE, i == index ? VortexUi.CYAN : VortexUi.STROKE, 16));
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull android.view.LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle state) {
        if (state != null) selected = state.getInt("vortex_profile", 1);
        final android.content.Context c = requireContext();
        final boolean ru = VortexUi.isRussian(c);

        LinearLayout root = new LinearLayout(c);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(VortexUi.BG);

        ScrollView scroll = new ScrollView(c);
        scroll.setFillViewport(true);
        LinearLayout page = new LinearLayout(c);
        page.setOrientation(LinearLayout.VERTICAL);
        int pad = VortexUi.dp(c, 16);
        page.setPadding(pad, pad, pad, pad);
        scroll.addView(page, new ViewGroup.LayoutParams(-1, -2));
        root.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1));

        page.addView(VortexUi.text(c, ru ? "Новый контейнер" : "New container", 20, VortexUi.TEXT, true));
        TextView intro = VortexUi.text(c, ru ? "Шаг 1 из 2. Выберите готовый профиль — дальше всё просто." : "Step 1 of 2. Pick a ready profile — the rest is simple.", 12, VortexUi.TEXT_DIM, false);
        page.addView(intro, VortexUi.lp(c, -2, -2, 0, 0, 4, 0, 12));

        String[] names = ru ? new String[]{"Совместимость", "Баланс", "Производительность"} : new String[]{"Compatibility", "Balanced", "Performance"};
        String[] desc = ru
            ? new String[]{"Для старых игр и нестабильных запусков. Максимум надёжности.", "Рекомендуется для начала: компромисс скорости и стабильности.", "Более быстрые настройки. В некоторых играх возможны сбои."}
            : new String[]{"For older games and unstable launches. Reliability first.", "Recommended start: a balance of speed and stability.", "Faster settings. Some games may be less stable."};
        String[] icons = {"◈", "◆", "⚡"};

        LinearLayout row = new LinearLayout(c);
        row.setOrientation(LinearLayout.HORIZONTAL);
        for (int i = 0; i < 3; i++) {
            final int ix = i;
            LinearLayout card = new LinearLayout(c);
            card.setOrientation(LinearLayout.VERTICAL);
            int p = VortexUi.dp(c, 12);
            card.setPadding(p, p, p, p);
            card.addView(VortexUi.text(c, icons[i] + " " + names[i], 14, VortexUi.TEXT, true));
            card.addView(VortexUi.text(c, desc[i], 11, VortexUi.TEXT_DIM, false), VortexUi.lp(c, -2, -2, 0, 0, 6, 0, 0));
            card.setOnClickListener(v -> choose(ix));
            cards[i] = card;
            row.addView(card, VortexUi.lp(c, 0, -2, 1, i > 0 ? 8 : 0, 0, 0, 0));
        }
        page.addView(row);
        choose(selected);

        LinearLayout footer = new LinearLayout(c);
        footer.setOrientation(LinearLayout.HORIZONTAL);
        footer.setGravity(Gravity.CENTER_VERTICAL);
        footer.setBackgroundColor(Color.rgb(12, 10, 28));
        int fp = VortexUi.dp(c, 10);
        footer.setPadding(fp, fp, fp, fp);
        footer.addView(VortexUi.button(c, ru ? "Назад" : "Back", false, v -> getParentFragmentManager().popBackStack()), VortexUi.lp(c, -2, -2, 0, 0, 0, 8, 0));
        footer.addView(VortexUi.button(c, ru ? "Продолжить  →" : "Continue  →", true, v -> {
            if (!RootFS.find(requireContext()).isValid()) return;
            String preset = selected == 0 ? Box64Preset.STABILITY : (selected == 2 ? Box64Preset.PERFORMANCE : Box64Preset.INTERMEDIATE);
            PreferenceManager.getDefaultSharedPreferences(requireContext()).edit().putString("box64_preset", preset).apply();
            getParentFragmentManager().beginTransaction().addToBackStack(null).replace(R.id.FLFragmentContainer, new VortexContainerSetupFragment()).commit();
        }), VortexUi.lp(c, 0, -2, 1, 0, 0, 0, 0));
        root.addView(footer, new LinearLayout.LayoutParams(-1, -2));
        return root;
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle out) {
        out.putInt("vortex_profile", selected);
        super.onSaveInstanceState(out);
    }
}
