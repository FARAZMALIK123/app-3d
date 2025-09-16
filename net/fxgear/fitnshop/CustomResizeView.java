package net.fxgear.fitnshop;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.Log;
import android.view.View;
import android.widget.AbsListView;
import net.fxgear.GlobalDefine;

/* compiled from: CustomResizeView */
public class CustomResizeView extends View {

    /* renamed from: a  reason: collision with root package name */
    private final String f917a = "CustomResizeView";

    /* renamed from: b  reason: collision with root package name */
    private Context f918b;
    private Object c;
    private final float d = 0.6f;
    private int e;
    private int f;
    private int g;
    private int h;
    private float i;
    private float j;
    private float k;
    private String l;
    private Typeface m;
    private int n;
    private int o;
    private int p;
    private int q;
    private boolean r = false;
    private Bitmap s = null;
    private Bitmap t = null;
    private int u;
    private AbsListView.LayoutParams v;
    private AbsListView.LayoutParams w;

    public b(Context context, int i2, int i3, float f2, boolean z) {
        super(context);
        this.f918b = context;
        i2 = i2 < 1 ? 200 : i2;
        i3 = i3 < 1 ? 100 : i3;
        this.i = (float) i3;
        this.j = (float) i2;
        this.v = new AbsListView.LayoutParams(-1, i2);
        this.w = new AbsListView.LayoutParams(-1, i3);
        this.r = z;
        this.k = f2;
        setLayoutParams(this.r ? this.v : this.w);
    }

    public void a(int i2, int i3, int i4, int i5) {
        this.e = i2;
        this.f = i3;
        this.g = i4;
        this.h = i5;
    }

    public void a(String str, Typeface typeface) {
        this.l = str;
        if (typeface == null) {
            this.m = Typeface.create(Typeface.DEFAULT, 1);
        } else {
            this.m = typeface;
        }
        this.n = this.f918b.getResources().getDimensionPixelSize(2131034474);
        this.q = this.f918b.getResources().getColor(2130968695);
        this.p = this.f918b.getResources().getDimensionPixelSize(2131034473);
        this.o = this.f918b.getResources().getDimensionPixelSize(2131034472);
    }

    public void a(int i2) {
        this.u = i2;
    }

    public boolean a() {
        return this.r;
    }

    public void a(String str, Bitmap bitmap) {
        if (str != null && bitmap != null) {
            boolean z = true;
            if (str.equals("key_background_url")) {
                if (this.s != null) {
                    if (this.s.equals(bitmap)) {
                        Log.d("CustomResizeView", "skip - same bitmap.");
                        return;
                    } else if (!this.s.isRecycled()) {
                        this.s.recycle();
                        this.s = null;
                    }
                }
                this.s = bitmap;
            } else if (str.equals("key_logo_url")) {
                if (this.t != null) {
                    if (this.t.equals(bitmap)) {
                        Log.d("CustomResizeView", "skip - same bitmap.");
                        return;
                    } else if (!this.t.isRecycled()) {
                        this.t.recycle();
                        this.t = null;
                    }
                }
                this.t = bitmap;
            } else {
                z = false;
            }
            if (z) {
                invalidate();
            }
        }
    }

    public void a(float f2) {
        float f3 = ((this.j - this.i) * f2) + this.i;
        if (f3 < this.i) {
            f3 = this.i;
        } else if (f3 > this.j) {
            f3 = this.j;
        }
        if (Float.compare(f2, 1.0f) == 0) {
            this.r = true;
        } else {
            this.r = false;
        }
        AbsListView.LayoutParams layoutParams = (AbsListView.LayoutParams) getLayoutParams();
        if (((float) layoutParams.height) != f3) {
            layoutParams.height = (int) f3;
            setLayoutParams(layoutParams);
        }
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        Paint paint = new Paint();
        ColorMatrix colorMatrix = new ColorMatrix();
        float height = 1.0f - ((this.j - ((float) canvas.getHeight())) / (this.j - this.i));
        colorMatrix.setSaturation(height);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        if (this.s != null) {
            Matrix matrix = new Matrix();
            matrix.setTranslate(GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, -(((this.j * this.k) - (this.i / 2.0f)) * (1.0f - height)));
            canvas.drawBitmap(this.s, matrix, paint);
            canvas.drawColor(((int) ((0.6f - (height * 0.6f)) * 255.0f)) << 24);
        } else {
            canvas.drawColor(this.u);
        }
        Paint paint2 = new Paint();
        paint2.setTypeface(this.m);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setTextSize((float) this.n);
        paint2.setColor(this.q);
        Rect rect = new Rect();
        paint2.getTextBounds(this.l, 0, this.l.length(), rect);
        int width = (canvas.getWidth() / 2) - (rect.width() / 2);
        int height2 = canvas.getHeight() - this.o;
        if (Float.compare(height, 1.0f) == 0) {
            canvas.drawText(this.l, (float) width, (float) height2, paint2);
        }
        float height3 = (float) (this.o + rect.height() + this.p);
        if (this.t != null) {
            Matrix matrix2 = new Matrix();
            float height4 = (float) this.t.getHeight();
            float f2 = (this.i - height4) / 2.0f;
            matrix2.setTranslate((float) ((canvas.getWidth() - this.g) / 2), (((float) canvas.getHeight()) - height4) - (f2 + ((height3 - f2) * height)));
            canvas.drawBitmap(this.t, matrix2, paint);
        }
        super.onDraw(canvas);
    }

    public void setCacheTask(Object obj) {
        this.c = obj;
    }

    public Object getCacheTask() {
        return this.c;
    }
}
