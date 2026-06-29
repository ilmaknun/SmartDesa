package com.example.desaku;

import android.app.*;
import android.os.*;
import android.content.*;
import android.graphics.Color;
import android.net.Uri;
import android.provider.MediaStore;
import android.text.InputType;
import android.view.*;
import android.widget.*;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import org.json.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class ComplaintSegment {

    public static void showComplaints(MainActivity a) {
        a.setPage("pengaduan", false, "Pengaduan Warga");
        ImageView hero = new ImageView(a);
        hero.setImageResource(a.getResources().getIdentifier("hero_village", "drawable", a.getPackageName()));
        hero.setScaleType(ImageView.ScaleType.CENTER_CROP);
        hero.setBackground(a.bg(a.GREEN_SOFT, 18));
        a.pageContent.addView(hero, new LinearLayout.LayoutParams(-1, a.dp(150)));
        a.pageContent.addView(a.space(1, 12));
        TextView info = a.tv("Sampaikan keluhan atau masalah di desa. Data tersimpan di HP dan bisa diedit/hapus.", 13, a.GRAY, Typeface.NORMAL);
        info.setGravity(Gravity.CENTER);
        a.pageContent.addView(info);
        a.pageContent.addView(a.space(1, 12));
        TextView add = a.button("+  Buat Pengaduan", a.GREEN);
        add.setOnClickListener(v -> a.showComplaintForm(-1));
        a.pageContent.addView(add);
        a.pageContent.addView(a.space(1, 18));
        a.section("Riwayat Pengaduan");
        JSONArray arr = a.getArray("complaints");
        if (arr.length() == 0) a.pageContent.addView(a.empty("Belum ada pengaduan."));
        for (int i = arr.length() - 1; i >= 0; i--) {
            JSONObject o = arr.optJSONObject(i);
            a.pageContent.addView(a.complaintCard(o, i));
            a.pageContent.addView(a.space(1, 10));
        }
        a.addBottomNav();
    
    }

    public static LinearLayout complaintCard(MainActivity a, JSONObject o, int index) {
        LinearLayout c = (LinearLayout) a.card();
        LinearLayout top = a.hbox();
        TextView icon = a.tv("⚠️", 22, a.ORANGE, Typeface.NORMAL);
        icon.setGravity(Gravity.CENTER);
        icon.setBackground(a.bg(Color.parseColor("#FFF3E6"), 12));
        top.addView(icon, new LinearLayout.LayoutParams(a.dp(48), a.dp(48)));
        top.addView(a.space(12, 1));
        LinearLayout txts = a.vbox();
        txts.addView(a.tv(o.optString("title"), 14, a.TEXT, Typeface.BOLD));
        txts.addView(a.tv(o.optString("location"), 12, a.GRAY, Typeface.NORMAL));
        txts.addView(a.tv(o.optString("date"), 11, a.GRAY, Typeface.NORMAL));
        top.addView(txts, new LinearLayout.LayoutParams(0, -2, 1));
        TextView st = a.tv(o.optString("status"), 11, a.statusColor(o.optString("status")), Typeface.BOLD);
        st.setPadding(a.dp(8), a.dp(5), a.dp(8), a.dp(5));
        st.setBackground(a.bg(a.statusBg(o.optString("status")), 12));
        top.addView(st);
        c.addView(top);
        c.addView(a.space(1, 8));
        c.addView(a.tv(o.optString("desc"), 12, a.TEXT, Typeface.NORMAL));
        String photo = o.optString("photo");
        if (photo.length() > 0) {
            try {
                ImageView img = new ImageView(a);
                img.setImageURI(Uri.parse(photo));
                img.setScaleType(ImageView.ScaleType.CENTER_CROP);
                c.addView(a.space(1, 8));
                c.addView(img, new LinearLayout.LayoutParams(-1, a.dp(130)));
            } catch (Exception ignored) {}
        }
        LinearLayout acts = a.hbox();
        acts.setGravity(Gravity.RIGHT);
        TextView edit = a.tv("Edit", 12, a.GREEN, Typeface.BOLD);
        edit.setPadding(a.dp(12), a.dp(8), a.dp(12), a.dp(8));
        edit.setOnClickListener(v -> a.showComplaintForm(index));
        TextView del = a.tv("Hapus", 12, Color.RED, Typeface.BOLD);
        del.setPadding(a.dp(12), a.dp(8), a.dp(12), a.dp(8));
        del.setOnClickListener(v -> a.confirmDelete("complaints", index, () -> a.showComplaints()));
        acts.addView(edit); acts.addView(del);
        c.addView(acts);
        return c;
    
    }

    public static int statusColor(MainActivity a, String s) {
        if (s.contains("Selesai")) return a.GREEN;
        if (s.contains("Diproses")) return a.ORANGE;
        return Color.RED;
    
    }

    public static int statusBg(MainActivity a, String s) {
        if (s.contains("Selesai")) return Color.parseColor("#EAF7EF");
        if (s.contains("Diproses")) return Color.parseColor("#FFF3E0");
        return Color.parseColor("#FEE2E2");
    
    }

    public static void showComplaintForm(MainActivity a, int editIndex) {
        a.setPage("pengaduan", false, editIndex >= 0 ? "Edit Pengaduan" : "Buat Pengaduan");
        JSONArray arr = a.getArray("complaints");
        JSONObject old = editIndex >= 0 ? arr.optJSONObject(editIndex) : null;
        a.pickedImageUri = null;

        EditText title = a.input("Judul masalah, contoh: Jalan rusak RT 03", old == null ? "" : old.optString("title"));
        Spinner cat = a.spinner(new String[]{"Jalan Rusak", "Lampu Jalan Mati", "Sampah Menumpuk", "Air Bersih Keruh", "Keamanan", "Lainnya"});
        if (old != null) a.setSpinnerValue(cat, old.optString("category"));
        EditText loc = a.input("Lokasi / RT / RW", old == null ? "" : old.optString("location"));
        EditText desc = a.input("Deskripsi masalah", old == null ? "" : old.optString("desc"));
        desc.setMinLines(4);
        desc.setGravity(Gravity.TOP);
        Spinner status = a.spinner(new String[]{"Dalam Proses", "Diproses", "Selesai", "Ditolak"});
        if (old != null) a.setSpinnerValue(status, old.optString("status"));
        a.pickedImagePreview = new ImageView(a);
        a.pickedImagePreview.setBackground(a.strokeBg(Color.WHITE, a.BORDER, 14));
        a.pickedImagePreview.setImageResource(a.getResources().getIdentifier("hero_village", "drawable", a.getPackageName()));
        a.pickedImagePreview.setScaleType(ImageView.ScaleType.CENTER_CROP);
        if (old != null && old.optString("photo").length() > 0) {
            try { a.pickedImagePreview.setImageURI(Uri.parse(old.optString("photo"))); } catch(Exception ignored) {}
        }
        TextView pick = a.button("Pilih Foto dari Galeri", a.BLUE);
        pick.setOnClickListener(v -> a.pickImage());

        a.pageContent.addView(a.label("Judul Pengaduan")); a.pageContent.addView(title);
        a.pageContent.addView(a.label("Kategori Masalah")); a.pageContent.addView(cat);
        a.pageContent.addView(a.label("Lokasi")); a.pageContent.addView(loc);
        a.pageContent.addView(a.label("Deskripsi")); a.pageContent.addView(desc);
        a.pageContent.addView(a.label("Foto Bukti")); a.pageContent.addView(a.pickedImagePreview, new LinearLayout.LayoutParams(-1, a.dp(150))); a.pageContent.addView(a.space(1, 8)); a.pageContent.addView(pick);
        a.pageContent.addView(a.label("Status")); a.pageContent.addView(status);
        a.pageContent.addView(a.space(1, 18));
        TextView save = a.button(editIndex >= 0 ? "Simpan Perubahan" : "Kirim Pengaduan", a.GREEN);
        save.setOnClickListener(v -> {
            if (title.getText().toString().trim().isEmpty() || loc.getText().toString().trim().isEmpty()) {
                a.toast("Judul dan lokasi wajib diisi");
                return;
            }
            try {
                JSONObject o = new JSONObject();
                o.put("id", old == null ? System.currentTimeMillis() : old.optLong("id"));
                o.put("title", title.getText().toString());
                o.put("category", cat.getSelectedItem().toString());
                o.put("location", loc.getText().toString());
                o.put("desc", desc.getText().toString());
                o.put("status", status.getSelectedItem().toString());
                o.put("date", old == null ? a.now() : old.optString("date"));
                String photo = old == null ? "" : old.optString("photo");
                if (a.pickedImageUri != null) photo = a.pickedImageUri.toString();
                o.put("photo", photo);
                if (editIndex >= 0) arr.put(editIndex, o); else arr.put(o);
                a.saveArray("complaints", arr);
                a.addNotification("Pengaduan", "Pengaduan \"" + title.getText().toString() + "\" berhasil disimpan.");
                a.showComplaints();
            } catch (Exception e) { a.toast("Gagal menyimpan data"); }
        });
        a.pageContent.addView(save);
        a.addBottomNav();
    
    }

}
