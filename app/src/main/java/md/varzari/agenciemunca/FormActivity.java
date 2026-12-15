package md.varzari.agenciemunca;

import android.app.*;
import android.content.*;
import android.database.*;
import android.os.*;
import android.text.InputType;
import android.view.*;
import android.widget.*;

public class FormActivity extends Activity {
    Db db;
    int id = -1;
    EditText title, details, contact, extra;
    Spinner type;

    public void onCreate(Bundle b) {
        super.onCreate(b);
        db = new Db(this);
        id = getIntent().getIntExtra("id", -1);
        build();
        if (id >= 0) load();
    }

    void build() {
        LinearLayout p = Ui.page(this);
        Ui.section(p, Ui.title(this, id < 0 ? "Înregistrare nouă" : "Editează înregistrarea"));
        Ui.label(p, "CATEGORIE");
        type = new Spinner(this);
        type.setAdapter(new ArrayAdapter<String>(this, android.R.layout.simple_spinner_dropdown_item, Db.TYPES));
        p.addView(type, new LinearLayout.LayoutParams(-1, Ui.dp(this, 48)));
        Ui.label(p, "NUME / TITLU");
        title = Ui.input(this, "Numele persoanei, companiei sau funcției", InputType.TYPE_CLASS_TEXT);
        p.addView(title);
        Ui.label(p, "DETALII");
        details = Ui.input(this, "Competențe, descriere sau salariu", InputType.TYPE_CLASS_TEXT);
        p.addView(details);
        Ui.label(p, "CONTACT");
        contact = Ui.input(this, "Telefon sau adresă de e-mail", InputType.TYPE_CLASS_TEXT);
        p.addView(contact);
        Ui.label(p, "LOCALITATE / PROGRAM");
        extra = Ui.input(this, "Ex.: Chișinău · Full-time", InputType.TYPE_CLASS_TEXT);
        p.addView(extra);
        Ui.gap(p, 12);
        Button save = Ui.button(this, "Salvează");
        Ui.addButton(p, save);
        Button cancel = Ui.button(this, "Renunță");
        cancel.setBackground(Ui.round(Ui.SURFACE, Ui.dp(this, 12), Ui.BORDER));
        cancel.setTextColor(Ui.TEXT);
        Ui.addButton(p, cancel);
        setContentView(Ui.scroll(this, p));
        save.setOnClickListener(v -> save());
        cancel.setOnClickListener(v -> finish());
    }

    void load() {
        Cursor c = db.get(id);
        if (c.moveToFirst()) {
            String t = c.getString(1);
            for (int n = 0; n < Db.TYPES.length; n++)
                if (Db.TYPES[n].equals(t)) type.setSelection(n);
            title.setText(c.getString(2));
            details.setText(c.getString(3));
            contact.setText(c.getString(4));
            extra.setText(c.getString(5));
        }
        c.close();
    }

    void save() {
        String n = title.getText().toString().trim(), d = details.getText().toString().trim(), c = contact.getText().toString().trim(), e = extra.getText().toString().trim();
        if (n.isEmpty()) {
            title.setError("Câmp obligatoriu");
            return;
        }
        if (d.isEmpty()) {
            details.setError("Adaugă o descriere");
            return;
        }
        if (c.isEmpty()) {
            contact.setError("Adaugă date de contact");
            return;
        }
        db.save(id, String.valueOf(type.getSelectedItem()), n, d, c, e);
        Ui.toast(this, id < 0 ? "Înregistrare adăugată" : "Modificări salvate");
        finish();
    }
}
