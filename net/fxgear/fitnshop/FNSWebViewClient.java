package net.fxgear.fitnshop;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import net.fxgear.GlobalDefine;

/* compiled from: FNSWebViewClient */
public class FNSWebViewClient extends WebViewClient {

    /* renamed from: a  reason: collision with root package name */
    private final String f1161a = f.class.getSimpleName();

    /* renamed from: b  reason: collision with root package name */
    private Context f1162b = null;
    private a c = null;

    /* compiled from: FNSWebViewClient */
    public interface a {
        void a(int i, String str, String str2);

        void a(String str);

        void a(boolean z, String str);

        void b(String str);

        void c(String str);

        void d(String str);

        void e(String str);

        void f(String str);
    }

    public f(Context context) {
        this.f1162b = context;
    }

    public void a(a aVar) {
        this.c = aVar;
    }

    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        String str2 = this.f1161a;
        i.b(str2, "shouldOverrideUrlLoading(), url : " + str);
        if (str.startsWith("uniwebview://add_wishlist?data=")) {
            if (this.c != null) {
                this.c.c(str);
            }
            return true;
        } else if (str.startsWith("uniwebview://fitting?data=")) {
            if (this.c != null) {
                this.c.d(str);
            }
            return true;
        } else if (str.startsWith("tel:") || str.startsWith("mailto:") || str.startsWith("smsto:")) {
            if (this.c != null) {
                this.c.e(str);
            }
            return true;
        } else if (!h.d(this.f1162b)) {
            Log.e(this.f1161a, "network error");
            if (this.c != null) {
                this.c.a(false, str);
            }
            return true;
        } else {
            if (this.c != null) {
                this.c.a(true, str);
            }
            return super.shouldOverrideUrlLoading(webView, str);
        }
    }

    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        String str2 = this.f1161a;
        i.b(str2, "[L] onPageStarted : " + str);
        super.onPageStarted(webView, str, bitmap);
        if (this.c != null) {
            this.c.a(str);
        }
    }

    public void onPageFinished(WebView webView, String str) {
        String str2 = this.f1161a;
        i.b(str2, "[L] onPageFinished : " + str);
        super.onPageFinished(webView, str);
        if (this.c != null) {
            this.c.b(str);
        }
    }

    public void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        if (this.c != null) {
            if (!(i == -15 || i == -11)) {
                switch (i) {
                    case -8:
                    case -7:
                    case -6:
                        break;
                    default:
                        switch (i) {
                            case GlobalDefine.RESULT_CODE_CANCEL:
                            case -1:
                                break;
                            default:
                                this.c.a(i, str, str2);
                                return;
                        }
                }
            }
            this.c.f(str2);
        }
    }
}
