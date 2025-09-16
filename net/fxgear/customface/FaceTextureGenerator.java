package net.fxgear.customface;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.opengl.GLES20;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import net.fxgear.GlobalDefine;
import net.fxgear.customface.b;
import net.fxgear.fittingview.data.FittingFaceData;
import net.fxgear.util.FXUtil;

/* compiled from: FaceTextureGenerator */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private static final String f739a = "e";
    private boolean A = false;
    private boolean B = false;
    private b.C0024b C = new b.C0024b();
    private short[] D = new short[0];

    /* renamed from: b  reason: collision with root package name */
    private a f740b;
    private b.C0024b c = new b.C0024b();
    private int[] d = new int[1];
    private int[] e = new int[1];
    private int[] f = new int[1];
    private l g;
    private int h = FXUtil.MAX_CUSTOM_FACE_IMAGE_SIZE;
    private int i = 512;
    private int j = 64;
    private ByteBuffer k = null;
    private float l = GlobalDefine.DEFAULT_AUTO_FILTER_VALUE;
    private Bitmap m;
    private Bitmap n;
    private Bitmap o;
    private Bitmap p;
    private Bitmap q;
    private Bitmap r;
    private j s = null;
    private j t = null;
    private j u = null;
    private j v = null;
    private j w = null;
    private j x = null;
    private j y = null;
    private j z = null;

    public e(a aVar) {
        this.d[0] = -1;
        this.e[0] = -1;
        this.f[0] = -1;
        this.f740b = aVar;
    }

    public void a() {
        this.c.f725a = new float[this.f740b.i().f725a.length];
        this.c.c = new float[this.f740b.i().c.length];
        this.c.d = new short[this.f740b.i().d.length];
        if (this.B) {
            this.C.f725a = new float[this.f740b.i().f725a.length];
            this.C.d = new short[(this.D.length * 3)];
        }
        this.k = ByteBuffer.allocateDirect(this.h * this.h * 4);
        this.g = new l();
        this.m = this.f740b.m();
        this.n = Bitmap.createBitmap(this.h, this.h, Bitmap.Config.ARGB_8888);
        this.r = Bitmap.createBitmap(this.h, this.h, Bitmap.Config.ARGB_8888);
        this.o = Bitmap.createScaledBitmap(this.m, this.i, this.i, true);
        this.q = Bitmap.createScaledBitmap(this.f740b.n(), this.i, this.i, false);
        this.s = k.a(this.f740b.m());
        this.t = k.a(this.f740b.n());
        this.v = k.a(this.f740b.o());
        this.w = k.a(this.f740b.p());
    }

    public void a(float[] fArr) {
        float f2 = d.v[0];
        float f3 = d.v[1];
        int[] k2 = this.f740b.k();
        float[] fArr2 = this.f740b.i().c;
        for (int i2 = 0; i2 < this.f740b.i().c.length / 2; i2++) {
            int i3 = i2 * 2;
            int i4 = i3 + 0;
            int i5 = k2[i2] * 3;
            this.c.c[i4] = fArr[i5 + 0] / f2;
            int i6 = i3 + 1;
            this.c.c[i6] = 1.0f - (fArr[i5 + 1] / f3);
            int i7 = i2 * 3;
            this.c.f725a[i7 + 0] = (fArr2[i4] - 0.5f) * 2.0f;
            this.c.f725a[i7 + 1] = (0.5f - fArr2[i6]) * 2.0f;
            this.c.f725a[i7 + 2] = 0.0f;
        }
        for (int i8 = 0; i8 < this.f740b.i().d.length; i8++) {
            this.c.d[i8] = this.f740b.i().d[i8];
        }
    }

    public void b() {
        float[] fArr = this.f740b.i().c;
        for (int i2 = 0; i2 < this.f740b.i().c.length / 2; i2++) {
            int i3 = i2 * 3;
            int i4 = i2 * 2;
            this.C.f725a[i3 + 0] = (fArr[i4 + 0] - 0.5f) * 2.0f;
            this.C.f725a[i3 + 1] = (0.5f - fArr[i4 + 1]) * 2.0f;
            this.C.f725a[i3 + 2] = 0.0f;
        }
        for (int i5 = 0; i5 < this.D.length; i5++) {
            int i6 = i5 * 3;
            this.C.d[i6 + 0] = this.f740b.i().d[(this.D[i5] * 3) + 0];
            this.C.d[i6 + 1] = this.f740b.i().d[(this.D[i5] * 3) + 1];
            this.C.d[i6 + 2] = this.f740b.i().d[(this.D[i5] * 3) + 2];
        }
        GLES20.glBindFramebuffer(36160, this.d[0]);
        GLES20.glViewport(0, 0, this.h, this.h);
        GLES20.glClearColor(GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, 1.0f);
        GLES20.glClear(16640);
        GLES20.glDisable(2929);
        this.g.c().a(this.C);
        this.g.c().a();
        this.k.position(0);
        GLES20.glReadPixels(0, 0, this.h, this.h, 6408, 5121, this.k);
        this.n.copyPixelsFromBuffer(this.k);
        GLES20.glEnable(2929);
        GLES20.glBindFramebuffer(36160, 0);
    }

    public void a(j jVar) {
        GLES20.glBindFramebuffer(36160, this.d[0]);
        GLES20.glViewport(0, 0, this.h, this.h);
        GLES20.glClearColor(GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, 1.0f);
        GLES20.glClear(16640);
        GLES20.glDisable(2929);
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(770, 771);
        this.g.a().a();
        this.g.a().a(this.s, this.t, 0);
        this.g.a().b();
        this.g.a().a(this.c);
        this.g.a().a(jVar, this.t, 0);
        this.g.a().b();
        GLES20.glDisable(3042);
        this.g.a().a();
        this.g.a().a(this.s, this.t, 1);
        this.g.a().b();
        this.k.position(0);
        GLES20.glReadPixels(0, 0, this.h, this.h, 6408, 5121, this.k);
        this.n.copyPixelsFromBuffer(this.k);
        GLES20.glEnable(2929);
        GLES20.glBindFramebuffer(36160, 0);
    }

    public void a(Bitmap bitmap, Bitmap bitmap2) {
        GLES20.glBindFramebuffer(36160, this.d[0]);
        GLES20.glViewport(0, 0, this.h, this.h);
        GLES20.glClearColor(GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, 1.0f);
        GLES20.glClear(16640);
        GLES20.glDisable(2929);
        this.x = k.a(bitmap);
        this.y = k.a(bitmap2);
        this.u = k.a(this.n);
        this.g.b().a(d.y, this.l);
        this.g.b().a(this.x, this.y, this.u, this.t, this.s, this.v, this.w);
        this.g.b().a();
        this.k.position(0);
        GLES20.glReadPixels(0, 0, this.h, this.h, 6408, 5121, this.k);
        this.n.copyPixelsFromBuffer(this.k);
        GLES20.glEnable(2929);
        GLES20.glBindFramebuffer(36160, 0);
    }

    public void c() {
        int[] iArr = new int[(this.i * this.i)];
        int[] iArr2 = new int[(this.i * this.i)];
        int[] iArr3 = new int[(this.i * this.i)];
        this.p = Bitmap.createScaledBitmap(this.n, this.i, this.i, true);
        this.p.getPixels(iArr, 0, this.i, 0, 0, this.i, this.i);
        this.o.getPixels(iArr2, 0, this.i, 0, 0, this.i, this.i);
        this.q.getPixels(iArr3, 0, this.i, 0, 0, this.i, this.i);
        Bitmap createBitmap = Bitmap.createBitmap(CustomFaceInterface.modPoissonBlendingJNI(iArr, iArr2, iArr3, this.i, this.i), this.i, this.i, Bitmap.Config.ARGB_8888);
        a(iArr, iArr3);
        Log.v("", "#####---  MODIFIED POISSON COMPLETED");
        a(this.p, createBitmap);
        Log.v("", "#####---  RESIZING COMPLETED");
        this.p.recycle();
        this.p = null;
        this.o.recycle();
        this.o = null;
        this.q.recycle();
        this.q = null;
        createBitmap.recycle();
    }

    public void b(j jVar) {
        GLES20.glBindFramebuffer(36160, this.d[0]);
        GLES20.glViewport(0, 0, this.h, this.h);
        GLES20.glClearColor(GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, 1.0f);
        GLES20.glClear(16640);
        GLES20.glDisable(2929);
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(770, 771);
        this.g.a().a();
        this.g.a().a(this.s, this.t, 0);
        this.g.a().b();
        this.g.a().a(this.c);
        this.g.a().a(jVar, this.t, 0);
        this.g.a().b();
        this.k.position(0);
        GLES20.glReadPixels(0, 0, this.h, this.h, 6408, 5121, this.k);
        this.n.copyPixelsFromBuffer(this.k);
        GLES20.glEnable(2929);
        GLES20.glBindFramebuffer(36160, 0);
        if (jVar != null) {
            jVar.a();
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(this.n, this.j, this.j, true);
        GLES20.glBindFramebuffer(36160, this.d[0]);
        GLES20.glViewport(0, 0, this.h, this.h);
        GLES20.glClearColor(GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, 1.0f);
        GLES20.glClear(16640);
        GLES20.glDisable(2929);
        this.x = k.a(createScaledBitmap);
        this.u = k.a(this.n);
        this.g.e().a(this.x, this.u, this.s, this.t, this.w);
        this.g.e().a();
        this.k.position(0);
        GLES20.glReadPixels(0, 0, this.h, this.h, 6408, 5121, this.k);
        this.n.copyPixelsFromBuffer(this.k);
        GLES20.glEnable(2929);
        GLES20.glBindFramebuffer(36160, 0);
        createScaledBitmap.recycle();
        if (this.u != null) {
            this.u.a();
            this.u = null;
        }
        if (this.x != null) {
            this.x.a();
            this.x = null;
        }
        Log.v("", "#####---  SimplePoissonBlending completed.");
    }

    public void a(j jVar, float[] fArr) {
        if (this.B) {
            b();
        }
        a(fArr);
        Log.v("", "#####----   PROJECTION TEX COORD COMPLETED");
        a(jVar);
        Log.v("", "#####--------   FACEOFF TEXTURE GENERATION COMPLETED");
        c();
        Log.v("", "#####------------   POISSON BLENDING COMPLETED");
        this.r = this.n;
        a(this.r, this.f740b.a());
        Log.v("", "#####----------------   BILATERAL FILTERING NOT YET COMPLETED");
    }

    public void b(j jVar, float[] fArr) {
        a(fArr);
        Log.v("", "#####----   PROJECTION TEX COORD COMPLETED");
        b(jVar);
        Log.v("", "#####------------   POISSON BLENDING COMPLETED");
        this.r = this.n;
        a(this.r, this.f740b.a());
    }

    public void a(int[] iArr, int[] iArr2) {
        float[] fArr = new float[iArr.length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            if (((iArr2[i2] & 16711680) >> 16) == 255) {
                fArr[i2] = (((float) ((((iArr[i2] & 16711680) >> 16) + ((iArr[i2] & 65280) >> 8)) + (255 & iArr[i2]))) / 3.0f) / 255.0f;
            } else {
                fArr[i2] = -1.0f;
            }
        }
        int i3 = 0;
        float f2 = 1.0f;
        float f3 = GlobalDefine.DEFAULT_AUTO_FILTER_VALUE;
        while (i3 < 3) {
            float f4 = GlobalDefine.DEFAULT_AUTO_FILTER_VALUE;
            int i4 = 0;
            float f5 = GlobalDefine.DEFAULT_AUTO_FILTER_VALUE;
            for (int i5 = 0; i5 < iArr.length; i5++) {
                if (fArr[i5] >= GlobalDefine.DEFAULT_AUTO_FILTER_VALUE && fArr[i5] < f2 - f3) {
                    f4 += fArr[i5];
                    f5 += fArr[i5] * fArr[i5];
                    i4++;
                }
            }
            float f6 = (float) i4;
            float f7 = f4 / f6;
            i3++;
            float f8 = f7;
            f3 = (float) Math.sqrt((double) ((f5 / f6) - (f7 * f7)));
            f2 = f8;
        }
        this.l = f2;
        Log.v("", "#######  -------------------------  low intensity average = " + this.l);
    }

    public void d() {
        a(this.d, this.e, this.f, this.h);
    }

    public void a(int[] iArr, int[] iArr2, int[] iArr3, int i2) {
        GLES20.glGenFramebuffers(1, iArr, 0);
        GLES20.glGenRenderbuffers(1, iArr2, 0);
        GLES20.glGenTextures(1, iArr3, 0);
        GLES20.glBindTexture(3553, iArr3[0]);
        GLES20.glTexImage2D(3553, 0, 6407, i2, i2, 0, 6407, 5121, (Buffer) null);
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLES20.glBindFramebuffer(36160, iArr[0]);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, iArr3[0], 0);
        if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
            Log.v("", "########  fbo success ");
        }
        GLES20.glBindFramebuffer(36160, 0);
    }

    public void a(Bitmap bitmap, String str) {
        File file = new File(str);
        FileOutputStream fileOutputStream = null;
        try {
            file.createNewFile();
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream2);
            } catch (Exception e2) {
                e = e2;
                fileOutputStream = fileOutputStream2;
                try {
                    e.printStackTrace();
                    fileOutputStream.close();
                } catch (Throwable th) {
                    th = th;
                    try {
                        fileOutputStream.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream2;
                fileOutputStream.close();
                throw th;
            }
            try {
                fileOutputStream2.close();
            } catch (IOException e4) {
                e4.printStackTrace();
            }
        } catch (Exception e5) {
            e = e5;
            e.printStackTrace();
            fileOutputStream.close();
        }
    }

    public void e() {
        if (this.c != null) {
            this.c.f725a = null;
            this.c.f726b = null;
            this.c.c = null;
            this.c.d = null;
            this.c = null;
        }
        if (this.g != null) {
            this.g.f();
            this.g = null;
        }
        if (this.k != null) {
            this.k.clear();
            this.k = null;
        }
        if (this.m != null && !this.m.isRecycled()) {
            this.m.recycle();
            this.m = null;
        }
        if (this.n != null && !this.n.isRecycled()) {
            this.n.recycle();
            this.n = null;
        }
        if (this.r != null && !this.r.isRecycled()) {
            this.r.recycle();
            this.r = null;
        }
        if (this.s != null) {
            this.s.a();
            this.s = null;
        }
        if (this.t != null) {
            this.t.a();
            this.t = null;
        }
        if (this.v != null) {
            this.v.a();
            this.v = null;
        }
        if (this.u != null) {
            this.u.a();
            this.u = null;
        }
        if (this.x != null) {
            this.x.a();
            this.x = null;
        }
        if (this.y != null) {
            this.y.a();
            this.y = null;
        }
        if (this.f[0] != -1) {
            GLES20.glDeleteTextures(1, this.f, 0);
            this.f[0] = -1;
        }
        if (this.e[0] != -1) {
            GLES20.glDeleteRenderbuffers(1, this.e, 0);
            this.e[0] = -1;
        }
        if (this.d[0] != -1) {
            GLES20.glDeleteFramebuffers(1, this.d, 0);
            this.d[0] = -1;
        }
    }

    public void a(FittingFaceData fittingFaceData) {
        if (this.A) {
            Log.e(f739a, "[c] PrepareBilateralFiltering already init!");
        } else if (fittingFaceData == null || fittingFaceData.GetCustomBitmapFilePath() == null) {
            String str = f739a;
            Log.e(str, "[c] ERROR: PrepareBilateralFiltering faceData: " + fittingFaceData);
        } else {
            this.k = ByteBuffer.allocateDirect(this.h * this.h * 4);
            this.g = new l();
            Bitmap decodeFile = BitmapFactory.decodeFile(fittingFaceData.GetCustomBitmapFilePath());
            this.z = k.a(decodeFile);
            if (decodeFile != null && !decodeFile.isRecycled()) {
                decodeFile.recycle();
            }
            Bitmap decodeFile2 = BitmapFactory.decodeFile(fittingFaceData.GetFaceBase_JawMaskPng());
            this.v = k.a(decodeFile2);
            if (decodeFile2 != null && !decodeFile2.isRecycled()) {
                decodeFile2.recycle();
            }
            a(this.d, this.e, this.f, this.h);
            this.A = true;
        }
    }

    public boolean f() {
        return this.A;
    }

    public int a(float f2) {
        if (f2 == GlobalDefine.DEFAULT_AUTO_FILTER_VALUE) {
            int c2 = this.z.c();
            this.z = null;
            return c2;
        }
        GLES20.glBindFramebuffer(36160, this.d[0]);
        GLES20.glViewport(0, 0, this.h, this.h);
        GLES20.glClearColor(GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, 1.0f);
        GLES20.glClear(16640);
        GLES20.glDisable(2929);
        this.g.d().a(f2 * d.C, d.D);
        this.g.d().a(this.z, this.v);
        this.g.d().a();
        GLES20.glEnable(2929);
        GLES20.glBindFramebuffer(36160, 0);
        int i2 = this.f[0];
        this.f[0] = -1;
        return i2;
    }

    public void a(String str) {
        GLES20.glBindFramebuffer(36160, this.d[0]);
        GLES20.glViewport(0, 0, this.h, this.h);
        GLES20.glReadPixels(0, 0, this.h, this.h, 6408, 5121, this.k);
        Bitmap createBitmap = Bitmap.createBitmap(this.h, this.h, Bitmap.Config.ARGB_8888);
        createBitmap.copyPixelsFromBuffer(this.k);
        GLES20.glEnable(2929);
        GLES20.glBindFramebuffer(36160, 0);
        a(createBitmap, str);
        if (createBitmap != null && !createBitmap.isRecycled()) {
            createBitmap.recycle();
        }
    }

    public void g() {
        if (!this.A) {
            Log.e(f739a, "[c] ReleaseBilateralFiltering isn't prepared!");
            return;
        }
        if (this.k != null) {
            this.k.clear();
            this.k = null;
        }
        if (this.g != null) {
            this.g.f();
            this.g = null;
        }
        if (this.z != null) {
            this.z.a();
            this.z = null;
        }
        if (this.v != null) {
            this.v.a();
            this.v = null;
        }
        if (this.f[0] != -1) {
            GLES20.glDeleteTextures(1, this.f, 0);
            this.f[0] = -1;
        }
        if (this.e[0] != -1) {
            GLES20.glDeleteRenderbuffers(1, this.e, 0);
            this.e[0] = -1;
        }
        if (this.d[0] != -1) {
            GLES20.glDeleteFramebuffers(1, this.d, 0);
            this.d[0] = -1;
        }
        this.A = false;
    }
}
