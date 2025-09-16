package net.fxgear.customface;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import net.fxgear.fittingview.data.FittingFaceData;
import net.fxgear.fittingview.data.a;
import net.fxgear.fittingview.data.b;
import net.fxgear.util.FXUtil;

public class CustomFaceInterface {
    static final int FACE_DETECTION_FAIL_WITH_LOW_SCORE = -2;
    static final int FACE_DETECTION_FAIL_WITH_NO_FACE = -1;
    static final int FACE_DETECTION_SUCCESS = 1;
    private static final String TAG = "CustomFaceInterface";
    private static int[] info = new int[4];
    private static float[] mPose = new float[3];
    private static int[] trackLog = new int[4];
    private Context context;
    private c faceMeshGenerator;
    private e faceTextureGenerator;
    private f featurePointManager;
    private a mAnimationData;
    private b mAvatarData;
    private float mBilateralFilteringValue = 0.5f;
    private FittingFaceData mFaceData;
    private boolean mIsInitialized = false;
    private h renderer;
    private a resourceManager;

    public static native void checkSdkAllowed(Context context2);

    public static native int[] faceLandmarkAreaDetectorJNI(String str, int[] iArr);

    public static native void faceLandmarkDeleteJNI();

    public static native int[] faceLandmarkDetectorJNI(String str, boolean z, int i, int i2, int i3, int i4, int[] iArr, int[] iArr2);

    public static native boolean faceLandmarkInitJNI(String str, String str2, String str3, String str4, String str5);

    public static native double getErrorJNI();

    public static native boolean matrixSolverInitJNI(int[] iArr, int i, int[] iArr2, int i2, int[] iArr3, int[] iArr4, int i3, int i4, int i5, int i6);

    public static native int[] modPoissonBlendingJNI(int[] iArr, int[] iArr2, int[] iArr3, int i, int i2);

    public static native void nextIterationJNI();

    public static native void releaseJNI();

    public static native void updateImageJNI(int[] iArr, int i);

    static {
        System.loadLibrary("face_landmark");
    }

    @SuppressLint({"NewApi"})
    public CustomFaceInterface(Context context2) {
        this.context = context2;
    }

    public void Initial(FittingFaceData fittingFaceData, boolean z) {
        if (this.mFaceData == null || this.mFaceData.GetFaceGender() != fittingFaceData.GetFaceGender()) {
            if (this.mIsInitialized) {
                release();
            }
            this.mIsInitialized = false;
        }
        this.mFaceData = fittingFaceData;
        if (!this.mIsInitialized && z) {
            if (!new File(fittingFaceData.GetCommonFaceDB()).exists() || !new File(fittingFaceData.GetCommonBaseDB()).exists() || !new File(fittingFaceData.GetCommonLipsDB()).exists() || !new File(fittingFaceData.GetCommonEyeLDB()).exists() || !new File(fittingFaceData.GetCommonEyeRDB()).exists()) {
                Log.e(TAG, "[c] ERROR: Initial DB file not found!");
                return;
            }
            this.resourceManager = new a(this.context, fittingFaceData);
            this.featurePointManager = new f();
            this.faceMeshGenerator = new c(this.resourceManager, this.featurePointManager);
            this.faceTextureGenerator = new e(this.resourceManager);
            this.renderer = new h(this.context);
            this.renderer.a(this.resourceManager, this.featurePointManager, this.faceMeshGenerator, this.faceTextureGenerator);
            this.mIsInitialized = true;
        }
    }

    public FittingFaceData GetFaceData() {
        return this.mFaceData;
    }

    public static int[] GetFaceFeatureAreaDetect(FittingFaceData fittingFaceData) {
        info[0] = -90;
        info[1] = -90;
        info[2] = -90;
        info[3] = 0;
        trackLog[0] = -1;
        if (!new File(fittingFaceData.GetCommonFaceDB()).exists() || !new File(fittingFaceData.GetCommonBaseDB()).exists() || !new File(fittingFaceData.GetCommonLipsDB()).exists() || !new File(fittingFaceData.GetCommonEyeLDB()).exists() || !new File(fittingFaceData.GetCommonEyeRDB()).exists()) {
            Log.e(TAG, "[c] GetFaceFeatureDetect DB file not found!");
            return null;
        }
        faceLandmarkInitJNI(fittingFaceData.GetCommonFaceDB(), fittingFaceData.GetCommonBaseDB(), fittingFaceData.GetCommonLipsDB(), fittingFaceData.GetCommonEyeLDB(), fittingFaceData.GetCommonEyeRDB());
        if (fittingFaceData.GetCustomBitmapFilePath() == null) {
            Log.e(TAG, "[c] ERROR: GetFaceFeatureDetect faceData.GetCustomBitmapFilePath() == null");
            faceLandmarkDeleteJNI();
            return null;
        }
        int[] faceLandmarkAreaDetectorJNI = faceLandmarkAreaDetectorJNI(fittingFaceData.GetCustomBitmapFilePath(), trackLog);
        String str = TAG;
        Log.i(str, "[c] areas: " + faceLandmarkAreaDetectorJNI[0] + ", " + faceLandmarkAreaDetectorJNI[1] + ", " + faceLandmarkAreaDetectorJNI[2] + ", " + faceLandmarkAreaDetectorJNI[3]);
        faceLandmarkDeleteJNI();
        return faceLandmarkAreaDetectorJNI;
    }

    public static int[] GetFaceFeatureDetect(FittingFaceData fittingFaceData, boolean z, int i, int i2, int i3, int i4) {
        info[0] = -90;
        info[1] = -90;
        info[2] = -90;
        info[3] = 0;
        trackLog[0] = -1;
        if (!new File(fittingFaceData.GetCommonFaceDB()).exists() || !new File(fittingFaceData.GetCommonBaseDB()).exists() || !new File(fittingFaceData.GetCommonLipsDB()).exists() || !new File(fittingFaceData.GetCommonEyeLDB()).exists() || !new File(fittingFaceData.GetCommonEyeRDB()).exists()) {
            Log.e(TAG, "[c] GetFaceFeatureDetect DB file not found!");
            return null;
        }
        faceLandmarkInitJNI(fittingFaceData.GetCommonFaceDB(), fittingFaceData.GetCommonBaseDB(), fittingFaceData.GetCommonLipsDB(), fittingFaceData.GetCommonEyeLDB(), fittingFaceData.GetCommonEyeRDB());
        if (fittingFaceData.GetCustomBitmapFilePath() == null) {
            Log.e(TAG, "[c] ERROR: GetFaceFeatureDetect faceData.GetCustomBitmapFilePath() == null");
            faceLandmarkDeleteJNI();
            return null;
        }
        int[] faceLandmarkDetectorJNI = faceLandmarkDetectorJNI(fittingFaceData.GetCustomBitmapFilePath(), z, i, i2, i3, i4, info, trackLog);
        String str = TAG;
        Log.e(str, "[c] ########################################   FACE TRACKING LOG = " + trackLog[0]);
        faceLandmarkDeleteJNI();
        return faceLandmarkDetectorJNI;
    }

    public static float[] GetFaceAngle() {
        mPose[0] = ((float) info[0]) / 90.0f;
        mPose[1] = ((float) info[1]) / 90.0f;
        mPose[2] = ((float) info[2]) / 90.0f;
        return mPose;
    }

    public static int GetCroppedFaceAreaPercent() {
        return 100 - info[3];
    }

    public static int GetFaceTrackingResult() {
        return trackLog[0];
    }

    public boolean setFaceFeatureDetectNSave(FittingFaceData fittingFaceData, int[] iArr, String str) {
        Bitmap decodeFile = BitmapFactory.decodeFile(str);
        if (decodeFile == null) {
            Log.e(TAG, "[c] setFaceFeatureDetectNSave faceBmp == null");
            return false;
        }
        this.featurePointManager.a(decodeFile, fittingFaceData.GetCustomDetectPosition());
        decodeFile.recycle();
        CopyFile(new File(str), fittingFaceData.GetCustomFaceDetectOriImageFile());
        return SaveFeaturePosition(iArr, fittingFaceData.GetCustomFaceDetectPositionFile());
    }

    public boolean PrepareCustomFace() {
        String GetCustomBitmapFilePath = this.mFaceData.GetCustomBitmapFilePath();
        int[] GetCustomDetectPosition = this.mFaceData.GetCustomDetectPosition();
        if (GetCustomBitmapFilePath == null || ((!GetCustomBitmapFilePath.contains(".bmp") && !GetCustomBitmapFilePath.contains(".BMP")) || GetCustomDetectPosition == null || GetCustomDetectPosition.length != 42)) {
            Log.e(TAG, "PrepareCustomFace(), [ERROR] :: Not Support params!");
            return false;
        } else if (!setFaceFeatureDetectNSave(this.mFaceData, GetCustomDetectPosition, GetCustomBitmapFilePath)) {
            Log.e(TAG, "PrepareCustomFace(), [ERROR] :: fail to setFaceFeatureDetectNSave");
            return false;
        } else {
            this.renderer.b();
            return true;
        }
    }

    public boolean GenerateCustomFace() {
        return this.renderer.a(this.mFaceData.GetFaceGender(), this.mFaceData.GetModelGender());
    }

    public boolean SaveCustomMesh() {
        String str;
        boolean z = false;
        for (int i = 0; i < this.resourceManager.q(); i++) {
            float[] a2 = this.faceMeshGenerator.a(i);
            for (int i2 = 0; i2 < a2.length / 3; i2++) {
                int i3 = (i2 * 3) + 0;
                a2[i3] = a2[i3] * -1.0f;
            }
            String str2 = TAG;
            Log.e(str2, "[c] UpdateCustomMesh() " + i + " finalMayaPosition.length: " + a2.length);
            if (i == 0) {
                str = this.mFaceData.GetCustomFaceMeshType1File();
            } else if (i == 1) {
                str = this.mFaceData.GetCustomFaceMeshType2File();
            } else {
                str = this.mFaceData.GetCustomFaceMeshType3File();
            }
            CopyFile(new File(this.mFaceData.GetFaceBaseGenderBaseBin()), str);
            z = UpdatePosition(a2, str);
        }
        return z;
    }

    public void release() {
        if (this.mFaceData != null) {
            this.mFaceData = null;
        }
        if (this.resourceManager != null) {
            this.resourceManager.b();
            this.resourceManager = null;
        }
        if (this.featurePointManager != null) {
            this.featurePointManager.a();
            this.featurePointManager = null;
        }
        if (this.faceMeshGenerator != null) {
            this.faceMeshGenerator.b();
            this.faceMeshGenerator = null;
        }
        if (this.faceTextureGenerator != null) {
            this.faceTextureGenerator.e();
            this.faceTextureGenerator = null;
        }
        if (this.renderer != null) {
            this.renderer.c();
            this.renderer = null;
        }
        this.mIsInitialized = false;
    }

    private boolean UpdateUV(float[] fArr, String str) {
        int i;
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(str, "rw");
            byte[] bArr = new byte[4];
            randomAccessFile.read(bArr);
            int i2 = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).getInt();
            boolean z = true;
            boolean z2 = (i2 & 1) != 0;
            boolean z3 = (i2 & 2) != 0;
            boolean z4 = (i2 & 4) != 0;
            int i3 = i2 & 8;
            int i4 = i2 & 16;
            int i5 = i2 & 32;
            int i6 = i2 & 64;
            if (z2) {
                randomAccessFile.read(bArr);
                i = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).getInt();
                randomAccessFile.skipBytes(i * 12);
            } else {
                i = 0;
            }
            if (z3) {
                randomAccessFile.skipBytes(i * 12);
            }
            if (z4) {
                ByteBuffer order = ByteBuffer.allocate(i * 8).order(ByteOrder.LITTLE_ENDIAN);
                FloatBuffer asFloatBuffer = order.asFloatBuffer();
                for (float put : fArr) {
                    asFloatBuffer.put(put);
                }
                order.position(0);
                randomAccessFile.write(order.array());
                order.clear();
            } else {
                z = false;
            }
            randomAccessFile.close();
            return z;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private boolean UpdatePosition(float[] fArr, String str) {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(str, "rw");
            boolean z = true;
            randomAccessFile.skipBytes(((int) randomAccessFile.length()) - ((fArr.length + 1) * 4));
            byte[] bArr = new byte[4];
            randomAccessFile.read(bArr);
            int i = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).getInt();
            String str2 = TAG;
            StringBuilder sb = new StringBuilder();
            sb.append("[c] SaveCustomMesh positionCount: ");
            sb.append(i);
            sb.append(", same: ");
            int i2 = i * 3;
            sb.append(fArr.length == i2);
            Log.i(str2, sb.toString());
            if (fArr.length == i2) {
                ByteBuffer order = ByteBuffer.allocate(fArr.length * 4).order(ByteOrder.LITTLE_ENDIAN);
                FloatBuffer asFloatBuffer = order.asFloatBuffer();
                for (float put : fArr) {
                    asFloatBuffer.put(put);
                }
                order.position(0);
                Log.i(TAG, "[c] SaveCustomMesh vertex positionAfterTBC.length: " + order.array().length);
                randomAccessFile.write(order.array());
                order.clear();
            } else {
                z = false;
            }
            randomAccessFile.close();
            return z;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public void PrepareBilateralFiltering(String str) {
        Log.e(TAG, "[c] PrepareBilateralFiltering()");
        if (this.mFaceData == null) {
            String str2 = TAG;
            Log.e(str2, "[c] ERROR: PrepareBilateralFiltering mFaceData: " + this.mFaceData);
        } else if (this.faceTextureGenerator == null || !this.faceTextureGenerator.f()) {
            this.mFaceData.SetCustomBitmapFilePath(str);
            this.faceTextureGenerator = new e((a) null);
            this.faceTextureGenerator.a(this.mFaceData);
        } else {
            Log.e(TAG, "[c] WARNING: PrepareBilateralFiltering already is prepared!");
        }
    }

    public void SetBilateralFilteringValue(float f) {
        String str = TAG;
        Log.e(str, "[c] SetBilateralFilteringValue() - " + f);
        this.mBilateralFilteringValue = f;
    }

    public float GetBilateralFilteringValue() {
        return this.mBilateralFilteringValue;
    }

    public int GenerateBilateralFilteringTexture() {
        Log.e(TAG, "[c] GetBilateralFilteringTexture()");
        if (this.faceTextureGenerator != null) {
            return this.faceTextureGenerator.a(this.mBilateralFilteringValue);
        }
        Log.e(TAG, "[c] ERROR: GetBilateralFiltering faceTextureGenerator == null!");
        return 0;
    }

    public void SaveBilateralFiltering() {
        Log.e(TAG, "[c] SaveBilateralFiltering()");
        if (this.faceTextureGenerator == null || this.mFaceData == null) {
            Log.e(TAG, "[c] ERROR: SaveBilateralFiltering faceTextureGenerator == null or mFaceData == null");
        } else {
            this.faceTextureGenerator.a(this.mFaceData.GetCustomBitmapFilePath());
        }
    }

    public void ReleaseBilateralFiltering() {
        Log.e(TAG, "[c] ReleaseBilateralFiltering()");
        if (this.faceTextureGenerator != null) {
            this.faceTextureGenerator.g();
            this.faceTextureGenerator = null;
            return;
        }
        Log.e(TAG, "[c] ERROR: ReleaseBilateralFiltering faceTextureGenerator == null!");
    }

    public void SetFittingAvatarData(b bVar) {
        this.mAvatarData = bVar;
    }

    public b GetFittingAvatarData() {
        return this.mAvatarData;
    }

    public void SetFittingAnimationData(a aVar) {
        this.mAnimationData = aVar;
    }

    public a GetFittingAnimationData() {
        return this.mAnimationData;
    }

    private static boolean CopyFile(File file, String str) {
        if (file == null || !file.exists()) {
            return false;
        }
        if (str != null && str.equals(file.getAbsolutePath())) {
            return true;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            FileOutputStream fileOutputStream = new FileOutputStream(str);
            byte[] bArr = new byte[FXUtil.MAX_CUSTOM_FACE_IMAGE_SIZE];
            while (true) {
                int read = fileInputStream.read(bArr, 0, FXUtil.MAX_CUSTOM_FACE_IMAGE_SIZE);
                if (read != -1) {
                    fileOutputStream.write(bArr, 0, read);
                } else {
                    fileOutputStream.close();
                    fileInputStream.close();
                    return true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x002e A[SYNTHETIC, Splitter:B:20:0x002e] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0034 A[SYNTHETIC, Splitter:B:24:0x0034] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean SavePNG(android.graphics.Bitmap r2, java.lang.String r3) {
        /*
            java.io.File r0 = new java.io.File
            r0.<init>(r3)
            r3 = 0
            r0.createNewFile()     // Catch:{ Exception -> 0x0027 }
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x0027 }
            r1.<init>(r0)     // Catch:{ Exception -> 0x0027 }
            android.graphics.Bitmap$CompressFormat r3 = android.graphics.Bitmap.CompressFormat.PNG     // Catch:{ Exception -> 0x0022, all -> 0x001f }
            r0 = 100
            r2.compress(r3, r0, r1)     // Catch:{ Exception -> 0x0022, all -> 0x001f }
            r2 = 1
            r1.close()     // Catch:{ IOException -> 0x001a }
            goto L_0x0031
        L_0x001a:
            r3 = move-exception
            r3.printStackTrace()
            goto L_0x0031
        L_0x001f:
            r2 = move-exception
            r3 = r1
            goto L_0x0032
        L_0x0022:
            r2 = move-exception
            r3 = r1
            goto L_0x0028
        L_0x0025:
            r2 = move-exception
            goto L_0x0032
        L_0x0027:
            r2 = move-exception
        L_0x0028:
            r2.printStackTrace()     // Catch:{ all -> 0x0025 }
            r2 = 0
            if (r3 == 0) goto L_0x0031
            r3.close()     // Catch:{ IOException -> 0x001a }
        L_0x0031:
            return r2
        L_0x0032:
            if (r3 == 0) goto L_0x003c
            r3.close()     // Catch:{ IOException -> 0x0038 }
            goto L_0x003c
        L_0x0038:
            r3 = move-exception
            r3.printStackTrace()
        L_0x003c:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: net.fxgear.customface.CustomFaceInterface.SavePNG(android.graphics.Bitmap, java.lang.String):boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x004e A[SYNTHETIC, Splitter:B:23:0x004e] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0059 A[SYNTHETIC, Splitter:B:28:0x0059] */
    /* JADX WARNING: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean SaveFeaturePosition(int[] r5, java.lang.String r6) {
        /*
            r0 = 0
            r1 = 0
            java.io.File r2 = new java.io.File     // Catch:{ Exception -> 0x0048 }
            r2.<init>(r6)     // Catch:{ Exception -> 0x0048 }
            r2.createNewFile()     // Catch:{ Exception -> 0x0048 }
            int r6 = r5.length     // Catch:{ Exception -> 0x0048 }
            int r6 = r6 * 4
            java.nio.ByteBuffer r6 = java.nio.ByteBuffer.allocate(r6)     // Catch:{ Exception -> 0x0048 }
            java.nio.ByteOrder r3 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ Exception -> 0x0048 }
            java.nio.ByteBuffer r6 = r6.order(r3)     // Catch:{ Exception -> 0x0048 }
            java.nio.IntBuffer r3 = r6.asIntBuffer()     // Catch:{ Exception -> 0x0048 }
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x0048 }
            r4.<init>(r2)     // Catch:{ Exception -> 0x0048 }
            r1 = 0
        L_0x0021:
            int r2 = r5.length     // Catch:{ Exception -> 0x0043, all -> 0x0040 }
            if (r1 >= r2) goto L_0x002c
            r2 = r5[r1]     // Catch:{ Exception -> 0x0043, all -> 0x0040 }
            r3.put(r2)     // Catch:{ Exception -> 0x0043, all -> 0x0040 }
            int r1 = r1 + 1
            goto L_0x0021
        L_0x002c:
            byte[] r5 = r6.array()     // Catch:{ Exception -> 0x0043, all -> 0x0040 }
            r4.write(r5)     // Catch:{ Exception -> 0x0043, all -> 0x0040 }
            r6.clear()     // Catch:{ Exception -> 0x0043, all -> 0x0040 }
            r4.close()     // Catch:{ IOException -> 0x003a }
            goto L_0x003e
        L_0x003a:
            r5 = move-exception
            r5.printStackTrace()
        L_0x003e:
            r0 = 1
            goto L_0x0056
        L_0x0040:
            r5 = move-exception
            r1 = r4
            goto L_0x0057
        L_0x0043:
            r5 = move-exception
            r1 = r4
            goto L_0x0049
        L_0x0046:
            r5 = move-exception
            goto L_0x0057
        L_0x0048:
            r5 = move-exception
        L_0x0049:
            r5.printStackTrace()     // Catch:{ all -> 0x0046 }
            if (r1 == 0) goto L_0x0056
            r1.close()     // Catch:{ IOException -> 0x0052 }
            goto L_0x0056
        L_0x0052:
            r5 = move-exception
            r5.printStackTrace()
        L_0x0056:
            return r0
        L_0x0057:
            if (r1 == 0) goto L_0x0061
            r1.close()     // Catch:{ IOException -> 0x005d }
            goto L_0x0061
        L_0x005d:
            r6 = move-exception
            r6.printStackTrace()
        L_0x0061:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: net.fxgear.customface.CustomFaceInterface.SaveFeaturePosition(int[], java.lang.String):boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0033 A[SYNTHETIC, Splitter:B:18:0x0033] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0046 A[SYNTHETIC, Splitter:B:27:0x0046] */
    /* JADX WARNING: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.nio.IntBuffer LoadFeaturePosition(java.lang.String r4) {
        /*
            r0 = 0
            java.io.File r1 = new java.io.File     // Catch:{ Exception -> 0x002c, all -> 0x0027 }
            r1.<init>(r4)     // Catch:{ Exception -> 0x002c, all -> 0x0027 }
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch:{ Exception -> 0x002c, all -> 0x0027 }
            r4.<init>(r1)     // Catch:{ Exception -> 0x002c, all -> 0x0027 }
            r1 = 168(0xa8, float:2.35E-43)
            byte[] r1 = new byte[r1]     // Catch:{ Exception -> 0x0025 }
            r4.read(r1)     // Catch:{ Exception -> 0x0025 }
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.wrap(r1)     // Catch:{ Exception -> 0x0025 }
            java.nio.ByteOrder r2 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ Exception -> 0x0025 }
            java.nio.ByteBuffer r1 = r1.order(r2)     // Catch:{ Exception -> 0x0025 }
            r4.close()     // Catch:{ IOException -> 0x0020 }
            goto L_0x003c
        L_0x0020:
            r4 = move-exception
            r4.printStackTrace()
            goto L_0x003c
        L_0x0025:
            r1 = move-exception
            goto L_0x002e
        L_0x0027:
            r4 = move-exception
            r3 = r0
            r0 = r4
            r4 = r3
            goto L_0x0044
        L_0x002c:
            r1 = move-exception
            r4 = r0
        L_0x002e:
            r1.printStackTrace()     // Catch:{ all -> 0x0043 }
            if (r4 == 0) goto L_0x003b
            r4.close()     // Catch:{ IOException -> 0x0037 }
            goto L_0x003b
        L_0x0037:
            r4 = move-exception
            r4.printStackTrace()
        L_0x003b:
            r1 = r0
        L_0x003c:
            if (r1 == 0) goto L_0x0042
            java.nio.IntBuffer r0 = r1.asIntBuffer()
        L_0x0042:
            return r0
        L_0x0043:
            r0 = move-exception
        L_0x0044:
            if (r4 == 0) goto L_0x004e
            r4.close()     // Catch:{ IOException -> 0x004a }
            goto L_0x004e
        L_0x004a:
            r4 = move-exception
            r4.printStackTrace()
        L_0x004e:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: net.fxgear.customface.CustomFaceInterface.LoadFeaturePosition(java.lang.String):java.nio.IntBuffer");
    }
}
