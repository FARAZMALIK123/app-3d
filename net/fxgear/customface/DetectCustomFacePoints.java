package net.fxgear.customface;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;

public class DetectCustomFacePoints {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    private static final String f714a = "DetectCustomFacePoints";
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    private static Handler f715b = new Handler(Looper.getMainLooper()) {
        public void handleMessage(Message message) {
            a aVar;
            if (message != null && message.what == 100 && (aVar = (a) message.obj) != null) {
                int i = message.arg1;
                if (i == -1) {
                    if (aVar.f != null) {
                        aVar.f.OnFinishToDetectCustomFace(aVar.f718a, aVar.f719b, aVar.c, aVar.d);
                        aVar.f = null;
                    }
                } else if (aVar.f != null) {
                    aVar.f.OnErrorToDetectCustomFace(i, aVar.e);
                    aVar.f = null;
                }
            }
        }
    };

    public interface OnDetectCustomFaceListener {
        void OnErrorToDetectCustomFace(int i, Object obj);

        void OnFinishToDetectCustomFace(String str, int[] iArr, float[] fArr, int i);

        void OnStartToDetectCustomFace();
    }

    private static class a {

        /* renamed from: a  reason: collision with root package name */
        String f718a;

        /* renamed from: b  reason: collision with root package name */
        int[] f719b;
        float[] c;
        int d;
        Object e;
        OnDetectCustomFaceListener f;

        private a() {
            this.f718a = null;
            this.f719b = null;
            this.c = null;
            this.d = 0;
            this.e = null;
            this.f = null;
        }
    }

    public static class DetectFacePointsThread extends Thread {

        /* renamed from: a  reason: collision with root package name */
        private Context f716a;

        /* renamed from: b  reason: collision with root package name */
        private String f717b;
        private int c;
        private int d;
        private int e;
        private OnDetectCustomFaceListener f;

        public DetectFacePointsThread(Context context, String str, int i, int i2, int i3, OnDetectCustomFaceListener onDetectCustomFaceListener) {
            this.f716a = context;
            this.f717b = str;
            this.c = i;
            this.d = i2;
            this.e = i3;
            this.f = onDetectCustomFaceListener;
        }

        /* JADX WARNING: Removed duplicated region for block: B:162:0x025c  */
        /* JADX WARNING: Removed duplicated region for block: B:163:0x025e  */
        /* JADX WARNING: Removed duplicated region for block: B:166:0x0266  */
        /* JADX WARNING: Removed duplicated region for block: B:180:? A[RETURN, SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:55:0x00dd A[SYNTHETIC, Splitter:B:55:0x00dd] */
        /* JADX WARNING: Removed duplicated region for block: B:76:0x0118 A[Catch:{ OutOfMemoryError -> 0x021c }] */
        /* JADX WARNING: Removed duplicated region for block: B:79:0x0126 A[Catch:{ OutOfMemoryError -> 0x021c }] */
        /* JADX WARNING: Removed duplicated region for block: B:82:0x013b A[Catch:{ OutOfMemoryError -> 0x021c }] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void run() {
            /*
                r15 = this;
                java.lang.String r0 = r15.f717b
                r1 = 18
                r2 = -1
                r3 = 0
                r4 = 0
                if (r0 == 0) goto L_0x0248
                int r0 = r15.c     // Catch:{ OutOfMemoryError -> 0x0221 }
                if (r0 == 0) goto L_0x001a
                java.lang.String r0 = r15.f717b     // Catch:{ OutOfMemoryError -> 0x0221 }
                android.graphics.Bitmap r0 = android.graphics.BitmapFactory.decodeFile(r0)     // Catch:{ OutOfMemoryError -> 0x0221 }
                int r5 = r15.c     // Catch:{ OutOfMemoryError -> 0x0221 }
                android.graphics.Bitmap r0 = net.fxgear.customface.BitmapUtil.GetRotatedBitmap(r0, r5)     // Catch:{ OutOfMemoryError -> 0x0221 }
                goto L_0x0020
            L_0x001a:
                java.lang.String r0 = r15.f717b     // Catch:{ OutOfMemoryError -> 0x0221 }
                android.graphics.Bitmap r0 = android.graphics.BitmapFactory.decodeFile(r0)     // Catch:{ OutOfMemoryError -> 0x0221 }
            L_0x0020:
                java.io.File r5 = new java.io.File     // Catch:{ OutOfMemoryError -> 0x021c }
                java.io.File r6 = android.os.Environment.getExternalStorageDirectory()     // Catch:{ OutOfMemoryError -> 0x021c }
                java.lang.String r7 = "FACE_TEMP"
                r5.<init>(r6, r7)     // Catch:{ OutOfMemoryError -> 0x021c }
                boolean r6 = r5.exists()     // Catch:{ OutOfMemoryError -> 0x021c }
                if (r6 == 0) goto L_0x0038
                java.lang.String r5 = r5.getAbsolutePath()     // Catch:{ OutOfMemoryError -> 0x021c }
                net.fxgear.GlobalDefine.DeleteDirectoryRecursive(r5)     // Catch:{ OutOfMemoryError -> 0x021c }
            L_0x0038:
                java.io.File r5 = new java.io.File     // Catch:{ OutOfMemoryError -> 0x021c }
                android.content.Context r6 = r15.f716a     // Catch:{ OutOfMemoryError -> 0x021c }
                java.io.File r6 = net.fxgear.GlobalDefine.GetRootDirectory(r6)     // Catch:{ OutOfMemoryError -> 0x021c }
                java.lang.String r7 = "FACE_TEMP"
                r5.<init>(r6, r7)     // Catch:{ OutOfMemoryError -> 0x021c }
                boolean r6 = r5.exists()     // Catch:{ OutOfMemoryError -> 0x021c }
                if (r6 != 0) goto L_0x004e
                r5.mkdirs()     // Catch:{ OutOfMemoryError -> 0x021c }
            L_0x004e:
                java.io.File r6 = r5.getAbsoluteFile()     // Catch:{ OutOfMemoryError -> 0x021c }
                long r6 = net.fxgear.util.FXUtil.GetAvailableSpaceSize(r6)     // Catch:{ OutOfMemoryError -> 0x021c }
                int r8 = net.fxgear.customface.BitmapUtil.GetBitmapFileSize(r0)     // Catch:{ OutOfMemoryError -> 0x021c }
                long r8 = (long) r8     // Catch:{ OutOfMemoryError -> 0x021c }
                r10 = 4
                int r11 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
                if (r11 > 0) goto L_0x0204
                if (r0 == 0) goto L_0x006b
                int r6 = r0.getWidth()     // Catch:{ OutOfMemoryError -> 0x021c }
                int r7 = r0.getHeight()     // Catch:{ OutOfMemoryError -> 0x021c }
                goto L_0x006d
            L_0x006b:
                r6 = 0
                r7 = 0
            L_0x006d:
                r8 = 1024(0x400, float:1.435E-42)
                int r8 = net.fxgear.util.FXUtil.CalculateRatioForCustomFaceImage(r6, r7, r8, r8)     // Catch:{ OutOfMemoryError -> 0x021c }
                r9 = 1
                if (r8 <= r9) goto L_0x010a
                int r6 = r6 / r8
                int r7 = r7 / r8
                android.graphics.Bitmap r6 = android.graphics.Bitmap.createScaledBitmap(r0, r6, r7, r9)     // Catch:{ Exception -> 0x00cc, all -> 0x00c8 }
                java.io.File r7 = new java.io.File     // Catch:{ Exception -> 0x00c5, all -> 0x00c2 }
                java.lang.String r9 = "FACE_TEMP"
                r7.<init>(r5, r9)     // Catch:{ Exception -> 0x00c5, all -> 0x00c2 }
                boolean r9 = r7.exists()     // Catch:{ Exception -> 0x00c0 }
                if (r9 == 0) goto L_0x008c
                r7.delete()     // Catch:{ Exception -> 0x00c0 }
            L_0x008c:
                java.lang.String r9 = r7.getAbsolutePath()     // Catch:{ Exception -> 0x00c0 }
                boolean r9 = net.fxgear.customface.BitmapUtil.save(r6, r9)     // Catch:{ Exception -> 0x00c0 }
                if (r9 == 0) goto L_0x00a1
                android.content.Context r9 = r15.f716a     // Catch:{ Exception -> 0x00c0 }
                int r11 = r15.d     // Catch:{ Exception -> 0x00c0 }
                int r12 = r15.e     // Catch:{ Exception -> 0x00c0 }
                int[] r9 = net.fxgear.util.FXUtil.GetFaceAreaDetecPositions(r9, r7, r11, r12)     // Catch:{ Exception -> 0x00c0 }
                goto L_0x00ab
            L_0x00a1:
                java.lang.String r9 = net.fxgear.customface.DetectCustomFacePoints.f714a     // Catch:{ Exception -> 0x00c0 }
                java.lang.String r11 = "[ERROR] :: mThread - fail to save resized bitmap"
                android.util.Log.e(r9, r11)     // Catch:{ Exception -> 0x00c0 }
                r9 = r4
            L_0x00ab:
                if (r6 == 0) goto L_0x00b6
                boolean r11 = r6.isRecycled()     // Catch:{ OutOfMemoryError -> 0x021c }
                if (r11 != 0) goto L_0x00b6
                r6.recycle()     // Catch:{ OutOfMemoryError -> 0x021c }
            L_0x00b6:
                boolean r6 = r7.exists()     // Catch:{ OutOfMemoryError -> 0x021c }
                if (r6 == 0) goto L_0x010b
                r7.delete()     // Catch:{ OutOfMemoryError -> 0x021c }
                goto L_0x010b
            L_0x00c0:
                r9 = move-exception
                goto L_0x00cf
            L_0x00c2:
                r5 = move-exception
                r7 = r4
                goto L_0x00f3
            L_0x00c5:
                r9 = move-exception
                r7 = r4
                goto L_0x00cf
            L_0x00c8:
                r5 = move-exception
                r6 = r4
                r7 = r6
                goto L_0x00f3
            L_0x00cc:
                r9 = move-exception
                r6 = r4
                r7 = r6
            L_0x00cf:
                java.lang.String r11 = net.fxgear.customface.DetectCustomFacePoints.f714a     // Catch:{ all -> 0x00f2 }
                java.lang.String r12 = "[ERROR] :: mThread - resize image exception"
                android.util.Log.e(r11, r12)     // Catch:{ all -> 0x00f2 }
                r9.printStackTrace()     // Catch:{ all -> 0x00f2 }
                if (r6 == 0) goto L_0x00e6
                boolean r9 = r6.isRecycled()     // Catch:{ OutOfMemoryError -> 0x021c }
                if (r9 != 0) goto L_0x00e6
                r6.recycle()     // Catch:{ OutOfMemoryError -> 0x021c }
            L_0x00e6:
                if (r7 == 0) goto L_0x010a
                boolean r6 = r7.exists()     // Catch:{ OutOfMemoryError -> 0x021c }
                if (r6 == 0) goto L_0x010a
                r7.delete()     // Catch:{ OutOfMemoryError -> 0x021c }
                goto L_0x010a
            L_0x00f2:
                r5 = move-exception
            L_0x00f3:
                if (r6 == 0) goto L_0x00fe
                boolean r8 = r6.isRecycled()     // Catch:{ OutOfMemoryError -> 0x021c }
                if (r8 != 0) goto L_0x00fe
                r6.recycle()     // Catch:{ OutOfMemoryError -> 0x021c }
            L_0x00fe:
                if (r7 == 0) goto L_0x0109
                boolean r6 = r7.exists()     // Catch:{ OutOfMemoryError -> 0x021c }
                if (r6 == 0) goto L_0x0109
                r7.delete()     // Catch:{ OutOfMemoryError -> 0x021c }
            L_0x0109:
                throw r5     // Catch:{ OutOfMemoryError -> 0x021c }
            L_0x010a:
                r9 = r4
            L_0x010b:
                java.io.File r6 = new java.io.File     // Catch:{ OutOfMemoryError -> 0x021c }
                java.lang.String r7 = "temp_bitmap.bmp"
                r6.<init>(r5, r7)     // Catch:{ OutOfMemoryError -> 0x021c }
                boolean r5 = r6.exists()     // Catch:{ OutOfMemoryError -> 0x021c }
                if (r5 == 0) goto L_0x011b
                r6.delete()     // Catch:{ OutOfMemoryError -> 0x021c }
            L_0x011b:
                java.lang.Thread r5 = java.lang.Thread.currentThread()     // Catch:{ OutOfMemoryError -> 0x021c }
                boolean r5 = r5.isInterrupted()     // Catch:{ OutOfMemoryError -> 0x021c }
                r7 = -2
                if (r5 == 0) goto L_0x013b
                java.lang.String r5 = net.fxgear.customface.DetectCustomFacePoints.f714a     // Catch:{ OutOfMemoryError -> 0x021c }
                java.lang.String r6 = "customFaceWorker cancel"
                android.util.Log.d(r5, r6)     // Catch:{ OutOfMemoryError -> 0x021c }
                net.fxgear.customface.DetectCustomFacePoints$OnDetectCustomFaceListener r5 = r15.f     // Catch:{ OutOfMemoryError -> 0x021c }
                if (r5 == 0) goto L_0x013a
                net.fxgear.customface.DetectCustomFacePoints$OnDetectCustomFaceListener r5 = r15.f     // Catch:{ OutOfMemoryError -> 0x021c }
                r5.OnErrorToDetectCustomFace(r7, r4)     // Catch:{ OutOfMemoryError -> 0x021c }
                r15.f = r4     // Catch:{ OutOfMemoryError -> 0x021c }
            L_0x013a:
                return
            L_0x013b:
                java.lang.String r5 = r6.getAbsolutePath()     // Catch:{ OutOfMemoryError -> 0x021c }
                boolean r11 = net.fxgear.customface.BitmapUtil.save(r0, r5)     // Catch:{ OutOfMemoryError -> 0x01fd }
                if (r11 == 0) goto L_0x01d7
                if (r9 == 0) goto L_0x0153
                r11 = 0
            L_0x0148:
                if (r11 >= r10) goto L_0x0153
                r12 = r9[r11]     // Catch:{ OutOfMemoryError -> 0x01fd }
                int r12 = r12 * r8
                r9[r11] = r12     // Catch:{ OutOfMemoryError -> 0x01fd }
                int r11 = r11 + 1
                goto L_0x0148
            L_0x0153:
                android.content.Context r8 = r15.f716a     // Catch:{ OutOfMemoryError -> 0x01fd }
                int r10 = r15.d     // Catch:{ OutOfMemoryError -> 0x01fd }
                int r11 = r15.e     // Catch:{ OutOfMemoryError -> 0x01fd }
                int[] r8 = net.fxgear.util.FXUtil.GetFaceDetectPositions(r8, r6, r10, r11, r9)     // Catch:{ OutOfMemoryError -> 0x01fd }
                float[] r9 = net.fxgear.customface.CustomFaceInterface.GetFaceAngle()     // Catch:{ OutOfMemoryError -> 0x01d3 }
                int r10 = net.fxgear.customface.CustomFaceInterface.GetCroppedFaceAreaPercent()     // Catch:{ OutOfMemoryError -> 0x01d0 }
                int r11 = net.fxgear.customface.CustomFaceInterface.GetFaceTrackingResult()     // Catch:{ OutOfMemoryError -> 0x01c8 }
                java.lang.Thread r12 = java.lang.Thread.currentThread()     // Catch:{ OutOfMemoryError -> 0x01c6 }
                boolean r12 = r12.isInterrupted()     // Catch:{ OutOfMemoryError -> 0x01c6 }
                if (r12 == 0) goto L_0x0191
                java.lang.String r3 = net.fxgear.customface.DetectCustomFacePoints.f714a     // Catch:{ OutOfMemoryError -> 0x01c6 }
                java.lang.String r12 = "customFaceWorker cancel"
                android.util.Log.d(r3, r12)     // Catch:{ OutOfMemoryError -> 0x01c6 }
                boolean r3 = r6.exists()     // Catch:{ OutOfMemoryError -> 0x01c6 }
                if (r3 == 0) goto L_0x0185
                r6.delete()     // Catch:{ OutOfMemoryError -> 0x01c6 }
            L_0x0185:
                net.fxgear.customface.DetectCustomFacePoints$OnDetectCustomFaceListener r3 = r15.f     // Catch:{ OutOfMemoryError -> 0x01c6 }
                if (r3 == 0) goto L_0x0190
                net.fxgear.customface.DetectCustomFacePoints$OnDetectCustomFaceListener r3 = r15.f     // Catch:{ OutOfMemoryError -> 0x01c6 }
                r3.OnErrorToDetectCustomFace(r7, r4)     // Catch:{ OutOfMemoryError -> 0x01c6 }
                r15.f = r4     // Catch:{ OutOfMemoryError -> 0x01c6 }
            L_0x0190:
                return
            L_0x0191:
                if (r8 == 0) goto L_0x01b4
                int r7 = r8.length     // Catch:{ OutOfMemoryError -> 0x01c6 }
                r12 = 0
            L_0x0195:
                if (r3 >= r7) goto L_0x01a0
                r13 = r8[r3]     // Catch:{ OutOfMemoryError -> 0x01c6 }
                if (r13 != 0) goto L_0x019d
                int r12 = r12 + 1
            L_0x019d:
                int r3 = r3 + 1
                goto L_0x0195
            L_0x01a0:
                int r3 = r8.length     // Catch:{ OutOfMemoryError -> 0x01c6 }
                if (r12 >= r3) goto L_0x01a5
                r3 = -1
                goto L_0x01b0
            L_0x01a5:
                java.lang.String r3 = net.fxgear.customface.DetectCustomFacePoints.f714a     // Catch:{ OutOfMemoryError -> 0x01c6 }
                java.lang.String r7 = "[ERROR] :: face detect error in faceArea."
                android.util.Log.e(r3, r7)     // Catch:{ OutOfMemoryError -> 0x01c6 }
                r3 = 20
            L_0x01b0:
                r14 = r10
                r10 = r3
                r3 = r14
                goto L_0x01e7
            L_0x01b4:
                if (r8 != 0) goto L_0x01c3
                java.lang.String r3 = net.fxgear.customface.DetectCustomFacePoints.f714a     // Catch:{ OutOfMemoryError -> 0x01c6 }
                java.lang.String r7 = "[ERROR] :: face detect error."
                android.util.Log.e(r3, r7)     // Catch:{ OutOfMemoryError -> 0x01c6 }
                r3 = r10
                r10 = 18
                goto L_0x01e7
            L_0x01c3:
                r3 = r10
                r10 = 0
                goto L_0x01e7
            L_0x01c6:
                r3 = move-exception
                goto L_0x01ca
            L_0x01c8:
                r3 = move-exception
                r11 = -1
            L_0x01ca:
                r14 = r3
                r3 = r0
                r0 = r5
                r5 = r14
                goto L_0x0229
            L_0x01d0:
                r6 = move-exception
                r3 = r0
                goto L_0x0201
            L_0x01d3:
                r6 = move-exception
                r3 = r0
                r9 = r4
                goto L_0x0201
            L_0x01d7:
                java.lang.String r7 = net.fxgear.customface.DetectCustomFacePoints.f714a     // Catch:{ OutOfMemoryError -> 0x01fd }
                java.lang.String r8 = "[ERROR] :: fail to save bitmap file."
                android.util.Log.e(r7, r8)     // Catch:{ OutOfMemoryError -> 0x01fd }
                r7 = 17
                r8 = r4
                r9 = r8
                r10 = 17
                r11 = -1
            L_0x01e7:
                if (r10 == r2) goto L_0x01f9
                boolean r7 = r6.exists()     // Catch:{ OutOfMemoryError -> 0x01f3 }
                if (r7 == 0) goto L_0x01f9
                r6.delete()     // Catch:{ OutOfMemoryError -> 0x01f3 }
                goto L_0x01f9
            L_0x01f3:
                r6 = move-exception
                r10 = r3
                r3 = r0
                r0 = r5
                r5 = r6
                goto L_0x0229
            L_0x01f9:
                r6 = r3
                r3 = r5
                r5 = r4
                goto L_0x0218
            L_0x01fd:
                r6 = move-exception
                r3 = r0
                r8 = r4
                r9 = r8
            L_0x0201:
                r0 = r5
                r5 = r6
                goto L_0x0227
            L_0x0204:
                java.lang.String r5 = net.fxgear.customface.DetectCustomFacePoints.f714a     // Catch:{ OutOfMemoryError -> 0x021c }
                java.lang.String r11 = "[ERROR] :: There is No enough space for saving."
                android.util.Log.e(r5, r11)     // Catch:{ OutOfMemoryError -> 0x021c }
                r5 = 0
                long r8 = r8 - r6
                java.lang.Long r5 = java.lang.Long.valueOf(r8)     // Catch:{ OutOfMemoryError -> 0x021c }
                r3 = r4
                r8 = r3
                r9 = r8
                r6 = 0
                r11 = -1
            L_0x0218:
                r14 = r10
                r10 = r6
                r6 = r14
                goto L_0x023b
            L_0x021c:
                r5 = move-exception
                r3 = r0
                r0 = r4
                r8 = r0
                goto L_0x0226
            L_0x0221:
                r0 = move-exception
                r5 = r0
                r0 = r4
                r3 = r0
                r8 = r3
            L_0x0226:
                r9 = r8
            L_0x0227:
                r10 = 0
                r11 = -1
            L_0x0229:
                java.lang.String r6 = net.fxgear.customface.DetectCustomFacePoints.f714a
                java.lang.String r7 = "[ERRPR] :: OutOfMemoryError"
                android.util.Log.e(r6, r7)
                r6 = 15
                r5.printStackTrace()
                r5 = r4
                r14 = r3
                r3 = r0
                r0 = r14
            L_0x023b:
                if (r0 == 0) goto L_0x0246
                boolean r7 = r0.isRecycled()
                if (r7 != 0) goto L_0x0246
                r0.recycle()
            L_0x0246:
                r0 = r6
                goto L_0x0259
            L_0x0248:
                java.lang.String r0 = net.fxgear.customface.DetectCustomFacePoints.f714a
                java.lang.String r5 = "[ERROR] :: Not found imageFile."
                android.util.Log.e(r0, r5)
                r0 = 16
                r3 = r4
                r5 = r3
                r8 = r5
                r9 = r8
                r10 = 0
                r11 = -1
            L_0x0259:
                switch(r11) {
                    case -2: goto L_0x025e;
                    case -1: goto L_0x0260;
                    default: goto L_0x025c;
                }
            L_0x025c:
                r1 = r0
                goto L_0x0260
            L_0x025e:
                r1 = 19
            L_0x0260:
                android.os.Handler r0 = net.fxgear.customface.DetectCustomFacePoints.f715b
                if (r0 == 0) goto L_0x02a8
                android.os.Message r0 = new android.os.Message
                r0.<init>()
                r6 = 100
                r0.what = r6
                r0.arg1 = r1
                net.fxgear.customface.DetectCustomFacePoints$a r6 = new net.fxgear.customface.DetectCustomFacePoints$a
                r6.<init>()
                net.fxgear.customface.DetectCustomFacePoints$OnDetectCustomFaceListener r4 = r15.f
                r6.f = r4
                if (r1 != r2) goto L_0x0285
                r6.f718a = r3
                r6.f719b = r8
                r6.c = r9
                r6.d = r10
                goto L_0x029f
            L_0x0285:
                java.lang.String r2 = net.fxgear.customface.DetectCustomFacePoints.f714a
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                java.lang.String r4 = "[ERROR] :: resultCode: "
                r3.append(r4)
                r3.append(r1)
                java.lang.String r1 = r3.toString()
                android.util.Log.e(r2, r1)
                r6.e = r5
            L_0x029f:
                r0.obj = r6
                android.os.Handler r1 = net.fxgear.customface.DetectCustomFacePoints.f715b
                r1.sendMessage(r0)
            L_0x02a8:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: net.fxgear.customface.DetectCustomFacePoints.DetectFacePointsThread.run():void");
        }

        public synchronized void start() {
            super.start();
            if (this.f != null) {
                this.f.OnStartToDetectCustomFace();
            }
        }

        public void interrupt() {
            super.interrupt();
            if (DetectCustomFacePoints.f715b != null) {
                DetectCustomFacePoints.f715b.removeCallbacksAndMessages((Object) null);
                Handler unused = DetectCustomFacePoints.f715b = null;
            }
            this.f717b = null;
            this.f716a = null;
        }
    }
}
