package net.fxgear.customface;

import android.opengl.GLES20;

/* compiled from: ShaderUtil */
public class i {
    public static int a(String str, String str2) {
        int glCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(glCreateProgram, a(str, 35633));
        GLES20.glAttachShader(glCreateProgram, a(str2, 35632));
        GLES20.glLinkProgram(glCreateProgram);
        return glCreateProgram;
    }

    private static int a(String str, int i) {
        int glCreateShader = GLES20.glCreateShader(i);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return glCreateShader;
        }
        throw new AssertionError("Shader compilation failed");
    }
}
