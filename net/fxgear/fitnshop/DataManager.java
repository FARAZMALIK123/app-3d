package net.fxgear.fitnshop;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteStatement;
import android.os.CancellationSignal;
import android.util.Log;
import net.fxgear.GlobalDefine;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DataManager */
public class DataManager {
    private static DataManager c;

    /* renamed from: a  reason: collision with root package name */
    private final String f966a = ",";

    /* renamed from: b  reason: collision with root package name */
    private a f967b;

    public static d a(Context context) {
        if (c == null) {
            c = new d(context);
        }
        return c;
    }

    private d(Context context) {
        this.f967b = new a(context, "data.db", (SQLiteDatabase.CursorFactory) null, !h.f1164b.h() ? 3 : 2);
    }

    public String[] a() {
        i.a("DataManager", "GetAllWishlistItemUUIDArray()+");
        SQLiteDatabase readableDatabase = this.f967b.getReadableDatabase();
        String[] strArr = null;
        if (readableDatabase != null && readableDatabase.isOpen()) {
            int i = 0;
            Cursor query = readableDatabase.query(true, "table_wishitem", new String[]{"product_uuid"}, (String) null, (String[]) null, (String) null, (String) null, (String) null, (String) null, (CancellationSignal) null);
            if (query != null) {
                int count = query.getCount();
                if (count > 0) {
                    String[] strArr2 = new String[count];
                    if (query.moveToFirst()) {
                        do {
                            strArr2[i] = query.getString(query.getColumnIndex("product_uuid"));
                            i.c("DataManager", "[" + i + "] product uuid : " + strArr2[i]);
                            i++;
                        } while (query.moveToNext());
                    }
                    strArr = strArr2;
                }
                query.close();
            }
            readableDatabase.close();
        }
        return strArr;
    }

    public int b() {
        i.a("DataManager", "GetWishlistItemCount()+");
        SQLiteDatabase readableDatabase = this.f967b.getReadableDatabase();
        int i = 0;
        if (readableDatabase != null && readableDatabase.isOpen()) {
            Cursor query = readableDatabase.query(true, "table_wishitem", new String[]{"product_uuid"}, (String) null, (String[]) null, (String) null, (String) null, (String) null, (String) null, (CancellationSignal) null);
            if (query != null) {
                i = query.getCount();
                query.close();
            }
            readableDatabase.close();
        }
        return i;
    }

    public synchronized boolean a(String str, String[] strArr, String[] strArr2, boolean z) {
        i.a("DataManager", "AddWishItem()+, product uuid : " + str);
        boolean z2 = false;
        if (!(str == null || strArr == null || strArr.length == 0 || strArr2 == null)) {
            if (strArr2.length != 0) {
                if (b(str)) {
                    Log.d("DataManager", "exist item.");
                    return false;
                }
                for (int i = 0; i < strArr.length; i++) {
                    i.a("DataManager", "    td uuid[" + i + "] : " + strArr[i]);
                }
                SQLiteDatabase writableDatabase = this.f967b.getWritableDatabase();
                if (writableDatabase != null && writableDatabase.isOpen()) {
                    writableDatabase.beginTransaction();
                    try {
                        SQLiteStatement compileStatement = writableDatabase.compileStatement(String.format("INSERT INTO %s (%s, %s, %s, %s) VALUES (?, ?, ?, ?)", new Object[]{"table_wishitem", "product_uuid", "td_uuid", "category_id_list", "is_sample"}));
                        for (int i2 = 0; i2 < strArr.length; i2++) {
                            if (strArr[i2] != null) {
                                compileStatement.bindString(1, str);
                                compileStatement.bindString(2, strArr[i2]);
                                compileStatement.bindString(3, a(strArr2));
                                compileStatement.bindString(4, String.valueOf(z ? 1 : 0));
                                compileStatement.execute();
                                compileStatement.clearBindings();
                            }
                        }
                        writableDatabase.setTransactionSuccessful();
                        i.b("DataManager", "AddWishItem() Done");
                        writableDatabase.endTransaction();
                        z2 = true;
                    } catch (Exception e) {
                        try {
                            e.printStackTrace();
                        } finally {
                            writableDatabase.endTransaction();
                        }
                    }
                    writableDatabase.close();
                }
                i.a("DataManager", "result : " + z2);
                return z2;
            }
        }
        i.c("DataManager", "ERROR :: param error.");
        return false;
    }

    public synchronized boolean a(String str, String[] strArr, String[] strArr2, boolean z, int i, int i2) {
        String str2 = str;
        String[] strArr3 = strArr;
        String[] strArr4 = strArr2;
        synchronized (this) {
            i.a("DataManager", "AddWishItem()+, product uuid : " + str2);
            boolean z2 = false;
            if (!(str2 == null || strArr3 == null || strArr3.length == 0 || strArr4 == null)) {
                if (strArr4.length != 0) {
                    if (b(str)) {
                        Log.d("DataManager", "exist item.");
                        return false;
                    }
                    for (int i3 = 0; i3 < strArr3.length; i3++) {
                        i.a("DataManager", "    td uuid[" + i3 + "] : " + strArr3[i3]);
                    }
                    SQLiteDatabase writableDatabase = this.f967b.getWritableDatabase();
                    if (writableDatabase != null && writableDatabase.isOpen()) {
                        writableDatabase.beginTransaction();
                        try {
                            SQLiteStatement compileStatement = writableDatabase.compileStatement(String.format("INSERT INTO %s (%s, %s, %s, %s, %s, %s) VALUES (?, ?, ?, ?, ?, ?)", new Object[]{"table_wishitem", "product_uuid", "td_uuid", "category_id_list", "is_sample", "gender", "age"}));
                            for (int i4 = 0; i4 < strArr3.length; i4++) {
                                if (strArr3[i4] != null) {
                                    compileStatement.bindString(1, str2);
                                    compileStatement.bindString(2, strArr3[i4]);
                                    compileStatement.bindString(3, a(strArr4));
                                    compileStatement.bindString(4, String.valueOf(z ? 1 : 0));
                                    compileStatement.bindString(5, String.valueOf(i));
                                    compileStatement.bindString(6, String.valueOf(i2));
                                    compileStatement.execute();
                                    compileStatement.clearBindings();
                                }
                            }
                            writableDatabase.setTransactionSuccessful();
                            i.b("DataManager", "AddWishItem() Done");
                            writableDatabase.endTransaction();
                            z2 = true;
                        } catch (Exception e) {
                            try {
                                e.printStackTrace();
                            } finally {
                                writableDatabase.endTransaction();
                            }
                        }
                        writableDatabase.close();
                    }
                    i.a("DataManager", "result : " + z2);
                    return z2;
                }
            }
            i.c("DataManager", "ERROR :: param error.");
            return false;
        }
    }

    public synchronized boolean a(String str) {
        i.a("DataManager", "DeleteWishItem()+, product uuid : " + str);
        boolean z = false;
        if (str == null) {
            return false;
        }
        SQLiteDatabase writableDatabase = this.f967b.getWritableDatabase();
        if (writableDatabase != null && writableDatabase.isOpen()) {
            if (writableDatabase.delete("table_wishitem", String.format("%s = ?", new Object[]{"product_uuid"}), new String[]{str}) > 0) {
                z = true;
            }
            writableDatabase.close();
        }
        i.a("DataManager", "result : " + z);
        return z;
    }

    public boolean b(String str) {
        i.a("DataManager", "IsContainItem()+, product uuid : " + str);
        boolean z = false;
        if (str == null) {
            return false;
        }
        SQLiteDatabase readableDatabase = this.f967b.getReadableDatabase();
        if (readableDatabase != null && readableDatabase.isOpen()) {
            Cursor query = readableDatabase.query("table_wishitem", (String[]) null, String.format("%s = ?", new Object[]{"product_uuid"}), new String[]{str}, (String) null, (String) null, (String) null);
            if (query != null) {
                if (query.getCount() > 0) {
                    z = true;
                }
                query.close();
            }
            readableDatabase.close();
        }
        i.a("DataManager", "result : " + z);
        return z;
    }

    public JSONArray a(String str, boolean z) throws JSONException {
        String str2;
        String str3;
        String str4;
        if (str == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        SQLiteDatabase readableDatabase = this.f967b.getReadableDatabase();
        if (readableDatabase != null && readableDatabase.isOpen()) {
            Cursor query = readableDatabase.query("table_wishitem", (String[]) null, String.format("%s = ?", new Object[]{"product_uuid"}), new String[]{str}, (String) null, (String) null, (String) null);
            if (query != null) {
                if (query.moveToFirst()) {
                    do {
                        if (z) {
                            if (!h.f1164b.h()) {
                                str3 = query.getString(query.getColumnIndex("product_uuid"));
                            } else {
                                str3 = query.getString(query.getColumnIndex("td_uuid"));
                            }
                            String[] c2 = c(query.getString(query.getColumnIndex("category_id_list")));
                            int i = query.getInt(query.getColumnIndex("is_sample"));
                            if (!(str3 == null || c2 == null || c2.length <= 0)) {
                                JSONArray jSONArray2 = new JSONArray();
                                for (String put : c2) {
                                    jSONArray2.put(put);
                                }
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("category_id", jSONArray2);
                                jSONObject.put("uuid", str3);
                                jSONObject.put("sample", String.valueOf(i));
                                if (!h.f1164b.h()) {
                                    int i2 = query.getInt(query.getColumnIndex("gender"));
                                    int i3 = query.getInt(query.getColumnIndex("age"));
                                    switch (i2) {
                                        case 2:
                                            str4 = GlobalDefine.GENDER_MAN_STRING;
                                            break;
                                        case 3:
                                            str4 = GlobalDefine.GENDER_UNISEX_STRING;
                                            break;
                                        default:
                                            str4 = GlobalDefine.GENDER_WOMAN_STRING;
                                            break;
                                    }
                                    jSONObject.put("gender", str4);
                                    jSONObject.put("age", i3 != 1 ? i3 != 3 ? GlobalDefine.AGE_MIDDLE_STRING : GlobalDefine.AGE_LATE_STRING : GlobalDefine.AGE_EARLY_STRING);
                                }
                                jSONArray.put(jSONObject);
                            }
                        } else {
                            if (!h.f1164b.h()) {
                                str2 = query.getString(query.getColumnIndex("product_uuid"));
                            } else {
                                str2 = query.getString(query.getColumnIndex("td_uuid"));
                            }
                            if (str2 != null) {
                                jSONArray.put(str2);
                            }
                        }
                    } while (query.moveToNext());
                }
                query.close();
            }
            readableDatabase.close();
        }
        return jSONArray;
    }

    public JSONArray c() throws JSONException {
        String str;
        String str2;
        JSONArray jSONArray = new JSONArray();
        SQLiteDatabase readableDatabase = this.f967b.getReadableDatabase();
        if (readableDatabase != null && readableDatabase.isOpen()) {
            Cursor query = readableDatabase.query("table_wishitem", (String[]) null, (String) null, (String[]) null, (String) null, (String) null, (String) null);
            if (query != null) {
                if (query.moveToFirst()) {
                    do {
                        if (!h.f1164b.h()) {
                            str = query.getString(query.getColumnIndex("product_uuid"));
                        } else {
                            str = query.getString(query.getColumnIndex("td_uuid"));
                        }
                        String[] c2 = c(query.getString(query.getColumnIndex("category_id_list")));
                        int i = query.getInt(query.getColumnIndex("is_sample"));
                        if (!(str == null || c2 == null || c2.length <= 0)) {
                            JSONArray jSONArray2 = new JSONArray();
                            for (String put : c2) {
                                jSONArray2.put(put);
                            }
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("category_id", jSONArray2);
                            jSONObject.put("uuid", str);
                            jSONObject.put("sample", String.valueOf(i));
                            if (!h.f1164b.h()) {
                                int i2 = query.getInt(query.getColumnIndex("gender"));
                                int i3 = query.getInt(query.getColumnIndex("age"));
                                switch (i2) {
                                    case 2:
                                        str2 = GlobalDefine.GENDER_MAN_STRING;
                                        break;
                                    case 3:
                                        str2 = GlobalDefine.GENDER_UNISEX_STRING;
                                        break;
                                    default:
                                        str2 = GlobalDefine.GENDER_WOMAN_STRING;
                                        break;
                                }
                                jSONObject.put("gender", str2);
                                jSONObject.put("age", i3 != 1 ? i3 != 3 ? GlobalDefine.AGE_MIDDLE_STRING : GlobalDefine.AGE_LATE_STRING : GlobalDefine.AGE_EARLY_STRING);
                            }
                            jSONArray.put(jSONObject);
                        }
                    } while (query.moveToNext());
                }
                query.close();
            }
            readableDatabase.close();
        }
        return jSONArray;
    }

    public synchronized boolean d() {
        boolean z;
        int b2;
        int f = h.f1164b.f();
        z = false;
        if (f >= 0 && (b2 = b()) >= f) {
            if (f > 0) {
                b2 = (b2 - f) + 1;
            }
            SQLiteDatabase writableDatabase = this.f967b.getWritableDatabase();
            if (writableDatabase != null && writableDatabase.isOpen()) {
                for (int i = 0; i < b2; i++) {
                    writableDatabase.execSQL("DELETE FROM table_wishitem WHERE product_uuid = (SELECT DISTINCT product_uuid FROM table_wishitem ORDER BY id LIMIT 1);");
                }
                writableDatabase.close();
            }
            if (b() < f) {
                z = true;
            }
        }
        return z;
    }

    private String a(String[] strArr) {
        if (strArr == null || strArr.length <= 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (String str : strArr) {
            if (sb.length() > 0) {
                sb.append(",");
            }
            sb.append(str);
        }
        return sb.toString();
    }

    private String[] c(String str) {
        if (str != null) {
            return str.split(",");
        }
        return null;
    }

    /* compiled from: DataManager */
    private class a extends SQLiteOpenHelper {

        /* renamed from: b  reason: collision with root package name */
        private final String f969b;
        private final String c;
        private final String d;

        private a(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i) {
            super(context, str, cursorFactory, i);
            this.f969b = "DataBaseHelper";
            this.c = "CREATE TABLE IF NOT EXISTS table_wishitem(id INTEGER PRIMARY KEY AUTOINCREMENT, product_uuid TEXT DEFAULT (NULL), td_uuid TEXT DEFAULT (NULL), category_id_list TEXT DEFAULT (NULL), is_sample INTEGER DEFAULT (0) );";
            this.d = "CREATE TABLE IF NOT EXISTS table_wishitem(id INTEGER PRIMARY KEY AUTOINCREMENT, product_uuid TEXT DEFAULT (NULL), td_uuid TEXT DEFAULT (NULL), category_id_list TEXT DEFAULT (NULL), is_sample INTEGER DEFAULT (0), gender INTEGER DEFAULT (1), age INTEGER DEFAULT (2) );";
            i.a("DataBaseHelper", "DataBaseHelper()+, name : " + str + ", version : " + i);
        }

        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            i.a("DataBaseHelper", "onCreate()+");
            if (!h.f1164b.h()) {
                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS table_wishitem(id INTEGER PRIMARY KEY AUTOINCREMENT, product_uuid TEXT DEFAULT (NULL), td_uuid TEXT DEFAULT (NULL), category_id_list TEXT DEFAULT (NULL), is_sample INTEGER DEFAULT (0), gender INTEGER DEFAULT (1), age INTEGER DEFAULT (2) );");
            } else {
                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS table_wishitem(id INTEGER PRIMARY KEY AUTOINCREMENT, product_uuid TEXT DEFAULT (NULL), td_uuid TEXT DEFAULT (NULL), category_id_list TEXT DEFAULT (NULL), is_sample INTEGER DEFAULT (0) );");
            }
        }

        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            i.a("DataBaseHelper", "onUpgrade()+, oldVersion : " + i + ", newVersion : " + i2);
            while (i < i2) {
                switch (i) {
                    case 1:
                        sQLiteDatabase.execSQL(String.format("ALTER TABLE %s ADD %s INTEGER DEFAULT %d;", new Object[]{"table_wishitem", "is_sample", 0}));
                        break;
                    case 2:
                        sQLiteDatabase.execSQL("DELETE FROM table_wishitem;");
                        sQLiteDatabase.execSQL(String.format("ALTER TABLE %s ADD %s INTEGER DEFAULT %d;", new Object[]{"table_wishitem", "gender", 1}));
                        sQLiteDatabase.execSQL(String.format("ALTER TABLE %s ADD %s INTEGER DEFAULT %d;", new Object[]{"table_wishitem", "age", 2}));
                        break;
                }
                i++;
            }
        }
    }
}
