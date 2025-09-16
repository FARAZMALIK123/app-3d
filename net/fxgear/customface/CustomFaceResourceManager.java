package net.fxgear.customface;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.opengl.Matrix;
import java.lang.reflect.Array;
import net.fxgear.GlobalDefine;
import net.fxgear.customface.b;
import net.fxgear.fittingview.data.FittingFaceData;

/* compiled from: CustomFaceResourceManager */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f720a = "a";

    /* renamed from: b  reason: collision with root package name */
    private double[] f721b = {0.0d, 0.0d, 0.0d};
    private final int c = 3;
    private int d = 3;
    private final int e = 5;
    private final int f = 4;
    private float[] g = new float[16];
    private b.C0024b h;
    private int[] i;
    private int[] j;
    private float[][][] k = ((float[][][]) Array.newInstance(float[].class, new int[]{3, 5}));
    private b.a[] l = new b.a[4];
    private Bitmap m;
    private Bitmap n;
    private Bitmap o;
    private Bitmap p;
    private FittingFaceData q;

    public int e() {
        return 21;
    }

    public int f() {
        return 5;
    }

    public int g() {
        return 4;
    }

    public a(Context context, FittingFaceData fittingFaceData) {
        FittingFaceData fittingFaceData2 = fittingFaceData;
        this.q = fittingFaceData2;
        float[] fArr = new float[16];
        float[] fArr2 = new float[16];
        float[] fArr3 = {GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, 155.0f, 150.0f};
        if (fittingFaceData.GetModelGender() == 3 || fittingFaceData.GetModelGender() == 2) {
            fArr3[1] = 93.5f;
        } else {
            fArr3[1] = 155.0f;
        }
        Matrix.perspectiveM(fArr, 0, 10.0f, 1.0f, 0.3f, 1000.0f);
        Matrix.setLookAtM(fArr2, 0, fArr3[0], fArr3[1], fArr3[2], GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, fArr3[1], GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, 1.0f, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE);
        Matrix.multiplyMM(this.g, 0, fArr, 0, fArr2, 0);
        a(fittingFaceData2);
    }

    public void a(FittingFaceData fittingFaceData) {
        b();
        this.f721b[0] = 0.0d;
        this.f721b[1] = 0.0d;
        this.f721b[2] = 0.0d;
        this.h = b.a(fittingFaceData.GetFaceBaseGenderBaseBin());
        this.i = b.b(fittingFaceData.GetFaceBaseGenderBaseBin());
        int length = this.h.e.length / 3;
        this.d = fittingFaceData.GetTotalTypeNum();
        int i2 = 0;
        while (i2 < this.d) {
            int i3 = i2 + 1;
            fittingFaceData.SetFaceType(i3);
            this.k[i2][0] = b.c(fittingFaceData.GetFaceBaseGenderTypePos1());
            this.k[i2][1] = b.c(fittingFaceData.GetFaceBaseGenderTypePos2());
            this.k[i2][2] = b.c(fittingFaceData.GetFaceBaseGenderTypePos3());
            this.k[i2][3] = b.c(fittingFaceData.GetFaceBaseGenderTypePos4());
            this.k[i2][4] = b.c(fittingFaceData.GetFaceBaseGenderTypePos5());
            i2 = i3;
        }
        this.l[0] = b.a(fittingFaceData.GetFaceBaseGenderEyeL(), length);
        this.l[1] = b.a(fittingFaceData.GetFaceBaseGenderEyeR(), length);
        this.l[2] = b.a(fittingFaceData.GetFaceBaseGenderMouth(), length);
        this.l[3] = b.a(fittingFaceData.GetFaceBaseGenderNose(), length);
        if (fittingFaceData.GetModelGender() == 2 || fittingFaceData.GetModelGender() == 3) {
            for (int i4 = 0; i4 < 3; i4++) {
                this.l[0].f723a[i4] = d.l[i4];
            }
            for (int i5 = 0; i5 < 3; i5++) {
                this.l[1].f723a[i5] = d.m[i5];
            }
            for (int i6 = 0; i6 < 3; i6++) {
                this.l[2].f723a[i6] = d.n[i6];
            }
            for (int i7 = 0; i7 < 3; i7++) {
                this.l[3].f723a[i7] = d.o[i7];
            }
            this.j = d.c;
        } else if (fittingFaceData.GetFaceGender() == FittingFaceData.a.MALE) {
            for (int i8 = 0; i8 < 3; i8++) {
                this.l[0].f723a[i8] = d.d[i8];
            }
            for (int i9 = 0; i9 < 3; i9++) {
                this.l[1].f723a[i9] = d.e[i9];
            }
            for (int i10 = 0; i10 < 3; i10++) {
                this.l[2].f723a[i10] = d.f[i10];
            }
            for (int i11 = 0; i11 < 3; i11++) {
                this.l[3].f723a[i11] = d.g[i11];
            }
            this.j = d.f737a;
        } else {
            for (int i12 = 0; i12 < 3; i12++) {
                this.l[0].f723a[i12] = d.h[i12];
            }
            for (int i13 = 0; i13 < 3; i13++) {
                this.l[1].f723a[i13] = d.i[i13];
            }
            for (int i14 = 0; i14 < 3; i14++) {
                this.l[2].f723a[i14] = d.j[i14];
            }
            for (int i15 = 0; i15 < 3; i15++) {
                this.l[3].f723a[i15] = d.k[i15];
            }
            this.j = d.f738b;
        }
        for (int i16 = 0; i16 < this.h.e.length / 3; i16++) {
            float[] fArr = this.h.e;
            int i17 = (i16 * 3) + 0;
            fArr[i17] = fArr[i17] * -1.0f;
        }
        for (int i18 = 0; i18 < this.d; i18++) {
            for (int i19 = 0; i19 < 5; i19++) {
                for (int i20 = 0; i20 < this.h.e.length / 3; i20++) {
                    float[] fArr2 = this.k[i18][i19];
                    int i21 = (i20 * 3) + 0;
                    fArr2[i21] = fArr2[i21] * -1.0f;
                }
            }
        }
        for (int i22 = 0; i22 < length; i22++) {
            double[] dArr = this.f721b;
            double d2 = dArr[0];
            int i23 = i22 * 3;
            double d3 = (double) this.h.e[i23 + 0];
            Double.isNaN(d3);
            dArr[0] = d2 + d3;
            double[] dArr2 = this.f721b;
            double d4 = dArr2[1];
            double d5 = (double) this.h.e[i23 + 1];
            Double.isNaN(d5);
            dArr2[1] = d4 + d5;
            double[] dArr3 = this.f721b;
            double d6 = dArr3[2];
            double d7 = (double) this.h.e[i23 + 2];
            Double.isNaN(d7);
            dArr3[2] = d6 + d7;
        }
        for (int i24 = 0; i24 < 3; i24++) {
            double[] dArr4 = this.f721b;
            double d8 = dArr4[i24];
            double d9 = (double) length;
            Double.isNaN(d9);
            dArr4[i24] = d8 / d9;
        }
        this.p = BitmapFactory.decodeFile(fittingFaceData.GetFaceBase_BaseFaceJpg());
        this.m = BitmapFactory.decodeFile(fittingFaceData.GetFaceBase_FaceMaskPng());
        this.n = BitmapFactory.decodeFile(fittingFaceData.GetFaceBase_JawMaskPng());
        this.o = BitmapFactory.decodeFile(fittingFaceData.GetFaceBase_SharpMaskPng());
    }

    public String a() {
        return this.q.GetCustomFaceTextureTypeFile();
    }

    public void b() {
        if (this.h != null) {
            this.h.f725a = null;
            this.h.f726b = null;
            this.h.c = null;
            this.h.d = null;
            this.h.e = null;
            this.h = null;
        }
        this.i = null;
        this.j = null;
        for (int i2 = 0; i2 < 3; i2++) {
            for (int i3 = 0; i3 < 5; i3++) {
                this.k[i2][i3] = null;
            }
        }
        for (int i4 = 0; i4 < 4; i4++) {
            this.l[i4] = null;
        }
        if (this.p != null && !this.p.isRecycled()) {
            this.p.recycle();
            this.p = null;
        }
        if (this.m != null && !this.m.isRecycled()) {
            this.m.recycle();
            this.m = null;
        }
        if (this.n != null && !this.n.isRecycled()) {
            this.n.recycle();
            this.n = null;
        }
        if (this.o != null && !this.o.isRecycled()) {
            this.o.recycle();
            this.o = null;
        }
    }

    public double[] c() {
        return this.f721b;
    }

    public int d() {
        return this.h.e.length / 3;
    }

    public float[] h() {
        return this.g;
    }

    public b.C0024b i() {
        return this.h;
    }

    public int[] j() {
        return this.j;
    }

    public int[] k() {
        return this.i;
    }

    public float[] l() {
        return this.h.e;
    }

    public float[] a(int i2, int i3) {
        return this.k[i2][i3];
    }

    public b.a a(int i2) {
        return this.l[i2];
    }

    public Bitmap m() {
        return this.p;
    }

    public Bitmap n() {
        return this.m;
    }

    public Bitmap o() {
        return this.n;
    }

    public Bitmap p() {
        return this.o;
    }

    public int q() {
        return this.d;
    }
}
