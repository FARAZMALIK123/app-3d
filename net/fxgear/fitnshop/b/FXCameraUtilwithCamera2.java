package net.fxgear.fitnshop.b;

import a.a.a.e;
import a.a.a.h;
import a.a.a.m;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import android.view.TextureView;
import android.view.WindowManager;
import android.widget.Toast;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import net.fxgear.GlobalDefine;
import net.fxgear.fitnshop.b.d;

@TargetApi(21)
/* compiled from: FXCameraUtilwithCamera2 */
public class FXCameraUtilwithCamera2 {
    /* access modifiers changed from: private */
    public int A = 0;
    /* access modifiers changed from: private */
    public Object B = new Object();
    private ImageReader.OnImageAvailableListener C = new ImageReader.OnImageAvailableListener() {
        public void onImageAvailable(ImageReader imageReader) {
            Image acquireLatestImage;
            if (imageReader != null && (acquireLatestImage = imageReader.acquireLatestImage()) != null) {
                if (f.a(f.this) % 2 == 0) {
                    f.this.a(acquireLatestImage);
                } else {
                    acquireLatestImage.close();
                }
            }
        }
    };
    private final int D = 23;
    private Handler E = new Handler() {
        public void handleMessage(Message message) {
            if (message != null && message.what == 23) {
                Log.d(f.this.f935a, "[j] Got decode succeeded message");
                m mVar = (m) message.obj;
                String b2 = f.this.f935a;
                Log.e(b2, "result : " + mVar);
                if (f.this.u != null) {
                    f.this.u.a(1, mVar == null ? null : mVar.toString());
                }
            }
        }
    };
    private CameraDevice.StateCallback F = new CameraDevice.StateCallback() {
        public void onOpened(CameraDevice cameraDevice) {
            if (f.this.A == 1 || f.this.A == 3) {
                f.this.a(cameraDevice);
                return;
            }
            String b2 = f.this.f935a;
            Log.e(b2, "onOpened(), wrong mCamBusyStatus: " + f.this.A);
            cameraDevice.close();
        }

        public void onClosed(CameraDevice cameraDevice) {
            synchronized (f.this.B) {
                f.this.b(cameraDevice);
                if (f.this.A == 3) {
                    try {
                        ((CameraManager) f.this.n.getSystemService("camera")).openCamera(f.this.h, this, f.this.j);
                    } catch (Exception e) {
                        int unused = f.this.A = 0;
                        Log.e(f.this.f935a, "[ERROR] :: failed to switch - open camera");
                        e.printStackTrace();
                    }
                } else {
                    int unused2 = f.this.A = 0;
                }
            }
        }

        public void onDisconnected(CameraDevice cameraDevice) {
            int unused = f.this.A = 0;
            f.this.c(cameraDevice);
        }

        public void onError(CameraDevice cameraDevice, int i) {
            int unused = f.this.A = 0;
            f.this.a(cameraDevice, i);
        }
    };
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final String f935a = f.class.getSimpleName();

    /* renamed from: b  reason: collision with root package name */
    private final int f936b = 35;
    private final int c = 256;
    private final int d = 1920;
    private final int e = 1080;
    private final int f = 640;
    private final int g = 480;
    /* access modifiers changed from: private */
    public String h;
    private HandlerThread i;
    /* access modifiers changed from: private */
    public Handler j;
    private Size k;
    /* access modifiers changed from: private */
    public CaptureRequest l;
    private h m = null;
    /* access modifiers changed from: private */
    public Context n;
    private TextureView o = null;
    private ImageReader p;
    private CameraDevice q;
    /* access modifiers changed from: private */
    public CaptureRequest.Builder r;
    /* access modifiers changed from: private */
    public CameraCaptureSession s;
    private int t = 0;
    /* access modifiers changed from: private */
    public d.a u;
    private final int v = 0;
    private final int w = 1;
    private final int x = 2;
    private final int y = 3;
    private final int z = 4;

    static /* synthetic */ int a(f fVar) {
        int i2 = fVar.t + 1;
        fVar.t = i2;
        return i2;
    }

    public f(Context context, d.a aVar) {
        Log.i(this.f935a, "FXCameraUtilwithCamera2()+");
        this.n = context;
        this.u = aVar;
        d();
    }

    private void d() {
        Log.d(this.f935a, "InitMultiFormatReader() start");
        EnumMap enumMap = new EnumMap(e.class);
        EnumSet<E> noneOf = EnumSet.noneOf(a.a.a.a.class);
        if (d.f930a) {
            noneOf.addAll(c.f929b);
        }
        if (d.f931b) {
            noneOf.addAll(c.c);
        }
        if (d.c) {
            noneOf.addAll(c.d);
        }
        enumMap.put(e.POSSIBLE_FORMATS, noneOf);
        this.m = new h();
        this.m.a((Map<e, ?>) enumMap);
    }

    public void a(TextureView textureView) {
        Log.d(this.f935a, "SetCameraTextureView()");
        this.o = textureView;
    }

    public void a(int i2, int i3, int i4) {
        String str = this.f935a;
        Log.i(str, "StartCameraForDecodingQRCode(), directionOfCamera: " + i2 + ", width: " + i3 + ", height: " + i4);
        e();
        this.A = 1;
        a(i2, i3, i4, true);
        a(i3, i4);
        try {
            ((CameraManager) this.n.getSystemService("camera")).openCamera(this.h, this.F, this.j);
        } catch (Exception e2) {
            this.A = 0;
            e2.printStackTrace();
        }
    }

    public void b(int i2, int i3, int i4) {
        String str = this.f935a;
        Log.i(str, "StartCamera(), directionOfCamera: " + i2 + ", width: " + i3 + ", height: " + i4);
        e();
        this.A = 1;
        a(i2, i3, i4, false);
        a(i3, i4);
        try {
            ((CameraManager) this.n.getSystemService("camera")).openCamera(this.h, this.F, this.j);
        } catch (Exception e2) {
            this.A = 0;
            e2.printStackTrace();
        }
    }

    public void a() {
        Log.i(this.f935a, "StopCamera()+");
        synchronized (this.B) {
            this.A = 2;
            if (this.s != null) {
                this.s.close();
                this.s = null;
            }
            if (this.q != null) {
                this.q.close();
                this.q = null;
            }
            if (this.E != null) {
                this.E.removeCallbacksAndMessages((Object) null);
            }
        }
        f();
    }

    public boolean c(int i2, int i3, int i4) {
        if (this.A != 0) {
            String str = this.f935a;
            Log.e(str, "SwitchCamera() - camera is busy, mCamBusyStatus: " + this.A);
            return false;
        }
        this.A = 3;
        if (this.s != null) {
            this.s.close();
            this.s = null;
        }
        if (this.q != null) {
            this.q.close();
            this.q = null;
        }
        if (this.E != null) {
            this.E.removeCallbacksAndMessages((Object) null);
        }
        a(i2, i3, i4, false);
        a(i3, i4);
        return true;
    }

    public void b() {
        Log.d(this.f935a, "Finalize()");
        synchronized (this.B) {
            if (this.i != null) {
                this.i.interrupt();
                this.i = null;
            }
            if (this.j != null) {
                this.j.removeCallbacksAndMessages((Object) null);
                this.j = null;
            }
            this.u = null;
            this.o = null;
            this.n = null;
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0082, code lost:
        if (r0 != 180) goto L_0x008e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x008b, code lost:
        if (r0 != 270) goto L_0x008e;
     */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x007e  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0085  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0091  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0098  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00aa  */
    /* JADX WARNING: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a(int r10, int r11, int r12, boolean r13) {
        /*
            r9 = this;
            android.content.Context r0 = r9.n
            java.lang.String r1 = "camera"
            java.lang.Object r0 = r0.getSystemService(r1)
            android.hardware.camera2.CameraManager r0 = (android.hardware.camera2.CameraManager) r0
            r1 = 0
            r2 = 1
            if (r10 != 0) goto L_0x0019
            java.lang.String r3 = java.lang.String.valueOf(r2)     // Catch:{ CameraAccessException -> 0x0017, Exception -> 0x0015 }
            r9.h = r3     // Catch:{ CameraAccessException -> 0x0017, Exception -> 0x0015 }
            goto L_0x001f
        L_0x0015:
            r0 = move-exception
            goto L_0x0026
        L_0x0017:
            r0 = move-exception
            goto L_0x002a
        L_0x0019:
            java.lang.String r3 = java.lang.String.valueOf(r1)     // Catch:{ CameraAccessException -> 0x0017, Exception -> 0x0015 }
            r9.h = r3     // Catch:{ CameraAccessException -> 0x0017, Exception -> 0x0015 }
        L_0x001f:
            java.lang.String r3 = r9.h     // Catch:{ CameraAccessException -> 0x0017, Exception -> 0x0015 }
            android.hardware.camera2.CameraCharacteristics r0 = r0.getCameraCharacteristics(r3)     // Catch:{ CameraAccessException -> 0x0017, Exception -> 0x0015 }
            goto L_0x002e
        L_0x0026:
            r0.printStackTrace()
            goto L_0x002d
        L_0x002a:
            r0.printStackTrace()
        L_0x002d:
            r0 = 0
        L_0x002e:
            android.hardware.camera2.CameraCharacteristics$Key r3 = android.hardware.camera2.CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP
            java.lang.Object r3 = r0.get(r3)
            android.hardware.camera2.params.StreamConfigurationMap r3 = (android.hardware.camera2.params.StreamConfigurationMap) r3
            android.content.Context r4 = r9.n
            java.lang.String r5 = "window"
            java.lang.Object r4 = r4.getSystemService(r5)
            android.view.WindowManager r4 = (android.view.WindowManager) r4
            android.graphics.Point r5 = new android.graphics.Point
            r5.<init>()
            android.view.Display r6 = r4.getDefaultDisplay()
            r6.getSize(r5)
            int r6 = r5.x
            int r7 = r5.y
            android.view.Display r4 = r4.getDefaultDisplay()
            int r4 = r4.getRotation()
            android.hardware.camera2.CameraCharacteristics$Key r8 = android.hardware.camera2.CameraCharacteristics.SENSOR_ORIENTATION
            java.lang.Object r0 = r0.get(r8)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            switch(r4) {
                case 0: goto L_0x0085;
                case 1: goto L_0x007e;
                case 2: goto L_0x0085;
                case 3: goto L_0x007e;
                default: goto L_0x0067;
            }
        L_0x0067:
            java.lang.String r0 = r9.f935a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r8 = "Display rotation is invalid: "
            r2.append(r8)
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            android.util.Log.e(r0, r2)
            goto L_0x008e
        L_0x007e:
            if (r0 == 0) goto L_0x008f
            r4 = 180(0xb4, float:2.52E-43)
            if (r0 != r4) goto L_0x008e
            goto L_0x008f
        L_0x0085:
            r4 = 90
            if (r0 == r4) goto L_0x008f
            r4 = 270(0x10e, float:3.78E-43)
            if (r0 != r4) goto L_0x008e
            goto L_0x008f
        L_0x008e:
            r2 = 0
        L_0x008f:
            if (r2 == 0) goto L_0x0098
            int r6 = r5.y
            int r7 = r5.x
            r4 = r11
            r0 = r12
            goto L_0x009a
        L_0x0098:
            r0 = r11
            r4 = r12
        L_0x009a:
            r2 = 1920(0x780, float:2.69E-42)
            r2 = 1080(0x438, float:1.513E-42)
            java.lang.Class<android.graphics.SurfaceTexture> r2 = android.graphics.SurfaceTexture.class
            android.util.Size[] r2 = r3.getOutputSizes(r2)
            r1 = r2[r1]
            r9.k = r1
            if (r13 == 0) goto L_0x014f
            java.lang.String r1 = r9.f935a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r5 = "Build.BRAND : "
            r2.append(r5)
            java.lang.String r5 = android.os.Build.BRAND
            r2.append(r5)
            java.lang.String r5 = ", DEVICE: "
            r2.append(r5)
            java.lang.String r5 = android.os.Build.DEVICE
            r2.append(r5)
            java.lang.String r2 = r2.toString()
            android.util.Log.d(r1, r2)
            java.lang.String r1 = android.os.Build.BRAND
            java.lang.String r2 = "lge"
            boolean r1 = r1.equals(r2)
            r2 = 480(0x1e0, float:6.73E-43)
            r5 = 640(0x280, float:8.97E-43)
            if (r1 == 0) goto L_0x00fa
            java.lang.String r1 = android.os.Build.DEVICE
            java.lang.String r6 = "g2"
            boolean r1 = r1.equals(r6)
            if (r1 == 0) goto L_0x00fa
            android.util.Size r1 = r9.k
            int r1 = r1.getWidth()
            int r1 = r1 / 2
            android.util.Size r2 = r9.k
            int r2 = r2.getHeight()
            int r2 = r2 / 2
            android.util.Size r5 = r9.k
            r6 = r2
            r7 = r5
            r5 = r1
            goto L_0x0102
        L_0x00fa:
            android.util.Size r1 = new android.util.Size
            r1.<init>(r5, r2)
            r7 = r1
            r6 = 480(0x1e0, float:6.73E-43)
        L_0x0102:
            java.lang.Class<android.graphics.SurfaceTexture> r1 = android.graphics.SurfaceTexture.class
            android.util.Size[] r2 = r3.getOutputSizes(r1)
            r1 = r9
            r3 = r0
            android.util.Size r0 = r1.a(r2, r3, r4, r5, r6, r7)
            java.lang.String r1 = r9.f935a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "imageReaderSize w: "
            r2.append(r3)
            int r3 = r0.getWidth()
            r2.append(r3)
            java.lang.String r3 = ", h: "
            r2.append(r3)
            int r3 = r0.getHeight()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            android.util.Log.d(r1, r2)
            int r1 = r0.getWidth()
            int r0 = r0.getHeight()
            r2 = 35
            r3 = 20
            android.media.ImageReader r0 = android.media.ImageReader.newInstance(r1, r0, r2, r3)
            r9.p = r0
            android.media.ImageReader r0 = r9.p
            android.media.ImageReader$OnImageAvailableListener r1 = r9.C
            android.os.Handler r2 = r9.j
            r0.setOnImageAvailableListener(r1, r2)
        L_0x014f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: net.fxgear.fitnshop.b.f.a(int, int, int, boolean):void");
    }

    public void a(int i2, int i3) {
        String str = this.f935a;
        Log.i(str, "configureTransform()+, viewWidth: " + i2 + ", viewHeight: " + i3);
        if (this.o != null && this.k != null) {
            Matrix matrix = new Matrix();
            float f2 = (float) i2;
            float f3 = (float) i3;
            RectF rectF = new RectF(GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, f2, f3);
            float centerX = rectF.centerX();
            float centerY = rectF.centerY();
            float height = ((float) this.k.getHeight()) / ((float) this.k.getWidth());
            if (f2 / f3 < height) {
                int i4 = (int) (f2 / height);
                int i5 = (i3 - i4) / 2;
                i3 = i4;
            } else {
                int i6 = (int) (height * f3);
                int i7 = (i2 - i6) / 2;
                i2 = i6;
            }
            float f4 = (float) i2;
            float f5 = f2 / f4;
            float f6 = (float) i3;
            float f7 = f3 / f6;
            if (f7 >= f5) {
                f5 = f7;
            }
            RectF rectF2 = new RectF(GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, f4 * f5, f6 * f5);
            rectF2.offset(centerX - rectF2.centerX(), centerY - rectF2.centerY());
            matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
            int rotation = ((WindowManager) this.n.getSystemService("window")).getDefaultDisplay().getRotation();
            if (rotation == 1 || rotation == 3) {
                matrix.postRotate((float) ((rotation - 2) * 90), centerX, centerY);
            } else if (rotation == 2) {
                matrix.postRotate(180.0f, centerX, centerY);
            }
            this.o.setTransform(matrix);
        }
    }

    private Size a(Size[] sizeArr, int i2, int i3, int i4, int i5, Size size) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int width = size.getWidth();
        int height = size.getHeight();
        for (Size size2 : sizeArr) {
            if (size2.getWidth() <= i4 && size2.getHeight() <= i5 && size2.getHeight() == (size2.getWidth() * height) / width) {
                if (size2.getWidth() < i2 || size2.getHeight() < i3) {
                    arrayList2.add(size2);
                } else {
                    arrayList.add(size2);
                }
            }
        }
        if (arrayList.size() > 0) {
            return (Size) Collections.min(arrayList, new a());
        }
        if (arrayList2.size() > 0) {
            return (Size) Collections.max(arrayList2, new a());
        }
        Log.e("FXCameraUtilwithCamera2", "Couldn't find any suitable preview size");
        return sizeArr[0];
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x00be  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00e8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.os.Message a(java.lang.String r15) {
        /*
            r14 = this;
            java.lang.String r0 = r14.f935a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "DecodeQRCodeFromFile(), filePath = "
            r1.append(r2)
            r1.append(r15)
            java.lang.String r1 = r1.toString()
            android.util.Log.e(r0, r1)
            android.os.Message r0 = new android.os.Message
            r0.<init>()
            long r1 = java.lang.System.currentTimeMillis()
            android.graphics.Bitmap r15 = android.graphics.BitmapFactory.decodeFile(r15)
            if (r15 != 0) goto L_0x002f
            java.lang.String r15 = r14.f935a
            java.lang.String r1 = "DecodeQRCodeFromFile(), bitmap is null"
            android.util.Log.e(r15, r1)
            r15 = -1
            goto L_0x00f0
        L_0x002f:
            int r11 = r15.getWidth()
            int r12 = r15.getHeight()
            java.lang.String r3 = r14.f935a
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
            a.a.a.h r15 = r14.m
            r4 = 0
            if (r15 == 0) goto L_0x00b5
            a.a.a.h r15 = r14.m     // Catch:{ i -> 0x009e, Exception -> 0x0092 }
            a.a.a.m r15 = r15.a((a.a.a.c) r3)     // Catch:{ i -> 0x009e, Exception -> 0x0092 }
            a.a.a.h r3 = r14.m
            r3.a()
            r4 = r15
            goto L_0x00bc
        L_0x0090:
            r15 = move-exception
            goto L_0x00af
        L_0x0092:
            r15 = move-exception
            java.lang.String r3 = r14.f935a     // Catch:{ all -> 0x0090 }
            java.lang.String r5 = "DecodeQRCodeFromFile(), Exception()"
            android.util.Log.e(r3, r5)     // Catch:{ all -> 0x0090 }
            r15.printStackTrace()     // Catch:{ all -> 0x0090 }
            goto L_0x00a9
        L_0x009e:
            r15 = move-exception
            java.lang.String r3 = r14.f935a     // Catch:{ all -> 0x0090 }
            java.lang.String r5 = "DecodeQRCodeFromFile(), NotFoundException()"
            android.util.Log.e(r3, r5)     // Catch:{ all -> 0x0090 }
            r15.printStackTrace()     // Catch:{ all -> 0x0090 }
        L_0x00a9:
            a.a.a.h r15 = r14.m
            r15.a()
            goto L_0x00bc
        L_0x00af:
            a.a.a.h r0 = r14.m
            r0.a()
            throw r15
        L_0x00b5:
            java.lang.String r15 = r14.f935a
            java.lang.String r3 = "DecodeQRCodeFromFile(), mQRReader is null"
            android.util.Log.e(r15, r3)
        L_0x00bc:
            if (r4 == 0) goto L_0x00e8
            long r5 = java.lang.System.currentTimeMillis()
            java.lang.String r15 = r14.f935a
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
            java.lang.String r15 = r14.f935a
            java.lang.String r1 = "DecodeQRCodeFromFile(), rawResult is null"
            android.util.Log.e(r15, r1)
            r15 = 0
        L_0x00f0:
            r0.what = r15
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: net.fxgear.fitnshop.b.f.a(java.lang.String):android.os.Message");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0048, code lost:
        if (r6 == null) goto L_0x0074;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x005b, code lost:
        if (r6 == null) goto L_0x0074;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x005d, code lost:
        r6.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0071, code lost:
        if (r6 != null) goto L_0x005d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0074, code lost:
        if (r0 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0076, code lost:
        r6 = r5.f935a;
        android.util.Log.e(r6, "CaptureOutput(), Decoding successful!, rawResult: " + r0.toString());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0092, code lost:
        if (r5.E == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0094, code lost:
        android.os.Message.obtain(r5.E, 23, r0).sendToTarget();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(android.media.Image r6) {
        /*
            r5 = this;
            r0 = 0
            if (r6 == 0) goto L_0x006c
            android.media.Image$Plane[] r1 = r6.getPlanes()     // Catch:{ i -> 0x004b, Exception -> 0x0038 }
            r2 = 0
            r1 = r1[r2]     // Catch:{ i -> 0x004b, Exception -> 0x0038 }
            java.nio.ByteBuffer r1 = r1.getBuffer()     // Catch:{ i -> 0x004b, Exception -> 0x0038 }
            int r2 = r1.remaining()     // Catch:{ i -> 0x004b, Exception -> 0x0038 }
            byte[] r2 = new byte[r2]     // Catch:{ i -> 0x004b, Exception -> 0x0038 }
            r1.get(r2)     // Catch:{ i -> 0x004b, Exception -> 0x0038 }
            int r1 = r6.getWidth()     // Catch:{ i -> 0x004b, Exception -> 0x0038 }
            int r3 = r6.getHeight()     // Catch:{ i -> 0x004b, Exception -> 0x0038 }
            net.fxgear.fitnshop.b.g r4 = new net.fxgear.fitnshop.b.g     // Catch:{ i -> 0x004b, Exception -> 0x0038 }
            r4.<init>(r2, r1, r3)     // Catch:{ i -> 0x004b, Exception -> 0x0038 }
            a.a.a.c r1 = new a.a.a.c     // Catch:{ i -> 0x004b, Exception -> 0x0038 }
            a.a.a.b.j r2 = new a.a.a.b.j     // Catch:{ i -> 0x004b, Exception -> 0x0038 }
            r2.<init>(r4)     // Catch:{ i -> 0x004b, Exception -> 0x0038 }
            r1.<init>(r2)     // Catch:{ i -> 0x004b, Exception -> 0x0038 }
            a.a.a.h r2 = r5.m     // Catch:{ i -> 0x004b, Exception -> 0x0038 }
            a.a.a.m r1 = r2.a((a.a.a.c) r1)     // Catch:{ i -> 0x004b, Exception -> 0x0038 }
            r0 = r1
            goto L_0x006c
        L_0x0036:
            r0 = move-exception
            goto L_0x0061
        L_0x0038:
            r1 = move-exception
            java.lang.String r2 = r5.f935a     // Catch:{ all -> 0x0036 }
            java.lang.String r3 = "CaptureOutput(), Exception"
            android.util.Log.e(r2, r3)     // Catch:{ all -> 0x0036 }
            r1.printStackTrace()     // Catch:{ all -> 0x0036 }
            a.a.a.h r1 = r5.m
            r1.a()
            if (r6 == 0) goto L_0x0074
            goto L_0x005d
        L_0x004b:
            r1 = move-exception
            java.lang.String r2 = r5.f935a     // Catch:{ all -> 0x0036 }
            java.lang.String r3 = "CaptureOutput(), NotFoundException"
            android.util.Log.e(r2, r3)     // Catch:{ all -> 0x0036 }
            r1.printStackTrace()     // Catch:{ all -> 0x0036 }
            a.a.a.h r1 = r5.m
            r1.a()
            if (r6 == 0) goto L_0x0074
        L_0x005d:
            r6.close()
            goto L_0x0074
        L_0x0061:
            a.a.a.h r1 = r5.m
            r1.a()
            if (r6 == 0) goto L_0x006b
            r6.close()
        L_0x006b:
            throw r0
        L_0x006c:
            a.a.a.h r1 = r5.m
            r1.a()
            if (r6 == 0) goto L_0x0074
            goto L_0x005d
        L_0x0074:
            if (r0 == 0) goto L_0x009f
            java.lang.String r6 = r5.f935a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "CaptureOutput(), Decoding successful!, rawResult: "
            r1.append(r2)
            java.lang.String r2 = r0.toString()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            android.util.Log.e(r6, r1)
            android.os.Handler r6 = r5.E
            if (r6 == 0) goto L_0x009f
            android.os.Handler r6 = r5.E
            r1 = 23
            android.os.Message r6 = android.os.Message.obtain(r6, r1, r0)
            r6.sendToTarget()
        L_0x009f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: net.fxgear.fitnshop.b.f.a(android.media.Image):void");
    }

    public void c() {
        CameraCharacteristics cameraCharacteristics;
        int i2;
        int i3;
        int i4;
        int i5;
        Log.i(this.f935a, "TakePicture()+");
        if (this.q == null) {
            Log.e(this.f935a, "mCameraDevice is null");
        } else if (this.A != 0) {
            Log.e(this.f935a, "TakePicture() - camera is busy, mCamBusyStatus: " + this.A);
        } else {
            this.A = 4;
            try {
                cameraCharacteristics = ((CameraManager) this.n.getSystemService("camera")).getCameraCharacteristics(this.h);
            } catch (CameraAccessException e2) {
                Log.e(this.f935a, "[ERROR] :: getCameraCharacteristics CameraAccessException");
                e2.printStackTrace();
                cameraCharacteristics = null;
            }
            if (cameraCharacteristics != null) {
                Size a2 = a(((StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getOutputSizes(256), this.k.getWidth(), this.k.getHeight(), 1920, 1080, this.k);
                i2 = a2.getWidth();
                i3 = a2.getHeight();
            } else {
                i2 = this.k.getWidth();
                i3 = this.k.getHeight();
            }
            Log.i(this.f935a, "[JE] TakePicture(), imageReader width: " + i2 + ", height: " + i3);
            ImageReader newInstance = ImageReader.newInstance(i2, i3, 256, 1);
            newInstance.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() {
                public void onImageAvailable(ImageReader imageReader) {
                    Image acquireLatestImage = imageReader.acquireLatestImage();
                    if (acquireLatestImage != null) {
                        ByteBuffer buffer = acquireLatestImage.getPlanes()[0].getBuffer();
                        byte[] bArr = new byte[buffer.capacity()];
                        buffer.get(bArr);
                        if (f.this.u != null) {
                            int i = 1;
                            if (f.this.h != null && f.this.h.equals(String.valueOf(1))) {
                                i = 0;
                            }
                            f.this.u.a(bArr, i);
                        }
                        acquireLatestImage.close();
                        int unused = f.this.A = 0;
                    }
                }
            }, this.j);
            synchronized (this.B) {
                try {
                    final CaptureRequest.Builder createCaptureRequest = this.q.createCaptureRequest(2);
                    createCaptureRequest.addTarget(newInstance.getSurface());
                    createCaptureRequest.set(CaptureRequest.CONTROL_MODE, 1);
                    Integer num = (Integer) createCaptureRequest.get(CaptureRequest.NOISE_REDUCTION_MODE);
                    if (num != null && num.intValue() == 2) {
                        createCaptureRequest.set(CaptureRequest.NOISE_REDUCTION_MODE, 1);
                    }
                    Integer num2 = (Integer) createCaptureRequest.get(CaptureRequest.EDGE_MODE);
                    if (num2 != null && num2.intValue() == 2) {
                        createCaptureRequest.set(CaptureRequest.EDGE_MODE, 1);
                    }
                    switch (((WindowManager) this.n.getSystemService("window")).getDefaultDisplay().getRotation()) {
                        case 1:
                            i4 = 90;
                            break;
                        case 2:
                            i4 = 180;
                            break;
                        case 3:
                            i4 = 270;
                            break;
                        default:
                            i4 = 0;
                            break;
                    }
                    int b2 = b(this.h);
                    if (((Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
                        i5 = ((b2 + 360) + i4) % 360;
                    } else {
                        i5 = ((b2 + 360) - i4) % 360;
                    }
                    createCaptureRequest.set(CaptureRequest.JPEG_ORIENTATION, Integer.valueOf(i5));
                    Log.d(this.f935a, "sensorOrientation: " + b2 + ", degrees: " + i4);
                    String str = this.f935a;
                    StringBuilder sb = new StringBuilder();
                    sb.append("jpg rotation: ");
                    sb.append(i5);
                    Log.d(str, sb.toString());
                    this.q.createCaptureSession(Arrays.asList(new Surface[]{newInstance.getSurface()}), new CameraCaptureSession.StateCallback() {
                        public void onConfigured(CameraCaptureSession cameraCaptureSession) {
                            try {
                                cameraCaptureSession.capture(createCaptureRequest.build(), (CameraCaptureSession.CaptureCallback) null, f.this.j);
                                cameraCaptureSession.close();
                            } catch (CameraAccessException e) {
                                int unused = f.this.A = 0;
                                Log.e(f.this.f935a, "TakePicture(), error to capture");
                                e.printStackTrace();
                            }
                        }

                        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
                            int unused = f.this.A = 0;
                            Log.e(f.this.f935a, "TakePicture(), onConfigureFailed");
                        }
                    }, this.j);
                } catch (CameraAccessException e3) {
                    this.A = 0;
                    Log.e(this.f935a, "TakePicture(), CameraAccessException error");
                    e3.printStackTrace();
                }
            }
        }
    }

    private int b(String str) {
        try {
            return ((Integer) ((CameraManager) this.n.getSystemService("camera")).getCameraCharacteristics(str).get(CameraCharacteristics.SENSOR_ORIENTATION)).intValue();
        } catch (CameraAccessException e2) {
            Log.e(this.f935a, "[ERROR] :: GetSensorOrientation(), CameraAccessException");
            e2.printStackTrace();
            return 0;
        }
    }

    /* access modifiers changed from: private */
    public void a(CameraDevice cameraDevice) {
        List list;
        Log.i(this.f935a, "onOpenedFunc()+");
        if (Thread.currentThread().isInterrupted()) {
            Log.e(this.f935a, "current camera thread is interrupted");
            cameraDevice.close();
            this.A = 0;
            return;
        }
        try {
            synchronized (this.B) {
                this.q = cameraDevice;
                SurfaceTexture surfaceTexture = this.o != null ? this.o.getSurfaceTexture() : null;
                if (!(this.q == null || this.o == null)) {
                    if (surfaceTexture != null) {
                        surfaceTexture.setDefaultBufferSize(this.k.getWidth(), this.k.getHeight());
                        Surface surface = new Surface(surfaceTexture);
                        this.r = this.q.createCaptureRequest(1);
                        this.r.addTarget(surface);
                        if (this.p != null) {
                            this.r.addTarget(this.p.getSurface());
                            list = Arrays.asList(new Surface[]{surface, this.p.getSurface()});
                        } else {
                            list = Arrays.asList(new Surface[]{surface});
                        }
                        if (Thread.currentThread().isInterrupted()) {
                            Log.e(this.f935a, "current camera thread is interrupted");
                            cameraDevice.close();
                            this.A = 0;
                            return;
                        }
                        this.q.createCaptureSession(list, new CameraCaptureSession.StateCallback() {
                            public void onConfigured(CameraCaptureSession cameraCaptureSession) {
                                Log.d(f.this.f935a, "createCaptureSession(), onConfigured()+");
                                if (f.this.A == 2) {
                                    Log.e(f.this.f935a, "onConfigured(), camera is stoping");
                                    cameraCaptureSession.close();
                                    return;
                                }
                                CameraCaptureSession unused = f.this.s = cameraCaptureSession;
                                try {
                                    f.this.r.set(CaptureRequest.CONTROL_AF_MODE, 4);
                                    f.this.r.set(CaptureRequest.CONTROL_AE_MODE, 2);
                                    CaptureRequest unused2 = f.this.l = f.this.r.build();
                                    f.this.s.setRepeatingRequest(f.this.l, (CameraCaptureSession.CaptureCallback) null, f.this.j);
                                    int unused3 = f.this.A = 0;
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    throw new AssertionError("createCaptureSession(), Exception");
                                } catch (Throwable th) {
                                    int unused4 = f.this.A = 0;
                                    throw th;
                                }
                            }

                            public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
                                Log.d(f.this.f935a, "createCaptureSession(), onConfigureFailed()+");
                                Toast.makeText(f.this.n, "Error", 0).show();
                                int unused = f.this.A = 0;
                            }
                        }, (Handler) null);
                        return;
                    }
                }
                Log.e(this.f935a, "mCameraDevice or mTextureView or texture is null");
                this.A = 0;
            }
        } catch (Exception e2) {
            this.A = 0;
            e2.printStackTrace();
            throw new AssertionError("onOpened()-, Exception");
        }
    }

    /* access modifiers changed from: private */
    public void b(CameraDevice cameraDevice) {
        Log.i(this.f935a, "onClosedFunc()+");
        if (this.r != null) {
            if (this.p != null) {
                this.r.removeTarget(this.p.getSurface());
                this.p.close();
                this.p = null;
            }
            this.r = null;
        }
    }

    /* access modifiers changed from: private */
    public void c(CameraDevice cameraDevice) {
        Log.i(this.f935a, "onDisconnectedFunc()+");
        cameraDevice.close();
        this.q = null;
    }

    /* access modifiers changed from: private */
    public void a(CameraDevice cameraDevice, int i2) {
        String str = this.f935a;
        Log.i(str, "onErrorFunc()+, error = " + i2);
        cameraDevice.close();
        this.q = null;
    }

    private void e() {
        Log.d(this.f935a, "startBackgroundThread()+");
        if (this.i == null) {
            this.i = new HandlerThread("CameraBackground");
            this.i.start();
            this.j = new Handler(this.i.getLooper());
        }
    }

    private void f() {
        Log.d(this.f935a, "stopBackgroundThread()+");
        try {
            if (this.i != null) {
                this.i.quitSafely();
                this.i.join();
                this.i = null;
            }
            if (this.j != null) {
                this.j.removeCallbacksAndMessages((Object) null);
                this.j = null;
            }
        } catch (InterruptedException e2) {
            Log.e(this.f935a, "[ERROR] :: stopBackgroundThread() InterruptedException");
            e2.printStackTrace();
        }
    }

    /* compiled from: FXCameraUtilwithCamera2 */
    static class a implements Comparator<Size> {
        a() {
        }

        /* renamed from: a */
        public int compare(Size size, Size size2) {
            return Long.signum((((long) size.getWidth()) * ((long) size.getHeight())) - (((long) size2.getWidth()) * ((long) size2.getHeight())));
        }
    }
}
