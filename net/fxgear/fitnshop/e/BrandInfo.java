package net.fxgear.fitnshop.e;

import android.util.Log;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: BrandInfo */
public class BrandInfo {

    /* renamed from: a  reason: collision with root package name */
    public final int f1102a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1103b;
    public final int c;
    public final a[] d;
    private final String e = "info";
    private final String f = "start";
    private final String g = "count";
    private final String h = "total";
    private final String i = "results";

    public b(String str) throws JSONException {
        if (str != null) {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = jSONObject.getJSONObject("info");
            this.f1102a = jSONObject2.getInt("start");
            this.f1103b = jSONObject2.getInt("count");
            this.c = jSONObject2.getInt("total");
            JSONArray jSONArray = jSONObject.getJSONArray("results");
            if (jSONArray == null || jSONArray.length() <= 0) {
                this.d = null;
                return;
            }
            this.d = new a[jSONArray.length()];
            for (int i2 = 0; i2 < this.d.length; i2++) {
                this.d[i2] = new a(jSONArray.getJSONObject(i2));
            }
            return;
        }
        this.d = null;
        this.c = 0;
        this.f1103b = 0;
        this.f1102a = 0;
    }

    /* compiled from: BrandInfo */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final String f1104a = "id";

        /* renamed from: b  reason: collision with root package name */
        private final String f1105b = "uuid";
        private final String c = "name";
        private final String d = "account_id";
        private final String e = "status";
        private final String f = "reg_date";
        private final int g;
        private String h;
        private final String i;
        private int j;
        private String k;
        private String l;
        private LinkedHashMap<String, ArrayList<C0035a>> m;

        public a(JSONObject jSONObject) throws JSONException {
            this.g = jSONObject.getInt("id");
            this.h = jSONObject.getString("uuid");
            this.i = jSONObject.getString("name");
            this.j = jSONObject.getInt("account_id");
            this.k = jSONObject.getString("status");
            this.l = jSONObject.getString("reg_date");
            this.m = new LinkedHashMap<>();
        }

        public a(int i2, String str) {
            this.g = i2;
            this.i = str;
            this.m = new LinkedHashMap<>();
        }

        public void a() {
            if (this.m != null) {
                this.m.clear();
                this.m = null;
            }
        }

        public void a(LinkedHashMap<String, ArrayList<C0035a>> linkedHashMap) {
            this.m.clear();
            this.m = linkedHashMap;
        }

        public void a(String str, String str2) throws JSONException {
            Log.d("BrandItem", "GenerateCategoryInfo()+");
            if (str == null || str2 == null) {
                Log.e("BrandItem", "ERROR :: param is null.");
                return;
            }
            if (this.m.containsKey(str)) {
                this.m.remove(str);
            }
            this.m.put(str, C0035a.a(str2));
        }

        public int b() {
            return this.g;
        }

        public String c() {
            return this.i;
        }

        public ArrayList<C0035a> a(String str) {
            if (str == null || !this.m.containsKey(str)) {
                return null;
            }
            return this.m.get(str);
        }

        public String[] d() {
            return (String[]) this.m.keySet().toArray(new String[this.m.size()]);
        }

        public boolean b(String str) {
            return this.m.containsKey(str);
        }

        /* renamed from: net.fxgear.fitnshop.e.b$a$a  reason: collision with other inner class name */
        /* compiled from: BrandInfo */
        public static class C0035a {

            /* renamed from: a  reason: collision with root package name */
            private final String f1106a = "id";

            /* renamed from: b  reason: collision with root package name */
            private final String f1107b = "name";
            private final String c = "status";
            private final String d = "priority";
            private final int e;
            private final String f;
            private String g;
            private int h;

            static ArrayList<C0035a> a(String str) throws JSONException {
                ArrayList<C0035a> arrayList = new ArrayList<>();
                JSONArray jSONArray = new JSONObject(str).getJSONArray("results");
                if (jSONArray != null && jSONArray.length() > 0) {
                    for (int i = 0; i < jSONArray.length(); i++) {
                        arrayList.add(new C0035a(jSONArray.getJSONObject(i)));
                    }
                }
                return arrayList;
            }

            public C0035a(int i, String str) {
                this.e = i;
                this.f = str;
            }

            public C0035a(JSONObject jSONObject) throws JSONException {
                this.e = jSONObject.getInt("id");
                this.f = jSONObject.getString("name");
                this.g = jSONObject.getString("status");
                this.h = jSONObject.getInt("priority");
            }

            public int a() {
                return this.e;
            }

            public String b() {
                return this.f;
            }

            public boolean equals(Object obj) {
                if (obj == null || !(obj instanceof C0035a)) {
                    return false;
                }
                C0035a aVar = (C0035a) obj;
                return aVar.a() == this.e && aVar.b().equals(this.f);
            }
        }
    }
}
