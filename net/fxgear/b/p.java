package net.fxgear.b;

import android.util.Log;
import java.util.ArrayList;
import javax.microedition.khronos.opengles.GL10;
import net.fxgear.GlobalDefine;

/* compiled from: FXSkeleton */
public class p {
    private String A;
    private int B;
    private long C;
    private boolean D;
    private float[] E;
    private p F;
    private ArrayList<String> G;
    private int H;
    private boolean I;
    private boolean J;

    /* renamed from: a  reason: collision with root package name */
    public e f707a;

    /* renamed from: b  reason: collision with root package name */
    public int f708b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float[] h;
    public float[] i;
    public float[] j;
    private a k;
    private ArrayList<i> l;
    private ArrayList<i> m;
    private int n;
    private int o;
    private float[] p;
    private int q;
    private float[] r;
    private float[] s;
    private float[] t;
    private float[] u;
    private float[] v;
    private float[] w;
    private int x;
    private String y;
    private String z;

    /* compiled from: FXSkeleton */
    public class a {

        /* renamed from: a  reason: collision with root package name */
        public int f709a = 0;

        /* renamed from: b  reason: collision with root package name */
        public int f710b = 0;
        public float c = GlobalDefine.DEFAULT_AUTO_FILTER_VALUE;
        public int d = 0;
        public int e = 0;
        public int f = 0;
        public float g = GlobalDefine.DEFAULT_AUTO_FILTER_VALUE;
        public float[] h = null;
        public float[] i = null;
        public float[] j = null;
        public float[] k = null;
        public float[] l = null;
        public float[] m = null;
        public float[] n = null;
        public float[] o = null;
        public float[] p = new float[16];
        public float[] q = null;
        public float[] r = null;

        public a() {
        }
    }

    p() {
        this.k = null;
        this.f707a = null;
        this.l = null;
        this.m = null;
        this.n = 0;
        this.o = -1;
        this.p = null;
        this.f708b = -1;
        this.q = -1;
        this.r = null;
        this.s = null;
        this.t = null;
        this.u = null;
        this.v = null;
        this.w = null;
        this.x = 0;
        this.c = 2.1f;
        this.d = 0.35f;
        this.e = -1.0f;
        this.f = -1.0f;
        this.g = GlobalDefine.DEFAULT_AUTO_FILTER_VALUE;
        this.h = null;
        this.i = new float[]{GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE};
        this.j = new float[]{GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE};
        this.y = new String();
        this.z = new String();
        this.A = new String();
        this.B = 0;
        this.C = 0;
        this.D = false;
        this.E = null;
        this.F = null;
        this.G = null;
        this.H = -1;
        this.I = false;
        this.J = false;
        this.k = new a();
    }

    public void a(GL10 gl10) {
        if (this.k != null) {
            this.k.o = null;
            this.k.p = null;
            this.k.h = null;
            this.k.i = null;
            this.k.j = null;
            this.k.k = null;
            this.k.l = null;
            this.k.m = null;
            this.k.n = null;
            this.k.r = null;
            this.k.q = null;
            this.k = null;
        }
        if (this.f707a != null) {
            this.f707a.a(gl10);
            this.f707a = null;
        }
        if (this.l != null) {
            for (int i2 = 0; i2 < this.l.size(); i2++) {
                this.l.get(i2).a(true);
            }
            this.l.clear();
            this.l = null;
        }
        if (this.m != null) {
            for (int i3 = 0; i3 < this.m.size(); i3++) {
                this.m.get(i3).a(true);
            }
            this.m.clear();
            this.m = null;
        }
        this.p = null;
        this.r = null;
        this.s = null;
        this.h = null;
        this.y = null;
        this.z = null;
        this.A = null;
        this.E = null;
        if (this.F != null) {
            this.F.a(gl10);
            this.F = null;
        }
        if (this.G != null) {
            this.G.clear();
            this.G = null;
        }
    }

    public void a(ArrayList<String> arrayList) {
        if (this.G != null) {
            this.G.clear();
            this.G = null;
        }
        this.G = arrayList;
    }

    public void a(p pVar) {
        p pVar2 = this.F;
        this.F = pVar;
        if (pVar2 != null) {
            pVar2.a((GL10) null);
        }
    }

    public p a() {
        return this.F;
    }

    public void b() {
        if (this.F != null) {
            this.F.a((GL10) null);
            this.F = null;
        }
    }

    public void c() {
        this.B++;
    }

    public void d() {
        this.B--;
        if (this.B == 0) {
            this.C = System.currentTimeMillis();
        }
    }

    public float e() {
        return ((float) (System.currentTimeMillis() - this.C)) / 1000.0f;
    }

    public int f() {
        return this.B;
    }

    public boolean g() {
        return this.D;
    }

    public void h() {
        this.I = true;
        this.y = "gabage hierarchy";
        this.z = "gabage animation";
        if (this.f707a != null) {
            this.f707a.B();
        }
    }

    public boolean i() {
        return this.I;
    }

    public boolean j() {
        return this.J;
    }

    public void a(int i2) {
        this.H = i2;
    }

    public int k() {
        return this.H;
    }

    public void a(String str) {
        this.y = str;
    }

    public String l() {
        return this.y;
    }

    public void b(String str) {
        this.z = str;
    }

    public String m() {
        return this.z;
    }

    public void c(String str) {
        this.A = str;
    }

    public String n() {
        return this.A;
    }

    public void b(int i2) {
        this.q = i2;
    }

    public int o() {
        return this.q;
    }

    public void b(ArrayList<i> arrayList) {
        if (arrayList == null) {
            Log.e("FXSkeleton : ", "Input Joint List is null : " + arrayList);
        } else if (arrayList.size() == 0) {
            Log.e("FXSkeleton : ", "Input Joint List size is 0 : " + arrayList);
        } else {
            if (this.l != null) {
                this.l.clear();
                this.l = null;
            }
            this.l = new ArrayList<>();
            this.l.addAll(arrayList);
            if (this.p != null) {
                this.p = null;
            }
            this.p = new float[(this.l.size() * 3)];
            for (int i2 = 0; i2 < this.l.size(); i2++) {
                int i3 = i2 * 3;
                this.p[i3 + 0] = this.l.get(i2).l()[0];
                this.p[i3 + 1] = this.l.get(i2).l()[1];
                this.p[i3 + 2] = this.l.get(i2).l()[2];
            }
            this.n = this.l.size();
        }
    }

    public ArrayList<i> p() {
        if (this.l == null) {
            Log.e("FXSkeleton : ", "FXSkeleton does not have any joints");
        }
        return this.l;
    }

    public void c(ArrayList<i> arrayList) {
        this.m = arrayList;
    }

    public ArrayList<i> q() {
        return this.m;
    }

    public void c(int i2) {
        this.o = i2;
    }

    public int r() {
        return this.o;
    }

    public void a(float[] fArr) {
        if (this.r != null) {
            this.r = null;
        }
        this.r = new float[3];
        this.r = (float[]) fArr.clone();
    }

    public float[] s() {
        if (this.r != null) {
            return this.r;
        }
        Log.e("FXSkeleton : ", "Skeleton does not have mCalibratedPos, set before get.");
        return null;
    }

    public void b(float[] fArr) {
        if (this.t != null) {
            this.t = null;
        }
        this.t = (float[]) fArr.clone();
    }

    public float[] t() {
        if (this.t != null) {
            return this.t;
        }
        Log.e("FXSkeleton : ", "Skeleton does not have mAutoCalibP, set before get.");
        return null;
    }

    public void c(float[] fArr) {
        if (this.u != null) {
            this.u = null;
        }
        this.u = (float[]) fArr.clone();
    }

    public float[] u() {
        if (this.u != null) {
            return this.u;
        }
        Log.e("FXSkeleton : ", "Skeleton does not have mAutoCalibR, set before get.");
        return null;
    }

    public void d(float[] fArr) {
        if (this.v != null) {
            this.v = null;
        }
        this.v = (float[]) fArr.clone();
    }

    public float[] v() {
        if (this.v != null) {
            return this.v;
        }
        Log.e("FXSkeleton : ", "Skeleton does not have mAutoCalibT, set before get.");
        return null;
    }

    public void e(float[] fArr) {
        if (this.w != null) {
            this.w = null;
        }
        this.w = (float[]) fArr.clone();
    }

    public void d(int i2) {
        this.x = i2;
    }

    public int w() {
        return this.x;
    }

    public void f(float[] fArr) {
        if (this.s != null) {
            this.s = null;
        }
        if (fArr.length <= 0) {
            Log.e("FXSkeleton : ", "Input blend weight is null!");
        } else {
            this.s = (float[]) fArr.clone();
        }
    }

    public float[] x() {
        if (this.s != null) {
            return this.s;
        }
        Log.e("FXSkeleton : ", "mCustomBlendWeight is null");
        return null;
    }

    public i e(int i2) {
        if (this.l == null) {
            Log.e("FXSkeleton : ", "Requested Joint id is not exist ID : " + i2);
            return null;
        } else if (this.l.size() > i2 && i2 >= 0) {
            return this.l.get(i2);
        } else {
            Log.e("FXSkeleton : ", "Requested Joint id is out of bound : " + i2);
            return null;
        }
    }

    public int y() {
        return this.n;
    }

    public float[] z() {
        return this.p;
    }

    public void b(p pVar) {
        if (this.l != null) {
            this.l.clear();
            this.l = null;
        }
        this.l = new ArrayList<>();
        for (int i2 = 0; i2 < pVar.y(); i2++) {
            this.l.add(new i(pVar.e(i2)));
        }
        if (this.p != null) {
            this.p = null;
        }
        this.p = (float[]) pVar.z().clone();
        this.n = this.l.size();
        this.f708b = pVar.F();
        a(pVar.A());
        this.k.h = new float[(p().size() * 4)];
        this.k.j = new float[(p().size() * 4)];
        this.k.i = new float[(p().size() * 4)];
        this.k.k = new float[(p().size() * 4)];
        this.k.l = new float[(p().size() * 4)];
        this.k.m = new float[(p().size() * 4)];
        this.k.n = new float[(p().size() * 4)];
        this.k.q = new float[(p().size() * 4)];
        this.k.r = new float[(p().size() * 4)];
        this.k.o = new float[(p().size() * 16)];
    }

    public void a(e eVar) {
        if (this.f707a != null) {
            this.f707a = null;
        }
        this.f707a = eVar;
    }

    public e A() {
        if (this.f707a != null) {
            return this.f707a;
        }
        Log.e("FXSkeleton : ", "There is no attached blend shape SkeletonID : " + this.o);
        return null;
    }

    private boolean h(float[] fArr) {
        if (this.E == null) {
            return false;
        }
        for (int i2 = 0; i2 < fArr.length; i2++) {
            if (Math.abs(fArr[i2] - this.E[i2]) > 1.0E-7f) {
                return false;
            }
        }
        Log.i("FXSkeleton : ", "Blendweight is same, skeleton is reserved.");
        return true;
    }

    public void g(float[] fArr) {
        if (fArr == null) {
            Log.e("FXSkeleton : ", "UpdateBlendShape weight is null");
        } else if (!h(fArr)) {
            int y2 = y();
            float[] a2 = this.f707a == null ? null : this.f707a.a(fArr, this.p);
            if (a2 != null) {
                for (int i2 = 0; i2 < y2; i2++) {
                    int i3 = i2 * 3;
                    e(i2).c(new float[]{a2[i3 + 0], a2[i3 + 1], a2[i3 + 2]});
                }
                this.E = (float[]) fArr.clone();
            }
        }
    }

    public void B() {
        for (int i2 = 0; i2 < this.n; i2++) {
            this.l.get(i2).f();
        }
    }

    public void C() {
        if (p() != null) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i3 >= p().size()) {
                    break;
                } else if (e(i3).n() == -1) {
                    this.f708b = i3;
                    break;
                } else {
                    i3++;
                }
            }
            this.k.f709a = e(this.f708b).p().size();
            while (true) {
                if (i2 >= this.k.f709a) {
                    break;
                } else if (((double) e(F()).d(i2).e()) == 1.0d) {
                    this.k.f710b = i2;
                    break;
                } else {
                    i2++;
                }
            }
            this.k.c = 1.0f / ((float) this.k.f710b);
            this.k.g = e(F()).d(this.k.f709a - 1).e();
            this.k.h = new float[(p().size() * 4)];
            this.k.j = new float[(p().size() * 4)];
            this.k.i = new float[(p().size() * 4)];
            this.k.k = new float[(p().size() * 4)];
            this.k.l = new float[(p().size() * 4)];
            this.k.m = new float[(p().size() * 4)];
            this.k.n = new float[(p().size() * 4)];
            this.k.q = new float[(p().size() * 4)];
            this.k.r = new float[(p().size() * 4)];
            this.k.o = new float[(p().size() * 16)];
        }
    }

    public void D() {
        this.k.f709a = e(this.f708b).p().size();
        int i2 = 0;
        while (true) {
            if (i2 >= this.k.f709a) {
                break;
            } else if (((double) e(F()).d(i2).e()) == 1.0d) {
                this.k.f710b = i2;
                break;
            } else {
                i2++;
            }
        }
        this.k.c = 1.0f / ((float) this.k.f710b);
        this.k.g = e(F()).d(this.k.f709a - 1).e();
    }

    public a E() {
        return this.k;
    }

    public int F() {
        return this.f708b;
    }

    public float[] f(int i2) {
        int i3 = i2 * 4;
        return new float[]{this.k.k[i3 + 0], this.k.k[i3 + 1], this.k.k[i3 + 2]};
    }

    public void g(int i2) {
        j jVar;
        i iVar = this.l.get(i2);
        int i3 = 0;
        if (iVar.a()) {
            ArrayList<Integer> o2 = iVar.o();
            while (i3 < o2.size()) {
                g(o2.get(i3).intValue());
                i3++;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        a((ArrayList<Integer>) arrayList, (ArrayList<Integer>) arrayList2, i2);
        if (arrayList.size() == 0) {
            iVar.f();
            float[] fArr = {GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE};
            q qVar = new q();
            qVar.c();
            iVar.c(fArr);
            iVar.a(qVar);
            iVar.b(qVar);
            while (i3 < arrayList2.size()) {
                this.l.get(((Integer) arrayList2.get(i3)).intValue()).f();
                this.l.get(((Integer) arrayList2.get(i3)).intValue()).c(fArr);
                this.l.get(((Integer) arrayList2.get(i3)).intValue()).a(qVar);
                this.l.get(((Integer) arrayList2.get(i3)).intValue()).b(qVar);
                i3++;
            }
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        if (iVar.n() != -1) {
            arrayList3.add(this.l.get(iVar.n()).p());
        }
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            arrayList3.add(this.l.get(((Integer) arrayList.get(i4)).intValue()).p());
        }
        float f2 = 0.5f;
        if (i2 == 65) {
            f2 = this.d;
        }
        if (i2 == 62 || i2 == 63) {
            f2 = 0.1f;
        }
        for (int i5 = 0; i5 < ((ArrayList) arrayList3.get(0)).size(); i5++) {
            if (arrayList3.size() == 1) {
                jVar = new j((j) ((ArrayList) arrayList3.get(0)).get(i5));
            } else {
                jVar = new j();
                j jVar2 = new j((j) ((ArrayList) arrayList3.get(0)).get(i5));
                for (int i6 = 1; i6 < arrayList3.size(); i6++) {
                    j.b(jVar2, (j) ((ArrayList) arrayList3.get(i6)).get(i5), f2, jVar);
                    if (i6 < arrayList3.size() - 1) {
                        jVar2.a(jVar);
                    }
                }
            }
            if (i2 == 62 || i2 == 63) {
                jVar.a(true);
            }
            iVar.a(jVar);
        }
        iVar.b(true);
        ArrayList<Integer> o3 = iVar.o();
        while (i3 < o3.size()) {
            g(o3.get(i3).intValue());
            i3++;
        }
    }

    private void a(ArrayList<Integer> arrayList, ArrayList<Integer> arrayList2, int i2) {
        arrayList2.add(Integer.valueOf(i2));
        if (this.l.get(i2).a()) {
            arrayList.add(Integer.valueOf(i2));
            return;
        }
        ArrayList<Integer> o2 = this.l.get(i2).o();
        if (o2.size() != 0) {
            for (int i3 = 0; i3 < o2.size(); i3++) {
                a(arrayList, arrayList2, o2.get(i3).intValue());
            }
        }
    }

    public void G() {
        for (int i2 = 0; i2 < this.l.size(); i2++) {
            i iVar = this.l.get(i2);
            if (iVar.p().size() > 0) {
                float[] fArr = new float[iVar.p().size()];
                float[] fArr2 = new float[iVar.p().size()];
                float[] fArr3 = new float[iVar.p().size()];
                float[] fArr4 = new float[iVar.p().size()];
                float[] fArr5 = new float[iVar.p().size()];
                float[] fArr6 = new float[iVar.p().size()];
                for (int i3 = 0; i3 < iVar.p().size(); i3++) {
                    fArr[i3] = iVar.d(i3).g()[0];
                    fArr2[i3] = iVar.d(i3).g()[1];
                    fArr3[i3] = iVar.d(i3).g()[2];
                }
                for (int i4 = 0; i4 < iVar.p().size(); i4++) {
                    fArr4[i4] = a(i4, 3, fArr);
                    fArr5[i4] = a(i4, 3, fArr2);
                    fArr6[i4] = a(i4, 3, fArr3);
                }
                for (int i5 = 0; i5 < iVar.p().size(); i5++) {
                    fArr[i5] = b(i5, 7, fArr4);
                    fArr2[i5] = b(i5, 7, fArr5);
                    fArr3[i5] = b(i5, 7, fArr6);
                }
                int i6 = 2;
                while (i6 < iVar.p().size() - 2) {
                    int i7 = i6 - 2;
                    int i8 = i6 - 1;
                    int i9 = i6 + 1;
                    int i10 = i6 + 2;
                    fArr4[i6] = ((((fArr[i7] + fArr[i8]) + fArr[i6]) + fArr[i9]) + fArr[i10]) / 5.0f;
                    fArr5[i6] = ((((fArr2[i7] + fArr2[i8]) + fArr2[i6]) + fArr2[i9]) + fArr2[i10]) / 5.0f;
                    fArr6[i6] = ((((fArr3[i7] + fArr3[i8]) + fArr3[i6]) + fArr3[i9]) + fArr3[i10]) / 5.0f;
                    iVar.d(i6).a(fArr4[i6], fArr5[i6], fArr6[i6]);
                    i6 = i9;
                }
            }
        }
    }

    public static float a(int i2, int i3, float[] fArr) {
        int i4 = (int) (((float) i3) / 2.0f);
        float[] fArr2 = new float[i3];
        int i5 = 0;
        int i6 = 0;
        for (int i7 = i2 - i4; i7 < i2 + i4; i7++) {
            if (i7 >= 0 && i7 < fArr.length) {
                fArr2[i6] = fArr[i7];
                i6++;
            }
        }
        while (i5 < i6 - 1) {
            int i8 = i5 + 1;
            for (int i9 = i8; i9 < i6; i9++) {
                if (Math.abs(fArr2[i5]) < Math.abs(fArr2[i9])) {
                    float f2 = fArr2[i5];
                    fArr2[i5] = fArr2[i9];
                    fArr2[i9] = f2;
                }
            }
            i5 = i8;
        }
        return fArr2[(int) (((float) i6) / 2.0f)];
    }

    public static float b(int i2, int i3, float[] fArr) {
        float[] fArr2 = fArr;
        float f2 = (float) i3;
        float f3 = 2.0f;
        int i4 = (int) (f2 / 2.0f);
        float f4 = fArr2[i2];
        int i5 = i2 - i4;
        int i6 = i2 + i4;
        if (i5 < 0 || i6 >= fArr2.length) {
            return f4;
        }
        float f5 = GlobalDefine.DEFAULT_AUTO_FILTER_VALUE;
        float f6 = GlobalDefine.DEFAULT_AUTO_FILTER_VALUE;
        while (i5 < i6) {
            float f7 = fArr2[i5];
            float abs = Math.abs(f7 - f4);
            float abs2 = (float) Math.abs(i2 - i5);
            float f8 = f2 * f2;
            double d2 = (double) f8;
            Double.isNaN(d2);
            double d3 = (double) 9.0f;
            Double.isNaN(d3);
            float exp = ((float) (1.0d / (((Math.exp((double) ((abs2 * abs2) / (f8 * f3))) * 2.0d) * 3.141592653589793d) * d2))) * ((float) (1.0d / (((Math.exp((double) ((abs * abs) / 18.0f)) * 2.0d) * 3.141592653589793d) * d3)));
            f5 += exp;
            f6 += exp * f7;
            i5++;
            i6 = i6;
            f3 = 2.0f;
        }
        return f6 / f5;
    }
}
