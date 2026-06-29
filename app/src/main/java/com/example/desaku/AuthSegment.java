package com.example.desaku;

import android.app.*;
import android.os.*;
import android.graphics.Color;
import android.text.InputType;
import android.view.*;
import android.widget.*;
import android.graphics.Typeface;

public class AuthSegment {

    public static void showSplash(MainActivity a) {
        a.mainRoot = a.vbox();
        a.mainRoot.setGravity(Gravity.CENTER);
        a.mainRoot.setPadding(a.dp(26), a.dp(26), a.dp(26), a.dp(26));
        a.mainRoot.setBackgroundResource(a.getResources().getIdentifier("bg_splash_pattern", "drawable", a.getPackageName()));
        a.setContentView(a.mainRoot);

        Space top = new Space(a);
        a.mainRoot.addView(top, new LinearLayout.LayoutParams(1, 0, 1));

        ImageView logo = new ImageView(a);
        logo.setImageResource(a.getResources().getIdentifier("ic_launcher_smartdesa", "drawable", a.getPackageName()));
        a.mainRoot.addView(logo, new LinearLayout.LayoutParams(a.dp(150), a.dp(150)));

        TextView name = a.tv("SmartDesa", 34, a.GREEN_DARK, Typeface.BOLD);
        name.setGravity(Gravity.CENTER);
        a.mainRoot.addView(name);

        TextView sub = a.tv("Layanan Administrasi Desa\nBerbasis Mobile", 15, a.TEXT, Typeface.BOLD);
        sub.setGravity(Gravity.CENTER);
        a.mainRoot.addView(sub);

        Space bottom = new Space(a);
        a.mainRoot.addView(bottom, new LinearLayout.LayoutParams(1, 0, 1));

        ImageView village = new ImageView(a);
        village.setImageResource(a.getResources().getIdentifier("hero_village", "drawable", a.getPackageName()));
        village.setScaleType(ImageView.ScaleType.CENTER_CROP);
        a.mainRoot.addView(village, new LinearLayout.LayoutParams(-1, a.dp(150)));

        new Handler().postDelayed(() -> a.showLogin(), 1300);
    }

    public static void showLogin(MainActivity a) {
        a.mainRoot = a.vbox();
        a.mainRoot.setPadding(a.dp(24), a.dp(32), a.dp(24), a.dp(24));
        a.mainRoot.setBackgroundResource(a.getResources().getIdentifier("bg_splash_pattern", "drawable", a.getPackageName()));
        a.setContentView(a.mainRoot);

        ScrollView sv = new ScrollView(a);
        LinearLayout box = a.vbox();
        sv.addView(box);
        a.mainRoot.addView(sv, new LinearLayout.LayoutParams(-1, 0, 1));

        box.addView(a.space(1, 40));
        box.addView(a.tv("Selamat Datang 👋", 22, a.TEXT, Typeface.BOLD));
        box.addView(a.tv("Masuk untuk melanjutkan", 13, a.GRAY, Typeface.NORMAL));
        box.addView(a.space(1, 18));

        box.addView(a.label("Email atau NIK"));
        EditText email = a.input("Masukkan email atau NIK", "");
        box.addView(email);

        box.addView(a.label("Password"));
        EditText pass = a.input("Masukkan password", "");
        pass.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        box.addView(pass);

        TextView forgot = a.tv("Lupa Password", 12, a.GREEN, Typeface.BOLD);
        box.addView(forgot);

        box.addView(a.space(1, 18));

        TextView login = a.button("Masuk", a.GREEN);
        login.setOnClickListener(v -> a.showHome());
        box.addView(login);

        box.addView(a.space(1, 10));

        TextView daftar = a.tv("Daftar", 14, a.GREEN, Typeface.BOLD);
        daftar.setGravity(Gravity.CENTER);
        daftar.setPadding(a.dp(14), a.dp(11), a.dp(14), a.dp(11));
        daftar.setBackground(a.strokeBg(Color.WHITE, a.GREEN, 12));
        daftar.setOnClickListener(v -> showRegister(a));
        box.addView(daftar);

        box.addView(a.space(1, 18));

        TextView note = a.tv("Belum punya akun? Daftar Sekarang", 12, a.TEXT, Typeface.NORMAL);
        note.setGravity(Gravity.CENTER);
        note.setOnClickListener(v -> showRegister(a));
        box.addView(note);

        box.addView(a.space(1, 60));

        ImageView village = new ImageView(a);
        village.setImageResource(a.getResources().getIdentifier("hero_village", "drawable", a.getPackageName()));
        village.setScaleType(ImageView.ScaleType.CENTER_CROP);
        box.addView(village, new LinearLayout.LayoutParams(-1, a.dp(140)));
    }

    public static void showRegister(MainActivity a) {
        a.mainRoot = a.vbox();
        a.mainRoot.setPadding(a.dp(24), a.dp(32), a.dp(24), a.dp(24));
        a.mainRoot.setBackgroundResource(a.getResources().getIdentifier("bg_splash_pattern", "drawable", a.getPackageName()));
        a.setContentView(a.mainRoot);

        ScrollView sv = new ScrollView(a);
        LinearLayout box = a.vbox();
        sv.addView(box);
        a.mainRoot.addView(sv, new LinearLayout.LayoutParams(-1, 0, 1));

        box.addView(a.space(1, 30));
        box.addView(a.tv("Daftar Akun", 24, a.TEXT, Typeface.BOLD));
        box.addView(a.tv("Buat akun warga SmartDesa", 13, a.GRAY, Typeface.NORMAL));
        box.addView(a.space(1, 20));

        box.addView(a.label("Nama Lengkap"));
        EditText nama = a.input("Masukkan nama lengkap", "");
        box.addView(nama);

        box.addView(a.label("NIK"));
        EditText nik = a.input("Masukkan NIK", "");
        nik.setInputType(InputType.TYPE_CLASS_NUMBER);
        box.addView(nik);

        box.addView(a.label("Email"));
        EditText email = a.input("Masukkan email", "");
        email.setInputType(InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS);
        box.addView(email);

        box.addView(a.label("Password"));
        EditText password = a.input("Masukkan password", "");
        password.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        box.addView(password);

        box.addView(a.label("Konfirmasi Password"));
        EditText konfirmasi = a.input("Ulangi password", "");
        konfirmasi.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        box.addView(konfirmasi);

        box.addView(a.space(1, 18));

        TextView btnDaftar = a.button("Daftar", a.GREEN);
        btnDaftar.setOnClickListener(v -> {
            if (nama.getText().toString().trim().isEmpty()
                    || nik.getText().toString().trim().isEmpty()
                    || email.getText().toString().trim().isEmpty()
                    || password.getText().toString().trim().isEmpty()
                    || konfirmasi.getText().toString().trim().isEmpty()) {

                a.toast("Semua data wajib diisi");

            } else if (!password.getText().toString().equals(konfirmasi.getText().toString())) {

                a.toast("Password tidak sama");

            } else {

                a.toast("Pendaftaran berhasil. Silakan login.");
                showLogin(a);
            }
        });
        box.addView(btnDaftar);

        box.addView(a.space(1, 12));

        TextView kembali = a.tv("Sudah punya akun? Masuk", 13, a.GREEN, Typeface.BOLD);
        kembali.setGravity(Gravity.CENTER);
        kembali.setPadding(a.dp(14), a.dp(12), a.dp(14), a.dp(12));
        kembali.setOnClickListener(v -> showLogin(a));
        box.addView(kembali);
    }
}