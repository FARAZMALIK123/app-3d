package net.fxgear.customface;

import android.opengl.GLES20;
import android.opengl.Matrix;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* compiled from: PointRender */
public class g {

    /* renamed from: a  reason: collision with root package name */
    private float[] f743a = new float[16];

    /* renamed from: b  reason: collision with root package name */
    private final String f744b = "precision highp float;\nattribute vec4 a_position;\nattribute vec4 a_color;\nuniform   mat4 u_mvp;\nvarying   vec3 v_color;\nvoid main() {\n      gl_PointSize = 10.0;\n      v_color = a_color.rgb;\n      gl_Position = u_mvp * a_position;\n}\n";
    private final String c = "precision highp float;\nvarying   vec3 v_color;\nvoid main()\n{\n  gl_FragColor = vec4(v_color, 1.0);\n}\n";
    private int d;
    private int e;
    private int f;
    private int g;
    private FloatBuffer h;
    private FloatBuffer i;
    private int j = 4;
    private int k;

    public g(int i2) {
        this.k = i2;
        this.d = i.a("precision highp float;\nattribute vec4 a_position;\nattribute vec4 a_color;\nuniform   mat4 u_mvp;\nvarying   vec3 v_color;\nvoid main() {\n      gl_PointSize = 10.0;\n      v_color = a_color.rgb;\n      gl_Position = u_mvp * a_position;\n}\n", "precision highp float;\nvarying   vec3 v_color;\nvoid main()\n{\n  gl_FragColor = vec4(v_color, 1.0);\n}\n");
        this.e = GLES20.glGetAttribLocation(this.d, "a_position");
        this.f = GLES20.glGetAttribLocation(this.d, "a_color");
        this.g = GLES20.glGetUniformLocation(this.d, "u_mvp");
        this.h = ByteBuffer.allocateDirect(this.k * 3 * this.j).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.i = ByteBuffer.allocateDirect(this.k * 3 * this.j).order(ByteOrder.nativeOrder()).asFloatBuffer();
        for (int i3 = 0; i3 < this.k * 3; i3++) {
            this.i.put(i3, 1.0f);
        }
    }

    public void a(float[] fArr) {
        this.h.put(fArr).position(0);
    }

    public void a(float f2, float f3, float f4) {
        for (int i2 = 0; i2 < this.k; i2++) {
            int i3 = i2 * 3;
            this.i.put(i3 + 0, f2);
            this.i.put(i3 + 1, f3);
            this.i.put(i3 + 2, f4);
        }
    }

    public void a() {
        Matrix.setIdentityM(this.f743a, 0);
        GLES20.glUseProgram(this.d);
        GLES20.glUniformMatrix4fv(this.g, 1, false, this.f743a, 0);
        GLES20.glEnableVertexAttribArray(this.e);
        GLES20.glVertexAttribPointer(this.e, 3, 5126, false, 0, this.h);
        GLES20.glEnableVertexAttribArray(this.f);
        GLES20.glVertexAttribPointer(this.f, 3, 5126, false, 0, this.i);
        GLES20.glDrawArrays(0, 0, this.k);
        GLES20.glDisableVertexAttribArray(this.e);
    }
}
