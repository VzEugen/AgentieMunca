package md.varzari.agenciemunca;

import android.app.*;
import android.content.*;
import android.database.*;
import android.os.*;
import android.text.*;
import android.view.*;
import android.widget.*;

import java.util.*;

public class CatalogActivity extends Activity {
    Db db;
    EditText search;
    Spinner filter;
    ListView list;
    TextView count;
    ArrayList<Integer> ids = new ArrayList<>();
    ArrayList<String[]> rows = new ArrayList<>();
    BaseAdapter adapter;

    public void onCreate(Bundle b) {
        super.onCreate(b);
        db = new Db(this);
        build();
    }

    void build() {
        LinearLayout p = Ui.page(this);
        Ui.section(p, Ui.title(this, "Agenție de muncă"));
        Ui.section(p, Ui.text(this, "Solicitanți, angajatori și oportunități profesionale.", 14, false, Ui.MUTED));
        search = Ui.input(this, "Caută după nume, descriere sau contact", 1);
        p.addView(search);
        filter = new Spinner(this);
        String[] opts = {"Toate", "Solicitanți", "Angajatori", "Locuri de muncă"};
        filter.setAdapter(new ArrayAdapter<String>(this, android.R.layout.simple_spinner_dropdown_item, opts));
        p.addView(filter, new LinearLayout.LayoutParams(-1, Ui.dp(this, 48)));
        count = Ui.text(this, "", 13, true, Ui.TEAL);
        p.addView(count);
        list = new ListView(this);
        list.setDividerHeight(0);
        list.setBackgroundColor(Ui.BG);
        adapter = new BaseAdapter() {
            public int getCount() {
                return rows.size();
            }

            public Object getItem(int x) {
                return rows.get(x);
            }

            public long getItemId(int x) {
                return ids.get(x);
            }

            public View getView(int pos, View old, android.view.ViewGroup parent) {
                String[] r = rows.get(pos);
                LinearLayout card = new LinearLayout(CatalogActivity.this);
                card.setOrientation(1);
                card.setPadding(Ui.dp(CatalogActivity.this, 15), Ui.dp(CatalogActivity.this, 12), Ui.dp(CatalogActivity.this, 15), Ui.dp(CatalogActivity.this, 12));
                card.setBackground(Ui.round(Ui.SURFACE, Ui.dp(CatalogActivity.this, 14), Ui.BORDER));
                card.addView(Ui.text(CatalogActivity.this, r[0], 11, true, Ui.TEAL));
                card.addView(Ui.text(CatalogActivity.this, r[1], 17, true, Ui.TEXT));
                card.addView(Ui.text(CatalogActivity.this, r[2], 13, false, Ui.MUTED));
                card.addView(Ui.text(CatalogActivity.this, r[3] + " · " + r[4], 12, false, Ui.MUTED));
                LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
                lp.bottomMargin = Ui.dp(CatalogActivity.this, 9);
                card.setLayoutParams(lp);
                return card;
            }
        };
        list.setAdapter(adapter);
        p.addView(list, new LinearLayout.LayoutParams(-1, 0, 1));
        Button add = Ui.button(this, "＋  Adaugă înregistrare");
        Ui.addButton(p, add);
        setContentView(Ui.scroll(this, p));
        search.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int a, int c, int f) {
            }

            public void onTextChanged(CharSequence s, int a, int before, int c) {
                load();
            }

            public void afterTextChanged(Editable e) {
            }
        });
        filter.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            public void onItemSelected(AdapterView<?> a, View v, int pos, long id) {
                load();
            }

            public void onNothingSelected(AdapterView<?> a) {
            }
        });
        list.setOnItemClickListener((a, v, pos, id) -> {
            Intent i = new Intent(this, DetailsActivity.class);
            i.putExtra("id", ids.get(pos));
            startActivity(i);
        });
        add.setOnClickListener(v -> startActivity(new Intent(this, FormActivity.class)));
        load();
    }

    void load() {
        if (list == null) return;
        ids.clear();
        rows.clear();
        Cursor c = db.list(String.valueOf(filter.getSelectedItem()), search.getText().toString());
        while (c.moveToNext()) {
            ids.add(c.getInt(0));
            rows.add(new String[]{c.getString(1), c.getString(2), c.getString(3), c.getString(4), c.getString(5)});
        }
        c.close();
        adapter.notifyDataSetChanged();
        count.setText(rows.size() + " înregistrări găsite");
    }

    protected void onResume() {
        super.onResume();
        if (db != null && list != null) load();
    }
}
