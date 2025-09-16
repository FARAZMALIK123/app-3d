package net.fxgear.b;

import net.fxgear.GlobalDefine;

/* compiled from: Quaternion */
public class q {
    static float[] k = new float[3];

    /* renamed from: a  reason: collision with root package name */
    public double f711a;

    /* renamed from: b  reason: collision with root package name */
    public double f712b;
    public double c;
    public double d;
    public double[] e = new double[3];
    public float[] f = new float[16];
    public double g = 1.0E-9d;
    q h = null;
    q i = null;
    q j = null;

    public q() {
        c();
    }

    public q(float f2, float f3, float f4, float f5) {
        this.f711a = (double) f3;
        this.f712b = (double) f4;
        this.c = (double) f5;
        this.d = (double) f2;
    }

    public q(float f2, float[] fArr) {
        for (int i2 = 0; i2 < 3; i2++) {
            this.e[i2] = (double) fArr[i2];
        }
        double sqrt = Math.sqrt((double) ((fArr[0] * fArr[0]) + (fArr[1] * fArr[1]) + (fArr[2] * fArr[2])));
        if (sqrt > this.g) {
            for (int i3 = 0; i3 < 3; i3++) {
                double[] dArr = this.e;
                double d2 = (double) fArr[i3];
                Double.isNaN(d2);
                dArr[i3] = d2 / sqrt;
            }
            double d3 = (double) f2;
            Double.isNaN(d3);
            double d4 = d3 * 0.5d;
            double sin = Math.sin(d4);
            this.f711a = this.e[0] * sin;
            this.f712b = this.e[1] * sin;
            this.c = this.e[2] * sin;
            this.d = Math.cos(d4);
            return;
        }
        this.f711a = 0.0d;
        this.f712b = 0.0d;
        this.c = 0.0d;
        this.d = 1.0d;
    }

    public void a() {
        this.e = null;
        this.f = null;
        this.h = null;
        this.i = null;
        this.j = null;
    }

    public void b() {
        this.h = new q();
        this.i = new q();
        this.j = new q();
    }

    public void a(float f2, float[] fArr) {
        for (int i2 = 0; i2 < 3; i2++) {
            this.e[i2] = (double) fArr[i2];
        }
        double sqrt = Math.sqrt((double) ((fArr[0] * fArr[0]) + (fArr[1] * fArr[1]) + (fArr[2] * fArr[2])));
        if (sqrt > this.g) {
            for (int i3 = 0; i3 < 3; i3++) {
                double[] dArr = this.e;
                double d2 = (double) fArr[i3];
                Double.isNaN(d2);
                dArr[i3] = d2 / sqrt;
            }
            double d3 = (double) f2;
            Double.isNaN(d3);
            double d4 = d3 * 0.5d;
            double sin = Math.sin(d4);
            this.f711a = this.e[0] * sin;
            this.f712b = this.e[1] * sin;
            this.c = this.e[2] * sin;
            this.d = Math.cos(d4);
            return;
        }
        this.f711a = 0.0d;
        this.f712b = 0.0d;
        this.c = 0.0d;
        this.d = 1.0d;
    }

    public void a(q qVar) {
        this.f711a = qVar.f711a;
        this.f712b = qVar.f712b;
        this.c = qVar.c;
        this.d = qVar.d;
    }

    public void a(float f2, float f3, float f4, float f5) {
        this.f711a = (double) f2;
        this.f712b = (double) f3;
        this.c = (double) f4;
        this.d = (double) f5;
    }

    public void c() {
        this.c = 0.0d;
        this.f712b = 0.0d;
        this.f711a = 0.0d;
        this.d = 1.0d;
    }

    public void b(q qVar) {
        qVar.f711a = -this.f711a;
        qVar.f712b = -this.f712b;
        qVar.c = -this.c;
        qVar.d = this.d;
    }

    public void d() {
        double sqrt = Math.sqrt((this.f711a * this.f711a) + (this.f712b * this.f712b) + (this.c * this.c) + (this.d * this.d));
        if (sqrt > this.g) {
            this.f711a /= sqrt;
            this.f712b /= sqrt;
            this.c /= sqrt;
            this.d /= sqrt;
        }
    }

    public q e() {
        b(this.h);
        this.h.d();
        return this.h;
    }

    public q c(q qVar) {
        q qVar2 = new q();
        qVar2.f711a = (((this.f711a * qVar.d) + (this.f712b * qVar.c)) - (this.c * qVar.f712b)) + (this.d * qVar.f711a);
        qVar2.f712b = ((-this.f711a) * qVar.c) + (this.f712b * qVar.d) + (this.c * qVar.f711a) + (this.d * qVar.f712b);
        qVar2.c = ((this.f711a * qVar.f712b) - (this.f712b * qVar.f711a)) + (this.c * qVar.d) + (this.d * qVar.c);
        qVar2.d = ((((-this.f711a) * qVar.f711a) - (this.f712b * qVar.f712b)) - (this.c * qVar.c)) + (this.d * qVar.d);
        return qVar2;
    }

    public void a(q qVar, q qVar2) {
        qVar2.f711a = (((this.f711a * qVar.d) + (this.f712b * qVar.c)) - (this.c * qVar.f712b)) + (this.d * qVar.f711a);
        qVar2.f712b = ((-this.f711a) * qVar.c) + (this.f712b * qVar.d) + (this.c * qVar.f711a) + (this.d * qVar.f712b);
        qVar2.c = ((this.f711a * qVar.f712b) - (this.f712b * qVar.f711a)) + (this.c * qVar.d) + (this.d * qVar.c);
        qVar2.d = ((((-this.f711a) * qVar.f711a) - (this.f712b * qVar.f712b)) - (this.c * qVar.c)) + (this.d * qVar.d);
    }

    public void a(double d2) {
        this.f711a *= d2;
        this.f712b *= d2;
        this.c *= d2;
        this.d *= d2;
    }

    public void a(float[] fArr) {
        this.d = Math.sqrt(Math.max(0.0d, (double) (fArr[0] + 1.0f + fArr[5] + fArr[10]))) * 0.5d;
        this.f711a = Math.sqrt(Math.max(0.0d, (double) (((fArr[0] + 1.0f) - fArr[5]) - fArr[10]))) * 0.5d;
        this.f712b = Math.sqrt(Math.max(0.0d, (double) (((1.0f - fArr[0]) + fArr[5]) - fArr[10]))) * 0.5d;
        this.c = Math.sqrt(Math.max(0.0d, (double) (((1.0f - fArr[0]) - fArr[5]) + fArr[10]))) * 0.5d;
        this.f711a = Math.copySign(this.f711a, (double) (fArr[6] - fArr[9]));
        this.f712b = Math.copySign(this.f712b, (double) (fArr[8] - fArr[2]));
        this.c = Math.copySign(this.c, (double) (fArr[1] - fArr[4]));
    }

    public float[] f() {
        float f2 = (float) (this.d * this.d);
        float f3 = (float) (this.f711a * this.f711a);
        float f4 = (float) (this.f712b * this.f712b);
        float f5 = (float) (this.c * this.c);
        float f6 = (float) (this.f711a * this.f712b);
        float f7 = (float) (this.c * this.d);
        float f8 = (float) (this.f711a * this.c);
        float f9 = (float) (this.f712b * this.d);
        float f10 = (float) (this.f712b * this.c);
        float f11 = (float) (this.f711a * this.d);
        float f12 = f3 + f4 + f5 + f2;
        float f13 = ((double) Math.abs(f12)) > 0.0d ? 1.0f / f12 : 1.0f;
        this.f[0] = (((f3 - f4) - f5) + f2) * f13;
        this.f[4] = (f6 - f7) * 2.0f * f13;
        this.f[8] = (f8 + f9) * 2.0f * f13;
        this.f[12] = 0.0f;
        this.f[1] = (f6 + f7) * 2.0f * f13;
        float f14 = -f3;
        this.f[5] = (((f14 + f4) - f5) + f2) * f13;
        this.f[9] = (f10 - f11) * 2.0f * f13;
        this.f[13] = 0.0f;
        this.f[2] = (f8 - f9) * 2.0f * f13;
        this.f[6] = (f10 + f11) * 2.0f * f13;
        this.f[10] = ((f14 - f4) + f5 + f2) * f13;
        this.f[14] = 0.0f;
        this.f[3] = 0.0f;
        this.f[7] = 0.0f;
        this.f[11] = 0.0f;
        this.f[15] = 1.0f;
        return this.f;
    }

    public double d(q qVar) {
        return (this.f711a * qVar.f711a) + (this.f712b * qVar.f712b) + (this.c * qVar.c) + (this.d * qVar.d);
    }

    public float[] a(float f2, float f3, float f4) {
        q c2 = c(new q(GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, f2, f3, f4)).c(e());
        return new float[]{(float) c2.f711a, (float) c2.f712b, (float) c2.c};
    }

    public void a(float f2, float f3, float f4, float[] fArr) {
        this.i.a(f2, f3, f4, (float) GlobalDefine.DEFAULT_AUTO_FILTER_VALUE);
        a(this.i, this.j);
        this.j.a(e(), this.i);
        fArr[0] = (float) this.i.f711a;
        fArr[1] = (float) this.i.f712b;
        fArr[2] = (float) this.i.c;
    }

    public void a(q qVar, double d2, q qVar2) {
        double d3;
        q qVar3 = qVar;
        q qVar4 = qVar2;
        double d4 = d(qVar);
        double d5 = 0.0d;
        if (d4 < 0.0d) {
            qVar3.a(-1.0d);
            d4 = -d4;
        }
        double d6 = 1.0d - d2;
        if (1.0d - d4 > 0.1d) {
            double acos = Math.acos(d4);
            if (Math.abs(Math.sin(acos)) > 0.0d) {
                d5 = 1.0d / Math.sin(acos);
            }
            d6 = Math.sin(d6 * acos) * d5;
            d3 = Math.sin(d2 * acos) * d5;
        } else {
            d3 = d2;
        }
        qVar4.f711a = (this.f711a * d6) + (qVar3.f711a * d3);
        qVar4.f712b = (this.f712b * d6) + (qVar3.f712b * d3);
        qVar4.c = (this.c * d6) + (qVar3.c * d3);
        qVar4.d = (d6 * this.d) + (d3 * qVar3.d);
    }

    public static float a(float[] fArr, float[] fArr2) {
        return (fArr[0] * fArr2[0]) + (fArr[1] * fArr2[1]) + (fArr[2] * fArr2[2]);
    }

    public static void a(float[] fArr, float[] fArr2, float[] fArr3) {
        fArr3[0] = (fArr[1] * fArr2[2]) - (fArr[2] * fArr2[1]);
        fArr3[1] = (fArr[2] * fArr2[0]) - (fArr[0] * fArr2[2]);
        fArr3[2] = (fArr[0] * fArr2[1]) - (fArr[1] * fArr2[0]);
    }

    public static void a(float[] fArr, float[] fArr2, q qVar) {
        float sqrt = (float) Math.sqrt((double) (a(fArr, fArr) * a(fArr2, fArr2)));
        float a2 = a(fArr, fArr2) + sqrt;
        if (a2 < sqrt * 1.0E-6f) {
            if (Math.abs(fArr[0]) > Math.abs(fArr[2])) {
                k[0] = -fArr[1];
                k[1] = fArr[0];
                k[2] = 0.0f;
            } else {
                k[0] = 0.0f;
                k[1] = -fArr[2];
                k[2] = fArr[1];
            }
            a2 = GlobalDefine.DEFAULT_AUTO_FILTER_VALUE;
        } else {
            a(fArr, fArr2, k);
        }
        qVar.a(k[0], k[1], k[2], a2);
        qVar.d();
    }
}
