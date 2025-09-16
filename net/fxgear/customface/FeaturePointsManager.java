package net.fxgear.customface;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.Log;
import net.fxgear.GlobalDefine;
import net.fxgear.fittingview.data.FittingFaceData;

/* compiled from: FeaturePointsManager */
public class f {

    /* renamed from: a  reason: collision with root package name */
    private static final String f741a = "f";

    /* renamed from: b  reason: collision with root package name */
    private static float[] f742b = new float[42];
    private static int[] c = new int[42];
    private Bitmap d;

    public static int[] a(FittingFaceData fittingFaceData, int[] iArr) {
        float[] fArr = f742b;
        int i = 0;
        for (int i2 = 0; i2 < 2; i2++) {
            for (int i3 = 0; i3 < 2; i3++) {
                fArr[(i * 2) + i3] = (float) iArr[(d.p[i2] * 2) + i3];
            }
            i++;
        }
        for (int i4 = 0; i4 < 2; i4++) {
            fArr[(i * 2) + i4] = ((float) (iArr[(d.p[2] * 2) + i4] + iArr[(d.p[3] * 2) + i4])) * 0.5f;
        }
        int i5 = i + 1;
        for (int i6 = 0; i6 < 2; i6++) {
            fArr[(i5 * 2) + i6] = ((float) (iArr[(d.p[4] * 2) + i6] + iArr[(d.p[5] * 2) + i6])) * 0.5f;
        }
        int i7 = i5 + 1;
        for (int i8 = 0; i8 < 2; i8++) {
            for (int i9 = 0; i9 < 2; i9++) {
                fArr[(i7 * 2) + i9] = (float) iArr[(d.q[i8] * 2) + i9];
            }
            i7++;
        }
        for (int i10 = 0; i10 < 2; i10++) {
            fArr[(i7 * 2) + i10] = ((float) (iArr[(d.q[2] * 2) + i10] + iArr[(d.q[3] * 2) + i10])) * 0.5f;
        }
        int i11 = i7 + 1;
        for (int i12 = 0; i12 < 2; i12++) {
            fArr[(i11 * 2) + i12] = ((float) (iArr[(d.q[4] * 2) + i12] + iArr[(d.q[5] * 2) + i12])) * 0.5f;
        }
        int i13 = i11 + 1;
        for (int i14 = 0; i14 < d.r.length; i14++) {
            for (int i15 = 0; i15 < 2; i15++) {
                fArr[(i13 * 2) + i15] = (float) iArr[(d.r[i14] * 2) + i15];
            }
            i13++;
        }
        for (int i16 = 0; i16 < d.s.length; i16++) {
            for (int i17 = 0; i17 < 2; i17++) {
                fArr[(i13 * 2) + i17] = (float) iArr[(d.s[i16] * 2) + i17];
            }
            i13++;
        }
        for (int i18 = 0; i18 < d.t.length; i18++) {
            for (int i19 = 0; i19 < 2; i19++) {
                fArr[(i13 * 2) + i19] = (float) iArr[(d.t[i18] * 2) + i19];
            }
            i13++;
        }
        float f = (fittingFaceData.GetModelGender() == 3 || fittingFaceData.GetModelGender() == 2) ? 1.2f : fittingFaceData.GetFaceGender() == FittingFaceData.a.MALE ? 1.1f : 1.0f;
        for (int i20 = 0; i20 < 2; i20++) {
            int i21 = i20 + 16;
            int i22 = i20 + 22;
            fArr[i21] = fArr[i22] + ((fArr[i21] - fArr[i22]) * f);
            int i23 = i20 + 18;
            fArr[i23] = fArr[i22] + ((fArr[i23] - fArr[i22]) * f);
        }
        if (fittingFaceData.GetModelGender() == 3 || fittingFaceData.GetModelGender() == 2) {
            float f2 = fArr[32];
            float f3 = fArr[34];
            float f4 = fArr[36];
            float f5 = fArr[38];
            float f6 = fArr[0];
            float f7 = fArr[10];
            if (f4 > f2 && f5 < f3) {
                if (f4 > f6) {
                    fArr[36] = f6;
                }
                if (f5 < f7) {
                    fArr[38] = f7;
                }
            }
        }
        for (int i24 = 0; i24 < f742b.length; i24++) {
            c[i24] = (int) (fArr[i24] + 0.5f);
        }
        return c;
    }

    public void a(Bitmap bitmap, int[] iArr) {
        if (iArr != null) {
            for (int i = 0; i < iArr.length; i++) {
                f742b[i] = (float) iArr[i];
            }
        }
        if (f742b == null) {
            Log.e(f741a, "[c] ERROR: generateFeaturePositionCropImage sFeaturePosition == null!");
            return;
        }
        float min = Math.min(f742b[32], f742b[36]);
        float min2 = Math.min(f742b[33], f742b[35]);
        float max = Math.max(f742b[34], f742b[38]) - min;
        float f = f742b[41] - min2;
        float f2 = min + (0.5f * max);
        float f3 = min2 + (0.2f * f);
        float max2 = Math.max(max * d.u[0], f * d.u[1]) / 2.0f;
        float f4 = f2 - max2;
        float f5 = f2 + max2;
        float f6 = f3 - max2;
        float f7 = f3 + max2;
        float f8 = f5 - f4;
        float f9 = f7 - f6;
        float max3 = Math.max(f4, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE);
        float min3 = Math.min(f5, (float) bitmap.getWidth());
        float max4 = Math.max(f6, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE);
        float min4 = Math.min(f7, (float) bitmap.getHeight());
        if (this.d != null && !this.d.isRecycled()) {
            this.d.recycle();
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, (int) max3, (int) max4, (int) (min3 - max3), (int) (min4 - max4));
        this.d = Bitmap.createBitmap((int) f8, (int) f9, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(this.d);
        canvas.drawColor(-1);
        canvas.drawBitmap(createBitmap, max3 - f4, max4 - f6, (Paint) null);
        createBitmap.recycle();
        for (int i2 = 0; i2 < 21; i2++) {
            int i3 = i2 * 2;
            int i4 = i3 + 0;
            f742b[i4] = d.v[0] * ((f742b[i4] - ((float) ((int) f4))) / f8);
            int i5 = i3 + 1;
            f742b[i5] = d.v[1] - (d.v[1] * ((f742b[i5] - ((float) ((int) f6))) / f9));
        }
    }

    public void a() {
        if (this.d != null && !this.d.isRecycled()) {
            this.d.recycle();
            this.d = null;
        }
    }

    public static float[] b() {
        return f742b;
    }

    public Bitmap c() {
        return this.d;
    }
}
