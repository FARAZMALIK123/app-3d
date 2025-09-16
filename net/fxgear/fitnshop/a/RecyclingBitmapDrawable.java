package net.fxgear.fitnshop.a;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.util.Log;
import net.fxgear.fitnshop.h;

/* compiled from: RecyclingBitmapDrawable */
public class RecyclingBitmapDrawable extends BitmapDrawable {

    /* renamed from: a  reason: collision with root package name */
    private int f915a = 0;

    /* renamed from: b  reason: collision with root package name */
    private int f916b = 0;
    private boolean c;

    public i(Resources resources, Bitmap bitmap) {
        super(resources, bitmap);
    }

    public void a(boolean z) {
        synchronized (this) {
            if (z) {
                try {
                    this.f915a++;
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            } else {
                this.f915a--;
            }
        }
        a();
    }

    private synchronized void a() {
        if (this.f915a <= 0 && this.f916b <= 0 && this.c && b()) {
            if (h.f1164b.a()) {
                Log.d("CountingBitmapDrawable", "No longer being used or cached so recycling. " + toString());
            }
            getBitmap().recycle();
        }
    }

    private synchronized boolean b() {
        Bitmap bitmap;
        bitmap = getBitmap();
        return bitmap != null && !bitmap.isRecycled();
    }
}
