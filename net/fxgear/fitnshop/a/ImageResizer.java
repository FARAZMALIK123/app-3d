package net.fxgear.fitnshop.a;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.util.Log;
import java.io.FileDescriptor;
import net.fxgear.fitnshop.h;

/* compiled from: ImageResizer */
public class ImageResizer extends h {

    /* renamed from: a  reason: collision with root package name */
    protected int f910a;

    /* renamed from: b  reason: collision with root package name */
    protected int f911b;

    public g(Context context, int i) {
        super(context);
        a(i);
    }

    public void a(int i, int i2) {
        this.f910a = i;
        this.f911b = i2;
    }

    public void a(int i) {
        a(i, i);
    }

    private Bitmap b(int i) {
        if (h.f1164b.a()) {
            Log.d("ImageResizer", "processBitmap - " + i);
        }
        return a(this.d, i, this.f910a, this.f911b, h());
    }

    /* access modifiers changed from: protected */
    public Bitmap a(Object obj) {
        return b(Integer.parseInt(String.valueOf(obj)));
    }

    public static Bitmap a(Resources resources, int i, int i2, int i3, e eVar) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeResource(resources, i, options);
        options.inSampleSize = a(options, i2, i3);
        if (j.c()) {
            a(options, eVar);
        }
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeResource(resources, i, options);
    }

    public static Bitmap a(FileDescriptor fileDescriptor, int i, int i2, e eVar) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFileDescriptor(fileDescriptor, (Rect) null, options);
        options.inSampleSize = a(options, i, i2);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFileDescriptor(fileDescriptor, (Rect) null, options);
    }

    @TargetApi(11)
    private static void a(BitmapFactory.Options options, e eVar) {
        Bitmap a2;
        options.inMutable = true;
        if (eVar != null && (a2 = eVar.a(options)) != null) {
            options.inBitmap = a2;
        }
    }

    public static int a(BitmapFactory.Options options, int i, int i2) {
        int i3 = options.outHeight;
        int i4 = options.outWidth;
        int i5 = 1;
        if (i3 > i2 || i4 > i) {
            int i6 = i3 / 2;
            int i7 = i4 / 2;
            while (i6 / i5 > i2 && i7 / i5 > i) {
                i5 *= 2;
            }
            for (long j = (long) ((i4 * i3) / i5); j > ((long) (i * i2 * 2)); j /= 2) {
                i5 *= 2;
            }
        }
        return i5;
    }
}
