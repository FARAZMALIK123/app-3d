package net.fxgear.fitnshop;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

/* compiled from: AvatarDataManager */
public class AvatarDataManager {
    private static AvatarDataManager d;

    /* renamed from: a  reason: collision with root package name */
    private final String f853a = "AvatarDataManager";

    /* renamed from: b  reason: collision with root package name */
    private final String f854b = "%s = ?";
    private C0027a c;

    public static AvatarDataManager a(Context context) {
        if (d == null) {
            d = new AvatarDataManager(context);
        }
        return d;
    }

    public boolean a() {
        SQLiteDatabase readableDatabase = this.c.getReadableDatabase();
        boolean z = false;
        if (readableDatabase != null && readableDatabase.isOpen()) {
            Cursor query = readableDatabase.query("table_selected_avatar", (String[]) null, (String) null, (String[]) null, (String) null, (String) null, (String) null);
            if (query != null) {
                if (query.getCount() > 0) {
                    z = true;
                }
                query.close();
            }
            readableDatabase.close();
        }
        return z;
    }

    public int a(int i, int i2) {
        SQLiteDatabase readableDatabase = this.c.getReadableDatabase();
        int i3 = -1;
        if (readableDatabase != null && readableDatabase.isOpen()) {
            StringBuilder sb = new StringBuilder();
            sb.append(String.format("%s = ?", new Object[]{"avatar_gender"}) + " AND ");
            sb.append(String.format("%s = ?", new Object[]{"avatar_age"}) + " AND ");
            sb.append(String.format("%s = ?", new Object[]{"avatar_default"}) + " AND ");
            sb.append(String.format("%s = ?", new Object[]{"avatar_removable"}));
            Cursor query = readableDatabase.query("table_selected_avatar", (String[]) null, sb.toString(), new String[]{String.valueOf(i), String.valueOf(i2), String.valueOf(1), String.valueOf(0)}, (String) null, (String) null, (String) null);
            if (query != null) {
                if (query.moveToFirst()) {
                    i3 = query.getInt(query.getColumnIndex("avatar_id"));
                }
                query.close();
            }
            readableDatabase.close();
        }
        return i3;
    }

    public void a(int i, int i2, int i3, int i4, int i5) {
        SQLiteDatabase writableDatabase = this.c.getWritableDatabase();
        if (writableDatabase != null && writableDatabase.isOpen()) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("avatar_id", Integer.valueOf(i));
            contentValues.put("avatar_gender", Integer.valueOf(i2));
            contentValues.put("avatar_age", Integer.valueOf(i3));
            contentValues.put("avatar_default", Integer.valueOf(i4));
            contentValues.put("avatar_removable", Integer.valueOf(i5));
            writableDatabase.insert("table_selected_avatar", (String) null, contentValues);
            writableDatabase.close();
        }
    }

    public void a(int i) {
        SQLiteDatabase writableDatabase = this.c.getWritableDatabase();
        if (writableDatabase != null) {
            writableDatabase.delete("table_selected_avatar", String.format("%s = ?", new Object[]{"avatar_id"}), new String[]{String.valueOf(i)});
            writableDatabase.close();
        }
    }

    public boolean b(int i) {
        int i2;
        SQLiteDatabase readableDatabase = this.c.getReadableDatabase();
        if (readableDatabase == null || !readableDatabase.isOpen()) {
            i2 = 0;
        } else {
            Cursor query = readableDatabase.query("table_selected_avatar", (String[]) null, String.format("%s = ?", new Object[]{"avatar_id"}), new String[]{String.valueOf(i)}, (String) null, (String) null, (String) null);
            if (query != null) {
                i2 = query.moveToFirst() ? query.getInt(query.getColumnIndex("avatar_default")) : 0;
                query.close();
            } else {
                i2 = 0;
            }
            readableDatabase.close();
        }
        if (i2 == 1) {
            return true;
        }
        return false;
    }

    private a(Context context) {
        this.c = new C0027a(context, "avatar_data.db", (SQLiteDatabase.CursorFactory) null, 1);
    }

    /* renamed from: net.fxgear.fitnshop.a$a  reason: collision with other inner class name */
    /* compiled from: AvatarDataManager */
    private class C0027a extends SQLiteOpenHelper {

        /* renamed from: b  reason: collision with root package name */
        private final String f856b = C0027a.class.getSimpleName();
        private final String c = "CREATE TABLE IF NOT EXISTS table_selected_avatar(id INTEGER PRIMARY KEY AUTOINCREMENT, avatar_id INTEGER DEFAULT (-1),avatar_gender INTEGER DEFAULT (-1),avatar_age INTEGER DEFAULT (-1),avatar_default INTEGER DEFAULT (-1),avatar_removable INTEGER DEFAULT (-1));";

        public C0027a(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i) {
            super(context, str, cursorFactory, i);
            String str2 = this.f856b;
            Log.d(str2, "DataBaseHelper()+, name : " + str + ", version : " + i);
        }

        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            Log.d(this.f856b, "onCreate()+");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS table_selected_avatar(id INTEGER PRIMARY KEY AUTOINCREMENT, avatar_id INTEGER DEFAULT (-1),avatar_gender INTEGER DEFAULT (-1),avatar_age INTEGER DEFAULT (-1),avatar_default INTEGER DEFAULT (-1),avatar_removable INTEGER DEFAULT (-1));");
        }

        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            String str = this.f856b;
            Log.d(str, "onUpgrade()+, oldVersion : " + i + ", newVersion : " + i2);
        }
    }
}
