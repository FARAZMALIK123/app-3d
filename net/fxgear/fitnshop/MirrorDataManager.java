package net.fxgear.fitnshop;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import java.util.ArrayList;

/* compiled from: MirrorDataManager */
public class MirrorDataManager {
    private static MirrorDataManager d;

    /* renamed from: a  reason: collision with root package name */
    private final String f1169a = j.class.getSimpleName();

    /* renamed from: b  reason: collision with root package name */
    private final String f1170b = "%s = ?";
    private a c;

    public static j a(Context context) {
        if (d == null) {
            d = new j(context);
        }
        return d;
    }

    public boolean a() {
        SQLiteDatabase readableDatabase = this.c.getReadableDatabase();
        boolean z = false;
        if (readableDatabase != null && readableDatabase.isOpen()) {
            Cursor query = readableDatabase.query("table_selected_mirror_video", (String[]) null, (String) null, (String[]) null, (String) null, (String) null, (String) null);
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
            sb.append(String.format("%s = ?", new Object[]{"mirror_video_gender"}) + " AND ");
            sb.append(String.format("%s = ?", new Object[]{"mirror_video_age"}) + " AND ");
            sb.append(String.format("%s = ?", new Object[]{"mirror_video_default"}) + " AND ");
            sb.append(String.format("%s = ?", new Object[]{"mirror_video_removable"}));
            Cursor query = readableDatabase.query("table_selected_mirror_video", (String[]) null, sb.toString(), new String[]{String.valueOf(i), String.valueOf(i2), String.valueOf(1), String.valueOf(0)}, (String) null, (String) null, (String) null);
            if (query != null) {
                if (query.moveToFirst()) {
                    i3 = query.getInt(query.getColumnIndex("mirror_video_id"));
                }
                query.close();
            }
            readableDatabase.close();
        }
        return i3;
    }

    public ArrayList<Integer> b(int i, int i2) {
        ArrayList<Integer> arrayList = null;
        SQLiteDatabase readableDatabase = this.c != null ? this.c.getReadableDatabase() : null;
        if (readableDatabase != null) {
            if (readableDatabase.isOpen()) {
                StringBuilder sb = new StringBuilder();
                sb.append(String.format("%s = ?", new Object[]{"mirror_video_gender"}) + " AND ");
                sb.append(String.format("%s = ?", new Object[]{"mirror_video_age"}));
                Cursor query = readableDatabase.query("table_selected_mirror_video", (String[]) null, sb.toString(), new String[]{String.valueOf(i), String.valueOf(i2)}, (String) null, (String) null, (String) null);
                if (query != null) {
                    if (query.getCount() > 0) {
                        arrayList = new ArrayList<>();
                        while (query.moveToNext()) {
                            arrayList.add(Integer.valueOf(query.getInt(query.getColumnIndex("mirror_video_id"))));
                        }
                    }
                    query.close();
                }
                readableDatabase.close();
            } else {
                Log.e(this.f1169a, "GetAllMirrorVideoId() failed, DB is closed.");
            }
        }
        return arrayList;
    }

    public void a(int i, int i2, int i3, int i4, int i5) {
        SQLiteDatabase writableDatabase = this.c.getWritableDatabase();
        if (writableDatabase != null && writableDatabase.isOpen()) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("mirror_video_id", Integer.valueOf(i));
            contentValues.put("mirror_video_gender", Integer.valueOf(i2));
            contentValues.put("mirror_video_age", Integer.valueOf(i3));
            contentValues.put("mirror_video_default", Integer.valueOf(i4));
            contentValues.put("mirror_video_removable", Integer.valueOf(i5));
            writableDatabase.insert("table_selected_mirror_video", (String) null, contentValues);
            writableDatabase.close();
        }
    }

    public void a(int i) {
        SQLiteDatabase writableDatabase = this.c.getWritableDatabase();
        if (writableDatabase != null) {
            writableDatabase.delete("table_selected_mirror_video", String.format("%s = ?", new Object[]{"mirror_video_id"}), new String[]{String.valueOf(i)});
            writableDatabase.close();
        }
    }

    public boolean b(int i) {
        int i2;
        SQLiteDatabase readableDatabase = this.c.getReadableDatabase();
        if (readableDatabase == null || !readableDatabase.isOpen()) {
            i2 = 0;
        } else {
            Cursor query = readableDatabase.query("table_selected_mirror_video", (String[]) null, String.format("%s = ?", new Object[]{"mirror_video_id"}), new String[]{String.valueOf(i)}, (String) null, (String) null, (String) null);
            if (query != null) {
                i2 = query.moveToFirst() ? query.getInt(query.getColumnIndex("mirror_video_default")) : 0;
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

    public boolean c(int i) {
        int i2;
        SQLiteDatabase readableDatabase = this.c.getReadableDatabase();
        if (readableDatabase == null || !readableDatabase.isOpen()) {
            i2 = 0;
        } else {
            Cursor query = readableDatabase.query("table_selected_mirror_video", (String[]) null, String.format("%s = ?", new Object[]{"mirror_video_id"}), new String[]{String.valueOf(i)}, (String) null, (String) null, (String) null);
            if (query != null) {
                i2 = query.moveToFirst() ? query.getInt(query.getColumnIndex("mirror_video_removable")) : 0;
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

    public void b() {
        SQLiteDatabase readableDatabase = this.c.getReadableDatabase();
        if (readableDatabase != null) {
            readableDatabase.delete("table_selected_mirror_video", (String) null, (String[]) null);
            readableDatabase.close();
        }
    }

    private j(Context context) {
        this.c = new a(context, "mirror_data.db", (SQLiteDatabase.CursorFactory) null, 1);
    }

    /* compiled from: MirrorDataManager */
    private class a extends SQLiteOpenHelper {

        /* renamed from: b  reason: collision with root package name */
        private final String f1172b = a.class.getSimpleName();
        private final String c = "CREATE TABLE IF NOT EXISTS table_selected_mirror_video(id INTEGER PRIMARY KEY AUTOINCREMENT, mirror_video_id INTEGER DEFAULT (-1),mirror_video_gender INTEGER DEFAULT (-1),mirror_video_age INTEGER DEFAULT (-1),mirror_video_default INTEGER DEFAULT (-1),mirror_video_removable INTEGER DEFAULT (-1));";

        public a(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i) {
            super(context, str, cursorFactory, i);
            String str2 = this.f1172b;
            Log.d(str2, "DataBaseHelper()+, name : " + str + ", version : " + i);
        }

        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            Log.d(this.f1172b, "onCreate()+");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS table_selected_mirror_video(id INTEGER PRIMARY KEY AUTOINCREMENT, mirror_video_id INTEGER DEFAULT (-1),mirror_video_gender INTEGER DEFAULT (-1),mirror_video_age INTEGER DEFAULT (-1),mirror_video_default INTEGER DEFAULT (-1),mirror_video_removable INTEGER DEFAULT (-1));");
        }

        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            String str = this.f1172b;
            Log.d(str, "onUpgrade()+, oldVersion : " + i + ", newVersion : " + i2);
        }
    }
}
