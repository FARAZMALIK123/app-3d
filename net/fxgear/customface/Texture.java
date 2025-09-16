package net.fxgear.customface;

import android.opengl.GLES20;

/* compiled from: Texture */
public class j {

    /* renamed from: a  reason: collision with root package name */
    private int f747a;

    /* renamed from: b  reason: collision with root package name */
    private int f748b;
    private int c;
    private int d;

    public j(int i, int i2) {
        this.f747a = i;
        this.f748b = i2;
    }

    public final void a() {
        GLES20.glDeleteTextures(1, new int[]{this.f748b}, 0);
    }

    public final int b() {
        return this.f747a;
    }

    public final int c() {
        return this.f748b;
    }

    public void a(int i) {
        this.c = i;
    }

    public void b(int i) {
        this.d = i;
    }
}
