package net.fxgear.fitnshop.c;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.view.ContextThemeWrapper;
import android.view.WindowManager;
import android.widget.ProgressBar;
import android.widget.TextView;
import net.fxgear.GlobalDefine;
import net.fxgear.a.a;

/* compiled from: CircleDialog */
public class CircleDialog extends c {

    /* renamed from: a  reason: collision with root package name */
    private final float f950a = GlobalDefine.DEFAULT_AUTO_FILTER_VALUE;

    /* renamed from: b  reason: collision with root package name */
    private TextView f951b;

    public a(Activity activity, int i) {
        super(activity);
        requestWindowFeature(1);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        if (i == 1) {
            setContentView(a.f.dialog_circle_message);
            this.f951b = (TextView) findViewById(a.e.progress_message);
        } else {
            setContentView(new ProgressBar(new ContextThemeWrapper(activity, 16974126)), new WindowManager.LayoutParams(-2, -2));
        }
        setCanceledOnTouchOutside(false);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.dimAmount = GlobalDefine.DEFAULT_AUTO_FILTER_VALUE;
        getWindow().setAttributes(attributes);
    }
}
