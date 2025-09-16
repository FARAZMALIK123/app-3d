package net.fxgear.fitnshop.b;

import android.content.Context;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;

/* compiled from: AutoFitTextureView */
public class AutoFitTextureView extends TextureView {

    /* renamed from: a  reason: collision with root package name */
    private int f919a;

    /* renamed from: b  reason: collision with root package name */
    private int f920b;

    public a(Context context) {
        this(context, (AttributeSet) null);
    }

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public a(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f919a = 0;
        this.f920b = 0;
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (this.f919a == 0 || this.f920b == 0) {
            setMeasuredDimension(size, size2);
        } else if (size < (this.f919a * size2) / this.f920b) {
            setMeasuredDimension(size, (this.f920b * size) / this.f919a);
        } else {
            setMeasuredDimension((this.f919a * size2) / this.f920b, size2);
        }
    }
}
