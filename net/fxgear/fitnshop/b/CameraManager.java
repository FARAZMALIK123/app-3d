package net.fxgear.fitnshop.b;

import android.content.Context;
import android.hardware.Camera;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.WindowManager;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* compiled from: CameraManager */
public final class CameraManager {

    /* renamed from: a  reason: collision with root package name */
    private final String f921a = b.class.getSimpleName();

    /* renamed from: b  reason: collision with root package name */
    private Context f922b;
    private Camera c;
    private boolean d;
    private Camera.Size e;
    /* access modifiers changed from: private */
    public int f;
    private final c g;
    private final C0032b h;

    public b(Context context) {
        this.f922b = context;
        this.g = new c(this);
        this.h = new C0032b(this);
    }

    public Camera.Size a() {
        return this.e;
    }

    public void a(int i, SurfaceHolder surfaceHolder, int i2, int i3) throws IOException {
        int i4;
        int i5;
        Log.i(this.f921a, "openDriver()+");
        Camera camera = this.c;
        int i6 = 0;
        this.f = 0;
        if (camera == null) {
            if (i == 0) {
                this.f = 1;
            } else {
                this.f = 0;
            }
            camera = Camera.open(this.f);
            if (camera != null) {
                this.c = camera;
            } else {
                throw new IOException();
            }
        }
        camera.setPreviewDisplay(surfaceHolder);
        Camera.Parameters parameters = this.c.getParameters();
        this.e = a(parameters.getSupportedPreviewSizes(), (float) i2, (float) i3);
        String str = this.f921a;
        Log.i(str, "mPreviewSize width: " + this.e.width + ", height: " + this.e.height);
        String a2 = a((Collection<String>) parameters.getSupportedFocusModes(), "continuous-picture", "macro");
        if (a2 != null) {
            parameters.setFocusMode(a2);
        }
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(this.f, cameraInfo);
        switch (((WindowManager) this.f922b.getSystemService("window")).getDefaultDisplay().getRotation()) {
            case 1:
                i6 = 90;
                break;
            case 2:
                i6 = 180;
                break;
            case 3:
                i6 = 270;
                break;
        }
        if (cameraInfo.facing == 1) {
            i5 = (360 - ((cameraInfo.orientation + i6) % 360)) % 360;
            i4 = ((cameraInfo.orientation + 360) + i6) % 360;
        } else {
            i5 = ((cameraInfo.orientation - i6) + 360) % 360;
            i4 = ((cameraInfo.orientation + 360) - i6) % 360;
        }
        String str2 = this.f921a;
        Log.d(str2, "default info.orientation: " + cameraInfo.orientation + ", degress: " + i6);
        String str3 = this.f921a;
        Log.d(str3, "set displayOrientation: " + i5 + ", screenshot rotation: " + i4);
        this.c.setDisplayOrientation(i5);
        parameters.setPreviewSize(this.e.width, this.e.height);
        parameters.setRotation(i4);
        this.c.setParameters(parameters);
    }

    public void b() {
        Log.i(this.f921a, "closeDriver()+");
        if (this.c != null) {
            this.c.cancelAutoFocus();
            this.c.release();
            this.c = null;
        }
    }

    public void c() {
        Camera camera = this.c;
        if (camera != null && !this.d) {
            camera.startPreview();
            this.d = true;
        }
    }

    public void d() {
        if (this.c != null && this.d) {
            this.c.stopPreview();
            this.g.a((Handler) null, 0);
            this.h.a((Handler) null, 0);
            this.d = false;
        }
    }

    public void a(Handler handler, int i) {
        Camera camera = this.c;
        if (camera != null && this.d) {
            this.g.a(handler, i);
            camera.setOneShotPreviewCallback(this.g);
        }
    }

    public void b(Handler handler, int i) {
        if (this.c != null && this.d) {
            this.h.a(handler, i);
            this.c.takePicture((Camera.ShutterCallback) null, (Camera.PictureCallback) null, this.h);
        }
    }

    private String a(Collection<String> collection, String... strArr) {
        String str;
        String str2 = this.f921a;
        Log.i(str2, "Supported values: " + collection);
        if (collection != null) {
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                str = strArr[i];
                if (collection.contains(str)) {
                    break;
                }
                i++;
            }
        }
        str = null;
        String str3 = this.f921a;
        Log.i(str3, "Settable value: " + str);
        return str;
    }

    /* compiled from: CameraManager */
    private class a implements Comparator<Camera.Size> {
        private a() {
        }

        /* renamed from: a */
        public int compare(Camera.Size size, Camera.Size size2) {
            return Long.signum((((long) size.width) * ((long) size.height)) - (((long) size2.width) * ((long) size2.height)));
        }
    }

    private Camera.Size a(List<Camera.Size> list, float f2, float f3) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        float f4 = (this.f922b == null || this.f922b.getResources().getConfiguration().orientation != 2) ? f3 / f2 : f2 / f3;
        float abs = Math.abs((((float) (list.get(0).width / list.get(0).height)) / f4) - 1.0f);
        for (Camera.Size next : list) {
            if (Math.abs(((((float) next.width) / ((float) next.height)) / f4) - 1.0f) < abs) {
                if (((float) next.width) < f2 || ((float) next.height) < f3) {
                    arrayList2.add(next);
                } else {
                    arrayList.add(next);
                }
            }
        }
        if (arrayList.size() > 0) {
            return (Camera.Size) Collections.min(arrayList, new a());
        }
        if (arrayList2.size() > 0) {
            return (Camera.Size) Collections.max(arrayList2, new a());
        }
        Log.e(this.f921a, "Couldn't find any suitable preview size");
        return list.get(0);
    }

    /* compiled from: CameraManager */
    private final class c implements Camera.PreviewCallback {

        /* renamed from: b  reason: collision with root package name */
        private final String f927b = c.class.getSimpleName();
        private b c;
        private Handler d;
        private int e;

        c(b bVar) {
            this.c = bVar;
        }

        /* access modifiers changed from: package-private */
        public void a(Handler handler, int i) {
            this.d = handler;
            this.e = i;
        }

        public void onPreviewFrame(byte[] bArr, Camera camera) {
            Camera.Size a2 = this.c.a();
            Handler handler = this.d;
            if (handler != null) {
                handler.obtainMessage(this.e, a2.width, a2.height, bArr).sendToTarget();
                this.d = null;
                return;
            }
            Log.d(this.f927b, "Got preview callback, but no handler for it");
        }
    }

    /* renamed from: net.fxgear.fitnshop.b.b$b  reason: collision with other inner class name */
    /* compiled from: CameraManager */
    private final class C0032b implements Camera.PictureCallback {

        /* renamed from: b  reason: collision with root package name */
        private final String f925b = C0032b.class.getSimpleName();
        private b c;
        private Handler d;
        private int e;

        C0032b(b bVar) {
            this.c = bVar;
        }

        /* access modifiers changed from: package-private */
        public void a(Handler handler, int i) {
            this.d = handler;
            this.e = i;
        }

        public void onPictureTaken(byte[] bArr, Camera camera) {
            this.c.a();
            Handler handler = this.d;
            if (handler != null) {
                Message message = new Message();
                message.what = this.e;
                message.obj = bArr;
                int i = 1;
                if (b.this.f == 1) {
                    i = 0;
                }
                message.arg1 = i;
                handler.sendMessage(message);
                this.d = null;
                return;
            }
            Log.e(this.f925b, "[ERROR] :: Got picture callback, but no handler for it");
        }
    }
}
