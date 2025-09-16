package net.fxgear.fitnshop;

import android.app.Activity;
import android.util.Log;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import net.fxgear.fitnshop.d.g;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ScriptInterface */
public class ScriptInterface {

    /* renamed from: a  reason: collision with root package name */
    private final String f1173a = "id";

    /* renamed from: b  reason: collision with root package name */
    private final String f1174b = "name";
    private final String c = "status";
    private final String d = "loading";
    private final String e = "success";
    private final String f = "fail";
    private Activity g;
    private g.b h;

    public k(Activity activity) {
        Log.i("ScriptInterface", "ScriptInterface");
        this.g = activity;
    }

    public void a(g.b bVar) {
        this.h = bVar;
    }

    @JavascriptInterface
    public void goBrand(String str) {
        Log.d("ScriptInterface", "goBrand()+");
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                int i = jSONObject.getInt("id");
                String string = jSONObject.getString("name");
                if (this.h != null) {
                    this.h.a(i, string);
                } else {
                    Log.e("ScriptInterface", "mHomeFragmentListener is null");
                }
            } catch (JSONException e2) {
                Log.e("ScriptInterface", "ERROR :: JSONException");
                e2.printStackTrace();
            }
        }
    }

    @JavascriptInterface
    public void dispatchDataLoadingStatus(String str) {
        Log.d("ScriptInterface", "dispatchDataLoadingStatus()+");
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                boolean z = false;
                String string = jSONObject.getString("status");
                if (string != null) {
                    if (!string.equals("loading")) {
                        if (string.equals("success")) {
                            z = true;
                        }
                    } else {
                        return;
                    }
                }
                if (this.h != null) {
                    this.h.a(z);
                } else {
                    Log.e("ScriptInterface", "mHomeFragmentListener is null");
                }
            } catch (JSONException e2) {
                Log.e("ScriptInterface", "ERROR :: JSONException");
                e2.printStackTrace();
            }
        }
    }

    @JavascriptInterface
    public void goInfo(String str) {
        if (this.h != null) {
            this.h.a(str);
        }
    }

    public static void a(final WebView webView) {
        webView.post(new Runnable() {
            public void run() {
                webView.loadUrl("javascript:moveScrollTop()");
            }
        });
    }
}
