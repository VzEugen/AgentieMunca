package md.varzari.agenciemunca;

import android.content.*;
import android.database.*;
import android.database.sqlite.*;

public class Db extends SQLiteOpenHelper {
    public static final String[] TYPES = {"Solicitanți", "Angajatori", "Locuri de muncă"};

    public Db(Context c) {
        super(c, "agentie_munca.db", null, 1);
    }

    public void onCreate(SQLiteDatabase d) {
        d.execSQL("CREATE TABLE records(id INTEGER PRIMARY KEY AUTOINCREMENT, type TEXT NOT NULL, title TEXT NOT NULL, details TEXT NOT NULL, contact TEXT NOT NULL, extra TEXT NOT NULL)");
        add(d, TYPES[0], "Andrei Popa", "Specialist Java, experiență 2 ani", "andrei.popa@email.com", "Chișinău");
        add(d, TYPES[1], "TechNova SRL", "Companie IT, 35 angajați", "022 555 210", "Chișinău");
        add(d, TYPES[2], "Programator Java", "TechNova SRL · 12 000 lei", "hr@technova.md", "Full-time · Chișinău");
        add(d, TYPES[2], "Designer UI/UX", "Pixel Studio · 10 000 lei", "jobs@pixel.md", "Hibrid · Chișinău");
    }

    private void add(SQLiteDatabase d, String t, String n, String x, String c, String e) {
        ContentValues v = new ContentValues();
        v.put("type", t);
        v.put("title", n);
        v.put("details", x);
        v.put("contact", c);
        v.put("extra", e);
        d.insert("records", null, v);
    }

    public void onUpgrade(SQLiteDatabase d, int o, int n) {
    }

    public Cursor list(String type, String q) {
        String sql = "SELECT id,type,title,details,contact,extra FROM records WHERE (?='Toate' OR type=?) AND (title LIKE ? OR details LIKE ? OR contact LIKE ? OR extra LIKE ?) ORDER BY type,title";
        String s = "%" + (q == null ? "" : q.trim()) + "%";
        return getReadableDatabase().rawQuery(sql, new String[]{type, type, s, s, s, s});
    }

    public Cursor get(int id) {
        return getReadableDatabase().rawQuery("SELECT id,type,title,details,contact,extra FROM records WHERE id=?", new String[]{"" + id});
    }

    public long save(int id, String type, String title, String details, String contact, String extra) {
        ContentValues v = new ContentValues();
        v.put("type", type);
        v.put("title", title);
        v.put("details", details);
        v.put("contact", contact);
        v.put("extra", extra);
        return id < 0 ? getWritableDatabase().insert("records", null, v) : getWritableDatabase().update("records", v, "id=?", new String[]{"" + id});
    }

    public boolean delete(int id) {
        return getWritableDatabase().delete("records", "id=?", new String[]{"" + id}) > 0;
    }
}
