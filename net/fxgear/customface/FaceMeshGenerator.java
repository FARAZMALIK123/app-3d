package net.fxgear.customface;

import android.util.Log;
import java.lang.reflect.Array;
import net.fxgear.GlobalDefine;
import net.fxgear.fittingview.data.FittingFaceData;

/* compiled from: FaceMeshGenerator */
public class c {
    private static final String c = "c";
    private double[] A;
    private float[] B;
    private float[] C;
    private double[] D;
    private double[] E;
    private double[] F;
    private double[] G;
    private double[] H;
    private double[] I;
    private float[] J;
    private float[] K;
    private float[] L;
    private int M;
    private int N;
    private b O;
    private d P;
    private a Q;
    private a R;
    private f S;
    private double[] T = {0.0d, 0.0d, 0.0d};
    private double[] U = new double[3];
    private double[] V = {0.0d, 0.0d, 0.0d, 1.0d};
    private double W;
    private double X;
    private double Y;
    private double Z;

    /* renamed from: a  reason: collision with root package name */
    public double[] f727a;
    private double aa;
    private double ab;
    private double ac;
    private double ad;
    private double ae;
    private double af;
    private double ag;
    private double ah;
    private double ai;
    private double aj;
    private double ak;
    private double al;
    private double am;
    private double an;
    private double ao;
    private double ap;
    private double aq;
    private double ar;
    private double as;
    private double at;
    private double au;
    private double av = 1.0E-9d;
    private double aw;
    private double ax;
    private double ay;

    /* renamed from: b  reason: collision with root package name */
    boolean f728b = true;
    private int d = 5;
    private int e = 10;
    private int f = 10;
    private int[] g = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39};
    private int h = 40;
    private int i = 6;
    private int[] j = {32, 34, 36, 38, 41};
    private int k = 5;
    private int[] l = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31};
    private int m = 32;
    private int n = 20;
    private double[] o = {0.0d, 0.0d, 0.0d};
    private double[] p = {0.0d, 0.0d, 0.0d};
    private double[] q = {0.0d, 0.0d, 0.0d};
    private double[] r;
    private int[] s;
    private int t;
    private int u;
    private int v;
    private int w;
    private float[] x;
    private double[] y;
    private double[] z;

    public c(a aVar, f fVar) {
        a(aVar);
        this.S = fVar;
        this.B = new float[(this.t * 3)];
        this.C = new float[(this.t * 3)];
        this.y = new double[(this.t * 3)];
        this.z = new double[(this.t * 3)];
        this.A = new double[(this.t * 3)];
        this.D = new double[(this.u * 2)];
        this.f727a = new double[this.v];
        this.E = new double[this.w];
        this.F = new double[this.w];
        this.G = new double[this.w];
        this.H = new double[this.w];
        this.I = new double[this.w];
        this.O = new b(this.i, this.h);
        this.P = new d(this, this.v, this.k);
        this.Q = new a(this, this.n, this.m);
        this.J = new float[(this.u * 2)];
        this.K = new float[(this.t * 3)];
        this.L = new float[(this.t * 3)];
    }

    public void a(a aVar) {
        String str = c;
        Log.i(str, "[c] loadResource - vertexNum: " + this.t + ", " + aVar.d());
        this.R = aVar;
        this.r = aVar.c();
        this.t = aVar.d();
        this.u = aVar.e();
        this.v = aVar.f();
        this.w = aVar.g();
        this.x = aVar.l();
        this.s = aVar.j();
    }

    public void a() {
        for (int i2 = 0; i2 < 3; i2++) {
            this.o[i2] = 0.0d;
            this.p[i2] = 0.0d;
            this.q[i2] = 0.0d;
        }
        for (int i3 = 0; i3 < this.v; i3++) {
            this.f727a[i3] = 0.0d;
        }
        for (int i4 = 0; i4 < this.w; i4++) {
            this.E[i4] = 0.0d;
            this.F[i4] = 0.0d;
            this.G[i4] = 0.0d;
            this.H[i4] = 1.0d;
            this.I[i4] = 1.0d;
        }
    }

    public boolean a(FittingFaceData.a aVar, int i2) {
        float[] b2 = f.b();
        if (b2 == null) {
            Log.e(c, "[c] ERROR: createCustomMesh featurePositions == null!");
            return false;
        }
        float f2 = 0.6f;
        if (!(i2 == 3 || i2 == 2 || aVar != FittingFaceData.a.MALE)) {
            f2 = 0.8f;
        }
        d.w = f2;
        d.x = (i2 == 3 || i2 == 2) ? 3.0f : GlobalDefine.DEFAULT_AUTO_FILTER_VALUE;
        a();
        a(b2);
        b(b2);
        c(b2);
        if (d.F == 0) {
            for (int i3 = 0; i3 < this.L.length; i3++) {
                this.L[i3] = (float) this.y[i3];
            }
        }
        if (d.F == 1) {
            for (int i4 = 0; i4 < this.L.length; i4++) {
                this.L[i4] = (float) this.z[i4];
            }
        }
        if (d.F == 2) {
            for (int i5 = 0; i5 < this.L.length; i5++) {
                this.L[i5] = (float) this.A[i5];
            }
        }
        d(this.L);
        return true;
    }

    public float[] a(int i2) {
        float[] fArr = {GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE};
        float[] fArr2 = {GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE};
        for (int i3 = 0; i3 < this.t; i3++) {
            for (int i4 = 0; i4 < 3; i4++) {
                fArr[i4] = this.R.a(0, 0)[(i3 * 3) + i4];
            }
            for (int i5 = 0; i5 < 3; i5++) {
                fArr2[i5] = this.R.a(i2, 0)[(i3 * 3) + i5];
            }
            for (int i6 = 0; i6 < this.v; i6++) {
                for (int i7 = 0; i7 < 3; i7++) {
                    double d2 = (double) fArr[i7];
                    double d3 = this.f727a[i6];
                    int i8 = (i3 * 3) + i7;
                    double d4 = (double) (this.R.a(0, i6)[i8] - this.R.a(0, 0)[i8]);
                    Double.isNaN(d4);
                    Double.isNaN(d2);
                    fArr[i7] = (float) (d2 + (d3 * d4));
                }
            }
            for (int i9 = 0; i9 < this.v; i9++) {
                for (int i10 = 0; i10 < 3; i10++) {
                    double d5 = (double) fArr2[i10];
                    double d6 = this.f727a[i9];
                    int i11 = (i3 * 3) + i10;
                    double d7 = (double) (this.R.a(i2, i9)[i11] - this.R.a(i2, 0)[i11]);
                    Double.isNaN(d7);
                    Double.isNaN(d5);
                    fArr2[i10] = (float) (d5 + (d6 * d7));
                }
            }
            for (int i12 = 0; i12 < 3; i12++) {
                int i13 = (i3 * 3) + i12;
                this.K[i13] = this.L[i13] + (d.w * (fArr2[i12] - fArr[i12]));
            }
        }
        return this.K;
    }

    public float[] b(int i2) {
        for (int i3 = 0; i3 < this.u; i3++) {
            if (i2 == 0) {
                for (int i4 = 0; i4 < 3; i4++) {
                    this.V[i4] = this.y[(this.s[i3] * 3) + i4];
                }
            }
            if (i2 == 1) {
                for (int i5 = 0; i5 < 3; i5++) {
                    this.V[i5] = this.z[(this.s[i3] * 3) + i5];
                }
            }
            if (i2 == 2) {
                for (int i6 = 0; i6 < 3; i6++) {
                    this.V[i6] = this.A[(this.s[i3] * 3) + i6];
                }
            }
            a(this.V);
            for (int i7 = 0; i7 < 2; i7++) {
                this.J[(i3 * 2) + i7] = (float) this.U[i7];
            }
        }
        return this.J;
    }

    public float[] c(int i2) {
        for (int i3 = 0; i3 < this.t; i3++) {
            if (i2 == 0) {
                for (int i4 = 0; i4 < 3; i4++) {
                    this.V[i4] = this.y[(i3 * 3) + i4];
                }
            }
            if (i2 == 1) {
                for (int i5 = 0; i5 < 3; i5++) {
                    this.V[i5] = this.z[(i3 * 3) + i5];
                }
            }
            if (i2 == 2) {
                for (int i6 = 0; i6 < 3; i6++) {
                    this.V[i6] = this.A[(i3 * 3) + i6];
                }
            }
            a(this.V);
            for (int i7 = 0; i7 < 3; i7++) {
                this.K[(i3 * 3) + i7] = (float) this.U[i7];
            }
        }
        return this.K;
    }

    public void a(float[] fArr) {
        this.M = this.i;
        this.N = this.h;
        double[] dArr = new double[this.M];
        double[] dArr2 = new double[this.M];
        double[] dArr3 = new double[this.N];
        double[] dArr4 = new double[this.M];
        double[] dArr5 = new double[this.N];
        dArr[0] = this.o[0];
        dArr[1] = this.o[1];
        dArr[2] = this.o[2];
        dArr[3] = this.p[0];
        dArr[4] = this.p[1];
        dArr[5] = this.p[2];
        for (int i2 = 0; i2 < this.h; i2++) {
            dArr3[i2] = (double) fArr[this.g[i2]];
        }
        int i3 = 0;
        while (i3 < this.d) {
            for (int i4 = 0; i4 < this.M; i4++) {
                double d2 = (double) (i3 + 1);
                Double.isNaN(d2);
                dArr4[i4] = 0.1d / d2;
            }
            for (int i5 = 0; i5 < this.N; i5++) {
                dArr5[i5] = 1.0d;
            }
            int i6 = i3;
            this.O.a(dArr2, dArr, dArr4, dArr3, dArr5);
            for (int i7 = 0; i7 < this.M; i7++) {
                dArr[i7] = dArr2[i7];
            }
            i3 = i6 + 1;
        }
        this.o[0] = dArr[0];
        this.o[1] = dArr[1];
        double[] dArr6 = this.o;
        double d3 = dArr[2];
        double d4 = (double) d.x;
        Double.isNaN(d4);
        dArr6[2] = d3 + d4;
        this.p[0] = dArr[3];
        this.p[1] = dArr[4];
        this.p[2] = dArr[5];
        double[] dArr7 = this.p;
        dArr7[0] = dArr7[0] * 0.0d;
        a(false, this.y, this.x);
    }

    /* access modifiers changed from: private */
    public void a(double[] dArr, double[] dArr2) {
        this.o[0] = dArr[0];
        this.o[1] = dArr[1];
        this.o[2] = dArr[2];
        this.p[0] = dArr[3];
        this.p[1] = dArr[4];
        this.p[2] = dArr[5];
        double[] dArr3 = this.p;
        dArr3[0] = dArr3[0] * 0.0d;
        a(true, this.y, this.x);
        for (int i2 = 0; i2 < this.u; i2++) {
            int i3 = this.s[i2];
            for (int i4 = 0; i4 < 3; i4++) {
                this.V[i4] = this.y[(i3 * 3) + i4];
            }
            a(this.V);
            int i5 = i2 * 2;
            this.D[i5 + 0] = this.U[0];
            this.D[i5 + 1] = this.U[1];
        }
        for (int i6 = 0; i6 < this.h; i6++) {
            dArr2[i6] = this.D[this.g[i6]];
        }
    }

    private void a(boolean z2, double[] dArr, float[] fArr) {
        for (int i2 = 0; i2 < 3; i2++) {
            this.q[i2] = this.r[i2] + this.o[i2];
        }
        int i3 = this.t;
        if (z2) {
            i3 = this.u;
        }
        int i4 = i3;
        for (int i5 = 0; i5 < i4; i5++) {
            int i6 = z2 ? this.s[i5] : i5;
            for (int i7 = 0; i7 < 3; i7++) {
                int i8 = (i6 * 3) + i7;
                double d2 = (double) fArr[i8];
                double d3 = this.o[i7];
                Double.isNaN(d2);
                dArr[i8] = d2 + d3;
            }
            int i9 = i6 * 3;
            int i10 = i9 + 0;
            int i11 = i9 + 1;
            int i12 = i9 + 2;
            a(dArr[i10], dArr[i11], dArr[i12], this.p, false);
            dArr[i10] = this.q[0] + this.aw;
            dArr[i11] = this.q[1] + this.ax;
            dArr[i12] = this.q[2] + this.ay;
        }
    }

    public void b(float[] fArr) {
        this.M = this.v;
        this.N = this.k;
        double[] dArr = new double[this.M];
        double[] dArr2 = new double[this.M];
        double[] dArr3 = new double[this.N];
        double[] dArr4 = new double[this.M];
        double[] dArr5 = new double[this.N];
        for (int i2 = 0; i2 < this.v; i2++) {
            dArr[i2] = this.f727a[i2];
        }
        for (int i3 = 0; i3 < this.k; i3++) {
            dArr3[i3] = (double) fArr[this.j[i3]];
        }
        for (int i4 = 0; i4 < this.e; i4++) {
            for (int i5 = 0; i5 < this.M; i5++) {
                double d2 = (double) (i4 + 1);
                Double.isNaN(d2);
                dArr4[i5] = 1.0d / d2;
            }
            for (int i6 = 0; i6 < this.N; i6++) {
                dArr5[i6] = 100.0d;
            }
            this.P.a(dArr2, dArr, dArr4, dArr3, dArr5);
            for (int i7 = 0; i7 < this.M; i7++) {
                if (dArr2[i7] < 0.0d) {
                    dArr[i7] = 0.0d;
                } else {
                    dArr[i7] = dArr2[i7];
                }
            }
        }
        for (int i8 = 0; i8 < this.v; i8++) {
            this.f727a[i8] = dArr[i8];
            if (this.f727a[i8] > 1.0d) {
                this.f727a[i8] = 1.0d;
            }
            if (this.f727a[i8] < 0.0d) {
                this.f727a[i8] = 0.0d;
            }
        }
        a(false);
    }

    public void c(float[] fArr) {
        this.M = this.n;
        this.N = this.m;
        double[] dArr = new double[this.M];
        double[] dArr2 = new double[this.M];
        double[] dArr3 = new double[this.N];
        double[] dArr4 = new double[this.M];
        double[] dArr5 = new double[this.N];
        dArr[0] = this.E[0];
        dArr[1] = this.F[0];
        dArr[2] = this.H[0];
        dArr[3] = this.I[0];
        dArr[4] = this.G[0];
        dArr[5] = this.E[1];
        dArr[6] = this.F[1];
        dArr[7] = this.H[1];
        dArr[8] = this.I[1];
        dArr[9] = this.G[1];
        dArr[10] = this.E[2];
        dArr[11] = this.F[2];
        dArr[12] = this.H[2];
        dArr[13] = this.I[2];
        dArr[14] = this.G[2];
        dArr[15] = this.E[3];
        dArr[16] = this.F[3];
        dArr[17] = this.H[3];
        dArr[18] = this.I[3];
        dArr[19] = this.G[3];
        c(dArr, dArr3);
        if (fArr[21] - fArr[23] > ((float) (dArr3[21] - dArr3[23]))) {
            this.f728b = true;
        } else {
            this.f728b = false;
        }
        for (int i2 = 0; i2 < this.m; i2++) {
            dArr3[i2] = (double) fArr[this.l[i2]];
        }
        for (int i3 = 0; i3 < this.f; i3++) {
            for (int i4 = 0; i4 < this.M; i4++) {
                double d2 = (double) (i3 + 1);
                Double.isNaN(d2);
                dArr4[i4] = 0.1d / d2;
            }
            for (int i5 = 0; i5 < this.N; i5++) {
                dArr5[i5] = 100.0d;
            }
            this.Q.a(dArr2, dArr, dArr4, dArr3, dArr5);
            for (int i6 = 0; i6 < this.M; i6++) {
                dArr[i6] = dArr2[i6];
            }
        }
        this.E[0] = dArr[0];
        this.F[0] = dArr[1];
        this.H[0] = dArr[2];
        this.I[0] = dArr[3];
        this.G[0] = dArr[4];
        this.E[1] = dArr[5];
        this.F[1] = dArr[6];
        this.H[1] = dArr[7];
        this.I[1] = dArr[8];
        this.G[1] = dArr[9];
        this.E[2] = dArr[10];
        this.F[2] = dArr[11];
        this.H[2] = dArr[12];
        this.I[2] = dArr[13];
        this.G[2] = dArr[14];
        this.E[3] = dArr[15];
        this.F[3] = dArr[16];
        this.H[3] = dArr[17];
        this.I[3] = dArr[18];
        this.G[3] = dArr[19];
        if (this.f728b) {
            this.F[3] = 0.0d;
        } else {
            this.I[3] = 1.0d;
        }
        b(true);
        for (int i2 = 0; i2 < this.u; i2++) {
            for (int i3 = 0; i3 < 3; i3++) {
                this.V[i3] = this.A[(this.s[i2] * 3) + i3];
            }
            a(this.V);
            int i4 = i2 * 2;
            this.D[i4 + 0] = this.U[0];
            this.D[i4 + 1] = this.U[1];
        }
        for (int i5 = 0; i5 < this.l.length; i5++) {
            dArr2[i5] = this.D[this.l[i5]];
        }
    }

    /* access modifiers changed from: private */
    public void b(double[] dArr, double[] dArr2) {
        for (int i2 = 0; i2 < this.v; i2++) {
            this.f727a[i2] = dArr[i2];
            if (this.f727a[i2] > 1.0d) {
                this.f727a[i2] = 1.0d;
            }
            if (this.f727a[i2] < 0.0d) {
                this.f727a[i2] = 0.0d;
            }
        }
        a(true);
        for (int i3 = 0; i3 < this.u; i3++) {
            int i4 = this.s[i3];
            for (int i5 = 0; i5 < 3; i5++) {
                this.V[i5] = this.z[(i4 * 3) + i5];
            }
            a(this.V);
            int i6 = i3 * 2;
            this.D[i6 + 0] = this.U[0];
            this.D[i6 + 1] = this.U[1];
        }
        for (int i7 = 0; i7 < this.j.length; i7++) {
            dArr2[i7] = this.D[this.j[i7]];
        }
    }

    private void a(boolean z2) {
        int i2;
        boolean z3 = z2;
        int i3 = this.t;
        if (z3) {
            i3 = this.s.length;
        }
        int i4 = 0;
        int i5 = 0;
        while (i5 < i3) {
            int i6 = z3 ? this.s[i5] : i5;
            int i7 = 0;
            while (true) {
                i2 = 3;
                if (i7 >= 3) {
                    break;
                }
                this.T[i7] = (double) this.x[(i6 * 3) + i7];
                i7++;
            }
            int i8 = 0;
            while (i8 < this.v) {
                int i9 = 0;
                while (i9 < i2) {
                    double[] dArr = this.T;
                    double d2 = dArr[i9];
                    double d3 = this.f727a[i8];
                    int i10 = (i6 * 3) + i9;
                    int i11 = i9;
                    double d4 = (double) (this.R.a(i4, i8)[i10] - this.x[i10]);
                    Double.isNaN(d4);
                    Double.isNaN(d2);
                    dArr[i11] = d2 + (d3 * d4);
                    i9 = i11 + 1;
                    i4 = 0;
                    i2 = 3;
                }
                i8++;
                i4 = 0;
                i2 = 3;
            }
            for (int i12 = 0; i12 < 3; i12++) {
                this.B[(i6 * 3) + i12] = (float) this.T[i12];
            }
            i5++;
            i4 = 0;
        }
        a(z3, this.z, this.B);
    }

    /* access modifiers changed from: private */
    public void c(double[] dArr, double[] dArr2) {
        this.E[0] = dArr[0];
        this.F[0] = dArr[1];
        this.H[0] = dArr[2];
        this.I[0] = dArr[3];
        this.G[0] = dArr[4];
        this.E[1] = dArr[5];
        this.F[1] = dArr[6];
        this.H[1] = dArr[7];
        this.I[1] = dArr[8];
        this.G[1] = dArr[9];
        this.E[2] = dArr[10];
        this.F[2] = dArr[11];
        this.H[2] = dArr[12];
        this.I[2] = dArr[13];
        this.G[2] = dArr[14];
        this.E[3] = dArr[15];
        this.F[3] = dArr[16];
        this.H[3] = dArr[17];
        this.I[3] = dArr[18];
        this.G[3] = dArr[19];
        if (this.f728b) {
            this.F[3] = 0.0d;
        } else {
            this.I[3] = 1.0d;
        }
        b(true);
        for (int i2 = 0; i2 < this.u; i2++) {
            for (int i3 = 0; i3 < 3; i3++) {
                this.V[i3] = this.A[(this.s[i2] * 3) + i3];
            }
            a(this.V);
            int i4 = i2 * 2;
            this.D[i4 + 0] = this.U[0];
            this.D[i4 + 1] = this.U[1];
        }
        for (int i5 = 0; i5 < this.l.length; i5++) {
            dArr2[i5] = this.D[this.l[i5]];
        }
    }

    private void b(boolean z2) {
        boolean z3 = z2;
        int i2 = this.t;
        if (z3) {
            i2 = this.s.length;
        }
        int i3 = i2;
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = z3 ? this.s[i4] : i4;
            for (int i6 = 0; i6 < 3; i6++) {
                int i7 = (i5 * 3) + i6;
                this.C[i7] = this.B[i7];
            }
        }
        double[] dArr = {0.0d, 0.0d, 0.0d};
        for (int i8 = 0; i8 < this.w; i8++) {
            double[] dArr2 = this.q;
            double d2 = (double) this.R.a(i8).f723a[0];
            double d3 = this.E[i8];
            Double.isNaN(d2);
            dArr2[0] = d2 + d3;
            double[] dArr3 = this.q;
            double d4 = (double) this.R.a(i8).f723a[1];
            double d5 = this.F[i8];
            Double.isNaN(d4);
            dArr3[1] = d4 + d5;
            this.q[2] = (double) this.R.a(i8).f723a[2];
            int i9 = 0;
            while (i9 < i3) {
                int i10 = z3 ? this.s[i9] : i9;
                float f2 = this.R.a(i8).f724b[i10];
                float[] fArr = this.C;
                int i11 = i10 * 3;
                int i12 = i11 + 0;
                double d6 = (double) fArr[i12];
                double d7 = this.E[i8];
                double[] dArr4 = dArr;
                double d8 = (double) f2;
                Double.isNaN(d8);
                Double.isNaN(d6);
                fArr[i12] = (float) (d6 + (d7 * d8));
                float[] fArr2 = this.C;
                int i13 = i11 + 1;
                double d9 = (double) fArr2[i13];
                double d10 = this.F[i8];
                Double.isNaN(d8);
                Double.isNaN(d9);
                fArr2[i13] = (float) (d9 + (d10 * d8));
                float[] fArr3 = this.C;
                int i14 = i11 + 2;
                double d11 = (double) fArr3[i14];
                Double.isNaN(d11);
                fArr3[i14] = (float) (d11 + 0.0d);
                float[] fArr4 = this.C;
                Double.isNaN(d8);
                fArr4[i12] = ((this.C[i12] - ((float) this.q[0])) * ((float) (((this.H[i8] - 1.0d) * d8) + 1.0d))) + ((float) this.q[0]);
                float[] fArr5 = this.C;
                Double.isNaN(d8);
                fArr5[i13] = ((this.C[i13] - ((float) this.q[1])) * ((float) (((this.I[i8] - 1.0d) * d8) + 1.0d))) + ((float) this.q[1]);
                dArr4[0] = 0.0d;
                dArr4[1] = 0.0d;
                double d12 = this.G[i8];
                Double.isNaN(d8);
                dArr4[2] = d8 * d12;
                a((double) this.C[i12], (double) this.C[i13], (double) this.C[i14], dArr4, false);
                this.C[i12] = (float) (this.q[0] + this.aw);
                this.C[i13] = (float) (this.q[1] + this.ax);
                this.C[i14] = (float) (this.q[2] + this.ay);
                i9++;
                dArr = dArr4;
            }
            double[] dArr5 = dArr;
        }
        a(z3, this.A, this.C);
    }

    public void d(float[] fArr) {
        for (int i2 = 0; i2 < 3; i2++) {
            this.q[i2] = this.r[i2] + this.o[i2];
        }
        for (int i3 = 0; i3 < this.t; i3++) {
            int i4 = i3 * 3;
            int i5 = i4 + 0;
            int i6 = i4 + 1;
            int i7 = i4 + 2;
            a((double) fArr[i5], (double) fArr[i6], (double) fArr[i7], this.p, true);
            fArr[i5] = (float) ((this.q[0] + this.aw) - this.o[0]);
            fArr[i6] = (float) ((this.q[1] + this.ax) - this.o[1]);
            fArr[i7] = (float) ((this.q[2] + this.ay) - this.o[2]);
        }
    }

    public void a(double[] dArr) {
        float[] h2 = this.R.h();
        double d2 = (double) h2[0];
        double d3 = dArr[0];
        Double.isNaN(d2);
        double d4 = d2 * d3;
        double d5 = (double) h2[4];
        double d6 = dArr[1];
        Double.isNaN(d5);
        double d7 = d4 + (d5 * d6);
        double d8 = (double) h2[8];
        double d9 = dArr[2];
        Double.isNaN(d8);
        double d10 = d7 + (d8 * d9);
        double d11 = (double) h2[12];
        double d12 = dArr[3];
        Double.isNaN(d11);
        double d13 = d10 + (d11 * d12);
        double d14 = (double) h2[1];
        double d15 = dArr[0];
        Double.isNaN(d14);
        double d16 = d14 * d15;
        double d17 = (double) h2[5];
        double d18 = dArr[1];
        Double.isNaN(d17);
        double d19 = d16 + (d17 * d18);
        double d20 = (double) h2[9];
        double d21 = dArr[2];
        Double.isNaN(d20);
        double d22 = d19 + (d20 * d21);
        double d23 = (double) h2[13];
        double d24 = dArr[3];
        Double.isNaN(d23);
        double d25 = d22 + (d23 * d24);
        double d26 = (double) h2[2];
        double d27 = dArr[0];
        Double.isNaN(d26);
        double d28 = d26 * d27;
        double d29 = (double) h2[6];
        double d30 = dArr[1];
        Double.isNaN(d29);
        double d31 = d28 + (d29 * d30);
        double d32 = (double) h2[10];
        double d33 = dArr[2];
        Double.isNaN(d32);
        double d34 = d31 + (d32 * d33);
        double d35 = (double) h2[14];
        double d36 = dArr[3];
        Double.isNaN(d35);
        double d37 = d34 + (d35 * d36);
        double d38 = (double) h2[3];
        double d39 = dArr[0];
        Double.isNaN(d38);
        double d40 = d38 * d39;
        double d41 = d13;
        double d42 = (double) h2[7];
        double d43 = dArr[1];
        Double.isNaN(d42);
        double d44 = d40 + (d42 * d43);
        double d45 = (double) h2[11];
        double d46 = dArr[2];
        Double.isNaN(d45);
        double d47 = (double) h2[15];
        double d48 = dArr[3];
        Double.isNaN(d47);
        double d49 = d44 + (d45 * d46) + (d47 * d48);
        double d50 = d37 / d49;
        double[] dArr2 = this.U;
        double d51 = (double) d.v[0];
        Double.isNaN(d51);
        dArr2[0] = ((d41 / d49) + 1.0d) * 0.5d * d51;
        double[] dArr3 = this.U;
        double d52 = (double) d.v[1];
        Double.isNaN(d52);
        dArr3[1] = ((d25 / d49) + 1.0d) * 0.5d * d52;
        this.U[2] = d50;
    }

    /* access modifiers changed from: package-private */
    public void a(double d2, double d3, double d4, double[] dArr, boolean z2) {
        this.W = Math.cos(dArr[1] / 2.0d);
        this.X = Math.sin(dArr[1] / 2.0d);
        this.Y = Math.cos(dArr[2] / 2.0d);
        this.Z = Math.sin(dArr[2] / 2.0d);
        this.aa = Math.cos(dArr[0] / 2.0d);
        this.ab = Math.sin(dArr[0] / 2.0d);
        this.ac = this.W * this.Y;
        this.ad = this.X * this.Z;
        this.ae = (this.ac * this.aa) - (this.ad * this.ab);
        this.af = (this.ac * this.ab) + (this.ad * this.aa);
        this.ag = (this.X * this.Y * this.aa) + (this.W * this.Z * this.ab);
        this.ah = ((this.W * this.Z) * this.aa) - ((this.X * this.Y) * this.ab);
        if (z2) {
            this.af *= -1.0d;
            this.ag *= -1.0d;
            this.ah *= -1.0d;
        }
        this.au = Math.sqrt((this.af * this.af) + (this.ag * this.ag) + (this.ah * this.ah) + (this.ae * this.ae));
        if (this.au > this.av) {
            this.am = this.ae / this.au;
            this.an = (-this.af) / this.au;
            this.ao = (-this.ag) / this.au;
            this.ap = (-this.ah) / this.au;
        } else {
            this.am = this.ae;
            this.an = -this.af;
            this.ao = -this.ag;
            this.ap = -this.ah;
        }
        this.ai = 0.0d;
        this.aj = d2 - this.q[0];
        this.ak = d3 - this.q[1];
        this.al = d4 - this.q[2];
        this.ar = (((this.af * this.ai) + (this.ag * this.al)) - (this.ah * this.ak)) + (this.ae * this.aj);
        this.as = ((-this.af) * this.al) + (this.ag * this.ai) + (this.ah * this.aj) + (this.ae * this.ak);
        this.at = ((this.af * this.ak) - (this.ag * this.aj)) + (this.ah * this.ai) + (this.ae * this.al);
        this.aq = ((((-this.af) * this.aj) - (this.ag * this.ak)) - (this.ah * this.al)) + (this.ae * this.ai);
        this.af = (((this.ar * this.am) + (this.as * this.ap)) - (this.at * this.ao)) + (this.aq * this.an);
        this.ag = ((-this.ar) * this.ap) + (this.as * this.am) + (this.at * this.an) + (this.aq * this.ao);
        this.ah = ((this.ar * this.ao) - (this.as * this.an)) + (this.at * this.am) + (this.aq * this.ap);
        this.ae = ((((-this.ar) * this.an) - (this.as * this.ao)) - (this.at * this.ap)) + (this.aq * this.am);
        this.aw = this.af;
        this.ax = this.ag;
        this.ay = this.ah;
    }

    public void b() {
        this.r = null;
        this.s = null;
        this.x = null;
        this.y = null;
        this.z = null;
        this.A = null;
        this.B = null;
        this.C = null;
        this.D = null;
        this.f727a = null;
        this.E = null;
        this.F = null;
        this.G = null;
        this.H = null;
        this.I = null;
        this.J = null;
        this.K = null;
        this.L = null;
        if (this.O != null) {
            this.O.a();
            this.O = null;
        }
        if (this.P != null) {
            this.P.a();
            this.P = null;
        }
        if (this.Q != null) {
            this.Q.a();
            this.Q = null;
        }
    }

    /* compiled from: FaceMeshGenerator */
    public class b {

        /* renamed from: b  reason: collision with root package name */
        private final double f732b = 0.001d;
        private double[] c;
        private double[] d;
        private double[] e;
        private double[] f;
        private double[] g;
        private double[] h;
        private double[] i;
        private C0025c j;
        private C0025c k;
        private C0025c l;
        private C0025c m;
        private C0025c n;
        private C0025c o;
        private C0025c p;
        private C0025c q;
        private C0025c r;
        private C0025c s;
        private int t;
        private int u;

        public b(int i2, int i3) {
            this.t = i2;
            this.u = i3;
            this.j = new C0025c(i2, i2);
            this.k = new C0025c(i3, i3);
            this.l = new C0025c(i2, i3);
            this.m = new C0025c(i3, i2);
            this.c = new double[i2];
            this.d = new double[i3];
            this.e = new double[i3];
            this.f = new double[i2];
            this.g = new double[i2];
            this.h = new double[i3];
            this.i = new double[i3];
            this.n = new C0025c(i2, i3);
            this.o = new C0025c(i3, i2);
            this.p = new C0025c(i3, i3);
            this.q = new C0025c(i3, i3);
            this.r = new C0025c(i3, i3);
            this.s = new C0025c(i2, i3);
        }

        public void a(double[] dArr, double[] dArr2, double[] dArr3, double[] dArr4, double[] dArr5) {
            for (int i2 = 0; i2 < this.t; i2++) {
                this.j.a(i2, i2, dArr3[i2]);
            }
            for (int i3 = 0; i3 < this.u; i3++) {
                this.k.a(i3, i3, dArr5[i3]);
            }
            for (int i4 = 0; i4 < this.t; i4++) {
                this.c[i4] = dArr2[i4];
            }
            for (int i5 = 0; i5 < this.u; i5++) {
                this.d[i5] = dArr4[i5];
            }
            c.this.a(this.c, this.e);
            for (int i6 = 0; i6 < this.t; i6++) {
                for (int i7 = 0; i7 < this.t; i7++) {
                    this.f[i7] = this.c[i7];
                }
                for (int i8 = 0; i8 < this.t; i8++) {
                    this.g[i8] = this.c[i8];
                }
                this.f[i6] = this.c[i6] - 5.0E-4d;
                this.g[i6] = this.c[i6] + 5.0E-4d;
                c.this.a(this.f, this.h);
                c.this.a(this.g, this.i);
                for (int i9 = 0; i9 < this.u; i9++) {
                    this.m.a(i9, i6, (this.i[i9] - this.h[i9]) * 1000.0d);
                }
            }
            c.this.a(this.n, this.m);
            c.this.a(this.o, this.m, this.j);
            c.this.a(this.p, this.o, this.n);
            c.this.b(this.q, this.k, this.p);
            c.this.b(this.r, this.q);
            c.this.a(this.s, this.j, this.n);
            c.this.a(this.l, this.s, this.r);
            for (int i10 = 0; i10 < this.t; i10++) {
                dArr[i10] = this.c[i10];
                for (int i11 = 0; i11 < this.u; i11++) {
                    dArr[i10] = dArr[i10] + (this.l.a(i10, i11) * (this.d[i11] - this.e[i11]));
                }
            }
        }

        public void a() {
            this.j = null;
            this.k = null;
            this.l = null;
            this.m = null;
            this.c = null;
            this.d = null;
            this.e = null;
            this.f = null;
            this.g = null;
            this.h = null;
            this.i = null;
            this.n = null;
            this.o = null;
            this.p = null;
            this.q = null;
            this.r = null;
            this.s = null;
        }
    }

    /* compiled from: FaceMeshGenerator */
    public class d {
        private C0025c A;
        private C0025c B;
        private C0025c C;
        private C0025c D;
        private C0025c E;
        private C0025c F;
        private C0025c G;
        private C0025c H;
        private double[] I;
        private double[] J;
        private double[] K;
        private int L;
        private int M;

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f735a;

        /* renamed from: b  reason: collision with root package name */
        private double f736b = 0.01d;
        private double c = 2.0d;
        private double d = 0.0d;
        private double e;
        private double[] f;
        private C0025c g;
        private double[] h;
        private double[] i;
        private C0025c j;
        private C0025c k;
        private int l;
        private C0025c m;
        private C0025c n;
        private C0025c o;
        private double p;
        private double q;
        private C0025c r;
        private C0025c s;
        private double[] t;
        private C0025c u;
        private C0025c v;
        private C0025c w;
        private C0025c x;
        private C0025c y;
        private C0025c z;

        public d(c cVar, int i2, int i3) {
            c cVar2 = cVar;
            int i4 = i2;
            int i5 = i3;
            this.f735a = cVar2;
            this.L = i4;
            this.M = i5;
            int i6 = i4 * 2;
            this.l = i6 + 1;
            double pow = Math.pow(this.f736b, 2.0d);
            double d2 = (double) i4;
            double d3 = this.d;
            Double.isNaN(d2);
            Double.isNaN(d2);
            this.e = (pow * (d3 + d2)) - d2;
            this.g = new C0025c(i4, i4);
            this.w = new C0025c(i5, i5);
            this.m = new C0025c(i4, this.l);
            this.y = new C0025c(i4, this.l);
            this.z = new C0025c(i4, this.l);
            this.n = new C0025c(i5, this.l);
            this.J = new double[i4];
            this.K = new double[i5];
            int i7 = this.l - 1;
            double d4 = this.e;
            Double.isNaN(d2);
            this.o = new C0025c(1, i7, 0.5d / (d4 + d2));
            this.r = new C0025c(i4, this.l - 1);
            this.s = new C0025c(i5, this.l - 1);
            this.B = new C0025c(i4, i4);
            double d5 = this.e;
            double d6 = this.e;
            Double.isNaN(d2);
            this.p = d5 / (d2 + d6);
            this.q = this.p + (1.0d - Math.pow(this.f736b, 2.0d)) + this.c;
            for (int i8 = 0; i8 < i4; i8++) {
                for (int i9 = 0; i9 < this.l - 1; i9++) {
                    this.r.a(i8, i9, this.o.a(0, i9));
                }
            }
            for (int i10 = 0; i10 < i5; i10++) {
                for (int i11 = 0; i11 < this.l - 1; i11++) {
                    this.s.a(i10, i11, this.o.a(0, i11));
                }
            }
            this.f = new double[i4];
            this.h = new double[i5];
            this.i = new double[i5];
            this.t = new double[i5];
            this.u = new C0025c(i4, i6);
            this.v = new C0025c(i5, i6);
            this.j = new C0025c(i4, i5);
            this.k = new C0025c(i5, i5);
            this.x = new C0025c(i4, i5);
            this.C = new C0025c(i5, i6);
            this.I = new double[i5];
            this.D = new C0025c(i5, i6);
            this.E = new C0025c(i6, i5);
            this.F = new C0025c(i5, i5);
            this.G = new C0025c(i6, i5);
            this.H = new C0025c(i5, i5);
            this.A = new C0025c(i5, i5);
        }

        public void a(double[] dArr, double[] dArr2, double[] dArr3, double[] dArr4, double[] dArr5) {
            for (int i2 = 0; i2 < this.L; i2++) {
                this.g.a(i2, i2, dArr3[i2]);
            }
            for (int i3 = 0; i3 < this.M; i3++) {
                this.w.a(i3, i3, dArr5[i3]);
            }
            int i4 = this.L;
            for (int i5 = 0; i5 < this.L; i5++) {
                C0025c cVar = this.B;
                double d2 = (double) i4;
                double d3 = this.e;
                Double.isNaN(d2);
                cVar.a(i5, i5, Math.sqrt((d2 + d3) * this.g.a(i5, i5)));
            }
            for (int i6 = 0; i6 < this.L; i6++) {
                for (int i7 = 1; i7 < this.L + 1; i7++) {
                    this.y.a(i6, i7, -this.B.a(i6, i7 - 1));
                }
            }
            for (int i8 = 0; i8 < this.L; i8++) {
                for (int i9 = this.L + 1; i9 < (this.L * 2) + 1; i9++) {
                    this.y.a(i8, i9, this.B.a(i8, (i9 - this.L) - 1));
                }
            }
            for (int i10 = 0; i10 < this.L; i10++) {
                this.f[i10] = dArr2[i10];
            }
            for (int i11 = 0; i11 < this.M; i11++) {
                this.h[i11] = dArr4[i11];
            }
            for (int i12 = 0; i12 < this.L; i12++) {
                for (int i13 = 0; i13 < this.l; i13++) {
                    this.z.a(i12, i13, this.f[i12]);
                }
            }
            for (int i14 = 0; i14 < this.L; i14++) {
                for (int i15 = 0; i15 < this.l; i15++) {
                    this.m.a(i14, i15, this.y.a(i14, i15) + this.z.a(i14, i15));
                }
            }
            for (int i16 = 0; i16 < this.l; i16++) {
                for (int i17 = 0; i17 < this.L; i17++) {
                    this.J[i17] = this.m.a(i17, i16);
                }
                this.f735a.b(this.J, this.K);
                for (int i18 = 0; i18 < this.M; i18++) {
                    this.n.a(i18, i16, this.K[i18]);
                }
            }
            for (int i19 = 0; i19 < this.M; i19++) {
                int i20 = 0;
                while (i20 < i4 * 2) {
                    int i21 = i20 + 1;
                    this.C.a(i19, i20, this.s.a(i19, i20) * this.n.a(i19, i21));
                    i20 = i21;
                }
            }
            for (int i22 = 0; i22 < this.M; i22++) {
                this.I[i22] = 0.0d;
                for (int i23 = 0; i23 < i4 * 2; i23++) {
                    double[] dArr6 = this.I;
                    dArr6[i22] = dArr6[i22] + this.C.a(i22, i23);
                }
            }
            for (int i24 = 0; i24 < this.M; i24++) {
                this.i[i24] = (this.p * this.n.a(i24, 0)) + this.I[i24];
            }
            for (int i25 = 0; i25 < this.L; i25++) {
                int i26 = 0;
                while (i26 < this.L * 2) {
                    int i27 = i26 + 1;
                    this.u.a(i25, i26, this.m.a(i25, i27) - this.f[i25]);
                    i26 = i27;
                }
            }
            for (int i28 = 0; i28 < this.M; i28++) {
                this.t[i28] = this.n.a(i28, 0) - this.i[i28];
            }
            for (int i29 = 0; i29 < this.M; i29++) {
                int i30 = 0;
                while (i30 < this.L * 2) {
                    int i31 = i30 + 1;
                    this.v.a(i29, i30, this.n.a(i29, i31) - this.i[i29]);
                    i30 = i31;
                }
            }
            for (int i32 = 0; i32 < this.M; i32++) {
                for (int i33 = 0; i33 < this.L * 2; i33++) {
                    this.D.a(i32, i33, this.s.a(i32, i33) * this.v.a(i32, i33));
                }
            }
            for (int i34 = 0; i34 < this.M; i34++) {
                for (int i35 = 0; i35 < this.L * 2; i35++) {
                    this.E.a(i35, i34, this.D.a(i34, i35));
                }
            }
            this.f735a.a(this.j, this.u, this.E);
            for (int i36 = 0; i36 < this.M; i36++) {
                for (int i37 = 0; i37 < this.M; i37++) {
                    this.F.a(i36, i37, this.t[i37] * this.t[i36]);
                }
            }
            for (int i38 = 0; i38 < this.M; i38++) {
                for (int i39 = 0; i39 < this.L * 2; i39++) {
                    this.G.a(i39, i38, this.v.a(i38, i39));
                }
            }
            this.f735a.a(this.H, this.D, this.G);
            for (int i40 = 0; i40 < this.M; i40++) {
                for (int i41 = 0; i41 < this.M; i41++) {
                    this.k.a(i40, i41, (this.q * this.F.a(i40, i41)) + this.H.a(i40, i41) + this.w.a(i40, i41));
                }
            }
            this.f735a.b(this.A, this.k);
            this.f735a.a(this.x, this.j, this.A);
            for (int i42 = 0; i42 < this.L; i42++) {
                dArr[i42] = this.f[i42];
                for (int i43 = 0; i43 < this.M; i43++) {
                    dArr[i42] = dArr[i42] + (this.x.a(i42, i43) * (this.h[i43] - this.i[i43]));
                }
            }
        }

        public void a() {
            this.g = null;
            this.w = null;
            this.m = null;
            this.y = null;
            this.z = null;
            this.n = null;
            this.J = null;
            this.K = null;
            this.o = null;
            this.r = null;
            this.s = null;
            this.B = null;
            this.f = null;
            this.h = null;
            this.i = null;
            this.t = null;
            this.u = null;
            this.v = null;
            this.j = null;
            this.k = null;
            this.x = null;
            this.C = null;
            this.I = null;
            this.D = null;
            this.E = null;
            this.F = null;
            this.G = null;
            this.H = null;
            this.A = null;
        }
    }

    /* compiled from: FaceMeshGenerator */
    public class a {
        private C0025c A;
        private C0025c B;
        private C0025c C;
        private C0025c D;
        private C0025c E;
        private C0025c F;
        private C0025c G;
        private C0025c H;
        private double[] I;
        private double[] J;
        private double[] K;
        private int L;
        private int M;

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f729a;

        /* renamed from: b  reason: collision with root package name */
        private double f730b = 0.01d;
        private double c = 2.0d;
        private double d = 0.0d;
        private double e;
        private double[] f;
        private C0025c g;
        private double[] h;
        private double[] i;
        private C0025c j;
        private C0025c k;
        private int l;
        private C0025c m;
        private C0025c n;
        private C0025c o;
        private double p;
        private double q;
        private C0025c r;
        private C0025c s;
        private double[] t;
        private C0025c u;
        private C0025c v;
        private C0025c w;
        private C0025c x;
        private C0025c y;
        private C0025c z;

        public a(c cVar, int i2, int i3) {
            c cVar2 = cVar;
            int i4 = i2;
            int i5 = i3;
            this.f729a = cVar2;
            this.L = i4;
            this.M = i5;
            int i6 = i4 * 2;
            this.l = i6 + 1;
            double pow = Math.pow(this.f730b, 2.0d);
            double d2 = (double) i4;
            double d3 = this.d;
            Double.isNaN(d2);
            Double.isNaN(d2);
            this.e = (pow * (d3 + d2)) - d2;
            this.g = new C0025c(i4, i4);
            this.w = new C0025c(i5, i5);
            this.m = new C0025c(i4, this.l);
            this.y = new C0025c(i4, this.l);
            this.z = new C0025c(i4, this.l);
            this.n = new C0025c(i5, this.l);
            this.I = new double[i4];
            this.J = new double[i5];
            int i7 = this.l - 1;
            double d4 = this.e;
            Double.isNaN(d2);
            this.o = new C0025c(1, i7, 0.5d / (d4 + d2));
            this.r = new C0025c(i4, this.l - 1);
            this.s = new C0025c(i5, this.l - 1);
            this.A = new C0025c(i4, i4);
            double d5 = this.e;
            double d6 = this.e;
            Double.isNaN(d2);
            this.p = d5 / (d2 + d6);
            this.q = this.p + (1.0d - Math.pow(this.f730b, 2.0d)) + this.c;
            for (int i8 = 0; i8 < i4; i8++) {
                for (int i9 = 0; i9 < this.l - 1; i9++) {
                    this.r.a(i8, i9, this.o.a(0, i9));
                }
            }
            for (int i10 = 0; i10 < i5; i10++) {
                for (int i11 = 0; i11 < this.l - 1; i11++) {
                    this.s.a(i10, i11, this.o.a(0, i11));
                }
            }
            this.f = new double[i4];
            this.h = new double[i5];
            this.i = new double[i5];
            this.t = new double[i5];
            this.u = new C0025c(i4, i6);
            this.v = new C0025c(i5, i6);
            this.j = new C0025c(i4, i5);
            this.k = new C0025c(i5, i5);
            this.x = new C0025c(i4, i5);
            this.C = new C0025c(i5, i6);
            this.K = new double[i5];
            this.D = new C0025c(i5, i6);
            this.E = new C0025c(i6, i5);
            this.F = new C0025c(i5, i5);
            this.G = new C0025c(i6, i5);
            this.H = new C0025c(i5, i5);
            this.B = new C0025c(i5, i5);
        }

        public void a(double[] dArr, double[] dArr2, double[] dArr3, double[] dArr4, double[] dArr5) {
            for (int i2 = 0; i2 < this.L; i2++) {
                this.g.a(i2, i2, dArr3[i2]);
            }
            for (int i3 = 0; i3 < this.M; i3++) {
                this.w.a(i3, i3, dArr5[i3]);
            }
            int i4 = this.L;
            for (int i5 = 0; i5 < this.L; i5++) {
                C0025c cVar = this.A;
                double d2 = (double) i4;
                double d3 = this.e;
                Double.isNaN(d2);
                cVar.a(i5, i5, Math.sqrt((d2 + d3) * this.g.a(i5, i5)));
            }
            for (int i6 = 0; i6 < this.L; i6++) {
                for (int i7 = 1; i7 < this.L + 1; i7++) {
                    this.y.a(i6, i7, -this.A.a(i6, i7 - 1));
                }
            }
            for (int i8 = 0; i8 < this.L; i8++) {
                for (int i9 = this.L + 1; i9 < (this.L * 2) + 1; i9++) {
                    this.y.a(i8, i9, this.A.a(i8, (i9 - this.L) - 1));
                }
            }
            for (int i10 = 0; i10 < this.L; i10++) {
                this.f[i10] = dArr2[i10];
            }
            for (int i11 = 0; i11 < this.M; i11++) {
                this.h[i11] = dArr4[i11];
            }
            for (int i12 = 0; i12 < this.L; i12++) {
                for (int i13 = 0; i13 < this.l; i13++) {
                    this.z.a(i12, i13, this.f[i12]);
                }
            }
            for (int i14 = 0; i14 < this.L; i14++) {
                for (int i15 = 0; i15 < this.l; i15++) {
                    this.m.a(i14, i15, this.y.a(i14, i15) + this.z.a(i14, i15));
                }
            }
            for (int i16 = 0; i16 < this.l; i16++) {
                for (int i17 = 0; i17 < this.L; i17++) {
                    this.I[i17] = this.m.a(i17, i16);
                }
                this.f729a.c(this.I, this.J);
                for (int i18 = 0; i18 < this.M; i18++) {
                    this.n.a(i18, i16, this.J[i18]);
                }
            }
            for (int i19 = 0; i19 < this.M; i19++) {
                int i20 = 0;
                while (i20 < i4 * 2) {
                    int i21 = i20 + 1;
                    this.C.a(i19, i20, this.s.a(i19, i20) * this.n.a(i19, i21));
                    i20 = i21;
                }
            }
            for (int i22 = 0; i22 < this.M; i22++) {
                this.K[i22] = 0.0d;
                for (int i23 = 0; i23 < i4 * 2; i23++) {
                    double[] dArr6 = this.K;
                    dArr6[i22] = dArr6[i22] + this.C.a(i22, i23);
                }
            }
            for (int i24 = 0; i24 < this.M; i24++) {
                this.i[i24] = (this.p * this.n.a(i24, 0)) + this.K[i24];
            }
            for (int i25 = 0; i25 < this.L; i25++) {
                int i26 = 0;
                while (i26 < this.L * 2) {
                    int i27 = i26 + 1;
                    this.u.a(i25, i26, this.m.a(i25, i27) - this.f[i25]);
                    i26 = i27;
                }
            }
            for (int i28 = 0; i28 < this.M; i28++) {
                this.t[i28] = this.n.a(i28, 0) - this.i[i28];
            }
            for (int i29 = 0; i29 < this.M; i29++) {
                int i30 = 0;
                while (i30 < this.L * 2) {
                    int i31 = i30 + 1;
                    this.v.a(i29, i30, this.n.a(i29, i31) - this.i[i29]);
                    i30 = i31;
                }
            }
            for (int i32 = 0; i32 < this.M; i32++) {
                for (int i33 = 0; i33 < this.L * 2; i33++) {
                    this.D.a(i32, i33, this.s.a(i32, i33) * this.v.a(i32, i33));
                }
            }
            for (int i34 = 0; i34 < this.M; i34++) {
                for (int i35 = 0; i35 < this.L * 2; i35++) {
                    this.E.a(i35, i34, this.D.a(i34, i35));
                }
            }
            this.f729a.a(this.j, this.u, this.E);
            for (int i36 = 0; i36 < this.M; i36++) {
                for (int i37 = 0; i37 < this.M; i37++) {
                    this.F.a(i36, i37, this.t[i37] * this.t[i36]);
                }
            }
            for (int i38 = 0; i38 < this.M; i38++) {
                for (int i39 = 0; i39 < this.L * 2; i39++) {
                    this.G.a(i39, i38, this.v.a(i38, i39));
                }
            }
            this.f729a.a(this.H, this.D, this.G);
            for (int i40 = 0; i40 < this.M; i40++) {
                for (int i41 = 0; i41 < this.M; i41++) {
                    this.k.a(i40, i41, (this.q * this.F.a(i40, i41)) + this.H.a(i40, i41) + this.w.a(i40, i41));
                }
            }
            this.f729a.b(this.B, this.k);
            this.f729a.a(this.x, this.j, this.B);
            for (int i42 = 0; i42 < this.L; i42++) {
                dArr[i42] = this.f[i42];
                for (int i43 = 0; i43 < this.M; i43++) {
                    dArr[i42] = dArr[i42] + (this.x.a(i42, i43) * (this.h[i43] - this.i[i43]));
                }
            }
        }

        public void a() {
            this.g = null;
            this.w = null;
            this.m = null;
            this.y = null;
            this.z = null;
            this.n = null;
            this.I = null;
            this.J = null;
            this.o = null;
            this.r = null;
            this.s = null;
            this.A = null;
            this.f = null;
            this.h = null;
            this.i = null;
            this.t = null;
            this.u = null;
            this.v = null;
            this.j = null;
            this.k = null;
            this.x = null;
            this.C = null;
            this.K = null;
            this.D = null;
            this.E = null;
            this.F = null;
            this.G = null;
            this.H = null;
            this.B = null;
        }
    }

    /* renamed from: net.fxgear.customface.c$c  reason: collision with other inner class name */
    /* compiled from: FaceMeshGenerator */
    public class C0025c {

        /* renamed from: b  reason: collision with root package name */
        private int f734b;
        private int c;
        private double[][] d = ((double[][]) Array.newInstance(double.class, new int[]{this.f734b, this.c}));

        public int a() {
            return this.f734b;
        }

        public int b() {
            return this.c;
        }

        public C0025c(int i, int i2) {
            this.f734b = i;
            this.c = i2;
        }

        public C0025c(int i, int i2, double d2) {
            this.f734b = i;
            this.c = i2;
            for (int i3 = 0; i3 < this.f734b; i3++) {
                for (int i4 = 0; i4 < this.c; i4++) {
                    this.d[i3][i4] = d2;
                }
            }
        }

        public double a(int i, int i2) {
            return this.d[i][i2];
        }

        public void a(int i, int i2, double d2) {
            this.d[i][i2] = d2;
        }
    }

    public void a(C0025c cVar, C0025c cVar2, C0025c cVar3) {
        for (int i2 = 0; i2 < cVar2.a(); i2++) {
            for (int i3 = 0; i3 < cVar3.b(); i3++) {
                double d2 = 0.0d;
                for (int i4 = 0; i4 < cVar2.b(); i4++) {
                    d2 += cVar2.a(i2, i4) * cVar3.a(i4, i3);
                }
                cVar.a(i2, i3, d2);
            }
        }
    }

    public void a(C0025c cVar, C0025c cVar2) {
        for (int i2 = 0; i2 < cVar.a(); i2++) {
            for (int i3 = 0; i3 < cVar.b(); i3++) {
                cVar.a(i2, i3, cVar2.a(i3, i2));
            }
        }
    }

    public void b(C0025c cVar, C0025c cVar2, C0025c cVar3) {
        for (int i2 = 0; i2 < cVar.a(); i2++) {
            for (int i3 = 0; i3 < cVar.b(); i3++) {
                cVar.a(i2, i3, cVar2.a(i2, i3) + cVar3.a(i2, i3));
            }
        }
    }

    public void b(C0025c cVar, C0025c cVar2) {
        int a2 = cVar2.a();
        int b2 = cVar2.b();
        int i2 = b2 * 2;
        double[][] dArr = (double[][]) Array.newInstance(double.class, new int[]{a2, i2});
        double[] dArr2 = new double[i2];
        int i3 = 0;
        while (i3 < a2) {
            for (int i4 = 0; i4 < b2; i4++) {
                dArr[i3][i4] = cVar2.a(i3, i4);
            }
            C0025c cVar3 = cVar2;
            int i5 = 0;
            while (i5 < b2) {
                dArr[i3][b2 + i5] = i3 == i5 ? 1.0d : 0.0d;
                i5++;
            }
            i3++;
        }
        int i6 = 0;
        while (i6 < a2) {
            int i7 = i6;
            while (i7 < a2) {
                int i8 = i7 + 1;
                for (int i9 = i8; i9 < a2; i9++) {
                    if (Math.abs(dArr[i7][i6]) < Math.abs(dArr[i9][i6]) && i7 != i9) {
                        for (int i10 = 0; i10 < i2; i10++) {
                            double d2 = dArr[i7][i10];
                            dArr[i7][i10] = dArr[i9][i10];
                            dArr[i9][i10] = d2;
                        }
                    }
                }
                i7 = i8;
            }
            if (dArr[i6][i6] <= -1.0E-10d || dArr[i6][i6] >= 1.0E-10d) {
                for (int i11 = 0; i11 < a2; i11++) {
                    if (i6 != i11) {
                        for (int i12 = 0; i12 < i2; i12++) {
                            dArr2[i12] = dArr[i11][i12] - ((dArr[i11][i6] / dArr[i6][i6]) * dArr[i6][i12]);
                        }
                        for (int i13 = 0; i13 < i2; i13++) {
                            dArr[i11][i13] = dArr2[i13];
                        }
                    }
                }
                i6++;
            } else {
                return;
            }
        }
        for (int i14 = 0; i14 < a2; i14++) {
            for (int i15 = 0; i15 < i2; i15++) {
                dArr2[i15] = dArr[i14][i15] * (1.0d / dArr[i14][i14]);
            }
            for (int i16 = 0; i16 < i2; i16++) {
                dArr[i14][i16] = dArr2[i16];
            }
        }
        for (int i17 = 0; i17 < a2; i17++) {
            for (int i18 = 0; i18 < b2; i18++) {
                cVar.a(i17, i18, dArr[i17][b2 + i18]);
            }
            C0025c cVar4 = cVar;
        }
    }
}
