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

public class UmkmSegment {

    public static void showUMKM(MainActivity a) {
        a.setPage("umkm", false, "Potensi & UMKM");
        a.pageContent.addView(a.tv("Data potensi desa, direktori UMKM, promosi produk, dan kategori produk lokal.", 13, a.GRAY, Typeface.NORMAL));
        a.pageContent.addView(a.space(1, 12));
        String[][] products = {{"Keripik Pisang", "Makanan ringan", "Rp 12.000"}, {"Batik Desa", "Kerajinan", "Rp 85.000"}, {"Madu Hutan", "Produk alam", "Rp 45.000"}, {"Kopi Robusta", "Minuman", "Rp 35.000"}};
        for (int i = 0; i < products.length; i += 2) {
            LinearLayout row = a.hbox();
            row.addView(a.productCard(products[i][0], products[i][1], products[i][2]), new LinearLayout.LayoutParams(0, a.dp(165), 1));
            row.addView(a.space(10, 1));
            if (i + 1 < products.length) row.addView(a.productCard(products[i+1][0], products[i+1][1], products[i+1][2]), new LinearLayout.LayoutParams(0, a.dp(165), 1));
            a.pageContent.addView(row); a.pageContent.addView(a.space(1, 10));
        }
        a.addBottomNav();
    
    }

    public static LinearLayout productCard(MainActivity a, String name, String cat, String price) {
        LinearLayout c = (LinearLayout) a.card();
        c.setGravity(Gravity.CENTER_HORIZONTAL);
        TextView img = a.tv("🏪", 38, a.GREEN, Typeface.NORMAL);
        img.setGravity(Gravity.CENTER); img.setBackground(a.bg(a.GREEN_SOFT, 18));
        c.addView(img, new LinearLayout.LayoutParams(-1, a.dp(72)));
        c.addView(a.space(1, 8));
        c.addView(a.tv(name, 13, a.TEXT, Typeface.BOLD));
        c.addView(a.tv(cat, 11, a.GRAY, Typeface.NORMAL));
        c.addView(a.tv(price, 12, a.GREEN, Typeface.BOLD));
        return c;
    
    }

}
