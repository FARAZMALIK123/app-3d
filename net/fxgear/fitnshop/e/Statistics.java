package net.fxgear.fitnshop.e;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.WindowManager;
import java.io.IOException;
import java.util.HashMap;
import net.fxgear.fitnshop.h;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Statistics */
public class Statistics {

    /* renamed from: a  reason: collision with root package name */
    private static final String f1152a = "f";

    public static void a(String str, String str2) {
        if (h.f1164b.v != null) {
            final long a2 = a();
            final String str3 = h.f1164b.v;
            final String str4 = str;
            final String str5 = str2;
            new Thread(new Runnable() {
                public void run() {
                    f.b(str4, str5, str3, a2);
                }
            }).start();
        }
    }

    public static void a(final Context context, final String str) {
        if (context != null) {
            final long a2 = a();
            new Thread(new Runnable() {
                public void run() {
                    f.b(context, str, a2);
                }
            }).start();
            return;
        }
        Log.e(f1152a, "SendAsyncDeviceData(), ERROR :: context is null.");
    }

    private static long a() {
        return System.currentTimeMillis() / 1000;
    }

    /* access modifiers changed from: private */
    public static void b(String str, String str2, String str3, long j) {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put("data", c(str, str2, str3, j));
            e eVar = new e();
            eVar.a(h.f1164b.o + "log/setLogData", "POST", hashMap);
        } catch (JSONException e) {
            e.printStackTrace();
        } catch (IllegalArgumentException e2) {
            e2.printStackTrace();
        } catch (IOException e3) {
            e3.printStackTrace();
        }
    }

    private static String c(String str, String str2, String str3, long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("key", str);
        jSONObject2.put("value", str2);
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(jSONObject2);
        jSONObject.put("log", jSONArray);
        jSONObject.put("version", 1);
        jSONObject.put("sid", str3);
        jSONObject.put("unixtime", j);
        return jSONObject.toString();
    }

    /* access modifiers changed from: private */
    public static void b(Context context, String str, long j) {
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            HashMap hashMap = new HashMap();
            hashMap.put("data", a(context, str, j, displayMetrics.widthPixels, displayMetrics.heightPixels));
            e eVar = new e();
            String a2 = eVar.a(h.f1164b.o + "log/setDeviceData", "POST", hashMap);
            if (a2 != null) {
                JSONObject jSONObject = new JSONObject(a2);
                if (jSONObject.has("sid")) {
                    h.f1164b.a(jSONObject.getString("sid"));
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
        } catch (IllegalArgumentException e3) {
            e3.printStackTrace();
        } catch (IOException e4) {
            e4.printStackTrace();
        }
    }

    private static String a(Context context, String str, long j, int i, int i2) throws JSONException, PackageManager.NameNotFoundException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("os", "android");
        jSONObject.put("os_version", Build.VERSION.RELEASE);
        jSONObject.put("service", "app");
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        jSONObject.put("package", packageInfo.packageName);
        jSONObject.put("package_version", packageInfo.versionName);
        if (str == null) {
            str = "";
        }
        jSONObject.put("device_uuid", str);
        String str2 = Build.MODEL;
        if (str2 == null) {
            str2 = "";
        }
        jSONObject.put("device_model", str2);
        String a2 = a(context);
        if (a2 == null) {
            a2 = "";
        }
        jSONObject.put("net_provider", a2);
        jSONObject.put("unixtime", j);
        jSONObject.put("screen_width", i);
        jSONObject.put("screen_height", i2);
        return jSONObject.toString();
    }

    private static String a(Context context) {
        return ((TelephonyManager) context.getSystemService("phone")).getNetworkOperatorName();
    }
}
