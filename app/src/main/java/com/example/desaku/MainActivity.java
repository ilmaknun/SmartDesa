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

public class MainActivity extends Activity {
    public final int GREEN = Color.parseColor("#078B34");
    public final int GREEN_DARK = Color.parseColor("#066B2A");
    public final int GREEN_SOFT = Color.parseColor("#EAF7EF");
    public final int ORANGE = Color.parseColor("#FF6D00");
    public final int BLUE = Color.parseColor("#1976D2");
    public final int YELLOW = Color.parseColor("#FFC107");
    public final int PURPLE = Color.parseColor("#7E3FBF");
    public final int CYAN = Color.parseColor("#15B8B4");
    public final int TEXT = Color.parseColor("#111827");
    public final int GRAY = Color.parseColor("#6B7280");
    public final int BORDER = Color.parseColor("#E5E7EB");
    public final int BG = Color.parseColor("#F6FBF7");

    public LinearLayout mainRoot;
    public SharedPreferences pref;
    public String current = "home";
    public Uri pickedImageUri = null;
    public ImageView pickedImagePreview;
    public static final int PICK_IMAGE = 702;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        pref = getSharedPreferences("smartdesa_data", MODE_PRIVATE);
        seedDataIfEmpty();
        showSplash();
    }    public void showSplash() {
        AuthSegment.showSplash(this);
    }    public void showLogin() {
        AuthSegment.showLogin(this);
    }


    public int dp(float v) { return (int) (v * getResources().getDisplayMetrics().density + 0.5f); }

    public TextView tv(String text, float sp, int color, int style) {
        TextView t = new TextView(this);
        t.setText(text);
        t.setTextSize(sp);
        t.setTextColor(color);
        t.setTypeface(Typeface.DEFAULT, style);
        t.setIncludeFontPadding(true);
        return t;
    }

    public GradientDrawable bg(int color, float radius) {
        GradientDrawable g = new GradientDrawable();
        g.setColor(color);
        g.setCornerRadius(dp(radius));
        return g;
    }

    public GradientDrawable strokeBg(int color, int strokeColor, float radius) {
        GradientDrawable g = bg(color, radius);
        g.setStroke(dp(1), strokeColor);
        return g;
    }

    public LinearLayout vbox() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        return l;
    }

    public LinearLayout hbox() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.HORIZONTAL);
        l.setGravity(Gravity.CENTER_VERTICAL);
        return l;
    }

    public Space space(int w, int h) {
        Space s = new Space(this);
        s.setLayoutParams(new LinearLayout.LayoutParams(dp(w), dp(h)));
        return s;
    }

    public TextView button(String label, int color) {
        TextView b = tv(label, 14, Color.WHITE, Typeface.BOLD);
        b.setGravity(Gravity.CENTER);
        b.setPadding(dp(14), dp(11), dp(14), dp(11));
        b.setBackground(bg(color, 12));
        return b;
    }

    public void setPage(String active, boolean homeToolbar, String title) {
        current = active;
        mainRoot = vbox();
        mainRoot.setBackgroundColor(BG);
        setContentView(mainRoot);

        ScrollView sv = new ScrollView(this);
        sv.setFillViewport(false);
        LinearLayout content = vbox();
        content.setPadding(dp(18), dp(16), dp(18), dp(16));
        sv.addView(content);
        mainRoot.addView(sv, new LinearLayout.LayoutParams(-1, 0, 1));

        if (homeToolbar) addHomeToolbar(content); else addSubToolbar(content, title);
        pageContent = content;
    }

    public LinearLayout pageContent;

    public void addHomeToolbar(LinearLayout content) {
        LinearLayout row = hbox();
        ImageView logo = new ImageView(this);
        logo.setImageResource(getResources().getIdentifier("ic_launcher_smartdesa", "drawable", getPackageName()));
        row.addView(logo, new LinearLayout.LayoutParams(dp(42), dp(42)));
        TextView title = tv("SmartDesa", 24, GREEN, Typeface.BOLD);
        row.addView(title);
        Space sp = new Space(this);
        row.addView(sp, new LinearLayout.LayoutParams(0, 1, 1));
        ImageView bell = new ImageView(this);
        bell.setImageResource(getResources().getIdentifier("ic_bell", "drawable", getPackageName()));
        bell.setPadding(dp(8), dp(8), dp(8), dp(8));
        bell.setOnClickListener(v -> NotificationSegment.showNotifications(this));
        row.addView(bell, new LinearLayout.LayoutParams(dp(42), dp(42)));
        content.addView(row);
        content.addView(space(1, 8));
    }

    public void addSubToolbar(LinearLayout content, String title) {
        LinearLayout row = hbox();
        ImageView back = new ImageView(this);
        back.setImageResource(getResources().getIdentifier("ic_back", "drawable", getPackageName()));
        back.setPadding(dp(7), dp(7), dp(7), dp(7));
        back.setBackground(bg(Color.WHITE, 12));
        back.setOnClickListener(v -> showHome());
        row.addView(back, new LinearLayout.LayoutParams(dp(42), dp(42)));
        row.addView(space(10, 1));
        row.addView(tv(title, 20, TEXT, Typeface.BOLD));
        content.addView(row);
        content.addView(space(1, 12));
    }

    public void addBottomNav() {
        LinearLayout nav = hbox();
        nav.setGravity(Gravity.CENTER);
        nav.setPadding(dp(8), dp(8), dp(8), dp(8));
        nav.setBackground(strokeBg(Color.WHITE, BORDER, 0));
        mainRoot.addView(nav, new LinearLayout.LayoutParams(-1, dp(72)));

        nav.addView(navItem("⌂", "Beranda", current.equals("home"), v -> showHome()), new LinearLayout.LayoutParams(0, -1, 1));
        nav.addView(navItem("▣", "Layanan", current.equals("layanan"), v -> showServices()), new LinearLayout.LayoutParams(0, -1, 1));
        TextView plus = tv("+", 30, Color.WHITE, Typeface.BOLD);
        plus.setGravity(Gravity.CENTER);
        plus.setBackground(bg(GREEN, 24));
        plus.setOnClickListener(v -> showComplaintForm(-1));
        LinearLayout plusWrap = new LinearLayout(this);
        plusWrap.setGravity(Gravity.CENTER);
        plusWrap.addView(plus, new LinearLayout.LayoutParams(dp(52), dp(52)));
        nav.addView(plusWrap, new LinearLayout.LayoutParams(0, -1, 1));
        nav.addView(navItem("🔔", "Notifikasi", current.equals("notif"), v -> showNotifications()), new LinearLayout.LayoutParams(0, -1, 1));
        nav.addView(navItem("👤", "Akun", current.equals("profil"), v -> showProfile()), new LinearLayout.LayoutParams(0, -1, 1));
    }

    public LinearLayout navItem(String icon, String label, boolean active, View.OnClickListener l) {
        LinearLayout box = vbox();
        box.setGravity(Gravity.CENTER);
        TextView i = tv(icon, 20, active ? GREEN : GRAY, Typeface.NORMAL);
        i.setGravity(Gravity.CENTER);
        TextView t = tv(label, 10, active ? GREEN : GRAY, active ? Typeface.BOLD : Typeface.NORMAL);
        t.setGravity(Gravity.CENTER);
        box.addView(i);
        box.addView(t);
        box.setOnClickListener(l);
        return box;
    }

    public ImageView iconView(int res, int color) {
        ImageView img = new ImageView(this);
        img.setImageResource(res);
        img.setPadding(dp(9), dp(9), dp(9), dp(9));
        img.setBackground(bg(color, 10));
        return img;
    }

    public View card() {
        LinearLayout c = vbox();
        c.setPadding(dp(14), dp(14), dp(14), dp(14));
        c.setBackground(strokeBg(Color.WHITE, BORDER, 16));
        return c;
    }

    public void section(String title) {
        LinearLayout row = hbox();
        TextView left = tv(title, 16, TEXT, Typeface.BOLD);
        row.addView(left, new LinearLayout.LayoutParams(0, -2, 1));
        TextView all = tv("Lihat Semua  ›", 12, TEXT, Typeface.NORMAL);
        row.addView(all);
        pageContent.addView(row);
        pageContent.addView(space(1, 8));
    }    public void showHome() {
        HomeSegment.showHome(this);
    }    public LinearLayout menuCard(String title, String iconName, int color, View.OnClickListener listener) {
        return HomeSegment.menuCard(this, title, "", iconName, color, listener);
    }

    public View divider() {
        View v = new View(this);
        v.setBackgroundColor(Color.parseColor("#EEF2F7"));
        v.setLayoutParams(new LinearLayout.LayoutParams(-1, dp(1)));
        return v;
    }    public LinearLayout infoRow(String icon, String label, String value) {
        LinearLayout r = hbox();
        r.setPadding(0, dp(8), 0, dp(8));

        TextView i = tv(icon, 24, GREEN, Typeface.NORMAL);
        i.setGravity(Gravity.CENTER);
        i.setBackground(bg(GREEN_SOFT, 10));
        r.addView(i, new LinearLayout.LayoutParams(dp(44), dp(44)));

        r.addView(space(12, 1));
        r.addView(tv(label, 14, TEXT, Typeface.BOLD), new LinearLayout.LayoutParams(0, -2, 1));
        r.addView(tv(value, 14, TEXT, Typeface.NORMAL));

        return r;
    }   public LinearLayout aiRow(String icon, String title, String desc) {
        LinearLayout r = hbox();
        r.setPadding(0, dp(9), 0, dp(9));

        TextView i = tv(icon, 24, GREEN, Typeface.NORMAL);
        i.setGravity(Gravity.CENTER);
        r.addView(i, new LinearLayout.LayoutParams(dp(46), dp(46)));

        r.addView(space(10, 1));

        LinearLayout txt = vbox();
        txt.addView(tv(title, 13, TEXT, Typeface.BOLD));
        txt.addView(tv(desc, 11, GRAY, Typeface.NORMAL));
        r.addView(txt, new LinearLayout.LayoutParams(0, -2, 1));

        return r;
    }   public void showComplaints() {
        ComplaintSegment.showComplaints(this);
    }    public LinearLayout complaintCard(JSONObject o, int index) {
        return ComplaintSegment.complaintCard(this, o, index);
    }    public int statusColor(String s) {
        return ComplaintSegment.statusColor(this, s);
    }    public int statusBg(String s) {
        return ComplaintSegment.statusBg(this, s);
    }    public void showComplaintForm(int editIndex) {
        ComplaintSegment.showComplaintForm(this, editIndex);
    }

    public TextView label(String s) {
        TextView l = tv(s, 13, TEXT, Typeface.BOLD);
        l.setPadding(0, dp(12), 0, dp(6));
        return l;
    }

    public EditText input(String hint, String value) {
        EditText e = new EditText(this);
        e.setText(value);
        e.setHint(hint);
        e.setTextSize(14);
        e.setTextColor(TEXT);
        e.setHintTextColor(Color.parseColor("#9CA3AF"));
        e.setPadding(dp(12), dp(10), dp(12), dp(10));
        e.setBackground(strokeBg(Color.WHITE, BORDER, 12));
        return e;
    }

    public Spinner spinner(String[] items) {
        Spinner s = new Spinner(this);
        ArrayAdapter<String> ad = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_dropdown_item, items);
        s.setAdapter(ad);
        s.setPadding(dp(10), 0, dp(10), 0);
        s.setBackground(strokeBg(Color.WHITE, BORDER, 12));
        return s;
    }

    public void setSpinnerValue(Spinner sp, String value) {
        for (int i = 0; i < sp.getCount(); i++) if (sp.getItemAtPosition(i).toString().equals(value)) sp.setSelection(i);
    }

    public void pickImage() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivityForResult(intent, PICK_IMAGE);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE && resultCode == RESULT_OK && data != null) {
            pickedImageUri = data.getData();
            if (pickedImagePreview != null) pickedImagePreview.setImageURI(pickedImageUri);
        }
    }    public void showServices() {
        ServiceSegment.showServices(this);
    }

    public LinearLayout serviceRow(String s) {
        return ServiceSegment.serviceRow(
                this,
                "📄",
                s,
                "Layanan administrasi desa",
                BLUE,
                v -> showServiceDetail(s)
        );
    }

    public void showServiceDetail(String serviceName) {
        ServiceSegment.showServiceDetail(
                this,
                serviceName,
                "Layanan administrasi desa",
                "ic_layanan",
                BLUE
        );
    }

    public LinearLayout checkRow(String text) {
        LinearLayout row = hbox();
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(0, dp(6), 0, dp(6));

        TextView icon = tv("✓", 16, GREEN, Typeface.BOLD);
        row.addView(icon, new LinearLayout.LayoutParams(dp(28), -2));

        TextView label = tv(text, 13, TEXT, Typeface.NORMAL);
        row.addView(label, new LinearLayout.LayoutParams(0, -2, 1));

        return row;
    }

    public void showServiceForm(String serviceName) {
        ServiceSegment.showServiceForm(this, serviceName);
    }

    public void showUploadBerkas(String serviceName, String nama, String nik, String keperluan) {
        ServiceSegment.showUploadBerkas(this, serviceName);
    }

    public LinearLayout uploadItem(String title, String desc) {
        return ServiceSegment.uploadItem(this, title, desc);
    }

    public void showStatusPengajuan(JSONObject o) {
        ServiceSegment.showStatusPengajuan(this);
    }

    public LinearLayout timelineRow(String icon, String title, String desc, boolean active) {
        return ServiceSegment.timelineRow(this, title, desc, active);
    }

    public LinearLayout requestCard(JSONObject o, int index) {
        return ServiceSegment.requestCard(this, o);
    }

    public void updateRequestStatus(int index, String status) {
        ServiceSegment.updateRequestStatus(this, String.valueOf(index), status);
    }
    public void showNotifications() {
        NotificationSegment.showNotifications(this);
    }

    public void showProfile() {
        ProfileSegment.showProfile(this);
    }
    public void showAIInsights() {
        ChatbotSegment.showAIInsights(this);
    }

    public void addInsight(String title, String body) {
        ChatbotSegment.addInsight(this, title, body);
    }

    public void showChatbot() {
        ChatbotSegment.showChatbot(this);
    }

    public void answerDialog(String q) {
        ChatbotSegment.answerDialog(this, q);
    }
    public void showDevelopment() {
        DevelopmentSegment.showDevelopment(this);
    }

    public LinearLayout largeBanner(String text) {
        return DevelopmentSegment.largeBanner(this, text);
    }

    public void addProgram(String title, String desc, int progress, String budget) {
        DevelopmentSegment.addProgram(this, title, desc, progress, budget);
    }
    public void showForum() {
        ForumSegment.showForum(this);
    }

    public void showForumForm() {
        ForumSegment.showForumForm(this);
    }
    public void showUMKM() {
        UmkmSegment.showUMKM(this);
    }

    public LinearLayout productCard(String name, String cat, String price) {
        return UmkmSegment.productCard(this, name, cat, price);
    }
    public TextView empty(String msg) {
        TextView e = tv(msg, 13, GRAY, Typeface.NORMAL);
        e.setGravity(Gravity.CENTER);
        e.setPadding(dp(16), dp(22), dp(16), dp(22));
        e.setBackground(strokeBg(Color.WHITE, BORDER, 16));
        return e;
    }

    public JSONArray getArray(String key) {
        try { return new JSONArray(pref.getString(key, "[]")); } catch(Exception e) { return new JSONArray(); }
    }
    public void saveArray(String key, JSONArray arr) { pref.edit().putString(key, arr.toString()).apply(); }

    public void confirmDelete(String key, int index, Runnable after) {
        new AlertDialog.Builder(this)
                .setTitle("Hapus data?")
                .setMessage("Data yang dihapus tidak bisa dikembalikan.")
                .setPositiveButton("Hapus", (d, w) -> { JSONArray arr = getArray(key); JSONArray n = new JSONArray(); for (int i=0;i<arr.length();i++) if (i != index) n.put(arr.opt(i)); saveArray(key, n); after.run(); })
                .setNegativeButton("Batal", null).show();
    }    public void addNotification(String title, String body) {
        NotificationSegment.addNotification(this, title, body);
    }

    public String now() { return new SimpleDateFormat("dd MMM yyyy, HH:mm", new Locale("id", "ID")).format(new Date()); }
    public void toast(String s) { Toast.makeText(this, s, Toast.LENGTH_SHORT).show(); }

    @Override
    public void onBackPressed() {
        if (!"home".equals(current)) showHome(); else finish();
    }

    public void seedDataIfEmpty() {
        if (!pref.contains("seeded")) {
            try {
                JSONArray complaints = new JSONArray();
                complaints.put(new JSONObject().put("id",1).put("title","Jalan Rusak di RT 03").put("category","Jalan Rusak").put("location","RT 03/RW 01").put("desc","Jalan berlubang dan mengganggu pengendara.").put("status","Dalam Proses").put("date","20 Mei 2024, 08:00").put("photo",""));
                complaints.put(new JSONObject().put("id",2).put("title","Lampu Jalan Mati").put("category","Lampu Jalan Mati").put("location","Jalan Melati").put("desc","Lampu jalan mati sejak tiga hari lalu.").put("status","Selesai").put("date","19 Mei 2024, 19:10").put("photo",""));
                saveArray("complaints", complaints);
                JSONArray forum = new JSONArray();
                forum.put(new JSONObject().put("id",1).put("title","Usulan kerja bakti minggu pagi").put("author","Warga RT 02").put("body","Bagaimana jika minggu pagi diadakan kerja bakti membersihkan saluran air?").put("date","18 Mei 2024, 07:30"));
                saveArray("forum", forum);
                JSONArray notif = new JSONArray();
                notif.put(new JSONObject().put("title","Pengaduan diproses").put("body","Pengaduan jalan rusak RT 03 sedang diproses petugas desa.").put("date","20 Mei 2024, 09:00"));
                notif.put(new JSONObject().put("title","Pengumuman Desa").put("body","Musyawarah warga dilaksanakan Jumat pukul 19.30 di Balai Desa.").put("date","18 Mei 2024, 10:00"));
                saveArray("notifications", notif);
                saveArray("requests", new JSONArray());
                pref.edit().putBoolean("seeded", true).apply();
            } catch(Exception ignored) {}
        }
    }
}
