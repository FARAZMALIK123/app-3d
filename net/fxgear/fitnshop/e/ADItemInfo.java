package net.fxgear.fitnshop.e;

import net.fxgear.GlobalDefine;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ADItemInfo */
public class ADItemInfo {

    /* renamed from: a  reason: collision with root package name */
    e f1075a;

    /* renamed from: b  reason: collision with root package name */
    o f1076b;

    public e a() {
        return this.f1075a;
    }

    public o b() {
        return this.f1076b;
    }

    /* compiled from: ADItemInfo */
    static class k {

        /* renamed from: a  reason: collision with root package name */
        private final int f1095a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final int f1096b;
        private final int c;

        k(int i, int i2, int i3) {
            this.f1095a = i;
            this.f1096b = i2;
            this.c = i3;
        }
    }

    /* renamed from: net.fxgear.fitnshop.e.a$a  reason: collision with other inner class name */
    /* compiled from: ADItemInfo */
    static abstract class C0034a {

        /* renamed from: a  reason: collision with root package name */
        k f1081a;

        C0034a() {
        }

        public int a() {
            return this.f1081a.f1096b;
        }
    }

    /* compiled from: ADItemInfo */
    public static abstract class c {

        /* renamed from: a  reason: collision with root package name */
        String f1084a;

        /* renamed from: b  reason: collision with root package name */
        String f1085b;
        String c;
        String d;
        int e;
        String f;
        String g;
        String h;

        public String a() {
            return this.f1085b;
        }

        public String b() {
            return this.c;
        }

        public String c() {
            return this.d;
        }

        public String d() {
            return this.f;
        }
    }

    /* compiled from: ADItemInfo */
    public static class e extends C0034a {

        /* renamed from: b  reason: collision with root package name */
        g[] f1088b;

        public /* bridge */ /* synthetic */ int a() {
            return super.a();
        }

        public g[] b() {
            return this.f1088b;
        }
    }

    /* compiled from: ADItemInfo */
    public static class g extends c {
        /* access modifiers changed from: private */
        public i i;

        public i e() {
            return this.i;
        }
    }

    /* compiled from: ADItemInfo */
    public static class o extends C0034a {

        /* renamed from: b  reason: collision with root package name */
        q[] f1099b;

        public /* bridge */ /* synthetic */ int a() {
            return super.a();
        }

        public q[] b() {
            return this.f1099b;
        }
    }

    /* compiled from: ADItemInfo */
    public static class q extends c {
        /* access modifiers changed from: private */
        public int i;
        /* access modifiers changed from: private */
        public m j;
        /* access modifiers changed from: private */
        public i k;

        public int e() {
            return this.i;
        }

        public m f() {
            return this.j;
        }

        public i g() {
            return this.k;
        }
    }

    /* compiled from: ADItemInfo */
    public static class i {

        /* renamed from: a  reason: collision with root package name */
        String f1091a;

        /* renamed from: b  reason: collision with root package name */
        int f1092b;
        int c;
        String d;
        String e;
        String f;

        public String a() {
            return this.f1091a;
        }

        public int b() {
            return this.f1092b;
        }

        public int c() {
            return this.c;
        }
    }

    /* compiled from: ADItemInfo */
    public static class m extends i {
        /* access modifiers changed from: private */
        public float g;
        /* access modifiers changed from: private */
        public float h;
        /* access modifiers changed from: private */
        public int i;
        /* access modifiers changed from: private */
        public int j;

        public float d() {
            return this.h;
        }

        public int e() {
            return this.i;
        }

        public int f() {
            return this.j;
        }
    }

    /* compiled from: ADItemInfo */
    static class l {

        /* renamed from: a  reason: collision with root package name */
        private final String f1097a = "start";

        /* renamed from: b  reason: collision with root package name */
        private final String f1098b = "count";
        private final String c = "total";
        private final int d;
        private final int e;
        private final int f;

        public l(JSONObject jSONObject) throws JSONException {
            int i = 0;
            this.d = jSONObject.has("start") ? jSONObject.getInt("start") : 0;
            this.e = jSONObject.has("count") ? jSONObject.getInt("count") : 0;
            this.f = jSONObject.has("total") ? jSONObject.getInt("total") : i;
        }

        public k a() {
            return new k(this.d, this.e, this.f);
        }
    }

    /* compiled from: ADItemInfo */
    static abstract class b {

        /* renamed from: a  reason: collision with root package name */
        private final String f1082a = "info";

        /* renamed from: b  reason: collision with root package name */
        private l f1083b;

        public b(JSONObject jSONObject) throws JSONException {
            this.f1083b = new l(jSONObject.getJSONObject("info"));
        }

        public k a() {
            return this.f1083b.a();
        }
    }

    /* compiled from: ADItemInfo */
    static abstract class d {

        /* renamed from: a  reason: collision with root package name */
        final String f1086a;

        /* renamed from: b  reason: collision with root package name */
        final String f1087b;
        final String c;
        final String d;
        final int e;
        final String f;
        final String g;
        final String h;
        private final String i = "code";
        private final String j = "name";
        private final String k = "description";
        private final String l = "state";
        private final String m = "priority";
        private final String n = "official_site_url";
        private final String o = "registerd_date";
        private final String p = "updated_date";

        public d(JSONObject jSONObject) throws JSONException {
            String str = null;
            this.f1086a = jSONObject.has("code") ? jSONObject.getString("code") : null;
            this.f1087b = jSONObject.has("name") ? jSONObject.getString("name") : null;
            this.c = jSONObject.has("description") ? jSONObject.getString("description") : null;
            this.d = jSONObject.has("state") ? jSONObject.getString("state") : null;
            this.e = jSONObject.has("priority") ? jSONObject.getInt("priority") : 0;
            this.f = jSONObject.has("official_site_url") ? jSONObject.getString("official_site_url") : null;
            this.g = jSONObject.has("registerd_date") ? jSONObject.getString("registerd_date") : null;
            this.h = jSONObject.has("updated_date") ? jSONObject.getString("updated_date") : str;
        }
    }

    /* compiled from: ADItemInfo */
    static class f extends b {

        /* renamed from: a  reason: collision with root package name */
        h[] f1089a;

        /* renamed from: b  reason: collision with root package name */
        private final String f1090b = "data";

        public f(JSONObject jSONObject) throws JSONException {
            super(jSONObject);
            JSONArray jSONArray = jSONObject.getJSONArray("data");
            int length = jSONArray.length();
            this.f1089a = new h[length];
            for (int i = 0; i < length; i++) {
                this.f1089a[i] = new h(jSONArray.getJSONObject(i));
            }
        }
    }

    /* compiled from: ADItemInfo */
    static class h extends d {
        private final String i = "images";
        private final String j = "cover";
        private final j k;

        public h(JSONObject jSONObject) throws JSONException {
            super(jSONObject);
            this.k = new j(jSONObject.getJSONObject("images").getJSONArray("cover").getJSONObject(0));
        }

        public g a() {
            g gVar = new g();
            gVar.f1084a = this.f1086a;
            gVar.f1085b = this.f1087b;
            gVar.c = this.c;
            gVar.d = this.d;
            gVar.e = this.e;
            gVar.f = this.f;
            gVar.g = this.g;
            gVar.h = this.h;
            i unused = gVar.i = this.k.a();
            return gVar;
        }
    }

    /* compiled from: ADItemInfo */
    static class p extends b {

        /* renamed from: a  reason: collision with root package name */
        r[] f1100a;

        /* renamed from: b  reason: collision with root package name */
        private final String f1101b = "data";

        public p(JSONObject jSONObject) throws JSONException {
            super(jSONObject);
            JSONArray jSONArray = jSONObject.getJSONArray("data");
            int length = jSONArray.length();
            this.f1100a = new r[length];
            for (int i = 0; i < length; i++) {
                this.f1100a[i] = new r(jSONArray.getJSONObject(i));
            }
        }
    }

    /* compiled from: ADItemInfo */
    static class r extends d {
        private final String i = "images";
        private final String j = "cover";
        private final String k = "bi";
        private final String l = "id";
        private final int m;
        private final n n;
        private final j o;

        public r(JSONObject jSONObject) throws JSONException {
            super(jSONObject);
            this.m = jSONObject.getInt("id");
            JSONObject jSONObject2 = jSONObject.getJSONObject("images");
            this.n = new n(jSONObject2.getJSONArray("cover").getJSONObject(0));
            this.o = new j(jSONObject2.getJSONArray("bi").getJSONObject(0));
        }

        public q a() {
            q qVar = new q();
            int unused = qVar.i = this.m;
            qVar.f1084a = this.f1086a;
            qVar.f1085b = this.f1087b;
            qVar.c = this.c;
            qVar.d = this.d;
            qVar.e = this.e;
            qVar.f = this.f;
            qVar.g = this.g;
            qVar.h = this.h;
            m unused2 = qVar.j = this.n.b();
            i unused3 = qVar.k = this.o.a();
            return qVar;
        }
    }

    /* compiled from: ADItemInfo */
    static class j {

        /* renamed from: a  reason: collision with root package name */
        final String f1093a;

        /* renamed from: b  reason: collision with root package name */
        final int f1094b;
        final int c;
        final String d;
        final String e;
        final String f;
        private final String g = "contact_url";
        private final String h = "width";
        private final String i = "height";
        private final String j = "registerd_date";
        private final String k = "updated_date";
        private final String l = "device_type";

        public j(JSONObject jSONObject) throws JSONException {
            String str = null;
            this.f1093a = jSONObject.has("contact_url") ? jSONObject.getString("contact_url") : null;
            int i2 = 0;
            this.f1094b = jSONObject.has("width") ? jSONObject.getInt("width") : 0;
            this.c = jSONObject.has("height") ? jSONObject.getInt("height") : i2;
            this.d = jSONObject.has("registerd_date") ? jSONObject.getString("registerd_date") : null;
            this.e = jSONObject.has("updated_date") ? jSONObject.getString("updated_date") : null;
            this.f = jSONObject.has("device_type") ? jSONObject.getString("device_type") : str;
        }

        public i a() {
            i iVar = new i();
            iVar.f1091a = this.f1093a;
            iVar.f1092b = this.f1094b;
            iVar.c = this.c;
            iVar.d = this.d;
            iVar.e = this.e;
            iVar.f = this.f;
            return iVar;
        }
    }

    /* compiled from: ADItemInfo */
    static class n extends j {
        private final String g = "center";
        private final String h = "x";
        private final String i = "y";
        private final String j = "height_range";
        private final String k = "min";
        private final String l = "max";
        private final float m;
        private final float n;
        private final int o;
        private final int p;

        public n(JSONObject jSONObject) throws JSONException {
            super(jSONObject);
            JSONObject jSONObject2 = jSONObject.getJSONObject("center");
            boolean has = jSONObject2.has("x");
            float f = GlobalDefine.DEFAULT_AUTO_FILTER_VALUE;
            this.m = has ? Float.parseFloat(jSONObject2.getString("x")) : GlobalDefine.DEFAULT_AUTO_FILTER_VALUE;
            this.n = jSONObject2.has("y") ? Float.parseFloat(jSONObject2.getString("y")) : f;
            JSONObject jSONObject3 = jSONObject.getJSONObject("height_range");
            int i2 = 0;
            this.o = jSONObject3.has("min") ? jSONObject3.getInt("min") : 0;
            this.p = jSONObject3.has("max") ? jSONObject3.getInt("max") : i2;
        }

        public i a() {
            return b();
        }

        public m b() {
            m mVar = new m();
            mVar.f1091a = this.f1093a;
            mVar.f1092b = this.f1094b;
            mVar.c = this.c;
            mVar.d = this.d;
            mVar.e = this.e;
            mVar.f = this.f;
            float unused = mVar.g = this.m;
            float unused2 = mVar.h = this.n;
            int unused3 = mVar.i = this.o;
            int unused4 = mVar.j = this.p;
            return mVar;
        }
    }
}
