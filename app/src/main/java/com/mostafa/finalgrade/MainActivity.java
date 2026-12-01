package com.mostafa.finalgrade;

import android.app.Activity;
import android.os.Bundle;
import android.text.InputType;
import android.widget.*;
import java.util.Locale;

public class MainActivity extends Activity {
    final boolean ar = Locale.getDefault().getLanguage().equals("ar");
    EditText cur, wt, target;
    TextView out;

    String t(String en, String a) { return ar ? a : en; }
    int dp(int v) { return (int) (v * getResources().getDisplayMetrics().density + 0.5f); }

    EditText field(LinearLayout root, String label, String hint) {
        TextView l = new TextView(this);
        l.setText(label);
        l.setTextSize(16);
        l.setPadding(0, dp(12), 0, 0);
        root.addView(l);
        EditText e = new EditText(this);
        e.setHint(hint);
        e.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
        root.addView(e);
        return e;
    }

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setTitle(t("Final Grade Needed", "كام أجيب في الفاينال"));
        ScrollView sv = new ScrollView(this);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(16), dp(16), dp(16), dp(16));
        sv.addView(root);
        cur = field(root, t("Current grade (%)", "درجتك الحالية (%)"), "85");
        wt = field(root, t("Final exam weight (%)", "وزن الامتحان النهائي (%)"), "40");
        target = field(root, t("Target grade (%)", "الدرجة المطلوبة (%)"), "90");
        Button go = new Button(this);
        go.setText(t("Calculate", "احسب"));
        go.setOnClickListener(new android.view.View.OnClickListener() { public void onClick(android.view.View v) { calc(); } });
        root.addView(go);
        out = new TextView(this);
        out.setTextSize(20);
        out.setPadding(0, dp(16), 0, 0);
        root.addView(out);
        setContentView(sv);
    }

    double num(EditText e) {
        try { return Double.parseDouble(e.getText().toString().trim()); } catch (Exception ex) { return Double.NaN; }
    }

    void calc() {
        double c = num(cur), w = num(wt), g = num(target);
        if (Double.isNaN(c) || Double.isNaN(w) || Double.isNaN(g) || w <= 0 || w > 100 || c < 0 || g < 0) {
            out.setText(t("Enter valid numbers (weight between 1 and 100).", "اكتب أرقام صحيحة (الوزن من 1 لـ 100)."));
            return;
        }
        double need = (g - c * (100 - w) / 100.0) / (w / 100.0);
        String s = String.format(Locale.US, "%.1f", need) + "%";
        String msg;
        if (need > 100) msg = t("You need ", "محتاج ") + s + t(" - above 100%, hard to reach this target.", " - أكتر من 100%، الهدف ده صعب يتحقق.");
        else if (need <= 0) msg = t("You already reached your target. Even 0% on the final is enough.", "وصلت للهدف خلاص. حتى لو جبت صفر في الفاينال.");
        else msg = t("You need ", "لازم تجيب ") + s + t(" on the final exam.", " في الامتحان النهائي.");
        out.setText(msg);
    }
}
