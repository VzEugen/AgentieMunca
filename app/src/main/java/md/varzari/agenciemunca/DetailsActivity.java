package md.varzari.agenciemunca;

import android.app.*;
import android.content.*;
import android.database.*;
import android.os.*;
import android.widget.*;

public class DetailsActivity extends Activity {
    Db db;
    int id;
    String name;

    public void onCreate(Bundle b) {
        super.onCreate(b);
        db = new Db(this);
        id = getIntent().getIntExtra("id", -1);
        show();
    }

    void show() {
        Cursor c = db.get(id);
        if (!c.moveToFirst()) {
            c.close();
            finish();
            return;
        }
        String category = c.getString(1);
        name = c.getString(2);
        String desc = c.getString(3), contact = c.getString(4), extra = c.getString(5);
        c.close();
        LinearLayout p = Ui.page(this);
        Ui.section(p, Ui.title(this, "Detalii"));
        Ui.section(p, Ui.text(this, category, 13, true, Ui.TEAL));
        Ui.gap(p, 12);
        Ui.section(p, Ui.text(this, name, 23, true, Ui.TEXT));
        Ui.section(p, Ui.text(this, desc, 16, false, Ui.MUTED));
        Ui.gap(p, 14);
        Ui.section(p, Ui.text(this, "Contact", 13, true, Ui.MUTED));
        Ui.section(p, Ui.text(this, contact, 17, false, Ui.TEXT));
        Ui.section(p, Ui.text(this, "Localitate / program", 13, true, Ui.MUTED));
        Ui.section(p, Ui.text(this, extra, 16, false, Ui.TEXT));
        Ui.gap(p, 24);
        Button edit = Ui.button(this, "Editează");
        Ui.addButton(p, edit);
        Button del = Ui.button(this, "Șterge");
        del.setBackground(Ui.round(Ui.RED, Ui.dp(this, 12), Ui.RED));
        Ui.addButton(p, del);
        Button back = Ui.button(this, "Înapoi la listă");
        back.setBackground(Ui.round(Ui.SURFACE, Ui.dp(this, 12), Ui.BORDER));
        back.setTextColor(Ui.TEXT);
        Ui.addButton(p, back);
        setContentView(Ui.scroll(this, p));
        edit.setOnClickListener(v -> {
            Intent i = new Intent(this, FormActivity.class);
            i.putExtra("id", id);
            startActivity(i);
        });
        del.setOnClickListener(v -> Ui.alert(this, "Ștergi înregistrarea?", name + " va fi eliminat(ă).", () -> {
            db.delete(id);
            finish();
        }));
        back.setOnClickListener(v -> finish());
    }
}
