package com.example.desaku;

import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import org.json.JSONArray;
import org.json.JSONObject;

public class HomeSegment {

    public static void showHome(MainActivity a) {
        a.setPage("home", true, "");

        LinearLayout loc = a.hbox();
        loc.setGravity(Gravity.CENTER_VERTICAL);

        ImageView pin = new ImageView(a);
        pin.setImageResource(a.getResources().getIdentifier("ic_location_pin", "drawable", a.getPackageName()));
        loc.addView(pin, new LinearLayout.LayoutParams(a.dp(22), a.dp(22)));
        loc.addView(a.tv(" Desa Sejahtera", 14, a.TEXT, Typeface.BOLD));

        a.pageContent.addView(loc);
        a.pageContent.addView(a.space(1, 12));

        FrameLayout hero = new FrameLayout(a);
        hero.setBackground(a.bg(a.GREEN, 18));

        ImageView heroImg = new ImageView(a);
        heroImg.setImageResource(a.getResources().getIdentifier("hero_village", "drawable", a.getPackageName()));
        heroImg.setScaleType(ImageView.ScaleType.CENTER_CROP);
        hero.addView(heroImg, new FrameLayout.LayoutParams(-1, -1));

        TextView welcome = a.tv(
                "Selamat datang di SmartDesa 👋\nBersama membangun desa\nyang maju dan sejahtera",
                16,
                Color.WHITE,
                Typeface.BOLD
        );
        welcome.setPadding(a.dp(18), a.dp(16), a.dp(18), a.dp(16));
        hero.addView(welcome);

        TextView dots = a.tv("●  ○  ○  ○", 15, Color.WHITE, Typeface.BOLD);
        dots.setGravity(Gravity.CENTER);

        FrameLayout.LayoutParams dotParams = new FrameLayout.LayoutParams(-1, -2);
        dotParams.gravity = Gravity.BOTTOM | Gravity.CENTER_HORIZONTAL;
        dotParams.setMargins(0, 0, 0, a.dp(10));
        hero.addView(dots, dotParams);

        a.pageContent.addView(hero, new LinearLayout.LayoutParams(-1, a.dp(170)));
        a.pageContent.addView(a.space(1, 18));

        addStatusLaporan(a);

        a.pageContent.addView(a.space(1, 18));
        a.pageContent.addView(aiChatbotCard(a));
        a.pageContent.addView(a.space(1, 18));

        LinearLayout titleMenu = a.hbox();
        titleMenu.setGravity(Gravity.CENTER_VERTICAL);

        TextView title = a.tv("Menu Utama", 17, a.TEXT, Typeface.BOLD);
        titleMenu.addView(title, new LinearLayout.LayoutParams(0, -2, 1));

        TextView seeAll = a.tv("Lihat Semua ›", 12, a.TEXT, Typeface.BOLD);
        titleMenu.addView(seeAll);

        a.pageContent.addView(titleMenu);
        a.pageContent.addView(a.space(1, 10));

        LinearLayout grid = a.vbox();
        LinearLayout row1 = a.hbox();
        LinearLayout row2 = a.hbox();

        grid.addView(row1);
        grid.addView(a.space(1, 10));
        grid.addView(row2);

        row1.addView(menuCard(a, "Layanan Desa", "Surat & Administrasi", "ic_layanan", a.BLUE, v -> a.showServices()), new LinearLayout.LayoutParams(0, a.dp(120), 1));
        row1.addView(a.space(10, 1));
        row1.addView(menuCard(a, "Pengaduan", "Laporkan masalah", "ic_complaint", a.ORANGE, v -> a.showComplaints()), new LinearLayout.LayoutParams(0, a.dp(120), 1));
        row1.addView(a.space(10, 1));
        row1.addView(menuCard(a, "Pembangunan", "Pantau progres", "ic_build", a.YELLOW, v -> a.showDevelopment()), new LinearLayout.LayoutParams(0, a.dp(120), 1));

        row2.addView(menuCard(a, "Potensi & UMKM", "Produk lokal desa", "ic_umkm", a.PURPLE, v -> a.showUMKM()), new LinearLayout.LayoutParams(0, a.dp(120), 1));
        row2.addView(a.space(10, 1));
        row2.addView(menuCard(a, "Forum Warga", "Diskusi & Saran", "ic_forum", a.CYAN, v -> a.showForum()), new LinearLayout.LayoutParams(0, a.dp(120), 1));
        row2.addView(a.space(10, 1));
        row2.addView(menuCard(a, "Profil Desa", "Informasi desa", "ic_profile", a.GREEN, v -> a.showProfile()), new LinearLayout.LayoutParams(0, a.dp(120), 1));

        a.pageContent.addView(grid);
        a.pageContent.addView(a.space(1, 18));

        LinearLayout titleInfo = a.hbox();
        titleInfo.setGravity(Gravity.CENTER_VERTICAL);

        TextView infoTitle = a.tv("Informasi Desa", 17, a.TEXT, Typeface.BOLD);
        titleInfo.addView(infoTitle, new LinearLayout.LayoutParams(0, -2, 1));

        TextView infoSee = a.tv("Lihat Semua ›", 12, a.TEXT, Typeface.BOLD);
        titleInfo.addView(infoSee);

        a.pageContent.addView(titleInfo);
        a.pageContent.addView(a.space(1, 10));

        LinearLayout infoGrid = a.hbox();

        infoGrid.addView(infoBox(a, "👥", "Penduduk", "2.450", "Jiwa"), new LinearLayout.LayoutParams(0, a.dp(125), 1));
        infoGrid.addView(a.space(10, 1));
        infoGrid.addView(infoBox(a, "🏪", "UMKM Aktif", "36", "Unit"), new LinearLayout.LayoutParams(0, a.dp(125), 1));
        infoGrid.addView(a.space(10, 1));
        infoGrid.addView(infoBox(a, "📊", "Pembangunan", "5", "Proyek"), new LinearLayout.LayoutParams(0, a.dp(125), 1));

        a.pageContent.addView(infoGrid);
        a.pageContent.addView(a.space(1, 18));

        a.addBottomNav();
    }

    public static void addStatusLaporan(MainActivity a) {
        JSONArray arr = a.getArray("complaints");

        int total = arr.length();
        int proses = 0;
        int validasi = 0;
        int selesai = 0;

        for (int i = 0; i < arr.length(); i++) {
            JSONObject o = arr.optJSONObject(i);
            if (o == null) continue;

            String status = o.optString("status").toLowerCase();

            if (status.contains("proses")) {
                proses++;
            } else if (status.contains("validasi")) {
                validasi++;
            } else if (status.contains("selesai")) {
                selesai++;
            }
        }

        LinearLayout titleStatus = a.hbox();
        titleStatus.setGravity(Gravity.CENTER_VERTICAL);

        TextView title = a.tv("Status Laporan Warga", 17, a.TEXT, Typeface.BOLD);
        titleStatus.addView(title, new LinearLayout.LayoutParams(0, -2, 1));

        a.pageContent.addView(titleStatus);
        a.pageContent.addView(a.space(1, 10));

        LinearLayout statusGrid = a.hbox();
        statusGrid.setGravity(Gravity.CENTER);

        statusGrid.addView(statusCard(a, "📋", String.valueOf(total), "Laporan", a.GREEN, v -> a.showComplaints()), new LinearLayout.LayoutParams(0, a.dp(105), 1));
        statusGrid.addView(a.space(8, 1));
        statusGrid.addView(statusCard(a, "⏱️", String.valueOf(proses), "Diproses", a.ORANGE, v -> a.showComplaints()), new LinearLayout.LayoutParams(0, a.dp(105), 1));
        statusGrid.addView(a.space(8, 1));
        statusGrid.addView(statusCard(a, "🔍", String.valueOf(validasi), "Validasi", a.BLUE, v -> a.showComplaints()), new LinearLayout.LayoutParams(0, a.dp(105), 1));
        statusGrid.addView(a.space(8, 1));
        statusGrid.addView(statusCard(a, "✅", String.valueOf(selesai), "Selesai", a.GREEN, v -> a.showComplaints()), new LinearLayout.LayoutParams(0, a.dp(105), 1));
        a.pageContent.addView(statusGrid);
    }

    public static LinearLayout statusCard(MainActivity a, String icon, String number, String label, int color, View.OnClickListener listener) {
        LinearLayout card = a.vbox();
        card.setGravity(Gravity.CENTER);
        card.setPadding(a.dp(6), a.dp(8), a.dp(6), a.dp(8));
        card.setBackground(a.strokeBg(Color.WHITE, a.BORDER, 16));
        card.setOnClickListener(listener);

        TextView ic = a.tv(icon, 24, color, Typeface.NORMAL);
        ic.setGravity(Gravity.CENTER);
        ic.setBackground(a.bg(lightColor(color), 14));
        card.addView(ic, new LinearLayout.LayoutParams(a.dp(42), a.dp(42)));

        card.addView(a.space(1, 4));

        TextView num = a.tv(number, 20, color, Typeface.BOLD);
        num.setGravity(Gravity.CENTER);
        card.addView(num);

        TextView txt = a.tv(label, 10, a.GRAY, Typeface.BOLD);
        txt.setGravity(Gravity.CENTER);
        card.addView(txt);

        return card;
    }

    public static LinearLayout aiChatbotCard(MainActivity a) {
        LinearLayout card = a.hbox();
        card.setGravity(Gravity.CENTER_VERTICAL);
        card.setPadding(a.dp(14), a.dp(14), a.dp(14), a.dp(14));
        card.setBackground(a.strokeBg(Color.WHITE, a.GREEN, 18));
        card.setOnClickListener(v -> a.showChatbot());

        TextView bot = a.tv("🤖", 34, a.GREEN, Typeface.BOLD);
        bot.setGravity(Gravity.CENTER);
        bot.setBackground(a.bg(a.GREEN_SOFT, 16));
        card.addView(bot, new LinearLayout.LayoutParams(a.dp(58), a.dp(58)));

        card.addView(a.space(12, 1));

        LinearLayout txt = a.vbox();
        txt.addView(a.tv("Butuh bantuan?", 15, a.TEXT, Typeface.BOLD));
        txt.addView(a.tv("Tanyakan apa saja tentang layanan desa!", 11, a.GRAY, Typeface.NORMAL));
        card.addView(txt, new LinearLayout.LayoutParams(0, -2, 1));

        TextView open = a.tv("Mulai ›", 12, a.GREEN, Typeface.BOLD);
        card.addView(open);

        return card;
    }

    public static LinearLayout menuCard(MainActivity a, String title, String subtitle, String iconName, int color, View.OnClickListener listener) {
        LinearLayout c = a.vbox();
        c.setGravity(Gravity.CENTER);
        c.setPadding(a.dp(8), a.dp(10), a.dp(8), a.dp(10));
        c.setBackground(a.strokeBg(Color.WHITE, a.BORDER, 16));

        ImageView ic = a.iconView(a.getResources().getIdentifier(iconName, "drawable", a.getPackageName()), color);
        c.addView(ic, new LinearLayout.LayoutParams(a.dp(48), a.dp(48)));

        c.addView(a.space(1, 8));

        TextView label = a.tv(title, 11, a.TEXT, Typeface.BOLD);
        label.setGravity(Gravity.CENTER);
        c.addView(label);

        TextView sub = a.tv(subtitle, 9, a.GRAY, Typeface.NORMAL);
        sub.setGravity(Gravity.CENTER);
        c.addView(sub);

        c.setOnClickListener(listener);
        return c;
    }

    public static LinearLayout infoBox(MainActivity a, String icon, String title, String number, String unit) {
        LinearLayout box = a.vbox();
        box.setGravity(Gravity.CENTER);
        box.setPadding(a.dp(8), a.dp(10), a.dp(8), a.dp(10));
        box.setBackground(a.strokeBg(Color.WHITE, a.BORDER, 16));

        TextView ic = a.tv(icon, 24, a.GREEN, Typeface.NORMAL);
        ic.setGravity(Gravity.CENTER);
        ic.setBackground(a.bg(a.GREEN_SOFT, 10));
        box.addView(ic, new LinearLayout.LayoutParams(a.dp(42), a.dp(42)));

        box.addView(a.space(1, 5));

        TextView t = a.tv(title, 10, a.TEXT, Typeface.BOLD);
        t.setGravity(Gravity.CENTER);
        box.addView(t);

        TextView n = a.tv(number, 18, a.TEXT, Typeface.BOLD);
        n.setGravity(Gravity.CENTER);
        box.addView(n);

        TextView u = a.tv(unit, 10, a.GRAY, Typeface.NORMAL);
        u.setGravity(Gravity.CENTER);
        box.addView(u);

        return box;
    }

    public static int lightColor(int color) {
        if (color == Color.parseColor("#078B34")) return Color.parseColor("#E6F6EE");
        if (color == Color.parseColor("#FF6D00")) return Color.parseColor("#FFF0E5");
        if (color == Color.parseColor("#1976D2")) return Color.parseColor("#E3F2FD");
        if (color == Color.parseColor("#FFC107")) return Color.parseColor("#FFF4CC");
        if (color == Color.parseColor("#7E3FBF")) return Color.parseColor("#F0E2FF");
        if (color == Color.parseColor("#15B8B4")) return Color.parseColor("#E0F7F6");

        return Color.parseColor("#EEF0F3");
    }
}