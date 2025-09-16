package net.fxgear.customface;

import android.opengl.GLES20;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import net.fxgear.GlobalDefine;
import net.fxgear.customface.b;

/* compiled from: faceRenderer */
public class l {

    /* renamed from: a  reason: collision with root package name */
    private a f749a = new a();

    /* renamed from: b  reason: collision with root package name */
    private c f750b = new c();
    private b c = new b();
    private e d = new e();
    private f e = new f();
    private d f = new d();
    /* access modifiers changed from: private */
    public final float[] g = {-1.0f, -1.0f, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, 1.0f, -1.0f, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, -1.0f, 1.0f, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, 1.0f, 1.0f, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE};
    /* access modifiers changed from: private */
    public final float[] h = {GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, 1.0f, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, 1.0f, 1.0f, 1.0f};
    /* access modifiers changed from: private */
    public final short[] i = {0, 1, 2, 2, 1, 3};

    public a a() {
        return this.f749a;
    }

    public c b() {
        return this.f750b;
    }

    public b c() {
        return this.c;
    }

    public e d() {
        return this.d;
    }

    public d e() {
        return this.f;
    }

    public void f() {
        if (this.f749a != null) {
            this.f749a.c();
            this.f749a = null;
        }
        if (this.f750b != null) {
            this.f750b.b();
            this.f750b = null;
        }
        if (this.c != null) {
            this.c.b();
            this.c = null;
        }
        if (this.d != null) {
            this.d.b();
            this.d = null;
        }
        if (this.e != null) {
            this.e.a();
            this.e = null;
        }
        if (this.f != null) {
            this.f.b();
            this.f = null;
        }
    }

    /* compiled from: faceRenderer */
    public class a {

        /* renamed from: a  reason: collision with root package name */
        FloatBuffer f751a;

        /* renamed from: b  reason: collision with root package name */
        FloatBuffer f752b;
        ShortBuffer c;
        private int e;
        private final String f = "precision highp float;\nattribute vec4  a_position;\nattribute vec2  a_tex_coord;\nvarying   vec2  v_tex_coord;\nvoid main() {\n      v_tex_coord = a_tex_coord;\n      gl_Position = a_position;\n}\n";
        private final String g = "precision highp float;\nuniform sampler2D u_texture;\nuniform sampler2D u_mask;\nuniform int       u_masking;\nvarying vec2      v_tex_coord;\nvoid main()\n{\ngl_FragColor = vec4( texture2D(u_texture, v_tex_coord).rgb, 0.85 );\nif( u_masking > 0 && texture2D(u_mask, v_tex_coord).r > 0.0 ) discard;\n}\n";
        private int h = i.a("precision highp float;\nattribute vec4  a_position;\nattribute vec2  a_tex_coord;\nvarying   vec2  v_tex_coord;\nvoid main() {\n      v_tex_coord = a_tex_coord;\n      gl_Position = a_position;\n}\n", "precision highp float;\nuniform sampler2D u_texture;\nuniform sampler2D u_mask;\nuniform int       u_masking;\nvarying vec2      v_tex_coord;\nvoid main()\n{\ngl_FragColor = vec4( texture2D(u_texture, v_tex_coord).rgb, 0.85 );\nif( u_masking > 0 && texture2D(u_mask, v_tex_coord).r > 0.0 ) discard;\n}\n");
        private int i = GLES20.glGetAttribLocation(this.h, "a_position");
        private int j = GLES20.glGetAttribLocation(this.h, "a_tex_coord");
        private int k = GLES20.glGetUniformLocation(this.h, "u_texture");
        private int l = GLES20.glGetUniformLocation(this.h, "u_mask");
        private int m = GLES20.glGetUniformLocation(this.h, "u_masking");
        private j n;
        private j o;
        private int p = 0;

        public a() {
        }

        public void a(b.C0024b bVar) {
            c();
            this.e = bVar.d.length;
            this.f751a = ByteBuffer.allocateDirect(bVar.f725a.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            this.f751a.put(bVar.f725a).position(0);
            this.f752b = ByteBuffer.allocateDirect(bVar.c.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            this.f752b.put(bVar.c).position(0);
            this.c = ByteBuffer.allocateDirect(bVar.d.length * 2).order(ByteOrder.nativeOrder()).asShortBuffer();
            this.c.put(bVar.d).position(0);
        }

        public void a() {
            c();
            this.e = 6;
            this.f751a = ByteBuffer.allocateDirect(l.this.g.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            this.f751a.put(l.this.g).position(0);
            this.f752b = ByteBuffer.allocateDirect(l.this.h.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            this.f752b.put(l.this.h).position(0);
            this.c = ByteBuffer.allocateDirect(l.this.i.length * 2).order(ByteOrder.nativeOrder()).asShortBuffer();
            this.c.put(l.this.i).position(0);
        }

        public void a(j jVar, j jVar2, int i2) {
            this.n = jVar;
            this.o = jVar2;
            this.p = i2;
        }

        public void b() {
            GLES20.glUseProgram(this.h);
            GLES20.glEnableVertexAttribArray(this.i);
            GLES20.glEnableVertexAttribArray(this.j);
            GLES20.glVertexAttribPointer(this.i, 3, 5126, false, 0, this.f751a);
            GLES20.glVertexAttribPointer(this.j, 2, 5126, false, 0, this.f752b);
            GLES20.glUniform1i(this.m, this.p);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(this.n.b(), this.n.c());
            GLES20.glUniform1i(this.k, 0);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(this.o.b(), this.o.c());
            GLES20.glUniform1i(this.l, 1);
            GLES20.glDrawElements(4, this.e, 5123, this.c);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, 0);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, 0);
            GLES20.glDisableVertexAttribArray(this.i);
            GLES20.glDisableVertexAttribArray(this.j);
        }

        public void c() {
            if (this.f751a != null) {
                this.f751a.clear();
            }
            if (this.f752b != null) {
                this.f752b.clear();
            }
            if (this.c != null) {
                this.c.clear();
            }
        }
    }

    /* compiled from: faceRenderer */
    public class c {
        private j A;

        /* renamed from: a  reason: collision with root package name */
        FloatBuffer f755a;

        /* renamed from: b  reason: collision with root package name */
        FloatBuffer f756b;
        ShortBuffer c;
        float[] d = {GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, 1.0f};
        float e = GlobalDefine.DEFAULT_AUTO_FILTER_VALUE;
        private final String g = "precision highp float;\nattribute vec4 a_position;\nattribute vec2 a_tex_coord;\nvarying   vec2 v_tex_coord;\nvoid main() {\n      v_tex_coord = a_tex_coord;\n      gl_Position = a_position;\n}\n";
        private final String h = "precision highp float;\nuniform sampler2D u_source;\nuniform sampler2D u_target;\nuniform sampler2D u_face;\nuniform sampler2D u_mask;\nuniform sampler2D u_base;\nuniform sampler2D u_jaws;\nuniform sampler2D u_sharp;\nuniform float     u_sharp_sigma;\nuniform vec2      u_jaw_blend_range;\nvarying vec2 v_tex_coord;\nvoid main()\n{\nvec3  source = texture2D(u_source, v_tex_coord).rgb;\nvec3  target = texture2D(u_target, v_tex_coord).rgb;\nvec3  face   = texture2D(u_face, v_tex_coord).rgb;\nvec3  base   = texture2D(u_base, v_tex_coord).rgb;\nfloat mask   = texture2D(u_mask, v_tex_coord).r;\nfloat jaws   = texture2D(u_jaws, v_tex_coord).r;\nfloat sharp  = texture2D(u_sharp, v_tex_coord).r;\njaws = smoothstep(u_jaw_blend_range.x, u_jaw_blend_range.y, jaws);\nvec2 offset = vec2( 1.0/512.0 );\nint  isBoundary = 0;\nfor(int i=-2; i<=2; i++)\nfor(int j=-2; j<=2; j++)\nif( int(255.0*mask) != int(255.0*texture2D(u_mask, v_tex_coord + vec2(i,j)*offset).r) ) isBoundary = 1;\nvec3 color = vec3(1.0);\nif( isBoundary == 1 ) color = target;\nelse                  color = face + target - source;\nfloat diff = (face.r+face.g+face.b)/3.0;\nfloat w = 1.0 - exp( -diff*diff/(u_sharp_sigma*u_sharp_sigma) );\ncolor = (1.0-sharp)*color + w*sharp*color;\ncolor = jaws*color + (1.0-jaws)*base;\ngl_FragColor = vec4( color, 1.0);\n}\n";
        private int i;
        private int j;
        private int k;
        private int l;
        private int m;
        private int n;
        private int o;
        private int p;
        private int q;
        private int r;
        private int s;
        private int t;
        private j u;
        private j v;
        private j w;
        private j x;
        private j y;
        private j z;

        public c() {
            this.f755a = ByteBuffer.allocateDirect(l.this.g.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            this.f755a.put(l.this.g).position(0);
            this.f756b = ByteBuffer.allocateDirect(l.this.h.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            this.f756b.put(l.this.h).position(0);
            this.c = ByteBuffer.allocateDirect(l.this.i.length * 2).order(ByteOrder.nativeOrder()).asShortBuffer();
            this.c.put(l.this.i).position(0);
            this.i = i.a("precision highp float;\nattribute vec4 a_position;\nattribute vec2 a_tex_coord;\nvarying   vec2 v_tex_coord;\nvoid main() {\n      v_tex_coord = a_tex_coord;\n      gl_Position = a_position;\n}\n", "precision highp float;\nuniform sampler2D u_source;\nuniform sampler2D u_target;\nuniform sampler2D u_face;\nuniform sampler2D u_mask;\nuniform sampler2D u_base;\nuniform sampler2D u_jaws;\nuniform sampler2D u_sharp;\nuniform float     u_sharp_sigma;\nuniform vec2      u_jaw_blend_range;\nvarying vec2 v_tex_coord;\nvoid main()\n{\nvec3  source = texture2D(u_source, v_tex_coord).rgb;\nvec3  target = texture2D(u_target, v_tex_coord).rgb;\nvec3  face   = texture2D(u_face, v_tex_coord).rgb;\nvec3  base   = texture2D(u_base, v_tex_coord).rgb;\nfloat mask   = texture2D(u_mask, v_tex_coord).r;\nfloat jaws   = texture2D(u_jaws, v_tex_coord).r;\nfloat sharp  = texture2D(u_sharp, v_tex_coord).r;\njaws = smoothstep(u_jaw_blend_range.x, u_jaw_blend_range.y, jaws);\nvec2 offset = vec2( 1.0/512.0 );\nint  isBoundary = 0;\nfor(int i=-2; i<=2; i++)\nfor(int j=-2; j<=2; j++)\nif( int(255.0*mask) != int(255.0*texture2D(u_mask, v_tex_coord + vec2(i,j)*offset).r) ) isBoundary = 1;\nvec3 color = vec3(1.0);\nif( isBoundary == 1 ) color = target;\nelse                  color = face + target - source;\nfloat diff = (face.r+face.g+face.b)/3.0;\nfloat w = 1.0 - exp( -diff*diff/(u_sharp_sigma*u_sharp_sigma) );\ncolor = (1.0-sharp)*color + w*sharp*color;\ncolor = jaws*color + (1.0-jaws)*base;\ngl_FragColor = vec4( color, 1.0);\n}\n");
            this.j = GLES20.glGetAttribLocation(this.i, "a_position");
            this.k = GLES20.glGetAttribLocation(this.i, "a_tex_coord");
            this.l = GLES20.glGetUniformLocation(this.i, "u_source");
            this.m = GLES20.glGetUniformLocation(this.i, "u_target");
            this.n = GLES20.glGetUniformLocation(this.i, "u_face");
            this.o = GLES20.glGetUniformLocation(this.i, "u_mask");
            this.p = GLES20.glGetUniformLocation(this.i, "u_base");
            this.q = GLES20.glGetUniformLocation(this.i, "u_jaws");
            this.r = GLES20.glGetUniformLocation(this.i, "u_sharp");
            this.s = GLES20.glGetUniformLocation(this.i, "u_jaw_blend_range");
            this.t = GLES20.glGetUniformLocation(this.i, "u_sharp_sigma");
        }

        public void a(j jVar, j jVar2, j jVar3, j jVar4, j jVar5, j jVar6, j jVar7) {
            this.u = jVar;
            this.v = jVar2;
            this.w = jVar3;
            this.x = jVar4;
            this.y = jVar5;
            this.z = jVar6;
            this.A = jVar7;
        }

        public void a(float[] fArr, float f2) {
            this.d = fArr;
            this.e = f2;
        }

        public void a() {
            GLES20.glUseProgram(this.i);
            GLES20.glEnableVertexAttribArray(this.j);
            GLES20.glEnableVertexAttribArray(this.k);
            GLES20.glVertexAttribPointer(this.j, 3, 5126, false, 0, this.f755a);
            GLES20.glVertexAttribPointer(this.k, 2, 5126, false, 0, this.f756b);
            GLES20.glUniform1f(this.t, this.e);
            GLES20.glUniform2f(this.s, this.d[0], this.d[1]);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(this.u.b(), this.u.c());
            GLES20.glUniform1i(this.l, 0);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(this.v.b(), this.v.c());
            GLES20.glUniform1i(this.m, 1);
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(this.w.b(), this.w.c());
            GLES20.glUniform1i(this.n, 2);
            GLES20.glActiveTexture(33987);
            GLES20.glBindTexture(this.x.b(), this.x.c());
            GLES20.glUniform1i(this.o, 3);
            GLES20.glActiveTexture(33988);
            GLES20.glBindTexture(this.y.b(), this.y.c());
            GLES20.glUniform1i(this.p, 4);
            GLES20.glActiveTexture(33989);
            GLES20.glBindTexture(this.z.b(), this.z.c());
            GLES20.glUniform1i(this.q, 5);
            GLES20.glActiveTexture(33990);
            GLES20.glBindTexture(this.A.b(), this.A.c());
            GLES20.glUniform1i(this.r, 6);
            GLES20.glDrawElements(4, 6, 5123, this.c);
            GLES20.glActiveTexture(33990);
            GLES20.glBindTexture(3553, 0);
            GLES20.glActiveTexture(33989);
            GLES20.glBindTexture(3553, 0);
            GLES20.glActiveTexture(33988);
            GLES20.glBindTexture(3553, 0);
            GLES20.glActiveTexture(33987);
            GLES20.glBindTexture(3553, 0);
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(3553, 0);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, 0);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, 0);
            GLES20.glDisableVertexAttribArray(this.j);
            GLES20.glDisableVertexAttribArray(this.k);
        }

        public void b() {
            if (this.f755a != null) {
                this.f755a.clear();
            }
            if (this.f756b != null) {
                this.f756b.clear();
            }
            if (this.c != null) {
                this.c.clear();
            }
        }
    }

    /* compiled from: faceRenderer */
    public class d {

        /* renamed from: a  reason: collision with root package name */
        FloatBuffer f757a;

        /* renamed from: b  reason: collision with root package name */
        FloatBuffer f758b;
        ShortBuffer c;
        private final String e = "precision highp float;\nattribute vec4 a_position;\nattribute vec2 a_tex_coord;\nvarying   vec2 v_tex_coord;\nvoid main() {\n      v_tex_coord = a_tex_coord;\n      gl_Position = a_position;\n}\n";
        private final String f = "precision highp float;\nuniform sampler2D u_lows;\nuniform sampler2D u_face;\nuniform sampler2D u_base;\nuniform sampler2D u_outer_mask;\nuniform sampler2D u_inner_mask;\nvarying vec2 v_tex_coord;\nvoid main()\n{\nvec3  lows   = texture2D(u_lows, v_tex_coord).rgb;\nvec3  face   = texture2D(u_face, v_tex_coord).rgb;\nvec3  base   = texture2D(u_base, v_tex_coord).rgb;\nfloat outer_mask  = pow(texture2D(u_outer_mask, v_tex_coord).r, 1.0);\nfloat inner_mask  = pow(texture2D(u_inner_mask, v_tex_coord).r, 1.0);\nfloat offset = 1.0/64.0;\nint   kernel = 8;\nfloat sigma  = 2.0 * float(kernel*kernel);\nvec3  sum = vec3(0.0);\nvec2  pos = vec2(0.0);\nfloat div = 0.0;\nfor(int i=-kernel; i<=kernel; i++){ pos.x = v_tex_coord.x + float(i)*offset; \nfor(int j=-kernel; j<=kernel; j++)\n{\n    pos.y = v_tex_coord.y + float(j)*offset;\n    float d = float(i*i+j*j);\n    float w = exp( -d/sigma ) * smoothstep(0.6, 0.8, texture2D(u_outer_mask, pos).r);\n    sum += w * texture2D(u_lows, pos).rgb;\n    div += w;\n}}\nvec3 averaged_face = sum / div;\noffset = 1.0/1024.0;\nkernel = 3;\nsigma  = 2.0 * float(kernel*kernel);\nsum    = vec3(0.0);\ndiv    = 0.0;\nfloat sigma_s = 2.0 * 0.02 * 0.02;\nfor(int i=-kernel; i<=kernel; i++){ pos.x = v_tex_coord.x + float(i)*offset;for(int j=-kernel; j<=kernel; j++)\n{\n    pos.y = v_tex_coord.y + float(j)*offset;\n    vec3 n_color = texture2D(u_face, pos).rgb;\n    float d = float(i*i+j*j);\n    float s = length( face - n_color );\n    float w = exp( -d/sigma - s*s/sigma_s );\n    sum += w * n_color;\n    div += w;\n}}\nvec3 filtered_face = sum / div;\nfiltered_face = filtered_face * base / averaged_face;\nfiltered_face = smoothstep(vec3(0.12), vec3(1.2), filtered_face);\nfiltered_face = 0.98*vec3(1.0,0.95,1.0)*filtered_face + 0.02*base;\nfloat  blending_power  = 0.5;\nfloat  diff_magnitude  = length(filtered_face - base);\nif( filtered_face.r+filtered_face.g+filtered_face.b > base.r+base.g+base.b ) diff_magnitude = pow(diff_magnitude, 0.4);\nfloat  blending_weight = pow(diff_magnitude, blending_power) * pow(outer_mask, 1.0);\nvec3   blend_color = blending_weight*filtered_face + (1.0-blending_weight)*base;\nvec3   final_color = (1.0-outer_mask) * base + outer_mask * blend_color;\ngl_FragColor = vec4( final_color, 1.0);\n}\n";
        private int g;
        private int h;
        private int i;
        private int j;
        private int k;
        private int l;
        private int m;
        private int n;
        private j o;
        private j p;
        private j q;
        private j r;
        private j s;

        public d() {
            this.f757a = ByteBuffer.allocateDirect(l.this.g.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            this.f757a.put(l.this.g).position(0);
            this.f758b = ByteBuffer.allocateDirect(l.this.h.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            this.f758b.put(l.this.h).position(0);
            this.c = ByteBuffer.allocateDirect(l.this.i.length * 2).order(ByteOrder.nativeOrder()).asShortBuffer();
            this.c.put(l.this.i).position(0);
            this.g = i.a("precision highp float;\nattribute vec4 a_position;\nattribute vec2 a_tex_coord;\nvarying   vec2 v_tex_coord;\nvoid main() {\n      v_tex_coord = a_tex_coord;\n      gl_Position = a_position;\n}\n", "precision highp float;\nuniform sampler2D u_lows;\nuniform sampler2D u_face;\nuniform sampler2D u_base;\nuniform sampler2D u_outer_mask;\nuniform sampler2D u_inner_mask;\nvarying vec2 v_tex_coord;\nvoid main()\n{\nvec3  lows   = texture2D(u_lows, v_tex_coord).rgb;\nvec3  face   = texture2D(u_face, v_tex_coord).rgb;\nvec3  base   = texture2D(u_base, v_tex_coord).rgb;\nfloat outer_mask  = pow(texture2D(u_outer_mask, v_tex_coord).r, 1.0);\nfloat inner_mask  = pow(texture2D(u_inner_mask, v_tex_coord).r, 1.0);\nfloat offset = 1.0/64.0;\nint   kernel = 8;\nfloat sigma  = 2.0 * float(kernel*kernel);\nvec3  sum = vec3(0.0);\nvec2  pos = vec2(0.0);\nfloat div = 0.0;\nfor(int i=-kernel; i<=kernel; i++){ pos.x = v_tex_coord.x + float(i)*offset; \nfor(int j=-kernel; j<=kernel; j++)\n{\n    pos.y = v_tex_coord.y + float(j)*offset;\n    float d = float(i*i+j*j);\n    float w = exp( -d/sigma ) * smoothstep(0.6, 0.8, texture2D(u_outer_mask, pos).r);\n    sum += w * texture2D(u_lows, pos).rgb;\n    div += w;\n}}\nvec3 averaged_face = sum / div;\noffset = 1.0/1024.0;\nkernel = 3;\nsigma  = 2.0 * float(kernel*kernel);\nsum    = vec3(0.0);\ndiv    = 0.0;\nfloat sigma_s = 2.0 * 0.02 * 0.02;\nfor(int i=-kernel; i<=kernel; i++){ pos.x = v_tex_coord.x + float(i)*offset;for(int j=-kernel; j<=kernel; j++)\n{\n    pos.y = v_tex_coord.y + float(j)*offset;\n    vec3 n_color = texture2D(u_face, pos).rgb;\n    float d = float(i*i+j*j);\n    float s = length( face - n_color );\n    float w = exp( -d/sigma - s*s/sigma_s );\n    sum += w * n_color;\n    div += w;\n}}\nvec3 filtered_face = sum / div;\nfiltered_face = filtered_face * base / averaged_face;\nfiltered_face = smoothstep(vec3(0.12), vec3(1.2), filtered_face);\nfiltered_face = 0.98*vec3(1.0,0.95,1.0)*filtered_face + 0.02*base;\nfloat  blending_power  = 0.5;\nfloat  diff_magnitude  = length(filtered_face - base);\nif( filtered_face.r+filtered_face.g+filtered_face.b > base.r+base.g+base.b ) diff_magnitude = pow(diff_magnitude, 0.4);\nfloat  blending_weight = pow(diff_magnitude, blending_power) * pow(outer_mask, 1.0);\nvec3   blend_color = blending_weight*filtered_face + (1.0-blending_weight)*base;\nvec3   final_color = (1.0-outer_mask) * base + outer_mask * blend_color;\ngl_FragColor = vec4( final_color, 1.0);\n}\n");
            this.h = GLES20.glGetAttribLocation(this.g, "a_position");
            this.i = GLES20.glGetAttribLocation(this.g, "a_tex_coord");
            this.j = GLES20.glGetUniformLocation(this.g, "u_lows");
            this.k = GLES20.glGetUniformLocation(this.g, "u_face");
            this.l = GLES20.glGetUniformLocation(this.g, "u_base");
            this.m = GLES20.glGetUniformLocation(this.g, "u_outer_mask");
            this.n = GLES20.glGetUniformLocation(this.g, "u_inner_mask");
        }

        public void a(j jVar, j jVar2, j jVar3, j jVar4, j jVar5) {
            this.o = jVar;
            this.p = jVar2;
            this.q = jVar3;
            this.r = jVar4;
            this.s = jVar5;
        }

        public void a() {
            GLES20.glUseProgram(this.g);
            GLES20.glEnableVertexAttribArray(this.h);
            GLES20.glEnableVertexAttribArray(this.i);
            GLES20.glVertexAttribPointer(this.h, 3, 5126, false, 0, this.f757a);
            GLES20.glVertexAttribPointer(this.i, 2, 5126, false, 0, this.f758b);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(this.o.b(), this.o.c());
            GLES20.glUniform1i(this.j, 0);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(this.p.b(), this.p.c());
            GLES20.glUniform1i(this.k, 1);
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(this.q.b(), this.q.c());
            GLES20.glUniform1i(this.l, 2);
            GLES20.glActiveTexture(33987);
            GLES20.glBindTexture(this.r.b(), this.r.c());
            GLES20.glUniform1i(this.m, 3);
            GLES20.glActiveTexture(33988);
            GLES20.glBindTexture(this.s.b(), this.s.c());
            GLES20.glUniform1i(this.n, 4);
            GLES20.glDrawElements(4, 6, 5123, this.c);
            GLES20.glActiveTexture(33988);
            GLES20.glBindTexture(3553, 0);
            GLES20.glActiveTexture(33987);
            GLES20.glBindTexture(3553, 0);
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(3553, 0);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, 0);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, 0);
            GLES20.glDisableVertexAttribArray(this.h);
            GLES20.glDisableVertexAttribArray(this.i);
        }

        public void b() {
            if (this.f757a != null) {
                this.f757a.clear();
            }
            if (this.f758b != null) {
                this.f758b.clear();
            }
            if (this.c != null) {
                this.c.clear();
            }
        }
    }

    /* compiled from: faceRenderer */
    public class e {

        /* renamed from: a  reason: collision with root package name */
        FloatBuffer f759a;

        /* renamed from: b  reason: collision with root package name */
        FloatBuffer f760b;
        ShortBuffer c;
        private final String e = "precision highp float;\nattribute vec4 a_position;\nattribute vec2 a_tex_coord;\nvarying   vec2 v_tex_coord;\nvoid main() {\n      v_tex_coord = a_tex_coord;\n      gl_Position = a_position;\n}\n";
        private final String f = "precision highp float;\nuniform sampler2D u_face;\nuniform sampler2D u_mask;\nuniform float     u_kernel;\nuniform float     u_sigma;\nvarying vec2      v_tex_coord;\nvoid main()\n{\nint   kernel = int(u_kernel*texture2D(u_mask, v_tex_coord).r);\nfloat Od = 2.0*u_kernel*u_kernel;\nfloat Os = 2.0*(u_sigma*u_sigma);\nvec2  offset = vec2( 1.0/1024.0 );\nvec3  sum = vec3(0.0);\nfloat normalizer = 0.0;\nvec3 cv = texture2D(u_face, v_tex_coord).rgb;\nfor(int i=-kernel; i<=kernel; i++)\nfor(int j=-kernel; j<=kernel; j++)\n{\n   vec3  nv = texture2D(u_face, v_tex_coord + vec2(i,j)*offset).rgb;\n   float leng = length(vec2(i,j));\n   float diff = length( cv - nv );\n   float Wd = exp( -leng*leng/Od );\n   float Ws = exp( -diff*diff/Os );\n   normalizer += Wd*Ws;\n   sum += Wd*Ws * nv;\n}\ngl_FragColor = vec4( sum/normalizer, 1.0);\n}\n";
        private int g;
        private int h;
        private int i;
        private int j;
        private int k;
        private int l;
        private int m;
        private j n;
        private j o;
        private float p;
        private float q;

        public e() {
            this.f759a = ByteBuffer.allocateDirect(l.this.g.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            this.f759a.put(l.this.g).position(0);
            this.f760b = ByteBuffer.allocateDirect(l.this.h.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            this.f760b.put(l.this.h).position(0);
            this.c = ByteBuffer.allocateDirect(l.this.i.length * 2).order(ByteOrder.nativeOrder()).asShortBuffer();
            this.c.put(l.this.i).position(0);
            this.g = i.a("precision highp float;\nattribute vec4 a_position;\nattribute vec2 a_tex_coord;\nvarying   vec2 v_tex_coord;\nvoid main() {\n      v_tex_coord = a_tex_coord;\n      gl_Position = a_position;\n}\n", "precision highp float;\nuniform sampler2D u_face;\nuniform sampler2D u_mask;\nuniform float     u_kernel;\nuniform float     u_sigma;\nvarying vec2      v_tex_coord;\nvoid main()\n{\nint   kernel = int(u_kernel*texture2D(u_mask, v_tex_coord).r);\nfloat Od = 2.0*u_kernel*u_kernel;\nfloat Os = 2.0*(u_sigma*u_sigma);\nvec2  offset = vec2( 1.0/1024.0 );\nvec3  sum = vec3(0.0);\nfloat normalizer = 0.0;\nvec3 cv = texture2D(u_face, v_tex_coord).rgb;\nfor(int i=-kernel; i<=kernel; i++)\nfor(int j=-kernel; j<=kernel; j++)\n{\n   vec3  nv = texture2D(u_face, v_tex_coord + vec2(i,j)*offset).rgb;\n   float leng = length(vec2(i,j));\n   float diff = length( cv - nv );\n   float Wd = exp( -leng*leng/Od );\n   float Ws = exp( -diff*diff/Os );\n   normalizer += Wd*Ws;\n   sum += Wd*Ws * nv;\n}\ngl_FragColor = vec4( sum/normalizer, 1.0);\n}\n");
            this.h = GLES20.glGetAttribLocation(this.g, "a_position");
            this.i = GLES20.glGetAttribLocation(this.g, "a_tex_coord");
            this.j = GLES20.glGetUniformLocation(this.g, "u_face");
            this.k = GLES20.glGetUniformLocation(this.g, "u_mask");
            this.l = GLES20.glGetUniformLocation(this.g, "u_kernel");
            this.m = GLES20.glGetUniformLocation(this.g, "u_sigma");
        }

        public void a(j jVar, j jVar2) {
            this.n = jVar;
            this.o = jVar2;
        }

        public void a(float f2, float f3) {
            this.p = f2;
            this.q = f3;
        }

        public void a() {
            GLES20.glUseProgram(this.g);
            GLES20.glEnableVertexAttribArray(this.h);
            GLES20.glEnableVertexAttribArray(this.i);
            GLES20.glVertexAttribPointer(this.h, 3, 5126, false, 0, this.f759a);
            GLES20.glVertexAttribPointer(this.i, 2, 5126, false, 0, this.f760b);
            GLES20.glUniform1f(this.l, this.p);
            GLES20.glUniform1f(this.m, this.q);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(this.n.b(), this.n.c());
            GLES20.glUniform1i(this.j, 0);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(this.o.b(), this.o.c());
            GLES20.glUniform1i(this.k, 1);
            GLES20.glDrawElements(4, 6, 5123, this.c);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, 0);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, 0);
            GLES20.glDisableVertexAttribArray(this.h);
            GLES20.glDisableVertexAttribArray(this.i);
        }

        public void b() {
            if (this.f759a != null) {
                this.f759a.clear();
            }
            if (this.f760b != null) {
                this.f760b.clear();
            }
            if (this.c != null) {
                this.c.clear();
            }
        }
    }

    /* compiled from: faceRenderer */
    public class f {

        /* renamed from: a  reason: collision with root package name */
        FloatBuffer f761a;

        /* renamed from: b  reason: collision with root package name */
        FloatBuffer f762b;
        ShortBuffer c;
        private final String e = "precision highp float;\nattribute vec4 a_position;\nattribute vec2 a_tex_coord;\nvarying   vec2 v_tex_coord;\nvoid main() {\n      v_tex_coord = a_tex_coord;\n      gl_Position = a_position;\n}\n";
        private final String f = "precision highp float;\nuniform sampler2D u_image;\nuniform vec3      u_tone;\nvarying vec2      v_tex_coord;\nvoid main()\n{\nvec3 color = texture2D(u_image, v_tex_coord).rgb;\nfloat luminanceOld = (color.r + color.g + color.b)/3.0;\ncolor *= u_tone;\nfloat luminanceNew = (color.r + color.g + color.b)/3.0;\ncolor *= luminanceOld/luminanceNew;\ngl_FragColor = vec4( color, 1.0);\n}\n";
        private int g;
        private int h;
        private int i;
        private int j;
        private int k;
        private float[] l = {GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE};

        public f() {
            this.f761a = ByteBuffer.allocateDirect(l.this.g.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            this.f761a.put(l.this.g).position(0);
            this.f762b = ByteBuffer.allocateDirect(l.this.h.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            this.f762b.put(l.this.h).position(0);
            this.c = ByteBuffer.allocateDirect(l.this.i.length * 2).order(ByteOrder.nativeOrder()).asShortBuffer();
            this.c.put(l.this.i).position(0);
            this.g = i.a("precision highp float;\nattribute vec4 a_position;\nattribute vec2 a_tex_coord;\nvarying   vec2 v_tex_coord;\nvoid main() {\n      v_tex_coord = a_tex_coord;\n      gl_Position = a_position;\n}\n", "precision highp float;\nuniform sampler2D u_image;\nuniform vec3      u_tone;\nvarying vec2      v_tex_coord;\nvoid main()\n{\nvec3 color = texture2D(u_image, v_tex_coord).rgb;\nfloat luminanceOld = (color.r + color.g + color.b)/3.0;\ncolor *= u_tone;\nfloat luminanceNew = (color.r + color.g + color.b)/3.0;\ncolor *= luminanceOld/luminanceNew;\ngl_FragColor = vec4( color, 1.0);\n}\n");
            this.h = GLES20.glGetAttribLocation(this.g, "a_position");
            this.i = GLES20.glGetAttribLocation(this.g, "a_tex_coord");
            this.j = GLES20.glGetUniformLocation(this.g, "u_image");
            this.k = GLES20.glGetUniformLocation(this.g, "u_tone");
        }

        public void a() {
            if (this.f761a != null) {
                this.f761a.clear();
            }
            if (this.f762b != null) {
                this.f762b.clear();
            }
            if (this.c != null) {
                this.c.clear();
            }
        }
    }

    /* compiled from: faceRenderer */
    public class b {

        /* renamed from: a  reason: collision with root package name */
        FloatBuffer f753a;

        /* renamed from: b  reason: collision with root package name */
        ShortBuffer f754b;
        private int d;
        private final String e = "precision highp float;\nattribute vec4  a_position;\nvoid main() { gl_Position = a_position; }\n";
        private final String f = "precision highp float;\nvoid main()\n{ gl_FragColor = vec4(1.0); }\n";
        private int g = i.a("precision highp float;\nattribute vec4  a_position;\nvoid main() { gl_Position = a_position; }\n", "precision highp float;\nvoid main()\n{ gl_FragColor = vec4(1.0); }\n");
        private int h = GLES20.glGetAttribLocation(this.g, "a_position");

        public b() {
        }

        public void a(b.C0024b bVar) {
            b();
            this.d = bVar.d.length;
            this.f753a = ByteBuffer.allocateDirect(bVar.f725a.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            this.f753a.put(bVar.f725a).position(0);
            this.f754b = ByteBuffer.allocateDirect(bVar.d.length * 2).order(ByteOrder.nativeOrder()).asShortBuffer();
            this.f754b.put(bVar.d).position(0);
        }

        public void a() {
            GLES20.glUseProgram(this.g);
            GLES20.glEnableVertexAttribArray(this.h);
            GLES20.glVertexAttribPointer(this.h, 3, 5126, false, 0, this.f753a);
            GLES20.glDrawElements(4, this.d, 5123, this.f754b);
            GLES20.glDisableVertexAttribArray(this.h);
        }

        public void b() {
            if (this.f753a != null) {
                this.f753a.clear();
            }
            if (this.f754b != null) {
                this.f754b.clear();
            }
        }
    }
}
