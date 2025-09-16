package net.fxgear.customface;

import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.util.Log;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import net.fxgear.GlobalDefine;
import net.fxgear.fittingview.data.FittingFaceData;

/* compiled from: Renderer */
public class h implements GLSurfaceView.Renderer {

    /* renamed from: a  reason: collision with root package name */
    private final String f745a = "VideoRender";

    /* renamed from: b  reason: collision with root package name */
    private int f746b;
    private int c;
    private Context d;
    private g e;
    private g f;
    private a g;
    private f h;
    private c i;
    private e j;
    private float[] k;
    private int l = 0;
    private j m;

    public h(Context context) {
        this.d = context;
    }

    public void a(a aVar, f fVar, c cVar, e eVar) {
        this.g = aVar;
        this.h = fVar;
        this.i = cVar;
        this.j = eVar;
    }

    public void a() {
        this.k = new float[63];
        float f2 = d.v[0];
        float f3 = d.v[1];
        this.f = new g(21);
        f fVar = this.h;
        float[] b2 = f.b();
        for (int i2 = 0; i2 < 21; i2++) {
            int i3 = i2 * 3;
            int i4 = i2 * 2;
            this.k[i3 + 0] = ((b2[i4 + 0] / f2) - 0.5f) * 2.0f;
            this.k[i3 + 1] = ((b2[i4 + 1] / f3) - 0.5f) * 2.0f;
            this.k[i3 + 2] = 0.0f;
        }
        this.f.a(this.k);
        this.f.a(1.0f, 1.0f, 1.0f);
        this.e = new g(21);
        float[] b3 = this.i.b(d.F);
        for (int i5 = 0; i5 < 21; i5++) {
            int i6 = i5 * 3;
            int i7 = i5 * 2;
            this.k[i6 + 0] = ((b3[i7 + 0] / f2) - 0.5f) * 2.0f;
            this.k[i6 + 1] = ((b3[i7 + 1] / f3) - 0.5f) * 2.0f;
            this.k[i6 + 2] = 0.0f;
        }
        this.e.a(this.k);
        this.e.a(1.0f, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE);
    }

    public void onDrawFrame(GL10 gl10) {
        if (this.l == 1) {
            this.i.a(FittingFaceData.a.FEMALE, 1);
            this.j.a(this.m, this.i.c(d.F));
            a();
            this.l = 2;
        }
        GLES20.glViewport(0, 0, this.f746b, this.f746b);
        GLES20.glClearColor(GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, 1.0f);
        GLES20.glClear(16640);
        if (this.l == 2) {
            GLES20.glDisable(2929);
            GLES20.glDisable(2884);
            GLES20.glEnable(3042);
            GLES20.glBlendFunc(770, 771);
            this.f.a();
            this.e.a();
            GLES20.glEnable(2929);
            GLES20.glEnable(2884);
            GLES20.glCullFace(1028);
        }
    }

    public void onSurfaceChanged(GL10 gl10, int i2, int i3) {
        Log.i("VideoRender", "[c] onSurfaceChanged()+ width:" + i2 + ", height:" + i3);
        this.f746b = i2;
        this.c = i3;
    }

    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        b();
    }

    public void b() {
        this.m = k.a(this.h.c());
        this.j.a();
        this.j.d();
    }

    public boolean a(FittingFaceData.a aVar, int i2) {
        if (!this.i.a(aVar, i2)) {
            Log.e("VideoRender", "[c] ERROR: generateCustomFace - createCustomMesh() return false");
            return false;
        }
        this.j.b(this.m, this.i.c(d.F));
        return true;
    }

    public void c() {
        this.k = null;
        if (this.m != null) {
            this.m.a();
            this.m = null;
        }
    }
}
