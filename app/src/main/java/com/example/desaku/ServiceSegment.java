package com.example.desaku;

import android.graphics.Color;
import android.graphics.Typeface;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.widget.EditText;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;

import org.json.JSONObject;

public class ServiceSegment {

    public static void showServices(MainActivity a) {
        a.setPage("layanan", false, "Layanan Desa");

        addBanner(a);
        addCategoryTabs(a, "semua");
        addServiceList(a, "semua");
        addRiwayatLayanan(a);

        a.addBottomNav();
    }

    public static void addBanner(MainActivity a) {
        LinearLayout banner = a.hbox();
        banner.setGravity(Gravity.CENTER_VERTICAL);
        banner.setPadding(a.dp(18), a.dp(18), a.dp(18), a.dp(18));
        banner.setBackground(a.bg(Color.parseColor("#EAF7F2"), 18));

        LinearLayout bannerText = a.vbox();
        bannerText.addView(a.tv("Layanan administrasi desa", 15, a.GREEN_DARK, Typeface.BOLD));
        bannerText.addView(a.tv("kini lebih mudah dan cepat.", 15, a.GREEN_DARK, Typeface.BOLD));
        banner.addView(bannerText, new LinearLayout.LayoutParams(0, -2, 1));

        TextView bannerIcon = a.tv("✅", 50, a.GREEN, Typeface.BOLD);
        bannerIcon.setGravity(Gravity.CENTER);
        banner.addView(bannerIcon, new LinearLayout.LayoutParams(a.dp(90), a.dp(90)));

        a.pageContent.addView(banner, new LinearLayout.LayoutParams(-1, a.dp(150)));
        a.pageContent.addView(a.space(1, 14));
    }

    public static void addCategoryTabs(MainActivity a, String active) {
        HorizontalScrollView hsv = new HorizontalScrollView(a);
        hsv.setHorizontalScrollBarEnabled(false);

        LinearLayout chips = a.hbox();
        chips.setGravity(Gravity.CENTER_VERTICAL);

        chips.addView(categoryChip(a, "Semua", "semua", active));
        chips.addView(a.space(8, 1));
        chips.addView(categoryChip(a, "Surat", "surat", active));
        chips.addView(a.space(8, 1));
        chips.addView(categoryChip(a, "Kependudukan", "kependudukan", active));
        chips.addView(a.space(8, 1));
        chips.addView(categoryChip(a, "Usaha", "usaha", active));
        chips.addView(a.space(8, 1));
        chips.addView(categoryChip(a, "Lainnya", "lainnya", active));

        hsv.addView(chips);
        a.pageContent.addView(hsv);
        a.pageContent.addView(a.space(1, 12));
    }

    public static TextView categoryChip(MainActivity a, String text, String key, String active) {
        boolean isActive = key.equals(active);

        TextView c = a.tv(text, 12, isActive ? Color.WHITE : a.TEXT, Typeface.BOLD);
        c.setGravity(Gravity.CENTER);
        c.setPadding(a.dp(16), a.dp(10), a.dp(16), a.dp(10));
        c.setMinWidth(a.dp(100));
        c.setSingleLine(true);
        c.setBackground(isActive ? a.bg(a.GREEN, 18) : a.strokeBg(Color.WHITE, a.BORDER, 18));
        c.setOnClickListener(v -> showServicesByCategory(a, key));

        return c;
    }

    public static void showServicesByCategory(MainActivity a, String category) {
        a.setPage("layanan", false, "Layanan Desa");

        addBanner(a);
        addCategoryTabs(a, category);
        addServiceList(a, category);
        addRiwayatLayanan(a);

        a.addBottomNav();
    }

    public static void addServiceList(MainActivity a, String category) {
        if (category.equals("semua") || category.equals("surat") || category.equals("kependudukan")) {
            a.pageContent.addView(serviceCard(a, "📄", a.BLUE,
                    "Surat Keterangan Domisili",
                    "Surat keterangan tempat tinggal",
                    v -> a.showServiceDetail("Surat Keterangan Domisili")
            ));

            a.pageContent.addView(serviceCard(a, "📃", a.YELLOW,
                    "Surat Keterangan Tidak Mampu",
                    "Surat keterangan untuk bantuan sosial",
                    v -> a.showServiceDetail("Surat Keterangan Tidak Mampu")
            ));
        }

        if (category.equals("semua") || category.equals("usaha")) {
            a.pageContent.addView(serviceCard(a, "📑", a.GREEN,
                    "Surat Keterangan Usaha",
                    "Surat keterangan untuk keperluan usaha",
                    v -> a.showServiceDetail("Surat Keterangan Usaha")
            ));
        }

        if (category.equals("semua") || category.equals("surat")) {
            a.pageContent.addView(serviceCard(a, "💍", a.PURPLE,
                    "Surat Pengantar Nikah",
                    "Surat pengantar untuk menikah",
                    v -> a.showServiceDetail("Surat Pengantar Nikah")
            ));

            a.pageContent.addView(serviceCard(a, "👥", a.CYAN,
                    "Surat Keterangan Ahli Waris",
                    "Surat keterangan ahli waris",
                    v -> a.showServiceDetail("Surat Keterangan Ahli Waris")
            ));
        }

        if (category.equals("semua") || category.equals("lainnya")) {
            a.pageContent.addView(serviceCard(a, "▦", a.GRAY,
                    "Lainnya",
                    "Layanan administrasi lainnya",
                    v -> a.showServiceDetail("Lainnya")
            ));
        }

        a.pageContent.addView(a.space(1, 18));
    }

    public static void addRiwayatLayanan(MainActivity a) {
        LinearLayout title = a.hbox();
        title.setGravity(Gravity.CENTER_VERTICAL);

        TextView riwayat = a.tv("Riwayat Layanan", 18, a.TEXT, Typeface.BOLD);
        title.addView(riwayat, new LinearLayout.LayoutParams(0, -2, 1));

        TextView lihat = a.tv("Lihat Semua ›", 12, a.TEXT, Typeface.BOLD);
        title.addView(lihat);

        a.pageContent.addView(title);
        a.pageContent.addView(a.space(1, 10));

        LinearLayout empty = a.vbox();
        empty.setGravity(Gravity.CENTER);
        empty.setPadding(a.dp(16), a.dp(24), a.dp(16), a.dp(24));
        empty.setBackground(a.strokeBg(Color.WHITE, a.BORDER, 18));

        TextView emptyIcon = a.tv("📋", 34, a.GRAY, Typeface.NORMAL);
        emptyIcon.setGravity(Gravity.CENTER);
        empty.addView(emptyIcon);

        TextView emptyText = a.tv("Belum ada pengajuan layanan.", 14, a.GRAY, Typeface.BOLD);
        emptyText.setGravity(Gravity.CENTER);
        empty.addView(emptyText);

        TextView emptySub = a.tv("Ajukan layanan pertama Anda sekarang.", 12, a.GRAY, Typeface.NORMAL);
        emptySub.setGravity(Gravity.CENTER);
        empty.addView(emptySub);

        a.pageContent.addView(empty, new LinearLayout.LayoutParams(-1, a.dp(125)));
        a.pageContent.addView(a.space(1, 18));
    }

    public static LinearLayout serviceCard(MainActivity a, String icon, int color, String title, String desc, View.OnClickListener listener) {
        LinearLayout card = a.hbox();
        card.setGravity(Gravity.CENTER_VERTICAL);
        card.setPadding(a.dp(14), a.dp(14), a.dp(14), a.dp(14));
        card.setBackground(a.strokeBg(Color.WHITE, a.BORDER, 18));

        TextView ic = a.tv(icon, 28, color, Typeface.BOLD);
        ic.setGravity(Gravity.CENTER);
        ic.setBackground(a.bg(lightColor(color), 14));
        card.addView(ic, new LinearLayout.LayoutParams(a.dp(64), a.dp(64)));

        card.addView(a.space(14, 1));

        LinearLayout txt = a.vbox();
        txt.addView(a.tv(title, 15, a.TEXT, Typeface.BOLD));
        txt.addView(a.tv(desc, 12, a.GRAY, Typeface.NORMAL));

        card.addView(txt, new LinearLayout.LayoutParams(0, -2, 1));

        TextView arrow = a.tv("›", 32, a.GRAY, Typeface.BOLD);
        arrow.setGravity(Gravity.CENTER);
        card.addView(arrow, new LinearLayout.LayoutParams(a.dp(28), -1));

        card.setOnClickListener(listener);

        LinearLayout wrap = a.vbox();
        wrap.addView(card, new LinearLayout.LayoutParams(-1, a.dp(96)));
        wrap.addView(a.space(1, 10));

        return wrap;
    }

    public static int lightColor(int color) {
        if (color == Color.parseColor("#1976D2")) return Color.parseColor("#E3F2FD");
        if (color == Color.parseColor("#078B34")) return Color.parseColor("#E6F6EE");
        if (color == Color.parseColor("#FFC107")) return Color.parseColor("#FFF4CC");
        if (color == Color.parseColor("#7E3FBF")) return Color.parseColor("#F0E2FF");
        if (color == Color.parseColor("#15B8B4")) return Color.parseColor("#E0F7F6");
        return Color.parseColor("#EEF0F3");
    }

    public static LinearLayout serviceRow(MainActivity a, String icon, String title, String desc, int color, View.OnClickListener listener) {
        return serviceCard(a, icon, color, title, desc, listener);
    }

    public static void showServiceDetail(MainActivity a, String title, String desc, String icon, int color) {
        a.setPage("layanan", false, title);

        LinearLayout card = a.vbox();
        card.setPadding(a.dp(18), a.dp(18), a.dp(18), a.dp(18));
        card.setBackground(a.strokeBg(Color.WHITE, a.BORDER, 18));

        TextView ic = a.tv("📄", 44, color, Typeface.BOLD);
        ic.setGravity(Gravity.CENTER);
        ic.setBackground(a.bg(lightColor(color), 16));
        card.addView(ic, new LinearLayout.LayoutParams(a.dp(80), a.dp(80)));

        card.addView(a.space(1, 14));
        card.addView(a.tv(title, 20, a.TEXT, Typeface.BOLD));
        card.addView(a.space(1, 6));
        card.addView(a.tv(desc, 13, a.GRAY, Typeface.NORMAL));
        card.addView(a.space(1, 18));

        card.addView(a.tv("Syarat Dokumen", 16, a.TEXT, Typeface.BOLD));
        card.addView(a.space(1, 8));

        String[] syarat = getSyaratDokumen(title);
        for (String s : syarat) {
            card.addView(requirementRow(a, s));
        }

        card.addView(a.space(1, 18));

        TextView ajukan = a.button("Ajukan Layanan", a.GREEN);
        ajukan.setOnClickListener(v -> showServiceForm(a, title));
        card.addView(ajukan);

        a.pageContent.addView(card);
        a.addBottomNav();
    }

    public static LinearLayout requirementRow(MainActivity a, String text) {
        LinearLayout row = a.hbox();
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(0, a.dp(7), 0, a.dp(7));

        TextView check = a.tv("✓", 15, a.GREEN, Typeface.BOLD);
        check.setGravity(Gravity.CENTER);
        check.setBackground(a.bg(a.GREEN_SOFT, 20));
        row.addView(check, new LinearLayout.LayoutParams(a.dp(30), a.dp(30)));

        row.addView(a.space(10, 1));

        TextView label = a.tv(text, 13, a.TEXT, Typeface.NORMAL);
        row.addView(label, new LinearLayout.LayoutParams(0, -2, 1));

        return row;
    }

    public static String[] getSyaratDokumen(String title) {
        if (title.contains("Domisili")) {
            return new String[]{"Fotokopi KTP pemohon", "Fotokopi Kartu Keluarga", "Surat pengantar RT/RW", "Pas foto terbaru"};
        } else if (title.contains("Usaha")) {
            return new String[]{"Fotokopi KTP pemohon", "Fotokopi Kartu Keluarga", "Nama dan alamat usaha", "Foto tempat usaha"};
        } else if (title.contains("Tidak Mampu")) {
            return new String[]{"Fotokopi KTP pemohon", "Fotokopi Kartu Keluarga", "Surat pengantar RT/RW", "Keterangan kondisi ekonomi"};
        } else if (title.contains("Nikah")) {
            return new String[]{"Fotokopi KTP calon pengantin", "Fotokopi Kartu Keluarga", "Surat pengantar RT/RW", "Pas foto calon pengantin"};
        } else if (title.contains("Ahli Waris")) {
            return new String[]{"Fotokopi KTP ahli waris", "Fotokopi Kartu Keluarga", "Surat kematian pewaris", "Surat pengantar RT/RW"};
        } else {
            return new String[]{"Fotokopi KTP pemohon", "Fotokopi Kartu Keluarga", "Surat pengantar RT/RW", "Dokumen pendukung lainnya"};
        }
    }

    public static void showServiceForm(MainActivity a, String type) {
        a.setPage("layanan", false, "Form Pengajuan");

        a.pageContent.addView(a.label("Jenis Layanan"));
        EditText jenis = a.input("", type);
        jenis.setEnabled(false);
        a.pageContent.addView(jenis);

        a.pageContent.addView(a.label("Nama Lengkap"));
        EditText nama = a.input("Masukkan nama lengkap", "");
        a.pageContent.addView(nama);

        a.pageContent.addView(a.label("NIK"));
        EditText nik = a.input("Masukkan NIK", "");
        nik.setInputType(InputType.TYPE_CLASS_NUMBER);
        a.pageContent.addView(nik);

        a.pageContent.addView(a.label("Keperluan"));
        EditText keperluan = a.input("Tuliskan keperluan pengajuan", "");
        a.pageContent.addView(keperluan);

        a.pageContent.addView(a.space(1, 18));

        TextView lanjut = a.button("Lanjut Upload Berkas", a.GREEN);
        lanjut.setOnClickListener(v -> showUploadBerkas(a, type));
        a.pageContent.addView(lanjut);

        a.addBottomNav();
    }

    public static void showUploadBerkas(MainActivity a, String type) {
        a.setPage("layanan", false, "Upload Berkas");

        LinearLayout card = a.vbox();
        card.setPadding(a.dp(18), a.dp(18), a.dp(18), a.dp(18));
        card.setBackground(a.strokeBg(Color.WHITE, a.BORDER, 18));

        card.addView(a.tv("Lengkapi berkas pengajuan:", 16, a.TEXT, Typeface.BOLD));
        card.addView(a.space(1, 10));
        card.addView(uploadItem(a, "KTP", "Wajib"));
        card.addView(uploadItem(a, "Kartu Keluarga", "Wajib"));
        card.addView(uploadItem(a, "Surat Pendukung", "Opsional"));

        a.pageContent.addView(card);
        a.pageContent.addView(a.space(1, 18));

        TextView kirim = a.button("Kirim Pengajuan", a.GREEN);
        kirim.setOnClickListener(v -> {
            a.toast("Pengajuan berhasil dikirim");
            showStatusPengajuan(a);
        });
        a.pageContent.addView(kirim);

        a.addBottomNav();
    }

    public static LinearLayout uploadItem(MainActivity a, String title, String status) {
        LinearLayout row = a.hbox();
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(0, a.dp(10), 0, a.dp(10));

        row.addView(a.tv("📎", 22, a.GREEN, Typeface.NORMAL), new LinearLayout.LayoutParams(a.dp(40), -2));
        row.addView(a.tv(title, 14, a.TEXT, Typeface.BOLD), new LinearLayout.LayoutParams(0, -2, 1));
        row.addView(a.tv(status, 12, a.GRAY, Typeface.NORMAL));

        return row;
    }

    public static void showStatusPengajuan(MainActivity a) {
        a.setPage("layanan", false, "Status Pengajuan");
        a.pageContent.addView(a.tv("Pengajuan berhasil diterima", 20, a.TEXT, Typeface.BOLD));
        a.pageContent.addView(a.space(1, 10));
        a.pageContent.addView(a.tv("Status pengajuan Anda sedang diproses oleh admin desa.", 13, a.GRAY, Typeface.NORMAL));
        a.addBottomNav();
    }

    public static LinearLayout timelineRow(MainActivity a, String title, String desc, boolean active) {
        LinearLayout row = a.hbox();
        row.setPadding(0, a.dp(10), 0, a.dp(10));
        row.addView(a.tv(active ? "✅" : "○", 20, active ? a.GREEN : a.GRAY, Typeface.BOLD));
        row.addView(a.space(10, 1));

        LinearLayout txt = a.vbox();
        txt.addView(a.tv(title, 14, a.TEXT, Typeface.BOLD));
        txt.addView(a.tv(desc, 12, a.GRAY, Typeface.NORMAL));
        row.addView(txt);

        return row;
    }

    public static LinearLayout requestCard(MainActivity a, JSONObject o) {
        LinearLayout card = a.vbox();
        card.setPadding(a.dp(16), a.dp(16), a.dp(16), a.dp(16));
        card.setBackground(a.strokeBg(Color.WHITE, a.BORDER, 16));
        card.addView(a.tv("Pengajuan Layanan", 15, a.TEXT, Typeface.BOLD));
        card.addView(a.tv("Data pengajuan tersimpan.", 12, a.GRAY, Typeface.NORMAL));
        return card;
    }

    public static void updateRequestStatus(MainActivity a, String id, String status) {
        a.toast("Status diperbarui: " + status);
    }
}