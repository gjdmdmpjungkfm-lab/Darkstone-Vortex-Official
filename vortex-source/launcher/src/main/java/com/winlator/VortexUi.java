package com.winlator;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.Locale;

/** Darkstone Vortex design system: colors, view builders, EN/RU strings, crash log. */
public final class VortexUi {
    public static final int BG = 0xFF080A12;
    public static final int SURFACE = 0xFF151329;
    public static final int PRIMARY = 0xFF28194F;
    public static final int ACCENT = 0xFF784DDB;
    public static final int CYAN = 0xFF35D9FF;
    public static final int STROKE = 0xFF3C2C67;
    public static final int TEXT = 0xFFFFFFFF;
    public static final int TEXT_DIM = 0xFFA9A3C7;
    private static final String CRASH_FILE = "vortex_last_crash.txt";
    private static boolean crashLoggerInstalled = false;
    private static final HashMap<String, String> RU = new HashMap<>();

    private static void a(String en, String ru) { RU.put(en, ru); }
    static {
        a("Home", "Главная"); a("Containers", "Контейнеры"); a("Library", "Библиотека");
        a("Graphics", "Графика"); a("Controls", "Управл."); a("Settings", "Настройки"); a("About", "О прил.");
        a("Dashboard", "Панель"); a("Game Library", "Библиотека игр"); a("Graphics & Drivers", "Графика и драйверы");
        a("Input & Controls", "Ввод и управление"); a("About Darkstone Vortex", "О Darkstone Vortex");
        a("The app crashed last time", "Приложение завершилось с ошибкой"); a("Copy report", "Скопировать отчёт"); a("Dismiss", "Скрыть");
        a("Welcome to Darkstone Vortex", "Добро пожаловать в Darkstone Vortex");
        a("Windows Gaming Environment for Android", "Игровая среда Windows для Android");
        a("Storage", "Хранилище"); a("Version", "Версия"); a("Your containers", "Ваши контейнеры");
        a("No containers yet. Create one to start running Windows games.", "Контейнеров пока нет. Создайте первый, чтобы запускать игры Windows.");
        a("Open Containers", "Открыть контейнеры"); a("Launch", "Запустить"); a("Shortcuts", "Быстрый доступ");
        a("Your environments", "Ваши среды"); a("Each container is a separate Windows setup.", "Каждый контейнер — отдельная среда Windows.");
        a("+ New container", "+ Новый контейнер"); a("No containers yet", "Контейнеров пока нет");
        a("Create your first environment to start adding Windows games.", "Создайте первую среду, чтобы добавлять игры Windows.");
        a("Create container", "Создать контейнер"); a("▶  Launch", "▶  Запуск"); a("Files", "Файлы");
        a("Container graphics", "Графика контейнера");
        a("Graphics driver, DX wrapper and video memory are configured per container.", "Графический драйвер, DX-обёртка и видеопамять настраиваются для каждого контейнера.");
        a("Components and presets", "Компоненты и пресеты");
        a("Manage installed components and global presets in Settings.", "Управление компонентами и глобальными пресетами — в настройках.");
        a("Open Settings", "Открыть настройки"); a("Engine", "Движок"); a("Independent project", "Независимый проект");
        a("Built on Winlator v11.2.0 by brunodev85. Upstream licenses and notices are preserved; see the project's THIRD_PARTY documentation.", "Основан на Winlator v11.2.0 (brunodev85). Лицензии и уведомления upstream сохранены; см. THIRD_PARTY.");
        a("Darkstone Vortex installs next to the original Winlator and is not an official Winlator release.", "Darkstone Vortex устанавливается рядом с оригинальным Winlator и не является его официальным релизом.");
    }

    private VortexUi() {}

    public static boolean isRussian(Context c) {
        SharedPreferences p = c.getSharedPreferences("vortex_ui", 0);
        if (p.contains("russian")) return p.getBoolean("russian", false);
        return "ru".equals(Locale.getDefault().getLanguage());
    }

    public static void setRussian(Context c, boolean value) {
        c.getSharedPreferences("vortex_ui", 0).edit().putBoolean("russian", value).apply();
    }

    public static CharSequence tr(Context c, CharSequence s) {
        if (s == null || !isRussian(c)) return s;
        String r = RU.get(s.toString());
        return r != null ? r : s;
    }

    public static int dp(Context c, int v) {
        return Math.round(v * c.getResources().getDisplayMetrics().density);
    }

    public static GradientDrawable shape(Context c, int fill, int stroke, int radiusDp) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(fill);
        d.setCornerRadius(dp(c, radiusDp));
        if (stroke != 0) d.setStroke(dp(c, 1), stroke);
        return d;
    }

    public static TextView text(Context c, CharSequence s, int sp, int color, boolean bold) {
        TextView t = new TextView(c);
        t.setText(tr(c, s));
        t.setTextSize(sp);
        t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT_BOLD);
        return t;
    }

    public static LinearLayout card(Context c) {
        LinearLayout l = new LinearLayout(c);
        l.setOrientation(LinearLayout.VERTICAL);
        int p = dp(c, 14);
        l.setPadding(p, p, p, p);
        l.setBackground(shape(c, SURFACE, STROKE, 16));
        return l;
    }

    public static TextView button(Context c, String label, boolean primary, View.OnClickListener listener) {
        TextView b = text(c, label, 13, primary ? 0xFF05101A : TEXT, true);
        b.setGravity(Gravity.CENTER);
        int h = dp(c, 16), v = dp(c, 9);
        b.setPadding(h, v, h, v);
        b.setBackground(shape(c, primary ? CYAN : PRIMARY, primary ? 0 : STROKE, 12));
        b.setOnClickListener(listener);
        return b;
    }

    public static LinearLayout.LayoutParams lp(Context c, int w, int h, float weight, int l, int t, int r, int b) {
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(w, h, weight);
        p.setMargins(dp(c, l), dp(c, t), dp(c, r), dp(c, b));
        return p;
    }

    /** Saves the stack trace of an uncaught exception so it can be shown on the Dashboard after restart. */
    public static void installCrashLogger(Context ctx) {
        if (crashLoggerInstalled) return;
        crashLoggerInstalled = true;
        final Context app = ctx.getApplicationContext();
        final Thread.UncaughtExceptionHandler previous = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler((thread, error) -> {
            try {
                StringWriter sw = new StringWriter();
                error.printStackTrace(new PrintWriter(sw));
                FileWriter w = new FileWriter(new File(app.getFilesDir(), CRASH_FILE));
                w.write(sw.toString());
                w.close();
            }
            catch (Throwable ignored) {}
            if (previous != null) previous.uncaughtException(thread, error);
        });
    }

    public static String readLastCrash(Context c) {
        try {
            File f = new File(c.getFilesDir(), CRASH_FILE);
            if (!f.isFile()) return null;
            java.io.BufferedReader r = new java.io.BufferedReader(new java.io.FileReader(f));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = r.readLine()) != null && sb.length() < 6000) sb.append(line).append('\n');
            r.close();
            return sb.toString();
        }
        catch (Throwable e) { return null; }
    }

    public static void clearLastCrash(Context c) {
        new File(c.getFilesDir(), CRASH_FILE).delete();
    }
}
