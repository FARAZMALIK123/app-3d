package net.fxgear.customface;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;

/* compiled from: TextureUtil */
public class k {
    public static j a(Bitmap bitmap) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glBindTexture(3553, iArr[0]);
        GLUtils.texImage2D(3553, 0, bitmap, 0);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10240, 9729);
        j jVar = new j(3553, iArr[0]);
        jVar.a(bitmap.getWidth());
        jVar.b(bitmap.getHeight());
        return jVar;
    }
}
