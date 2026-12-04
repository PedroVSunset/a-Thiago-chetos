package br.com.cheetosdapreistori;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {
    private final int BG = Color.rgb(10, 14, 19);
    private final int PANEL = Color.rgb(19, 27, 35);
    private final int GREEN = Color.rgb(57, 255, 128);
    private TextView status;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(22), dp(26), dp(22), dp(26));
        page.setBackgroundColor(BG);
        scroll.addView(page);

        TextView tag = text("PAINEL EXPERIMENTAL • PRANK EDITION", 11, Color.GRAY, true);
        tag.setGravity(Gravity.CENTER);
        page.addView(tag);

        TextView title = text("CHEETOS", 34, GREEN, true);
        title.setGravity(Gravity.CENTER);
        title.setLetterSpacing(0.12f);
        page.addView(title);
        TextView subtitle = text("DA PREI STORI", 21, Color.WHITE, true);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setLetterSpacing(0.16f);
        page.addView(subtitle);

        TextView version = text("HACK PANEL SIMULATOR  •  v1.0", 11, Color.rgb(135,153,168), false);
        version.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams vp = new LinearLayout.LayoutParams(-1, -2);
        vp.bottomMargin = dp(22);
        page.addView(version, vp);

        TextView warning = text("SIMULADOR VISUAL — NENHUMA FUNÇÃO ALTERA O JOGO", 11, GREEN, true);
        warning.setGravity(Gravity.CENTER);
        warning.setPadding(dp(12), dp(12), dp(12), dp(12));
        warning.setBackground(round(PANEL, 12, Color.rgb(39,75,54)));
        LinearLayout.LayoutParams wp = new LinearLayout.LayoutParams(-1, -2);
        wp.bottomMargin = dp(18);
        page.addView(warning, wp);

        String[] features = {"Antena 360°", "Gelo Automático", "Só Capa", "Anti-Peito", "500 HP"};
        String[] descriptions = {
            "Visualização avançada de inimigos (FAKE)",
            "Parede de gelo automática (FAKE)",
            "Precisão lendária (FAKE)",
            "Proteção suprema (FAKE)",
            "Vida infinita imaginária (FAKE)"
        };
        for (int i = 0; i < features.length; i++) {
            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.HORIZONTAL);
            card.setGravity(Gravity.CENTER_VERTICAL);
            card.setPadding(dp(16), dp(12), dp(12), dp(12));
            card.setBackground(round(PANEL, 14, Color.rgb(35,48,60)));
            LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(-1, -2);
            cp.bottomMargin = dp(10);
            page.addView(card, cp);

            LinearLayout labels = new LinearLayout(this);
            labels.setOrientation(LinearLayout.VERTICAL);
            TextView name = text(features[i], 16, Color.WHITE, true);
            TextView desc = text(descriptions[i], 10, Color.rgb(139,157,171), false);
            labels.addView(name);
            labels.addView(desc);
            card.addView(labels, new LinearLayout.LayoutParams(0, -2, 1));

            Switch toggle = new Switch(this);
            toggle.setButtonTintList(null);
            toggle.setChecked(false);
            toggle.setText("");
            toggle.setOnCheckedChangeListener((button, checked) -> {
                status.setText(checked ? "MÓDULO VISUAL ATIVADO ✓" : "AGUARDANDO ATIVAÇÃO...");
                status.setTextColor(checked ? GREEN : Color.LTGRAY);
            });
            card.addView(toggle);
        }

        status = text("AGUARDANDO ATIVAÇÃO...", 11, Color.LTGRAY, true);
        status.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(-1, -2);
        sp.topMargin = dp(12);
        sp.bottomMargin = dp(14);
        page.addView(status, sp);

        Button enter = new Button(this);
        enter.setText("ENTRAR NO FREE FIRE  ▶");
        enter.setTextColor(Color.BLACK);
        enter.setTextSize(14);
        enter.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        enter.setAllCaps(false);
        enter.setBackground(round(GREEN, 14, GREEN));
        LinearLayout.LayoutParams ep = new LinearLayout.LayoutParams(-1, dp(56));
        ep.bottomMargin = dp(12);
        page.addView(enter, ep);
        enter.setOnClickListener(v -> openFreeFire());

        TextView disclaimer = text("Os botões acima são apenas cenográficos. Este app não injeta, modifica ou interage com o Free Fire.", 10, Color.rgb(115,132,146), false);
        disclaimer.setGravity(Gravity.CENTER);
        page.addView(disclaimer);

        setContentView(scroll);
    }

    private void openFreeFire() {
        PackageManager pm = getPackageManager();
        String[] packages = {"com.dts.freefireth", "com.dts.freefiremax"};
        for (String pkg : packages) {
            Intent launch = pm.getLaunchIntentForPackage(pkg);
            if (launch != null) {
                startActivity(launch);
                return;
            }
        }
        new AlertDialog.Builder(this)
            .setTitle("Free Fire não encontrado")
            .setMessage("Instale o Free Fire ou Free Fire MAX. Este botão apenas abre o aplicativo oficial.")
            .setPositiveButton("OK", null)
            .show();
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }
    private GradientDrawable round(int color, int radius, int stroke) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(radius));
        d.setStroke(dp(1), stroke);
        return d;
    }
    private int dp(float value) {
        return (int)(value * getResources().getDisplayMetrics().density + 0.5f);
    }
}
