package com.example.desaku;

import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import org.json.JSONArray;
import org.json.JSONObject;

public class NotificationSegment {

    public static void showNotifications(MainActivity a) {
        a.setPage("notif", false, "Notifikasi");

        LinearLayout filter = a.hbox();
        filter.setGravity(Gravity.CENTER_VERTICAL);

        TextView semua = chip(a, "Semua", true);
        semua.setOnClickListener(v -> showNotifications(a));

        TextView pengumuman = chip(a, "Pengumuman", false);
        pengumuman.setOnClickListener(v -> showFilteredNotifications(a, "pengumuman"));

        TextView pengaduan = chip(a, "Pengaduan", false);
        pengaduan.setOnClickListener(v -> showFilteredNotifications(a, "pengaduan"));

        filter.addView(semua, new LinearLayout.LayoutParams(0, a.dp(46), 1));
        filter.addView(a.space(10, 1));
        filter.addView(pengumuman, new LinearLayout.LayoutParams(0, a.dp(46), 1));
        filter.addView(a.space(10, 1));
        filter.addView(pengaduan, new LinearLayout.LayoutParams(0, a.dp(46), 1));
        a.pageContent.addView(filter);
        a.pageContent.addView(a.space(1, 18));

        addDemoNotification(a, "📢", "Pengumuman Desa",
                "Musyawarah warga dilaksanakan Jumat pukul 19.30 di Balai Desa.",
                "18 Mei 2024, 10:00", "2 jam lalu", a.GREEN);

        addDemoNotification(a, "⚠️", "Pengaduan diproses",
                "Pengaduan jalan rusak RT 03 sedang diproses petugas desa.",
                "20 Mei 2024, 09:00", "1 hari lalu", a.ORANGE);

        addDemoNotification(a, "📄", "Layanan selesai",
                "Pengajuan Surat Keterangan Domisili telah selesai dan siap diambil.",
                "19 Mei 2024, 14:30", "2 hari lalu", a.BLUE);

        addDemoNotification(a, "📅", "Agenda Desa",
                "Kerja bakti lingkungan desa akan dilaksanakan Minggu pagi.",
                "17 Mei 2024, 16:00", "3 hari lalu", a.PURPLE);

        addDemoNotification(a, "✅", "Pengaduan selesai",
                "Pengaduan lampu jalan telah diperbaiki oleh petugas.",
                "16 Mei 2024, 11:20", "4 hari lalu", a.GREEN);

        addDemoNotification(a, "💰", "Bantuan informasi",
                "Informasi penyaluran bantuan sosial tahap II telah diumumkan.",
                "15 Mei 2024, 08:45", "5 hari lalu", a.YELLOW);

        a.pageContent.addView(a.space(1, 18));
        a.addBottomNav();
    }

    public static void addDemoNotification(MainActivity a, String icon, String title, String body, String date, String timeAgo, int color) {
        a.pageContent.addView(notificationCard(
                a,
                icon,
                title,
                body,
                date,
                timeAgo,
                color,
                v -> showNotificationDetail(a, icon, title, body, date, color)
        ));
    }
    public static void showFilteredNotifications(MainActivity a, String kategori) {
        a.setPage("notif", false, "Notifikasi");

        LinearLayout filter = a.hbox();
        filter.setGravity(Gravity.CENTER_VERTICAL);

        TextView semua = chip(a, "Semua", kategori.equals("semua"));
        semua.setOnClickListener(v -> showNotifications(a));

        TextView pengumuman = chip(a, "Pengumuman", kategori.equals("pengumuman"));
        pengumuman.setOnClickListener(v -> showFilteredNotifications(a, "pengumuman"));

        TextView pengaduan = chip(a, "Pengaduan", kategori.equals("pengaduan"));
        pengaduan.setOnClickListener(v -> showFilteredNotifications(a, "pengaduan"));

        filter.addView(semua, new LinearLayout.LayoutParams(0, a.dp(46), 1));
        filter.addView(a.space(10, 1));
        filter.addView(pengumuman, new LinearLayout.LayoutParams(0, a.dp(46), 1));
        filter.addView(a.space(10, 1));
        filter.addView(pengaduan, new LinearLayout.LayoutParams(0, a.dp(46), 1));

        a.pageContent.addView(filter);
        a.pageContent.addView(a.space(1, 18));

        if (kategori.equals("pengumuman")) {
            addDemoNotification(a, "📢", "Pengumuman Desa",
                    "Musyawarah warga dilaksanakan Jumat pukul 19.30 di Balai Desa.",
                    "18 Mei 2024, 10:00", "2 jam lalu", a.GREEN);

            addDemoNotification(a, "📅", "Agenda Desa",
                    "Kerja bakti lingkungan desa akan dilaksanakan Minggu pagi.",
                    "17 Mei 2024, 16:00", "3 hari lalu", a.PURPLE);

            addDemoNotification(a, "💰", "Bantuan informasi",
                    "Informasi penyaluran bantuan sosial tahap II telah diumumkan.",
                    "15 Mei 2024, 08:45", "5 hari lalu", a.YELLOW);
        }

        if (kategori.equals("pengaduan")) {
            addDemoNotification(a, "⚠️", "Pengaduan diproses",
                    "Pengaduan jalan rusak RT 03 sedang diproses petugas desa.",
                    "20 Mei 2024, 09:00", "1 hari lalu", a.ORANGE);

            addDemoNotification(a, "✅", "Pengaduan selesai",
                    "Pengaduan lampu jalan telah diperbaiki oleh petugas.",
                    "16 Mei 2024, 11:20", "4 hari lalu", a.GREEN);
        }

        a.pageContent.addView(a.space(1, 18));
        a.addBottomNav();
    }

    public static TextView chip(MainActivity a, String text, boolean active) {
        TextView c = a.tv(text, 12, active ? Color.WHITE : a.GRAY, Typeface.BOLD);
        c.setGravity(Gravity.CENTER);
        c.setPadding(a.dp(14), a.dp(10), a.dp(14), a.dp(10));
        c.setBackground(active ? a.bg(a.GREEN, 18) : a.strokeBg(Color.WHITE, a.BORDER, 18));
        return c;
    }

    public static LinearLayout notificationCard(MainActivity a, String icon, String title, String body, String date, String timeAgo, int color, View.OnClickListener listener) {
        LinearLayout card = a.hbox();
        card.setGravity(Gravity.CENTER_VERTICAL);
        card.setPadding(a.dp(14), a.dp(14), a.dp(14), a.dp(14));
        card.setBackground(a.strokeBg(Color.WHITE, a.BORDER, 18));

        TextView ic = a.tv(icon, 30, color, Typeface.BOLD);
        ic.setGravity(Gravity.CENTER);
        ic.setBackground(a.bg(lightColor(color), 16));
        card.addView(ic, new LinearLayout.LayoutParams(a.dp(68), a.dp(68)));

        card.addView(a.space(14, 1));

        LinearLayout textBox = a.vbox();

        LinearLayout top = a.hbox();
        top.setGravity(Gravity.CENTER_VERTICAL);

        TextView titleView = a.tv(title, 15, a.TEXT, Typeface.BOLD);
        top.addView(titleView, new LinearLayout.LayoutParams(0, -2, 1));

        TextView time = a.tv(timeAgo, 11, a.GRAY, Typeface.NORMAL);
        top.addView(time);

        textBox.addView(top);

        TextView bodyView = a.tv(body, 12, a.GRAY, Typeface.NORMAL);
        textBox.addView(bodyView);

        TextView dateView = a.tv("📅  " + date, 11, a.GRAY, Typeface.NORMAL);
        textBox.addView(dateView);

        card.addView(textBox, new LinearLayout.LayoutParams(0, -2, 1));

        TextView dot = a.tv("●", 18, a.GREEN, Typeface.BOLD);
        dot.setGravity(Gravity.CENTER);
        card.addView(dot, new LinearLayout.LayoutParams(a.dp(24), -1));

        card.setOnClickListener(listener);

        LinearLayout wrap = a.vbox();
        wrap.addView(card, new LinearLayout.LayoutParams(-1, a.dp(120)));
        wrap.addView(a.space(1, 12));

        return wrap;
    }

    public static void showNotificationDetail(MainActivity a, String icon, String title, String body, String date, int color) {
        a.setPage("notif", false, "Detail Notifikasi");

        LinearLayout card = a.vbox();
        card.setPadding(a.dp(18), a.dp(18), a.dp(18), a.dp(18));
        card.setBackground(a.strokeBg(Color.WHITE, a.BORDER, 18));

        TextView ic = a.tv(icon, 46, color, Typeface.BOLD);
        ic.setGravity(Gravity.CENTER);
        ic.setBackground(a.bg(lightColor(color), 18));
        card.addView(ic, new LinearLayout.LayoutParams(a.dp(86), a.dp(86)));

        card.addView(a.space(1, 16));
        card.addView(a.tv(title, 22, a.TEXT, Typeface.BOLD));
        card.addView(a.space(1, 8));
        card.addView(a.tv(body, 14, a.GRAY, Typeface.NORMAL));
        card.addView(a.space(1, 12));
        card.addView(a.tv("Tanggal: " + date, 12, a.GRAY, Typeface.NORMAL));
        card.addView(a.space(1, 18));

        TextView back = a.button("Kembali ke Notifikasi", a.GREEN);
        back.setOnClickListener(v -> showNotifications(a));
        card.addView(back);

        a.pageContent.addView(card);
        a.addBottomNav();
    }

    public static int lightColor(int color) {
        if (color == Color.parseColor("#078B34")) return Color.parseColor("#E6F6EE");
        if (color == Color.parseColor("#FF6D00")) return Color.parseColor("#FFF0E5");
        if (color == Color.parseColor("#1976D2")) return Color.parseColor("#E3F2FD");
        if (color == Color.parseColor("#7E3FBF")) return Color.parseColor("#F0E2FF");
        if (color == Color.parseColor("#FFC107")) return Color.parseColor("#FFF4CC");

        return Color.parseColor("#EEF0F3");
    }

    public static void addNotification(MainActivity a, String title, String body) {
        JSONArray arr = a.getArray("notifications");
        try {
            JSONObject o = new JSONObject();
            o.put("title", title);
            o.put("body", body);
            o.put("date", a.now());
            arr.put(o);
            a.saveArray("notifications", arr);
        } catch (Exception ignored) {
        }
    }
}