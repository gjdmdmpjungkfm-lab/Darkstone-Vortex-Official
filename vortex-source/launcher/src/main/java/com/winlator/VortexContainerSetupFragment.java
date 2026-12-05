package com.winlator;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.preference.PreferenceManager;

import com.winlator.box64.Box64Preset;
import com.winlator.container.Container;
import com.winlator.container.ContainerManager;
import com.winlator.container.DXWrapperPicker;
import com.winlator.container.GraphicsDriverPicker;
import com.winlator.container.GraphicsDrivers;
import com.winlator.core.PreloaderDialog;
import com.winlator.core.WineInfo;
import com.winlator.core.WineInstaller;
import com.winlator.core.WineRegistryEditor;
import com.winlator.core.WineThemeManager;
import com.winlator.widget.FrameRating;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.File;
import java.util.ArrayList;

/**
 * Simple container creation screen. Only the choices a beginner needs are shown;
 * everything else is produced by the SAME pickers the original screen uses (inflated off-screen),
 * so graphics/DX wrapper configs are identical to a container made on the original screen.
 * "Advanced settings" opens the original full screen.
 */
public class VortexContainerSetupFragment extends Fragment {
    private static final String[] SIZES = {"800x600", "1280x720", "1920x1080"};
    private final int[] sizeSel = {1};
    private final int[] wineSel = {0};
    private EditText etName;
    private ContainerManager manager;
    private PreloaderDialog preloader;
    private ArrayList<WineInfo> wineInfos = new ArrayList<>();
    private boolean ru;

    private String tr(String en, String rus) { return ru ? rus : en; }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        preloader = new PreloaderDialog(getActivity());
    }

    @Override
    public void onResume() {
        super.onResume();
        androidx.appcompat.app.ActionBar bar = ((AppCompatActivity)requireActivity()).getSupportActionBar();
        if (bar != null) bar.setTitle(tr("New container", "Новый контейнер"));
    }

    private void style(LinearLayout[] cards, int selected, Context c) {
        for (int i = 0; i < cards.length; i++) {
            cards[i].setBackground(VortexUi.shape(c, VortexUi.SURFACE, i == selected ? VortexUi.CYAN : VortexUi.STROKE, 14));
        }
    }

    private LinearLayout choices(final Context c, String[] titles, String[] subs, final int[] sel) {
        LinearLayout row = new LinearLayout(c);
        row.setOrientation(LinearLayout.HORIZONTAL);
        final LinearLayout[] cards = new LinearLayout[titles.length];
        for (int i = 0; i < titles.length; i++) {
            final int ix = i;
            LinearLayout card = new LinearLayout(c);
            card.setOrientation(LinearLayout.VERTICAL);
            int p = VortexUi.dp(c, 10);
            card.setPadding(p, p, p, p);
            card.addView(VortexUi.text(c, titles[i], 13, VortexUi.TEXT, true));
            if (subs != null) card.addView(VortexUi.text(c, subs[i], 11, VortexUi.TEXT_DIM, false), VortexUi.lp(c, -2, -2, 0, 0, 4, 0, 0));
            card.setOnClickListener(v -> { sel[0] = ix; style(cards, sel[0], c); });
            cards[i] = card;
            row.addView(card, VortexUi.lp(c, 0, -2, 1, i > 0 ? 8 : 0, 0, 0, 0));
        }
        style(cards, sel[0], c);
        return row;
    }

    private TextView label(Context c, String s) {
        return VortexUi.text(c, s, 14, VortexUi.CYAN, true);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, @Nullable Bundle state) {
        final Context c = requireContext();
        ru = VortexUi.isRussian(c);
        manager = new ContainerManager(c);
        wineInfos = WineInstaller.getInstalledWineInfos(c);
        sizeSel[0] = 1;
        for (int i = 0; i < SIZES.length; i++) if (SIZES[i].equals(Container.DEFAULT_SCREEN_SIZE)) sizeSel[0] = i;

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

        page.addView(VortexUi.text(c, tr("Almost done", "Почти готово"), 20, VortexUi.TEXT, true));
        page.addView(VortexUi.text(c, tr("Two quick choices. Everything else is already set up for you.", "Два простых выбора. Остальное уже настроено за вас."), 12, VortexUi.TEXT_DIM, false), VortexUi.lp(c, -2, -2, 0, 0, 4, 0, 14));

        page.addView(label(c, tr("1. Name", "1. Название")));
        etName = new EditText(c);
        etName.setSingleLine(true);
        etName.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_CAP_SENTENCES);
        etName.setTextSize(15);
        etName.setTextColor(VortexUi.TEXT);
        etName.setText(getString(R.string.container) + "-" + manager.getNextContainerId());
        int h = VortexUi.dp(c, 14);
        etName.setPadding(h, 0, h, 0);
        etName.setBackground(VortexUi.shape(c, VortexUi.SURFACE, VortexUi.STROKE, 12));
        page.addView(etName, VortexUi.lp(c, -1, VortexUi.dp(c, 44), 0, 0, 6, 0, 14));

        page.addView(label(c, tr("2. Picture quality", "2. Качество картинки")));
        String[] qTitles = ru ? new String[]{"Лёгкое · 800×600", "Стандарт · 1280×720", "Высокое · 1920×1080"} : new String[]{"Light · 800×600", "Standard · 1280×720", "High · 1920×1080"};
        String[] qSubs = ru ? new String[]{"Для слабых телефонов", "Рекомендуем для начала", "Чётче, но тяжёлая нагрузка"} : new String[]{"For weaker phones", "Recommended to start", "Sharper but heavier"};
        page.addView(choices(c, qTitles, qSubs, sizeSel), VortexUi.lp(c, -1, -2, 0, 0, 6, 0, 14));

        if (wineInfos.size() > 1) {
            page.addView(label(c, tr("3. Wine version", "3. Версия Wine")));
            String[] wTitles = new String[wineInfos.size()];
            for (int i = 0; i < wTitles.length; i++) wTitles[i] = wineInfos.get(i).toString();
            page.addView(choices(c, wTitles, null, wineSel), VortexUi.lp(c, -1, -2, 0, 0, 6, 0, 14));
        }

        LinearLayout info = VortexUi.card(c);
        info.addView(VortexUi.text(c, tr("Already set up for you", "Уже настроено"), 13, VortexUi.TEXT, true));
        String summary = tr("Graphics: ", "Графика: ") + GraphicsDrivers.getDefaultDriver(c) + "   ·   DirectX: " + Container.DEFAULT_DXWRAPPER + "   ·   " + tr("Audio: ", "Звук: ") + Container.DEFAULT_AUDIO_DRIVER;
        info.addView(VortexUi.text(c, summary, 12, VortexUi.TEXT_DIM, false), VortexUi.lp(c, -2, -2, 0, 0, 4, 0, 0));
        info.addView(VortexUi.text(c, tr("You can change anything later: Containers → Settings.", "Всё можно изменить позже: Контейнеры → Настройки."), 12, VortexUi.TEXT_DIM, false), VortexUi.lp(c, -2, -2, 0, 0, 4, 0, 0));
        page.addView(info);

        LinearLayout footer = new LinearLayout(c);
        footer.setOrientation(LinearLayout.HORIZONTAL);
        footer.setGravity(Gravity.CENTER_VERTICAL);
        footer.setBackgroundColor(Color.rgb(12, 10, 28));
        int fp = VortexUi.dp(c, 10);
        footer.setPadding(fp, fp, fp, fp);
        footer.addView(VortexUi.button(c, tr("Back", "Назад"), false, v -> getParentFragmentManager().popBackStack()), VortexUi.lp(c, -2, -2, 0, 0, 0, 8, 0));
        footer.addView(VortexUi.button(c, tr("Advanced", "Расширенные"), false, v ->
            getParentFragmentManager().beginTransaction().addToBackStack(null).replace(R.id.FLFragmentContainer, new ContainerDetailFragment()).commit()), VortexUi.lp(c, -2, -2, 0, 0, 0, 8, 0));
        footer.addView(VortexUi.button(c, tr("Create container", "Создать контейнер"), true, v -> createContainer()), VortexUi.lp(c, 0, -2, 1, 0, 0, 0, 0));
        root.addView(footer, new LinearLayout.LayoutParams(-1, -2));
        return root;
    }

    private void createContainer() {
        final Context c = requireContext();
        String name = etName.getText().toString().trim();
        if (name.isEmpty()) name = getString(R.string.container) + "-" + manager.getNextContainerId();
        byte hudMode = (byte)FrameRating.Mode.DISABLED.ordinal();
        byte startupSelection = (byte)Container.STARTUP_SELECTION_ESSENTIAL;

        // Same default graphics / DX wrapper configuration the original screen would produce.
        String graphicsDriver = GraphicsDrivers.getDefaultDriver(c);
        String graphicsDriverConfig = "";
        String dxwrapper = Container.DEFAULT_DXWRAPPER;
        String dxwrapperConfig = "";
        try {
            View hidden = LayoutInflater.from(c).inflate(R.layout.container_detail_fragment, null, false);
            GraphicsDriverPicker graphicsDriverPicker = new GraphicsDriverPicker(hidden.findViewById(R.id.LLGraphicsDriver), graphicsDriver, "");
            DXWrapperPicker dxwrapperPicker = new DXWrapperPicker(hidden.findViewById(R.id.LLDXWrapper), graphicsDriverPicker, dxwrapper, "");
            graphicsDriver = graphicsDriverPicker.getGraphicsDriver();
            graphicsDriverConfig = graphicsDriverPicker.getGraphicsDriverConfig();
            dxwrapper = dxwrapperPicker.getDXWrapper();
            dxwrapperConfig = dxwrapperPicker.getDXWrapperConfig();
        }
        catch (Throwable e) {}

        JSONObject data = new JSONObject();
        try {
            data.put("name", name);
            data.put("screenSize", SIZES[sizeSel[0]]);
            data.put("envVars", Container.DEFAULT_ENV_VARS);
            data.put("cpuList", Container.getFallbackCPUList());
            data.put("cpuListWoW64", Container.getFallbackCPUList());
            data.put("graphicsDriver", graphicsDriver);
            data.put("dxwrapper", dxwrapper);
            data.put("dxwrapperConfig", dxwrapperConfig);
            data.put("graphicsDriverConfig", graphicsDriverConfig);
            data.put("audioDriver", Container.DEFAULT_AUDIO_DRIVER);
            data.put("audioDriverConfig", "");
            data.put("wincomponents", Container.DEFAULT_WINCOMPONENTS);
            data.put("drives", Container.DEFAULT_DRIVES);
            data.put("hudMode", hudMode);
            data.put("startupSelection", startupSelection);
            data.put("box64Preset", PreferenceManager.getDefaultSharedPreferences(c).getString("box64_preset", Box64Preset.DEFAULT));
            data.put("desktopTheme", WineThemeManager.DEFAULT_DESKTOP_THEME);
            if (wineInfos.size() > 1) data.put("wineVersion", wineInfos.get(wineSel[0]).identifier());
        }
        catch (JSONException e) {
            return;
        }

        preloader.show(R.string.creating_container);
        manager.createContainerAsync(data, (created) -> {
            if (created != null) writeRegistry(created);
            preloader.close();
            Activity activity = getActivity();
            if (activity instanceof MainActivity) ((MainActivity)activity).openSection(MainActivity.SECTION_CONTAINERS);
        });
    }

    /** Same registry keys the original screen writes after creating a container. */
    private void writeRegistry(Container created) {
        try {
            File userRegFile = new File(created.getRootDir(), ".wine/user.reg");
            try (WineRegistryEditor registryEditor = new WineRegistryEditor(userRegFile)) {
                registryEditor.setDwordValue("Control Panel\\Desktop", "LogPixels", 96);
                registryEditor.setStringValue("Software\\Wine\\DirectInput", "MouseWarpOverride", "disable");
                registryEditor.setStringValue("Software\\Wine\\Direct3D", "shader_backend", "glsl");
                registryEditor.setStringValue("Software\\Wine\\Direct3D", "UseGLSL", "enabled");
            }
        }
        catch (Exception e) {}
    }
}
