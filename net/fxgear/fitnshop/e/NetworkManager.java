package net.fxgear.fitnshop.e;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import android.util.Log;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import net.fxgear.GlobalDefine;
import net.fxgear.fitnshop.e.b;
import net.fxgear.fitnshop.h;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: NetworkManager */
public class NetworkManager {

    /* renamed from: a  reason: collision with root package name */
    static final String f1116a = ("&" + System.currentTimeMillis());

    /* compiled from: NetworkManager */
    public interface f {
        void a();

        void a(int i, Object obj);
    }

    public static b a(Context context, f fVar) {
        b bVar = new b(context, fVar);
        bVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        return bVar;
    }

    /* compiled from: NetworkManager */
    public static class b extends AsyncTask<Void, Void, Void> {

        /* renamed from: a  reason: collision with root package name */
        private final String f1125a = "%s/v2/package/chkInfo?";

        /* renamed from: b  reason: collision with root package name */
        private final String f1126b = "&pkg_name=%s";
        private final String c = "&os=%s";
        private final String d = "&version=%s";
        private final String e = "os";
        private final String f = "app_link";
        private final String g = "version";
        private final String h = "required_version";
        private final String i = "sdk_permission";
        private Context j;
        private f k;
        private a l = new a();

        /* compiled from: NetworkManager */
        public class a {

            /* renamed from: a  reason: collision with root package name */
            public int f1127a = 0;

            /* renamed from: b  reason: collision with root package name */
            public String f1128b;
            public String c;
            public int d;
            public int e;
            public boolean f;

            public a() {
            }
        }

        public b(Context context, f fVar) {
            this.j = context;
            this.k = fVar;
        }

        /* access modifiers changed from: protected */
        public void onPreExecute() {
            if (this.k != null) {
                this.k.a();
            }
        }

        /* access modifiers changed from: protected */
        /* renamed from: a */
        public Void doInBackground(Void... voidArr) {
            if (this.j != null) {
                try {
                    PackageInfo packageInfo = this.j.getPackageManager().getPackageInfo(this.j.getPackageName(), 0);
                    StringBuilder sb = new StringBuilder(String.format("%s/v2/package/chkInfo?", new Object[]{h.f1164b.n}));
                    sb.append(String.format("&pkg_name=%s", new Object[]{packageInfo.packageName}));
                    sb.append(String.format("&os=%s", new Object[]{"android"}));
                    sb.append(String.format("&version=%s", new Object[]{Integer.valueOf(packageInfo.versionCode)}));
                    String a2 = new e().a(sb.toString(), "GET", (HashMap<String, String>) null);
                    Log.d("NetworkManager", "FitNshop doInBackground()+" + sb.toString());
                    if (a2 != null) {
                        h.b(a2);
                        JSONObject jSONObject = new JSONObject(a2);
                        this.l.f1128b = jSONObject.getString("os");
                        this.l.c = jSONObject.getString("app_link");
                        this.l.d = jSONObject.getInt("version");
                        this.l.e = jSONObject.getInt("required_version");
                        this.l.f = jSONObject.getBoolean("sdk_permission");
                        this.l.f1127a = -2;
                    }
                } catch (PackageManager.NameNotFoundException e2) {
                    this.l.f1127a = 1;
                    e2.printStackTrace();
                } catch (IllegalArgumentException e3) {
                    this.l.f1127a = 2;
                    e3.printStackTrace();
                } catch (IOException e4) {
                    this.l.f1127a = 2;
                    e4.printStackTrace();
                } catch (JSONException e5) {
                    this.l.f1127a = 3;
                    e5.printStackTrace();
                }
            } else {
                this.l.f1127a = 1;
                Log.e("NetworkManager", "ERROR :: wrong param.");
            }
            return null;
        }

        /* access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(Void voidR) {
            int i2 = this.l.f1127a;
            if (i2 != -2) {
                this.l.f1128b = null;
                this.l.c = null;
                this.l.e = 0;
                this.l.d = 0;
                this.l.f = false;
            }
            if (this.k != null) {
                this.k.a(i2, this.l);
            }
        }

        /* access modifiers changed from: protected */
        /* renamed from: b */
        public void onCancelled(Void voidR) {
            Log.d("NetworkManager", "onCancelled()+");
            if (this.k != null) {
                this.k.a(-1, (Object) null);
            }
        }
    }

    public static e a(Activity activity, e.a aVar, f fVar) {
        e eVar = new e(activity, aVar, fVar);
        eVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        return eVar;
    }

    /* compiled from: NetworkManager */
    public static class e extends AsyncTask<Void, Void, Void> {

        /* renamed from: a  reason: collision with root package name */
        private Activity f1137a;

        /* renamed from: b  reason: collision with root package name */
        private final b f1138b = new b();
        private e c = null;
        private f d = null;

        /* compiled from: NetworkManager */
        public static class a {

            /* renamed from: a  reason: collision with root package name */
            public int f1139a = -1;

            /* renamed from: b  reason: collision with root package name */
            public int f1140b = -1;
            public int c = -1;
            public int d = -1;
            public int e = -1;
            public int f = -1;
        }

        /* compiled from: NetworkManager */
        public class b {

            /* renamed from: a  reason: collision with root package name */
            public a f1141a;

            /* renamed from: b  reason: collision with root package name */
            public a f1142b;
            public b c;
            public LinkedHashMap<String, ArrayList<b.a.C0035a>> d;
            public int e = 0;

            public b() {
            }
        }

        public e(Activity activity, a aVar, f fVar) {
            Log.d("NetworkManager", "MultiBrandItemTask()+");
            this.f1137a = activity;
            this.d = fVar;
            this.f1138b.f1141a = aVar;
        }

        /* access modifiers changed from: protected */
        public void onPreExecute() {
            if (this.d != null) {
                this.d.a();
            }
        }

        /* access modifiers changed from: protected */
        /* JADX WARNING: Code restructure failed: missing block: B:56:0x0276, code lost:
            r2 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:58:?, code lost:
            r2.printStackTrace();
            r14.f1138b.e = 3;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:59:0x027e, code lost:
            return null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:89:0x038d, code lost:
            r0 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:90:0x038e, code lost:
            r0.printStackTrace();
            r14.f1138b.e = 3;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:91:0x0396, code lost:
            r15 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:92:0x0397, code lost:
            r15.printStackTrace();
            r14.f1138b.e = 2;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Removed duplicated region for block: B:91:0x0396 A[ExcHandler: IOException (r15v3 'e' java.io.IOException A[CUSTOM_DECLARE]), Splitter:B:1:0x000a] */
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.lang.Void doInBackground(java.lang.Void... r15) {
            /*
                r14 = this;
                java.lang.String r15 = "NetworkManager"
                java.lang.String r0 = "doInBackground()+"
                android.util.Log.d(r15, r0)
                r15 = 3
                r0 = 2
                r1 = 0
                net.fxgear.fitnshop.e.e r2 = new net.fxgear.fitnshop.e.e     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r2.<init>()     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r14.c = r2     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                android.app.Activity r2 = r14.f1137a     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r2 = net.fxgear.fitnshop.h.a((android.app.Activity) r2)     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r3 = "NetworkManager"
                java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r4.<init>()     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r5 = "Check resolution : "
                r4.append(r5)     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r4.append(r2)     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r4 = r4.toString()     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                android.util.Log.d(r3, r4)     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                net.fxgear.fitnshop.e.d$e$b r3 = r14.f1138b     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                net.fxgear.fitnshop.e.d$e$a r3 = r3.f1141a     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                int r3 = r3.f1139a     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r4 = 5
                r5 = 4
                r6 = -1
                r7 = 1
                r8 = 0
                if (r3 < 0) goto L_0x0140
                net.fxgear.fitnshop.e.d$e$b r3 = r14.f1138b     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                net.fxgear.fitnshop.e.d$e$a r3 = r3.f1141a     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                int r3 = r3.f1140b     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                if (r3 <= 0) goto L_0x0140
                java.lang.String r3 = "%s?start=%d&count=%d&device_model=%s&device_os=%s"
                java.lang.Object[] r9 = new java.lang.Object[r4]     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r10.<init>()     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                net.fxgear.fitnshop.g r11 = net.fxgear.fitnshop.h.f1164b     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r11 = r11.q     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r10.append(r11)     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r11 = "/AD/all"
                r10.append(r11)     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r10 = r10.toString()     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r9[r8] = r10     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                net.fxgear.fitnshop.e.d$e$b r10 = r14.f1138b     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                net.fxgear.fitnshop.e.d$e$a r10 = r10.f1141a     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                int r10 = r10.f1139a     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r9[r7] = r10     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                net.fxgear.fitnshop.e.d$e$b r10 = r14.f1138b     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                net.fxgear.fitnshop.e.d$e$a r10 = r10.f1141a     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                int r10 = r10.f1140b     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r9[r0] = r10     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r9[r15] = r2     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r10 = "android"
                r9[r5] = r10     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r3 = java.lang.String.format(r3, r9)     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                net.fxgear.fitnshop.g r9 = net.fxgear.fitnshop.h.f1164b     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                boolean r9 = r9.i()     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                if (r9 == 0) goto L_0x00a3
                java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r9.<init>()     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r9.append(r3)     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r3 = "&state=%s"
                java.lang.Object[] r10 = new java.lang.Object[r7]     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r11 = "all"
                r10[r8] = r11     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r3 = java.lang.String.format(r3, r10)     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r9.append(r3)     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r3 = r9.toString()     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                goto L_0x00be
            L_0x00a3:
                java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r9.<init>()     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r9.append(r3)     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r3 = "&state=%s"
                java.lang.Object[] r10 = new java.lang.Object[r7]     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r11 = "activated"
                r10[r8] = r11     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r3 = java.lang.String.format(r3, r10)     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r9.append(r3)     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r3 = r9.toString()     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
            L_0x00be:
                net.fxgear.fitnshop.e.e r9 = r14.c     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r10.<init>()     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r10.append(r3)     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r3 = net.fxgear.fitnshop.e.d.f1116a     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r10.append(r3)     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r3 = r10.toString()     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r10 = "GET"
                java.lang.String r3 = r9.a(r3, r10, r1)     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                if (r3 == 0) goto L_0x013b
                net.fxgear.fitnshop.h.b((java.lang.String) r3)     // Catch:{ JSONException -> 0x0132, IOException -> 0x0396 }
                org.json.JSONObject r9 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0132, IOException -> 0x0396 }
                r9.<init>(r3)     // Catch:{ JSONException -> 0x0132, IOException -> 0x0396 }
                net.fxgear.fitnshop.e.a$f r3 = new net.fxgear.fitnshop.e.a$f     // Catch:{ JSONException -> 0x0132, IOException -> 0x0396 }
                r3.<init>(r9)     // Catch:{ JSONException -> 0x0132, IOException -> 0x0396 }
                net.fxgear.fitnshop.e.a$e r9 = new net.fxgear.fitnshop.e.a$e     // Catch:{ JSONException -> 0x0132, IOException -> 0x0396 }
                r9.<init>()     // Catch:{ JSONException -> 0x0132, IOException -> 0x0396 }
                net.fxgear.fitnshop.e.a$k r10 = r3.a()     // Catch:{ JSONException -> 0x0132, IOException -> 0x0396 }
                r9.f1081a = r10     // Catch:{ JSONException -> 0x0132, IOException -> 0x0396 }
                net.fxgear.fitnshop.e.a$h[] r10 = r3.f1089a     // Catch:{ JSONException -> 0x0132, IOException -> 0x0396 }
                int r10 = r10.length     // Catch:{ JSONException -> 0x0132, IOException -> 0x0396 }
                net.fxgear.fitnshop.e.a$g[] r11 = new net.fxgear.fitnshop.e.a.g[r10]     // Catch:{ JSONException -> 0x0132, IOException -> 0x0396 }
                r9.f1088b = r11     // Catch:{ JSONException -> 0x0132, IOException -> 0x0396 }
                r11 = 0
            L_0x00f9:
                if (r11 >= r10) goto L_0x011c
                boolean r12 = r14.isCancelled()     // Catch:{ JSONException -> 0x0132, IOException -> 0x0396 }
                if (r12 == 0) goto L_0x010d
                java.lang.String r2 = "NetworkManager"
                java.lang.String r3 = "Cancel task."
                android.util.Log.e(r2, r3)     // Catch:{ JSONException -> 0x0132, IOException -> 0x0396 }
                net.fxgear.fitnshop.e.d$e$b r2 = r14.f1138b     // Catch:{ JSONException -> 0x0132, IOException -> 0x0396 }
                r2.e = r6     // Catch:{ JSONException -> 0x0132, IOException -> 0x0396 }
                return r1
            L_0x010d:
                net.fxgear.fitnshop.e.a$h[] r12 = r3.f1089a     // Catch:{ JSONException -> 0x0132, IOException -> 0x0396 }
                r12 = r12[r11]     // Catch:{ JSONException -> 0x0132, IOException -> 0x0396 }
                net.fxgear.fitnshop.e.a$g r12 = r12.a()     // Catch:{ JSONException -> 0x0132, IOException -> 0x0396 }
                net.fxgear.fitnshop.e.a$g[] r13 = r9.f1088b     // Catch:{ JSONException -> 0x0132, IOException -> 0x0396 }
                r13[r11] = r12     // Catch:{ JSONException -> 0x0132, IOException -> 0x0396 }
                int r11 = r11 + 1
                goto L_0x00f9
            L_0x011c:
                net.fxgear.fitnshop.e.d$e$b r3 = r14.f1138b     // Catch:{ JSONException -> 0x0132, IOException -> 0x0396 }
                net.fxgear.fitnshop.e.a r3 = r3.f1142b     // Catch:{ JSONException -> 0x0132, IOException -> 0x0396 }
                if (r3 != 0) goto L_0x012b
                net.fxgear.fitnshop.e.d$e$b r3 = r14.f1138b     // Catch:{ JSONException -> 0x0132, IOException -> 0x0396 }
                net.fxgear.fitnshop.e.a r10 = new net.fxgear.fitnshop.e.a     // Catch:{ JSONException -> 0x0132, IOException -> 0x0396 }
                r10.<init>()     // Catch:{ JSONException -> 0x0132, IOException -> 0x0396 }
                r3.f1142b = r10     // Catch:{ JSONException -> 0x0132, IOException -> 0x0396 }
            L_0x012b:
                net.fxgear.fitnshop.e.d$e$b r3 = r14.f1138b     // Catch:{ JSONException -> 0x0132, IOException -> 0x0396 }
                net.fxgear.fitnshop.e.a r3 = r3.f1142b     // Catch:{ JSONException -> 0x0132, IOException -> 0x0396 }
                r3.f1075a = r9     // Catch:{ JSONException -> 0x0132, IOException -> 0x0396 }
                goto L_0x0140
            L_0x0132:
                r2 = move-exception
                r2.printStackTrace()     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                net.fxgear.fitnshop.e.d$e$b r2 = r14.f1138b     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r2.e = r15     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                return r1
            L_0x013b:
                net.fxgear.fitnshop.e.d$e$b r2 = r14.f1138b     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r2.e = r0     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                return r1
            L_0x0140:
                boolean r3 = r14.isCancelled()     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                if (r3 == 0) goto L_0x0152
                java.lang.String r2 = "NetworkManager"
                java.lang.String r3 = "Cancel task."
                android.util.Log.e(r2, r3)     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                net.fxgear.fitnshop.e.d$e$b r2 = r14.f1138b     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r2.e = r6     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                return r1
            L_0x0152:
                net.fxgear.fitnshop.e.d$e$b r3 = r14.f1138b     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                net.fxgear.fitnshop.e.d$e$a r3 = r3.f1141a     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                int r3 = r3.c     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r9 = -2
                if (r3 < 0) goto L_0x0284
                net.fxgear.fitnshop.e.d$e$b r3 = r14.f1138b     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                net.fxgear.fitnshop.e.d$e$a r3 = r3.f1141a     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                int r3 = r3.d     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                if (r3 <= 0) goto L_0x0284
                java.lang.String r3 = "%s?start=%d&count=%d&device_model=%s&device_os=%s"
                java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r10.<init>()     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                net.fxgear.fitnshop.g r11 = net.fxgear.fitnshop.h.f1164b     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r11 = r11.q     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r10.append(r11)     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r11 = "/Brand/all"
                r10.append(r11)     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r10 = r10.toString()     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r4[r8] = r10     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                net.fxgear.fitnshop.e.d$e$b r10 = r14.f1138b     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                net.fxgear.fitnshop.e.d$e$a r10 = r10.f1141a     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                int r10 = r10.c     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r4[r7] = r10     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                net.fxgear.fitnshop.e.d$e$b r10 = r14.f1138b     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                net.fxgear.fitnshop.e.d$e$a r10 = r10.f1141a     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                int r10 = r10.d     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r4[r0] = r10     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r4[r15] = r2     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r2 = "android"
                r4[r5] = r2     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r2 = java.lang.String.format(r3, r4)     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                net.fxgear.fitnshop.g r3 = net.fxgear.fitnshop.h.f1164b     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                boolean r3 = r3.i()     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                if (r3 == 0) goto L_0x01c4
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r3.<init>()     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r3.append(r2)     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r2 = "&state=%s"
                java.lang.Object[] r4 = new java.lang.Object[r7]     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r10 = "all"
                r4[r8] = r10     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r2 = java.lang.String.format(r2, r4)     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r3.append(r2)     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r2 = r3.toString()     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                goto L_0x01df
            L_0x01c4:
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r3.<init>()     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r3.append(r2)     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r2 = "&state=%s"
                java.lang.Object[] r4 = new java.lang.Object[r7]     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r10 = "activated"
                r4[r8] = r10     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r2 = java.lang.String.format(r2, r4)     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r3.append(r2)     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r2 = r3.toString()     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
            L_0x01df:
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r3.<init>()     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r3.append(r2)     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r2 = "&order=%s&order_type=%s"
                java.lang.Object[] r4 = new java.lang.Object[r0]     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r10 = "priority"
                r4[r8] = r10     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r10 = "desc"
                r4[r7] = r10     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r2 = java.lang.String.format(r2, r4)     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r3.append(r2)     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r2 = r3.toString()     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                net.fxgear.fitnshop.e.e r3 = new net.fxgear.fitnshop.e.e     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r3.<init>()     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r4 = "GET"
                java.lang.String r2 = r3.a(r2, r4, r1)     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                if (r2 == 0) goto L_0x0383
                net.fxgear.fitnshop.h.b((java.lang.String) r2)     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                net.fxgear.fitnshop.e.d$e$b r3 = r14.f1138b     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                net.fxgear.fitnshop.e.b r4 = new net.fxgear.fitnshop.e.b     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r4.<init>(r2)     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r3.c = r4     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                net.fxgear.fitnshop.e.d$e$b r2 = r14.f1138b     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                net.fxgear.fitnshop.e.d$e$a r2 = r2.f1141a     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                int r2 = r2.e     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                if (r2 != 0) goto L_0x0388
                net.fxgear.fitnshop.e.d$e$b r2 = r14.f1138b     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                net.fxgear.fitnshop.e.b r2 = r2.c     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                int r2 = r2.c     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                if (r2 <= 0) goto L_0x0388
                net.fxgear.fitnshop.e.d$e$b r2 = r14.f1138b     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.util.LinkedHashMap r3 = new java.util.LinkedHashMap     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r3.<init>()     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r2.d = r3     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                net.fxgear.fitnshop.g r2 = net.fxgear.fitnshop.h.f1164b     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                boolean r2 = r2.d()     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                if (r2 == 0) goto L_0x0368
                int r6 = net.fxgear.fitnshop.h.c     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
            L_0x0368:
                java.lang.String[] r2 = net.fxgear.fitnshop.h.d     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                int r2 = r2.length     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                if (r8 >= r2) goto L_0x0388
                java.lang.String[] r2 = net.fxgear.fitnshop.h.d     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r2 = r2[r8]     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.lang.String r3 = net.fxgear.fitnshop.e.d.a((int) r6, (java.lang.String) r2)     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                net.fxgear.fitnshop.e.d$e$b r4 = r14.f1138b     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.util.LinkedHashMap<java.lang.String, java.util.ArrayList<net.fxgear.fitnshop.e.b$a$a>> r4 = r4.d     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                java.util.ArrayList r3 = net.fxgear.fitnshop.e.b.a.C0035a.a(r3)     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r4.put(r2, r3)     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                int r8 = r8 + 1
                goto L_0x0368
            L_0x0383:
                net.fxgear.fitnshop.e.d$e$b r2 = r14.f1138b     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r2.e = r0     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                return r1
            L_0x0388:
                net.fxgear.fitnshop.e.d$e$b r2 = r14.f1138b     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                r2.e = r9     // Catch:{ IOException -> 0x0396, JSONException -> 0x038d }
                goto L_0x039e
            L_0x038d:
                r0 = move-exception
                r0.printStackTrace()
                net.fxgear.fitnshop.e.d$e$b r0 = r14.f1138b
                r0.e = r15
                goto L_0x039e
            L_0x0396:
                r15 = move-exception
                r15.printStackTrace()
                net.fxgear.fitnshop.e.d$e$b r15 = r14.f1138b
                r15.e = r0
            L_0x039e:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: net.fxgear.fitnshop.e.d.e.doInBackground(java.lang.Void[]):java.lang.Void");
        }

        /* access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(Void voidR) {
            int i = this.f1138b.e;
            if (i != -2) {
                this.f1138b.f1142b = null;
                this.f1138b.c = null;
            }
            if (this.d != null) {
                this.d.a(i, this.f1138b);
            }
        }

        /* access modifiers changed from: protected */
        /* renamed from: b */
        public void onCancelled(Void voidR) {
            if (this.d != null) {
                this.d.a(-1, (Object) null);
            }
        }

        public void a() {
            if (this.c != null) {
                this.c.a();
            }
            if (getStatus() != AsyncTask.Status.FINISHED) {
                cancel(true);
            }
        }
    }

    public static String a(int i, String str) throws IllegalArgumentException, IOException {
        boolean z;
        String str2;
        String str3;
        StringBuilder sb = new StringBuilder(String.format("%s/category/list?", new Object[]{h.f1164b.n}));
        if (h.f1164b.t != null) {
            sb.append(String.format("account_uuid=%s", new Object[]{h.f1164b.t}));
            z = true;
        } else {
            z = false;
        }
        if (!(i == -1 || i == -2)) {
            if (z) {
                sb.append("&");
            } else {
                z = true;
            }
            sb.append(String.format("brand_id=%d", new Object[]{Integer.valueOf(i)}));
        }
        if (z) {
            sb.append("&");
        }
        if (str == null) {
            str3 = GlobalDefine.GENDER_WOMAN_STRING;
            str2 = GlobalDefine.REAL_VIDEO_NONE_DATE;
        } else if (str.equals(GlobalDefine.GENDER_MAN_STRING)) {
            str3 = GlobalDefine.GENDER_MAN_STRING;
            str2 = GlobalDefine.REAL_VIDEO_NONE_DATE;
        } else if (str.equals("girl")) {
            str3 = GlobalDefine.GENDER_WOMAN_STRING;
            str2 = "1";
        } else if (str.equals("boy")) {
            str3 = GlobalDefine.GENDER_MAN_STRING;
            str2 = "1";
        } else {
            str3 = GlobalDefine.GENDER_WOMAN_STRING;
            str2 = GlobalDefine.REAL_VIDEO_NONE_DATE;
        }
        sb.append(String.format("sex=%s", new Object[]{str3}));
        sb.append(String.format("&", new Object[0]));
        sb.append(String.format("kids_yn=%s", new Object[]{str2}));
        if (h.f1164b.i()) {
            sb.append(String.format("&status=%s", new Object[]{"all"}));
        } else {
            sb.append(String.format("&status=%s", new Object[]{"activated"}));
        }
        return new e().a(sb.toString(), "GET", (HashMap<String, String>) null);
    }

    public static C0037d a(C0037d.a aVar, f fVar) {
        C0037d dVar = new C0037d(aVar, fVar);
        dVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        return dVar;
    }

    /* renamed from: net.fxgear.fitnshop.e.d$d  reason: collision with other inner class name */
    /* compiled from: NetworkManager */
    public static class C0037d extends AsyncTask<Void, Void, Void> {

        /* renamed from: a  reason: collision with root package name */
        private final String f1131a = "%s/item/list?";

        /* renamed from: b  reason: collision with root package name */
        private final String f1132b = "item_status=%s";
        private final String c = "&item_cate_status=%s";
        private final String d = "&sale_type=%s";
        private final String e = "&from=%s";
        private final String f = "&include_cate_family_flag=%s";
        private final String g = "&include_cate_unassigned_flag=%s";
        private final String h = "activated";
        private final String i = "ready,activated";
        private final String j = "ready,activated,disabled";
        private final String k = "&item_name=%s";
        private final String l = "&brand_id=%s";
        private final String m = "&item_cate_id=%s";
        private final String n = "&start=%s&count=%s";
        private final String o = "&item_sex=%s&item_kids=%s&order=%s&order_type=%s";
        private final String p = "&show=thumbnail,td_list,categories";
        private final String q = "asc";
        private final String r = "desc";
        private final String s = "price";
        private final String t = "registerd_date";
        private b u = new b();
        private f v;

        /* renamed from: net.fxgear.fitnshop.e.d$d$a */
        /* compiled from: NetworkManager */
        public static class a {

            /* renamed from: a  reason: collision with root package name */
            public String f1133a = null;

            /* renamed from: b  reason: collision with root package name */
            public int f1134b = -2;
            public int c = -2;
            public int d = -1;
            public int e = -1;
            public String f = GlobalDefine.GENDER_WOMAN_STRING;
            public String g = Integer.toString(2);
            public int h = 0;
            public boolean i = false;
        }

        /* renamed from: net.fxgear.fitnshop.e.d$d$b */
        /* compiled from: NetworkManager */
        public class b {

            /* renamed from: a  reason: collision with root package name */
            public a f1135a;

            /* renamed from: b  reason: collision with root package name */
            public c f1136b;
            public a.C0036a c;
            public int d = 0;

            public b() {
            }
        }

        public C0037d(a aVar, f fVar) {
            this.u.f1135a = aVar;
            this.v = fVar;
        }

        /* access modifiers changed from: protected */
        public void onPreExecute() {
            Log.d("NetworkManager", "ClothesInfoTask, onPreExecute()+");
            if (this.v != null) {
                this.v.a();
            }
        }

        /* access modifiers changed from: protected */
        /* renamed from: a */
        public Void doInBackground(Void... voidArr) {
            boolean z;
            Log.d("NetworkManager", "ClothesInfoTask, doInBackground()+");
            try {
                e eVar = new e();
                if (this.u.f1135a.i) {
                    this.u.c = a.a();
                    if (this.u.c == null) {
                        this.u.d = 3;
                        return null;
                    }
                }
                StringBuilder sb = new StringBuilder();
                sb.append(String.format("%s/item/list?", new Object[]{h.f1164b.n}));
                if (h.f1164b.t != null) {
                    sb.append(String.format("account_uuid=%s", new Object[]{h.f1164b.t}));
                    z = true;
                } else {
                    z = false;
                }
                if (h.f1164b.i()) {
                    if (z) {
                        sb.append("&");
                    }
                    sb.append(String.format("item_status=%s", new Object[]{"ready,activated,disabled"}));
                    sb.append(String.format("&item_cate_status=%s", new Object[]{"ready,activated,disabled"}));
                } else {
                    if (z) {
                        sb.append("&");
                    }
                    sb.append(String.format("item_status=%s", new Object[]{"activated"}));
                    sb.append(String.format("&item_cate_status=%s", new Object[]{"activated"}));
                }
                if (this.u.f1135a.f1133a != null) {
                    sb.append(String.format("&item_name=%s", new Object[]{URLEncoder.encode(this.u.f1135a.f1133a, "UTF-8")}));
                    if (h.f1164b.d()) {
                        sb.append(String.format("&brand_id=%s", new Object[]{String.valueOf(this.u.f1135a.f1134b)}));
                    }
                } else {
                    if (!(this.u.f1135a.f1134b == -1 || this.u.f1135a.f1134b == -2)) {
                        sb.append(String.format("&brand_id=%s", new Object[]{String.valueOf(this.u.f1135a.f1134b)}));
                    }
                    if (!(this.u.f1135a.c == -1 || this.u.f1135a.c == -2)) {
                        sb.append(String.format("&item_cate_id=%s", new Object[]{String.valueOf(this.u.f1135a.c)}));
                    }
                }
                sb.append(a(this.u.f1135a.f, this.u.f1135a.h));
                sb.append(String.format("&start=%s&count=%s", new Object[]{Integer.valueOf(this.u.f1135a.d), Integer.valueOf(this.u.f1135a.e)}));
                sb.append("&show=thumbnail,td_list,categories");
                String a2 = eVar.a(sb.toString(), "GET", (HashMap<String, String>) null);
                if (a2 != null) {
                    h.b(a2);
                    JSONObject jSONObject = new JSONObject(a2);
                    this.u.f1136b = new c(jSONObject);
                    this.u.d = -2;
                }
            } catch (IllegalArgumentException e2) {
                this.u.d = 2;
                e2.printStackTrace();
            } catch (IOException e3) {
                this.u.d = 2;
                e3.printStackTrace();
            } catch (JSONException e4) {
                this.u.d = 3;
                e4.printStackTrace();
            }
            return null;
        }

        /* access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(Void voidR) {
            Log.d("NetworkManager", "ClothesInfoTask, onPostExecute()+");
            int i2 = this.u.d;
            if (i2 != -2) {
                this.u.f1136b = null;
                this.u.c = null;
            }
            if (this.v != null) {
                this.v.a(i2, this.u);
            }
        }

        /* access modifiers changed from: protected */
        public void onCancelled() {
            Log.e("NetworkManager", "ClothesInfoTask, onCancelled()+");
            if (this.v != null) {
                this.v.a(-1, (Object) null);
            }
        }

        public void a() {
            Log.d("NetworkManager", "ClothesInfoTask, stopTask()+");
            if (getStatus() != AsyncTask.Status.FINISHED) {
                cancel(true);
            }
        }

        private String a(String str, int i2) {
            String str2;
            String str3;
            String str4;
            String str5;
            switch (i2) {
                case 1:
                    str2 = "price";
                    str3 = "desc";
                    break;
                case 2:
                    str2 = "price";
                    str3 = "asc";
                    break;
                default:
                    str2 = "registerd_date";
                    str3 = "desc";
                    break;
            }
            if (str == null) {
                str4 = GlobalDefine.GENDER_WOMAN_STRING;
                str5 = GlobalDefine.REAL_VIDEO_NONE_DATE;
            } else if (str.equals(GlobalDefine.GENDER_MAN_STRING)) {
                str4 = GlobalDefine.GENDER_MAN_STRING;
                str5 = GlobalDefine.REAL_VIDEO_NONE_DATE;
            } else if (str.equals("girl")) {
                str4 = GlobalDefine.GENDER_WOMAN_STRING;
                str5 = "1";
            } else if (str.equals("boy")) {
                str4 = GlobalDefine.GENDER_MAN_STRING;
                str5 = "1";
            } else {
                str4 = GlobalDefine.GENDER_WOMAN_STRING;
                str5 = GlobalDefine.REAL_VIDEO_NONE_DATE;
            }
            return String.format("&item_sex=%s&item_kids=%s&order=%s&order_type=%s", new Object[]{str4, str5, str2, str3});
        }
    }

    public static c a(String[] strArr, f fVar) {
        c cVar = new c(strArr, fVar);
        cVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        return cVar;
    }

    /* compiled from: NetworkManager */
    public static class c extends AsyncTask<Void, Void, Integer> {

        /* renamed from: a  reason: collision with root package name */
        private final String f1129a = "CheckWishListTask";

        /* renamed from: b  reason: collision with root package name */
        private final String f1130b = "/item/chkAvailability";
        private final String c = "item_ids";
        private final String d = "not_available_item_ids";
        private final String e = "item_id";
        private final String f = ",";
        private String[] g;
        private String[] h;
        private f i;

        public c(String[] strArr, f fVar) {
            this.g = strArr;
            this.i = fVar;
        }

        /* access modifiers changed from: protected */
        public void onPreExecute() {
            Log.d("CheckWishListTask", "onPreExecute()+");
            if (this.i != null) {
                this.i.a();
            }
        }

        /* access modifiers changed from: protected */
        /* renamed from: a */
        public Integer doInBackground(Void... voidArr) {
            int i2;
            Log.d("CheckWishListTask", "doInBackground()+");
            if (this.g == null || this.g.length <= 0) {
                i2 = 1;
            } else {
                StringBuilder sb = new StringBuilder();
                for (String str : this.g) {
                    if (sb.length() > 0) {
                        sb.append(",");
                    }
                    sb.append(str);
                }
                HashMap hashMap = new HashMap();
                hashMap.put("item_ids", sb.toString());
                i2 = 2;
                try {
                    String a2 = new e().a(h.f1164b.n + "/item/chkAvailability", "POST", hashMap);
                    if (a2 != null) {
                        h.b(a2);
                        JSONArray jSONArray = new JSONObject(a2).getJSONArray("not_available_item_ids");
                        if (jSONArray != null && jSONArray.length() > 0) {
                            this.h = new String[jSONArray.length()];
                            for (int i3 = 0; i3 < this.h.length; i3++) {
                                this.h[i3] = jSONArray.getJSONObject(i3).getString("item_id");
                            }
                        }
                        i2 = -2;
                    } else {
                        i2 = 0;
                    }
                } catch (IllegalArgumentException e2) {
                    e2.printStackTrace();
                } catch (IOException e3) {
                    e3.printStackTrace();
                } catch (JSONException e4) {
                    e4.printStackTrace();
                    i2 = 3;
                }
            }
            return Integer.valueOf(i2);
        }

        /* access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(Integer num) {
            int i2;
            Log.d("CheckWishListTask", "onPostExecute()+");
            String[] strArr = null;
            if (num != null) {
                i2 = num.intValue();
                if (i2 == -2) {
                    strArr = this.h;
                }
            } else {
                i2 = 0;
            }
            if (this.i != null) {
                this.i.a(i2, strArr);
            }
        }

        /* access modifiers changed from: protected */
        public void onCancelled() {
            Log.e("CheckWishListTask", "onCancelled()+");
            if (this.i != null) {
                this.i.a(-1, (Object) null);
            }
        }

        public void a() {
            Log.d("CheckWishListTask", "stopTask()+");
            if (getStatus() != AsyncTask.Status.FINISHED) {
                cancel(true);
            }
        }
    }

    public static g a(int i, f fVar) {
        g gVar = new g(i, fVar);
        gVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        return gVar;
    }

    /* compiled from: NetworkManager */
    public static class g extends AsyncTask<Void, Void, Integer> {

        /* renamed from: a  reason: collision with root package name */
        private final String f1143a = "ProductItemTask";

        /* renamed from: b  reason: collision with root package name */
        private final String f1144b = "%s/item/%s?account_uuid=%s";
        private final String c = "%s/item/%s";
        private final String d = "results";
        private final String e = "id";
        private final String f = "purchase_url";
        private final int g;
        private String h;
        private f i;

        public g(int i2, f fVar) {
            this.g = i2;
            this.i = fVar;
        }

        /* access modifiers changed from: protected */
        public void onPreExecute() {
            Log.d("ProductItemTask", "onPreExecute()+");
            if (this.i != null) {
                this.i.a();
            }
        }

        /* access modifiers changed from: protected */
        /* renamed from: a */
        public Integer doInBackground(Void... voidArr) {
            String str;
            Log.d("ProductItemTask", "doInBackground()+");
            e eVar = new e();
            int i2 = 3;
            try {
                int i3 = 0;
                if (h.f1164b.t != null) {
                    str = String.format("%s/item/%s?account_uuid=%s", new Object[]{h.f1164b.n, String.valueOf(this.g), h.f1164b.t});
                } else {
                    str = String.format("%s/item/%s", new Object[]{h.f1164b.n, String.valueOf(this.g)});
                }
                String a2 = eVar.a(str, "GET", (HashMap<String, String>) null);
                if (a2 != null) {
                    h.b(a2);
                    JSONArray jSONArray = new JSONObject(a2).getJSONArray("results");
                    if (jSONArray != null && jSONArray.length() > 0) {
                        JSONObject jSONObject = jSONArray.getJSONObject(0);
                        if (jSONObject != null && this.g == jSONObject.getInt("id")) {
                            this.h = jSONObject.getString("purchase_url");
                            i3 = -2;
                        }
                        i2 = i3;
                    }
                } else {
                    i2 = 0;
                }
            } catch (IllegalArgumentException e2) {
                e2.printStackTrace();
                i2 = 2;
            } catch (IOException e3) {
                e3.printStackTrace();
                i2 = 2;
            } catch (JSONException e4) {
                e4.printStackTrace();
            }
            return Integer.valueOf(i2);
        }

        /* access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(Integer num) {
            int i2;
            Log.d("ProductItemTask", "onPostExecute()+");
            String str = null;
            if (num != null) {
                i2 = num.intValue();
                if (i2 == -2) {
                    str = this.h;
                }
            } else {
                i2 = 0;
            }
            if (this.i != null) {
                this.i.a(i2, str);
            }
        }

        /* access modifiers changed from: protected */
        public void onCancelled() {
            Log.e("ProductItemTask", "onCancelled()+");
            if (this.i != null) {
                this.i.a(-1, (Object) null);
            }
        }

        public void a() {
            Log.d("ProductItemTask", "stopTask()+");
            if (getStatus() != AsyncTask.Status.FINISHED) {
                cancel(true);
            }
        }
    }

    /* compiled from: NetworkManager */
    public static class a extends AsyncTask<Void, Void, Void> {

        /* renamed from: a  reason: collision with root package name */
        private c f1117a;

        /* renamed from: b  reason: collision with root package name */
        private f f1118b;

        /* renamed from: net.fxgear.fitnshop.e.d$a$a  reason: collision with other inner class name */
        /* compiled from: NetworkManager */
        public static class C0036a {

            /* renamed from: a  reason: collision with root package name */
            public final b[] f1119a;

            /* renamed from: b  reason: collision with root package name */
            private final String f1120b = "datas";
            private final String c = "adv_list";
            private final String d = "item";

            public C0036a(String str) throws JSONException {
                if (str != null) {
                    JSONObject jSONObject = new JSONObject(str);
                    if (jSONObject.has("datas")) {
                        JSONObject jSONObject2 = jSONObject.getJSONObject("datas");
                        if (jSONObject2.has("adv_list")) {
                            JSONObject jSONObject3 = jSONObject2.getJSONObject("adv_list");
                            if (jSONObject3.has("item")) {
                                JSONArray jSONArray = jSONObject3.getJSONArray("item");
                                this.f1119a = new b[jSONArray.length()];
                                for (int i = 0; i < this.f1119a.length; i++) {
                                    this.f1119a[i] = new b(jSONArray.getJSONObject(i));
                                }
                                return;
                            }
                            throw new JSONException("ERROR :: Wrong response data, not found item");
                        }
                        throw new JSONException("ERROR :: Wrong response data, not found datas");
                    }
                    throw new JSONException("ERROR :: Wrong response data, not found datas");
                }
                throw new JSONException("ERROR :: Wrong response data, param is null");
            }
        }

        /* compiled from: NetworkManager */
        public static class b {

            /* renamed from: a  reason: collision with root package name */
            public final String f1121a;

            /* renamed from: b  reason: collision with root package name */
            public final String f1122b;
            public final String c;
            private final String d = "image";
            private final String e = "type";
            private final String f = "data";

            public b(JSONObject jSONObject) throws JSONException {
                if (jSONObject != null) {
                    this.f1121a = jSONObject.getString("image");
                    this.f1122b = jSONObject.getString("type");
                    this.c = jSONObject.getString("data");
                    return;
                }
                throw new JSONException("ERROR :: Wrong response data, param is null");
            }
        }

        /* compiled from: NetworkManager */
        public class c {

            /* renamed from: a  reason: collision with root package name */
            public int f1123a = 0;

            /* renamed from: b  reason: collision with root package name */
            public C0036a f1124b;

            public c() {
            }
        }

        /* access modifiers changed from: protected */
        public void onPreExecute() {
            Log.d("BannerInfoTask", "onPreExecute()+");
            if (this.f1118b != null) {
                this.f1118b.a();
            }
        }

        /* access modifiers changed from: protected */
        /* renamed from: a */
        public Void doInBackground(Void... voidArr) {
            Log.d("BannerInfoTask", "doInBackground()+");
            try {
                String a2 = new e().a(String.format("%s/mobile/adv_list", new Object[]{h.f1164b.n}), "GET", (HashMap<String, String>) null);
                if (a2 != null) {
                    h.b(a2);
                    this.f1117a.f1124b = new C0036a(a2);
                    this.f1117a.f1123a = -2;
                } else {
                    this.f1117a.f1123a = 3;
                }
            } catch (IllegalArgumentException e) {
                this.f1117a.f1123a = 2;
                e.printStackTrace();
            } catch (IOException e2) {
                this.f1117a.f1123a = 2;
                e2.printStackTrace();
            } catch (JSONException e3) {
                this.f1117a.f1123a = 3;
                e3.printStackTrace();
            }
            return null;
        }

        /* access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(Void voidR) {
            Log.d("BannerInfoTask", "onPostExecute()+");
            c cVar = new c();
            cVar.f1123a = this.f1117a.f1123a;
            if (cVar.f1123a == -2) {
                cVar.f1124b = this.f1117a.f1124b;
            }
            this.f1117a = null;
            if (this.f1118b != null) {
                this.f1118b.a(cVar.f1123a, cVar);
            }
        }

        /* access modifiers changed from: protected */
        public void onCancelled() {
            Log.e("BannerInfoTask", "onCancelled()+");
            this.f1117a = null;
            if (this.f1118b != null) {
                this.f1118b.a(-1, (Object) null);
            }
        }

        public static C0036a a() throws IllegalArgumentException, IOException, JSONException {
            String a2 = new e().a(String.format("%s/mobile/adv_list", new Object[]{h.f1164b.n}), "GET", (HashMap<String, String>) null);
            if (a2 != null) {
                h.b(a2);
                return new C0036a(a2);
            }
            throw new JSONException("ERROR :: Wrong response data.");
        }
    }
}
