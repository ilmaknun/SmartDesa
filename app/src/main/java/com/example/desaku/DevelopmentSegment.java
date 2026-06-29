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

public class DevelopmentSegment {

    public static void showDevelopment(MainActivity a) {
        a.setPage("pembangunan", false, "Pembangunan Desa");
        a.pageContent.addView(a.largeBanner("Daftar program pembangunan, progress real-time, dokumentasi kegiatan, serta anggaran dan realisasi."));
        a.pageContent.addView(a.space(1, 14));
        a.addProgram("Pembangunan Jalan Desa", "Pembangunan jalan penghubung RT 03 menuju balai desa.", 80, "Rp 120.000.000");
        a.addProgram("Renovasi Posyandu", "Perbaikan ruang layanan kesehatan ibu dan anak.", 55, "Rp 45.000.000");
        a.addProgram("Lampu Jalan Umum", "Pemasangan lampu LED hemat energi pada 12 titik.", 35, "Rp 30.000.000");
        a.addBottomNav();
    
    }

    public static LinearLayout largeBanner(MainActivity a, String text) {
        LinearLayout b = (LinearLayout) a.card();
        ImageView img = new ImageView(a);
        img.setImageResource(a.getResources().getIdentifier("hero_village", "drawable", a.getPackageName()));
        img.setScaleType(ImageView.ScaleType.CENTER_CROP);
        b.addView(img, new LinearLayout.LayoutParams(-1, a.dp(120)));
        b.addView(a.space(1, 8));
        b.addView(a.tv(text, 13, a.GRAY, Typeface.NORMAL));
        return b;
    
    }

    public static void addProgram(MainActivity a, String title, String desc, int progress, String budget) {
        LinearLayout c = (LinearLayout) a.card();
        c.addView(a.tv(title, 15, a.TEXT, Typeface.BOLD));
        c.addView(a.tv(desc, 12, a.GRAY, Typeface.NORMAL));
        c.addView(a.space(1, 8));
        LinearLayout row = a.hbox(); row.addView(a.tv("Progress", 12, a.TEXT, Typeface.BOLD), new LinearLayout.LayoutParams(0, -2, 1)); row.addView(a.tv(progress + "%", 12, a.GREEN, Typeface.BOLD)); c.addView(row);
        ProgressBar pb = new ProgressBar(a, null, android.R.attr.progressBarStyleHorizontal);
        pb.setProgress(progress);
        c.addView(pb, new LinearLayout.LayoutParams(-1, a.dp(18)));
        c.addView(a.tv("Anggaran: " + budget, 12, a.TEXT, Typeface.NORMAL));
        a.pageContent.addView(c); a.pageContent.addView(a.space(1, 10));
    
    }

}
