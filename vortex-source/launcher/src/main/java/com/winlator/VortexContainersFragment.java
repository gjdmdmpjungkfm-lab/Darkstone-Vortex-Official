package com.winlator;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.ScrollView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.winlator.container.Container;
import com.winlator.container.ContainerManager;
import com.winlator.contentdialog.ContentDialog;
import com.winlator.xenvironment.RootFS;

import java.util.ArrayList;

/** Containers section. Navigation lives in the global sidebar; no nested rails. */
public class VortexContainersFragment extends Fragment {
    private ContainerManager manager;
    private LinearLayout cards;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, @Nullable Bundle state) {
        final Context c = requireContext();
        VortexUi.installCrashLogger(c);
        manager = new ContainerManager(c);
        LinearLayout content = new LinearLayout(c);
        content.setOrientation(LinearLayout.VERTICAL);
        int p = VortexUi.dp(c, 20);
        content.setPadding(p, p, p, p);

        LinearLayout top = new LinearLayout(c);
        top.setGravity(Gravity.CENTER_VERTICAL);
        LinearLayout titles = new LinearLayout(c);
        titles.setOrientation(LinearLayout.VERTICAL);
        titles.addView(VortexUi.text(c, "Your environments", 22, VortexUi.TEXT, true));
        titles.addView(VortexUi.text(c, "Each container is a separate Windows setup.", 13, VortexUi.TEXT_DIM, false));
        top.addView(titles, VortexUi.lp(c, 0, -2, 1, 0, 0, 0, 0));
        boolean ru = VortexUi.isRussian(c);
        top.addView(VortexUi.button(c, ru ? "Запуск .exe" : "Run .exe", false, v -> openRunExe()), VortexUi.lp(c, -2, -2, 0, 0, 0, 8, 0));
        top.addView(VortexUi.button(c, "+ New container", true, v -> create()));
        content.addView(top);

        ScrollView scroll = new ScrollView(c);
        scroll.setVerticalScrollBarEnabled(false);
        cards = new LinearLayout(c);
        cards.setOrientation(LinearLayout.VERTICAL);
        scroll.addView(cards);
        content.addView(scroll, VortexUi.lp(c, -1, 0, 1, 0, 14, 0, 0));
        refresh();
        return content;
    }

    private void openRunExe() {
        getParentFragmentManager().beginTransaction().addToBackStack(null)
            .replace(R.id.FLFragmentContainer, new VortexRunExeFragment()).commit();
    }

    private void create() {
        if (!RootFS.find(requireContext()).isValid()) return;
        getParentFragmentManager().beginTransaction().addToBackStack(null)
            .replace(R.id.FLFragmentContainer, new VortexContainerWizardFragment()).commit();
    }

    private void refresh() {
        if (cards == null || getContext() == null) return;
        Context c = requireContext();
        cards.removeAllViews();
        ArrayList<Container> list = manager.getContainers();
        if (list.isEmpty()) {
            LinearLayout empty = VortexUi.card(c);
            empty.addView(VortexUi.text(c, "No containers yet", 18, VortexUi.TEXT, true));
            empty.addView(VortexUi.text(c, "Create your first environment to start adding Windows games.", 13, VortexUi.TEXT_DIM, false), VortexUi.lp(c, -2, -2, 0, 0, 6, 0, 0));
            empty.addView(VortexUi.button(c, "Create container", true, v -> create()), VortexUi.lp(c, -2, -2, 0, 0, 14, 0, 0));
            cards.addView(empty);
            return;
        }
        float widthDp = getResources().getDisplayMetrics().widthPixels / getResources().getDisplayMetrics().density;
        int columns = Math.max(1, Math.min(3, (int)((widthDp - 280) / 270)));
        for (int i = 0; i < list.size(); i += columns) {
            LinearLayout line = new LinearLayout(c);
            cards.addView(line, VortexUi.lp(c, -1, -2, 0, 0, 0, 0, 10));
            for (int j = 0; j < columns; j++) {
                if (i + j >= list.size()) {
                    line.addView(new View(c), new LinearLayout.LayoutParams(0, 1, 1));
                    continue;
                }
                line.addView(card(list.get(i + j)), VortexUi.lp(c, 0, -2, 1, j > 0 ? 10 : 0, 0, 0, 0));
            }
        }
    }

    private View card(final Container item) {
        Context c = requireContext();
        LinearLayout box = VortexUi.card(c);
        box.addView(VortexUi.text(c, item.getName(), 16, VortexUi.TEXT, true));
        box.addView(VortexUi.button(c, "▶  Launch", true, v -> {
            try {
                Intent intent = new Intent(requireActivity(), XServerDisplayActivity.class);
                intent.putExtra("container_id", item.id);
                startActivity(intent);
            }
            catch (Exception e) {
                Toast.makeText(requireContext(), String.valueOf(e.getMessage()), Toast.LENGTH_LONG).show();
            }
        }), VortexUi.lp(c, -1, -2, 0, 0, 12, 0, 0));
        LinearLayout actions = new LinearLayout(c);
        actions.addView(VortexUi.button(c, "Settings", false, v ->
            ((MainActivity)requireActivity()).showFragment(new VortexContainerEditFragment(item.id))), VortexUi.lp(c, 0, -2, 1, 0, 0, 4, 0));
        actions.addView(VortexUi.button(c, "Files", false, v ->
            ((MainActivity)requireActivity()).showFragment(new ContainerFileManagerFragment(item.id))), VortexUi.lp(c, 0, -2, 1, 4, 0, 4, 0));
        actions.addView(VortexUi.button(c, "⋮", false, v -> menu(v, item)), VortexUi.lp(c, -2, -2, 0, 4, 0, 0, 0));
        box.addView(actions, VortexUi.lp(c, -1, -2, 0, 0, 8, 0, 0));
        return box;
    }

    private void menu(View anchor, final Container item) {
        PopupMenu m = new PopupMenu(requireContext(), anchor);
        m.getMenu().add("Duplicate").setOnMenuItemClickListener(it -> {
            ContentDialog.confirm(requireContext(), R.string.do_you_want_to_duplicate_this_container, () -> manager.duplicateContainerAsync(item, this::refresh));
            return true;
        });
        m.getMenu().add("Remove").setOnMenuItemClickListener(it -> {
            ContentDialog.confirm(requireContext(), R.string.do_you_want_to_remove_this_container, () -> manager.removeContainerAsync(item, this::refresh));
            return true;
        });
        m.show();
    }
}
