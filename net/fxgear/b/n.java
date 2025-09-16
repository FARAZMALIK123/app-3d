package net.fxgear.b;

import android.util.Log;
import java.util.ArrayList;
import javax.microedition.khronos.opengles.GL10;
import net.fxgear.GlobalDefine;
import net.fxgear.b.h;
import net.fxgear.b.p;

/* compiled from: FXResourceMgr */
public class n {

    /* renamed from: a  reason: collision with root package name */
    private p[] f704a = new p[5];

    /* renamed from: b  reason: collision with root package name */
    private c[] f705b = new c[5];
    private ArrayList<k> c = null;
    private ArrayList<p> d = null;
    private ArrayList<e> e = null;
    private float f = 0.4f;
    private float g = 0.4f;
    private float h = 0.001f;
    private float i = 0.3f;
    private float j = 1.4f;
    private int k = 8;

    public n() {
        for (int i2 = 0; i2 < 5; i2++) {
            this.f704a[i2] = new p();
            this.f705b[i2] = new c();
        }
        this.c = new ArrayList<>();
        this.d = new ArrayList<>();
        this.e = new ArrayList<>();
    }

    public void a() {
        int i2;
        synchronized (this.c) {
            for (int i3 = 0; i3 < this.c.size(); i3++) {
                this.c.get(i3).t();
            }
        }
        synchronized (this.e) {
            for (i2 = 0; i2 < this.e.size(); i2++) {
                this.e.get(i2).b();
            }
        }
    }

    public void b() {
        synchronized (this.c) {
            for (int i2 = 0; i2 < this.c.size(); i2++) {
                if (this.c.get(i2).j()) {
                    this.c.get(i2).g();
                }
            }
        }
    }

    public void c() {
        int i2;
        synchronized (this.c) {
            for (int i3 = 0; i3 < this.c.size(); i3++) {
                this.c.get(i3).g();
            }
        }
        synchronized (this.d) {
            for (int i4 = 0; i4 < this.d.size(); i4++) {
                this.d.get(i4).h();
            }
        }
        synchronized (this.e) {
            for (i2 = 0; i2 < this.e.size(); i2++) {
                this.e.get(i2).B();
            }
        }
    }

    public void a(int i2) {
        if (this.f705b[i2].f670a != null) {
            this.f705b[i2].f670a.Z();
            this.f705b[i2].f670a.g();
            this.f705b[i2].f670a = null;
        }
        if (this.f705b[i2].f671b != null) {
            this.f705b[i2].f671b.Z();
            this.f705b[i2].f671b.g();
            this.f705b[i2].f671b = null;
        }
        if (this.f705b[i2].c != null) {
            this.f705b[i2].c.Z();
            this.f705b[i2].c.g();
            this.f705b[i2].c = null;
        }
        if (this.f705b[i2].d != null) {
            this.f705b[i2].d.Z();
            this.f705b[i2].d.g();
            this.f705b[i2].d = null;
        }
        if (this.f705b[i2].e != null) {
            this.f705b[i2].e.Z();
            this.f705b[i2].e.g();
            this.f705b[i2].e = null;
        }
        if (this.f705b[i2].f != null) {
            this.f705b[i2].f.Z();
            this.f705b[i2].f.g();
            this.f705b[i2].f = null;
        }
        if (this.f705b[i2].g != null) {
            this.f705b[i2].g.Z();
            this.f705b[i2].g.g();
            this.f705b[i2].g = null;
        }
        if (this.f705b[i2].h != null) {
            this.f705b[i2].h.Z();
            this.f705b[i2].h.g();
            this.f705b[i2].h = null;
        }
        if (this.f705b[i2].i != null) {
            this.f705b[i2].i.Z();
            this.f705b[i2].i.g();
            this.f705b[i2].i = null;
        }
        this.f705b[i2].j = null;
        this.f705b[i2].k = null;
        this.f705b[i2].m = null;
        this.f705b[i2].n = null;
    }

    public void d() {
        e((GL10) null);
        f((GL10) null);
        g((GL10) null);
        for (int i2 = 0; i2 < 5; i2++) {
            this.f704a[i2].a((GL10) null);
            this.f704a[i2] = null;
            a(i2);
            this.f705b[i2] = null;
        }
        this.f704a = null;
        this.f705b = null;
    }

    public void a(int i2, float[] fArr) {
        this.f705b[i2].b(fArr);
    }

    public void a(int i2, boolean z, boolean z2, boolean z3) {
        this.f705b[i2].a(z, z2, z3);
    }

    public void a(int i2, float f2) {
        this.f705b[i2].a(f2);
    }

    public void a(int i2, float f2, float f3, float f4, float[] fArr, float[] fArr2, float[] fArr3, float f5, float f6) {
        this.f705b[i2].a(f2, f3, f4, fArr, fArr2, fArr3, f5, f6);
    }

    public void a(int i2, float f2, float f3, float f4, float[] fArr, float[] fArr2, float[] fArr3, float f5) {
        this.f705b[i2].a(f2, f3, f4, fArr, fArr2, fArr3, f5);
    }

    public void a(int i2, boolean z) {
        this.f705b[i2].f671b.b(z);
    }

    public void a(k kVar) {
        this.c.add(kVar);
        Log.i("FXResourceMgr : ", "mAssociatedMesh added");
    }

    public void a(p pVar) {
        this.d.add(pVar);
        Log.i("FXResourceMgr : ", "mAssociatedSkeleton added " + this.d.size());
    }

    public void a(e eVar) {
        this.e.add(eVar);
        Log.i("FXResourceMgr : ", "mAssociatedBlendShape added");
    }

    public k a(String str) {
        synchronized (this.c) {
            int size = this.c.size();
            int i2 = 0;
            while (i2 < size) {
                if (this.c.get(i2).aa() == null || !this.c.get(i2).aa().equals(str)) {
                    i2++;
                } else {
                    k kVar = this.c.get(i2);
                    return kVar;
                }
            }
            return null;
        }
    }

    public p b(String str) {
        synchronized (this.d) {
            int size = this.d.size();
            int i2 = 0;
            while (i2 < size) {
                if (this.d.get(i2).m() == null || !this.d.get(i2).m().equals(str)) {
                    i2++;
                } else {
                    p pVar = this.d.get(i2);
                    return pVar;
                }
            }
            return null;
        }
    }

    public p c(String str) {
        synchronized (this.d) {
            int size = this.d.size();
            int i2 = 0;
            while (i2 < size) {
                if (this.d.get(i2).l() == null || !this.d.get(i2).l().equals(str)) {
                    i2++;
                } else {
                    p pVar = this.d.get(i2);
                    return pVar;
                }
            }
            return null;
        }
    }

    public p b(int i2) {
        return this.f704a[i2];
    }

    public e d(String str) {
        synchronized (this.e) {
            int size = this.e.size();
            int i2 = 0;
            while (i2 < size) {
                if (this.e.get(i2).k() == null || !this.e.get(i2).k().equals(str)) {
                    i2++;
                } else {
                    e eVar = this.e.get(i2);
                    return eVar;
                }
            }
            return null;
        }
    }

    public void a(GL10 gl10) {
        b(gl10);
        c(gl10);
        d(gl10);
    }

    public void b(GL10 gl10) {
        int i2;
        synchronized (this.c) {
            i2 = 0;
            for (int size = this.c.size() - 1; size >= 0; size--) {
                k kVar = this.c.get(size);
                if ((kVar.d() == 0 && ((!kVar.i() || kVar.c() > 5.0f) && !kVar.l())) || (kVar.h() && !kVar.l())) {
                    if (kVar.Y() != null) {
                        kVar.Y().d();
                    }
                    kVar.a(gl10);
                    this.c.remove(size);
                    i2++;
                }
            }
        }
        if (i2 > 0) {
            Log.i("FXResourceMgr : ", "[c] DeleteGabageMeshes heap removeCount: " + i2);
            System.gc();
        }
        Log.i("FXResourceMgr : ", "[c] Total " + i2 + " meshes are removed from memory. " + this.c.size());
    }

    public void c(GL10 gl10) {
        int i2;
        synchronized (this.d) {
            i2 = 0;
            for (int size = this.d.size() - 1; size >= 0; size--) {
                p pVar = this.d.get(size);
                if ((pVar.f() == 0 && ((!pVar.j() || pVar.e() > 5.0f) && !pVar.g())) || (pVar.i() && !pVar.g())) {
                    if (pVar.A() != null) {
                        pVar.A().d();
                    }
                    pVar.a(gl10);
                    this.d.remove(size);
                    i2++;
                }
            }
        }
        if (i2 > 0) {
            Log.i("FXResourceMgr : ", "[c] DeleteGabageSkeletons heap removeCount: " + i2);
            System.gc();
        }
        Log.i("FXResourceMgr : ", "[c] Total " + i2 + " skeletons are removed from memory. " + this.d.size());
    }

    public void d(GL10 gl10) {
        int i2;
        synchronized (this.e) {
            i2 = 0;
            for (int size = this.e.size() - 1; size >= 0; size--) {
                e eVar = this.e.get(size);
                if ((eVar.f() == 0 && ((!eVar.D() || eVar.e() > 5.0f) && !eVar.i())) || (eVar.C() && !eVar.i())) {
                    eVar.a(gl10);
                    this.e.remove(size);
                    i2++;
                }
            }
        }
        if (i2 > 0) {
            Log.i("FXResourceMgr : ", "[c] DeleteGabageBlendShapes heap removeCount: " + i2);
            System.gc();
        }
        Log.i("FXResourceMgr : ", "[c] Total " + i2 + " blendshapes are removed from memory. " + this.e.size());
    }

    public void e(GL10 gl10) {
        Log.i("FXResourceMgr : ", "[c] DeleteAllMeshes not gc()!");
        if (this.c != null) {
            synchronized (this.c) {
                for (int i2 = 0; i2 < this.c.size(); i2++) {
                    this.c.get(i2).a(gl10);
                }
                this.c.clear();
            }
            this.c = null;
        }
    }

    public void f(GL10 gl10) {
        if (this.d != null) {
            synchronized (this.d) {
                for (int i2 = 0; i2 < this.d.size(); i2++) {
                    this.d.get(i2).a(gl10);
                }
                this.d.clear();
            }
            this.d = null;
        }
    }

    public void g(GL10 gl10) {
        if (this.e != null) {
            synchronized (this.e) {
                for (int i2 = 0; i2 < this.e.size(); i2++) {
                    this.e.get(i2).a(gl10);
                }
                this.e.clear();
            }
            this.e = null;
        }
    }

    public void a(p pVar, int i2, boolean z) {
        if (z) {
            b.a(pVar, pVar.F());
            if (pVar.a() != null) {
                b.b(pVar, pVar.a().F());
            }
        }
        a(pVar, i2);
    }

    public void a(p pVar, int i2) {
        if (this.f704a[i2].r() > -1) {
            this.f704a[i2].d();
        }
        this.f704a[i2] = pVar;
        if (pVar.x() != null) {
            this.f705b[i2].a(pVar.x());
            e(i2);
        }
        this.f704a[i2].c();
    }

    public p c(int i2) {
        if (this.f704a[i2].r() > -1) {
            return this.f704a[i2];
        }
        Log.e("FXResourceMgr : ", "mSkeleton is null modelCategory : " + i2);
        return null;
    }

    public p d(int i2) {
        p pVar;
        switch (i2) {
            case 0:
                pVar = this.f704a[0];
                break;
            case 1:
                pVar = this.f704a[1];
                break;
            case 2:
                pVar = this.f704a[2];
                break;
            case 3:
                pVar = this.f704a[3];
                break;
            default:
                pVar = null;
                break;
        }
        if (pVar == null) {
            Log.e("FXResourceMgr : ", "No available skeleton gender ID: " + i2);
        }
        return pVar;
    }

    public void a(p pVar, e eVar) {
        if (pVar.A() != null) {
            pVar.A().d();
        }
        pVar.a(eVar);
        eVar.c();
        eVar.h();
    }

    public void a(k kVar, e eVar) {
        if (kVar.Y() != null) {
            kVar.Y().d();
        }
        kVar.a(eVar);
        eVar.c();
        eVar.h();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0048, code lost:
        if (r1[26] > 1.0f) goto L_0x0057;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0055, code lost:
        if (r1[27] > 1.0f) goto L_0x0057;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x007f, code lost:
        if (r1[28] > 1.0f) goto L_0x008e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x008c, code lost:
        if (r1[29] > 1.0f) goto L_0x008e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(net.fxgear.b.k r22, net.fxgear.b.k r23, net.fxgear.b.p r24, float[] r25) {
        /*
            r21 = this;
            r0 = r24
            r1 = r25
            long r2 = java.lang.System.currentTimeMillis()
            r4 = 0
            r5 = r23
            r6 = 0
            r7 = 0
        L_0x000d:
            float[] r8 = r5.a((float[]) r1, (net.fxgear.b.p) r0, (boolean) r4)
            r9 = 1
            r10 = r22
            float[] r11 = r10.a((float[]) r1, (net.fxgear.b.p) r0, (boolean) r9)
            if (r8 == 0) goto L_0x00c9
            if (r11 == 0) goto L_0x00c9
            r12 = 0
            r13 = 27
            r14 = 26
            r15 = 1056964608(0x3f000000, float:0.5)
            r16 = 1065353216(0x3f800000, float:1.0)
            r17 = 1036831949(0x3dcccccd, float:0.1)
            if (r6 != 0) goto L_0x0058
            r18 = r8[r4]
            r19 = r11[r4]
            float r19 = r19 + r15
            float r19 = r19 - r18
            float r18 = java.lang.Math.abs(r19)
            int r18 = (r18 > r15 ? 1 : (r18 == r15 ? 0 : -1))
            if (r18 <= 0) goto L_0x0057
            int r18 = (r19 > r12 ? 1 : (r19 == r12 ? 0 : -1))
            if (r18 <= 0) goto L_0x004b
            r18 = r1[r14]
            float r18 = r18 + r17
            r1[r14] = r18
            r18 = r1[r14]
            int r18 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
            if (r18 <= 0) goto L_0x0058
            goto L_0x0057
        L_0x004b:
            r18 = r1[r13]
            float r18 = r18 + r17
            r1[r13] = r18
            r18 = r1[r13]
            int r18 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
            if (r18 <= 0) goto L_0x0058
        L_0x0057:
            r6 = 1
        L_0x0058:
            r18 = 29
            r19 = 28
            if (r7 != 0) goto L_0x008f
            r20 = 2
            r8 = r8[r20]
            r11 = r11[r20]
            r20 = 1069547520(0x3fc00000, float:1.5)
            float r11 = r11 + r20
            float r11 = r11 - r8
            float r8 = java.lang.Math.abs(r11)
            int r8 = (r8 > r15 ? 1 : (r8 == r15 ? 0 : -1))
            if (r8 <= 0) goto L_0x008e
            int r8 = (r11 > r12 ? 1 : (r11 == r12 ? 0 : -1))
            if (r8 <= 0) goto L_0x0082
            r8 = r1[r19]
            float r8 = r8 + r17
            r1[r19] = r8
            r8 = r1[r19]
            int r8 = (r8 > r16 ? 1 : (r8 == r16 ? 0 : -1))
            if (r8 <= 0) goto L_0x008f
            goto L_0x008e
        L_0x0082:
            r8 = r1[r18]
            float r8 = r8 + r17
            r1[r18] = r8
            r8 = r1[r18]
            int r8 = (r8 > r16 ? 1 : (r8 == r16 ? 0 : -1))
            if (r8 <= 0) goto L_0x008f
        L_0x008e:
            r7 = 1
        L_0x008f:
            if (r6 == 0) goto L_0x000d
            if (r7 == 0) goto L_0x000d
            java.lang.String r0 = "FXResourceMgr : "
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "[c] RefreshAvatarBlendWeight front_checked && back_checked break, blendweight[26]: "
            r4.append(r5)
            r5 = r1[r14]
            r4.append(r5)
            java.lang.String r5 = ", blendweight[27]: "
            r4.append(r5)
            r5 = r1[r13]
            r4.append(r5)
            java.lang.String r5 = ", blendweight[28]: "
            r4.append(r5)
            r5 = r1[r19]
            r4.append(r5)
            java.lang.String r5 = ", blendweight[29]: "
            r4.append(r5)
            r1 = r1[r18]
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            android.util.Log.e(r0, r1)
        L_0x00c9:
            java.lang.String r0 = "FXResourceMgr : "
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r4 = "[JE] time: "
            r1.append(r4)
            long r4 = java.lang.System.currentTimeMillis()
            long r4 = r4 - r2
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            android.util.Log.d(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: net.fxgear.b.n.a(net.fxgear.b.k, net.fxgear.b.k, net.fxgear.b.p, float[]):void");
    }

    public void e(int i2) {
        if (this.f705b[i2].a() != null) {
            if (this.f704a[i2] != null) {
                this.f704a[i2].g(this.f705b[i2].a());
            }
            if (this.f705b[i2].f670a != null && !this.f705b[i2].f670a.h()) {
                this.f705b[i2].f670a.a(this.f705b[i2].a(), this.f704a[i2]);
            }
            if (this.f705b[i2].f671b != null && !this.f705b[i2].f671b.h()) {
                this.f705b[i2].f671b.a(this.f705b[i2].a(), this.f704a[i2]);
            }
            if (this.f705b[i2].c != null && !this.f705b[i2].c.h()) {
                this.f705b[i2].c.a(this.f705b[i2].a(), this.f704a[i2]);
            }
            if (this.f705b[i2].d != null && !this.f705b[i2].d.h()) {
                this.f705b[i2].d.a(this.f705b[i2].a(), this.f704a[i2]);
            }
            if (this.f705b[i2].e != null && !this.f705b[i2].e.h()) {
                this.f705b[i2].e.a(this.f705b[i2].a(), this.f704a[i2]);
            }
            if (this.f705b[i2].f != null && !this.f705b[i2].f.h()) {
                float[] a2 = this.f705b[i2].a();
                Log.i("FXResourceMgr : ", "[c] RefreshAvatarBlendWeight : mTop.GetBlendTarget " + this.f705b[i2].f.Y().o().size());
                if (this.f705b[i2].f.Y().p()) {
                    float[] fArr = new float[(a2.length + this.k)];
                    for (int i3 = 0; i3 < a2.length; i3++) {
                        fArr[i3] = a2[i3];
                    }
                    float[] a3 = this.f705b[i2].f.a(fArr, this.f704a[i2], false);
                    if (a3 != null) {
                        Log.e("FXResourceMgr : ", "[c] RefreshAvatarBlendWeight top_tuckin: " + a3[0]);
                    }
                    if (this.f705b[i2].g != null && !this.f705b[i2].g.h()) {
                        a(this.f705b[i2].f, this.f705b[i2].g, this.f704a[i2], fArr);
                    }
                    this.f705b[i2].f.a(fArr, this.f704a[i2]);
                } else {
                    this.f705b[i2].f.a(a2, this.f704a[i2]);
                }
            }
            if (this.f705b[i2].g != null && !this.f705b[i2].g.h()) {
                this.f705b[i2].g.a(this.f705b[i2].a(), this.f704a[i2]);
            }
            if (this.f705b[i2].h != null && !this.f705b[i2].h.h()) {
                this.f705b[i2].h.a(this.f705b[i2].a(), this.f704a[i2]);
            }
            if (this.f705b[i2].i != null && !this.f705b[i2].i.h()) {
                this.f705b[i2].i.a(this.f705b[i2].a(), this.f704a[i2]);
            }
        }
    }

    public void a(k kVar, int i2, boolean z) {
        int i3 = AnonymousClass1.f706a[kVar.P().ordinal()];
        float f2 = GlobalDefine.DEFAULT_AUTO_FILTER_VALUE;
        switch (i3) {
            case 1:
                if (this.f705b[i2].f670a != null) {
                    this.f705b[i2].f670a.b();
                }
                if (this.f705b[i2].a() != null) {
                    kVar.a(this.f705b[i2].a(), this.f704a[i2]);
                }
                this.f705b[i2].f670a = kVar;
                kVar.a();
                kVar.f();
                break;
            case 2:
                if (this.f705b[i2].f671b != null) {
                    this.f705b[i2].f671b.b();
                    f2 = this.f705b[i2].f671b.ac();
                }
                if (this.f705b[i2].a() != null) {
                    kVar.a(this.f705b[i2].a(), this.f704a[i2]);
                }
                if (!z) {
                    kVar.f(f2);
                }
                this.f705b[i2].f671b = kVar;
                kVar.a();
                kVar.f();
                break;
            case 3:
                if (this.f705b[i2].c != null) {
                    this.f705b[i2].c.b();
                    f2 = this.f705b[i2].c.ac();
                }
                if (this.f705b[i2].a() != null) {
                    kVar.a(this.f705b[i2].a(), this.f704a[i2]);
                }
                if (!z) {
                    kVar.f(f2);
                }
                this.f705b[i2].c = kVar;
                kVar.a();
                kVar.f();
                break;
            case 4:
                if (this.f705b[i2].d != null) {
                    this.f705b[i2].d.b();
                    f2 = this.f705b[i2].d.ac();
                }
                if (this.f705b[i2].a() != null) {
                    kVar.a(this.f705b[i2].a(), this.f704a[i2]);
                }
                if (!z) {
                    kVar.f(f2);
                }
                this.f705b[i2].d = kVar;
                kVar.a();
                kVar.f();
                break;
            case 5:
                kVar.c(true);
                break;
            case 6:
                break;
            case 7:
                if (this.f705b[i2].f != null) {
                    this.f705b[i2].f.b();
                }
                if (this.f705b[i2].a() != null) {
                    kVar.a(this.f705b[i2].a(), this.f704a[i2]);
                }
                this.f705b[i2].f = kVar;
                kVar.a();
                kVar.f();
                break;
            case 8:
                if (this.f705b[i2].g != null) {
                    this.f705b[i2].g.b();
                }
                if (this.f705b[i2].a() != null) {
                    kVar.a(this.f705b[i2].a(), this.f704a[i2]);
                }
                this.f705b[i2].g = kVar;
                kVar.a();
                kVar.f();
                break;
            case 9:
                if (this.f705b[i2].h != null) {
                    this.f705b[i2].h.b();
                }
                if (this.f705b[i2].a() != null) {
                    kVar.a(this.f705b[i2].a(), this.f704a[i2]);
                }
                this.f705b[i2].h = kVar;
                kVar.a();
                kVar.f();
                break;
            case 10:
                if (this.f705b[i2].i != null) {
                    this.f705b[i2].i.b();
                }
                if (this.f705b[i2].a() != null) {
                    kVar.a(this.f705b[i2].a(), this.f704a[i2]);
                }
                this.f705b[i2].i = kVar;
                kVar.a();
                kVar.f();
                break;
            default:
                Log.e("FXResourceMgr : ", "[c] ERROR: AttachMeshToAvatar case default!");
                break;
        }
        if (this.f705b[i2].e != null) {
            this.f705b[i2].e.b();
        }
        if (this.f705b[i2].a() != null) {
            kVar.a(this.f705b[i2].a(), this.f704a[i2]);
        }
        this.f705b[i2].e = kVar;
        kVar.a();
        kVar.f();
        this.f705b[i2].b();
    }

    public void a(int i2, h.d dVar) {
        switch (dVar) {
            case BODY:
                if (this.f705b[i2].f670a != null) {
                    this.f705b[i2].f670a.b();
                }
                this.f705b[i2].f670a = null;
                break;
            case HEAD:
                if (this.f705b[i2].f671b != null) {
                    this.f705b[i2].f671b.b();
                }
                this.f705b[i2].f671b = null;
                break;
            case HAIR:
                if (this.f705b[i2].c != null) {
                    this.f705b[i2].c.b();
                }
                this.f705b[i2].c = null;
                break;
            case HAIR_ACC:
                if (this.f705b[i2].d != null) {
                    this.f705b[i2].d.b();
                }
                this.f705b[i2].d = null;
                break;
            case COAT:
            case JACK:
                if (this.f705b[i2].e != null) {
                    this.f705b[i2].e.b();
                }
                this.f705b[i2].e = null;
                break;
            case INNER:
                if (this.f705b[i2].f != null) {
                    this.f705b[i2].f.b();
                }
                this.f705b[i2].f = null;
                break;
            case PANTS:
                if (this.f705b[i2].g != null) {
                    this.f705b[i2].g.b();
                }
                this.f705b[i2].g = null;
                break;
            case ONEPIECE:
                if (this.f705b[i2].h != null) {
                    this.f705b[i2].h.b();
                }
                this.f705b[i2].h = null;
                break;
        }
        this.f705b[i2].b();
    }

    public c f(int i2) {
        return this.f705b[i2];
    }

    public k b(int i2, h.d dVar) {
        if (dVar == h.d.BODY) {
            if (this.f705b[i2].f670a.Q() != -1) {
                return this.f705b[i2].f670a;
            }
            Log.e("FXResourceMgr : ", "Model Category : " + i2 + " mBody was not attached");
            return null;
        } else if (dVar == h.d.HEAD) {
            if (this.f705b[i2].f671b.Q() != -1) {
                return this.f705b[i2].f671b;
            }
            Log.e("FXResourceMgr : ", "Model Category : " + i2 + " mHead was not attached");
            return null;
        } else if (dVar == h.d.HAIR) {
            if (this.f705b[i2].c.Q() != -1) {
                return this.f705b[i2].c;
            }
            Log.e("FXResourceMgr : ", "Model Category : " + i2 + " mHair was not attached");
            return null;
        } else if (dVar == h.d.HAIR_ACC) {
            if (this.f705b[i2].d.Q() != -1) {
                return this.f705b[i2].d;
            }
            Log.e("FXResourceMgr : ", "Model Category : " + i2 + " mHairAcc was not attached");
            return null;
        } else if (dVar == h.d.JACK || dVar == h.d.COAT) {
            if (this.f705b[i2].e == null || this.f705b[i2].e.Q() == -1) {
                return null;
            }
            return this.f705b[i2].e;
        } else if (dVar == h.d.INNER) {
            if (this.f705b[i2].f == null || this.f705b[i2].f.Q() == -1) {
                return null;
            }
            return this.f705b[i2].f;
        } else if (dVar == h.d.PANTS) {
            if (this.f705b[i2].g == null || this.f705b[i2].g.Q() == -1) {
                return null;
            }
            return this.f705b[i2].g;
        } else if (dVar != h.d.ONEPIECE || this.f705b[i2].h == null || this.f705b[i2].h.Q() == -1) {
            return null;
        } else {
            return this.f705b[i2].h;
        }
    }

    public float[] g(int i2) {
        p.a E = this.f704a[i2].E();
        if (E != null && E.q != null) {
            return E.q;
        }
        Log.e("FXResourceMgr : ", "mRealDQTable is null");
        return null;
    }

    public void b(int i2, float[] fArr) {
        p.a E = this.f704a[i2].E();
        if (E != null && E.q != null) {
            System.arraycopy(E.q, 184, fArr, 0, 344);
        }
    }

    public void c(int i2, float[] fArr) {
        p.a E = this.f704a[i2].a().E();
        if (E != null && E.q != null) {
            System.arraycopy(E.q, 0, fArr, 0, E.q.length);
        }
    }

    public float[] h(int i2) {
        p.a E = this.f704a[i2].E();
        if (E != null && E.r != null) {
            return this.f704a[i2].E().r;
        }
        Log.e("FXResourceMgr : ", "mDualDQTable is null");
        return null;
    }

    public void d(int i2, float[] fArr) {
        p.a E = this.f704a[i2].E();
        if (E != null && E.r != null) {
            System.arraycopy(E.r, 184, fArr, 0, 344);
        }
    }

    public void e(int i2, float[] fArr) {
        p.a E = this.f704a[i2].a().E();
        if (E != null && E.r != null) {
            System.arraycopy(E.r, 0, fArr, 0, E.r.length);
        }
    }

    public float[] i(int i2) {
        p.a E = this.f704a[i2].E();
        if (E == null || E.k == null) {
            Log.e("FXResourceMgr : ", "mBindPosTable is null");
            return null;
        }
        p a2 = this.f704a[i2].a();
        if (a2 == null) {
            return E.k;
        }
        float[] fArr = new float[(a2.E().k.length + 436)];
        System.arraycopy(E.k, 0, fArr, 0, 436);
        System.arraycopy(a2.E().k, 0, fArr, 436, a2.E().k.length);
        return fArr;
    }

    public float[] j(int i2) {
        p.a E = this.f704a[i2].E();
        if (E == null || E.h == null) {
            Log.e("FXResourceMgr : ", "mAniPosTable is null");
            return null;
        }
        p a2 = this.f704a[i2].a();
        if (a2 == null) {
            return E.h;
        }
        float[] fArr = new float[(a2.E().h.length + 436)];
        System.arraycopy(E.h, 0, fArr, 0, 436);
        System.arraycopy(a2.E().h, 0, fArr, 436, a2.E().h.length);
        return fArr;
    }

    public float[] k(int i2) {
        p.a E = this.f704a[i2].E();
        if (E != null && E.i != null) {
            return E.i;
        }
        Log.e("FXResourceMgr : ", "mAbsPosTable is null");
        return null;
    }

    public float[] l(int i2) {
        char c2;
        int i3 = i2;
        p c3 = c(i2);
        if (c3 == null || c3.E() == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList<i> p = c3.p();
        int i4 = 0;
        while (true) {
            c2 = 3;
            int i5 = 4;
            if (i4 >= p.size()) {
                break;
            }
            int i6 = 107;
            if (c3.a() == null || i4 <= 107) {
                int i7 = i4 * 4;
                float[] fArr = {c3.E().k[i7 + 0], c3.E().k[i7 + 1], c3.E().k[i7 + 2], 1.0f};
                ArrayList<Integer> o = p.get(i4).o();
                int i8 = 0;
                while (i8 < o.size()) {
                    int intValue = o.get(i8).intValue();
                    if (c3.a() == null || intValue <= i6) {
                        float[] fArr2 = new float[i5];
                        int i9 = intValue * 4;
                        fArr2[0] = c3.E().k[i9 + 0];
                        fArr2[1] = c3.E().k[i9 + 1];
                        fArr2[2] = c3.E().k[i9 + 2];
                        fArr2[3] = 0.0f;
                        if (i3 == 4) {
                            arrayList.add(Float.valueOf(fArr[0]));
                            arrayList.add(Float.valueOf(fArr[1]));
                            arrayList.add(Float.valueOf(fArr[2]));
                            arrayList.add(Float.valueOf(1.0f));
                            arrayList.add(Float.valueOf(fArr2[0]));
                            arrayList.add(Float.valueOf(fArr2[1]));
                            arrayList.add(Float.valueOf(fArr2[2]));
                            arrayList.add(Float.valueOf(GlobalDefine.DEFAULT_AUTO_FILTER_VALUE));
                        } else {
                            arrayList.add(Float.valueOf(fArr[0]));
                            arrayList.add(Float.valueOf(fArr[1]));
                            arrayList.add(Float.valueOf(fArr[2]));
                            arrayList.add(Float.valueOf(1.0f));
                            arrayList.add(Float.valueOf(fArr2[0]));
                            arrayList.add(Float.valueOf(fArr2[1]));
                            arrayList.add(Float.valueOf(fArr2[2]));
                            arrayList.add(Float.valueOf(GlobalDefine.DEFAULT_AUTO_FILTER_VALUE));
                        }
                    }
                    i8++;
                    i5 = 4;
                    i6 = 107;
                }
            }
            i4++;
        }
        if (c3.a() != null) {
            ArrayList<i> p2 = c3.a().p();
            int i10 = 0;
            while (i10 < p2.size()) {
                float[] fArr3 = new float[4];
                int i11 = i10 * 4;
                fArr3[0] = c3.a().E().k[i11 + 0];
                fArr3[1] = c3.a().E().k[i11 + 1];
                fArr3[2] = c3.a().E().k[i11 + 2];
                fArr3[c2] = 1.0f;
                ArrayList<Integer> o2 = p2.get(i10).o();
                for (int i12 = 0; i12 < o2.size(); i12++) {
                    int intValue2 = o2.get(i12).intValue() * 4;
                    float[] fArr4 = {c3.a().E().k[intValue2 + 0], c3.a().E().k[intValue2 + 1], c3.a().E().k[intValue2 + 2], 0.0f};
                    if (i3 == 4) {
                        arrayList.add(Float.valueOf(fArr3[0]));
                        arrayList.add(Float.valueOf(fArr3[1]));
                        arrayList.add(Float.valueOf(fArr3[2]));
                        arrayList.add(Float.valueOf(1.0f));
                        arrayList.add(Float.valueOf(fArr4[0]));
                        arrayList.add(Float.valueOf(fArr4[1]));
                        arrayList.add(Float.valueOf(fArr4[2]));
                        arrayList.add(Float.valueOf(GlobalDefine.DEFAULT_AUTO_FILTER_VALUE));
                    } else {
                        arrayList.add(Float.valueOf(fArr3[0]));
                        arrayList.add(Float.valueOf(fArr3[1]));
                        arrayList.add(Float.valueOf(fArr3[2]));
                        arrayList.add(Float.valueOf(1.0f));
                        arrayList.add(Float.valueOf(fArr4[0]));
                        arrayList.add(Float.valueOf(fArr4[1]));
                        arrayList.add(Float.valueOf(fArr4[2]));
                        arrayList.add(Float.valueOf(GlobalDefine.DEFAULT_AUTO_FILTER_VALUE));
                    }
                }
                i10++;
                c2 = 3;
            }
        }
        float[] fArr5 = new float[arrayList.size()];
        for (int i13 = 0; i13 < fArr5.length; i13++) {
            fArr5[i13] = ((Float) arrayList.get(i13)).floatValue();
        }
        return fArr5;
    }

    public float[] m(int i2) {
        char c2;
        int i3 = i2;
        p c3 = c(i2);
        if (c3 == null || c3.E() == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList<i> p = c3.p();
        int i4 = 0;
        while (true) {
            c2 = 3;
            int i5 = 4;
            if (i4 >= p.size()) {
                break;
            }
            int i6 = 107;
            if (c3.a() == null || i4 <= 107) {
                int i7 = i4 * 4;
                float[] fArr = {c3.E().h[i7 + 0], c3.E().h[i7 + 1], c3.E().h[i7 + 2], 1.0f};
                ArrayList<Integer> o = p.get(i4).o();
                int i8 = 0;
                while (i8 < o.size()) {
                    int intValue = o.get(i8).intValue();
                    if (c3.a() == null || intValue <= i6) {
                        float[] fArr2 = new float[i5];
                        int i9 = intValue * 4;
                        fArr2[0] = c3.E().h[i9 + 0];
                        fArr2[1] = c3.E().h[i9 + 1];
                        fArr2[2] = c3.E().h[i9 + 2];
                        fArr2[3] = 0.0f;
                        if (i3 == 4) {
                            arrayList.add(Float.valueOf(fArr[0]));
                            arrayList.add(Float.valueOf(fArr[1]));
                            arrayList.add(Float.valueOf(fArr[2]));
                            arrayList.add(Float.valueOf(1.0f));
                            arrayList.add(Float.valueOf(fArr2[0]));
                            arrayList.add(Float.valueOf(fArr2[1]));
                            arrayList.add(Float.valueOf(fArr2[2]));
                            arrayList.add(Float.valueOf(GlobalDefine.DEFAULT_AUTO_FILTER_VALUE));
                        } else {
                            arrayList.add(Float.valueOf(fArr[0]));
                            arrayList.add(Float.valueOf(fArr[1]));
                            arrayList.add(Float.valueOf(fArr[2]));
                            arrayList.add(Float.valueOf(1.0f));
                            arrayList.add(Float.valueOf(fArr2[0]));
                            arrayList.add(Float.valueOf(fArr2[1]));
                            arrayList.add(Float.valueOf(fArr2[2]));
                            arrayList.add(Float.valueOf(GlobalDefine.DEFAULT_AUTO_FILTER_VALUE));
                        }
                    }
                    i8++;
                    i5 = 4;
                    i6 = 107;
                }
            }
            i4++;
        }
        if (c3.a() != null) {
            ArrayList<i> p2 = c3.a().p();
            int i10 = 0;
            while (i10 < p2.size()) {
                float[] fArr3 = new float[4];
                int i11 = i10 * 4;
                fArr3[0] = c3.a().E().h[i11 + 0];
                fArr3[1] = c3.a().E().h[i11 + 1];
                fArr3[2] = c3.a().E().h[i11 + 2];
                fArr3[c2] = 1.0f;
                ArrayList<Integer> o2 = p2.get(i10).o();
                for (int i12 = 0; i12 < o2.size(); i12++) {
                    int intValue2 = o2.get(i12).intValue() * 4;
                    float[] fArr4 = {c3.a().E().h[intValue2 + 0], c3.a().E().h[intValue2 + 1], c3.a().E().h[intValue2 + 2], 0.0f};
                    if (i3 == 4) {
                        arrayList.add(Float.valueOf(fArr3[0]));
                        arrayList.add(Float.valueOf(fArr3[1]));
                        arrayList.add(Float.valueOf(fArr3[2]));
                        arrayList.add(Float.valueOf(1.0f));
                        arrayList.add(Float.valueOf(fArr4[0]));
                        arrayList.add(Float.valueOf(fArr4[1]));
                        arrayList.add(Float.valueOf(fArr4[2]));
                        arrayList.add(Float.valueOf(GlobalDefine.DEFAULT_AUTO_FILTER_VALUE));
                    } else {
                        arrayList.add(Float.valueOf(fArr3[0]));
                        arrayList.add(Float.valueOf(fArr3[1]));
                        arrayList.add(Float.valueOf(fArr3[2]));
                        arrayList.add(Float.valueOf(1.0f));
                        arrayList.add(Float.valueOf(fArr4[0]));
                        arrayList.add(Float.valueOf(fArr4[1]));
                        arrayList.add(Float.valueOf(fArr4[2]));
                        arrayList.add(Float.valueOf(GlobalDefine.DEFAULT_AUTO_FILTER_VALUE));
                    }
                }
                i10++;
                c2 = 3;
            }
        }
        float[] fArr5 = new float[arrayList.size()];
        for (int i13 = 0; i13 < fArr5.length; i13++) {
            fArr5[i13] = ((Float) arrayList.get(i13)).floatValue();
        }
        return fArr5;
    }

    public int n(int i2) {
        if (this.f704a[i2].p() == null) {
            return 0;
        }
        return this.f704a[i2].p().size();
    }

    public float o(int i2) {
        return this.f704a[i2].E().g;
    }

    public void a(int i2, int i3, h.d dVar) {
        if (dVar == h.d.INNER && this.f705b[i3].f != null) {
            this.f705b[i3].f.d(i2);
        } else if (dVar == h.d.PANTS && this.f705b[i3].g != null) {
            this.f705b[i3].g.d(i2);
        } else if (dVar == h.d.ONEPIECE && this.f705b[i3].h != null) {
            this.f705b[i3].h.d(i2);
        } else if ((dVar == h.d.JACK || dVar == h.d.COAT) && this.f705b[i3].e != null) {
            this.f705b[i3].e.d(i2);
        }
    }
}
