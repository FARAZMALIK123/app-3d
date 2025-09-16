package net.fxgear.fitnshop.b;

import a.a.a.a;
import a.a.a.h;
import a.a.a.m;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.KeyEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;
import net.fxgear.fitnshop.b.d;

/* compiled from: FXCameraUtilwithCamera */
public class FXCameraUtilwithCamera implements View.OnKeyListener {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final String f932a = e.class.getSimpleName();

    /* renamed from: b  reason: collision with root package name */
    private Context f933b;
    private h c = null;
    private SurfaceView d = null;
    private SurfaceHolder e = null;
    /* access modifiers changed from: private */
    public b f = null;
    /* access modifiers changed from: private */
    public d.a g;
    /* access modifiers changed from: private */
    public boolean h = false;
    private final int i = 21;
    private final int j = 22;
    private final int k = 23;
    private final int l = 24;
    private Handler m = new Handler() {
        public void handleMessage(Message message) {
            if (message != null) {
                switch (message.what) {
                    case 21:
                        e.this.a((byte[]) message.obj, message.arg1, message.arg2);
                        return;
                    case 22:
                        if (e.this.f != null) {
                            e.this.f.a((Handler) this, 21);
                            return;
                        }
                        return;
                    case 23:
                        Log.d(e.this.f932a, "Got decode succeeded message");
                        m mVar = (m) message.obj;
                        String a2 = e.this.f932a;
                        Log.e(a2, "result : " + mVar);
                        if (e.this.g != null) {
                            e.this.g.a(1, mVar == null ? null : mVar.toString());
                            return;
                        }
                        return;
                    case 24:
                        Log.d(e.this.f932a, "take a picture");
                        if (e.this.g != null) {
                            e.this.g.a((byte[]) message.obj, message.arg1);
                        }
                        boolean unused = e.this.h = false;
                        return;
                    default:
                        return;
                }
            }
        }
    };

    public boolean onKey(View view, int i2, KeyEvent keyEvent) {
        return i2 == 80 || i2 == 27;
    }

    public e(Context context, d.a aVar) {
        Log.i(this.f932a, "FXCameraUtilwithCamera()+");
        this.f933b = context;
        this.g = aVar;
        d();
    }

    public void a(SurfaceView surfaceView) {
        Log.d(this.f932a, "SetCameraSurfaceView()+");
        this.d = surfaceView;
        this.e = this.d.getHolder();
    }

    public void a(int i2) throws Exception {
        Log.d(this.f932a, "StartCameraForDecodingQRCode()+");
        if (this.f == null) {
            this.f = new b(this.f933b);
        }
        this.f.a(i2, this.e, this.d.getWidth(), this.d.getHeight());
        this.f.c();
        this.f.a(this.m, 21);
    }

    public void b(int i2) throws Exception {
        Log.d(this.f932a, "StartCamera()+");
        if (this.f == null) {
            this.f = new b(this.f933b);
        }
        this.f.a(i2, this.e, this.d.getWidth(), this.d.getHeight());
        this.f.c();
    }

    public void a() {
        Log.d(this.f932a, "StopCamera()+");
        if (this.m != null) {
            this.m.removeCallbacksAndMessages((Object) null);
        }
        if (this.f != null) {
            this.f.d();
            this.f.b();
        }
        this.h = false;
    }

    public void b() {
        if (this.h) {
            Log.e(this.f932a, "It is taking picture");
            return;
        }
        this.h = true;
        if (this.f != null) {
            this.f.b(this.m, 24);
        }
    }

    private void d() {
        Log.d(this.f932a, "InitMultiFormatReader()+");
        EnumMap enumMap = new EnumMap(a.a.a.e.class);
        EnumSet<E> noneOf = EnumSet.noneOf(a.class);
        if (d.f930a) {
            noneOf.addAll(c.f929b);
        }
        if (d.f931b) {
            noneOf.addAll(c.c);
        }
        if (d.c) {
            noneOf.addAll(c.d);
        }
        enumMap.put(a.a.a.e.POSSIBLE_FORMATS, noneOf);
        this.c = new h();
        this.c.a((Map<a.a.a.e, ?>) enumMap);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0066 A[Catch:{ all -> 0x004a, Exception -> 0x008d }] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0079 A[Catch:{ all -> 0x004a, Exception -> 0x008d }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(byte[] r7, int r8, int r9) {
        /*
            r6 = this;
            java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x008d }
            int r0 = r7.length     // Catch:{ Exception -> 0x008d }
            byte[] r0 = new byte[r0]     // Catch:{ Exception -> 0x008d }
            r1 = 0
            r2 = 0
        L_0x0008:
            if (r2 >= r9) goto L_0x0020
            r3 = 0
        L_0x000b:
            if (r3 >= r8) goto L_0x001d
            int r4 = r3 * r9
            int r4 = r4 + r9
            int r4 = r4 - r2
            int r4 = r4 + -1
            int r5 = r2 * r8
            int r5 = r5 + r3
            byte r5 = r7[r5]     // Catch:{ Exception -> 0x008d }
            r0[r4] = r5     // Catch:{ Exception -> 0x008d }
            int r3 = r3 + 1
            goto L_0x000b
        L_0x001d:
            int r2 = r2 + 1
            goto L_0x0008
        L_0x0020:
            net.fxgear.fitnshop.b.b r7 = r6.f     // Catch:{ Exception -> 0x008d }
            r1 = 0
            if (r7 == 0) goto L_0x002b
            net.fxgear.fitnshop.b.g r7 = new net.fxgear.fitnshop.b.g     // Catch:{ Exception -> 0x008d }
            r7.<init>(r0, r9, r8)     // Catch:{ Exception -> 0x008d }
            goto L_0x002c
        L_0x002b:
            r7 = r1
        L_0x002c:
            r8 = -4
            if (r7 == 0) goto L_0x0064
            a.a.a.c r9 = new a.a.a.c     // Catch:{ Exception -> 0x008d }
            a.a.a.b.j r0 = new a.a.a.b.j     // Catch:{ Exception -> 0x008d }
            r0.<init>(r7)     // Catch:{ Exception -> 0x008d }
            r9.<init>(r0)     // Catch:{ Exception -> 0x008d }
            a.a.a.h r7 = r6.c     // Catch:{ Exception -> 0x008d }
            if (r7 == 0) goto L_0x0064
            a.a.a.h r7 = r6.c     // Catch:{ NotFoundException -> 0x0056, Exception -> 0x004c }
            a.a.a.m r7 = r7.a((a.a.a.c) r9)     // Catch:{ NotFoundException -> 0x0056, Exception -> 0x004c }
            a.a.a.h r9 = r6.c     // Catch:{ Exception -> 0x008d }
            r9.a()     // Catch:{ Exception -> 0x008d }
            r1 = r7
            goto L_0x0064
        L_0x004a:
            r7 = move-exception
            goto L_0x005e
        L_0x004c:
            r7 = move-exception
            r7.printStackTrace()     // Catch:{ all -> 0x004a }
            a.a.a.h r7 = r6.c     // Catch:{ Exception -> 0x008d }
        L_0x0052:
            r7.a()     // Catch:{ Exception -> 0x008d }
            goto L_0x0064
        L_0x0056:
            r7 = move-exception
            r7.printStackTrace()     // Catch:{ all -> 0x004a }
            r8 = -3
            a.a.a.h r7 = r6.c     // Catch:{ Exception -> 0x008d }
            goto L_0x0052
        L_0x005e:
            a.a.a.h r8 = r6.c     // Catch:{ Exception -> 0x008d }
            r8.a()     // Catch:{ Exception -> 0x008d }
            throw r7     // Catch:{ Exception -> 0x008d }
        L_0x0064:
            if (r1 == 0) goto L_0x0079
            java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x008d }
            android.os.Handler r7 = r6.m     // Catch:{ Exception -> 0x008d }
            if (r7 == 0) goto L_0x0091
            android.os.Handler r7 = r6.m     // Catch:{ Exception -> 0x008d }
            r8 = 23
            android.os.Message r7 = android.os.Message.obtain(r7, r8, r1)     // Catch:{ Exception -> 0x008d }
            r7.sendToTarget()     // Catch:{ Exception -> 0x008d }
            goto L_0x0091
        L_0x0079:
            android.os.Handler r7 = r6.m     // Catch:{ Exception -> 0x008d }
            if (r7 == 0) goto L_0x0091
            android.os.Handler r7 = r6.m     // Catch:{ Exception -> 0x008d }
            r9 = 22
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch:{ Exception -> 0x008d }
            android.os.Message r7 = android.os.Message.obtain(r7, r9, r8)     // Catch:{ Exception -> 0x008d }
            r7.sendToTarget()     // Catch:{ Exception -> 0x008d }
            goto L_0x0091
        L_0x008d:
            r7 = move-exception
            r7.printStackTrace()
        L_0x0091:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: net.fxgear.fitnshop.b.e.a(byte[], int, int):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x00be  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00e8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.os.Message a(java.lang.String r15) {
        /*
            r14 = this;
            java.lang.String r0 = r14.f932a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "DecodeQRCodeFromFile()+, filePath: "
            r1.append(r2)
            r1.append(r15)
            java.lang.String r1 = r1.toString()
            android.util.Log.e(r0, r1)
            android.os.Message r0 = new android.os.Message
            r0.<init>()
            long r1 = java.lang.System.currentTimeMillis()
            android.graphics.Bitmap r15 = android.graphics.BitmapFactory.decodeFile(r15)
            if (r15 != 0) goto L_0x002f
            java.lang.String r15 = r14.f932a
            java.lang.String r1 = "DecodeQRCodeFromFile(), bitmap is null"
            android.util.Log.e(r15, r1)
            r15 = -1
            goto L_0x00f0
        L_0x002f:
            int r11 = r15.getWidth()
            int r12 = r15.getHeight()
            java.lang.String r3 = r14.f932a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "bitmap width: "
            r4.append(r5)
            int r5 = r15.getWidth()
            r4.append(r5)
            java.lang.String r5 = ", height: "
            r4.append(r5)
            int r5 = r15.getHeight()
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            android.util.Log.d(r3, r4)
            int r3 = r11 * r12
            int[] r13 = new int[r3]
            r5 = 0
            r7 = 0
            r8 = 0
            r3 = r15
            r4 = r13
            r6 = r11
            r9 = r11
            r10 = r12
            r3.getPixels(r4, r5, r6, r7, r8, r9, r10)
            r15.recycle()
            a.a.a.j r15 = new a.a.a.j
            r15.<init>(r11, r12, r13)
            a.a.a.c r3 = new a.a.a.c
            a.a.a.b.j r4 = new a.a.a.b.j
            r4.<init>(r15)
            r3.<init>(r4)
            a.a.a.h r15 = r14.c
            r4 = 0
            if (r15 == 0) goto L_0x00b5
            a.a.a.h r15 = r14.c     // Catch:{ NotFoundException -> 0x009e, Exception -> 0x0092 }
            a.a.a.m r15 = r15.a((a.a.a.c) r3)     // Catch:{ NotFoundException -> 0x009e, Exception -> 0x0092 }
            a.a.a.h r3 = r14.c
            r3.a()
            r4 = r15
            goto L_0x00bc
        L_0x0090:
            r15 = move-exception
            goto L_0x00af
        L_0x0092:
            r15 = move-exception
            java.lang.String r3 = r14.f932a     // Catch:{ all -> 0x0090 }
            java.lang.String r5 = "DecodeQRCodeFromFile(), Exception()"
            android.util.Log.e(r3, r5)     // Catch:{ all -> 0x0090 }
            r15.printStackTrace()     // Catch:{ all -> 0x0090 }
            goto L_0x00a9
        L_0x009e:
            r15 = move-exception
            java.lang.String r3 = r14.f932a     // Catch:{ all -> 0x0090 }
            java.lang.String r5 = "DecodeQRCodeFromFile(), NotFoundException()"
            android.util.Log.e(r3, r5)     // Catch:{ all -> 0x0090 }
            r15.printStackTrace()     // Catch:{ all -> 0x0090 }
        L_0x00a9:
            a.a.a.h r15 = r14.c
            r15.a()
            goto L_0x00bc
        L_0x00af:
            a.a.a.h r0 = r14.c
            r0.a()
            throw r15
        L_0x00b5:
            java.lang.String r15 = r14.f932a
            java.lang.String r3 = "DecodeQRCodeFromFile(), mQRReader is null"
            android.util.Log.e(r15, r3)
        L_0x00bc:
            if (r4 == 0) goto L_0x00e8
            long r5 = java.lang.System.currentTimeMillis()
            java.lang.String r15 = r14.f932a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r7 = "Found barcode in "
            r3.append(r7)
            long r5 = r5 - r1
            r3.append(r5)
            java.lang.String r1 = " ms"
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            android.util.Log.d(r15, r1)
            r15 = 1
            r0.what = r15
            java.lang.String r15 = r4.toString()
            r0.obj = r15
            return r0
        L_0x00e8:
            java.lang.String r15 = r14.f932a
            java.lang.String r1 = "DecodeQRCodeFromFile(), rawResult is null"
            android.util.Log.e(r15, r1)
            r15 = 0
        L_0x00f0:
            r0.what = r15
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: net.fxgear.fitnshop.b.e.a(java.lang.String):android.os.Message");
    }

    public void c() {
        Log.d(this.f932a, "Finalize()+");
        this.e = null;
        this.d = null;
        this.f933b = null;
        this.g = null;
    }
}
