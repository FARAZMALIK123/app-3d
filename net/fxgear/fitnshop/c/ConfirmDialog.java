package net.fxgear.fitnshop.c;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import net.fxgear.a.a;

/* compiled from: ConfirmDialog */
public class ConfirmDialog extends c {

    /* renamed from: a  reason: collision with root package name */
    private final String f952a = "ConfirmDialog";

    /* renamed from: b  reason: collision with root package name */
    private final float f953b = 0.7f;
    private final int c = 2;
    private final int d = 1;
    private RelativeLayout e;
    private LinearLayout f;
    private TextView g;
    private TextView h;
    private Button i;
    private Button j;
    /* access modifiers changed from: private */
    public a k;

    /* compiled from: ConfirmDialog */
    public interface a {
        void a(b bVar);

        void b(b bVar);
    }

    public b(Activity activity, int i2) {
        super(activity);
        requestWindowFeature(1);
        setContentView(a.f.dialog_confirm);
        a(i2);
        Window window = getWindow();
        window.setBackgroundDrawableResource(17170445);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.dimAmount = 0.7f;
        window.setAttributes(attributes);
    }

    private void a(int i2) {
        Log.i("ConfirmDialog", "InitializeDialog()+, buttonType : " + i2);
        this.e = (RelativeLayout) findViewById(a.e.layout_title_container);
        this.f = (LinearLayout) findViewById(a.e.layout_button_container);
        this.g = (TextView) findViewById(a.e.dialog_title_text);
        this.h = (TextView) findViewById(a.e.dialog_message);
        this.e.setVisibility(8);
        if (i2 == 1 || i2 == 2) {
            Context context = getContext();
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1, 1.0f);
            this.f.setVisibility(0);
            this.j = a(context);
            this.j.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    if (b.this.k != null) {
                        b.this.k.a(b.this);
                    }
                }
            });
            this.f.addView(this.j, layoutParams);
            if (i2 == 2) {
                View view = new View(context);
                view.setBackgroundResource(a.b.dialog_divider);
                this.f.addView(view, new LinearLayout.LayoutParams(context.getResources().getDimensionPixelSize(a.c.confirm_dialog_divider_width), -1));
                this.i = a(context);
                this.i.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View view) {
                        if (b.this.k != null) {
                            b.this.k.b(b.this);
                        }
                    }
                });
                this.f.addView(this.i, layoutParams);
            }
        }
    }

    private Button a(Context context) {
        Button button = new Button(context);
        button.setBackgroundResource(a.d.btn_dialog_background);
        button.setTextColor(context.getResources().getColor(a.b.dialog_text_color));
        button.setLines(2);
        button.setEllipsize(TextUtils.TruncateAt.END);
        button.setTextSize(0, (float) context.getResources().getDimensionPixelSize(a.c.confirm_dialog_button_text_size));
        return button;
    }

    public void a(a aVar) {
        Log.i("ConfirmDialog", "SetDialogButtonListener()+");
        this.k = aVar;
    }

    public void a(boolean z) {
        Log.i("ConfirmDialog", "SetTitleVisible()+, visible : " + z);
        if (z) {
            this.e.setVisibility(0);
        } else {
            this.e.setVisibility(8);
        }
    }

    public void a(String str) {
        Log.i("ConfirmDialog", "SetTitleText()+, title : " + str);
        if (str != null) {
            this.e.setVisibility(0);
            this.g.setText(str);
            return;
        }
        this.e.setVisibility(8);
    }

    public void b(String str) {
        Log.i("ConfirmDialog", "SetMessage()+, message : " + str);
        if (str != null) {
            this.h.setText(str);
        }
    }

    public void c(String str) {
        if (this.j != null && str != null) {
            this.j.setText(str);
        }
    }

    public void d(String str) {
        if (this.i != null && str != null) {
            this.i.setText(str);
        }
    }
}
