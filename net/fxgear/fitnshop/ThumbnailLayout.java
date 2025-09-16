package net.fxgear.fitnshop;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;

public class ThumbnailLayout extends RelativeLayout {

    /* renamed from: a  reason: collision with root package name */
    private RelativeLayout f850a;

    /* renamed from: b  reason: collision with root package name */
    private ImageView f851b;
    private ImageView c;

    public ThumbnailLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        inflate(context, 2131296299, this);
        c();
    }

    private void c() {
        this.f850a = (RelativeLayout) findViewById(2131165326);
        this.f851b = (ImageView) findViewById(2131165329);
        this.c = (ImageView) findViewById(2131165331);
    }

    public void setPressed(boolean z) {
        if (z) {
            if (this.c.getVisibility() != 0) {
                this.c.setVisibility(0);
            }
        } else if (this.c.getVisibility() != 8) {
            this.c.setVisibility(8);
        }
        super.setPressed(z);
    }

    public ImageView a() {
        return this.f851b;
    }

    public RelativeLayout b() {
        return this.f850a;
    }
}
