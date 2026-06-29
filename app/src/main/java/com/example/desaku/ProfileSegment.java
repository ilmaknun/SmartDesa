package com.example.desaku;

import android.graphics.Color;
import android.graphics.Typeface;
import android.text.InputType;
import android.view.Gravity;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

public class ProfileSegment {

    public static void showProfile(MainActivity a) {
        a.setPage("profil", false, "Profil & Pengaturan");

        LinearLayout header = a.vbox();
        header.setGravity(Gravity.CENTER);
        header.setPadding(a.dp(16), a.dp(18), a.dp(16), a.dp(18));
        header.setBackground(a.bg(a.GREEN, 0));

        if (a.pickedImageUri != null) {
            ImageView foto = new ImageView(a);
            foto.setImageURI(a.pickedImageUri);
            foto.setScaleType(ImageView.ScaleType.CENTER_CROP);
            foto.setBackground(a.bg(Color.WHITE, 50));
            header.addView(foto, new LinearLayout.LayoutParams(a.dp(90), a.dp(90)));
        } else {
            TextView avatar = a.tv("👨🏻‍💼", 54, Color.WHITE, Typeface.NORMAL);
            avatar.setGravity(Gravity.CENTER);
            avatar.setBackground(a.bg(Color.WHITE, 50));
            header.addView(avatar, new LinearLayout.LayoutParams(a.dp(90), a.dp(90)));
        }

        TextView nama = a.tv("Andi Pratama", 18, Color.WHITE, Typeface.BOLD);
        nama.setGravity(Gravity.CENTER);
        header.addView(nama);

        TextView desa = a.tv("Warga Desa Sejahtera", 12, Color.WHITE, Typeface.NORMAL);
        desa.setGravity(Gravity.CENTER);
        header.addView(desa);

        a.pageContent.addView(header, new LinearLayout.LayoutParams(-1, a.dp(185)));
        a.pageContent.addView(a.space(1, 10));

        a.pageContent.addView(menuProfile(a, "👤", "Edit Profil", "", v -> showEditProfile(a)));
        a.pageContent.addView(menuProfile(a, "🔒", "Ubah Password", "", v -> showChangePassword(a)));
        a.pageContent.addView(menuProfile(a, "🔔", "Notifikasi", "", v -> a.showNotifications()));
        a.pageContent.addView(menuProfile(a, "🌐", "Bahasa", "Indonesia", v -> showLanguage(a)));
        a.pageContent.addView(menuProfile(a, "ℹ️", "Tentang Aplikasi", "Versi 1.0.0", v -> showAbout(a)));

        a.pageContent.addView(a.space(1, 12));

        TextView logout = a.tv("↩  Keluar / Logout", 14, Color.RED, Typeface.BOLD);
        logout.setPadding(a.dp(18), a.dp(16), a.dp(18), a.dp(16));
        logout.setBackground(a.bg(Color.WHITE, 0));
        logout.setOnClickListener(v -> a.showLogin());
        a.pageContent.addView(logout);

        a.addBottomNav();
    }

    private static LinearLayout menuProfile(MainActivity a, String icon, String title, String value, android.view.View.OnClickListener listener) {
        LinearLayout row = a.hbox();
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(a.dp(18), a.dp(14), a.dp(18), a.dp(14));
        row.setBackground(a.bg(Color.WHITE, 0));
        row.setOnClickListener(listener);

        TextView ic = a.tv(icon, 20, a.TEXT, Typeface.NORMAL);
        ic.setGravity(Gravity.CENTER);
        row.addView(ic, new LinearLayout.LayoutParams(a.dp(38), a.dp(38)));

        TextView txt = a.tv(title, 14, a.TEXT, Typeface.BOLD);
        row.addView(txt, new LinearLayout.LayoutParams(0, -2, 1));

        if (!value.isEmpty()) {
            TextView val = a.tv(value, 12, a.GRAY, Typeface.NORMAL);
            row.addView(val);
        }

        TextView arrow = a.tv("›", 24, a.GRAY, Typeface.BOLD);
        row.addView(arrow, new LinearLayout.LayoutParams(a.dp(24), -2));

        return row;
    }

    public static void showEditProfile(MainActivity a) {
        a.setPage("profil", false, "Edit Profil");

        LinearLayout card = a.vbox();
        card.setPadding(a.dp(18), a.dp(18), a.dp(18), a.dp(18));
        card.setBackground(a.strokeBg(Color.WHITE, a.BORDER, 18));

        ImageView foto = new ImageView(a);
        foto.setScaleType(ImageView.ScaleType.CENTER_CROP);
        foto.setBackground(a.bg(a.GREEN_SOFT, 50));

        if (a.pickedImageUri != null) {
            foto.setImageURI(a.pickedImageUri);
        } else {
            foto.setImageResource(a.getResources().getIdentifier("ic_profile", "drawable", a.getPackageName()));
        }

        a.pickedImagePreview = foto;

        LinearLayout fotoWrap = a.vbox();
        fotoWrap.setGravity(Gravity.CENTER);
        fotoWrap.addView(foto, new LinearLayout.LayoutParams(a.dp(100), a.dp(100)));

        TextView gantiFoto = a.tv("Ganti Foto Profil", 13, a.GREEN, Typeface.BOLD);
        gantiFoto.setGravity(Gravity.CENTER);
        gantiFoto.setPadding(a.dp(12), a.dp(10), a.dp(12), a.dp(10));
        gantiFoto.setOnClickListener(v -> a.pickImage());
        fotoWrap.addView(gantiFoto);

        card.addView(fotoWrap);
        card.addView(a.space(1, 12));

        card.addView(a.label("Nama Lengkap"));
        EditText nama = a.input("Masukkan nama lengkap", "Andi Pratama");
        card.addView(nama);

        card.addView(a.label("NIK"));
        EditText nik = a.input("Masukkan NIK", "7403010101010001");
        nik.setInputType(InputType.TYPE_CLASS_NUMBER);
        card.addView(nik);

        card.addView(a.label("Nomor HP"));
        EditText hp = a.input("Masukkan nomor HP", "081234567890");
        hp.setInputType(InputType.TYPE_CLASS_PHONE);
        card.addView(hp);

        card.addView(a.label("Alamat"));
        EditText alamat = a.input("Masukkan alamat", "Desa Sejahtera");
        card.addView(alamat);

        card.addView(a.space(1, 18));

        TextView simpan = a.button("Simpan Perubahan", a.GREEN);
        simpan.setOnClickListener(v -> {
            if (nama.getText().toString().trim().isEmpty()
                    || nik.getText().toString().trim().isEmpty()
                    || hp.getText().toString().trim().isEmpty()
                    || alamat.getText().toString().trim().isEmpty()) {
                a.toast("Semua data wajib diisi");
            } else {
                a.toast("Profil berhasil diperbarui");
                showProfile(a);
            }
        });
        card.addView(simpan);

        a.pageContent.addView(card);
        a.addBottomNav();
    }

    public static void showChangePassword(MainActivity a) {
        a.setPage("profil", false, "Ubah Password");

        LinearLayout card = a.vbox();
        card.setPadding(a.dp(18), a.dp(18), a.dp(18), a.dp(18));
        card.setBackground(a.strokeBg(Color.WHITE, a.BORDER, 18));

        card.addView(a.label("Password Lama"));
        EditText lama = a.input("Masukkan password lama", "");
        lama.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        card.addView(lama);

        card.addView(a.label("Password Baru"));
        EditText baru = a.input("Masukkan password baru", "");
        baru.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        card.addView(baru);

        card.addView(a.label("Konfirmasi Password Baru"));
        EditText konfirmasi = a.input("Ulangi password baru", "");
        konfirmasi.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        card.addView(konfirmasi);

        card.addView(a.space(1, 18));

        TextView simpan = a.button("Simpan Password", a.GREEN);
        simpan.setOnClickListener(v -> {
            if (lama.getText().toString().trim().isEmpty()
                    || baru.getText().toString().trim().isEmpty()
                    || konfirmasi.getText().toString().trim().isEmpty()) {
                a.toast("Semua password wajib diisi");
            } else if (baru.getText().toString().length() < 6) {
                a.toast("Password baru minimal 6 karakter");
            } else if (!baru.getText().toString().equals(konfirmasi.getText().toString())) {
                a.toast("Konfirmasi password tidak sama");
            } else {
                a.toast("Password berhasil diubah");
                showProfile(a);
            }
        });
        card.addView(simpan);

        a.pageContent.addView(card);
        a.addBottomNav();
    }

    public static void showLanguage(MainActivity a) {
        a.setPage("profil", false, "Bahasa");
        a.pageContent.addView(optionCard(a, "🇮🇩", "Indonesia", "Bahasa utama aplikasi", true));
        a.pageContent.addView(a.space(1, 10));
        a.pageContent.addView(optionCard(a, "🇬🇧", "English", "Belum tersedia", false));
        a.addBottomNav();
    }

    public static LinearLayout optionCard(MainActivity a, String icon, String title, String desc, boolean active) {
        LinearLayout card = a.hbox();
        card.setGravity(Gravity.CENTER_VERTICAL);
        card.setPadding(a.dp(16), a.dp(16), a.dp(16), a.dp(16));
        card.setBackground(a.strokeBg(Color.WHITE, active ? a.GREEN : a.BORDER, 18));

        TextView ic = a.tv(icon, 26, a.TEXT, Typeface.NORMAL);
        card.addView(ic, new LinearLayout.LayoutParams(a.dp(42), a.dp(42)));

        LinearLayout txt = a.vbox();
        txt.addView(a.tv(title, 15, a.TEXT, Typeface.BOLD));
        txt.addView(a.tv(desc, 12, a.GRAY, Typeface.NORMAL));
        card.addView(txt, new LinearLayout.LayoutParams(0, -2, 1));

        TextView check = a.tv(active ? "✓" : "›", 18, active ? a.GREEN : a.GRAY, Typeface.BOLD);
        card.addView(check);

        return card;
    }

    public static void showAbout(MainActivity a) {
        a.setPage("profil", false, "Tentang Aplikasi");

        LinearLayout card = a.vbox();
        card.setPadding(a.dp(18), a.dp(18), a.dp(18), a.dp(18));
        card.setBackground(a.strokeBg(Color.WHITE, a.BORDER, 18));

        TextView logo = a.tv("🏡", 50, a.GREEN, Typeface.BOLD);
        logo.setGravity(Gravity.CENTER);
        card.addView(logo);

        TextView title = a.tv("SmartDesa", 24, a.GREEN, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        card.addView(title);

        TextView versi = a.tv("Versi 1.0.0", 13, a.GRAY, Typeface.NORMAL);
        versi.setGravity(Gravity.CENTER);
        card.addView(versi);

        card.addView(a.space(1, 16));
        card.addView(a.tv("SmartDesa adalah aplikasi layanan administrasi desa berbasis mobile yang membantu warga mengakses layanan, pengaduan, notifikasi, dan informasi desa secara lebih mudah.", 14, a.TEXT, Typeface.NORMAL));

        a.pageContent.addView(card);
        a.addBottomNav();
    }
}