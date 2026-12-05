package com.winlator;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.StatFs;
import android.text.format.Formatter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.winlator.container.Container;
import com.winlator.container.ContainerManager;

import java.util.ArrayList;

/** Dashboard: every value shown here is read from the real app state. */
public class VortexDashboardFragment extends Fragment {
    @Override
    public void onResume() {
        super.onResume();
        androidx.appcompat.app.ActionBar bar = ((AppCompatActivity)requireActivity()).getSupportActionBar();
        if (bar != null) bar.setTitle("Dashboard");
    }

    private LinearLayout stat(Context c, String label, String value) {
        LinearLayout card = VortexUi.card(c);
        card.addView(VortexUi.text(c, label, 12, VortexUi.TEXT_DIM, false));
        card.addView(VortexUi.text(c, value, 20, VortexUi.CYAN, true));
        return card;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, @Nullable Bundle state) {
        final Context c = requireContext();
        final MainActivity activity = (MainActivity)requireActivity();
        VortexUi.installCrashLogger(c);
        ScrollView scroll = new ScrollView(c);
        scroll.setFillViewport(true);
        final LinearLayout root = new LinearLayout(c);
        root.setOrientation(LinearLayout.VERTICAL);
        int pad = VortexUi.dp(c, 20);
        root.setPadding(pad, pad, pad, pad);
        scroll.addView(root, new ViewGroup.LayoutParams(-1, -2));

        final String crash = VortexUi.readLastCrash(c);
        if (crash != null) {
            final LinearLayout box = VortexUi.card(c);
            box.addView(VortexUi.text(c, "The app crashed last time", 15, 0xFFFF6B6B, true));
            box.addView(VortexUi.text(c, crash.length() > 1400 ? crash.substring(0, 1400) : crash, 10, VortexUi.TEXT_DIM, false));
            LinearLayout btns = new LinearLayout(c);
            btns.addView(VortexUi.button(c, "Copy report", true, v -> {
                ClipboardManager cm = (ClipboardManager)c.getSystemService(Context.CLIPBOARD_SERVICE);
                cm.setPrimaryClip(ClipData.newPlainText("crash", crash));
                Toast.makeText(c, "Copied", Toast.LENGTH_SHORT).show();
            }));
            btns.addView(VortexUi.button(c, "Dismiss", false, v -> {
                VortexUi.clearLastCrash(c);
                root.removeView(box);
            }), VortexUi.lp(c, -2, -2, 0, 8, 0, 0, 0));
            box.addView(btns, VortexUi.lp(c, -2, -2, 0, 0, 10, 0, 0));
            root.addView(box, VortexUi.lp(c, -1, -2, 0, 0, 0, 0, 14));
        }

        root.addView(VortexUi.text(c, "Welcome to Darkstone Vortex", 24, VortexUi.TEXT, true));
        root.addView(VortexUi.text(c, "Windows Gaming Environment for Android", 14, VortexUi.TEXT_DIM, false));

        ArrayList<Container> containers = new ArrayList<>();
        try { containers = new ContainerManager(c).getContainers(); } catch (Exception e) {}

        String version = "-";
        try { version = c.getPackageManager().getPackageInfo(c.getPackageName(), 0).versionName; }
        catch (PackageManager.NameNotFoundException e) {}
        String storage = "-";
        try {
            StatFs fs = new StatFs(c.getFilesDir().getAbsolutePath());
            storage = Formatter.formatFileSize(c, fs.getAvailableBytes()) + " free of " + Formatter.formatFileSize(c, fs.getTotalBytes());
        } catch (Exception e) {}

        LinearLayout stats = new LinearLayout(c);
        stats.setOrientation(LinearLayout.HORIZONTAL);
        stats.addView(stat(c, "Containers", String.valueOf(containers.size())), VortexUi.lp(c, 0, -2, 1, 0, 16, 8, 0));
        stats.addView(stat(c, "Storage", storage), VortexUi.lp(c, 0, -2, 2, 8, 16, 8, 0));
        stats.addView(stat(c, "Version", version), VortexUi.lp(c, 0, -2, 1, 8, 16, 0, 0));
        root.addView(stats);

        root.addView(VortexUi.text(c, "Your containers", 16, VortexUi.TEXT, true), VortexUi.lp(c, -2, -2, 0, 0, 20, 0, 8));
        if (containers.isEmpty()) {
            LinearLayout empty = VortexUi.card(c);
            empty.addView(VortexUi.text(c, "No containers yet. Create one to start running Windows games.", 14, VortexUi.TEXT_DIM, false));
            empty.addView(VortexUi.button(c, "Open Containers", true, v -> activity.openSection(MainActivity.SECTION_CONTAINERS)), VortexUi.lp(c, -2, -2, 0, 0, 12, 0, 0));
            root.addView(empty);
        }
        else {
            int shown = Math.min(4, containers.size());
            for (int i = 0; i < shown; i++) {
                final Container container = containers.get(i);
                LinearLayout row = VortexUi.card(c);
                row.setOrientation(LinearLayout.HORIZONTAL);
                row.setGravity(android.view.Gravity.CENTER_VERTICAL);
                row.addView(VortexUi.text(c, container.getName(), 15, VortexUi.TEXT, true), VortexUi.lp(c, 0, -2, 1, 0, 0, 0, 0));
                row.addView(VortexUi.button(c, "Launch", true, v -> {
                    Intent intent = new Intent(activity, XServerDisplayActivity.class);
                    intent.putExtra("container_id", container.id);
                    activity.startActivity(intent);
                }));
                root.addView(row, VortexUi.lp(c, -1, -2, 0, 0, 0, 0, 8));
            }
        }

        root.addView(VortexUi.text(c, "Shortcuts", 16, VortexUi.TEXT, true), VortexUi.lp(c, -2, -2, 0, 0, 12, 0, 8));
        LinearLayout actions = new LinearLayout(c);
        actions.setOrientation(LinearLayout.HORIZONTAL);
        String[] names = {"Containers", "Game Library", "Input & Controls", "Settings"};
        final int[] sections = {MainActivity.SECTION_CONTAINERS, MainActivity.SECTION_LIBRARY, MainActivity.SECTION_INPUT, MainActivity.SECTION_SETTINGS};
        for (int i = 0; i < names.length; i++) {
            final int section = sections[i];
            actions.addView(VortexUi.button(c, names[i], false, v -> activity.openSection(section)), VortexUi.lp(c, 0, -2, 1, i == 0 ? 0 : 6, 0, 6, 0));
        }
        root.addView(actions);
        return scroll;
    }
}
