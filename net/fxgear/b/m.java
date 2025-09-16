package net.fxgear.b;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Log;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import javax.microedition.khronos.opengles.GL10;
import net.fxgear.GlobalDefine;
import net.fxgear.b.h;
import net.fxgear.fittingview.qlSolver;
import net.fxgear.util.FXUtil;

/* compiled from: FXRenderer */
public class m {
    private FloatBuffer A;
    private FloatBuffer B;
    private int C = -1;
    private int D = -1;
    private int E = 0;
    private long F = 0;
    private double G = -1.0d;
    private int H;
    private int I;
    private int J;
    private int K;
    private int[] L = new int[this.v.length];
    private int M;
    private final int N = 0;
    private final int O = 1;
    private final int P = 2;
    private final int Q = 3;
    private final int R = 4;
    private final int S = 5;
    private final int T = 6;
    private final int U = 7;
    private final int V = 8;
    private final int W = 9;
    private final int X = 10;
    private final int Y = 11;
    private float Z = GlobalDefine.DEFAULT_AUTO_FILTER_VALUE;

    /* renamed from: a  reason: collision with root package name */
    float[] f701a = new float[16];
    private int aA = -1;
    private int aB = -1;
    private int aC = -1;
    private int aD = -1;
    private int aE = -1;
    private int aF = -1;
    private int aG = -1;
    private int aH = -1;
    private int aI = -1;
    private int aJ = -1;
    private int aK = -1;
    private int aL = -1;
    private int aM = -1;
    private int aN = -1;
    private int aO = -1;
    private int aP = -1;
    private int aQ = -1;
    private int aR = -1;
    private int aS = -1;
    private int aT = -1;
    private int aU = -1;
    private int aV = -1;
    private int aW = -1;
    private int aX = -1;
    private int aY = -1;
    private int aZ = -1;
    private float aa = GlobalDefine.DEFAULT_AUTO_FILTER_VALUE;
    private float ab = GlobalDefine.DEFAULT_AUTO_FILTER_VALUE;
    private float ac = 200.0f;
    private int ad = 0;
    private int ae = -1;
    private final float af = 15.0f;
    private float ag = GlobalDefine.DEFAULT_AUTO_FILTER_VALUE;
    private float ah = GlobalDefine.DEFAULT_AUTO_FILTER_VALUE;
    private float ai = 1.0f;
    private float aj = GlobalDefine.DEFAULT_AUTO_FILTER_VALUE;
    private final float ak = -1000.0f;
    private final float al = 1000.0f;
    private final float am = GlobalDefine.DEFAULT_AUTO_FILTER_VALUE;
    private final float an = 199.5f;
    private final float ao = 205.0f;
    private final float ap = 215.0f;
    private final float aq = 200.5f;
    private final float ar = 225.0f;
    private final float as = 1000.0f;
    private h.e at = h.e.AVATAR;
    private int au = 0;
    private float av = GlobalDefine.DEFAULT_AUTO_FILTER_VALUE;
    private float[] aw = {1.0f, 1.0f, 1.0f, 1.0f};
    private float[] ax = {GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, 1.0f, 1.0f, 1.0f};
    private int ay = -1;
    private int az = -1;

    /* renamed from: b  reason: collision with root package name */
    float[] f702b = new float[16];
    private int[] bA = new int[this.v.length];
    private int[] bB = new int[this.v.length];
    private int[] bC = new int[this.v.length];
    private int[] bD = new int[this.v.length];
    private int[] bE = new int[this.v.length];
    private final float bF = 0.3f;
    private Rect bG = new Rect();
    private qlSolver bH = null;
    private int ba = -1;
    private int bb = -1;
    private int bc = -1;
    private int bd = -1;
    private int be = -1;
    private int bf = -1;
    private int bg = -1;
    private int bh = -1;
    private int bi = -1;
    private int bj = -1;
    private int bk = -1;
    private int bl = -1;
    private int bm = -1;
    private int bn = -1;
    private int[] bo = new int[this.v.length];
    private int[] bp = new int[this.v.length];
    private int[] bq = new int[this.v.length];
    private int[] br = new int[this.v.length];
    private int[] bs = new int[this.v.length];
    private int[] bt = new int[this.v.length];
    private int[] bu = new int[this.v.length];
    private int[] bv = new int[this.v.length];
    private int[] bw = new int[this.v.length];
    private int[] bx = new int[this.v.length];
    private int[] by = new int[this.v.length];
    private int[] bz = new int[this.v.length];
    float[] c = {0.9f, 0.9f, 0.9f, 0.9f};
    float[] d = new float[16];
    int e = 75;
    float f = 1.0f;
    float g = 1.0f;
    float h = 1.0f;
    final float i = 15.0f;
    float[] j = new float[344];
    float[] k = new float[344];
    boolean l = false;
    private final String m = "precision lowp float; \nuniform mat4   uMVPMatrix;\nattribute vec4 aPosition;\nattribute vec2 a_tex_coord;\nvarying vec2   v_tex_coord;\nuniform float  uXScale; \nvoid main() \n{ \n   v_tex_coord = vec2(a_tex_coord.x, 1.0 - a_tex_coord.y); \n   gl_Position = uMVPMatrix * aPosition; \n   gl_Position.x *= uXScale; \n} \n";
    private final String n = "#extension GL_OES_EGL_image_external : require \nprecision lowp float; \nuniform samplerExternalOES sTexture; \nvarying vec2  v_tex_coord; \nvoid main() \n{ \n   gl_FragColor = texture2D(sTexture, v_tex_coord); \n} \n";
    private final String o = "precision lowp float; \nuniform mat4   uMVPMatrix; \nattribute vec4 aPosition; \nattribute vec2 a_tex_coord; \nvarying vec2   v_tex_coord; \nvoid main() \n{ \n   v_tex_coord = vec2(a_tex_coord.x, 1.0 - a_tex_coord.y); \n   gl_Position = uMVPMatrix * aPosition; \n} \n";
    private final String p = "precision lowp float; \nuniform sampler2D sTexture; \nvarying vec2  v_tex_coord; \nvoid main() \n{ \n   gl_FragColor = texture2D(sTexture, v_tex_coord); \n} \n ";
    private final String q = "precision highp float; \nuniform mat4   uMVPMatrix; \nuniform mat4   uROTMatrix; \nuniform vec4   uRealDQ[90]; \nuniform vec4   uDualDQ[90]; \nattribute vec4 aBoneWeight; \nattribute vec4 aBoneIndex; \nattribute vec2 aPartIndex; \nattribute vec4 aPosition; \nattribute vec2 aTexCoord; \nattribute vec3 aNormal; \nattribute float aStrain; \nattribute float aPressure; \nvarying float vStrain;varying float vPressure;varying vec2   vTexCoord; \nvarying vec2   vPart; \nuniform float  uYTrans; \nuniform float  uXTrans; \nuniform float  uXScale; \nuniform float  uHeadScale; \nuniform vec3   uHeadJointPos; \nuniform int    uHeadJointIndex; \nuniform vec2   uImageTrans; \nvoid main() \n{ \n   vec4 blendRealDQ = vec4(0.0); \n   vec4 blendDualDQ = vec4(0.0); \n   float neckScale = 0.0; \n   float neckScaleValue = 1.0; \n   if(int(aBoneIndex.x) == uHeadJointIndex) { neckScaleValue += (uHeadScale-1.0)*aBoneWeight.x; neckScale = 1.0;} \n   if(int(aBoneIndex.y) == uHeadJointIndex) { neckScaleValue += (uHeadScale-1.0)*aBoneWeight.y; neckScale = 1.0;} \n   if(int(aBoneIndex.z) == uHeadJointIndex) { neckScaleValue += (uHeadScale-1.0)*aBoneWeight.z; neckScale = 1.0;} \n   if(int(aBoneIndex.w) == uHeadJointIndex) { neckScaleValue += (uHeadScale-1.0)*aBoneWeight.w; neckScale = 1.0;} \n   blendRealDQ += aBoneWeight.x * uRealDQ[int(aBoneIndex.x)]; \n   blendRealDQ += aBoneWeight.y * uRealDQ[int(aBoneIndex.y)]; \n   blendRealDQ += aBoneWeight.z * uRealDQ[int(aBoneIndex.z)]; \n   blendRealDQ += aBoneWeight.w * uRealDQ[int(aBoneIndex.w)]; \n   blendDualDQ += aBoneWeight.x * uDualDQ[int(aBoneIndex.x)]; \n   blendDualDQ += aBoneWeight.y * uDualDQ[int(aBoneIndex.y)]; \n   blendDualDQ += aBoneWeight.z * uDualDQ[int(aBoneIndex.z)]; \n   blendDualDQ += aBoneWeight.w * uDualDQ[int(aBoneIndex.w)]; \n   float len = length(blendRealDQ); \n   blendRealDQ /= len; \n   blendDualDQ /= len; \n   vec3 pos = aPosition.xyz; \n   pos.y += uYTrans; \n   pos.x += sign(pos.x)*uXTrans;\n   if(neckScale > 0.5 && neckScaleValue != 1.0) {pos -= uHeadJointPos; pos *= neckScaleValue; pos += uHeadJointPos;} \n   pos = pos.xyz + 2.0*cross(blendRealDQ.xyz, cross(blendRealDQ.xyz, pos.xyz) + blendRealDQ.w*pos.xyz); \n   pos += 2.0*(blendRealDQ.w*blendDualDQ.xyz - blendDualDQ.w*blendRealDQ.xyz + cross(blendRealDQ.xyz, blendDualDQ.xyz)); \n   gl_Position = uMVPMatrix * vec4(pos, 1.0); \n   vTexCoord = vec2(aTexCoord.x, 1.0 - aTexCoord.y); \n   vPart = aPartIndex; \n   vStrain = 10.0*aStrain;\n   vPressure = 10.0*aPressure;\n   gl_Position.x *= uXScale;\n   gl_Position.xy += uImageTrans;\n} \n";
    private final String r = "precision lowp float; \nuniform int        uStrainMode;\nuniform vec3       uMaterial; \nuniform vec3       uTone; \nuniform sampler2D  sTexture; \nuniform sampler2D  sTextureHighlight; \nuniform float      uArmFilterMin; \nuniform float      uArmFilterMax; \nuniform float      uShoulderLengthMin; \nuniform float      uShoulderLengthMax; \nuniform int        uHighlightMode; \nuniform int        uDrawPart; \nuniform vec3       uTensionColor; \nuniform vec3       uPressureColor; \nvarying vec2       vTexCoord; \nvarying vec2       vPart; \nvarying float       vStrain;varying float       vPressure;void main() \n{ \n   { \n       if(vPart.r > uArmFilterMax || vPart.r < uArmFilterMin) discard;\n       if(uDrawPart == 1 && vPart.r > 199.5) discard; \n       if(abs(vPart.g) > uShoulderLengthMax || abs(vPart.g) < uShoulderLengthMin) \n       { \n           if(uDrawPart == 1) discard; \n           if(uDrawPart == 2 && vPart.r < 199.5) discard; \n       } \n   } \n   vec4 mainColor = texture2D(sTexture, vTexCoord); \n   if(mainColor.a < 0.5) discard; \n   if(uStrainMode==0)\n   {\n   float mainLumi = (mainColor.r + mainColor.g + mainColor.b)/3.0; \n   mainColor.rgb *= uTone; \n   float tonedLumi = (mainColor.r + mainColor.g + mainColor.b)/3.0; \n   mainColor.rgb *= mainLumi/tonedLumi; \n   gl_FragColor = mainColor; \n   if(uHighlightMode == 1) \n   { \n       vec4 colorMask = texture2D(sTextureHighlight, vTexCoord); \n       gl_FragColor.rgb += colorMask.a*colorMask.rgb; \n   } \n   } else if(uStrainMode==1)\n   {\n   gl_FragColor = vec4((1.0-vStrain)*mainColor.rgb + vStrain*uTensionColor, mainColor.a*0.7); \n   } else if(uStrainMode==2)\n   {\n   gl_FragColor = vec4((1.0-vPressure)*mainColor.rgb + vPressure*uPressureColor, mainColor.a*0.7); \n   }\n} \n";
    private final String s = "precision highp float; \nuniform mat4   uMVPMatrix; \nuniform mat4   uROTMatrix; \nuniform vec4   uRealDQ[90]; \nuniform vec4   uDualDQ[90]; \nattribute vec4 aBoneWeight; \nattribute vec4 aBoneIndex; \nattribute vec4 aPosition; \nattribute vec2 aTexCoord; \nattribute vec3 aNormal; \nvarying vec2   vTexCoord; \nuniform float  uYTrans; \nuniform float  uHeadScale; \nuniform vec3   uHeadJointPos; \nuniform vec2   uImageTrans; \nvoid main() \n{ \n   vec4 blendRealDQ = vec4(0.0); \n   vec4 blendDualDQ = vec4(0.0); \n   float neckScale = 0.0; \n   float neckScaleValue = uHeadScale; \n   blendRealDQ += aBoneWeight.x * uRealDQ[int(aBoneIndex.x)]; \n   blendRealDQ += aBoneWeight.y * uRealDQ[int(aBoneIndex.y)]; \n   blendRealDQ += aBoneWeight.z * uRealDQ[int(aBoneIndex.z)]; \n   blendRealDQ += aBoneWeight.w * uRealDQ[int(aBoneIndex.w)]; \n   blendDualDQ += aBoneWeight.x * uDualDQ[int(aBoneIndex.x)]; \n   blendDualDQ += aBoneWeight.y * uDualDQ[int(aBoneIndex.y)]; \n   blendDualDQ += aBoneWeight.z * uDualDQ[int(aBoneIndex.z)]; \n   blendDualDQ += aBoneWeight.w * uDualDQ[int(aBoneIndex.w)]; \n   float len = length(blendRealDQ); \n   blendRealDQ /= len; \n   blendDualDQ /= len; \n   vec3 pos = aPosition.xyz; \n   pos.y += uYTrans; \n   pos -= uHeadJointPos; pos *= neckScaleValue; pos += uHeadJointPos; \n   pos = pos.xyz + 2.0*cross(blendRealDQ.xyz, cross(blendRealDQ.xyz, pos.xyz) + blendRealDQ.w*pos.xyz); \n   pos += 2.0*(blendRealDQ.w*blendDualDQ.xyz - blendDualDQ.w*blendRealDQ.xyz + cross(blendRealDQ.xyz, blendDualDQ.xyz)); \n   gl_Position = uMVPMatrix * vec4(pos, 1.0); \n   vTexCoord = vec2(aTexCoord.x, 1.0 - aTexCoord.y); \n   gl_Position.xy += uImageTrans;\n} \n";
    private final String t = "precision lowp float; \nconst vec3 cAmbient = vec3(0.1, 0.1, 0.1); \nconst vec3 cColor = vec3(0.7, 0.7, 0.7); \nconst vec3 cEyePos = vec3(0.0, 0.5, 10.50); \nconst vec3 cLightPos = vec3(0.0, 0.6, 10.50); \nconst vec3 cLightDir = vec3(0.0, 0.0, 1.0); \nuniform vec3       uMaterial; \nuniform vec3       uTone; \nuniform sampler2D  sTexture; \nuniform sampler2D  sTextureShadow; \nuniform sampler2D  sTextureHairy; \nvarying vec2       vTexCoord; \nuniform float      uShadowFactor; \nvoid main() \n{ \n   vec4 shadow = texture2D(sTextureShadow, vTexCoord); \n   vec4 hairy = texture2D(sTextureHairy, vTexCoord); \n   vec4 mainColor = texture2D(sTexture, vTexCoord)*(1.0-hairy.a) + hairy; \n   float mainLumi = (mainColor.r + mainColor.g + mainColor.b)/3.0; \n   mainColor.rgb *= uTone; \n   float tonedLumi = (mainColor.r + mainColor.g + mainColor.b)/3.0; \n   mainColor.rgb *= mainLumi/tonedLumi; \n   if(uShadowFactor > 0.0) \n   { \n       gl_FragColor = mainColor * shadow; \n   } \n   else \n   { \n       gl_FragColor = mainColor; \n   } \n} \n";
    private final String u = "precision highp float; \nuniform mat4   uMVPMatrix; \nuniform mat4   uROTMatrix; \nuniform vec4   uRealDQ[90]; \nuniform vec4   uDualDQ[90]; \nattribute vec4 aBoneWeight; \nattribute vec4 aBoneIndex; \nattribute vec4 aPosition; \nattribute vec2 aTexCoord; \nattribute vec3 aNormal; \nvarying vec2   vTexCoord; \nvarying vec3   vNormal; \nvarying vec3   vPos; \nuniform float  uYTrans; \nuniform float  uHeadScale; \nuniform vec3   uHeadJointPos; \nuniform vec2   uImageTrans; \nvoid main() \n{ \n   vec4 blendRealDQ = vec4(0.0); \n   vec4 blendDualDQ = vec4(0.0); \n   float neckScale = 0.0; \n   float neckScaleValue = uHeadScale; \n   blendRealDQ += aBoneWeight.x * uRealDQ[int(aBoneIndex.x)]; \n   blendRealDQ += aBoneWeight.y * uRealDQ[int(aBoneIndex.y)]; \n   blendRealDQ += aBoneWeight.z * uRealDQ[int(aBoneIndex.z)]; \n   blendRealDQ += aBoneWeight.w * uRealDQ[int(aBoneIndex.w)]; \n   blendDualDQ += aBoneWeight.x * uDualDQ[int(aBoneIndex.x)]; \n   blendDualDQ += aBoneWeight.y * uDualDQ[int(aBoneIndex.y)]; \n   blendDualDQ += aBoneWeight.z * uDualDQ[int(aBoneIndex.z)]; \n   blendDualDQ += aBoneWeight.w * uDualDQ[int(aBoneIndex.w)]; \n   float len = length(blendRealDQ); \n   blendRealDQ /= len; \n   blendDualDQ /= len; \n   vec3 qPos = aPosition.xyz; \n   qPos.y += uYTrans; \n   qPos -= uHeadJointPos; qPos *= neckScaleValue; qPos += uHeadJointPos; \n   qPos = qPos.xyz + 2.0*cross(blendRealDQ.xyz, cross(blendRealDQ.xyz, qPos.xyz) + blendRealDQ.w*qPos.xyz); \n   qPos += 2.0*(blendRealDQ.w*blendDualDQ.xyz - blendDualDQ.w*blendRealDQ.xyz + cross(blendRealDQ.xyz, blendDualDQ.xyz)); \n   gl_Position = uMVPMatrix * vec4(qPos, 1.0); \n   vTexCoord = vec2(aTexCoord.x, 1.0 - aTexCoord.y); \n   vec4 normal = uROTMatrix * vec4(aNormal, 1.0); \n   vNormal = normalize(normal.rgb); \n   vPos = qPos; \n   gl_Position.xy += uImageTrans;\n} \n";
    private final String[] v = {"precision lowp float; \nconst vec3 cEyePos = vec3(0.0, 0.5, 10.50); \nuniform float      uMaterial[13]; \nuniform float      uAlphaThreshold; \nuniform sampler2D  sTexture; \nuniform sampler2D  sTextureSpec; \nvarying vec2       vTexCoord; \nvarying vec3       vNormal; \nvarying vec3       vPos; \nvoid main() \n{ \n   vec4 mainTex = texture2D(sTexture, vTexCoord); \n   vec4 specTex = texture2D(sTextureSpec, vTexCoord); \n   float alpha = mainTex.a; \n   if(alpha < uAlphaThreshold) discard; \n   vec3 L1 = normalize(vPos - vec3(uMaterial[6], uMaterial[7], uMaterial[8])); \n   vec3 L2 = normalize(vPos - vec3(uMaterial[9], uMaterial[10], uMaterial[11])); \n   vec3 L = vec3(uMaterial[3], uMaterial[4], uMaterial[5]); \n   vec3 V = normalize(vPos - cEyePos); \n   vec3 H = normalize((L1 + V)/2.0); \n   vec3 H1 = normalize((L2 + V)/2.0); \n   float DotNL = abs(dot(vNormal, L)); \n   float DotNH = clamp(1.0-abs(dot(vNormal, H)), 0.0, 1.0); \n   float DotNH1 = clamp(1.0-abs(dot(vNormal, H1)), 0.0, 1.0); \n   vec3 albedo = (mainTex.rgb / mainTex.a); \n   vec3 ambient = albedo * uMaterial[0]; \n   vec3 diffuse = albedo * DotNL * uMaterial[1]; \n   vec3 spec = vec3(0.2, 0.2, 0.2) * pow(DotNH, uMaterial[12]) * specTex.r * uMaterial[2] ; \n   vec3 spec1 = vec3(0.2, 0.2, 0.2) * pow(DotNH1, uMaterial[12]) * specTex.r * uMaterial[2] ; \n   gl_FragColor.rgb = (ambient + diffuse + spec + spec1); \n   gl_FragColor.a = alpha; \n} \n", "precision lowp float; \nuniform vec3       uMaterial; \nuniform float      uAlphaThreshold; \nuniform sampler2D  sTexture; \nvarying vec2       vTexCoord; \nvarying vec3       vNormal; \nvarying vec3       vPos; \nvoid main() \n{ \n   vec4 mainTex = texture2D(sTexture, vTexCoord); \n   if(mainTex.a >= uAlphaThreshold || mainTex.a <= 0.001) discard; \n   gl_FragColor.rgb = mainTex.rgb / mainTex.a; \n   gl_FragColor.a = mainTex.a; \n} \n", "precision lowp float; \nconst vec3 cEyePos = vec3(0.0, 0.5, 10.50); \nuniform float      uMaterial[13]; \nuniform float      uAlphaThreshold; \nuniform sampler2D  sTexture; \nvarying vec2       vTexCoord; \nvarying vec3       vNormal; \nvarying vec3       vPos; \nvoid main() \n{ \n   vec4 mainTex = texture2D(sTexture, vTexCoord); \n   vec3 L1 = normalize(vPos - vec3(uMaterial[6], uMaterial[7], uMaterial[8])); \n   vec3 L2 = normalize(vPos - vec3(uMaterial[9], uMaterial[10], uMaterial[11])); \n   vec3 L = vec3(uMaterial[3], uMaterial[4], uMaterial[5]); \n   vec3 V = normalize(vPos - cEyePos); \n   vec3 H = normalize((L1 + V)/2.0); \n   vec3 H1 = normalize((L2 + V)/2.0); \n   float DotNL = abs(dot(vNormal, L)); \n   float DotNH = clamp(1.0-abs(dot(vNormal, H)), 0.0, 1.0); \n   float DotNH1 = clamp(1.0-abs(dot(vNormal, H1)), 0.0, 1.0); \n   vec3 albedo = mainTex.rgb; \n   vec3 ambient = albedo * uMaterial[0]; \n   vec3 diffuse = albedo * DotNL * uMaterial[1]; \n   vec3 spec = vec3(0.2, 0.2, 0.2) * pow(DotNH, uMaterial[12]) * uMaterial[2] ; \n   vec3 spec1 = vec3(0.2, 0.2, 0.2) * pow(DotNH1, uMaterial[12]) * uMaterial[2] ; \n   gl_FragColor.rgb = (ambient + diffuse + spec + spec1); \n   gl_FragColor.a = 1.0; \n} \n"};
    private final String w = "precision highp float; \nuniform mat4   uMVPMatrix; \nuniform float  uPointSize; \nattribute vec4 aPosition; \nvarying float  vDeem; \nuniform vec2   uImageTrans; \nvoid main() \n{ \n   vec4 pos = aPosition; \n   pos.w = 1.0; \n   vDeem = aPosition.w; \n   gl_Position = uMVPMatrix * pos; \n   gl_PointSize = uPointSize; \n   gl_Position.xy += uImageTrans;\n} \n";
    private final String x = "precision highp float; \nuniform vec4   uColor; \nvarying float  vDeem; \nvoid main() \n{ \n   gl_FragColor = uColor*vDeem; \n} \n";
    private b y;
    private n z;

    public void a(qlSolver qlsolver) {
        this.bH = qlsolver;
    }

    public m(n nVar) {
        this.y = new b(nVar);
        this.z = nVar;
        float[] fArr = {-405.0f, -540.0f, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, 405.0f, -540.0f, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, 1.0f, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, -405.0f, 540.0f, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, 1.0f, 405.0f, 540.0f, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, 1.0f, 1.0f};
        this.A = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.A.put(fArr).position(0);
        float[] fArr2 = {-0.5f, -0.5f, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, 0.5f, -0.5f, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, 1.0f, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, -0.5f, 0.5f, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, 1.0f, 0.5f, 0.5f, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, 1.0f, 1.0f};
        this.B = ByteBuffer.allocateDirect(fArr2.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.B.put(fArr2).position(0);
    }

    public void a() {
        IntBuffer allocate = IntBuffer.allocate(1);
        IntBuffer allocate2 = IntBuffer.allocate(3);
        GLES20.glGetIntegerv(36347, allocate);
        GLES20.glGetIntegerv(3379, allocate2);
        int i2 = allocate.get(0);
        allocate.clear();
        Log.i("FXSkeletalAnimationRenderer : ", "Max Uniform Component is " + i2);
        GLES20.glClearColor(0.2f, 0.2f, 0.2f, 0.2f);
        GLES20.glClearDepthf(1.0f);
        GLES20.glClearStencil(0);
        this.H = o.a("precision lowp float; \nuniform mat4   uMVPMatrix;\nattribute vec4 aPosition;\nattribute vec2 a_tex_coord;\nvarying vec2   v_tex_coord;\nuniform float  uXScale; \nvoid main() \n{ \n   v_tex_coord = vec2(a_tex_coord.x, 1.0 - a_tex_coord.y); \n   gl_Position = uMVPMatrix * aPosition; \n   gl_Position.x *= uXScale; \n} \n", "#extension GL_OES_EGL_image_external : require \nprecision lowp float; \nuniform samplerExternalOES sTexture; \nvarying vec2  v_tex_coord; \nvoid main() \n{ \n   gl_FragColor = texture2D(sTexture, v_tex_coord); \n} \n");
        this.I = o.a("precision lowp float; \nuniform mat4   uMVPMatrix; \nattribute vec4 aPosition; \nattribute vec2 a_tex_coord; \nvarying vec2   v_tex_coord; \nvoid main() \n{ \n   v_tex_coord = vec2(a_tex_coord.x, 1.0 - a_tex_coord.y); \n   gl_Position = uMVPMatrix * aPosition; \n} \n", "precision lowp float; \nuniform sampler2D sTexture; \nvarying vec2  v_tex_coord; \nvoid main() \n{ \n   gl_FragColor = texture2D(sTexture, v_tex_coord); \n} \n ");
        this.J = o.a("precision highp float; \nuniform mat4   uMVPMatrix; \nuniform mat4   uROTMatrix; \nuniform vec4   uRealDQ[90]; \nuniform vec4   uDualDQ[90]; \nattribute vec4 aBoneWeight; \nattribute vec4 aBoneIndex; \nattribute vec2 aPartIndex; \nattribute vec4 aPosition; \nattribute vec2 aTexCoord; \nattribute vec3 aNormal; \nattribute float aStrain; \nattribute float aPressure; \nvarying float vStrain;varying float vPressure;varying vec2   vTexCoord; \nvarying vec2   vPart; \nuniform float  uYTrans; \nuniform float  uXTrans; \nuniform float  uXScale; \nuniform float  uHeadScale; \nuniform vec3   uHeadJointPos; \nuniform int    uHeadJointIndex; \nuniform vec2   uImageTrans; \nvoid main() \n{ \n   vec4 blendRealDQ = vec4(0.0); \n   vec4 blendDualDQ = vec4(0.0); \n   float neckScale = 0.0; \n   float neckScaleValue = 1.0; \n   if(int(aBoneIndex.x) == uHeadJointIndex) { neckScaleValue += (uHeadScale-1.0)*aBoneWeight.x; neckScale = 1.0;} \n   if(int(aBoneIndex.y) == uHeadJointIndex) { neckScaleValue += (uHeadScale-1.0)*aBoneWeight.y; neckScale = 1.0;} \n   if(int(aBoneIndex.z) == uHeadJointIndex) { neckScaleValue += (uHeadScale-1.0)*aBoneWeight.z; neckScale = 1.0;} \n   if(int(aBoneIndex.w) == uHeadJointIndex) { neckScaleValue += (uHeadScale-1.0)*aBoneWeight.w; neckScale = 1.0;} \n   blendRealDQ += aBoneWeight.x * uRealDQ[int(aBoneIndex.x)]; \n   blendRealDQ += aBoneWeight.y * uRealDQ[int(aBoneIndex.y)]; \n   blendRealDQ += aBoneWeight.z * uRealDQ[int(aBoneIndex.z)]; \n   blendRealDQ += aBoneWeight.w * uRealDQ[int(aBoneIndex.w)]; \n   blendDualDQ += aBoneWeight.x * uDualDQ[int(aBoneIndex.x)]; \n   blendDualDQ += aBoneWeight.y * uDualDQ[int(aBoneIndex.y)]; \n   blendDualDQ += aBoneWeight.z * uDualDQ[int(aBoneIndex.z)]; \n   blendDualDQ += aBoneWeight.w * uDualDQ[int(aBoneIndex.w)]; \n   float len = length(blendRealDQ); \n   blendRealDQ /= len; \n   blendDualDQ /= len; \n   vec3 pos = aPosition.xyz; \n   pos.y += uYTrans; \n   pos.x += sign(pos.x)*uXTrans;\n   if(neckScale > 0.5 && neckScaleValue != 1.0) {pos -= uHeadJointPos; pos *= neckScaleValue; pos += uHeadJointPos;} \n   pos = pos.xyz + 2.0*cross(blendRealDQ.xyz, cross(blendRealDQ.xyz, pos.xyz) + blendRealDQ.w*pos.xyz); \n   pos += 2.0*(blendRealDQ.w*blendDualDQ.xyz - blendDualDQ.w*blendRealDQ.xyz + cross(blendRealDQ.xyz, blendDualDQ.xyz)); \n   gl_Position = uMVPMatrix * vec4(pos, 1.0); \n   vTexCoord = vec2(aTexCoord.x, 1.0 - aTexCoord.y); \n   vPart = aPartIndex; \n   vStrain = 10.0*aStrain;\n   vPressure = 10.0*aPressure;\n   gl_Position.x *= uXScale;\n   gl_Position.xy += uImageTrans;\n} \n", "precision lowp float; \nuniform int        uStrainMode;\nuniform vec3       uMaterial; \nuniform vec3       uTone; \nuniform sampler2D  sTexture; \nuniform sampler2D  sTextureHighlight; \nuniform float      uArmFilterMin; \nuniform float      uArmFilterMax; \nuniform float      uShoulderLengthMin; \nuniform float      uShoulderLengthMax; \nuniform int        uHighlightMode; \nuniform int        uDrawPart; \nuniform vec3       uTensionColor; \nuniform vec3       uPressureColor; \nvarying vec2       vTexCoord; \nvarying vec2       vPart; \nvarying float       vStrain;varying float       vPressure;void main() \n{ \n   { \n       if(vPart.r > uArmFilterMax || vPart.r < uArmFilterMin) discard;\n       if(uDrawPart == 1 && vPart.r > 199.5) discard; \n       if(abs(vPart.g) > uShoulderLengthMax || abs(vPart.g) < uShoulderLengthMin) \n       { \n           if(uDrawPart == 1) discard; \n           if(uDrawPart == 2 && vPart.r < 199.5) discard; \n       } \n   } \n   vec4 mainColor = texture2D(sTexture, vTexCoord); \n   if(mainColor.a < 0.5) discard; \n   if(uStrainMode==0)\n   {\n   float mainLumi = (mainColor.r + mainColor.g + mainColor.b)/3.0; \n   mainColor.rgb *= uTone; \n   float tonedLumi = (mainColor.r + mainColor.g + mainColor.b)/3.0; \n   mainColor.rgb *= mainLumi/tonedLumi; \n   gl_FragColor = mainColor; \n   if(uHighlightMode == 1) \n   { \n       vec4 colorMask = texture2D(sTextureHighlight, vTexCoord); \n       gl_FragColor.rgb += colorMask.a*colorMask.rgb; \n   } \n   } else if(uStrainMode==1)\n   {\n   gl_FragColor = vec4((1.0-vStrain)*mainColor.rgb + vStrain*uTensionColor, mainColor.a*0.7); \n   } else if(uStrainMode==2)\n   {\n   gl_FragColor = vec4((1.0-vPressure)*mainColor.rgb + vPressure*uPressureColor, mainColor.a*0.7); \n   }\n} \n");
        GLES20.glUseProgram(this.J);
        this.ay = GLES20.glGetUniformLocation(this.J, "uRealDQ");
        this.az = GLES20.glGetUniformLocation(this.J, "uDualDQ");
        this.aA = GLES20.glGetUniformLocation(this.J, "uMVPMatrix");
        this.aB = GLES20.glGetUniformLocation(this.J, "uROTMatrix");
        this.aC = GLES20.glGetUniformLocation(this.J, "uMaterial");
        this.aD = GLES20.glGetUniformLocation(this.J, "uStrainMode");
        this.aE = GLES20.glGetUniformLocation(this.J, "uYTrans");
        this.aF = GLES20.glGetUniformLocation(this.J, "uXTrans");
        this.aG = GLES20.glGetUniformLocation(this.J, "uXScale");
        this.aH = GLES20.glGetUniformLocation(this.J, "uTone");
        this.aI = GLES20.glGetUniformLocation(this.J, "uHeadScale");
        this.aJ = GLES20.glGetUniformLocation(this.J, "uHeadJointPos");
        this.aK = GLES20.glGetUniformLocation(this.J, "uHeadJointIndex");
        this.aL = GLES20.glGetUniformLocation(this.J, "sTexture");
        this.aM = GLES20.glGetUniformLocation(this.J, "sTextureHighlight");
        this.aN = GLES20.glGetUniformLocation(this.J, "uHighlightMode");
        this.aO = GLES20.glGetAttribLocation(this.J, "aPosition");
        this.aP = GLES20.glGetAttribLocation(this.J, "aStrain");
        this.aQ = GLES20.glGetAttribLocation(this.J, "aPressure");
        this.aR = GLES20.glGetAttribLocation(this.J, "aTexCoord");
        this.aS = GLES20.glGetAttribLocation(this.J, "aNormal");
        this.aT = GLES20.glGetAttribLocation(this.J, "aBoneIndex");
        this.aU = GLES20.glGetAttribLocation(this.J, "aBoneWeight");
        this.aV = GLES20.glGetAttribLocation(this.J, "aPartIndex");
        this.K = o.a("precision highp float; \nuniform mat4   uMVPMatrix; \nuniform mat4   uROTMatrix; \nuniform vec4   uRealDQ[90]; \nuniform vec4   uDualDQ[90]; \nattribute vec4 aBoneWeight; \nattribute vec4 aBoneIndex; \nattribute vec4 aPosition; \nattribute vec2 aTexCoord; \nattribute vec3 aNormal; \nvarying vec2   vTexCoord; \nuniform float  uYTrans; \nuniform float  uHeadScale; \nuniform vec3   uHeadJointPos; \nuniform vec2   uImageTrans; \nvoid main() \n{ \n   vec4 blendRealDQ = vec4(0.0); \n   vec4 blendDualDQ = vec4(0.0); \n   float neckScale = 0.0; \n   float neckScaleValue = uHeadScale; \n   blendRealDQ += aBoneWeight.x * uRealDQ[int(aBoneIndex.x)]; \n   blendRealDQ += aBoneWeight.y * uRealDQ[int(aBoneIndex.y)]; \n   blendRealDQ += aBoneWeight.z * uRealDQ[int(aBoneIndex.z)]; \n   blendRealDQ += aBoneWeight.w * uRealDQ[int(aBoneIndex.w)]; \n   blendDualDQ += aBoneWeight.x * uDualDQ[int(aBoneIndex.x)]; \n   blendDualDQ += aBoneWeight.y * uDualDQ[int(aBoneIndex.y)]; \n   blendDualDQ += aBoneWeight.z * uDualDQ[int(aBoneIndex.z)]; \n   blendDualDQ += aBoneWeight.w * uDualDQ[int(aBoneIndex.w)]; \n   float len = length(blendRealDQ); \n   blendRealDQ /= len; \n   blendDualDQ /= len; \n   vec3 pos = aPosition.xyz; \n   pos.y += uYTrans; \n   pos -= uHeadJointPos; pos *= neckScaleValue; pos += uHeadJointPos; \n   pos = pos.xyz + 2.0*cross(blendRealDQ.xyz, cross(blendRealDQ.xyz, pos.xyz) + blendRealDQ.w*pos.xyz); \n   pos += 2.0*(blendRealDQ.w*blendDualDQ.xyz - blendDualDQ.w*blendRealDQ.xyz + cross(blendRealDQ.xyz, blendDualDQ.xyz)); \n   gl_Position = uMVPMatrix * vec4(pos, 1.0); \n   vTexCoord = vec2(aTexCoord.x, 1.0 - aTexCoord.y); \n   gl_Position.xy += uImageTrans;\n} \n", "precision lowp float; \nconst vec3 cAmbient = vec3(0.1, 0.1, 0.1); \nconst vec3 cColor = vec3(0.7, 0.7, 0.7); \nconst vec3 cEyePos = vec3(0.0, 0.5, 10.50); \nconst vec3 cLightPos = vec3(0.0, 0.6, 10.50); \nconst vec3 cLightDir = vec3(0.0, 0.0, 1.0); \nuniform vec3       uMaterial; \nuniform vec3       uTone; \nuniform sampler2D  sTexture; \nuniform sampler2D  sTextureShadow; \nuniform sampler2D  sTextureHairy; \nvarying vec2       vTexCoord; \nuniform float      uShadowFactor; \nvoid main() \n{ \n   vec4 shadow = texture2D(sTextureShadow, vTexCoord); \n   vec4 hairy = texture2D(sTextureHairy, vTexCoord); \n   vec4 mainColor = texture2D(sTexture, vTexCoord)*(1.0-hairy.a) + hairy; \n   float mainLumi = (mainColor.r + mainColor.g + mainColor.b)/3.0; \n   mainColor.rgb *= uTone; \n   float tonedLumi = (mainColor.r + mainColor.g + mainColor.b)/3.0; \n   mainColor.rgb *= mainLumi/tonedLumi; \n   if(uShadowFactor > 0.0) \n   { \n       gl_FragColor = mainColor * shadow; \n   } \n   else \n   { \n       gl_FragColor = mainColor; \n   } \n} \n");
        GLES20.glUseProgram(this.K);
        this.aW = GLES20.glGetUniformLocation(this.K, "uRealDQ");
        this.aX = GLES20.glGetUniformLocation(this.K, "uDualDQ");
        this.aY = GLES20.glGetUniformLocation(this.K, "uMVPMatrix");
        this.aZ = GLES20.glGetUniformLocation(this.K, "uROTMatrix");
        this.ba = GLES20.glGetUniformLocation(this.K, "uMaterial");
        this.bb = GLES20.glGetUniformLocation(this.K, "uYTrans");
        this.bc = GLES20.glGetUniformLocation(this.K, "uTone");
        this.bd = GLES20.glGetUniformLocation(this.K, "uHeadScale");
        this.be = GLES20.glGetUniformLocation(this.K, "uHeadJointPos");
        this.bf = GLES20.glGetUniformLocation(this.K, "uHeadJointIndex");
        this.bg = GLES20.glGetUniformLocation(this.K, "sTexture");
        this.bh = GLES20.glGetUniformLocation(this.K, "sTextureShadow");
        this.bi = GLES20.glGetUniformLocation(this.K, "sTextureHairy");
        this.bj = GLES20.glGetAttribLocation(this.K, "aPosition");
        this.bk = GLES20.glGetAttribLocation(this.K, "aTexCoord");
        this.bl = GLES20.glGetAttribLocation(this.K, "aNormal");
        this.bm = GLES20.glGetAttribLocation(this.K, "aBoneIndex");
        this.bn = GLES20.glGetAttribLocation(this.K, "aBoneWeight");
        for (int i3 = 0; i3 < this.v.length; i3++) {
            this.L[i3] = o.a("precision highp float; \nuniform mat4   uMVPMatrix; \nuniform mat4   uROTMatrix; \nuniform vec4   uRealDQ[90]; \nuniform vec4   uDualDQ[90]; \nattribute vec4 aBoneWeight; \nattribute vec4 aBoneIndex; \nattribute vec4 aPosition; \nattribute vec2 aTexCoord; \nattribute vec3 aNormal; \nvarying vec2   vTexCoord; \nvarying vec3   vNormal; \nvarying vec3   vPos; \nuniform float  uYTrans; \nuniform float  uHeadScale; \nuniform vec3   uHeadJointPos; \nuniform vec2   uImageTrans; \nvoid main() \n{ \n   vec4 blendRealDQ = vec4(0.0); \n   vec4 blendDualDQ = vec4(0.0); \n   float neckScale = 0.0; \n   float neckScaleValue = uHeadScale; \n   blendRealDQ += aBoneWeight.x * uRealDQ[int(aBoneIndex.x)]; \n   blendRealDQ += aBoneWeight.y * uRealDQ[int(aBoneIndex.y)]; \n   blendRealDQ += aBoneWeight.z * uRealDQ[int(aBoneIndex.z)]; \n   blendRealDQ += aBoneWeight.w * uRealDQ[int(aBoneIndex.w)]; \n   blendDualDQ += aBoneWeight.x * uDualDQ[int(aBoneIndex.x)]; \n   blendDualDQ += aBoneWeight.y * uDualDQ[int(aBoneIndex.y)]; \n   blendDualDQ += aBoneWeight.z * uDualDQ[int(aBoneIndex.z)]; \n   blendDualDQ += aBoneWeight.w * uDualDQ[int(aBoneIndex.w)]; \n   float len = length(blendRealDQ); \n   blendRealDQ /= len; \n   blendDualDQ /= len; \n   vec3 qPos = aPosition.xyz; \n   qPos.y += uYTrans; \n   qPos -= uHeadJointPos; qPos *= neckScaleValue; qPos += uHeadJointPos; \n   qPos = qPos.xyz + 2.0*cross(blendRealDQ.xyz, cross(blendRealDQ.xyz, qPos.xyz) + blendRealDQ.w*qPos.xyz); \n   qPos += 2.0*(blendRealDQ.w*blendDualDQ.xyz - blendDualDQ.w*blendRealDQ.xyz + cross(blendRealDQ.xyz, blendDualDQ.xyz)); \n   gl_Position = uMVPMatrix * vec4(qPos, 1.0); \n   vTexCoord = vec2(aTexCoord.x, 1.0 - aTexCoord.y); \n   vec4 normal = uROTMatrix * vec4(aNormal, 1.0); \n   vNormal = normalize(normal.rgb); \n   vPos = qPos; \n   gl_Position.xy += uImageTrans;\n} \n", this.v[i3]);
            GLES20.glUseProgram(this.L[i3]);
            this.bo[i3] = GLES20.glGetUniformLocation(this.L[i3], "uRealDQ");
            this.bp[i3] = GLES20.glGetUniformLocation(this.L[i3], "uDualDQ");
            this.bq[i3] = GLES20.glGetUniformLocation(this.L[i3], "uMVPMatrix");
            this.br[i3] = GLES20.glGetUniformLocation(this.L[i3], "uROTMatrix");
            this.bs[i3] = GLES20.glGetUniformLocation(this.L[i3], "uMaterial");
            this.bt[i3] = GLES20.glGetUniformLocation(this.L[i3], "uAlphaThreshold");
            this.bu[i3] = GLES20.glGetUniformLocation(this.L[i3], "uYTrans");
            this.bv[i3] = GLES20.glGetUniformLocation(this.L[i3], "uHeadScale");
            this.bw[i3] = GLES20.glGetUniformLocation(this.L[i3], "uHeadJointPos");
            this.bx[i3] = GLES20.glGetUniformLocation(this.L[i3], "uHeadJointIndex");
            this.by[i3] = GLES20.glGetUniformLocation(this.L[i3], "sTexture");
            this.bz[i3] = GLES20.glGetUniformLocation(this.L[i3], "sTextureSpec");
            this.bA[i3] = GLES20.glGetAttribLocation(this.L[i3], "aPosition");
            this.bB[i3] = GLES20.glGetAttribLocation(this.L[i3], "aTexCoord");
            this.bC[i3] = GLES20.glGetAttribLocation(this.L[i3], "aNormal");
            this.bD[i3] = GLES20.glGetAttribLocation(this.L[i3], "aBoneIndex");
            this.bE[i3] = GLES20.glGetAttribLocation(this.L[i3], "aBoneWeight");
        }
        this.M = o.a("precision highp float; \nuniform mat4   uMVPMatrix; \nuniform float  uPointSize; \nattribute vec4 aPosition; \nvarying float  vDeem; \nuniform vec2   uImageTrans; \nvoid main() \n{ \n   vec4 pos = aPosition; \n   pos.w = 1.0; \n   vDeem = aPosition.w; \n   gl_Position = uMVPMatrix * pos; \n   gl_PointSize = uPointSize; \n   gl_Position.xy += uImageTrans;\n} \n", "precision highp float; \nuniform vec4   uColor; \nvarying float  vDeem; \nvoid main() \n{ \n   gl_FragColor = uColor*vDeem; \n} \n");
        this.F = System.nanoTime();
        GLES20.glFrontFace(2304);
    }

    public void a(int i2, int i3) {
        this.ag = (float) i2;
        this.ah = (float) i3;
        GLES20.glViewport(0, 0, i2, i3);
        Matrix.setIdentityM(this.f702b, 0);
        Matrix.orthoM(this.f702b, 0, -0.5f, 0.5f, -0.5f, 0.5f, -1.0f, 1.0E-5f);
        a(this.ai, this.aj);
    }

    public void a(float f2, float f3) {
        if (f2 != GlobalDefine.DEFAULT_AUTO_FILTER_VALUE) {
            float f4 = this.ag / this.ah;
            this.ai = f2;
            this.aj = f3;
            Matrix.setIdentityM(this.f701a, 0);
            Matrix.orthoM(this.f701a, 0, (((-f4) * 1080.0f) / 2.0f) / f2, ((f4 * 1080.0f) / 2.0f) / f2, (-540.0f / f2) - f3, (540.0f / f2) - f3, -10.0f, 10.0f);
        }
    }

    public void a(GL10 gl10) {
        if (this.A != null) {
            this.A.clear();
            this.A = null;
        }
        if (this.B != null) {
            this.B.clear();
            this.B = null;
        }
        if (this.D != -1) {
            GLES20.glDeleteTextures(1, new int[]{this.D}, 0);
            this.D = -1;
        }
        if (this.z != null) {
            this.z.e(gl10);
            this.z.f(gl10);
            this.z.g(gl10);
            this.z = null;
        }
        if (this.y != null) {
            this.y.a();
            this.y = null;
        }
    }

    public void b() {
        this.F = System.nanoTime();
    }

    public void a(h.e eVar) {
        b();
        this.at = eVar;
    }

    public void a(boolean z2) {
        if (z2) {
            double nanoTime = (double) (System.nanoTime() - this.F);
            Double.isNaN(nanoTime);
            this.G = nanoTime * 1.0E-9d;
            return;
        }
        double nanoTime2 = (double) System.nanoTime();
        Double.isNaN(nanoTime2);
        this.F = (long) (nanoTime2 - (this.G / 1.0E-9d));
        this.G = -1.0d;
    }

    public boolean c() {
        return this.G != -1.0d;
    }

    public h.e d() {
        return this.at;
    }

    public void a(int i2) {
        this.ae = i2;
    }

    public int e() {
        return this.ae;
    }

    public void b(int i2) {
        this.au = i2;
    }

    public int f() {
        return this.au;
    }

    public float c(int i2) {
        return (this.z.f(i2) == null || this.z.f(i2).f671b == null) ? GlobalDefine.DEFAULT_AUTO_FILTER_VALUE : this.z.f(i2).f671b.ac();
    }

    public String d(int i2) {
        return this.z.b(i2).n();
    }

    public p e(int i2) {
        return this.z.b(i2);
    }

    public b g() {
        if (this.y != null) {
            return this.y;
        }
        Log.e("FXSkeletalAnimationRenderer : ", "Renderer does not have Animator, plz initialize renderer and attach animator");
        return null;
    }

    public void f(int i2) {
        this.C = i2;
    }

    public void a(Bitmap bitmap, int i2) {
        if (this.D != -1) {
            GLES20.glDeleteTextures(1, new int[]{this.D}, 0);
        }
        this.D = l.a(bitmap, i2);
    }

    public void a(GL10 gl10, float[] fArr, int i2, int i3, int i4, boolean z2, boolean z3) {
        int i5 = this.au;
        this.ag = (float) i2;
        this.ah = (float) i3;
        GLES20.glViewport(0, 0, i2, i3);
        switch (this.at) {
            case AVATAR:
                this.f = this.h;
                a(fArr, i5);
                b(fArr, i2, i3, i5, z2, z3);
                return;
            case CHECK_CLOTHES_SIZE:
            case AVATAR_CUSTOM_FACE_EDITING:
            case AVATAR_FACE_EDITING:
                this.f = this.h;
                break;
            case AVATAR_HAIR_EDITING:
                break;
            case AVATAR_SKIN_TONE_EDITING:
            case AVATAR_BODY_EDITING:
                break;
            case REAL:
                this.f = this.g;
                a(fArr, i5);
                a(fArr, i2, i3, i5, i4, z2, z3);
                return;
            default:
                Log.e("FXSkeletalAnimationRenderer : ", "Mode is illegal : " + this.at);
                return;
        }
        this.f = this.h;
        this.f = this.h;
        c(fArr, i2, i3, i5, z2, z3);
    }

    private void a(float[] fArr, p pVar) {
        if (this.z.n(this.au) != 0) {
            GLES20.glUseProgram(this.J);
            GLES20.glUniform4fv(this.ay, 90, this.z.g(this.au), 0);
            GLES20.glUniform4fv(this.az, 90, this.z.h(this.au), 0);
            GLES20.glUniform1i(this.aL, 0);
            GLES20.glUniform1i(this.aM, 1);
            GLES20.glUniformMatrix4fv(this.aA, 1, false, fArr, 0);
            GLES20.glUniformMatrix4fv(this.aB, 1, false, this.d, 0);
            GLES20.glUniform3f(this.aC, 1.0f, 0.2f, 0.1f);
            GLES20.glUniform3f(this.aJ, pVar.f(this.e)[0], pVar.f(this.e)[1], pVar.f(this.e)[2]);
            GLES20.glUniform1i(this.aK, this.e);
            GLES20.glUniform1f(this.aG, this.f);
            GLES20.glUniform2f(GLES20.glGetUniformLocation(this.J, "uImageTrans"), pVar.i[0], pVar.i[1]);
        }
    }

    private void b(float[] fArr, p pVar) {
        if (this.z.n(this.au) != 0) {
            this.z.b(this.au, this.j);
            this.z.d(this.au, this.k);
            GLES20.glUseProgram(this.K);
            GLES20.glUniform4fv(this.aW, 86, this.j, 0);
            GLES20.glUniform4fv(this.aX, 86, this.k, 0);
            GLES20.glUniform1i(this.bg, 0);
            GLES20.glUniform1i(this.bh, 1);
            GLES20.glUniform1i(this.bi, 2);
            GLES20.glUniformMatrix4fv(this.aY, 1, false, fArr, 0);
            GLES20.glUniformMatrix4fv(this.aZ, 1, false, this.d, 0);
            GLES20.glUniform3f(this.ba, 0.8f, 0.2f, 0.1f);
            GLES20.glUniform3f(this.be, pVar.f(this.e)[0], pVar.f(this.e)[1], pVar.f(this.e)[2]);
            GLES20.glUniform1i(this.bf, this.e);
            GLES20.glUniform2f(GLES20.glGetUniformLocation(this.K, "uImageTrans"), pVar.i[0], pVar.i[1]);
        }
    }

    private void c(float[] fArr, p pVar) {
        if (this.z.n(this.au) != 0) {
            if (pVar.a() != null) {
                this.z.c(this.au, this.j);
                this.z.e(this.au, this.k);
            } else {
                this.z.b(this.au, this.j);
                this.z.d(this.au, this.k);
            }
            System.arraycopy(fArr, 0, this.d, 0, this.d.length);
            this.d[3] = 0.0f;
            this.d[7] = 0.0f;
            this.d[11] = 0.0f;
            this.d[12] = 0.0f;
            this.d[13] = 0.0f;
            this.d[14] = 0.0f;
            this.d[15] = 1.0f;
            for (int i2 = 0; i2 < this.L.length; i2++) {
                GLES20.glUseProgram(this.L[i2]);
                GLES20.glUniform4fv(this.bo[i2], 86, this.j, 0);
                GLES20.glUniform4fv(this.bp[i2], 86, this.k, 0);
                GLES20.glUniform1i(this.by[i2], 0);
                GLES20.glUniform1i(this.bz[i2], 1);
                GLES20.glUniformMatrix4fv(this.bq[i2], 1, false, fArr, 0);
                GLES20.glUniformMatrix4fv(this.br[i2], 1, false, this.d, 0);
                GLES20.glUniform3f(this.bw[i2], pVar.f(this.e)[0], pVar.f(this.e)[1], pVar.f(this.e)[2]);
                GLES20.glUniform1i(this.bx[i2], this.e);
                GLES20.glUniform2f(GLES20.glGetUniformLocation(this.L[i2], "uImageTrans"), pVar.i[0], pVar.i[1]);
            }
        }
    }

    private void b(float[] fArr, int i2, int i3, int i4, boolean z2, boolean z3) {
        if (this.z.b(i4) != null && this.z.b(i4).E() != null) {
            if (this.z.b(i4).a() == null || this.z.b(i4).a().E() != null) {
                GLES20.glClearColor(this.c[0], this.c[1], this.c[2], this.c[3]);
                GLES20.glClearStencil(0);
                GLES20.glClear(17664);
                h();
                long nanoTime = System.nanoTime();
                double d2 = (double) (nanoTime - this.F);
                Double.isNaN(d2);
                double d3 = d2 * 1.0E-9d;
                if (d3 > ((double) this.z.o(i4))) {
                    this.F = nanoTime;
                    d3 = 0.0d;
                }
                try {
                    if (this.G >= 0.0d) {
                        d3 = this.G;
                    }
                    if (this.at == h.e.CHECK_CLOTHES_SIZE && this.bH != null && this.bH.c() == h.f.SIZE_SIMULATION) {
                        this.y.a(-1, i4);
                    } else {
                        this.y.a((float) d3, i4);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                a(fArr, this.z.b(i4));
                b(fArr, this.z.b(i4));
                c(fArr, this.z.b(i4));
                c(i4, this.z.b(i4).k());
                if (this.l) {
                    b(fArr, this.ax, i4);
                }
            }
        }
    }

    private void c(float[] fArr, int i2, int i3, int i4, boolean z2, boolean z3) {
        if (this.z.b(i4) != null && this.z.b(i4).E() != null) {
            if (this.z.b(i4).a() == null || this.z.b(i4).a().E() != null) {
                GLES20.glClearColor(this.c[0], this.c[1], this.c[2], this.c[3]);
                GLES20.glClearStencil(0);
                GLES20.glClear(17664);
                h();
                try {
                    this.y.a(-1, i4);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                a(fArr, this.z.b(i4));
                b(fArr, this.z.b(i4));
                c(fArr, this.z.b(i4));
                c(i4, this.z.b(i4).k());
                if (this.l) {
                    a(fArr, this.aw, i4);
                }
            }
        }
    }

    private void a(float[] fArr, int i2, int i3, int i4, int i5, boolean z2, boolean z3) {
        if (this.z.b(i4) != null && this.z.b(i4).E() != null) {
            GLES20.glClearColor(0.76171875f, 0.765625f, 0.75390625f, 1.0f);
            GLES20.glClearStencil(0);
            GLES20.glClear(17664);
            if (z3) {
                i();
            }
            this.av = ((float) i5) / 1000.0f;
            if (i5 < 0) {
                this.av = GlobalDefine.DEFAULT_AUTO_FILTER_VALUE;
            }
            if (this.av > this.z.o(i4)) {
                this.av = this.z.o(i4);
            }
            if (z2) {
                this.y.a(this.av, i4);
                a(fArr, this.z.b(i4));
                c(i4, this.z.b(i4).k());
            }
            if (this.l) {
                b(fArr, this.ax, i4);
            }
        }
    }

    public Bitmap a(float[] fArr, int i2, int i3, int i4, boolean z2, boolean z3, boolean z4) {
        if (this.z.b(i4) == null) {
            return null;
        }
        this.y.a(z2 ? -2 : -1, i4);
        a(fArr, this.z.b(i4));
        b(fArr, this.z.b(i4));
        c(fArr, this.z.b(i4));
        return a(fArr, i2, i3, i4, z3, z4);
    }

    private void i() {
        GLES20.glUseProgram(this.H);
        GLES20.glVertexAttribPointer(GLES20.glGetAttribLocation(this.H, "aPosition"), 3, 5126, false, 20, this.A.position(0));
        GLES20.glVertexAttribPointer(GLES20.glGetAttribLocation(this.H, "a_tex_coord"), 2, 5126, false, 20, this.A.position(3));
        GLES20.glEnableVertexAttribArray(GLES20.glGetAttribLocation(this.H, "aPosition"));
        GLES20.glEnableVertexAttribArray(GLES20.glGetAttribLocation(this.H, "a_tex_coord"));
        GLES20.glUniform1f(GLES20.glGetUniformLocation(this.H, "uXScale"), this.f);
        GLES20.glUniform1i(GLES20.glGetUniformLocation(this.H, "sTexture"), 0);
        GLES20.glUniform2f(GLES20.glGetUniformLocation(this.H, "uResolution"), this.ag, this.ah);
        GLES20.glUniformMatrix4fv(GLES20.glGetUniformLocation(this.H, "uMVPMatrix"), 1, false, this.f701a, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.C);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glBindTexture(36197, 0);
        GLES20.glDisableVertexAttribArray(GLES20.glGetAttribLocation(this.H, "aPosition"));
        GLES20.glDisableVertexAttribArray(GLES20.glGetAttribLocation(this.H, "a_tex_coord"));
    }

    public void h() {
        if (this.D == -1) {
            Log.e("FXSkeletalAnimationRenderer : ", "[c] ERROR: DrawBG() - mBGTexture == -1");
            return;
        }
        GLES20.glUseProgram(this.I);
        GLES20.glVertexAttribPointer(GLES20.glGetAttribLocation(this.I, "aPosition"), 3, 5126, false, 20, this.B.position(0));
        GLES20.glVertexAttribPointer(GLES20.glGetAttribLocation(this.I, "a_tex_coord"), 2, 5126, false, 20, this.B.position(3));
        GLES20.glEnableVertexAttribArray(GLES20.glGetAttribLocation(this.I, "aPosition"));
        GLES20.glEnableVertexAttribArray(GLES20.glGetAttribLocation(this.I, "a_tex_coord"));
        GLES20.glUniform1i(GLES20.glGetUniformLocation(this.I, "sTexture"), 0);
        GLES20.glUniformMatrix4fv(GLES20.glGetUniformLocation(this.I, "uMVPMatrix"), 1, false, this.f702b, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, this.D);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glBindTexture(3553, 0);
        GLES20.glDisableVertexAttribArray(GLES20.glGetAttribLocation(this.I, "aPosition"));
        GLES20.glDisableVertexAttribArray(GLES20.glGetAttribLocation(this.I, "a_tex_coord"));
    }

    private int a(c cVar) {
        int i2 = (cVar.g != null && cVar.f == null && cVar.e == null && cVar.h == null) ? 1 : 0;
        if (cVar.g == null && cVar.f != null && cVar.e == null && cVar.h == null) {
            i2 = 2;
        }
        if (cVar.g == null && cVar.f == null && cVar.e != null && cVar.h == null) {
            i2 = 3;
        }
        if (cVar.g == null && cVar.f == null && cVar.e == null && cVar.h != null) {
            i2 = 4;
        }
        if (cVar.g != null && cVar.f != null && cVar.e == null && cVar.h == null) {
            i2 = 5;
        }
        if (cVar.g != null && cVar.f == null && cVar.e != null && cVar.h == null) {
            i2 = 6;
        }
        if (cVar.g == null && cVar.f == null && cVar.e != null && cVar.h != null) {
            i2 = 7;
        }
        if (cVar.g == null && cVar.f != null && cVar.e != null && cVar.h == null) {
            i2 = 8;
        }
        if (!(cVar.g == null || cVar.f == null || cVar.e == null || cVar.h != null)) {
            i2 = 9;
        }
        if (cVar.g == null && cVar.f != null && cVar.e == null && cVar.h != null) {
            i2 = 10;
        }
        if (cVar.g != null || cVar.f == null || cVar.e == null || cVar.h == null) {
            return i2;
        }
        return 11;
    }

    private void c(int i2, int i3) {
        c f2 = this.z.f(i2);
        if (i2 == 4) {
            int a2 = a(f2);
            if (a2 == 8 || a2 == 9 || a2 == 7) {
                int i4 = 0;
                if (i3 != 0) {
                    if (i3 == 1) {
                        i4 = 1;
                    } else if (i3 == 2) {
                        i4 = 2;
                    } else if (i3 == 3) {
                        i4 = 3;
                    }
                }
                a(f2, this.z.f(i4), a2, true, i3);
                return;
            }
            b(f2);
        } else if (f2.f670a == null || f2.f671b == null || f2.c == null || !f2.f670a.m() || !f2.f671b.m() || !f2.c.m()) {
            Log.e("FXSkeletalAnimationRenderer : ", "[c] ERROR: DrawMesh() - avatarRef mesh != CheckResourceValidation()");
        } else {
            int a3 = a(f2);
            if (this.at == h.e.CHECK_CLOTHES_SIZE && this.bH != null && this.bH.d() != h.c.Color) {
                a(f2, a3);
            } else if (a3 == 8 || a3 == 9 || a3 == 7 || a3 == 11) {
                c(f2, a3, true, i3);
            } else {
                a(f2, a3, true, i3);
            }
        }
    }

    private void a(k kVar, int i2, boolean z2, boolean z3) {
        int i3 = i2;
        if (kVar != null && !kVar.h() && kVar.m()) {
            GLES20.glUseProgram(this.J);
            if (z3) {
                GLES20.glEnable(2929);
            }
            if (kVar.P() == h.d.BODY) {
                GLES20.glUniform3f(this.aC, 1.0f, 0.2f, 0.1f);
            } else {
                GLES20.glUniform3f(this.aC, 1.0f, 0.1f, 0.05f);
            }
            if (this.at == h.e.CHECK_CLOTHES_SIZE && this.bH != null && this.bH.c() == h.f.SIZE_SIMULATION && (kVar.P() == h.d.INNER || kVar.P() == h.d.PANTS || kVar.P() == h.d.JACK || kVar.P() == h.d.COAT || kVar.P() == h.d.ONEPIECE)) {
                GLES20.glUniform1i(this.aD, this.bH.d().ordinal());
            } else {
                GLES20.glUniform1i(this.aD, 0);
            }
            GLES20.glUniform1f(this.aE, kVar.ac());
            GLES20.glUniform1f(this.aF, kVar.ad());
            GLES20.glUniform3f(this.aH, kVar.n()[0], kVar.n()[1], kVar.n()[2]);
            GLES20.glUniform1f(this.aI, kVar.o());
            GLES20.glUniform1f(GLES20.glGetUniformLocation(this.J, "uShoulderLengthMin"), this.Z);
            GLES20.glUniform1f(GLES20.glGetUniformLocation(this.J, "uShoulderLengthMax"), this.aa);
            GLES20.glUniform1f(GLES20.glGetUniformLocation(this.J, "uArmFilterMin"), this.ab);
            GLES20.glUniform1f(GLES20.glGetUniformLocation(this.J, "uArmFilterMax"), this.ac);
            GLES20.glUniform1i(GLES20.glGetUniformLocation(this.J, "uDrawPart"), this.ad);
            float[] w2 = kVar.w();
            float[] x2 = kVar.x();
            GLES20.glUniform3f(GLES20.glGetUniformLocation(this.J, "uTensionColor"), w2[0], w2[1], w2[2]);
            GLES20.glUniform3f(GLES20.glGetUniformLocation(this.J, "uPressureColor"), x2[0], x2[1], x2[2]);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, kVar.R());
            if (this.ae == -1) {
                GLES20.glUniform1i(this.aN, 0);
                GLES20.glActiveTexture(33985);
                GLES20.glBindTexture(3553, 0);
            } else if (kVar.T() != null) {
                GLES20.glActiveTexture(33985);
                GLES20.glBindTexture(3553, kVar.T()[this.ae]);
                GLES20.glUniform1i(this.aN, 1);
            } else {
                GLES20.glActiveTexture(33985);
                GLES20.glBindTexture(3553, 0);
                GLES20.glUniform1i(this.aN, 0);
            }
            GLES20.glBindBuffer(34962, kVar.F());
            GLES20.glVertexAttribPointer(this.aO, 3, 5126, false, 0, 0);
            GLES20.glEnableVertexAttribArray(this.aO);
            if (kVar.G() >= 0) {
                GLES20.glBindBuffer(34962, kVar.G());
                GLES20.glVertexAttribPointer(this.aP, 1, 5126, false, 0, 0);
                GLES20.glEnableVertexAttribArray(this.aP);
            }
            if (kVar.H() >= 0) {
                GLES20.glBindBuffer(34962, kVar.H());
                GLES20.glVertexAttribPointer(this.aQ, 1, 5126, false, 0, 0);
                GLES20.glEnableVertexAttribArray(this.aQ);
            }
            GLES20.glBindBuffer(34962, kVar.I());
            GLES20.glVertexAttribPointer(this.aR, 2, 5126, false, 0, 0);
            GLES20.glEnableVertexAttribArray(this.aR);
            if (this.aS >= 0 && kVar.J() >= 0) {
                GLES20.glBindBuffer(34962, kVar.J());
                GLES20.glVertexAttribPointer(this.aS, 3, 5126, false, 0, 0);
                GLES20.glEnableVertexAttribArray(this.aS);
            }
            GLES20.glBindBuffer(34962, kVar.L());
            GLES20.glVertexAttribPointer(this.aT, 4, 5126, false, 0, 0);
            GLES20.glEnableVertexAttribArray(this.aT);
            GLES20.glBindBuffer(34962, kVar.M());
            GLES20.glVertexAttribPointer(this.aU, 4, 5126, false, 0, 0);
            GLES20.glEnableVertexAttribArray(this.aU);
            GLES20.glBindBuffer(34962, kVar.K());
            GLES20.glVertexAttribPointer(this.aV, 2, 5126, false, 0, 0);
            GLES20.glEnableVertexAttribArray(this.aV);
            if (z2) {
                GLES20.glEnable(3042);
                GLES20.glBlendFunc(770, 771);
            }
            if (i3 != 0) {
                if (i3 != 1032) {
                    switch (i3) {
                        case 1028:
                            GLES20.glEnable(2884);
                            GLES20.glCullFace(1029);
                            break;
                        case 1029:
                            GLES20.glEnable(2884);
                            GLES20.glCullFace(1028);
                            break;
                    }
                } else {
                    GLES20.glDisable(2884);
                }
            }
            GLES20.glBindBuffer(34963, kVar.N());
            GLES20.glDrawElements(4, kVar.O(), 5123, 0);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, 0);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, 0);
            GLES20.glBindBuffer(34963, 0);
            GLES20.glBindBuffer(34962, 0);
            GLES20.glDisable(3042);
            GLES20.glDisable(2929);
            GLES20.glDisable(2884);
            GLES20.glDisableVertexAttribArray(this.aO);
            GLES20.glDisableVertexAttribArray(this.aR);
            if (this.aS >= 0) {
                GLES20.glDisableVertexAttribArray(this.aS);
            }
            GLES20.glDisableVertexAttribArray(this.aT);
            GLES20.glDisableVertexAttribArray(this.aU);
            GLES20.glDisableVertexAttribArray(this.aV);
        }
    }

    private void a(k kVar, k kVar2, int i2, boolean z2) {
        if (kVar == null) {
            Log.i("FXSkeletalAnimationRenderer : ", "DrawDQSModel_HEAD : currMesh is null.");
        } else if (!kVar.h()) {
            if (!kVar.m()) {
                Log.e("FXSkeletalAnimationRenderer : ", "DrawDQSModel_HEAD : currMesh is not valid");
                return;
            }
            GLES20.glUseProgram(this.K);
            GLES20.glEnable(2929);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, kVar.R());
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, kVar2.W());
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(3553, kVar2.X());
            GLES20.glUniform1f(GLES20.glGetUniformLocation(this.K, "uShadowFactor"), 1.0f);
            GLES20.glUniform1f(this.bb, kVar.ac());
            GLES20.glUniform3f(this.bc, kVar.n()[0], kVar.n()[1], kVar.n()[2]);
            GLES20.glUniform1f(this.bd, kVar.o());
            GLES20.glBindBuffer(34962, kVar.F());
            GLES20.glVertexAttribPointer(this.bj, 3, 5126, false, 0, 0);
            GLES20.glEnableVertexAttribArray(this.bj);
            GLES20.glBindBuffer(34962, kVar.I());
            GLES20.glVertexAttribPointer(this.bk, 2, 5126, false, 0, 0);
            GLES20.glEnableVertexAttribArray(this.bk);
            if (kVar.J() >= 0) {
                GLES20.glBindBuffer(34962, kVar.J());
                GLES20.glVertexAttribPointer(this.bl, 3, 5126, false, 0, 0);
                GLES20.glEnableVertexAttribArray(this.bl);
            }
            GLES20.glBindBuffer(34962, kVar.L());
            GLES20.glVertexAttribPointer(this.bm, 4, 5126, false, 0, 0);
            GLES20.glEnableVertexAttribArray(this.bm);
            GLES20.glBindBuffer(34962, kVar.M());
            GLES20.glVertexAttribPointer(this.bn, 4, 5126, false, 0, 0);
            GLES20.glEnableVertexAttribArray(this.bn);
            if (z2) {
                GLES20.glEnable(3042);
                GLES20.glBlendFunc(770, 771);
            }
            if (i2 != 0) {
                switch (i2) {
                    case 1028:
                        GLES20.glEnable(2884);
                        GLES20.glCullFace(1029);
                        break;
                    case 1029:
                        GLES20.glEnable(2884);
                        GLES20.glCullFace(1028);
                        break;
                }
            }
            GLES20.glBindBuffer(34963, kVar.N());
            GLES20.glDrawElements(4, kVar.O(), 5123, 0);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, 0);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, 0);
            GLES20.glBindBuffer(34963, 0);
            GLES20.glBindBuffer(34962, 0);
            GLES20.glDisable(3042);
            GLES20.glDisable(2884);
            GLES20.glDisable(2929);
            GLES20.glDisableVertexAttribArray(this.bj);
            GLES20.glDisableVertexAttribArray(this.bk);
        }
    }

    private void b(k kVar, k kVar2, int i2, boolean z2) {
        if (kVar == null || kVar.h()) {
            return;
        }
        if (!kVar.m()) {
            Log.e("FXSkeletalAnimationRenderer : ", "DrawDQSModel_HAIR : currMesh is not valid");
            return;
        }
        int i3 = 0;
        while (i3 < 3) {
            int i4 = i3 > 1 ? 1 : i3;
            GLES20.glUseProgram(this.L[i4]);
            if (i3 == 0) {
                GLES20.glEnable(2929);
                GLES20.glDepthFunc(515);
                GLES20.glDepthMask(true);
                GLES20.glDisable(3042);
                GLES20.glDisable(2884);
                GLES20.glUniform1fv(this.bs[i4], kVar.p().length, kVar.p(), 0);
            } else if (i3 == 1) {
                GLES20.glEnable(2929);
                GLES20.glDepthFunc(515);
                GLES20.glDepthMask(false);
                GLES20.glEnable(3042);
                GLES20.glBlendFunc(770, 771);
                GLES20.glEnable(2884);
                GLES20.glCullFace(1028);
            } else if (i3 == 2) {
                GLES20.glEnable(2929);
                GLES20.glDepthFunc(515);
                GLES20.glDepthMask(false);
                GLES20.glEnable(3042);
                GLES20.glBlendFunc(770, 771);
                GLES20.glEnable(2884);
                GLES20.glCullFace(1029);
            }
            GLES20.glUniform1f(this.bu[i4], kVar.ac());
            GLES20.glUniform1f(this.bv[i4], kVar.o());
            GLES20.glUniform1f(this.bt[i4], kVar.p()[13]);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, kVar.U());
            if (i4 == 0) {
                GLES20.glActiveTexture(33985);
                GLES20.glBindTexture(3553, kVar.V());
            }
            GLES20.glBindBuffer(34962, kVar.F());
            GLES20.glVertexAttribPointer(this.bA[i4], 3, 5126, false, 0, 0);
            GLES20.glEnableVertexAttribArray(this.bA[i4]);
            GLES20.glBindBuffer(34962, kVar.I());
            GLES20.glVertexAttribPointer(this.bB[i4], 2, 5126, false, 0, 0);
            GLES20.glEnableVertexAttribArray(this.bB[i4]);
            if (i4 == 0) {
                GLES20.glBindBuffer(34962, kVar.J());
                GLES20.glVertexAttribPointer(this.bC[i4], 3, 5126, false, 0, 0);
                GLES20.glEnableVertexAttribArray(this.bC[i4]);
            }
            GLES20.glBindBuffer(34962, kVar.L());
            GLES20.glVertexAttribPointer(this.bD[i4], 4, 5126, false, 0, 0);
            GLES20.glEnableVertexAttribArray(this.bD[i4]);
            GLES20.glBindBuffer(34962, kVar.M());
            GLES20.glVertexAttribPointer(this.bE[i4], 4, 5126, false, 0, 0);
            GLES20.glEnableVertexAttribArray(this.bE[i4]);
            GLES20.glBindBuffer(34963, kVar.N());
            GLES20.glDrawElements(4, kVar.O(), 5123, 0);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, 0);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, 0);
            GLES20.glBindBuffer(34963, 0);
            GLES20.glBindBuffer(34962, 0);
            GLES20.glDisableVertexAttribArray(this.bA[i4]);
            GLES20.glDisableVertexAttribArray(this.bB[i4]);
            if (i4 == 0) {
                GLES20.glDisableVertexAttribArray(this.bC[i4]);
            }
            GLES20.glDisableVertexAttribArray(this.bD[i4]);
            GLES20.glDisableVertexAttribArray(this.bE[i4]);
            i3++;
        }
        if (!(kVar2 == null || kVar == null)) {
            GLES20.glUseProgram(this.L[2]);
            GLES20.glEnable(2929);
            GLES20.glDepthFunc(515);
            GLES20.glDepthMask(true);
            GLES20.glDisable(3042);
            GLES20.glDisable(2884);
            GLES20.glUniform1fv(this.bs[2], kVar2.p().length, kVar2.p(), 0);
            GLES20.glUniform1f(this.bu[2], kVar.ac());
            GLES20.glUniform1f(this.bv[2], kVar.o());
            GLES20.glUniform1f(this.bt[2], 1.0f);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, kVar.U());
            GLES20.glBindBuffer(34962, kVar2.F());
            GLES20.glVertexAttribPointer(this.bA[2], 3, 5126, false, 0, 0);
            GLES20.glEnableVertexAttribArray(this.bA[2]);
            GLES20.glBindBuffer(34962, kVar2.I());
            GLES20.glVertexAttribPointer(this.bB[2], 2, 5126, false, 0, 0);
            GLES20.glEnableVertexAttribArray(this.bB[2]);
            GLES20.glBindBuffer(34962, kVar2.J());
            GLES20.glVertexAttribPointer(this.bC[2], 3, 5126, false, 0, 0);
            GLES20.glEnableVertexAttribArray(this.bC[2]);
            GLES20.glBindBuffer(34962, kVar2.L());
            GLES20.glVertexAttribPointer(this.bD[2], 4, 5126, false, 0, 0);
            GLES20.glEnableVertexAttribArray(this.bD[2]);
            GLES20.glBindBuffer(34962, kVar2.M());
            GLES20.glVertexAttribPointer(this.bE[2], 4, 5126, false, 0, 0);
            GLES20.glEnableVertexAttribArray(this.bE[2]);
            GLES20.glBindBuffer(34963, kVar2.N());
            GLES20.glDrawElements(4, kVar2.O(), 5123, 0);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, 0);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, 0);
            GLES20.glBindBuffer(34963, 0);
            GLES20.glBindBuffer(34962, 0);
            GLES20.glDisableVertexAttribArray(this.bA[2]);
            GLES20.glDisableVertexAttribArray(this.bB[2]);
            GLES20.glDisableVertexAttribArray(this.bC[2]);
            GLES20.glDisableVertexAttribArray(this.bD[2]);
            GLES20.glDisableVertexAttribArray(this.bE[2]);
        }
        GLES20.glDisable(2929);
        GLES20.glDepthMask(true);
        GLES20.glDisable(3042);
        GLES20.glDisable(2884);
    }

    public Bitmap a(float[] fArr, int i2, int i3, int i4, boolean z2, boolean z3) {
        int i5;
        int i6 = i2;
        int i7 = i3;
        int i8 = i4;
        Bitmap createBitmap = Bitmap.createBitmap(i6, i7, Bitmap.Config.ARGB_8888);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(i6 * i7 * 4);
        int[] iArr = {0};
        int[] iArr2 = {0};
        int[] iArr3 = {0};
        GLES20.glGenFramebuffers(1, iArr, 0);
        GLES20.glGenRenderbuffers(1, iArr2, 0);
        GLES20.glGenTextures(1, iArr3, 0);
        GLES20.glBindRenderbuffer(36161, iArr2[0]);
        GLES20.glRenderbufferStorage(36161, 35056, i6, i7);
        GLES20.glBindTexture(3553, iArr3[0]);
        GLES20.glTexImage2D(3553, 0, 6407, i2, i3, 0, 6407, 5121, (Buffer) null);
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        int[] iArr4 = iArr;
        GLES20.glBindFramebuffer(36160, iArr4[0]);
        int[] iArr5 = iArr3;
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, iArr5[0], 0);
        int[] iArr6 = iArr2;
        GLES20.glFramebufferRenderbuffer(36160, 36096, 36161, iArr6[0]);
        GLES20.glFramebufferRenderbuffer(36160, 36128, 36161, iArr6[0]);
        if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
            Log.i("FXSkeletalAnimationRenderer : ", "Capture framebuffer bind success.");
        } else {
            int glGetError = GLES20.glGetError();
            Log.i("FXSkeletalAnimationRenderer : ", "Capture framebuffer bind fails. gl error : " + glGetError);
        }
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glViewport(0, 0, i6, i7);
        GLES20.glBindFramebuffer(36160, iArr4[0]);
        GLES20.glClearColor(1.0f, 1.0f, 1.0f, 1.0f);
        GLES20.glClearStencil(0);
        GLES20.glClear(17664);
        if (z3) {
            h();
        }
        if (z2) {
            int a2 = a(this.z.f(i8));
            if (a2 == 8 || a2 == 9 || a2 == 7 || a2 == 11) {
                c(this.z.f(i8), a2, true, this.z.b(i8).k());
            } else {
                a(this.z.f(i8), a2, true, this.z.b(i8).k());
            }
        } else {
            c(this.z.f(i8), a(this.z.f(i8)), false, this.z.b(i8).k());
        }
        GLES20.glFinish();
        allocateDirect.position(0);
        int[] iArr7 = iArr5;
        GLES20.glReadPixels(0, 0, i2, i3, 6408, 5121, allocateDirect);
        createBitmap.copyPixelsFromBuffer(allocateDirect);
        GLES20.glBindFramebuffer(36160, 0);
        if (iArr4[0] != 0) {
            i5 = 1;
            GLES20.glDeleteFramebuffers(1, iArr4, 0);
        } else {
            i5 = 1;
        }
        if (iArr6[0] != 0) {
            GLES20.glDeleteRenderbuffers(i5, iArr6, 0);
        }
        if (iArr7[0] != 0) {
            GLES20.glDeleteTextures(i5, iArr7, 0);
        }
        android.graphics.Matrix matrix = new android.graphics.Matrix();
        matrix.postScale(1.0f, -1.0f);
        Bitmap createBitmap2 = Bitmap.createBitmap(createBitmap, 0, 0, createBitmap.getWidth(), createBitmap.getHeight(), matrix, true);
        if (createBitmap2 != null && !createBitmap2.equals(createBitmap)) {
            createBitmap.recycle();
        }
        return createBitmap2;
    }

    private void a(float[] fArr, float[] fArr2, int i2) {
        float[] fArr3 = fArr;
        int i3 = i2;
        int i4 = this.M;
        GLES20.glUseProgram(i4);
        GLES20.glDisable(2929);
        GLES20.glDisable(2960);
        float[] i5 = this.z.i(i3);
        float[] l2 = this.z.l(i3);
        if (i5 != null) {
            int length = i5.length;
            FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect((length * 32) / 8).order(ByteOrder.nativeOrder()).asFloatBuffer();
            asFloatBuffer.put(i5).position(0);
            int length2 = l2.length;
            FloatBuffer asFloatBuffer2 = ByteBuffer.allocateDirect((length2 * 32) / 8).order(ByteOrder.nativeOrder()).asFloatBuffer();
            asFloatBuffer2.put(l2).position(0);
            int glGetAttribLocation = GLES20.glGetAttribLocation(i4, "aPosition");
            int glGetUniformLocation = GLES20.glGetUniformLocation(i4, "uMVPMatrix");
            int glGetUniformLocation2 = GLES20.glGetUniformLocation(i4, "uColor");
            GLES20.glUseProgram(i4);
            GLES20.glEnableVertexAttribArray(glGetAttribLocation);
            FloatBuffer floatBuffer = asFloatBuffer2;
            int i6 = glGetUniformLocation2;
            GLES20.glVertexAttribPointer(glGetAttribLocation, 4, 5126, false, 0, asFloatBuffer);
            GLES20.glUniformMatrix4fv(glGetUniformLocation, 1, false, fArr3, 0);
            GLES20.glUniform4f(i6, fArr2[0], fArr2[1], fArr2[2], fArr2[3]);
            GLES20.glDrawArrays(0, 0, length / 4);
            GLES20.glVertexAttribPointer(glGetAttribLocation, 4, 5126, false, 0, floatBuffer);
            GLES20.glUniformMatrix4fv(glGetUniformLocation, 1, false, fArr3, 0);
            GLES20.glUniform4f(i6, 1.0f, 1.0f, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, 1.0f);
            GLES20.glDrawArrays(1, 0, length2 / 4);
            GLES20.glDisableVertexAttribArray(glGetAttribLocation);
        }
    }

    private void b(float[] fArr, float[] fArr2, int i2) {
        int i3 = i2;
        int i4 = this.M;
        GLES20.glUseProgram(i4);
        GLES20.glDisable(2929);
        GLES20.glDisable(2960);
        float[] j2 = this.z.j(i3);
        if (j2 != null) {
            float[] m2 = this.z.m(i3);
            float[] k2 = this.z.k(i3);
            int length = j2.length;
            FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect((length * 32) / 8).order(ByteOrder.nativeOrder()).asFloatBuffer();
            asFloatBuffer.put(j2).position(0);
            int length2 = m2.length;
            FloatBuffer asFloatBuffer2 = ByteBuffer.allocateDirect((length2 * 32) / 8).order(ByteOrder.nativeOrder()).asFloatBuffer();
            asFloatBuffer2.put(m2).position(0);
            int length3 = k2.length;
            FloatBuffer asFloatBuffer3 = ByteBuffer.allocateDirect((length3 * 32) / 8).order(ByteOrder.nativeOrder()).asFloatBuffer();
            asFloatBuffer3.put(k2).position(0);
            int glGetAttribLocation = GLES20.glGetAttribLocation(i4, "aPosition");
            int glGetUniformLocation = GLES20.glGetUniformLocation(i4, "uMVPMatrix");
            int glGetUniformLocation2 = GLES20.glGetUniformLocation(i4, "uColor");
            int glGetUniformLocation3 = GLES20.glGetUniformLocation(i4, "uPointSize");
            GLES20.glUniform2f(GLES20.glGetUniformLocation(i4, "uImageTrans"), this.z.b(i3).i[0], this.z.b(i3).i[1]);
            GLES20.glEnableVertexAttribArray(glGetAttribLocation);
            GLES20.glUniformMatrix4fv(glGetUniformLocation, 1, false, fArr, 0);
            GLES20.glUniform1f(glGetUniformLocation3, 5.0f);
            int i5 = glGetUniformLocation2;
            GLES20.glVertexAttribPointer(glGetAttribLocation, 4, 5126, false, 0, asFloatBuffer2);
            GLES20.glUniform4f(i5, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, 1.0f, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, 1.0f);
            GLES20.glDrawArrays(1, 0, 214);
            GLES20.glUniform4f(i5, 1.0f, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, 1.0f);
            GLES20.glDrawArrays(1, 214, (length2 / 4) - 214);
            int i6 = glGetAttribLocation;
            GLES20.glVertexAttribPointer(i6, 4, 5126, false, 0, asFloatBuffer.position(0));
            GLES20.glUniform4f(i5, 1.0f, 1.0f, 1.0f, 1.0f);
            GLES20.glDrawArrays(0, 0, 107);
            GLES20.glUniform4f(i5, 1.0f, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, 1.0f);
            GLES20.glDrawArrays(0, 107, (length / 4) - 107);
            GLES20.glVertexAttribPointer(i6, 4, 5126, false, 0, asFloatBuffer3.position(0));
            GLES20.glUniform4f(i5, 1.0f, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, 1.0f);
            GLES20.glDrawArrays(0, 0, length3 / 4);
            int i7 = i5;
            a(glGetAttribLocation, i7, glGetUniformLocation3, 15.0f, new float[]{GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, 1.0f, 1.0f}, asFloatBuffer, 108);
            GLES20.glDisableVertexAttribArray(glGetAttribLocation);
            GLES20.glDisable(2929);
        }
    }

    private void a(int i2, int i3, int i4, float f2, float[] fArr, FloatBuffer floatBuffer, int i5) {
        GLES20.glVertexAttribPointer(i2, 4, 5126, false, 0, floatBuffer.position(i5 * 4));
        GLES20.glUniform4f(i3, fArr[0], fArr[1], fArr[2], fArr[3]);
        GLES20.glUniform1f(i4, f2);
        GLES20.glDrawArrays(0, 0, 1);
    }

    private void a(c cVar, int i2, boolean z2, int i3) {
        boolean z3 = false;
        k kVar = null;
        if (i2 != 10) {
            switch (i2) {
                case 1:
                    if (cVar.g != null && cVar.g.k() == GlobalDefine.CLOTHES_CATEGORY_TYPE.Swimsuit) {
                        z3 = true;
                    }
                    if (z3) {
                        kVar = cVar.g;
                        break;
                    }
                    break;
                case 2:
                    kVar = cVar.f;
                    break;
                case 3:
                    kVar = cVar.e;
                    break;
                case 4:
                    if (cVar.h != null && cVar.h.k() == GlobalDefine.CLOTHES_CATEGORY_TYPE.Swimsuit) {
                        z3 = true;
                    }
                    kVar = cVar.h;
                    break;
                case 5:
                    kVar = cVar.f;
                    break;
                case 6:
                    kVar = cVar.e;
                    break;
            }
        } else {
            kVar = cVar.f;
        }
        if (z3) {
            a(cVar, kVar, z2);
        } else if (kVar == null || ((i2 != 10 && kVar.q() > 40.0f) || i3 == 3 || i3 == 2)) {
            a(cVar, z2);
        } else {
            b(cVar, i2, z2, i3);
        }
    }

    private void a(c cVar, int i2) {
        k kVar;
        k kVar2;
        this.ad = 0;
        this.ab = -1000.0f;
        this.ac = 1000.0f;
        this.Z = GlobalDefine.DEFAULT_AUTO_FILTER_VALUE;
        this.aa = 200.0f;
        k kVar3 = cVar.f670a;
        k kVar4 = null;
        switch (i2) {
            case 1:
                kVar2 = null;
                kVar4 = cVar.g;
                kVar = null;
                break;
            case 2:
                kVar = cVar.f;
                break;
            case 3:
                kVar2 = cVar.e;
                kVar = null;
                break;
            case 4:
                kVar = cVar.h;
                break;
            case 5:
                kVar4 = cVar.g;
                kVar = cVar.f;
                kVar2 = null;
                break;
            case 6:
                k kVar5 = cVar.g;
                kVar2 = cVar.e;
                kVar4 = kVar5;
                kVar = null;
                break;
            case 7:
                kVar = cVar.h;
                kVar2 = cVar.e;
                break;
            case 8:
                kVar = cVar.f;
                kVar2 = cVar.e;
                break;
            case 9:
                kVar4 = cVar.g;
                kVar = cVar.f;
                kVar2 = cVar.e;
                break;
            case 10:
                kVar = cVar.f;
                kVar2 = cVar.h;
                break;
            case 11:
                kVar4 = cVar.f;
                kVar = cVar.h;
                kVar2 = cVar.e;
                break;
            default:
                kVar = null;
                kVar2 = null;
                break;
        }
        kVar2 = null;
        GLES20.glEnable(32823);
        GLES20.glPolygonOffset(1.0f, 1200.0f);
        a(kVar2, 1029, true, true);
        a(kVar, 1029, true, true);
        a(kVar4, 1029, true, true);
        a(kVar3, 1028, true, true);
        GLES20.glPolygonOffset(1.0f, 800.0f);
        a(kVar4, 1028, true, true);
        GLES20.glPolygonOffset(1.0f, 400.0f);
        a(kVar, 1028, true, true);
        GLES20.glPolygonOffset(1.0f, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE);
        a(kVar2, 1028, true, true);
        GLES20.glDisable(32823);
        a(cVar.f671b, cVar.c, 0, false);
        b(cVar.c, cVar.d, 0, true);
        if (kVar == null) {
            a(cVar.i, 0, false, true);
        } else if (kVar.r() >= 3.0f) {
            a(cVar.i, 1028, false, true);
        }
    }

    private void a(c cVar, k kVar, boolean z2) {
        this.ad = 0;
        this.ab = -1000.0f;
        this.ac = 1000.0f;
        this.Z = GlobalDefine.DEFAULT_AUTO_FILTER_VALUE;
        this.aa = 200.0f;
        GLES20.glEnable(2929);
        GLES20.glEnable(32823);
        GLES20.glPolygonOffset(1.0f, 2000.0f);
        a(cVar.f670a, 1028, false, true);
        GLES20.glDisable(32823);
        if (z2) {
            a(kVar, 1032, false, true);
        }
        GLES20.glDisable(2929);
        b(cVar, false);
    }

    private void a(c cVar, boolean z2) {
        boolean z3;
        this.ad = 0;
        this.ab = -1000.0f;
        this.ac = 1000.0f;
        this.Z = GlobalDefine.DEFAULT_AUTO_FILTER_VALUE;
        this.aa = 200.0f;
        GLES20.glEnable(2929);
        GLES20.glEnable(2960);
        GLES20.glStencilOp(7680, 7680, 7681);
        if (cVar.h == null) {
            GLES20.glStencilFunc(518, 0, 65535);
            a(cVar.i, 0, false, true);
        } else if (cVar.h.r() >= 3.0f) {
            GLES20.glStencilFunc(518, 0, 65535);
            a(cVar.i, 0, false, true);
        }
        this.ab = -1000.0f;
        this.ac = 1000.0f;
        if (z2) {
            GLES20.glStencilFunc(518, 1, 65535);
            a(cVar.e, 1029, false, true);
            GLES20.glStencilFunc(518, 3, 65535);
            a(cVar.g, 1029, false, true);
            GLES20.glStencilFunc(518, 10, 65535);
            a(cVar.e, 1028, false, true);
            this.ab = GlobalDefine.DEFAULT_AUTO_FILTER_VALUE;
            if (cVar.e == null || cVar.h == null || cVar.e.q() >= cVar.h.q() + 15.0f) {
                z3 = false;
            } else {
                this.ab = 190.0f;
                z3 = true;
            }
            this.ac = 1000.0f;
            GLES20.glStencilFunc(518, 2, 65535);
            a(cVar.h, 1029, false, true);
            GLES20.glStencilFunc(518, 9, 65535);
            a(cVar.h, 1028, false, true);
        } else {
            z3 = false;
        }
        this.ab = -1000.0f;
        this.ac = 1000.0f;
        if (z2) {
            GLES20.glStencilFunc(518, 4, 65535);
            a(cVar.f, 1029, false, true);
            GLES20.glStencilFunc(518, 8, 65535);
            a(cVar.f, 1028, false, true);
            GLES20.glStencilFunc(518, 7, 65535);
            a(cVar.g, 1028, false, true);
        }
        GLES20.glStencilFunc(518, 6, 65535);
        a(cVar.f670a, 1028, false, true);
        this.ab = -1000.0f;
        this.ac = 1000.0f;
        GLES20.glDisable(2929);
        GLES20.glDisable(2960);
        b(cVar, z3);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0031, code lost:
        r6 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0038, code lost:
        r2 = null;
        r6 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0023, code lost:
        r19 = r6;
        r6 = r2;
        r2 = r19;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void b(net.fxgear.b.c r21, int r22, boolean r23, int r24) {
        /*
            r20 = this;
            r0 = r20
            r1 = r21
            r2 = r22
            r4 = r24
            net.fxgear.b.k r5 = r1.f670a
            r6 = 10
            r7 = 0
            if (r2 == r6) goto L_0x003b
            switch(r2) {
                case 0: goto L_0x0038;
                case 1: goto L_0x0033;
                case 2: goto L_0x002f;
                case 3: goto L_0x002c;
                case 4: goto L_0x0029;
                case 5: goto L_0x001f;
                case 6: goto L_0x001a;
                default: goto L_0x0012;
            }
        L_0x0012:
            java.lang.String r2 = "FXSkeletalAnimationRenderer : "
            java.lang.String r6 = "[c] DrawAvatarModelM1: layer error"
            android.util.Log.e(r2, r6)
            goto L_0x0038
        L_0x001a:
            net.fxgear.b.k r2 = r1.g
            net.fxgear.b.k r6 = r1.e
            goto L_0x0023
        L_0x001f:
            net.fxgear.b.k r2 = r1.g
            net.fxgear.b.k r6 = r1.f
        L_0x0023:
            r19 = r6
            r6 = r2
            r2 = r19
            goto L_0x0044
        L_0x0029:
            net.fxgear.b.k r2 = r1.h
            goto L_0x0031
        L_0x002c:
            net.fxgear.b.k r2 = r1.e
            goto L_0x0031
        L_0x002f:
            net.fxgear.b.k r2 = r1.f
        L_0x0031:
            r6 = r7
            goto L_0x0044
        L_0x0033:
            net.fxgear.b.k r2 = r1.g
            r6 = r2
            r2 = r7
            goto L_0x0044
        L_0x0038:
            r2 = r7
            r6 = r2
            goto L_0x0044
        L_0x003b:
            net.fxgear.b.k r2 = r1.f
            net.fxgear.b.k r6 = r1.h
            r19 = r7
            r7 = r6
            r6 = r19
        L_0x0044:
            r8 = 2929(0xb71, float:4.104E-42)
            android.opengl.GLES20.glEnable(r8)
            r9 = 2960(0xb90, float:4.148E-42)
            android.opengl.GLES20.glEnable(r9)
            r10 = 7681(0x1e01, float:1.0763E-41)
            r11 = 7680(0x1e00, float:1.0762E-41)
            r12 = 1028(0x404, float:1.44E-42)
            android.opengl.GLES20.glStencilOpSeparate(r12, r11, r11, r10)
            r13 = 1029(0x405, float:1.442E-42)
            android.opengl.GLES20.glStencilOpSeparate(r13, r11, r11, r10)
            r10 = 0
            r11 = 1
            if (r4 != r11) goto L_0x0075
            r4 = 1082130432(0x40800000, float:4.0)
            r14 = 1082130432(0x40800000, float:4.0)
            float r15 = r5.s()
            r16 = 1093629527(0x412f7657, float:10.966392)
            float r15 = r15 - r16
            float r15 = r15 * r14
            r14 = 1085018930(0x40ac1332, float:5.377343)
            float r15 = r15 / r14
            float r4 = r4 - r15
            goto L_0x008d
        L_0x0075:
            if (r4 != 0) goto L_0x008c
            r4 = 1056964608(0x3f000000, float:0.5)
            r14 = 1086324736(0x40c00000, float:6.0)
            float r15 = r5.s()
            r16 = 1097496412(0x416a775c, float:14.65414)
            float r15 = r15 - r16
            float r15 = r15 * r14
            r14 = 1089374608(0x40ee8990, float:7.4542923)
            float r15 = r15 / r14
            float r4 = r4 - r15
            goto L_0x008d
        L_0x008c:
            r4 = 0
        L_0x008d:
            r15 = 519(0x207, float:7.27E-43)
            r16 = 1084227584(0x40a00000, float:5.0)
            r9 = 65535(0xffff, float:9.1834E-41)
            r14 = 0
            if (r23 == 0) goto L_0x013d
            r18 = 100
            android.opengl.GLES20.glClearStencil(r18)
            r18 = 1024(0x400, float:1.435E-42)
            android.opengl.GLES20.glClear(r18)
            android.opengl.GLES20.glColorMask(r14, r14, r14, r14)
            android.opengl.GLES20.glDisable(r8)
            r0.ad = r14
            r8 = 1129119744(0x434d0000, float:205.0)
            r0.ab = r8
            r8 = 1129775104(0x43570000, float:215.0)
            r0.ac = r8
            r0.Z = r10
            r8 = 1128792064(0x43480000, float:200.0)
            r0.aa = r8
            android.opengl.GLES20.glDepthMask(r14)
            android.opengl.GLES20.glStencilFuncSeparate(r12, r15, r14, r9)
            android.opengl.GLES20.glStencilFuncSeparate(r13, r15, r14, r9)
            r0.a((net.fxgear.b.k) r2, (int) r14, (boolean) r14, (boolean) r11)
            r0.a((net.fxgear.b.k) r5, (int) r14, (boolean) r14, (boolean) r11)
            r8 = 2
            r0.ad = r8
            r8 = -998637568(0xffffffffc47a0000, float:-1000.0)
            r0.ab = r8
            r8 = 1148846080(0x447a0000, float:1000.0)
            r0.ac = r8
            float r8 = r5.s()
            r0.aa = r8
            r0.Z = r10
            if (r7 == 0) goto L_0x00f2
            float r8 = r5.s()
            float r8 = r8 + r4
            float r8 = r8 + r16
            r0.aa = r8
            r0.Z = r10
            android.opengl.GLES20.glDepthMask(r14)
            android.opengl.GLES20.glStencilFuncSeparate(r12, r15, r14, r9)
            android.opengl.GLES20.glStencilFuncSeparate(r13, r15, r14, r9)
            r0.a((net.fxgear.b.k) r7, (int) r14, (boolean) r14, (boolean) r11)
        L_0x00f2:
            float r8 = r5.s()
            float r8 = r8 + r4
            float r8 = r8 + r16
            r0.aa = r8
            r0.Z = r10
            android.opengl.GLES20.glDepthMask(r14)
            android.opengl.GLES20.glStencilFuncSeparate(r12, r15, r14, r9)
            android.opengl.GLES20.glStencilFuncSeparate(r13, r15, r14, r9)
            r0.a((net.fxgear.b.k) r2, (int) r14, (boolean) r14, (boolean) r11)
            r8 = 1148846080(0x447a0000, float:1000.0)
            r0.aa = r8
            r0.Z = r10
            android.opengl.GLES20.glDepthMask(r14)
            android.opengl.GLES20.glStencilFuncSeparate(r12, r15, r14, r9)
            android.opengl.GLES20.glStencilFuncSeparate(r13, r15, r14, r9)
            r0.a((net.fxgear.b.k) r6, (int) r14, (boolean) r14, (boolean) r11)
            float r8 = r5.s()
            float r8 = r8 + r4
            float r8 = r8 + r16
            r0.aa = r8
            r0.Z = r10
            android.opengl.GLES20.glDepthMask(r14)
            android.opengl.GLES20.glStencilFuncSeparate(r12, r15, r14, r9)
            android.opengl.GLES20.glStencilFuncSeparate(r13, r15, r14, r9)
            r0.a((net.fxgear.b.k) r5, (int) r14, (boolean) r14, (boolean) r11)
            android.opengl.GLES20.glColorMask(r11, r11, r11, r11)
            r8 = 2929(0xb71, float:4.104E-42)
            android.opengl.GLES20.glEnable(r8)
            android.opengl.GLES20.glDepthMask(r11)
        L_0x013d:
            r8 = 2
            r0.ad = r8
            r8 = -998637568(0xffffffffc47a0000, float:-1000.0)
            r0.ab = r8
            r8 = 1148846080(0x447a0000, float:1000.0)
            r0.ac = r8
            float r17 = r5.s()
            float r15 = r17 - r16
            r0.aa = r15
            r0.Z = r10
            r15 = 4
            r12 = 518(0x206, float:7.26E-43)
            android.opengl.GLES20.glStencilFuncSeparate(r13, r12, r15, r9)
            r0.a((net.fxgear.b.k) r5, (int) r13, (boolean) r14, (boolean) r11)
            r0.aa = r8
            r0.Z = r10
            r8 = 3
            android.opengl.GLES20.glStencilFuncSeparate(r13, r12, r8, r9)
            r0.a((net.fxgear.b.k) r6, (int) r13, (boolean) r14, (boolean) r11)
            float r8 = r5.s()
            float r8 = r8 + r4
            r15 = 1073741824(0x40000000, float:2.0)
            float r8 = r8 - r15
            r0.aa = r8
            r0.Z = r10
            r8 = 2
            android.opengl.GLES20.glStencilFuncSeparate(r13, r12, r8, r9)
            r0.a((net.fxgear.b.k) r2, (int) r13, (boolean) r14, (boolean) r11)
            if (r7 == 0) goto L_0x01a2
            float r8 = r5.s()
            float r8 = r8 + r4
            float r8 = r8 + r16
            r0.aa = r8
            r0.Z = r10
            android.opengl.GLES20.glStencilFuncSeparate(r13, r12, r11, r9)
            r0.a((net.fxgear.b.k) r7, (int) r13, (boolean) r14, (boolean) r11)
            float r8 = r5.s()
            float r8 = r8 + r4
            float r8 = r8 + r16
            r0.aa = r8
            r0.Z = r10
            r8 = 8
            r15 = 1028(0x404, float:1.44E-42)
            android.opengl.GLES20.glStencilFuncSeparate(r15, r12, r8, r9)
            r0.a((net.fxgear.b.k) r7, (int) r15, (boolean) r14, (boolean) r11)
            goto L_0x01a4
        L_0x01a2:
            r15 = 1028(0x404, float:1.44E-42)
        L_0x01a4:
            float r8 = r5.s()
            float r8 = r8 + r4
            r18 = 1073741824(0x40000000, float:2.0)
            float r8 = r8 - r18
            r0.aa = r8
            r0.Z = r10
            r8 = 7
            android.opengl.GLES20.glStencilFuncSeparate(r15, r12, r8, r9)
            r0.a((net.fxgear.b.k) r2, (int) r15, (boolean) r14, (boolean) r11)
            r8 = 1148846080(0x447a0000, float:1000.0)
            r0.aa = r8
            r0.Z = r10
            r8 = 6
            android.opengl.GLES20.glStencilFuncSeparate(r15, r12, r8, r9)
            r0.a((net.fxgear.b.k) r6, (int) r15, (boolean) r14, (boolean) r11)
            float r6 = r5.s()
            float r6 = r6 - r16
            r0.aa = r6
            r0.Z = r10
            r6 = 5
            android.opengl.GLES20.glStencilFuncSeparate(r15, r12, r6, r9)
            r0.a((net.fxgear.b.k) r5, (int) r15, (boolean) r14, (boolean) r11)
            r0.ad = r11
            r6 = -998637568(0xffffffffc47a0000, float:-1000.0)
            r0.ab = r6
            r6 = 1148846080(0x447a0000, float:1000.0)
            r0.ac = r6
            r0.aa = r6
            float r6 = r5.s()
            r0.Z = r6
            if (r23 == 0) goto L_0x02bf
            r6 = 100
            android.opengl.GLES20.glClearStencil(r6)
            r6 = 1024(0x400, float:1.435E-42)
            android.opengl.GLES20.glClear(r6)
            android.opengl.GLES20.glColorMask(r14, r14, r14, r14)
            r6 = 2929(0xb71, float:4.104E-42)
            android.opengl.GLES20.glDisable(r6)
            r0.ad = r11
            r6 = -998637568(0xffffffffc47a0000, float:-1000.0)
            r0.ab = r6
            r6 = 1148846080(0x447a0000, float:1000.0)
            r0.ac = r6
            r0.aa = r6
            float r6 = r5.s()
            float r6 = r6 - r4
            float r6 = r6 - r16
            r0.Z = r6
            android.opengl.GLES20.glDepthMask(r14)
            r6 = 10
            r8 = 1028(0x404, float:1.44E-42)
            r15 = 519(0x207, float:7.27E-43)
            android.opengl.GLES20.glStencilFuncSeparate(r8, r15, r6, r9)
            android.opengl.GLES20.glStencilFuncSeparate(r13, r15, r6, r9)
            r0.a((net.fxgear.b.k) r7, (int) r14, (boolean) r14, (boolean) r11)
            r0.a((net.fxgear.b.k) r2, (int) r14, (boolean) r14, (boolean) r11)
            r0.a((net.fxgear.b.k) r5, (int) r14, (boolean) r14, (boolean) r11)
            android.opengl.GLES20.glColorMask(r11, r11, r11, r11)
            r6 = 2929(0xb71, float:4.104E-42)
            android.opengl.GLES20.glEnable(r6)
            android.opengl.GLES20.glDepthMask(r11)
            r6 = 1148846080(0x447a0000, float:1000.0)
            r0.aa = r6
            float r8 = r5.s()
            float r8 = r8 + r16
            r0.Z = r8
            r8 = -998637568(0xffffffffc47a0000, float:-1000.0)
            r0.ab = r8
            r0.ac = r6
            r8 = 14
            android.opengl.GLES20.glStencilFuncSeparate(r13, r12, r8, r9)
            r0.a((net.fxgear.b.k) r5, (int) r13, (boolean) r14, (boolean) r11)
            r0.aa = r6
            float r8 = r5.s()
            float r8 = r8 - r4
            float r8 = r8 - r16
            r0.Z = r8
            r8 = 12
            android.opengl.GLES20.glStencilFuncSeparate(r13, r12, r8, r9)
            r0.a((net.fxgear.b.k) r2, (int) r13, (boolean) r14, (boolean) r11)
            if (r7 == 0) goto L_0x0292
            r0.aa = r6
            float r8 = r5.s()
            float r8 = r8 - r4
            float r8 = r8 - r16
            r0.Z = r8
            r8 = 11
            android.opengl.GLES20.glStencilFuncSeparate(r13, r12, r8, r9)
            r0.a((net.fxgear.b.k) r7, (int) r13, (boolean) r14, (boolean) r11)
            r0.aa = r6
            float r8 = r5.s()
            float r8 = r8 - r4
            float r8 = r8 - r16
            r0.Z = r8
            r8 = -998637568(0xffffffffc47a0000, float:-1000.0)
            r0.ab = r8
            r0.ac = r6
            r8 = 18
            r13 = 1028(0x404, float:1.44E-42)
            android.opengl.GLES20.glStencilFuncSeparate(r13, r12, r8, r9)
            r0.a((net.fxgear.b.k) r7, (int) r13, (boolean) r14, (boolean) r11)
            goto L_0x0294
        L_0x0292:
            r13 = 1028(0x404, float:1.44E-42)
        L_0x0294:
            r0.aa = r6
            float r7 = r5.s()
            float r7 = r7 - r4
            float r7 = r7 - r16
            r0.Z = r7
            r4 = -998637568(0xffffffffc47a0000, float:-1000.0)
            r0.ab = r4
            r0.ac = r6
            r4 = 17
            android.opengl.GLES20.glStencilFuncSeparate(r13, r12, r4, r9)
            r0.a((net.fxgear.b.k) r2, (int) r13, (boolean) r14, (boolean) r11)
            r0.aa = r6
            float r4 = r5.s()
            float r4 = r4 + r16
            r0.Z = r4
            r4 = 15
            android.opengl.GLES20.glStencilFuncSeparate(r13, r12, r4, r9)
            r0.a((net.fxgear.b.k) r5, (int) r13, (boolean) r14, (boolean) r11)
        L_0x02bf:
            if (r2 == 0) goto L_0x0311
            r4 = 2960(0xb90, float:4.148E-42)
            android.opengl.GLES20.glEnable(r4)
            android.opengl.GLES20.glClearStencil(r14)
            r4 = 1024(0x400, float:1.435E-42)
            android.opengl.GLES20.glClear(r4)
            android.opengl.GLES20.glColorMask(r14, r14, r14, r14)
            r4 = 2929(0xb71, float:4.104E-42)
            android.opengl.GLES20.glDisable(r4)
            android.opengl.GLES20.glDepthMask(r14)
            android.opengl.GLES20.glColorMask(r11, r11, r11, r11)
            android.opengl.GLES20.glEnable(r4)
            android.opengl.GLES20.glDepthMask(r11)
            r0.ad = r14
            r0.ab = r10
            r4 = 1128759296(0x43478000, float:199.5)
            r0.ac = r4
            float r4 = r5.s()
            r6 = 1065353216(0x3f800000, float:1.0)
            float r4 = r4 + r6
            r0.aa = r4
            float r4 = r5.s()
            float r4 = r4 - r16
            r0.Z = r4
            r4 = 7
            r6 = 1028(0x404, float:1.44E-42)
            android.opengl.GLES20.glStencilFuncSeparate(r6, r12, r4, r9)
            r0.a((net.fxgear.b.k) r2, (int) r6, (boolean) r14, (boolean) r11)
            r4 = 5
            android.opengl.GLES20.glStencilFuncSeparate(r6, r12, r4, r9)
            r0.a((net.fxgear.b.k) r5, (int) r6, (boolean) r14, (boolean) r11)
            r4 = 2960(0xb90, float:4.148E-42)
            android.opengl.GLES20.glDisable(r4)
        L_0x0311:
            r0.ad = r14
            r4 = -998637568(0xffffffffc47a0000, float:-1000.0)
            r0.ab = r4
            r4 = 1148846080(0x447a0000, float:1000.0)
            r0.ac = r4
            r0.Z = r10
            r4 = 1128792064(0x43480000, float:200.0)
            r0.aa = r4
            if (r23 == 0) goto L_0x0335
            if (r2 == 0) goto L_0x0335
            float r2 = r2.r()
            r3 = 1077936128(0x40400000, float:3.0)
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 < 0) goto L_0x033a
            net.fxgear.b.k r2 = r1.i
            r0.a((net.fxgear.b.k) r2, (int) r14, (boolean) r14, (boolean) r11)
            goto L_0x033a
        L_0x0335:
            net.fxgear.b.k r2 = r1.i
            r0.a((net.fxgear.b.k) r2, (int) r14, (boolean) r14, (boolean) r11)
        L_0x033a:
            r0.ad = r14
            r2 = -998637568(0xffffffffc47a0000, float:-1000.0)
            r0.ab = r2
            r2 = 1148846080(0x447a0000, float:1000.0)
            r0.ac = r2
            r2 = 0
            r0.Z = r2
            r2 = 1128792064(0x43480000, float:200.0)
            r0.aa = r2
            net.fxgear.b.k r2 = r1.f671b
            net.fxgear.b.k r3 = r1.c
            r0.a((net.fxgear.b.k) r2, (net.fxgear.b.k) r3, (int) r14, (boolean) r14)
            net.fxgear.b.k r2 = r1.c
            net.fxgear.b.k r1 = r1.d
            r3 = 1
            r0.b((net.fxgear.b.k) r2, (net.fxgear.b.k) r1, (int) r14, (boolean) r3)
            r1 = 2929(0xb71, float:4.104E-42)
            android.opengl.GLES20.glDisable(r1)
            r1 = 2960(0xb90, float:4.148E-42)
            android.opengl.GLES20.glDisable(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: net.fxgear.b.l.a(net.fxgear.b.d, java.lang.String, int, net.fxgear.b.p, boolean):void");
    }

    public static void a(k kVar, ArrayList<i> arrayList, String str, p pVar, int[] iArr, float[] fArr, short[] sArr, float[] fArr2, Bitmap bitmap, h.d dVar) {
        int i;
        float[] fArr3;
        int i2;
        float[] fArr4;
        float[] fArr5;
        k kVar2 = kVar;
        ByteBuffer wrap = ByteBuffer.wrap(e(str).c);
        wrap.order(ByteOrder.LITTLE_ENDIAN);
        wrap.rewind();
        int i3 = wrap.getInt();
        boolean z = (i3 & 1) != 0;
        boolean z2 = (i3 & 2) != 0;
        boolean z3 = (i3 & 4) != 0;
        boolean z4 = (i3 & 8) != 0;
        boolean z5 = (i3 & 16) != 0;
        boolean z6 = (i3 & 32) != 0;
        boolean z7 = (i3 & 64) != 0;
        boolean z8 = (i3 & 128) != 0;
        ArrayList arrayList2 = new ArrayList();
        if (z) {
            i = wrap.getInt();
            float[] fArr6 = new float[(i * 3)];
            for (int i4 = 0; i4 < i; i4++) {
                int i5 = i4 * 3;
                fArr6[i5 + 0] = -wrap.getFloat();
                fArr6[i5 + 1] = wrap.getFloat();
                fArr6[i5 + 2] = wrap.getFloat();
            }
        } else {
            i = 0;
        }
        if (z2) {
            if (i == 0) {
                i = wrap.getInt();
            }
            int i6 = i * 3;
            float[] fArr7 = new float[i6];
            for (int i7 = 0; i7 < i6; i7++) {
                fArr7[i7] = wrap.getFloat();
            }
        }
        if (z3) {
            if (i == 0) {
                i = wrap.getInt();
            }
            int i8 = i * 2;
            fArr3 = new float[i8];
            for (int i9 = 0; i9 < i8; i9++) {
                fArr3[i9] = wrap.getFloat();
            }
        } else {
            fArr3 = null;
        }
        if (z4) {
            int i10 = wrap.getInt();
            short[] sArr2 = new short[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                sArr2[i11] = Integer.valueOf(wrap.getInt()).shortValue();
            }
        }
        if (z5) {
            int i12 = wrap.getInt();
            int[] iArr2 = new int[i12];
            for (int i13 = 0; i13 < i12; i13++) {
                iArr2[i13] = wrap.getInt();
            }
        }
        if (z6) {
            int i14 = wrap.getInt();
            int[] iArr3 = new int[300];
            int[] iArr4 = new int[i14];
            for (int i15 = 0; i15 < i14; i15++) {
                iArr4[i15] = wrap.getInt();
            }
            for (int i16 = 0; i16 < i14; i16++) {
                byte[] bArr = new byte[wrap.getInt()];
                wrap.get(bArr);
                String str2 = new String(bArr);
                iArr3[i16] = d(str2);
                arrayList2.add(str2);
            }
            i2 = wrap.getInt();
            int i17 = i2 * 4;
            float[] fArr8 = new float[i17];
            float[] fArr9 = new float[i17];
            for (int i18 = 0; i18 < i2; i18++) {
                for (int i19 = 0; i19 < 4; i19++) {
                    int i20 = (i18 * 4) + i19;
                    int i21 = wrap.getInt();
                    if (i21 >= iArr3.length) {
                        Log.e("FXNativeImporter : ", "ID is not valid!! id : " + i21);
                        i21 = iArr3[0];
                    }
                    fArr8[i20] = (float) iArr3[i21];
                }
                for (int i22 = 0; i22 < 4; i22++) {
                    fArr9[(i18 * 4) + i22] = wrap.getFloat();
                }
            }
        } else {
            i2 = 0;
        }
        float[] fArr10 = {100000.0f, 100000.0f, 100000.0f};
        if (z7) {
            int i23 = wrap.getInt();
            fArr4 = new float[(i23 * 3)];
            for (int i24 = 0; i24 < i23; i24++) {
                int i25 = i24 * 3;
                fArr4[i25 + 0] = -wrap.getFloat();
                fArr4[i25 + 1] = wrap.getFloat();
                fArr4[i25 + 2] = wrap.getFloat();
            }
            fArr5 = new float[(i2 * 2)];
            if (pVar != null) {
                fArr10 = a(pVar, fArr4, iArr, fArr, fArr5, sArr, fArr2, bitmap);
            } else {
                for (int i26 = 0; i26 < i2; i26++) {
                    fArr5[i26] = 0.0f;
                }
            }
        } else {
            fArr5 = null;
            fArr4 = null;
        }
        if (z8) {
            int i27 = wrap.getInt();
            float[] fArr11 = new float[i27];
            for (int i28 = 0; i28 < i27; i28++) {
                fArr11[i28] = ((float) (wrap.get() & 255)) / 255.0f;
            }
            kVar2.j(fArr11);
        }
        kVar2.a(fArr4);
        kVar2.d(fArr5);
        kVar2.b(fArr10[0]);
        kVar2.c(fArr10[1]);
        kVar2.d(fArr10[2]);
        if (fArr3 != null) {
            kVar2.f(fArr3);
        }
    }

    public static float a(float[] fArr, float[] fArr2, float[] fArr3) {
        double abs = (double) Math.abs(((((fArr2[1] - fArr[1]) * fArr3[0]) - ((fArr2[0] - fArr[0]) * fArr3[1])) + (fArr2[0] * fArr[1])) - (fArr2[1] * fArr[0]));
        double sqrt = Math.sqrt((double) (((fArr2[1] - fArr[1]) * (fArr2[1] - fArr[1])) + ((fArr2[0] - fArr[0]) * (fArr2[0] - fArr[0]))));
        Double.isNaN(abs);
        return (float) (abs / sqrt);
    }

    public static float b(float[] fArr) {
        return (float) Math.sqrt((double) ((fArr[0] * fArr[0]) + (fArr[1] * fArr[1]) + (fArr[2] * fArr[2])));
    }

    public static int d(String str) {
        if (str.equals("ELBOW_LEFT_J")) {
            return 0;
        }
        if (str.equals("ELBOW_TWIST_LEFT_J")) {
            return 1;
        }
        if (str.equals("WRIST_LEFT_J")) {
            return 2;
        }
        if (str.equals("HAND_LEFT_J")) {
            return 3;
        }
        if (str.equals("INDEX_LEFT_1_J")) {
            return 4;
        }
        if (str.equals("INDEX_LEFT_2_J")) {
            return 5;
        }
        if (str.equals("INDEX_LEFT_3_J")) {
            return 6;
        }
        if (str.equals("INDEX_LEFT_4_END")) {
            return 7;
        }
        if (str.equals("MIDDLE_LEFT_1_J")) {
            return 8;
        }
        if (str.equals("MIDDLE_LEFT_2_J")) {
            return 9;
        }
        if (str.equals("MIDDLE_LEFT_3_J")) {
            return 10;
        }
        if (str.equals("MIDDLE_LEFT_4_END")) {
            return 11;
        }
        if (str.equals("PINKIE_LEFT_1_J")) {
            return 12;
        }
        if (str.equals("PINKIE_LEFT_2_J")) {
            return 13;
        }
        if (str.equals("PINKIE_LEFT_3_J")) {
            return 14;
        }
        if (str.equals("PINKIE_LEFT_4_END")) {
            return 15;
        }
        if (str.equals("RING_LEFT_1_J")) {
            return 16;
        }
        if (str.equals("RING_LEFT_2_J")) {
            return 17;
        }
        if (str.equals("RING_LEFT_3_J")) {
            return 18;
        }
        if (str.equals("RING_LEFT_4_END")) {
            return 19;
        }
        if (str.equals("THUMB_LEFT_1_J")) {
            return 20;
        }
        if (str.equals("THUMB_LEFT_2_J")) {
            return 21;
        }
        if (str.equals("THUMB_LEFT_3_J")) {
            return 22;
        }
        if (str.equals("THUMB_LEFT_4_END")) {
            return 23;
        }
        if (str.equals("ELBOW_RIGHT_J")) {
            return 24;
        }
        if (str.equals("ELBOW_TWIST_RIGHT_J")) {
            return 25;
        }
        if (str.equals("WRIST_RIGHT_J")) {
            return 26;
        }
        if (str.equals("HAND_RIGHT_J")) {
            return 27;
        }
        if (str.equals("INDEX_RIGHT_1_J")) {
            return 28;
        }
        if (str.equals("INDEX_RIGHT_2_J")) {
            return 29;
        }
        if (str.equals("INDEX_RIGHT_3_J")) {
            return 30;
        }
        if (str.equals("INDEX_RIGHT_4_END")) {
            return 31;
        }
        if (str.equals("MIDDLE_RIGHT_1_J")) {
            return 32;
        }
        if (str.equals("MIDDLE_RIGHT_2_J")) {
            return 33;
        }
        if (str.equals("MIDDLE_RIGHT_3_J")) {
            return 34;
        }
        if (str.equals("MIDDLE_RIGHT_4_END")) {
            return 35;
        }
        if (str.equals("PINKIE_RIGHT_1_J")) {
            return 36;
        }
        if (str.equals("PINKIE_RIGHT_2_J")) {
            return 37;
        }
        if (str.equals("PINKIE_RIGHT_3_J")) {
            return 38;
        }
        if (str.equals("PINKIE_RIGHT_4_END")) {
            return 39;
        }
        if (str.equals("RING_RIGHT_1_J")) {
            return 40;
        }
        if (str.equals("RING_RIGHT_2_J")) {
            return 41;
        }
        if (str.equals("RING_RIGHT_3_J")) {
            return 42;
        }
        if (str.equals("RING_RIGHT_4_END")) {
            return 43;
        }
        if (str.equals("THUMB_RIGHT_1_J")) {
            return 44;
        }
        if (str.equals("THUMB_RIGHT_2_J")) {
            return 45;
        }
        if (str.equals("THUMB_RIGHT_3_J")) {
            return 46;
        }
        if (str.equals("THUMB_RIGHT_4_END")) {
            return 47;
        }
        if (str.equals("ANKLE_LEFT_J")) {
            return 48;
        }
        if (str.equals("FOOT_LEFT_1_J")) {
            return 49;
        }
        if (str.equals("FOOT_LEFT_2_END")) {
            return 50;
        }
        if (str.equals("KNEE_LEFT_J")) {
            return 51;
        }
        if (str.equals("ANKLE_RIGHT_J")) {
            return 52;
        }
        if (str.equals("FOOT_RIGHT_1_J")) {
            return 53;
        }
        if (str.equals("FOOT_RIGHT_2_END")) {
            return 54;
        }
        if (str.equals("KNEE_RIGHT_J")) {
            return 55;
        }
        if (str.equals("BELLY_J")) {
            return 56;
        }
        if (str.equals("BREAST_LEFT_END")) {
            return 57;
        }
        if (str.equals("BREAST_LEFT_J")) {
            return 58;
        }
        if (str.equals("BREAST_RIGHT_END")) {
            return 59;
        }
        if (str.equals("BREAST_RIGHT_J")) {
            return 60;
        }
        if (str.equals("CHEST_J")) {
            return 61;
        }
        if (str.equals("CLAVICLE_LEFT_J")) {
            return 62;
        }
        if (str.equals("CLAVICLE_RIGHT_J")) {
            return 63;
        }
        if (str.equals("DO")) {
            return 64;
        }
        if (str.equals("HIP_CENTER_J")) {
            return 65;
        }
        if (str.equals("HIP_CENTER_SIZE_J")) {
            return 66;
        }
        if (str.equals("HIP_LEFT_J")) {
            return 67;
        }
        if (str.equals("HIP_RIGHT_J1")) {
            return 68;
        }
        if (str.equals("PELVIS_J")) {
            return 69;
        }
        if (str.equals("SHOULDER_LEFT_J")) {
            return 70;
        }
        if (str.equals("SHOULDER_RIGHT_J")) {
            return 71;
        }
        if (str.equals("SHOULDER_SIZE_J")) {
            return 72;
        }
        if (str.equals("SPINE_J")) {
            return 73;
        }
        if (str.equals("Head_End")) {
            return 74;
        }
        if (str.equals("Head_J")) {
            return 75;
        }
        if (str.equals("Jaw")) {
            return 76;
        }
        if (str.equals("LB")) {
            return 77;
        }
        if (str.equals("LC")) {
            return 78;
        }
        if (str.equals("LF")) {
            return 79;
        }
        if (str.equals("LL")) {
            return 80;
        }
        if (str.equals("LN")) {
            return 81;
        }
        if (str.equals("LO_down")) {
            return 82;
        }
        if (str.equals("LO_up")) {
            return 83;
        }
        if (str.equals("LP")) {
            return 84;
        }
        if (str.equals("LT")) {
            return 85;
        }
        if (str.equals("LZ")) {
            return 86;
        }
        if (str.equals("MM")) {
            return 87;
        }
        if (str.equals("Mouth_root")) {
            return 88;
        }
        if (str.equals("NECK_J")) {
            return 89;
        }
        if (str.equals("PR")) {
            return 90;
        }
        if (str.equals("RB")) {
            return 91;
        }
        if (str.equals("RC")) {
            return 92;
        }
        if (str.equals("RF")) {
            return 93;
        }
        if (str.equals("RN")) {
            return 94;
        }
        if (str.equals("RO_down")) {
            return 95;
        }
        if (str.equals("RO_up")) {
            return 96;
        }
        if (str.equals("RP")) {
            return 97;
        }
        if (str.equals("RR")) {
            return 98;
        }
        if (str.equals("RT")) {
            return 99;
        }
        if (str.equals("RZ")) {
            return 100;
        }
        if (str.equals("UO")) {
            return 101;
        }
        if (str.equals("eye_root")) {
            return 102;
        }
        if (str.equals("teeth_down")) {
            return 103;
        }
        if (str.equals("teeth_up")) {
            return 104;
        }
        if (str.equals("tongue1")) {
            return 105;
        }
        if (str.equals("tongue2")) {
            return 106;
        }
        if (str.equals("tongue3")) {
            return 107;
        }
        if (str.equals("hair_root")) {
            return 108;
        }
        if (str.equals("bl_joint1")) {
            return 109;
        }
        if (str.equals("bl_joint2")) {
            return 110;
        }
        if (str.equals("bl_joint3")) {
            return 111;
        }
        if (str.equals("bl_joint4")) {
            return 112;
        }
        if (str.equals("bl_joint5e")) {
            return 113;
        }
        if (str.equals("br_joint1")) {
            return 114;
        }
        if (str.equals("br_joint2")) {
            return 115;
        }
        if (str.equals("br_joint3")) {
            return 116;
        }
        if (str.equals("br_joint4")) {
            return 117;
        }
        if (str.equals("br_joint5e")) {
            return 118;
        }
        if (str.equals("f_joint1")) {
            return 119;
        }
        if (str.equals("f_joint2")) {
            return 120;
        }
        if (str.equals("f_joint3")) {
            return 121;
        }
        if (str.equals("f_joint4e")) {
            return 122;
        }
        if (str.equals("l_joint1")) {
            return 123;
        }
        if (str.equals("l_joint2")) {
            return 124;
        }
        if (str.equals("l_joint3")) {
            return 125;
        }
        if (str.equals("l_joint4")) {
            return 126;
        }
        if (str.equals("l_joint5e")) {
            return 127;
        }
        if (str.equals("r_joint1")) {
            return 128;
        }
        if (str.equals("r_joint2")) {
            return 129;
        }
        if (str.equals("r_joint3")) {
            return 130;
        }
        if (str.equals("r_joint4")) {
            return 131;
        }
        return str.equals("r_joint5e") ? 132 : -1;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0111, code lost:
        r11 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0123, code lost:
        r11 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x013d, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x013e, code lost:
        r0.printStackTrace();
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0123 A[ExcHandler: all (th java.lang.Throwable), Splitter:B:4:0x0009] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0133 A[SYNTHETIC, Splitter:B:58:0x0133] */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0139 A[SYNTHETIC, Splitter:B:62:0x0139] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static net.fxgear.b.l.a e(java.lang.String r11) {
        /*
            r0 = 0
            java.io.RandomAccessFile r1 = new java.io.RandomAccessFile     // Catch:{ IOException -> 0x012c }
            java.lang.String r2 = "r"
            r1.<init>(r11, r2)     // Catch:{ IOException -> 0x012c }
            r11 = 2
            byte[] r2 = new byte[r11]     // Catch:{ IOException -> 0x0125, all -> 0x0123 }
            r1.read(r2)     // Catch:{ IOException -> 0x0125, all -> 0x0123 }
            r3 = 0
            byte r4 = r2[r3]     // Catch:{ IOException -> 0x0125, all -> 0x0123 }
            r5 = 70
            if (r4 != r5) goto L_0x0113
            r4 = 1
            byte r2 = r2[r4]     // Catch:{ IOException -> 0x0125, all -> 0x0123 }
            r5 = 88
            if (r2 == r5) goto L_0x001e
            goto L_0x0113
        L_0x001e:
            r2 = 4
            byte[] r5 = new byte[r2]     // Catch:{ IOException -> 0x0125, all -> 0x0123 }
            r1.read(r5)     // Catch:{ IOException -> 0x0125, all -> 0x0123 }
            java.nio.ByteBuffer r5 = java.nio.ByteBuffer.wrap(r5)     // Catch:{ IOException -> 0x0125, all -> 0x0123 }
            java.nio.ByteOrder r6 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ IOException -> 0x0125, all -> 0x0123 }
            java.nio.ByteBuffer r5 = r5.order(r6)     // Catch:{ IOException -> 0x0125, all -> 0x0123 }
            int r5 = r5.getInt()     // Catch:{ IOException -> 0x0125, all -> 0x0123 }
            if (r5 > 0) goto L_0x0053
            java.lang.String r11 = "FXNativeImporter : "
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0125, all -> 0x0123 }
            r2.<init>()     // Catch:{ IOException -> 0x0125, all -> 0x0123 }
            java.lang.String r3 = "[c] ERROR: LoadPackageBin - head length! "
            r2.append(r3)     // Catch:{ IOException -> 0x0125, all -> 0x0123 }
            r2.append(r5)     // Catch:{ IOException -> 0x0125, all -> 0x0123 }
            java.lang.String r2 = r2.toString()     // Catch:{ IOException -> 0x0125, all -> 0x0123 }
            android.util.Log.e(r11, r2)     // Catch:{ IOException -> 0x0125, all -> 0x0123 }
            r1.close()     // Catch:{ IOException -> 0x004e }
            goto L_0x0052
        L_0x004e:
            r11 = move-exception
            r11.printStackTrace()
        L_0x0052:
            return r0
        L_0x0053:
            byte[] r5 = new byte[r5]     // Catch:{ IOException -> 0x0125, all -> 0x0123 }
            r1.read(r5)     // Catch:{ IOException -> 0x0125, all -> 0x0123 }
            java.nio.ByteBuffer r5 = java.nio.ByteBuffer.wrap(r5)     // Catch:{ IOException -> 0x0125, all -> 0x0123 }
            java.nio.ByteOrder r6 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ IOException -> 0x0125, all -> 0x0123 }
            java.nio.ByteBuffer r5 = r5.order(r6)     // Catch:{ IOException -> 0x0125, all -> 0x0123 }
            int r6 = r5.getInt()     // Catch:{ IOException -> 0x0125, all -> 0x0123 }
            int r7 = r5.getInt()     // Catch:{ IOException -> 0x0125, all -> 0x0123 }
            int r5 = r5.getInt()     // Catch:{ IOException -> 0x0125, all -> 0x0123 }
            java.lang.String r8 = "FXNativeImporter : "
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0125, all -> 0x0123 }
            r9.<init>()     // Catch:{ IOException -> 0x0125, all -> 0x0123 }
            java.lang.String r10 = "[c] LoadPackageBin - head version "
            r9.append(r10)     // Catch:{ IOException -> 0x0125, all -> 0x0123 }
            r9.append(r6)     // Catch:{ IOException -> 0x0125, all -> 0x0123 }
            java.lang.String r10 = ", "
            r9.append(r10)     // Catch:{ IOException -> 0x0125, all -> 0x0123 }
            r9.append(r7)     // Catch:{ IOException -> 0x0125, all -> 0x0123 }
            java.lang.String r10 = ", "
            r9.append(r10)     // Catch:{ IOException -> 0x0125, all -> 0x0123 }
            r9.append(r5)     // Catch:{ IOException -> 0x0125, all -> 0x0123 }
            java.lang.String r9 = r9.toString()     // Catch:{ IOException -> 0x0125, all -> 0x0123 }
            android.util.Log.i(r8, r9)     // Catch:{ IOException -> 0x0125, all -> 0x0123 }
            net.fxgear.b.l$a r8 = new net.fxgear.b.l$a     // Catch:{ IOException -> 0x0125, all -> 0x0123 }
            r8.<init>()     // Catch:{ IOException -> 0x0125, all -> 0x0123 }
            r8.f699a = r6     // Catch:{ IOException -> 0x0111, all -> 0x0123 }
            r8.f700b = r7     // Catch:{ IOException -> 0x0111, all -> 0x0123 }
        L_0x009d:
            if (r3 >= r5) goto L_0x0108
            byte[] r0 = new byte[r2]     // Catch:{ IOException -> 0x0111, all -> 0x0123 }
            r1.read(r0)     // Catch:{ IOException -> 0x0111, all -> 0x0123 }
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.wrap(r0)     // Catch:{ IOException -> 0x0111, all -> 0x0123 }
            java.nio.ByteOrder r6 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ IOException -> 0x0111, all -> 0x0123 }
            java.nio.ByteBuffer r0 = r0.order(r6)     // Catch:{ IOException -> 0x0111, all -> 0x0123 }
            int r0 = r0.getInt()     // Catch:{ IOException -> 0x0111, all -> 0x0123 }
            byte[] r6 = new byte[r2]     // Catch:{ IOException -> 0x0111, all -> 0x0123 }
            r1.read(r6)     // Catch:{ IOException -> 0x0111, all -> 0x0123 }
            java.nio.ByteBuffer r6 = java.nio.ByteBuffer.wrap(r6)     // Catch:{ IOException -> 0x0111, all -> 0x0123 }
            java.nio.ByteOrder r7 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ IOException -> 0x0111, all -> 0x0123 }
            java.nio.ByteBuffer r6 = r6.order(r7)     // Catch:{ IOException -> 0x0111, all -> 0x0123 }
            int r6 = r6.getInt()     // Catch:{ IOException -> 0x0111, all -> 0x0123 }
            java.lang.String r7 = "FXNativeImporter : "
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0111, all -> 0x0123 }
            r9.<init>()     // Catch:{ IOException -> 0x0111, all -> 0x0123 }
            java.lang.String r10 = "[c] LoadPackageBin - data "
            r9.append(r10)     // Catch:{ IOException -> 0x0111, all -> 0x0123 }
            r9.append(r0)     // Catch:{ IOException -> 0x0111, all -> 0x0123 }
            java.lang.String r10 = ", "
            r9.append(r10)     // Catch:{ IOException -> 0x0111, all -> 0x0123 }
            r9.append(r6)     // Catch:{ IOException -> 0x0111, all -> 0x0123 }
            java.lang.String r9 = r9.toString()     // Catch:{ IOException -> 0x0111, all -> 0x0123 }
            android.util.Log.i(r7, r9)     // Catch:{ IOException -> 0x0111, all -> 0x0123 }
            byte[] r6 = new byte[r6]     // Catch:{ IOException -> 0x0111, all -> 0x0123 }
            if (r0 != r4) goto L_0x00ed
            r1.read(r6)     // Catch:{ IOException -> 0x0111, all -> 0x0123 }
            r8.c = r6     // Catch:{ IOException -> 0x0111, all -> 0x0123 }
            goto L_0x0105
        L_0x00ed:
            if (r0 != r11) goto L_0x00f5
            r1.read(r6)     // Catch:{ IOException -> 0x0111, all -> 0x0123 }
            r8.d = r6     // Catch:{ IOException -> 0x0111, all -> 0x0123 }
            goto L_0x0105
        L_0x00f5:
            r7 = 3
            if (r0 != r7) goto L_0x00fe
            r1.read(r6)     // Catch:{ IOException -> 0x0111, all -> 0x0123 }
            r8.e = r6     // Catch:{ IOException -> 0x0111, all -> 0x0123 }
            goto L_0x0105
        L_0x00fe:
            if (r0 != r2) goto L_0x0105
            r1.read(r6)     // Catch:{ IOException -> 0x0111, all -> 0x0123 }
            r8.f = r6     // Catch:{ IOException -> 0x0111, all -> 0x0123 }
        L_0x0105:
            int r3 = r3 + 1
            goto L_0x009d
        L_0x0108:
            r1.close()     // Catch:{ IOException -> 0x010c }
            goto L_0x0136
        L_0x010c:
            r11 = move-exception
            r11.printStackTrace()
            goto L_0x0136
        L_0x0111:
            r11 = move-exception
            goto L_0x0127
        L_0x0113:
            java.lang.String r11 = "FXNativeImporter : "
            java.lang.String r2 = "[c] ERROR: LoadPackageBin - head fx!"
            android.util.Log.e(r11, r2)     // Catch:{ IOException -> 0x0125, all -> 0x0123 }
            r1.close()     // Catch:{ IOException -> 0x011e }
            goto L_0x0122
        L_0x011e:
            r11 = move-exception
            r11.printStackTrace()
        L_0x0122:
            return r0
        L_0x0123:
            r11 = move-exception
            goto L_0x0137
        L_0x0125:
            r11 = move-exception
            r8 = r0
        L_0x0127:
            r0 = r1
            goto L_0x012e
        L_0x0129:
            r11 = move-exception
            r1 = r0
            goto L_0x0137
        L_0x012c:
            r11 = move-exception
            r8 = r0
        L_0x012e:
            r11.printStackTrace()     // Catch:{ all -> 0x0129 }
            if (r0 == 0) goto L_0x0136
            r0.close()     // Catch:{ IOException -> 0x010c }
        L_0x0136:
            return r8
        L_0x0137:
            if (r1 == 0) goto L_0x0141
            r1.close()     // Catch:{ IOException -> 0x013d }
            goto L_0x0141
        L_0x013d:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0141:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: net.fxgear.b.l.e(java.lang.String):net.fxgear.b.l$a");
    }
}
