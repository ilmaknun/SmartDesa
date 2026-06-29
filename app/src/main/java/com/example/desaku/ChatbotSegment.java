package com.example.desaku;

import android.graphics.Color;
import android.graphics.Typeface;
import android.text.InputType;
import android.view.Gravity;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.Locale;

public class ChatbotSegment {

    static LinearLayout chatContainer;

    public static void showAIInsights(MainActivity a) {
        a.setPage("ai", false, "AI SmartDesa");

        LinearLayout head = (LinearLayout) a.card();
        LinearLayout r = a.hbox();

        ImageView bot = new ImageView(a);
        bot.setImageResource(a.getResources().getIdentifier("ic_bot", "drawable", a.getPackageName()));
        r.addView(bot, new LinearLayout.LayoutParams(a.dp(56), a.dp(56)));

        r.addView(a.space(10, 1));

        LinearLayout txt = a.vbox();
        txt.addView(a.tv("Unsur AI SmartDesa", 16, a.TEXT, Typeface.BOLD));
        txt.addView(a.tv("Asisten desa untuk membantu warga mengetahui layanan, pengaduan, jadwal, dan informasi desa.", 12, a.GRAY, Typeface.NORMAL));
        r.addView(txt, new LinearLayout.LayoutParams(0, -2, 1));

        head.addView(r);
        a.pageContent.addView(head);
        a.pageContent.addView(a.space(1, 12));

        addInsight(a, "AI Chatbot Desa", "Menjawab pertanyaan warga seputar surat, layanan, pengaduan, agenda, dan informasi desa.");
        addInsight(a, "AI Rekomendasi Program", "Memberikan rekomendasi program berdasarkan kebutuhan warga.");
        addInsight(a, "AI Analisis Aspirasi", "Membantu memahami keluhan dan aspirasi warga.");

        TextView chat = a.button("Mulai Chatbot Desa", a.GREEN);
        chat.setOnClickListener(v -> showChatbot(a));
        a.pageContent.addView(chat);

        a.addBottomNav();
    }

    public static void addInsight(MainActivity a, String title, String body) {
        LinearLayout c = (LinearLayout) a.card();
        c.addView(a.tv(title, 15, a.GREEN, Typeface.BOLD));
        c.addView(a.space(1, 4));
        c.addView(a.tv(body, 12, a.TEXT, Typeface.NORMAL));
        a.pageContent.addView(c);
        a.pageContent.addView(a.space(1, 10));
    }

    public static void showChatbot(MainActivity a) {
        a.setPage("ai", false, "AI Chatbot Desa");

        chatContainer = a.vbox();
        chatContainer.setPadding(0, a.dp(6), 0, a.dp(6));

        addBotBubble(a, "Halo! Saya Asisten Desa AI 👋\nSaya siap membantu menjawab pertanyaan seputar layanan desa.");

        a.pageContent.addView(chatContainer);

        a.pageContent.addView(a.space(1, 12));
        a.pageContent.addView(a.tv("Pertanyaan cepat:", 13, a.TEXT, Typeface.BOLD));
        a.pageContent.addView(a.space(1, 8));

        addQuickQuestion(a, "Bagaimana cara membuat surat domisili?");
        addQuickQuestion(a, "Apa syarat surat tidak mampu?");
        addQuickQuestion(a, "Bagaimana cara membuat pengaduan?");
        addQuickQuestion(a, "Jam pelayanan kantor desa?");
        addQuickQuestion(a, "Apa saja layanan di desa?");

        a.pageContent.addView(a.space(1, 14));

        LinearLayout inputRow = a.hbox();
        inputRow.setGravity(Gravity.CENTER_VERTICAL);

        EditText ask = a.input("Ketik pertanyaan Anda...", "");
        ask.setInputType(InputType.TYPE_CLASS_TEXT);
        inputRow.addView(ask, new LinearLayout.LayoutParams(0, a.dp(52), 1));

        inputRow.addView(a.space(8, 1));

        TextView send = a.tv("➤", 24, Color.WHITE, Typeface.BOLD);
        send.setGravity(Gravity.CENTER);
        send.setBackground(a.bg(a.GREEN, 50));
        send.setOnClickListener(v -> {
            String q = ask.getText().toString().trim();

            if (q.isEmpty()) {
                a.toast("Tulis pertanyaan dulu");
            } else {
                addUserBubble(a, q);
                addBotBubble(a, getAnswer(q));
                ask.setText("");
            }
        });

        inputRow.addView(send, new LinearLayout.LayoutParams(a.dp(52), a.dp(52)));

        a.pageContent.addView(inputRow);
        a.addBottomNav();
    }

    public static void addQuickQuestion(MainActivity a, String q) {
        TextView chip = a.tv(q, 12, a.GREEN, Typeface.BOLD);
        chip.setPadding(a.dp(12), a.dp(10), a.dp(12), a.dp(10));
        chip.setBackground(a.strokeBg(Color.WHITE, a.GREEN, 16));

        LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(-1, -2);
        cp.setMargins(0, 0, 0, a.dp(8));

        chip.setOnClickListener(v -> {
            addUserBubble(a, q);
            addBotBubble(a, getAnswer(q));
        });

        a.pageContent.addView(chip, cp);
    }

    public static void addUserBubble(MainActivity a, String text) {
        LinearLayout row = a.hbox();
        row.setGravity(Gravity.RIGHT);
        row.setPadding(0, a.dp(6), 0, a.dp(6));

        TextView bubble = a.tv(text, 13, a.TEXT, Typeface.NORMAL);
        bubble.setPadding(a.dp(14), a.dp(10), a.dp(14), a.dp(10));
        bubble.setBackground(a.bg(Color.parseColor("#DDF7E7"), 16));

        LinearLayout.LayoutParams bp = new LinearLayout.LayoutParams(-2, -2);
        bp.setMargins(a.dp(55), 0, 0, 0);

        row.addView(bubble, bp);
        chatContainer.addView(row);
    }

    public static void addBotBubble(MainActivity a, String text) {
        LinearLayout row = a.hbox();
        row.setGravity(Gravity.LEFT);
        row.setPadding(0, a.dp(6), 0, a.dp(6));

        TextView bot = a.tv("🤖", 22, a.GREEN, Typeface.NORMAL);
        bot.setGravity(Gravity.CENTER);
        bot.setBackground(a.bg(a.GREEN_SOFT, 50));
        row.addView(bot, new LinearLayout.LayoutParams(a.dp(38), a.dp(38)));

        row.addView(a.space(8, 1));

        TextView bubble = a.tv(text, 13, a.TEXT, Typeface.NORMAL);
        bubble.setPadding(a.dp(14), a.dp(10), a.dp(14), a.dp(10));
        bubble.setBackground(a.strokeBg(Color.WHITE, a.BORDER, 16));

        LinearLayout.LayoutParams bp = new LinearLayout.LayoutParams(0, -2, 1);
        bp.setMargins(0, 0, a.dp(35), 0);

        row.addView(bubble, bp);
        chatContainer.addView(row);
    }

    public static String getAnswer(String q) {
        String lower = q.toLowerCase(Locale.ROOT);

        if (lower.contains("domisili")) {
            return "Untuk membuat Surat Keterangan Domisili:\n\n1. Buka menu Layanan Desa\n2. Pilih Surat Keterangan Domisili\n3. Isi nama, NIK, dan keperluan\n4. Upload KTP dan KK\n5. Tekan Kirim Pengajuan";
        } else if (lower.contains("tidak mampu")) {
            return "Syarat Surat Keterangan Tidak Mampu:\n\n• Fotokopi KTP\n• Fotokopi Kartu Keluarga\n• Surat pengantar RT/RW\n• Keterangan kondisi ekonomi";
        } else if (lower.contains("pengaduan") || lower.contains("keluhan")) {
            return "Untuk membuat pengaduan:\n\n1. Tekan tombol + di bagian bawah\n2. Pilih menu Pengaduan\n3. Isi kategori, lokasi, dan deskripsi\n4. Lampirkan foto jika ada\n5. Kirim laporan";
        } else if (lower.contains("jam") || lower.contains("pelayanan")) {
            return "Jam pelayanan Kantor Desa Sejahtera:\n\n• Senin - Kamis: 08.00 - 16.00 WIB\n• Jumat: 08.00 - 11.30 WIB\n• Sabtu - Minggu: Tutup";
        } else if (lower.contains("layanan")) {
            return "Layanan yang tersedia:\n\n• Surat Keterangan Domisili\n• Surat Keterangan Usaha\n• Surat Keterangan Tidak Mampu\n• Surat Pengantar Nikah\n• Surat Keterangan Ahli Waris";
        } else if (lower.contains("program") || lower.contains("pembangunan")) {
            return "Program desa yang sedang berjalan:\n\n• Pembangunan jalan desa\n• Renovasi posyandu\n• Pemasangan lampu jalan umum";
        } else {
            return "Maaf, saya belum memahami pertanyaan tersebut. Silakan tanyakan tentang layanan desa, surat, pengaduan, jadwal kantor, atau pembangunan desa.";
        }
    }

    public static void answerDialog(MainActivity a, String q) {
        addUserBubble(a, q);
        addBotBubble(a, getAnswer(q));
    }
}