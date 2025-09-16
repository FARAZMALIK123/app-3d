package net.fxgear.fitnshop.c;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Dialog;
import android.os.Build;
import android.view.Window;

/* compiled from: FXDialog */
public class FXDialog extends Dialog {

    /* renamed from: a  reason: collision with root package name */
    private int f956a;

    private int a(int i) {
        return i | 2 | 1;
    }

    public c(Activity activity) {
        super(activity);
        this.f956a = activity.getWindow().getDecorView().getSystemUiVisibility();
        if (Build.VERSION.SDK_INT < 19) {
            this.f956a = a(this.f956a);
        } else {
            this.f956a = b(this.f956a);
        }
    }

    @TargetApi(19)
    private int b(int i) {
        return a(i) | 4096;
    }

    private void a(boolean z) {
        Window window = getWindow();
        if (z) {
            window.clearFlags(8);
        } else {
            window.setFlags(8, 8);
        }
    }

    public void show() {
        a(false);
        super.show();
        getWindow().getDecorView().setSystemUiVisibility(this.f956a);
        a(true);
    }
}
