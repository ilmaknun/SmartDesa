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

public class ForumSegment {

    public static void showForum(MainActivity a) {
        a.setPage("forum", false, "Forum Warga");
        a.pageContent.addView(a.tv("Diskusi topik penting, berbagi ide & solusi, voting/survei warga, komentar dan tanggapan.", 13, a.GRAY, Typeface.NORMAL));
        a.pageContent.addView(a.space(1, 12));
        TextView add = a.button("+ Buat Topik Forum", a.GREEN);
        add.setOnClickListener(v -> a.showForumForm());
        a.pageContent.addView(add); a.pageContent.addView(a.space(1, 14));
        JSONArray arr = a.getArray("forum");
        if (arr.length() == 0) a.pageContent.addView(a.empty("Belum ada topik forum."));
        for (int i = arr.length() - 1; i >= 0; i--) {
            JSONObject o = arr.optJSONObject(i);
            LinearLayout c = (LinearLayout) a.card();
            c.addView(a.tv(o.optString("title"), 14, a.TEXT, Typeface.BOLD));
            c.addView(a.tv(o.optString("author") + " • " + o.optString("date"), 11, a.GRAY, Typeface.NORMAL));
            c.addView(a.space(1, 6)); c.addView(a.tv(o.optString("body"), 12, a.TEXT, Typeface.NORMAL));
            LinearLayout acts = a.hbox(); acts.setGravity(Gravity.RIGHT);
            TextView del = a.tv("Hapus", 12, Color.RED, Typeface.BOLD); del.setPadding(a.dp(8), a.dp(8), a.dp(8), a.dp(8));
            final int idx = i; del.setOnClickListener(v -> a.confirmDelete("forum", idx, () -> a.showForum()));
            acts.addView(del); c.addView(acts);
            a.pageContent.addView(c); a.pageContent.addView(a.space(1, 10));
        }
        a.addBottomNav();
    
    }

    public static void showForumForm(MainActivity a) {
        a.setPage("forum", false, "Topik Forum Baru");
        EditText title = a.input("Judul topik", "");
        EditText name = a.input("Nama penulis", "Warga Desa");
        EditText body = a.input("Isi diskusi / aspirasi", ""); body.setMinLines(5); body.setGravity(Gravity.TOP);
        a.pageContent.addView(a.label("Judul")); a.pageContent.addView(title);
        a.pageContent.addView(a.label("Penulis")); a.pageContent.addView(name);
        a.pageContent.addView(a.label("Isi")); a.pageContent.addView(body);
        a.pageContent.addView(a.space(1, 18));
        TextView save = a.button("Posting Forum", a.GREEN);
        save.setOnClickListener(v -> {
            if (title.getText().toString().trim().isEmpty()) { a.toast("Judul wajib diisi"); return; }
            JSONArray arr = a.getArray("forum");
            try { JSONObject o = new JSONObject(); o.put("id", System.currentTimeMillis()); o.put("title", title.getText().toString()); o.put("author", name.getText().toString()); o.put("body", body.getText().toString()); o.put("date", a.now()); arr.put(o); a.saveArray("forum", arr); a.showForum(); } catch(Exception e) { a.toast("Gagal menyimpan forum"); }
        });
        a.pageContent.addView(save);
        a.addBottomNav();
    
    }

}
