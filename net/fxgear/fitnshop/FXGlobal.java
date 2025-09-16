package net.fxgear.fitnshop;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.graphics.Point;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.StatFs;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.Display;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import java.io.File;
import java.net.NetworkInterface;
import java.util.Collections;
import java.util.Date;
import net.fxgear.GlobalDefine;
import net.fxgear.util.FXUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: FXGlobal */
public class FXGlobal {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f1163a = false;

    /* renamed from: b  reason: collision with root package name */
    public static g f1164b = null;
    public static int c = -1;
    public static String[] d;

    private static int a(int i) {
        return i | 2 | 1;
    }

    public static void b(String str) {
    }

    public static void a() {
        d = new String[]{GlobalDefine.GENDER_WOMAN_STRING, GlobalDefine.GENDER_MAN_STRING, "girl", "boy"};
    }

    public static String a(JSONObject jSONObject) {
        try {
            return jSONObject.getString("uuid");
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String b(JSONObject jSONObject) {
        try {
            return jSONObject.getString("bodysize");
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void a(Context context) {
        Log.d("FXGlobal", "BuildFeaturs()+");
        if (f1164b == null) {
            f1164b = new g(context);
        }
    }

    public static int b(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    @SuppressLint({"NewApi"})
    public static boolean c(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        int width = defaultDisplay.getWidth();
        int height = defaultDisplay.getHeight();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        Log.i("FXGlobal", "[c] CheckScreenRealSize - screen:" + width + "," + height + ", realSize:" + point.x + "," + point.y);
        return height == point.y;
    }

    /* compiled from: FXGlobal */
    public static abstract class a {

        /* renamed from: a  reason: collision with root package name */
        protected boolean f1165a = false;

        /* renamed from: b  reason: collision with root package name */
        protected boolean f1166b = false;
        protected boolean c = false;
        protected boolean d = false;
        protected int e = 99;
        protected boolean f = false;
        protected boolean g = false;
        protected boolean h = false;
        protected boolean i = false;
        protected boolean j = false;
        protected boolean k = false;
        protected boolean l = false;
        public int m = -1;
        public String n;
        public String o;
        public String p;
        public String q;
        public String r;
        public String s;
        public String t;
        public String u;
        public String v;
        public String w;
        public String x;
        public String y;
        public String z;

        public void a(Context context) {
            final Object obj = new Object();
            final WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
            String f2 = h.f(context);
            if (f2 == null) {
                Log.e("FXGlobal", "try connection wifi");
                if (!wifiManager.isWifiEnabled()) {
                    context.registerReceiver(new BroadcastReceiver() {
                        public void onReceive(Context context, Intent intent) {
                            if (intent.getIntExtra("wifi_state", 4) == 3) {
                                Log.d("FXGlobal", "WIFI_STATE_ENABLED");
                                a.this.b(h.f(context));
                                context.unregisterReceiver(this);
                                wifiManager.setWifiEnabled(false);
                                synchronized (obj) {
                                    Log.d("FXGlobal", "syncLock notify");
                                    obj.notifyAll();
                                }
                            }
                        }
                    }, new IntentFilter("android.net.wifi.WIFI_STATE_CHANGED"));
                    wifiManager.setWifiEnabled(true);
                    synchronized (obj) {
                        try {
                            Log.d("FXGlobal", "syncLock start");
                            if (f2 == null) {
                                Log.d("FXGlobal", "syncLock wait");
                                obj.wait(2000);
                            }
                        } catch (InterruptedException e2) {
                            Log.e("FXGlobal", "mSyncLock interrupted.");
                            e2.printStackTrace();
                        }
                        Log.d("FXGlobal", "mSyncLock end");
                    }
                    return;
                }
                return;
            }
            b(f2);
        }

        /* access modifiers changed from: private */
        public void b(String str) {
            String str2 = Build.SERIAL;
            if (str2 != null && str2.equals("unknown")) {
                Log.e("FXGlobal", "deviceSerial is unknown.");
                str2 = null;
            }
            if (str == null && str2 == null) {
                Log.e("Feature", "Generate deviceID fail.");
                return;
            }
            StringBuilder sb = new StringBuilder();
            if (str != null) {
                sb.append(str);
            }
            sb.append("|");
            if (str2 != null) {
                sb.append(str2);
            }
            this.u = sb.toString();
            Log.e("Feature", "Generate deviceID : " + this.u);
        }

        public void a(String str) {
            i.a("FXGlobal", "SetServerID()+, serverID : " + str);
            this.v = str;
        }

        public boolean a() {
            return this.f1165a;
        }

        public boolean b() {
            return this.f1166b;
        }

        public boolean c() {
            return this.d;
        }

        public boolean d() {
            return this.l;
        }

        public boolean e() {
            return this.c;
        }

        public int f() {
            return this.e;
        }

        public boolean g() {
            return this.f;
        }

        public boolean h() {
            return this.h;
        }

        public boolean i() {
            return this.g;
        }

        public boolean j() {
            return this.i;
        }

        public boolean k() {
            return this.j;
        }

        public boolean l() {
            return this.k;
        }
    }

    public static String a(String str) {
        if (str == null) {
            return null;
        }
        return b(1548229919411L) + str;
    }

    private static String b(long j) {
        Object obj;
        Object obj2;
        Object obj3;
        Date date = new Date(j);
        int date2 = date.getDate();
        int hours = date.getHours();
        int minutes = date.getMinutes();
        StringBuilder sb = new StringBuilder();
        sb.append(("" + ((char) (((date.getYear() + 1900) - 2000) + 64))) + ((char) (date.getMonth() + 1 + 64)));
        if (date2 < 10) {
            obj = GlobalDefine.REAL_VIDEO_NONE_DATE + date2;
        } else {
            obj = Integer.valueOf(date2);
        }
        sb.append(obj);
        String sb2 = sb.toString();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(sb2);
        if (hours < 10) {
            obj2 = GlobalDefine.REAL_VIDEO_NONE_DATE + hours;
        } else {
            obj2 = Integer.valueOf(hours);
        }
        sb3.append(obj2);
        String sb4 = sb3.toString();
        StringBuilder sb5 = new StringBuilder();
        sb5.append(sb4);
        if (minutes < 10) {
            obj3 = GlobalDefine.REAL_VIDEO_NONE_DATE + minutes;
        } else {
            obj3 = Integer.valueOf(minutes);
        }
        sb5.append(obj3);
        return sb5.toString();
    }

    public static boolean d(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
    }

    public static float a(Context context, float f) {
        return TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    @SuppressLint({"NewApi"})
    private static long c(String str) {
        long j;
        long j2;
        if (str == null || !new File(str).exists()) {
            return 0;
        }
        StatFs statFs = new StatFs(str);
        if (Build.VERSION.SDK_INT >= 18) {
            j2 = statFs.getBlockSizeLong();
            j = statFs.getAvailableBlocksLong();
        } else {
            j2 = (long) statFs.getBlockSize();
            j = (long) statFs.getAvailableBlocks();
        }
        return j2 * j;
    }

    public static long a(File file) {
        if (file == null) {
            return 0;
        }
        if (file.exists()) {
            return c(file.getAbsolutePath());
        }
        if (file.getParentFile() != null) {
            return a(file.getParentFile());
        }
        return 0;
    }

    public static String a(long j) {
        String str = "KB";
        long j2 = j / 1024;
        if (j2 >= 1024) {
            str = "MB";
            j2 /= 1024;
        }
        return Long.toString(j2) + str;
    }

    public static boolean e(Context context) {
        return ViewConfiguration.get(context).hasPermanentMenuKey();
    }

    public static String f(Context context) {
        try {
            for (T t : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                if (t.getName().equalsIgnoreCase("wlan0")) {
                    byte[] hardwareAddress = t.getHardwareAddress();
                    if (hardwareAddress == null) {
                        return "";
                    }
                    StringBuilder sb = new StringBuilder();
                    int length = hardwareAddress.length;
                    for (int i = 0; i < length; i++) {
                        sb.append(String.format("%02X:", new Object[]{Byte.valueOf(hardwareAddress[i])}));
                    }
                    if (sb.length() > 0) {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    return sb.toString();
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String a(Activity activity) {
        if (activity == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder("sw");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        sb.append(((int) (((float) displayMetrics.widthPixels) / displayMetrics.density)) + "dp");
        sb.append("-");
        sb.append(a(displayMetrics));
        return sb.toString();
    }

    private static String a(DisplayMetrics displayMetrics) {
        if (displayMetrics == null) {
            return FXUtil.DENSITY_XXHDPI;
        }
        if (displayMetrics.densityDpi <= 240 || displayMetrics.densityDpi > 320) {
            return ((displayMetrics.densityDpi <= 320 || displayMetrics.densityDpi > 480) && displayMetrics.densityDpi > 480 && displayMetrics.densityDpi <= 640) ? FXUtil.DENSITY_XXXHDPI : FXUtil.DENSITY_XXHDPI;
        }
        return FXUtil.DENSITY_XHDPI;
    }

    public static String a(Context context, String str, String str2, String str3) {
        String str4;
        String str5;
        if (str == null) {
            return null;
        }
        if (str3 == null) {
            str4 = GlobalDefine.GENDER_WOMAN_STRING;
            str5 = GlobalDefine.AGE_MIDDLE_STRING;
        } else if (str3.equals(GlobalDefine.GENDER_MAN_STRING)) {
            str4 = GlobalDefine.GENDER_MAN_STRING;
            str5 = GlobalDefine.AGE_MIDDLE_STRING;
        } else if (str3.equals("girl")) {
            str4 = GlobalDefine.GENDER_WOMAN_STRING;
            str5 = GlobalDefine.AGE_EARLY_STRING;
        } else if (str3.equals("boy")) {
            str4 = GlobalDefine.GENDER_MAN_STRING;
            str5 = GlobalDefine.AGE_EARLY_STRING;
        } else {
            str4 = GlobalDefine.GENDER_WOMAN_STRING;
            str5 = GlobalDefine.AGE_MIDDLE_STRING;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            jSONObject.put("mode", str);
            jSONObject.put("sex", str4);
            jSONObject.put("age", str5);
            if (!str.equals("fitting")) {
                JSONArray jSONArray2 = new JSONArray();
                jSONArray2.put("");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("category_id", jSONArray2);
                jSONObject2.put("uuid", "");
                jSONObject2.put("sample", "");
                jSONArray.put(jSONObject2);
            } else if (str2 != null) {
                jSONArray = d.a(context).a(str2, true);
            } else {
                Log.e("FXGlobal", "ERROR :: FITTING, param error");
                JSONArray jSONArray3 = new JSONArray();
                jSONArray3.put("");
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("category_id", jSONArray3);
                jSONObject3.put("uuid", "");
                jSONObject3.put("sample", "");
                jSONArray.put(jSONObject3);
            }
            jSONObject.put("fitting", jSONArray);
            jSONObject.put("wishlist", d.a(context).c());
            return jSONObject.toString();
        } catch (JSONException e) {
            Log.e("FXGlobal", "GenerateJsonString() JSONException");
            e.printStackTrace();
            return null;
        }
    }

    public static void a(Context context, TextView textView) {
        if (textView != null) {
            int b2 = d.a(context).b();
            if (b2 <= 0) {
                textView.setVisibility(4);
                return;
            }
            String valueOf = String.valueOf(b2);
            textView.setText(valueOf);
            textView.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            if (valueOf.length() > 1) {
                layoutParams.width = -2;
            } else {
                layoutParams.width = context.getResources().getDimensionPixelSize(2131034125);
            }
            textView.setLayoutParams(layoutParams);
        }
    }

    public static void b(Activity activity) {
        int i;
        if (activity != null) {
            int systemUiVisibility = activity.getWindow().getDecorView().getSystemUiVisibility();
            if (Build.VERSION.SDK_INT < 19) {
                i = a(systemUiVisibility);
            } else {
                i = b(systemUiVisibility);
            }
            activity.getWindow().getDecorView().setSystemUiVisibility(i);
            activity.getWindow().addFlags(128);
        }
    }

    @TargetApi(19)
    private static int b(int i) {
        return a(i) | 4096;
    }
}
