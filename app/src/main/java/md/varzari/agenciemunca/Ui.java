package md.varzari.agenciemunca;

import android.app.*;
import android.content.*;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.*;
import android.widget.*;

final class Ui {
    static final int NAVY = Color.rgb(203, 166, 247), TEAL = Color.rgb(148, 226, 213), BG = Color.rgb(30, 30, 46), MUTED = Color.rgb(166, 173, 200), SURFACE = Color.rgb(49, 50, 68), BORDER = Color.rgb(69, 71, 90), TEXT = Color.rgb(205, 214, 244), RED = Color.rgb(243, 139, 168);

    static int dp(Context c, float v) {
        return (int) (v * c.getResources().getDisplayMetrics().density + .5f);
    }

    static LinearLayout page(Activity a) {
        LinearLayout l = new LinearLayout(a);
        l.setOrientation(1);
        l.setPadding(dp(a, 20), dp(a, 18), dp(a, 20), dp(a, 18));
        l.setBackgroundColor(BG);
        return l;
    }

    static TextView text(Context c, String s, int size, boolean bold, int color) {
        TextView t = new TextView(c);
        t.setText(s);
        t.setTextSize(size);
        t.setTextColor(color);
        if (bold) t.setTypeface(null, Typeface.BOLD);
        t.setPadding(0, dp(c, 4), 0, dp(c, 5));
        return t;
    }

    static TextView title(Context c, String s) {
        TextView t = text(c, s, 25, true, NAVY);
        t.setPadding(0, 0, 0, dp(c, 8));
        return t;
    }

    static void section(LinearLayout p, TextView t) {
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
        lp.bottomMargin = dp(p.getContext(), 10);
        p.addView(t, lp);
    }

    static EditText input(Context c, String hint, int type) {
        EditText e = new EditText(c);
        e.setSingleLine(true);
        e.setHint(hint);
        e.setTextColor(TEXT);
        e.setHintTextColor(MUTED);
        e.setInputType(type);
        e.setTextSize(16);
        e.setPadding(dp(c, 13), dp(c, 8), dp(c, 13), dp(c, 8));
        e.setBackground(round(SURFACE, dp(c, 12), BORDER));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, dp(c, 52));
        lp.bottomMargin = dp(c, 10);
        e.setLayoutParams(lp);
        return e;
    }

    static GradientDrawable round(int color, int radius, int stroke) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        d.setStroke(1, stroke);
        return d;
    }

    static Button button(Context c, String label) {
        Button b = new Button(c);
        b.setText(label);
        b.setAllCaps(false);
        b.setTextColor(BG);
        b.setTextSize(15);
        b.setBackground(round(TEAL, dp(c, 12), TEAL));
        return b;
    }

    static void gap(LinearLayout p, int height) {
        View v = new View(p.getContext());
        p.addView(v, new LinearLayout.LayoutParams(1, dp(p.getContext(), height)));
    }

    static ScrollView scroll(Activity a, LinearLayout content) {
        ScrollView s = new ScrollView(a);
        s.setFillViewport(true);
        s.addView(content);
        return s;
    }

    static void toast(Context c, String msg) {
        Toast.makeText(c, msg, Toast.LENGTH_SHORT).show();
    }

    static TextView label(LinearLayout p, String s) {
        TextView t = text(p.getContext(), s, 13, true, MUTED);
        p.addView(t);
        return t;
    }

    static void addButton(LinearLayout p, Button b) {
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, dp(p.getContext(), 50));
        lp.bottomMargin = dp(p.getContext(), 8);
        p.addView(b, lp);
    }

    static void alert(Activity a, String title, String msg, Runnable yes) {
        new AlertDialog.Builder(a).setTitle(title).setMessage(msg).setNegativeButton("Anulează", (d, w) -> {
        }).setPositiveButton("Confirmă", (d, w) -> yes.run()).show();
    }
}
