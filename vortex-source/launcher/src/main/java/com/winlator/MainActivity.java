package com.winlator;

import android.Manifest;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.preference.PreferenceManager;

import com.winlator.core.AppUtils;
import com.winlator.core.Callback;
import com.winlator.core.LocaleHelper;
import com.winlator.core.PreloaderDialog;
import com.winlator.xenvironment.RootFSInstaller;

/**
 * Darkstone Vortex host activity. Replaces upstream MainActivity wholesale (no text patching):
 * compact scrollable left icon rail, immersive landscape shell, seven real sections, EN/RU switch.
 * Public API used by upstream fragments is preserved.
 */
public class MainActivity extends AppCompatActivity {
    public static final boolean DEBUG_MODE = false;
    public static final @IntRange(from = 1, to = 19) byte CONTAINER_PATTERN_COMPRESSION_LEVEL = 9;
    public static final byte PERMISSION_WRITE_EXTERNAL_STORAGE_REQUEST_CODE = 1;
    public static final byte OPEN_FILE_REQUEST_CODE = 2;
    public static final byte EDIT_INPUT_CONTROLS_REQUEST_CODE = 3;
    public static final byte OPEN_DIRECTORY_REQUEST_CODE = 4;

    public static final int SECTION_DASHBOARD = 0;
    public static final int SECTION_CONTAINERS = 1;
    public static final int SECTION_LIBRARY = 2;
    public static final int SECTION_GRAPHICS = 3;
    public static final int SECTION_INPUT = 4;
    public static final int SECTION_SETTINGS = 5;
    public static final int SECTION_ABOUT = 6;
    private static final String[] SECTION_TITLES = {"Dashboard", "Containers", "Game Library", "Graphics & Drivers", "Input & Controls", "Settings", "About Darkstone Vortex"};
    private static final String[] SECTION_GLYPHS = {"⌂", "▣", "▶", "◆", "⌁", "⚙", "i"};
    private static final String[] SECTION_SHORT = {"Home", "Containers", "Library", "Graphics", "Controls", "Settings", "About"};

    public final PreloaderDialog preloaderDialog = new PreloaderDialog(this);
    private boolean editInputControls = false;
    private int selectedProfileId;
    private Callback<Uri> openFileCallback;
    private SharedPreferences preferences;
    private Fragment currentFragment;
    private int currentSection = -1;
    private TextView langButton;
    private final LinearLayout[] navItems = new LinearLayout[SECTION_TITLES.length];
    private final TextView[] navGlyphs = new TextView[SECTION_TITLES.length];
    private final TextView[] navLabels = new TextView[SECTION_TITLES.length];

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        AppUtils.setActivityTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.vortex_main_activity);
        applyImmersive();
        if (!getSharedPreferences("vortex_ui", 0).contains("russian")) VortexUi.setRussian(this, VortexUi.isRussian(this));

        setSupportActionBar(findViewById(R.id.VortexToolbar));
        ActionBar actionBar = getSupportActionBar();
        preferences = PreferenceManager.getDefaultSharedPreferences(this);

        Intent intent = getIntent();
        editInputControls = intent.getBooleanExtra("edit_input_controls", false);
        if (editInputControls) {
            selectedProfileId = intent.getIntExtra("selected_profile_id", 0);
            findViewById(R.id.VortexSidebar).setVisibility(View.GONE);
            actionBar.setDisplayHomeAsUpEnabled(true);
            actionBar.setHomeAsUpIndicator(R.drawable.icon_action_bar_back);
            openSection(SECTION_INPUT);
        }
        else {
            actionBar.setDisplayHomeAsUpEnabled(false);
            buildSidebar();
            addLanguageButton();
            boolean showShortcutsFirst = preferences.getBoolean("show_shortcuts_first", false);
            int selectedMenuItemId = intent.getIntExtra("selected_menu_item_id", 0);
            int section = SECTION_DASHBOARD;
            if (selectedMenuItemId == R.id.menu_item_containers) section = SECTION_CONTAINERS;
            else if (selectedMenuItemId == R.id.menu_item_shortcuts) section = SECTION_LIBRARY;
            else if (selectedMenuItemId == R.id.menu_item_input_controls) section = SECTION_INPUT;
            else if (selectedMenuItemId == R.id.menu_item_settings) section = SECTION_SETTINGS;
            else if (selectedMenuItemId == R.id.menu_item_about) section = SECTION_ABOUT;
            else if (showShortcutsFirst) section = SECTION_LIBRARY;
            openSection(section);
            if (!requestAppPermissions()) RootFSInstaller.installIfNeeded(this);

            int containerId = intent.getIntExtra("container_id", 0);
            String startPath = intent.getStringExtra("start_path");
            if (containerId > 0 && startPath != null) {
                showFragment(new ContainerFileManagerFragment(containerId, startPath));
            }
        }
    }

    private void applyImmersive() {
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION |
            View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION | View.SYSTEM_UI_FLAG_FULLSCREEN |
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) applyImmersive();
    }

    private void buildSidebar() {
        LinearLayout nav = findViewById(R.id.VortexSidebarNav);
        nav.removeAllViews();
        for (int i = 0; i < SECTION_TITLES.length; i++) {
            final int section = i;
            LinearLayout item = new LinearLayout(this);
            item.setOrientation(LinearLayout.VERTICAL);
            item.setGravity(Gravity.CENTER_HORIZONTAL);
            int v = VortexUi.dp(this, 5);
            item.setPadding(0, v, 0, v);
            TextView glyph = VortexUi.text(this, SECTION_GLYPHS[i], 18, VortexUi.TEXT_DIM, true);
            glyph.setGravity(Gravity.CENTER);
            TextView label = VortexUi.text(this, SECTION_SHORT[i], 9, VortexUi.TEXT_DIM, true);
            label.setGravity(Gravity.CENTER);
            label.setMaxLines(1);
            item.addView(glyph, new LinearLayout.LayoutParams(-1, -2));
            item.addView(label, new LinearLayout.LayoutParams(-1, -2));
            item.setOnClickListener(x -> openSection(section));
            nav.addView(item, VortexUi.lp(this, -1, -2, 0, 0, 0, 0, 3));
            navItems[i] = item;
            navGlyphs[i] = glyph;
            navLabels[i] = label;
        }
        try {
            String version = getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
            ((TextView)findViewById(R.id.VortexVersion)).setText("v" + version);
        }
        catch (PackageManager.NameNotFoundException e) {}
    }

    private void addLanguageButton() {
        LinearLayout sidebar = findViewById(R.id.VortexSidebar);
        langButton = VortexUi.text(this, "", 11, VortexUi.CYAN, true);
        langButton.setGravity(Gravity.CENTER);
        int h = VortexUi.dp(this, 10), v = VortexUi.dp(this, 4);
        langButton.setPadding(h, v, h, v);
        langButton.setBackground(VortexUi.shape(this, VortexUi.PRIMARY, VortexUi.STROKE, 10));
        langButton.setText(VortexUi.isRussian(this) ? "EN" : "RU");
        langButton.setOnClickListener(x -> {
            VortexUi.setRussian(this, !VortexUi.isRussian(this));
            langButton.setText(VortexUi.isRussian(this) ? "EN" : "RU");
            buildSidebar();
            openSection(currentSection < 0 ? SECTION_DASHBOARD : currentSection);
        });
        sidebar.addView(langButton, sidebar.getChildCount() - 1, VortexUi.lp(this, -2, -2, 0, 0, 4, 0, 4));
    }

    private void updateSidebar() {
        for (int i = 0; i < navItems.length; i++) {
            if (navItems[i] == null) continue;
            boolean selected = i == currentSection;
            navGlyphs[i].setTextColor(selected ? VortexUi.CYAN : VortexUi.TEXT_DIM);
            navLabels[i].setTextColor(selected ? VortexUi.TEXT : VortexUi.TEXT_DIM);
            navItems[i].setBackground(selected ? VortexUi.shape(this, VortexUi.PRIMARY, VortexUi.STROKE, 12) : null);
        }
    }

    public void openSection(int section) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        if (fragmentManager.getBackStackEntryCount() > 0) {
            fragmentManager.popBackStack(null, FragmentManager.POP_BACK_STACK_INCLUSIVE);
        }

        Fragment fragment;
        switch (section) {
            case SECTION_CONTAINERS:
                preferences.edit().putBoolean("show_shortcuts_first", false).apply();
                fragment = new VortexContainersFragment();
                break;
            case SECTION_LIBRARY:
                preferences.edit().putBoolean("show_shortcuts_first", true).apply();
                fragment = new VortexLauncherFragment();
                break;
            case SECTION_GRAPHICS:
                fragment = VortexHubFragment.create("graphics");
                break;
            case SECTION_INPUT:
                fragment = new InputControlsFragment(selectedProfileId);
                break;
            case SECTION_SETTINGS:
                fragment = new SettingsFragment();
                break;
            case SECTION_ABOUT:
                fragment = VortexHubFragment.create("about");
                break;
            default:
                section = SECTION_DASHBOARD;
                fragment = new VortexDashboardFragment();
        }

        currentSection = section;
        ActionBar actionBar = getSupportActionBar();
        if (actionBar != null) actionBar.setTitle(VortexUi.tr(this, SECTION_TITLES[section]));
        showFragment(fragment);
        updateSidebar();
    }

    public void showFragment(Fragment fragment) {
        getSupportFragmentManager().beginTransaction()
            .replace(R.id.FLFragmentContainer, fragment)
            .commit();
        currentFragment = fragment;
    }

    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(LocaleHelper.setSystemLocale(newBase));
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == PERMISSION_WRITE_EXTERNAL_STORAGE_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                RootFSInstaller.installIfNeeded(this);
            }
            else finish();
        }
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == MainActivity.OPEN_FILE_REQUEST_CODE && resultCode == Activity.RESULT_OK) {
            if (openFileCallback != null) {
                openFileCallback.call(data.getData());
                openFileCallback = null;
            }
        }
    }

    @Override
    public void onConfigurationChanged(@NonNull Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        if ((newConfig.orientation == Configuration.ORIENTATION_LANDSCAPE ||
            newConfig.orientation == Configuration.ORIENTATION_PORTRAIT) && currentFragment instanceof BaseFileManagerFragment) {
            ((BaseFileManagerFragment)currentFragment).onOrientationChanged();
        }
    }

    @Override
    public void onBackPressed() {
        if (currentFragment instanceof BaseFileManagerFragment && currentFragment.isVisible()) {
            if (((BaseFileManagerFragment)currentFragment).onBackPressed()) return;
        }
        if (editInputControls) {
            setResult(RESULT_OK);
            finish();
            return;
        }
        if (getSupportFragmentManager().getBackStackEntryCount() > 0) {
            getSupportFragmentManager().popBackStack();
            return;
        }
        if (currentSection != SECTION_DASHBOARD) openSection(SECTION_DASHBOARD);
        else finish();
    }

    public void setOpenFileCallback(Callback<Uri> openFileCallback) {
        this.openFileCallback = openFileCallback;
    }

    private boolean requestAppPermissions() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED &&
            ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED) return false;

        String[] permissions = new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE, Manifest.permission.READ_EXTERNAL_STORAGE};
        ActivityCompat.requestPermissions(this, permissions, PERMISSION_WRITE_EXTERNAL_STORAGE_REQUEST_CODE);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == R.id.menu_item_add ||
            itemId == R.id.menu_item_home ||
            itemId == R.id.menu_item_view_style ||
            itemId == R.id.menu_item_new_folder) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (editInputControls) {
            setResult(RESULT_OK);
            finish();
        }
        else if (currentFragment instanceof BaseFileManagerFragment) {
            ((BaseFileManagerFragment)currentFragment).onOptionsMenuClicked();
        }
        return true;
    }
}
