package com.winlator;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

/** Shared Vortex-styled screen used for Graphics & Drivers and About. */
public class VortexHubFragment extends Fragment {
    public static VortexHubFragment create(String kind) {
        VortexHubFragment f = new VortexHubFragment();
        Bundle args = new Bundle();
        args.putString("kind", kind);
        f.setArguments(args);
        return f;
    }

    private void item(Context c, LinearLayout root, String title, String desc, View.OnClickListener action, String actionLabel) {
        LinearLayout card = VortexUi.card(c);
        card.addView(VortexUi.text(c, title, 16, VortexUi.TEXT, true));
        card.addView(VortexUi.text(c, desc, 13, VortexUi.TEXT_DIM, false), VortexUi.lp(c, -2, -2, 0, 0, 4, 0, 0));
        if (action != null) card.addView(VortexUi.button(c, actionLabel, true, action), VortexUi.lp(c, -2, -2, 0, 0, 10, 0, 0));
        root.addView(card, VortexUi.lp(c, -1, -2, 0, 0, 0, 0, 10));
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, @Nullable Bundle state) {
        final Context c = requireContext();
        final MainActivity activity = (MainActivity)requireActivity();
        boolean about = "about".equals(getArguments() != null ? getArguments().getString("kind") : null);
        String title = about ? "About Darkstone Vortex" : "Graphics & Drivers";
        ((AppCompatActivity)activity).getSupportActionBar().setTitle(title);

        ScrollView scroll = new ScrollView(c);
        LinearLayout root = new LinearLayout(c);
        root.setOrientation(LinearLayout.VERTICAL);
        int pad = VortexUi.dp(c, 20);
        root.setPadding(pad, pad, pad, pad);
        scroll.addView(root, new ViewGroup.LayoutParams(-1, -2));
        root.addView(VortexUi.text(c, title, 24, VortexUi.TEXT, true), VortexUi.lp(c, -2, -2, 0, 0, 0, 0, 12));

        if (about) {
            String version = "-";
            try { version = c.getPackageManager().getPackageInfo(c.getPackageName(), 0).versionName; }
            catch (PackageManager.NameNotFoundException e) {}
            item(c, root, "DARKSTONE VORTEX", "Windows Gaming Environment for Android. Version " + version + ".", null, null);
            item(c, root, "Engine", "Built on Winlator v11.2.0 by brunodev85. Upstream licenses and notices are preserved; see the project's THIRD_PARTY documentation.", null, null);
            item(c, root, "Independent project", "Darkstone Vortex installs next to the original Winlator and is not an official Winlator release.", null, null);
        }
        else {
            item(c, root, "Container graphics", "Graphics driver, DX wrapper and video memory are configured per container.",
                v -> activity.openSection(MainActivity.SECTION_CONTAINERS), "Open Containers");
            item(c, root, "Components and presets", "Manage installed components and global presets in Settings.",
                v -> activity.openSection(MainActivity.SECTION_SETTINGS), "Open Settings");
        }
        return scroll;
    }
}
