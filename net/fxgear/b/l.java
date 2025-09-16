package net.fxgear.b;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import net.fxgear.GlobalDefine;
import net.fxgear.b.h;

/* compiled from: FXNativeImporter */
public class l {

    /* compiled from: FXNativeImporter */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public int f699a;

        /* renamed from: b  reason: collision with root package name */
        public int f700b;
        public byte[] c;
        public byte[] d;
        public byte[] e;
        public byte[] f;
        public Bitmap g;
        public Bitmap h;
    }

    public static int a(int i) {
        switch (i) {
            case 0:
                return 66;
            case 1:
                return 61;
            case 2:
                return 89;
            case 3:
                return 75;
            case 4:
                return 71;
            case 5:
                return 24;
            case 6:
                return 26;
            case 7:
                return 27;
            case 8:
                return 70;
            case 9:
                return 0;
            case 10:
                return 2;
            case 11:
                return 3;
            case 12:
                return 68;
            case GlobalDefine.RESULT_CODE_ERROR_MALFORMEDURL:
                return 55;
            case 14:
                return 52;
            case GlobalDefine.RESULT_CODE_ERROR_OUT_OF_MEMORY:
                return 53;
            case GlobalDefine.RESULT_CODE_ERROR_NOT_FOUND_FILE:
                return 67;
            case GlobalDefine.RESULT_CODE_ERROR_FAILED_TO_SAVE_BITMAP:
                return 51;
            case GlobalDefine.RESULT_CODE_ERROR_FAILED_TO_DETECT:
                return 48;
            case GlobalDefine.RESULT_CODE_ERROR_FAILED_TO_DETECT_WITH_LOW_SCROE:
                return 49;
            case GlobalDefine.RESULT_CODE_ERROR_FAILED_TO_DETECT_ZERO_FACE:
                return 72;
            case 21:
                return -1;
            case 22:
                return -1;
            case 23:
                return -1;
            case 24:
                return -1;
            default:
                return -1;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:40:0x0086 A[SYNTHETIC, Splitter:B:40:0x0086] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x008b A[Catch:{ IOException -> 0x0049 }] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x009e A[SYNTHETIC, Splitter:B:50:0x009e] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00a3 A[Catch:{ IOException -> 0x0049 }] */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00b6 A[SYNTHETIC, Splitter:B:60:0x00b6] */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00bb A[Catch:{ IOException -> 0x0049 }] */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x00ce A[SYNTHETIC, Splitter:B:70:0x00ce] */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x00d3 A[Catch:{ IOException -> 0x0049 }] */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x00da A[Catch:{ IOException -> 0x0049 }] */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x00df A[Catch:{ IOException -> 0x0049 }] */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:47:0x0092=Splitter:B:47:0x0092, B:67:0x00c2=Splitter:B:67:0x00c2, B:37:0x007a=Splitter:B:37:0x007a, B:57:0x00aa=Splitter:B:57:0x00aa} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int[] a(java.lang.String r8) {
        /*
            r0 = 0
            java.io.File r1 = new java.io.File     // Catch:{ FileNotFoundException -> 0x00bf, IOException -> 0x00a7, OutOfMemoryError -> 0x008f, Exception -> 0x0077, all -> 0x0073 }
            r1.<init>(r8)     // Catch:{ FileNotFoundException -> 0x00bf, IOException -> 0x00a7, OutOfMemoryError -> 0x008f, Exception -> 0x0077, all -> 0x0073 }
            java.io.FileInputStream r8 = new java.io.FileInputStream     // Catch:{ FileNotFoundException -> 0x00bf, IOException -> 0x00a7, OutOfMemoryError -> 0x008f, Exception -> 0x0077, all -> 0x0073 }
            r8.<init>(r1)     // Catch:{ FileNotFoundException -> 0x00bf, IOException -> 0x00a7, OutOfMemoryError -> 0x008f, Exception -> 0x0077, all -> 0x0073 }
            java.nio.channels.FileChannel r2 = r8.getChannel()     // Catch:{ FileNotFoundException -> 0x0070, IOException -> 0x006d, OutOfMemoryError -> 0x006a, Exception -> 0x0067, all -> 0x0063 }
            long r3 = r1.length()     // Catch:{ FileNotFoundException -> 0x0060, IOException -> 0x005e, OutOfMemoryError -> 0x005c, Exception -> 0x005a }
            int r1 = (int) r3     // Catch:{ FileNotFoundException -> 0x0060, IOException -> 0x005e, OutOfMemoryError -> 0x005c, Exception -> 0x005a }
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.allocate(r1)     // Catch:{ FileNotFoundException -> 0x0060, IOException -> 0x005e, OutOfMemoryError -> 0x005c, Exception -> 0x005a }
            java.nio.ByteOrder r3 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ FileNotFoundException -> 0x0060, IOException -> 0x005e, OutOfMemoryError -> 0x005c, Exception -> 0x005a }
            r1.order(r3)     // Catch:{ FileNotFoundException -> 0x0060, IOException -> 0x005e, OutOfMemoryError -> 0x005c, Exception -> 0x005a }
            r2.read(r1)     // Catch:{ FileNotFoundException -> 0x0060, IOException -> 0x005e, OutOfMemoryError -> 0x005c, Exception -> 0x005a }
            r1.rewind()     // Catch:{ FileNotFoundException -> 0x0060, IOException -> 0x005e, OutOfMemoryError -> 0x005c, Exception -> 0x005a }
            int r3 = r1.getInt()     // Catch:{ FileNotFoundException -> 0x0060, IOException -> 0x005e, OutOfMemoryError -> 0x005c, Exception -> 0x005a }
            int[] r4 = new int[r3]     // Catch:{ FileNotFoundException -> 0x0060, IOException -> 0x005e, OutOfMemoryError -> 0x005c, Exception -> 0x005a }
            r5 = 0
        L_0x002a:
            if (r5 >= r3) goto L_0x0043
            int r6 = r1.getInt()     // Catch:{ FileNotFoundException -> 0x0060, IOException -> 0x005e, OutOfMemoryError -> 0x005c, Exception -> 0x005a }
            byte[] r6 = new byte[r6]     // Catch:{ FileNotFoundException -> 0x0060, IOException -> 0x005e, OutOfMemoryError -> 0x005c, Exception -> 0x005a }
            r1.get(r6)     // Catch:{ FileNotFoundException -> 0x0060, IOException -> 0x005e, OutOfMemoryError -> 0x005c, Exception -> 0x005a }
            java.lang.String r7 = new java.lang.String     // Catch:{ FileNotFoundException -> 0x0060, IOException -> 0x005e, OutOfMemoryError -> 0x005c, Exception -> 0x005a }
            r7.<init>(r6)     // Catch:{ FileNotFoundException -> 0x0060, IOException -> 0x005e, OutOfMemoryError -> 0x005c, Exception -> 0x005a }
            int r6 = d(r7)     // Catch:{ FileNotFoundException -> 0x0060, IOException -> 0x005e, OutOfMemoryError -> 0x005c, Exception -> 0x005a }
            r4[r5] = r6     // Catch:{ FileNotFoundException -> 0x0060, IOException -> 0x005e, OutOfMemoryError -> 0x005c, Exception -> 0x005a }
            int r5 = r5 + 1
            goto L_0x002a
        L_0x0043:
            if (r2 == 0) goto L_0x004b
            r2.close()     // Catch:{ IOException -> 0x0049 }
            goto L_0x004b
        L_0x0049:
            r8 = move-exception
            goto L_0x004f
        L_0x004b:
            r8.close()     // Catch:{ IOException -> 0x0049 }
            return r4
        L_0x004f:
            r8.printStackTrace()
            java.lang.String r8 = "FXNativeImporter : "
            java.lang.String r1 = "BoneLoader - Load io xxception"
            android.util.Log.w(r8, r1)
            return r0
        L_0x005a:
            r1 = move-exception
            goto L_0x007a
        L_0x005c:
            r1 = move-exception
            goto L_0x0092
        L_0x005e:
            r1 = move-exception
            goto L_0x00aa
        L_0x0060:
            r1 = move-exception
            goto L_0x00c2
        L_0x0063:
            r1 = move-exception
            r2 = r0
            goto L_0x00d8
        L_0x0067:
            r1 = move-exception
            r2 = r0
            goto L_0x007a
        L_0x006a:
            r1 = move-exception
            r2 = r0
            goto L_0x0092
        L_0x006d:
            r1 = move-exception
            r2 = r0
            goto L_0x00aa
        L_0x0070:
            r1 = move-exception
            r2 = r0
            goto L_0x00c2
        L_0x0073:
            r1 = move-exception
            r8 = r0
            r2 = r8
            goto L_0x00d8
        L_0x0077:
            r1 = move-exception
            r8 = r0
            r2 = r8
        L_0x007a:
            r1.printStackTrace()     // Catch:{ all -> 0x00d7 }
            java.lang.String r1 = "FXNativeImporter : "
            java.lang.String r3 = "BoneLoader - Error unknow"
            android.util.Log.w(r1, r3)     // Catch:{ all -> 0x00d7 }
            if (r2 == 0) goto L_0x0089
            r2.close()     // Catch:{ IOException -> 0x0049 }
        L_0x0089:
            if (r8 == 0) goto L_0x008e
            r8.close()     // Catch:{ IOException -> 0x0049 }
        L_0x008e:
            return r0
        L_0x008f:
            r1 = move-exception
            r8 = r0
            r2 = r8
        L_0x0092:
            r1.printStackTrace()     // Catch:{ all -> 0x00d7 }
            java.lang.String r1 = "FXNativeImporter : "
            java.lang.String r3 = "BoneLoader - Out of memory"
            android.util.Log.w(r1, r3)     // Catch:{ all -> 0x00d7 }
            if (r2 == 0) goto L_0x00a1
            r2.close()     // Catch:{ IOException -> 0x0049 }
        L_0x00a1:
            if (r8 == 0) goto L_0x00a6
            r8.close()     // Catch:{ IOException -> 0x0049 }
        L_0x00a6:
            return r0
        L_0x00a7:
            r1 = move-exception
            r8 = r0
            r2 = r8
        L_0x00aa:
            r1.printStackTrace()     // Catch:{ all -> 0x00d7 }
            java.lang.String r1 = "FXNativeImporter : "
            java.lang.String r3 = "BoneLoader - Load io xxception"
            android.util.Log.w(r1, r3)     // Catch:{ all -> 0x00d7 }
            if (r2 == 0) goto L_0x00b9
            r2.close()     // Catch:{ IOException -> 0x0049 }
        L_0x00b9:
            if (r8 == 0) goto L_0x00be
            r8.close()     // Catch:{ IOException -> 0x0049 }
        L_0x00be:
            return r0
        L_0x00bf:
            r1 = move-exception
            r8 = r0
            r2 = r8
        L_0x00c2:
            r1.printStackTrace()     // Catch:{ all -> 0x00d7 }
            java.lang.String r1 = "FXNativeImporter : "
            java.lang.String r3 = "BoneLoader - File not found"
            android.util.Log.w(r1, r3)     // Catch:{ all -> 0x00d7 }
            if (r2 == 0) goto L_0x00d1
            r2.close()     // Catch:{ IOException -> 0x0049 }
        L_0x00d1:
            if (r8 == 0) goto L_0x00d6
            r8.close()     // Catch:{ IOException -> 0x0049 }
        L_0x00d6:
            return r0
        L_0x00d7:
            r1 = move-exception
        L_0x00d8:
            if (r2 == 0) goto L_0x00dd
            r2.close()     // Catch:{ IOException -> 0x0049 }
        L_0x00dd:
            if (r8 == 0) goto L_0x00e2
            r8.close()     // Catch:{ IOException -> 0x0049 }
        L_0x00e2:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: net.fxgear.b.l.a(java.lang.String):int[]");
    }

    /* JADX WARNING: Removed duplicated region for block: B:42:0x008e A[SYNTHETIC, Splitter:B:42:0x008e] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0093 A[Catch:{ IOException -> 0x0051 }] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00a6 A[SYNTHETIC, Splitter:B:52:0x00a6] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00ab A[Catch:{ IOException -> 0x0051 }] */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00be A[SYNTHETIC, Splitter:B:62:0x00be] */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x00c3 A[Catch:{ IOException -> 0x0051 }] */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x00d6 A[SYNTHETIC, Splitter:B:72:0x00d6] */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x00db A[Catch:{ IOException -> 0x0051 }] */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x00e2 A[Catch:{ IOException -> 0x0051 }] */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x00e7 A[Catch:{ IOException -> 0x0051 }] */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:39:0x0082=Splitter:B:39:0x0082, B:59:0x00b2=Splitter:B:59:0x00b2, B:49:0x009a=Splitter:B:49:0x009a, B:69:0x00ca=Splitter:B:69:0x00ca} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.ArrayList<java.lang.String> b(java.lang.String r8) {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            java.io.File r2 = new java.io.File     // Catch:{ FileNotFoundException -> 0x00c7, IOException -> 0x00af, OutOfMemoryError -> 0x0097, Exception -> 0x007f, all -> 0x007b }
            r2.<init>(r8)     // Catch:{ FileNotFoundException -> 0x00c7, IOException -> 0x00af, OutOfMemoryError -> 0x0097, Exception -> 0x007f, all -> 0x007b }
            java.io.FileInputStream r8 = new java.io.FileInputStream     // Catch:{ FileNotFoundException -> 0x00c7, IOException -> 0x00af, OutOfMemoryError -> 0x0097, Exception -> 0x007f, all -> 0x007b }
            r8.<init>(r2)     // Catch:{ FileNotFoundException -> 0x00c7, IOException -> 0x00af, OutOfMemoryError -> 0x0097, Exception -> 0x007f, all -> 0x007b }
            java.nio.channels.FileChannel r3 = r8.getChannel()     // Catch:{ FileNotFoundException -> 0x0078, IOException -> 0x0075, OutOfMemoryError -> 0x0072, Exception -> 0x006f, all -> 0x006b }
            long r4 = r2.length()     // Catch:{ FileNotFoundException -> 0x0068, IOException -> 0x0066, OutOfMemoryError -> 0x0064, Exception -> 0x0062 }
            int r2 = (int) r4     // Catch:{ FileNotFoundException -> 0x0068, IOException -> 0x0066, OutOfMemoryError -> 0x0064, Exception -> 0x0062 }
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.allocate(r2)     // Catch:{ FileNotFoundException -> 0x0068, IOException -> 0x0066, OutOfMemoryError -> 0x0064, Exception -> 0x0062 }
            java.nio.ByteOrder r4 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ FileNotFoundException -> 0x0068, IOException -> 0x0066, OutOfMemoryError -> 0x0064, Exception -> 0x0062 }
            r2.order(r4)     // Catch:{ FileNotFoundException -> 0x0068, IOException -> 0x0066, OutOfMemoryError -> 0x0064, Exception -> 0x0062 }
            r3.read(r2)     // Catch:{ FileNotFoundException -> 0x0068, IOException -> 0x0066, OutOfMemoryError -> 0x0064, Exception -> 0x0062 }
            r2.rewind()     // Catch:{ FileNotFoundException -> 0x0068, IOException -> 0x0066, OutOfMemoryError -> 0x0064, Exception -> 0x0062 }
            int r4 = r2.getInt()     // Catch:{ FileNotFoundException -> 0x0068, IOException -> 0x0066, OutOfMemoryError -> 0x0064, Exception -> 0x0062 }
            r5 = 0
        L_0x002d:
            if (r5 >= r4) goto L_0x004b
            int r6 = r2.getInt()     // Catch:{ FileNotFoundException -> 0x0068, IOException -> 0x0066, OutOfMemoryError -> 0x0064, Exception -> 0x0062 }
            byte[] r6 = new byte[r6]     // Catch:{ FileNotFoundException -> 0x0068, IOException -> 0x0066, OutOfMemoryError -> 0x0064, Exception -> 0x0062 }
            r2.get(r6)     // Catch:{ FileNotFoundException -> 0x0068, IOException -> 0x0066, OutOfMemoryError -> 0x0064, Exception -> 0x0062 }
            java.lang.String r7 = new java.lang.String     // Catch:{ FileNotFoundException -> 0x0068, IOException -> 0x0066, OutOfMemoryError -> 0x0064, Exception -> 0x0062 }
            r7.<init>(r6)     // Catch:{ FileNotFoundException -> 0x0068, IOException -> 0x0066, OutOfMemoryError -> 0x0064, Exception -> 0x0062 }
            java.lang.String r6 = "zHairAni"
            boolean r6 = r7.contains(r6)     // Catch:{ FileNotFoundException -> 0x0068, IOException -> 0x0066, OutOfMemoryError -> 0x0064, Exception -> 0x0062 }
            if (r6 == 0) goto L_0x0048
            r0.add(r7)     // Catch:{ FileNotFoundException -> 0x0068, IOException -> 0x0066, OutOfMemoryError -> 0x0064, Exception -> 0x0062 }
        L_0x0048:
            int r5 = r5 + 1
            goto L_0x002d
        L_0x004b:
            if (r3 == 0) goto L_0x0053
            r3.close()     // Catch:{ IOException -> 0x0051 }
            goto L_0x0053
        L_0x0051:
            r8 = move-exception
            goto L_0x0057
        L_0x0053:
            r8.close()     // Catch:{ IOException -> 0x0051 }
            return r0
        L_0x0057:
            r8.printStackTrace()
            java.lang.String r8 = "FXNativeImporter : "
            java.lang.String r0 = "BoneLoader - Load io xxception"
            android.util.Log.w(r8, r0)
            return r1
        L_0x0062:
            r0 = move-exception
            goto L_0x0082
        L_0x0064:
            r0 = move-exception
            goto L_0x009a
        L_0x0066:
            r0 = move-exception
            goto L_0x00b2
        L_0x0068:
            r0 = move-exception
            goto L_0x00ca
        L_0x006b:
            r0 = move-exception
            r3 = r1
            goto L_0x00e0
        L_0x006f:
            r0 = move-exception
            r3 = r1
            goto L_0x0082
        L_0x0072:
            r0 = move-exception
            r3 = r1
            goto L_0x009a
        L_0x0075:
            r0 = move-exception
            r3 = r1
            goto L_0x00b2
        L_0x0078:
            r0 = move-exception
            r3 = r1
            goto L_0x00ca
        L_0x007b:
            r0 = move-exception
            r8 = r1
            r3 = r8
            goto L_0x00e0
        L_0x007f:
            r0 = move-exception
            r8 = r1
            r3 = r8
        L_0x0082:
            r0.printStackTrace()     // Catch:{ all -> 0x00df }
            java.lang.String r0 = "FXNativeImporter : "
            java.lang.String r2 = "BoneLoader - Error unknow"
            android.util.Log.w(r0, r2)     // Catch:{ all -> 0x00df }
            if (r3 == 0) goto L_0x0091
            r3.close()     // Catch:{ IOException -> 0x0051 }
        L_0x0091:
            if (r8 == 0) goto L_0x0096
            r8.close()     // Catch:{ IOException -> 0x0051 }
        L_0x0096:
            return r1
        L_0x0097:
            r0 = move-exception
            r8 = r1
            r3 = r8
        L_0x009a:
            r0.printStackTrace()     // Catch:{ all -> 0x00df }
            java.lang.String r0 = "FXNativeImporter : "
            java.lang.String r2 = "BoneLoader - Out of memory"
            android.util.Log.w(r0, r2)     // Catch:{ all -> 0x00df }
            if (r3 == 0) goto L_0x00a9
            r3.close()     // Catch:{ IOException -> 0x0051 }
        L_0x00a9:
            if (r8 == 0) goto L_0x00ae
            r8.close()     // Catch:{ IOException -> 0x0051 }
        L_0x00ae:
            return r1
        L_0x00af:
            r0 = move-exception
            r8 = r1
            r3 = r8
        L_0x00b2:
            r0.printStackTrace()     // Catch:{ all -> 0x00df }
            java.lang.String r0 = "FXNativeImporter : "
            java.lang.String r2 = "BoneLoader - Load io xxception"
            android.util.Log.w(r0, r2)     // Catch:{ all -> 0x00df }
            if (r3 == 0) goto L_0x00c1
            r3.close()     // Catch:{ IOException -> 0x0051 }
        L_0x00c1:
            if (r8 == 0) goto L_0x00c6
            r8.close()     // Catch:{ IOException -> 0x0051 }
        L_0x00c6:
            return r1
        L_0x00c7:
            r0 = move-exception
            r8 = r1
            r3 = r8
        L_0x00ca:
            r0.printStackTrace()     // Catch:{ all -> 0x00df }
            java.lang.String r0 = "FXNativeImporter : "
            java.lang.String r2 = "BoneLoader - File not found"
            android.util.Log.w(r0, r2)     // Catch:{ all -> 0x00df }
            if (r3 == 0) goto L_0x00d9
            r3.close()     // Catch:{ IOException -> 0x0051 }
        L_0x00d9:
            if (r8 == 0) goto L_0x00de
            r8.close()     // Catch:{ IOException -> 0x0051 }
        L_0x00de:
            return r1
        L_0x00df:
            r0 = move-exception
        L_0x00e0:
            if (r3 == 0) goto L_0x00e5
            r3.close()     // Catch:{ IOException -> 0x0051 }
        L_0x00e5:
            if (r8 == 0) goto L_0x00ea
            r8.close()     // Catch:{ IOException -> 0x0051 }
        L_0x00ea:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: net.fxgear.b.l.b(java.lang.String):java.util.ArrayList");
    }

    public static p a(String str, String str2, int i, int[] iArr) {
        p pVar = new p();
        ArrayList arrayList = new ArrayList();
        i iVar = new i();
        for (int i2 = 0; i2 < iArr.length; i2++) {
            arrayList.add(iVar);
        }
        a((ArrayList<i>) arrayList, str, iArr);
        b(arrayList, str2, iArr);
        pVar.b((ArrayList<i>) arrayList);
        pVar.c(i);
        return pVar;
    }

    public static p a(String str, String str2, int i, ArrayList<String> arrayList) {
        p pVar = new p();
        ArrayList arrayList2 = new ArrayList();
        i iVar = new i();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            arrayList2.add(iVar);
        }
        a((ArrayList<i>) arrayList2, str, str2, arrayList);
        pVar.b((ArrayList<i>) arrayList2);
        pVar.c(i);
        return pVar;
    }

    public static d a(String str, int i, p pVar, boolean z) {
        d dVar = new d();
        a(dVar, str, i, pVar, z);
        return dVar;
    }

    public static k a(ArrayList<i> arrayList, String str, p pVar, int[] iArr, float[] fArr, short[] sArr, float[] fArr2, Bitmap bitmap, h.d dVar) {
        k kVar = new k();
        a(kVar, arrayList, str, pVar, iArr, fArr, sArr, fArr2, bitmap, dVar);
        return kVar;
    }

    public static f c(String str) {
        f fVar = new f();
        a(fVar, str);
        return fVar;
    }

    public static f a(String str, int[] iArr) {
        f fVar = new f();
        if (iArr == null) {
            Log.e("FXNativeImporter : ", "Converting Table is required when loading bone blend targets. convertingTable : " + iArr);
        }
        a(fVar, str, iArr);
        return fVar;
    }

    public static Bitmap a(Bitmap bitmap) {
        Bitmap.Config config;
        if (bitmap == null || (config = bitmap.getConfig()) == Bitmap.Config.RGB_565 || config == Bitmap.Config.ARGB_4444 || config == Bitmap.Config.ARGB_8888 || config == Bitmap.Config.ALPHA_8) {
            return bitmap;
        }
        Log.i("FXNativeImporter : ", "[c] CheckBitmapNConvert convert " + config);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        new Canvas(createBitmap).drawBitmap(bitmap, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, GlobalDefine.DEFAULT_AUTO_FILTER_VALUE, new Paint());
        bitmap.recycle();
        return createBitmap;
    }

    public static Bitmap a(String str, int i) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        options.inSampleSize = a(options, i);
        options.inJustDecodeBounds = false;
        options.inScaled = true;
        options.inPreferQualityOverSpeed = true;
        return a(BitmapFactory.decodeFile(str, options));
    }

    private static int a(BitmapFactory.Options options, int i) {
        int max = Math.max(options.outWidth, options.outHeight);
        int i2 = 1;
        if (max > i) {
            while (i < max / i2) {
                i2 *= 2;
            }
        }
        Log.i("FXNativeImporter : ", "calculateInSampleSize : " + i2);
        return i2;
    }

    public static a b(String str, int i) {
        GLES20.glGenTextures(1, new int[1], 0);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferQualityOverSpeed = true;
        options.inScaled = true;
        options.inSampleSize = 1;
        a e = e(str);
        e.g = BitmapFactory.decodeByteArray(e.d, 0, e.d.length, options);
        int max = Math.max(e.g.getWidth(), e.g.getHeight());
        if (max > i) {
            int i2 = 2;
            while (i < max / i2) {
                i2 *= 2;
            }
            e.g.recycle();
            e.g = null;
            options.inScaled = true;
            options.inSampleSize = i2;
            Log.i("FXNativeImporter : ", "SamplingRate is modified to : " + i2);
            e.g = BitmapFactory.decodeByteArray(e.d, 0, e.d.length, options);
        }
        if (e.e != null) {
            e.h = BitmapFactory.decodeByteArray(e.e, 0, e.e.length, options);
            if (!(e.g.getWidth() == e.h.getWidth() && e.g.getHeight() == e.h.getHeight())) {
                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(e.h, e.g.getWidth(), e.g.getHeight(), false);
                e.h.recycle();
                e.h = null;
                e.h = createScaledBitmap;
            }
        }
        return e;
    }

    public static int a(Bitmap bitmap, int i) {
        int max = Math.max(bitmap.getWidth(), bitmap.getHeight());
        if (max > i) {
            int i2 = 2;
            while (i < max / i2) {
                i2 *= 2;
            }
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, bitmap.getWidth() / i2, bitmap.getHeight() / i2, false);
            bitmap.recycle();
            bitmap = createScaledBitmap;
        }
        Bitmap a2 = a(bitmap);
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glBindTexture(3553, iArr[0]);
        GLES20.glTexParameteri(3553, 10241, 9728);
        GLES20.glTexParameteri(3553, 10240, 9728);
        GLUtils.texImage2D(3553, 0, a2, 0);
        GLES20.glBindTexture(3553, 0);
        Log.i("FXNativeImporter : ", "Texture is generated : " + iArr[0]);
        return iArr[0];
    }

    public static int a() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glBindTexture(36197, iArr[0]);
        GLES20.glTexParameterf(36197, 10241, 9729.0f);
        GLES20.glTexParameterf(36197, 10240, 9729.0f);
        if (iArr[0] >= 0) {
            return iArr[0];
        }
        Log.e("FXNativeImporter : ", "Generating video texture is failed");
        return -1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:112:? A[Catch:{ IOException -> 0x014c }, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0186 A[SYNTHETIC, Splitter:B:59:0x0186] */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x018b A[Catch:{ IOException -> 0x014c }] */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x019d A[SYNTHETIC, Splitter:B:68:0x019d] */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x01a2 A[Catch:{ IOException -> 0x014c }] */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x01b4 A[SYNTHETIC, Splitter:B:77:0x01b4] */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x01b9 A[Catch:{ IOException -> 0x014c }] */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x01cb A[SYNTHETIC, Splitter:B:86:0x01cb] */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x01d0 A[Catch:{ IOException -> 0x014c }] */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x01d8 A[Catch:{ IOException -> 0x014c }] */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x01dd A[Catch:{ IOException -> 0x014c }] */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:65:0x0191=Splitter:B:65:0x0191, B:74:0x01a8=Splitter:B:74:0x01a8, B:56:0x017a=Splitter:B:56:0x017a, B:83:0x01bf=Splitter:B:83:0x01bf} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(java.util.ArrayList<net.fxgear.b.i> r11, java.lang.String r12, int[] r13) {
        /*
            r0 = 0
            java.io.File r1 = new java.io.File     // Catch:{ FileNotFoundException -> 0x01bd, IOException -> 0x01a6, OutOfMemoryError -> 0x018f, Exception -> 0x0178, all -> 0x0174 }
            r1.<init>(r12)     // Catch:{ FileNotFoundException -> 0x01bd, IOException -> 0x01a6, OutOfMemoryError -> 0x018f, Exception -> 0x0178, all -> 0x0174 }
            java.io.FileInputStream r12 = new java.io.FileInputStream     // Catch:{ FileNotFoundException -> 0x01bd, IOException -> 0x01a6, OutOfMemoryError -> 0x018f, Exception -> 0x0178, all -> 0x0174 }
            r12.<init>(r1)     // Catch:{ FileNotFoundException -> 0x01bd, IOException -> 0x01a6, OutOfMemoryError -> 0x018f, Exception -> 0x0178, all -> 0x0174 }
            java.nio.channels.FileChannel r2 = r12.getChannel()     // Catch:{ FileNotFoundException -> 0x0172, IOException -> 0x0170, OutOfMemoryError -> 0x016e, Exception -> 0x016c }
            long r0 = r1.length()     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            int r0 = (int) r0     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r0)     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            java.nio.ByteOrder r1 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            r0.order(r1)     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            r2.read(r0)     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            r0.rewind()     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            int r1 = r0.getInt()     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            r3 = 0
            r4 = 0
        L_0x0029:
            if (r4 >= r1) goto L_0x0049
            r5 = r13[r4]     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            net.fxgear.b.i r6 = new net.fxgear.b.i     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            r6.<init>()     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            int r7 = r0.getInt()     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            byte[] r7 = new byte[r7]     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            r0.get(r7)     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            java.lang.String r8 = new java.lang.String     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            r8.<init>(r7)     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            r6.a((java.lang.String) r8)     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            r11.set(r5, r6)     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            int r4 = r4 + 1
            goto L_0x0029
        L_0x0049:
            r4 = 0
        L_0x004a:
            if (r4 >= r1) goto L_0x008f
            r5 = r13[r4]     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            int r6 = r0.getInt()     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            byte[] r6 = new byte[r6]     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            r0.get(r6)     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            java.lang.String r7 = new java.lang.String     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            r7.<init>(r6)     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            int r6 = a((java.util.ArrayList<net.fxgear.b.i>) r11, (java.lang.String) r7)     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            java.lang.Object r7 = r11.get(r5)     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            net.fxgear.b.i r7 = (net.fxgear.b.i) r7     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            r7.a((int) r6)     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            r7 = -1
            if (r6 == r7) goto L_0x0076
            java.lang.Object r6 = r11.get(r6)     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            net.fxgear.b.i r6 = (net.fxgear.b.i) r6     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            r6.b((int) r5)     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            goto L_0x008c
        L_0x0076:
            java.lang.String r6 = "FXNativeImporter : "
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            r7.<init>()     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            java.lang.String r8 = "Find Root : "
            r7.append(r8)     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            r7.append(r5)     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            java.lang.String r5 = r7.toString()     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            android.util.Log.i(r6, r5)     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
        L_0x008c:
            int r4 = r4 + 1
            goto L_0x004a
        L_0x008f:
            r4 = 0
        L_0x0090:
            r5 = 2
            r6 = 3
            r7 = 1
            if (r4 >= r1) goto L_0x00c4
            r8 = r13[r4]     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            float[] r6 = new float[r6]     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            float r9 = r0.getFloat()     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            r6[r3] = r9     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            float r9 = r0.getFloat()     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            r6[r7] = r9     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            float r7 = r0.getFloat()     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            r6[r5] = r7     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            java.lang.Object r5 = r11.get(r8)     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            net.fxgear.b.i r5 = (net.fxgear.b.i) r5     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            r5.b((float[]) r6)     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            net.fxgear.b.q r5 = a((float[]) r6)     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            java.lang.Object r6 = r11.get(r8)     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            net.fxgear.b.i r6 = (net.fxgear.b.i) r6     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            r6.b((net.fxgear.b.q) r5)     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            int r4 = r4 + 1
            goto L_0x0090
        L_0x00c4:
            r4 = 0
        L_0x00c5:
            if (r4 >= r1) goto L_0x00e9
            r8 = r13[r4]     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            float[] r9 = new float[r6]     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            float r10 = r0.getFloat()     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            r9[r3] = r10     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            float r10 = r0.getFloat()     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            r9[r7] = r10     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            float r10 = r0.getFloat()     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            r9[r5] = r10     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            java.lang.Object r8 = r11.get(r8)     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            net.fxgear.b.i r8 = (net.fxgear.b.i) r8     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            r8.c((float[]) r9)     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            int r4 = r4 + 1
            goto L_0x00c5
        L_0x00e9:
            r4 = 0
        L_0x00ea:
            if (r4 >= r1) goto L_0x011b
            r8 = r13[r4]     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            float[] r9 = new float[r6]     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            float r10 = r0.getFloat()     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            r9[r3] = r10     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            float r10 = r0.getFloat()     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            r9[r7] = r10     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            float r10 = r0.getFloat()     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            r9[r5] = r10     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            java.lang.Object r10 = r11.get(r8)     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            net.fxgear.b.i r10 = (net.fxgear.b.i) r10     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            r10.a((float[]) r9)     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            net.fxgear.b.q r9 = a((float[]) r9)     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            java.lang.Object r8 = r11.get(r8)     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            net.fxgear.b.i r8 = (net.fxgear.b.i) r8     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            r8.a((net.fxgear.b.q) r9)     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            int r4 = r4 + 1
            goto L_0x00ea
        L_0x011b:
            r4 = 0
        L_0x011c:
            if (r4 >= r1) goto L_0x0146
            r8 = r13[r4]     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            float[] r9 = new float[r6]     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            float r10 = r0.getFloat()     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            r9[r3] = r10     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            float r10 = r0.getFloat()     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            r9[r7] = r10     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            float r10 = r0.getFloat()     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            r9[r5] = r10     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            java.lang.Object r8 = r11.get(r8)     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            net.fxgear.b.i r8 = (net.fxgear.b.i) r8     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            java.lang.Object r9 = r9.clone()     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            float[] r9 = (float[]) r9     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            r8.d((float[]) r9)     // Catch:{ FileNotFoundException -> 0x0169, IOException -> 0x0166, OutOfMemoryError -> 0x0163, Exception -> 0x0160, all -> 0x015d }
            int r4 = r4 + 1
            goto L_0x011c
        L_0x0146:
            if (r2 == 0) goto L_0x014e
            r2.close()     // Catch:{ IOException -> 0x014c }
            goto L_0x014e
        L_0x014c:
            r11 = move-exception
            goto L_0x0152
        L_0x014e:
            r12.close()     // Catch:{ IOException -> 0x014c }
            return
        L_0x0152:
            r11.printStackTrace()
            java.lang.String r11 = "FXNativeImporter : "
            java.lang.String r12 = "BoneLoader - Load io xxception"
            android.util.Log.w(r11, r12)
            return
        L_0x015d:
            r11 = move-exception
            goto L_0x01d6
        L_0x0160:
            r11 = move-exception
            r0 = r2
            goto L_0x017a
        L_0x0163:
            r11 = move-exception
            r0 = r2
            goto L_0x0191
        L_0x0166:
            r11 = move-exception
            r0 = r2
            goto L_0x01a8
        L_0x0169:
            r11 = move-exception
            r0 = r2
            goto L_0x01bf
        L_0x016c:
            r11 = move-exception
            goto L_0x017a
        L_0x016e:
            r11 = move-exception
            goto L_0x0191
        L_0x0170:
            r11 = move-exception
            goto L_0x01a8
        L_0x0172:
            r11 = move-exception
            goto L_0x01bf
        L_0x0174:
            r11 = move-exception
            r12 = r0
            r2 = r12
            goto L_0x01d6
        L_0x0178:
            r11 = move-exception
            r12 = r0
        L_0x017a:
            r11.printStackTrace()     // Catch:{ all -> 0x01d4 }
            java.lang.String r11 = "FXNativeImporter : "
            java.lang.String r13 = "BoneLoader - Error unknow"
            android.util.Log.w(r11, r13)     // Catch:{ all -> 0x01d4 }
            if (r0 == 0) goto L_0x0189
            r0.close()     // Catch:{ IOException -> 0x014c }
        L_0x0189:
            if (r12 == 0) goto L_0x018e
            r12.close()     // Catch:{ IOException -> 0x014c }
        L_0x018e:
            return
        L_0x018f:
            r11 = move-exception
            r12 = r0
        L_0x0191:
            r11.printStackTrace()     // Catch:{ all -> 0x01d4 }
            java.lang.String r11 = "FXNativeImporter : "
            java.lang.String r13 = "BoneLoader - Out of memory"
            android.util.Log.w(r11, r13)     // Catch:{ all -> 0x01d4 }
            if (r0 == 0) goto L_0x01a0
            r0.close()     // Catch:{ IOException -> 0x014c }
        L_0x01a0:
            if (r12 == 0) goto L_0x01a5
            r12.close()     // Catch:{ IOException -> 0x014c }
        L_0x01a5:
            return
        L_0x01a6:
            r11 = move-exception
            r12 = r0
        L_0x01a8:
            r11.printStackTrace()     // Catch:{ all -> 0x01d4 }
            java.lang.String r11 = "FXNativeImporter : "
            java.lang.String r13 = "BoneLoader - Load io xxception"
            android.util.Log.w(r11, r13)     // Catch:{ all -> 0x01d4 }
            if (r0 == 0) goto L_0x01b7
            r0.close()     // Catch:{ IOException -> 0x014c }
        L_0x01b7:
            if (r12 == 0) goto L_0x01bc
            r12.close()     // Catch:{ IOException -> 0x014c }
        L_0x01bc:
            return
        L_0x01bd:
            r11 = move-exception
            r12 = r0
        L_0x01bf:
            r11.printStackTrace()     // Catch:{ all -> 0x01d4 }
            java.lang.String r11 = "FXNativeImporter : "
            java.lang.String r13 = "BoneLoader - File not found"
            android.util.Log.w(r11, r13)     // Catch:{ all -> 0x01d4 }
            if (r0 == 0) goto L_0x01ce
            r0.close()     // Catch:{ IOException -> 0x014c }
        L_0x01ce:
            if (r12 == 0) goto L_0x01d3
            r12.close()     // Catch:{ IOException -> 0x014c }
        L_0x01d3:
            return
        L_0x01d4:
            r11 = move-exception
            r2 = r0
        L_0x01d6:
            if (r2 == 0) goto L_0x01db
            r2.close()     // Catch:{ IOException -> 0x014c }
        L_0x01db:
            if (r12 == 0) goto L_0x01e0
            r12.close()     // Catch:{ IOException -> 0x014c }
        L_0x01e0:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: net.fxgear.b.l.a(java.util.ArrayList, java.lang.String, int[]):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v25, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v38, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v39, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v40, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v41, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v43, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v53, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v54, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v55, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v56, resolved type: java.io.FileInputStream} */
    /* JADX WARNING: type inference failed for: r24v0, types: [java.io.FileInputStream] */
    /* JADX WARNING: type inference failed for: r24v3, types: [java.io.FileInputStream] */
    /* JADX WARNING: type inference failed for: r24v4 */
    /* JADX WARNING: type inference failed for: r24v5, types: [java.io.FileInputStream] */
    /* JADX WARNING: type inference failed for: r24v6 */
    /* JADX WARNING: type inference failed for: r24v7, types: [java.io.FileInputStream] */
    /* JADX WARNING: type inference failed for: r24v8 */
    /* JADX WARNING: type inference failed for: r24v9, types: [java.io.FileInputStream] */
    /* JADX WARNING: type inference failed for: r24v10 */
    /* JADX WARNING: type inference failed for: r24v11 */
    /* JADX WARNING: type inference failed for: r24v20 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:174:0x041c A[SYNTHETIC, Splitter:B:174:0x041c] */
    /* JADX WARNING: Removed duplicated region for block: B:177:0x0421 A[Catch:{ IOException -> 0x0373 }] */
    /* JADX WARNING: Removed duplicated region for block: B:179:0x0426 A[Catch:{ IOException -> 0x0373 }] */
    /* JADX WARNING: Removed duplicated region for block: B:181:0x042b A[Catch:{ IOException -> 0x0373 }] */
    /* JADX WARNING: Removed duplicated region for block: B:188:0x0441 A[SYNTHETIC, Splitter:B:188:0x0441] */
    /* JADX WARNING: Removed duplicated region for block: B:191:0x0446 A[Catch:{ IOException -> 0x0373 }] */
    /* JADX WARNING: Removed duplicated region for block: B:193:0x044b A[Catch:{ IOException -> 0x0373 }] */
    /* JADX WARNING: Removed duplicated region for block: B:195:0x0450 A[Catch:{ IOException -> 0x0373 }] */
    /* JADX WARNING: Removed duplicated region for block: B:202:0x0466 A[SYNTHETIC, Splitter:B:202:0x0466] */
    /* JADX WARNING: Removed duplicated region for block: B:205:0x046b A[Catch:{ IOException -> 0x0373 }] */
    /* JADX WARNING: Removed duplicated region for block: B:207:0x0470 A[Catch:{ IOException -> 0x0373 }] */
    /* JADX WARNING: Removed duplicated region for block: B:209:0x0475 A[Catch:{ IOException -> 0x0373 }] */
    /* JADX WARNING: Removed duplicated region for block: B:216:0x048b A[SYNTHETIC, Splitter:B:216:0x048b] */
    /* JADX WARNING: Removed duplicated region for block: B:219:0x0490 A[Catch:{ IOException -> 0x0373 }] */
    /* JADX WARNING: Removed duplicated region for block: B:221:0x0495 A[Catch:{ IOException -> 0x0373 }] */
    /* JADX WARNING: Removed duplicated region for block: B:223:0x049a A[Catch:{ IOException -> 0x0373 }] */
    /* JADX WARNING: Removed duplicated region for block: B:228:0x04a4 A[Catch:{ IOException -> 0x0373 }] */
    /* JADX WARNING: Removed duplicated region for block: B:230:0x04a9 A[Catch:{ IOException -> 0x0373 }] */
    /* JADX WARNING: Removed duplicated region for block: B:232:0x04ae A[Catch:{ IOException -> 0x0373 }] */
    /* JADX WARNING: Removed duplicated region for block: B:234:0x04b3 A[Catch:{ IOException -> 0x0373 }] */
    /* JADX WARNING: Removed duplicated region for block: B:267:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:269:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:271:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:273:? A[Catch:{ IOException -> 0x0373 }, RETURN, SYNTHETIC] */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:171:0x0410=Splitter:B:171:0x0410, B:185:0x0435=Splitter:B:185:0x0435, B:199:0x045a=Splitter:B:199:0x045a, B:213:0x047f=Splitter:B:213:0x047f} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(java.util.ArrayList<net.fxgear.b.i> r30, java.lang.String r31, java.lang.String r32, java.util.ArrayList<java.lang.String> r33) {
        /*
            r1 = r30
            r2 = 0
            java.io.File r3 = new java.io.File     // Catch:{ FileNotFoundException -> 0x0479, IOException -> 0x0454, OutOfMemoryError -> 0x042f, Exception -> 0x040a, all -> 0x0402 }
            r4 = r31
            r3.<init>(r4)     // Catch:{ FileNotFoundException -> 0x0479, IOException -> 0x0454, OutOfMemoryError -> 0x042f, Exception -> 0x040a, all -> 0x0402 }
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch:{ FileNotFoundException -> 0x0479, IOException -> 0x0454, OutOfMemoryError -> 0x042f, Exception -> 0x040a, all -> 0x0402 }
            r4.<init>(r3)     // Catch:{ FileNotFoundException -> 0x0479, IOException -> 0x0454, OutOfMemoryError -> 0x042f, Exception -> 0x040a, all -> 0x0402 }
            java.nio.channels.FileChannel r5 = r4.getChannel()     // Catch:{ FileNotFoundException -> 0x03fd, IOException -> 0x03f8, OutOfMemoryError -> 0x03f4, Exception -> 0x03f0, all -> 0x03ec }
            long r6 = r3.length()     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            int r3 = (int) r6     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            java.nio.ByteBuffer r3 = java.nio.ByteBuffer.allocate(r3)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            java.nio.ByteOrder r6 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            r3.order(r6)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            r5.read(r3)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            r3.rewind()     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            int r6 = r3.getInt()     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            r7.<init>()     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            r8 = 0
            r9 = 0
            r10 = 0
        L_0x0033:
            if (r9 >= r6) goto L_0x005e
            int r11 = r3.getInt()     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            byte[] r11 = new byte[r11]     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            r3.get(r11)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            java.lang.String r12 = new java.lang.String     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            r12.<init>(r11)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            r7.add(r12)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            java.lang.String r11 = "zHairAni"
            boolean r11 = r12.contains(r11)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            if (r11 == 0) goto L_0x005b
            net.fxgear.b.i r11 = new net.fxgear.b.i     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            r11.<init>()     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            r11.a((java.lang.String) r12)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            r1.set(r10, r11)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            int r10 = r10 + 1
        L_0x005b:
            int r9 = r9 + 1
            goto L_0x0033
        L_0x005e:
            r9 = 0
        L_0x005f:
            if (r9 >= r6) goto L_0x00ba
            int r10 = r3.getInt()     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            byte[] r10 = new byte[r10]     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            r3.get(r10)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            java.lang.String r11 = new java.lang.String     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            r11.<init>(r10)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            java.lang.Object r10 = r7.get(r9)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            java.lang.String r12 = "zHairAni"
            boolean r10 = r10.contains(r12)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            if (r10 == 0) goto L_0x00b7
            java.lang.Object r10 = r7.get(r9)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            int r10 = a((java.util.ArrayList<net.fxgear.b.i>) r1, (java.lang.String) r10)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            int r11 = a((java.util.ArrayList<net.fxgear.b.i>) r1, (java.lang.String) r11)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            java.lang.Object r12 = r1.get(r10)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            net.fxgear.b.i r12 = (net.fxgear.b.i) r12     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            r12.a((int) r11)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            r12 = -1
            if (r11 == r12) goto L_0x00a1
            java.lang.Object r11 = r1.get(r11)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            net.fxgear.b.i r11 = (net.fxgear.b.i) r11     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            r11.b((int) r10)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            goto L_0x00b7
        L_0x00a1:
            java.lang.String r11 = "FXNativeImporter : "
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            r12.<init>()     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            java.lang.String r13 = "Find Root : "
            r12.append(r13)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            r12.append(r10)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            java.lang.String r10 = r12.toString()     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            android.util.Log.i(r11, r10)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
        L_0x00b7:
            int r9 = r9 + 1
            goto L_0x005f
        L_0x00ba:
            r9 = 0
        L_0x00bb:
            r10 = 2
            r11 = 3
            r12 = 1
            if (r9 >= r6) goto L_0x0105
            float[] r11 = new float[r11]     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            float r13 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            r11[r8] = r13     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            float r13 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            r11[r12] = r13     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            float r12 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            r11[r10] = r12     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            java.lang.Object r10 = r7.get(r9)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            java.lang.String r12 = "zHairAni"
            boolean r10 = r10.contains(r12)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            if (r10 == 0) goto L_0x0102
            java.lang.Object r10 = r7.get(r9)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            int r10 = a((java.util.ArrayList<net.fxgear.b.i>) r1, (java.lang.String) r10)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            java.lang.Object r12 = r1.get(r10)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            net.fxgear.b.i r12 = (net.fxgear.b.i) r12     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            r12.b((float[]) r11)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            net.fxgear.b.q r11 = a((float[]) r11)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            java.lang.Object r10 = r1.get(r10)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            net.fxgear.b.i r10 = (net.fxgear.b.i) r10     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            r10.b((net.fxgear.b.q) r11)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
        L_0x0102:
            int r9 = r9 + 1
            goto L_0x00bb
        L_0x0105:
            r9 = 0
        L_0x0106:
            if (r9 >= r6) goto L_0x0140
            float[] r13 = new float[r11]     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            float r14 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            r13[r8] = r14     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            float r14 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            r13[r12] = r14     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            float r14 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            r13[r10] = r14     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            java.lang.Object r14 = r7.get(r9)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            java.lang.String r14 = (java.lang.String) r14     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            java.lang.String r15 = "zHairAni"
            boolean r14 = r14.contains(r15)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            if (r14 == 0) goto L_0x013d
            java.lang.Object r14 = r7.get(r9)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            java.lang.String r14 = (java.lang.String) r14     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            int r14 = a((java.util.ArrayList<net.fxgear.b.i>) r1, (java.lang.String) r14)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            java.lang.Object r14 = r1.get(r14)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            net.fxgear.b.i r14 = (net.fxgear.b.i) r14     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            r14.c((float[]) r13)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
        L_0x013d:
            int r9 = r9 + 1
            goto L_0x0106
        L_0x0140:
            r9 = 0
        L_0x0141:
            if (r9 >= r6) goto L_0x0188
            float[] r13 = new float[r11]     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            float r14 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            r13[r8] = r14     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            float r14 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            r13[r12] = r14     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            float r14 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            r13[r10] = r14     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            java.lang.Object r14 = r7.get(r9)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            java.lang.String r14 = (java.lang.String) r14     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            java.lang.String r15 = "zHairAni"
            boolean r14 = r14.contains(r15)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            if (r14 == 0) goto L_0x0185
            java.lang.Object r14 = r7.get(r9)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            java.lang.String r14 = (java.lang.String) r14     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            int r14 = a((java.util.ArrayList<net.fxgear.b.i>) r1, (java.lang.String) r14)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            java.lang.Object r15 = r1.get(r14)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            net.fxgear.b.i r15 = (net.fxgear.b.i) r15     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            r15.a((float[]) r13)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            net.fxgear.b.q r13 = a((float[]) r13)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            java.lang.Object r14 = r1.get(r14)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            net.fxgear.b.i r14 = (net.fxgear.b.i) r14     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            r14.a((net.fxgear.b.q) r13)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
        L_0x0185:
            int r9 = r9 + 1
            goto L_0x0141
        L_0x0188:
            r9 = 0
        L_0x0189:
            if (r9 >= r6) goto L_0x01c9
            float[] r13 = new float[r11]     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            float r14 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            r13[r8] = r14     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            float r14 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            r13[r12] = r14     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            float r14 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            r13[r10] = r14     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            java.lang.Object r14 = r7.get(r9)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            java.lang.String r14 = (java.lang.String) r14     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            java.lang.String r15 = "zHairAni"
            boolean r14 = r14.contains(r15)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            if (r14 == 0) goto L_0x01c6
            java.lang.Object r14 = r7.get(r9)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            java.lang.String r14 = (java.lang.String) r14     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            int r14 = a((java.util.ArrayList<net.fxgear.b.i>) r1, (java.lang.String) r14)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            java.lang.Object r14 = r1.get(r14)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            net.fxgear.b.i r14 = (net.fxgear.b.i) r14     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            java.lang.Object r13 = r13.clone()     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            float[] r13 = (float[]) r13     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            r14.d((float[]) r13)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
        L_0x01c6:
            int r9 = r9 + 1
            goto L_0x0189
        L_0x01c9:
            java.io.File r3 = new java.io.File     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            r6 = r32
            r3.<init>(r6)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            java.io.FileInputStream r6 = new java.io.FileInputStream     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            r6.<init>(r3)     // Catch:{ FileNotFoundException -> 0x03e4, IOException -> 0x03dc, OutOfMemoryError -> 0x03d4, Exception -> 0x03cc, all -> 0x03c6 }
            java.nio.channels.FileChannel r9 = r6.getChannel()     // Catch:{ FileNotFoundException -> 0x03c0, IOException -> 0x03ba, OutOfMemoryError -> 0x03b4, Exception -> 0x03ae, all -> 0x03a8 }
            long r2 = r3.length()     // Catch:{ FileNotFoundException -> 0x03a2, IOException -> 0x039d, OutOfMemoryError -> 0x0398, Exception -> 0x0393, all -> 0x038d }
            int r2 = (int) r2     // Catch:{ FileNotFoundException -> 0x03a2, IOException -> 0x039d, OutOfMemoryError -> 0x0398, Exception -> 0x0393, all -> 0x038d }
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.allocate(r2)     // Catch:{ FileNotFoundException -> 0x03a2, IOException -> 0x039d, OutOfMemoryError -> 0x0398, Exception -> 0x0393, all -> 0x038d }
            java.nio.ByteOrder r3 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ FileNotFoundException -> 0x03a2, IOException -> 0x039d, OutOfMemoryError -> 0x0398, Exception -> 0x0393, all -> 0x038d }
            r2.order(r3)     // Catch:{ FileNotFoundException -> 0x03a2, IOException -> 0x039d, OutOfMemoryError -> 0x0398, Exception -> 0x0393, all -> 0x038d }
            r9.read(r2)     // Catch:{ FileNotFoundException -> 0x03a2, IOException -> 0x039d, OutOfMemoryError -> 0x0398, Exception -> 0x0393, all -> 0x038d }
            r2.rewind()     // Catch:{ FileNotFoundException -> 0x03a2, IOException -> 0x039d, OutOfMemoryError -> 0x0398, Exception -> 0x0393, all -> 0x038d }
            int r3 = r2.getInt()     // Catch:{ FileNotFoundException -> 0x03a2, IOException -> 0x039d, OutOfMemoryError -> 0x0398, Exception -> 0x0393, all -> 0x038d }
            int r13 = r2.getInt()     // Catch:{ FileNotFoundException -> 0x03a2, IOException -> 0x039d, OutOfMemoryError -> 0x0398, Exception -> 0x0393, all -> 0x038d }
            float[] r14 = new float[r13]     // Catch:{ FileNotFoundException -> 0x03a2, IOException -> 0x039d, OutOfMemoryError -> 0x0398, Exception -> 0x0393, all -> 0x038d }
            int r15 = r13 * r3
            int r15 = r15 * 3
            float[] r10 = new float[r15]     // Catch:{ FileNotFoundException -> 0x03a2, IOException -> 0x039d, OutOfMemoryError -> 0x0398, Exception -> 0x0393, all -> 0x038d }
            float[] r12 = new float[r15]     // Catch:{ FileNotFoundException -> 0x03a2, IOException -> 0x039d, OutOfMemoryError -> 0x0398, Exception -> 0x0393, all -> 0x038d }
            float[] r15 = new float[r15]     // Catch:{ FileNotFoundException -> 0x03a2, IOException -> 0x039d, OutOfMemoryError -> 0x0398, Exception -> 0x0393, all -> 0x038d }
        L_0x0201:
            if (r8 >= r13) goto L_0x022e
            float r19 = r2.getFloat()     // Catch:{ FileNotFoundException -> 0x0227, IOException -> 0x0220, OutOfMemoryError -> 0x0219, Exception -> 0x0212, all -> 0x020c }
            r14[r8] = r19     // Catch:{ FileNotFoundException -> 0x0227, IOException -> 0x0220, OutOfMemoryError -> 0x0219, Exception -> 0x0212, all -> 0x020c }
            int r8 = r8 + 1
            goto L_0x0201
        L_0x020c:
            r0 = move-exception
            r1 = r0
            r24 = r6
            goto L_0x04a1
        L_0x0212:
            r0 = move-exception
            r1 = r0
            r2 = r5
            r24 = r6
            goto L_0x0410
        L_0x0219:
            r0 = move-exception
            r1 = r0
            r2 = r5
            r24 = r6
            goto L_0x0435
        L_0x0220:
            r0 = move-exception
            r1 = r0
            r2 = r5
            r24 = r6
            goto L_0x045a
        L_0x0227:
            r0 = move-exception
            r1 = r0
            r2 = r5
            r24 = r6
            goto L_0x047f
        L_0x022e:
            r8 = 0
        L_0x022f:
            if (r8 >= r13) goto L_0x025b
            int r19 = r8 * r3
            int r19 = r19 * 3
            r11 = 0
        L_0x0236:
            if (r11 >= r3) goto L_0x0257
            int r21 = r11 * 3
            int r21 = r19 + r21
            int r22 = r21 + 0
            float r23 = r2.getFloat()     // Catch:{ FileNotFoundException -> 0x0227, IOException -> 0x0220, OutOfMemoryError -> 0x0219, Exception -> 0x0212, all -> 0x020c }
            r15[r22] = r23     // Catch:{ FileNotFoundException -> 0x0227, IOException -> 0x0220, OutOfMemoryError -> 0x0219, Exception -> 0x0212, all -> 0x020c }
            int r22 = r21 + 1
            float r23 = r2.getFloat()     // Catch:{ FileNotFoundException -> 0x0227, IOException -> 0x0220, OutOfMemoryError -> 0x0219, Exception -> 0x0212, all -> 0x020c }
            r15[r22] = r23     // Catch:{ FileNotFoundException -> 0x0227, IOException -> 0x0220, OutOfMemoryError -> 0x0219, Exception -> 0x0212, all -> 0x020c }
            int r21 = r21 + 2
            float r22 = r2.getFloat()     // Catch:{ FileNotFoundException -> 0x0227, IOException -> 0x0220, OutOfMemoryError -> 0x0219, Exception -> 0x0212, all -> 0x020c }
            r15[r21] = r22     // Catch:{ FileNotFoundException -> 0x0227, IOException -> 0x0220, OutOfMemoryError -> 0x0219, Exception -> 0x0212, all -> 0x020c }
            int r11 = r11 + 1
            goto L_0x0236
        L_0x0257:
            int r8 = r8 + 1
            r11 = 3
            goto L_0x022f
        L_0x025b:
            r8 = 0
        L_0x025c:
            if (r8 >= r13) goto L_0x029c
            int r11 = r8 * r3
            r19 = 3
            int r11 = r11 * 3
            r24 = r6
            r6 = 0
        L_0x0267:
            if (r6 >= r3) goto L_0x0297
            int r19 = r6 * 3
            int r19 = r11 + r19
            int r21 = r19 + 0
            float r22 = r2.getFloat()     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            r10[r21] = r22     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            int r21 = r19 + 1
            float r22 = r2.getFloat()     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            r10[r21] = r22     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            int r19 = r19 + 2
            float r21 = r2.getFloat()     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            r10[r19] = r21     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            int r6 = r6 + 1
            goto L_0x0267
        L_0x0288:
            r0 = move-exception
            goto L_0x0390
        L_0x028b:
            r0 = move-exception
            goto L_0x0396
        L_0x028e:
            r0 = move-exception
            goto L_0x039b
        L_0x0291:
            r0 = move-exception
            goto L_0x03a0
        L_0x0294:
            r0 = move-exception
            goto L_0x03a5
        L_0x0297:
            int r8 = r8 + 1
            r6 = r24
            goto L_0x025c
        L_0x029c:
            r24 = r6
            r6 = 0
        L_0x029f:
            if (r6 >= r13) goto L_0x02cb
            int r8 = r6 * r3
            r11 = 3
            int r8 = r8 * 3
            r11 = 0
        L_0x02a7:
            if (r11 >= r3) goto L_0x02c8
            int r19 = r11 * 3
            int r19 = r8 + r19
            int r21 = r19 + 0
            float r22 = r2.getFloat()     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            r12[r21] = r22     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            int r21 = r19 + 1
            float r22 = r2.getFloat()     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            r12[r21] = r22     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            int r19 = r19 + 2
            float r21 = r2.getFloat()     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            r12[r19] = r21     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            int r11 = r11 + 1
            goto L_0x02a7
        L_0x02c8:
            int r6 = r6 + 1
            goto L_0x029f
        L_0x02cb:
            r6 = 3
            float[] r2 = new float[r6]     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            float[] r8 = new float[r6]     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            float[] r11 = new float[r6]     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            r6 = 0
        L_0x02d3:
            if (r6 >= r13) goto L_0x036d
            int r19 = r6 * r3
            r20 = 3
            int r19 = r19 * 3
            r26 = r13
            r13 = 0
        L_0x02de:
            if (r13 >= r3) goto L_0x035b
            int r21 = r13 * 3
            int r21 = r19 + r21
            int r22 = r21 + 0
            r23 = r15[r22]     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            r18 = 0
            r2[r18] = r23     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            int r23 = r21 + 1
            r25 = r15[r23]     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            r17 = 1
            r2[r17] = r25     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            int r21 = r21 + 2
            r25 = r15[r21]     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            r16 = 2
            r2[r16] = r25     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            r25 = r10[r22]     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            r18 = 0
            r8[r18] = r25     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            r25 = r10[r23]     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            r17 = 1
            r8[r17] = r25     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            r25 = r10[r21]     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            r16 = 2
            r8[r16] = r25     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            r22 = r12[r22]     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            r18 = 0
            r11[r18] = r22     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            r22 = r12[r23]     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            r17 = 1
            r11[r17] = r22     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            r21 = r12[r21]     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            r16 = 2
            r11[r16] = r21     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            r27 = r3
            net.fxgear.b.q r3 = a((float[]) r2)     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            r28 = r2
            net.fxgear.b.j r2 = new net.fxgear.b.j     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            r29 = r10
            r10 = r14[r6]     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            r2.<init>(r6, r10, r3, r8)     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            java.lang.Object r3 = r7.get(r13)     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            java.lang.String r10 = "zHairAni"
            boolean r3 = r3.contains(r10)     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            if (r3 == 0) goto L_0x0352
            java.lang.Object r3 = r7.get(r13)     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            int r3 = a((java.util.ArrayList<net.fxgear.b.i>) r1, (java.lang.String) r3)     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            java.lang.Object r3 = r1.get(r3)     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            net.fxgear.b.i r3 = (net.fxgear.b.i) r3     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
            r3.a((net.fxgear.b.j) r2)     // Catch:{ FileNotFoundException -> 0x0294, IOException -> 0x0291, OutOfMemoryError -> 0x028e, Exception -> 0x028b, all -> 0x0288 }
        L_0x0352:
            int r13 = r13 + 1
            r3 = r27
            r2 = r28
            r10 = r29
            goto L_0x02de
        L_0x035b:
            r28 = r2
            r27 = r3
            r29 = r10
            r16 = 2
            r17 = 1
            r18 = 0
            int r6 = r6 + 1
            r13 = r26
            goto L_0x02d3
        L_0x036d:
            if (r5 == 0) goto L_0x0376
            r5.close()     // Catch:{ IOException -> 0x0373 }
            goto L_0x0376
        L_0x0373:
            r0 = move-exception
            r1 = r0
            goto L_0x0382
        L_0x0376:
            r4.close()     // Catch:{ IOException -> 0x0373 }
            if (r9 == 0) goto L_0x037e
            r9.close()     // Catch:{ IOException -> 0x0373 }
        L_0x037e:
            r24.close()     // Catch:{ IOException -> 0x0373 }
            return
        L_0x0382:
            r1.printStackTrace()
            java.lang.String r1 = "FXNativeImporter : "
            java.lang.String r2 = "BoneLoader - Load io xxception"
            android.util.Log.w(r1, r2)
            return
        L_0x038d:
            r0 = move-exception
            r24 = r6
        L_0x0390:
            r1 = r0
            goto L_0x04a1
        L_0x0393:
            r0 = move-exception
            r24 = r6
        L_0x0396:
            r1 = r0
            goto L_0x03d1
        L_0x0398:
            r0 = move-exception
            r24 = r6
        L_0x039b:
            r1 = r0
            goto L_0x03d9
        L_0x039d:
            r0 = move-exception
            r24 = r6
        L_0x03a0:
            r1 = r0
            goto L_0x03e1
        L_0x03a2:
            r0 = move-exception
            r24 = r6
        L_0x03a5:
            r1 = r0
            goto L_0x03e9
        L_0x03a8:
            r0 = move-exception
            r24 = r6
            r1 = r0
            goto L_0x04a2
        L_0x03ae:
            r0 = move-exception
            r24 = r6
            r1 = r0
            r9 = r2
            goto L_0x03d1
        L_0x03b4:
            r0 = move-exception
            r24 = r6
            r1 = r0
            r9 = r2
            goto L_0x03d9
        L_0x03ba:
            r0 = move-exception
            r24 = r6
            r1 = r0
            r9 = r2
            goto L_0x03e1
        L_0x03c0:
            r0 = move-exception
            r24 = r6
            r1 = r0
            r9 = r2
            goto L_0x03e9
        L_0x03c6:
            r0 = move-exception
            r1 = r0
            r24 = r2
            goto L_0x04a2
        L_0x03cc:
            r0 = move-exception
            r1 = r0
            r9 = r2
            r24 = r9
        L_0x03d1:
            r2 = r5
            goto L_0x0410
        L_0x03d4:
            r0 = move-exception
            r1 = r0
            r9 = r2
            r24 = r9
        L_0x03d9:
            r2 = r5
            goto L_0x0435
        L_0x03dc:
            r0 = move-exception
            r1 = r0
            r9 = r2
            r24 = r9
        L_0x03e1:
            r2 = r5
            goto L_0x045a
        L_0x03e4:
            r0 = move-exception
            r1 = r0
            r9 = r2
            r24 = r9
        L_0x03e9:
            r2 = r5
            goto L_0x047f
        L_0x03ec:
            r0 = move-exception
            r1 = r0
            r5 = r2
            goto L_0x0406
        L_0x03f0:
            r0 = move-exception
            r1 = r0
            r9 = r2
            goto L_0x040e
        L_0x03f4:
            r0 = move-exception
            r1 = r0
            r9 = r2
            goto L_0x0433
        L_0x03f8:
            r0 = move-exception
            r1 = r0
            r9 = r2
            goto L_0x0458
        L_0x03fd:
            r0 = move-exception
            r1 = r0
            r9 = r2
            goto L_0x047d
        L_0x0402:
            r0 = move-exception
            r1 = r0
            r4 = r2
            r5 = r4
        L_0x0406:
            r24 = r5
            goto L_0x04a2
        L_0x040a:
            r0 = move-exception
            r1 = r0
            r4 = r2
            r9 = r4
        L_0x040e:
            r24 = r9
        L_0x0410:
            r1.printStackTrace()     // Catch:{ all -> 0x049e }
            java.lang.String r1 = "FXNativeImporter : "
            java.lang.String r3 = "BoneLoader - Error unknow"
            android.util.Log.w(r1, r3)     // Catch:{ all -> 0x049e }
            if (r2 == 0) goto L_0x041f
            r2.close()     // Catch:{ IOException -> 0x0373 }
        L_0x041f:
            if (r4 == 0) goto L_0x0424
            r4.close()     // Catch:{ IOException -> 0x0373 }
        L_0x0424:
            if (r9 == 0) goto L_0x0429
            r9.close()     // Catch:{ IOException -> 0x0373 }
        L_0x0429:
            if (r24 == 0) goto L_0x042e
            r24.close()     // Catch:{ IOException -> 0x0373 }
        L_0x042e:
            return
        L_0x042f:
            r0 = move-exception
            r1 = r0
            r4 = r2
            r9 = r4
        L_0x0433:
            r24 = r9
        L_0x0435:
            r1.printStackTrace()     // Catch:{ all -> 0x049e }
            java.lang.String r1 = "FXNativeImporter : "
            java.lang.String r3 = "BoneLoader - Out of memory"
            android.util.Log.w(r1, r3)     // Catch:{ all -> 0x049e }
            if (r2 == 0) goto L_0x0444
            r2.close()     // Catch:{ IOException -> 0x0373 }
        L_0x0444:
            if (r4 == 0) goto L_0x0449
            r4.close()     // Catch:{ IOException -> 0x0373 }
        L_0x0449:
            if (r9 == 0) goto L_0x044e
            r9.close()     // Catch:{ IOException -> 0x0373 }
        L_0x044e:
            if (r24 == 0) goto L_0x0453
            r24.close()     // Catch:{ IOException -> 0x0373 }
        L_0x0453:
            return
        L_0x0454:
            r0 = move-exception
            r1 = r0
            r4 = r2
            r9 = r4
        L_0x0458:
            r24 = r9
        L_0x045a:
            r1.printStackTrace()     // Catch:{ all -> 0x049e }
            java.lang.String r1 = "FXNativeImporter : "
            java.lang.String r3 = "BoneLoader - Load io xxception"
            android.util.Log.w(r1, r3)     // Catch:{ all -> 0x049e }
            if (r2 == 0) goto L_0x0469
            r2.close()     // Catch:{ IOException -> 0x0373 }
        L_0x0469:
            if (r4 == 0) goto L_0x046e
            r4.close()     // Catch:{ IOException -> 0x0373 }
        L_0x046e:
            if (r9 == 0) goto L_0x0473
            r9.close()     // Catch:{ IOException -> 0x0373 }
        L_0x0473:
            if (r24 == 0) goto L_0x0478
            r24.close()     // Catch:{ IOException -> 0x0373 }
        L_0x0478:
            return
        L_0x0479:
            r0 = move-exception
            r1 = r0
            r4 = r2
            r9 = r4
        L_0x047d:
            r24 = r9
        L_0x047f:
            r1.printStackTrace()     // Catch:{ all -> 0x049e }
            java.lang.String r1 = "FXNativeImporter : "
            java.lang.String r3 = "BoneLoader - File not found"
            android.util.Log.w(r1, r3)     // Catch:{ all -> 0x049e }
            if (r2 == 0) goto L_0x048e
            r2.close()     // Catch:{ IOException -> 0x0373 }
        L_0x048e:
            if (r4 == 0) goto L_0x0493
            r4.close()     // Catch:{ IOException -> 0x0373 }
        L_0x0493:
            if (r9 == 0) goto L_0x0498
            r9.close()     // Catch:{ IOException -> 0x0373 }
        L_0x0498:
            if (r24 == 0) goto L_0x049d
            r24.close()     // Catch:{ IOException -> 0x0373 }
        L_0x049d:
            return
        L_0x049e:
            r0 = move-exception
            r1 = r0
            r5 = r2
        L_0x04a1:
            r2 = r9
        L_0x04a2:
            if (r5 == 0) goto L_0x04a7
            r5.close()     // Catch:{ IOException -> 0x0373 }
        L_0x04a7:
            if (r4 == 0) goto L_0x04ac
            r4.close()     // Catch:{ IOException -> 0x0373 }
        L_0x04ac:
            if (r2 == 0) goto L_0x04b1
            r2.close()     // Catch:{ IOException -> 0x0373 }
        L_0x04b1:
            if (r24 == 0) goto L_0x04b6
            r24.close()     // Catch:{ IOException -> 0x0373 }
        L_0x04b6:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: net.fxgear.b.l.a(java.util.ArrayList, java.lang.String, java.lang.String, java.util.ArrayList):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:56:0x016a A[SYNTHETIC, Splitter:B:56:0x016a] */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x016f A[Catch:{ IOException -> 0x0142 }] */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x017a A[SYNTHETIC, Splitter:B:65:0x017a] */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x017f A[Catch:{ IOException -> 0x0142 }] */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0187 A[Catch:{ IOException -> 0x0142 }] */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x018c A[Catch:{ IOException -> 0x0142 }] */
    /* JADX WARNING: Removed duplicated region for block: B:86:? A[Catch:{ IOException -> 0x0142 }, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:87:? A[Catch:{ IOException -> 0x0142 }, RETURN, SYNTHETIC] */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:53:0x0165=Splitter:B:53:0x0165, B:62:0x0175=Splitter:B:62:0x0175} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void b(java.util.ArrayList<net.fxgear.b.i> r25, java.lang.String r26, int[] r27) {
        /*
            r1 = 0
            java.io.File r0 = new java.io.File     // Catch:{ FileNotFoundException -> 0x0173, IOException -> 0x0163, all -> 0x015f }
            r2 = r26
            r0.<init>(r2)     // Catch:{ FileNotFoundException -> 0x0173, IOException -> 0x0163, all -> 0x015f }
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch:{ FileNotFoundException -> 0x0173, IOException -> 0x0163, all -> 0x015f }
            r2.<init>(r0)     // Catch:{ FileNotFoundException -> 0x0173, IOException -> 0x0163, all -> 0x015f }
            java.nio.channels.FileChannel r3 = r2.getChannel()     // Catch:{ FileNotFoundException -> 0x015d, IOException -> 0x015b }
            long r0 = r0.length()     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            int r0 = (int) r0     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r0)     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            java.nio.ByteOrder r1 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            r0.order(r1)     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            r3.read(r0)     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            r0.rewind()     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            int r1 = r0.getInt()     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            int r4 = r0.getInt()     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            float[] r5 = new float[r4]     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            int r6 = r4 * r1
            r7 = 3
            int r6 = r6 * 3
            float[] r8 = new float[r6]     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            float[] r9 = new float[r6]     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            float[] r6 = new float[r6]     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            r10 = 0
            r11 = 0
        L_0x003c:
            if (r11 >= r4) goto L_0x0047
            float r12 = r0.getFloat()     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            r5[r11] = r12     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            int r11 = r11 + 1
            goto L_0x003c
        L_0x0047:
            r11 = 0
        L_0x0048:
            if (r11 >= r4) goto L_0x0072
            int r12 = r11 * r1
            int r12 = r12 * 3
            r13 = 0
        L_0x004f:
            if (r13 >= r1) goto L_0x006f
            int r14 = r13 * 3
            int r14 = r14 + r12
            int r15 = r14 + 0
            float r16 = r0.getFloat()     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            r6[r15] = r16     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            int r15 = r14 + 1
            float r16 = r0.getFloat()     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            r6[r15] = r16     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            int r14 = r14 + 2
            float r15 = r0.getFloat()     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            r6[r14] = r15     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            int r13 = r13 + 1
            goto L_0x004f
        L_0x006f:
            int r11 = r11 + 1
            goto L_0x0048
        L_0x0072:
            r11 = 0
        L_0x0073:
            if (r11 >= r4) goto L_0x009d
            int r12 = r11 * r1
            int r12 = r12 * 3
            r13 = 0
        L_0x007a:
            if (r13 >= r1) goto L_0x009a
            int r14 = r13 * 3
            int r14 = r14 + r12
            int r15 = r14 + 0
            float r16 = r0.getFloat()     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            r8[r15] = r16     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            int r15 = r14 + 1
            float r16 = r0.getFloat()     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            r8[r15] = r16     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            int r14 = r14 + 2
            float r15 = r0.getFloat()     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            r8[r14] = r15     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            int r13 = r13 + 1
            goto L_0x007a
        L_0x009a:
            int r11 = r11 + 1
            goto L_0x0073
        L_0x009d:
            r11 = 0
        L_0x009e:
            if (r11 >= r4) goto L_0x00c8
            int r12 = r11 * r1
            int r12 = r12 * 3
            r13 = 0
        L_0x00a5:
            if (r13 >= r1) goto L_0x00c5
            int r14 = r13 * 3
            int r14 = r14 + r12
            int r15 = r14 + 0
            float r16 = r0.getFloat()     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            r9[r15] = r16     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            int r15 = r14 + 1
            float r16 = r0.getFloat()     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            r9[r15] = r16     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            int r14 = r14 + 2
            float r15 = r0.getFloat()     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            r9[r14] = r15     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            int r13 = r13 + 1
            goto L_0x00a5
        L_0x00c5:
            int r11 = r11 + 1
            goto L_0x009e
        L_0x00c8:
            float[] r0 = new float[r7]     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            float[] r11 = new float[r7]     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            float[] r12 = new float[r7]     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            r13 = 0
        L_0x00cf:
            if (r13 >= r4) goto L_0x013c
            int r14 = r13 * r1
            int r14 = r14 * 3
            r15 = 0
        L_0x00d6:
            if (r15 >= r1) goto L_0x012f
            r7 = r27[r15]     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            int r17 = r15 * 3
            int r17 = r14 + r17
            int r18 = r17 + 0
            r19 = r6[r18]     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            r0[r10] = r19     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            int r19 = r17 + 1
            r20 = r6[r19]     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            r21 = 1
            r0[r21] = r20     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            int r17 = r17 + 2
            r20 = r6[r17]     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            r22 = 2
            r0[r22] = r20     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            r20 = r8[r18]     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            r11[r10] = r20     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            r20 = r8[r19]     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            r11[r21] = r20     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            r20 = r8[r17]     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            r11[r22] = r20     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            r18 = r9[r18]     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            r12[r10] = r18     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            r18 = r9[r19]     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            r12[r21] = r18     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            r17 = r9[r17]     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            r12[r22] = r17     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            net.fxgear.b.q r10 = a((float[]) r0)     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            r23 = r0
            net.fxgear.b.j r0 = new net.fxgear.b.j     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            r24 = r1
            r1 = r5[r13]     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            r0.<init>(r13, r1, r10, r11)     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            r1 = r25
            java.lang.Object r7 = r1.get(r7)     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            net.fxgear.b.i r7 = (net.fxgear.b.i) r7     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            r7.a((net.fxgear.b.j) r0)     // Catch:{ FileNotFoundException -> 0x0158, IOException -> 0x0155, all -> 0x0153 }
            int r15 = r15 + 1
            r0 = r23
            r1 = r24
            r7 = 3
            r10 = 0
            goto L_0x00d6
        L_0x012f:
            r23 = r0
            r24 = r1
            r1 = r25
            int r13 = r13 + 1
            r1 = r24
            r7 = 3
            r10 = 0
            goto L_0x00cf
        L_0x013c:
            if (r3 == 0) goto L_0x0144
            r3.close()     // Catch:{ IOException -> 0x0142 }
            goto L_0x0144
        L_0x0142:
            r0 = move-exception
            goto L_0x0148
        L_0x0144:
            r2.close()     // Catch:{ IOException -> 0x0142 }
            goto L_0x0182
        L_0x0148:
            r0.printStackTrace()
            java.lang.String r0 = "FXNativeImporter : "
            java.lang.String r1 = "AnimationLoader - Load io xxception"
            android.util.Log.w(r0, r1)
            return
        L_0x0153:
            r0 = move-exception
            goto L_0x0185
        L_0x0155:
            r0 = move-exception
            r1 = r3
            goto L_0x0165
        L_0x0158:
            r0 = move-exception
            r1 = r3
            goto L_0x0175
        L_0x015b:
            r0 = move-exception
            goto L_0x0165
        L_0x015d:
            r0 = move-exception
            goto L_0x0175
        L_0x015f:
            r0 = move-exception
            r2 = r1
            r3 = r2
            goto L_0x0185
        L_0x0163:
            r0 = move-exception
            r2 = r1
        L_0x0165:
            r0.printStackTrace()     // Catch:{ all -> 0x0183 }
            if (r1 == 0) goto L_0x016d
            r1.close()     // Catch:{ IOException -> 0x0142 }
        L_0x016d:
            if (r2 == 0) goto L_0x0182
            r2.close()     // Catch:{ IOException -> 0x0142 }
            goto L_0x0182
        L_0x0173:
            r0 = move-exception
            r2 = r1
        L_0x0175:
            r0.printStackTrace()     // Catch:{ all -> 0x0183 }
            if (r1 == 0) goto L_0x017d
            r1.close()     // Catch:{ IOException -> 0x0142 }
        L_0x017d:
            if (r2 == 0) goto L_0x0182
            r2.close()     // Catch:{ IOException -> 0x0142 }
        L_0x0182:
            return
        L_0x0183:
            r0 = move-exception
            r3 = r1
        L_0x0185:
            if (r3 == 0) goto L_0x018a
            r3.close()     // Catch:{ IOException -> 0x0142 }
        L_0x018a:
            if (r2 == 0) goto L_0x018f
            r2.close()     // Catch:{ IOException -> 0x0142 }
        L_0x018f:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: net.fxgear.b.l.b(java.util.ArrayList, java.lang.String, int[]):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v18, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: float[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v57, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v37, resolved type: float[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x027a A[Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }] */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x027b A[Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }] */
    /* JADX WARNING: Removed duplicated region for block: B:185:0x0502 A[Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }] */
    /* JADX WARNING: Removed duplicated region for block: B:186:0x0503 A[Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }] */
    /* JADX WARNING: Removed duplicated region for block: B:192:0x05b2  */
    /* JADX WARNING: Removed duplicated region for block: B:194:0x05b7 A[SYNTHETIC, Splitter:B:194:0x05b7] */
    /* JADX WARNING: Removed duplicated region for block: B:232:0x05fd  */
    /* JADX WARNING: Removed duplicated region for block: B:234:0x0602 A[SYNTHETIC, Splitter:B:234:0x0602] */
    /* JADX WARNING: Removed duplicated region for block: B:237:0x0607 A[Catch:{ IOException -> 0x05bb }] */
    /* JADX WARNING: Removed duplicated region for block: B:243:0x0612  */
    /* JADX WARNING: Removed duplicated region for block: B:245:0x0617 A[SYNTHETIC, Splitter:B:245:0x0617] */
    /* JADX WARNING: Removed duplicated region for block: B:248:0x061c A[Catch:{ IOException -> 0x05bb }] */
    /* JADX WARNING: Removed duplicated region for block: B:250:0x0622  */
    /* JADX WARNING: Removed duplicated region for block: B:252:0x0627 A[SYNTHETIC, Splitter:B:252:0x0627] */
    /* JADX WARNING: Removed duplicated region for block: B:255:0x062c A[Catch:{ IOException -> 0x05bb }] */
    /* JADX WARNING: Removed duplicated region for block: B:282:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:283:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:229:0x05f8=Splitter:B:229:0x05f8, B:240:0x060d=Splitter:B:240:0x060d} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(net.fxgear.b.p r38, java.lang.String r39) {
        /*
            r1 = r38
            r2 = 0
            r3 = 0
            r4 = 0
            java.io.File r5 = new java.io.File     // Catch:{ FileNotFoundException -> 0x060b, IOException -> 0x05f6 }
            r6 = r39
            r5.<init>(r6)     // Catch:{ FileNotFoundException -> 0x060b, IOException -> 0x05f6 }
            r6 = 2
            byte[] r7 = new byte[r6]     // Catch:{ FileNotFoundException -> 0x060b, IOException -> 0x05f6 }
            java.io.FileInputStream r8 = new java.io.FileInputStream     // Catch:{ FileNotFoundException -> 0x060b, IOException -> 0x05f6 }
            r8.<init>(r5)     // Catch:{ FileNotFoundException -> 0x060b, IOException -> 0x05f6 }
            java.nio.channels.FileChannel r2 = r8.getChannel()     // Catch:{ FileNotFoundException -> 0x05ec, IOException -> 0x05e8, all -> 0x05e5 }
            long r9 = r5.length()     // Catch:{ FileNotFoundException -> 0x05e1, IOException -> 0x05dd, all -> 0x05da }
            int r3 = (int) r9     // Catch:{ FileNotFoundException -> 0x05e1, IOException -> 0x05dd, all -> 0x05da }
            java.nio.ByteBuffer r3 = java.nio.ByteBuffer.allocate(r3)     // Catch:{ FileNotFoundException -> 0x05e1, IOException -> 0x05dd, all -> 0x05da }
            java.nio.ByteOrder r4 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r3.order(r4)     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r2.read(r3)     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r3.rewind()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r4 = 1
            byte[] r5 = new byte[r4]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r3.get(r5)     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r3.get(r7)     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r5 = 0
            byte r9 = r7[r5]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r10 = 24
            r11 = 21
            r12 = 15
            r13 = 16
            r14 = 26
            r5 = 70
            r6 = 14
            r19 = 1120403456(0x42c80000, float:100.0)
            r20 = 0
            if (r9 != r5) goto L_0x032e
            byte r7 = r7[r4]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r9 = 88
            if (r7 == r9) goto L_0x0054
            goto L_0x032e
        L_0x0054:
            int r7 = r3.getInt()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            java.lang.String r9 = "FXNativeImporter : "
            java.lang.StringBuilder r15 = new java.lang.StringBuilder     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r15.<init>()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            java.lang.String r4 = "[c] Custom Animation version "
            r15.append(r4)     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r15.append(r7)     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            java.lang.String r4 = r15.toString()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            android.util.Log.i(r9, r4)     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r1.d((int) r7)     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r4 = r3.getInt()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            float[] r7 = new float[r4]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r9 = 0
        L_0x0078:
            if (r9 >= r4) goto L_0x0083
            float r15 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r7[r9] = r15     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r9 = r9 + 1
            goto L_0x0078
        L_0x0083:
            float[] r9 = r1.h     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            if (r9 == 0) goto L_0x0096
            float[] r4 = r1.h     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            java.lang.Object r4 = r4.clone()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            float[] r4 = (float[]) r4     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r1.f((float[]) r4)     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r1.g((float[]) r4)     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            goto L_0x00ed
        L_0x0096:
            float[] r9 = new float[r14]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            if (r4 != r13) goto L_0x00cf
            r4 = 0
        L_0x009b:
            if (r4 >= r6) goto L_0x00a4
            r15 = r7[r4]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r9[r4] = r15     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r4 = r4 + 1
            goto L_0x009b
        L_0x00a4:
            r4 = r7[r6]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r7 = r7[r12]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r9[r6] = r4     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r9[r12] = r20     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r9[r13] = r4     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r6 = 17
            r9[r6] = r20     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r6 = 18
            r9[r6] = r4     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r6 = 19
            r9[r6] = r20     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r6 = 20
            r9[r6] = r4     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r9[r11] = r20     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r4 = 22
            r9[r4] = r7     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r4 = 23
            r9[r4] = r20     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r9[r10] = r7     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r4 = 25
            r9[r4] = r20     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            goto L_0x00d6
        L_0x00cf:
            java.lang.Object r4 = r7.clone()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r9 = r4
            float[] r9 = (float[]) r9     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
        L_0x00d6:
            if (r9 == 0) goto L_0x00e7
            r4 = 4
            r6 = r9[r4]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r6 = (r6 > r20 ? 1 : (r6 == r20 ? 0 : -1))
            if (r6 <= 0) goto L_0x00e7
            r6 = r9[r4]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r7 = 1028443341(0x3d4ccccd, float:0.05)
            float r6 = r6 - r7
            r9[r4] = r6     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
        L_0x00e7:
            r1.f((float[]) r9)     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r1.g((float[]) r9)     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
        L_0x00ed:
            r4 = 25
            int r6 = r3.getInt()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r7 = 75
            if (r6 == r7) goto L_0x00fe
            java.lang.String r6 = "FXNativeImporter : "
            java.lang.String r9 = "[c] APOSE joint count didn't match"
            android.util.Log.e(r6, r9)     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
        L_0x00fe:
            float[] r6 = new float[r7]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r9 = 0
        L_0x0101:
            if (r9 >= r4) goto L_0x0120
            int r12 = r9 * 3
            int r13 = r12 + 0
            float r15 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r6[r13] = r15     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r13 = r12 + 1
            float r15 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r6[r13] = r15     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r12 = r12 + 2
            float r13 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r6[r12] = r13     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r9 = r9 + 1
            goto L_0x0101
        L_0x0120:
            int r6 = r3.getInt()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            float[] r9 = new float[r6]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r12 = 0
        L_0x0127:
            if (r12 >= r6) goto L_0x0132
            float r13 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r9[r12] = r13     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r12 = r12 + 1
            goto L_0x0127
        L_0x0132:
            r1.b((float[]) r9)     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r6 = r3.getInt()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            float[] r9 = new float[r6]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r12 = 0
        L_0x013c:
            if (r12 >= r6) goto L_0x0147
            float r13 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r9[r12] = r13     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r12 = r12 + 1
            goto L_0x013c
        L_0x0147:
            r1.c((float[]) r9)     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r6 = r3.getInt()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            float[] r9 = new float[r6]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r12 = 0
        L_0x0151:
            if (r12 >= r6) goto L_0x015c
            float r13 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r9[r12] = r13     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r12 = r12 + 1
            goto L_0x0151
        L_0x015c:
            r1.d((float[]) r9)     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r6 = r3.getInt()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            float[] r9 = new float[r6]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r12 = 0
        L_0x0166:
            if (r12 >= r6) goto L_0x0171
            float r13 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r9[r12] = r13     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r12 = r12 + 1
            goto L_0x0166
        L_0x0171:
            r1.e((float[]) r9)     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r6 = r3.getInt()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r9 = 0
        L_0x0179:
            if (r9 >= r6) goto L_0x05b0
            float r12 = (float) r9     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r13 = 1106247680(0x41f00000, float:30.0)
            float r12 = r12 / r13
            r3.getFloat()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r13 = r3.getInt()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            if (r13 == r7) goto L_0x018f
            java.lang.String r13 = "FXNativeImporter : "
            java.lang.String r15 = "[c] jointPosCount count didn't match"
            android.util.Log.e(r13, r15)     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
        L_0x018f:
            float[] r13 = new float[r7]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r15 = 0
        L_0x0192:
            if (r15 >= r4) goto L_0x01b1
            int r24 = r15 * 3
            int r25 = r24 + 0
            float r26 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r13[r25] = r26     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r25 = r24 + 1
            float r26 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r13[r25] = r26     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r24 = r24 + 2
            float r25 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r13[r24] = r25     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r15 = r15 + 1
            goto L_0x0192
        L_0x01b1:
            int r15 = r3.getInt()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r7 = 100
            if (r15 == r7) goto L_0x01c0
            java.lang.String r15 = "FXNativeImporter : "
            java.lang.String r14 = "[c] jointOrientCount count didn't match"
            android.util.Log.e(r15, r14)     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
        L_0x01c0:
            float[] r7 = new float[r7]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r14 = 0
        L_0x01c3:
            if (r14 >= r4) goto L_0x01ea
            int r15 = r14 * 4
            int r24 = r15 + 0
            float r25 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r7[r24] = r25     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r24 = r15 + 1
            float r25 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r7[r24] = r25     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r24 = r15 + 2
            float r25 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r7[r24] = r25     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r15 = r15 + 3
            float r24 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r7[r15] = r24     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r14 = r14 + 1
            goto L_0x01c3
        L_0x01ea:
            int r14 = r3.getInt()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            if (r14 == r4) goto L_0x01f7
            java.lang.String r15 = "FXNativeImporter : "
            java.lang.String r4 = "[c] trackingStateCount count didn't match"
            android.util.Log.e(r15, r4)     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
        L_0x01f7:
            int[] r4 = new int[r14]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r15 = 0
        L_0x01fa:
            if (r15 >= r14) goto L_0x0205
            int r24 = r3.getInt()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r4[r15] = r24     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r15 = r15 + 1
            goto L_0x01fa
        L_0x0205:
            r4 = 0
        L_0x0206:
            if (r4 >= r11) goto L_0x031c
            int r14 = a((int) r4)     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r15 = -1
            if (r14 != r15) goto L_0x0215
            r33 = r6
            r34 = r7
            goto L_0x030e
        L_0x0215:
            if (r14 == r5) goto L_0x0220
            r15 = 71
            if (r14 != r15) goto L_0x021c
            goto L_0x0220
        L_0x021c:
            r11 = 61
            r15 = 0
            goto L_0x0254
        L_0x0220:
            float r15 = r1.g     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r15 = (r15 > r20 ? 1 : (r15 == r20 ? 0 : -1))
            if (r15 != 0) goto L_0x0250
            r15 = 61
            r24 = r13[r15]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            float r24 = r24 * r19
            int r15 = r4 * 3
            r23 = 1
            int r15 = r15 + 1
            r25 = r13[r15]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            float r25 = r25 * r19
            r26 = 1056964608(0x3f000000, float:0.5)
            float r25 = r25 + r26
            int r24 = (r24 > r25 ? 1 : (r24 == r25 ? 0 : -1))
            if (r24 <= 0) goto L_0x0250
            r18 = 61
            r24 = r13[r18]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            float r24 = r24 * r19
            r15 = r13[r15]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            float r15 = r15 * r19
            float r24 = r24 - r15
            r15 = 1056964608(0x3f000000, float:0.5)
            float r15 = r24 - r15
            r1.g = r15     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
        L_0x0250:
            float r15 = r1.g     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r11 = 61
        L_0x0254:
            if (r14 == r11) goto L_0x0281
            r11 = 72
            if (r14 == r11) goto L_0x0281
            r11 = 89
            if (r14 == r11) goto L_0x0281
            r11 = 75
            if (r14 == r11) goto L_0x0281
            if (r14 == r5) goto L_0x0281
            if (r14 == 0) goto L_0x0281
            r11 = 2
            if (r14 == r11) goto L_0x0281
            r11 = 3
            if (r14 == r11) goto L_0x0281
            r11 = 71
            if (r14 == r11) goto L_0x0281
            if (r14 == r10) goto L_0x0281
            r11 = 26
            if (r14 == r11) goto L_0x0281
            r11 = 27
            if (r14 != r11) goto L_0x027b
            goto L_0x0281
        L_0x027b:
            float r11 = r1.f     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r24 = -1063256064(0xffffffffc0a00000, float:-5.0)
            r5 = 3
            goto L_0x0286
        L_0x0281:
            float r11 = r1.e     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r5 = 3
            r24 = 0
        L_0x0286:
            float[] r10 = new float[r5]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r5 = r4 * 3
            int r25 = r5 + 0
            r25 = r13[r25]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            float r25 = r25 * r19
            float r25 = r25 + r11
            r11 = 0
            r10[r11] = r25     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r11 = r5 + 1
            r11 = r13[r11]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            float r11 = r11 * r19
            float r11 = r11 + r15
            r15 = 1
            r10[r15] = r11     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r5 = r5 + 2
            r5 = r13[r5]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            float r5 = -r5
            float r5 = r5 * r19
            float r5 = r5 + r24
            r11 = 2
            r10[r11] = r5     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r5 = 4
            float[] r11 = new float[r5]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r5 = r4 * 4
            int r15 = r5 + 0
            r15 = r7[r15]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r16 = 0
            r11[r16] = r15     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r15 = r5 + 1
            r15 = r7[r15]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r23 = 1
            r11[r23] = r15     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r15 = r5 + 2
            r15 = r7[r15]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r17 = 2
            r11[r17] = r15     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r5 = r5 + 3
            r5 = r7[r5]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r15 = 3
            r11[r15] = r5     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            net.fxgear.b.q r5 = new net.fxgear.b.q     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r16 = 0
            r15 = r11[r16]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r33 = r6
            r22 = 1
            r6 = r11[r22]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r34 = r7
            r17 = 2
            r7 = r11[r17]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r22 = 3
            r11 = r11[r22]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r5.<init>(r15, r6, r7, r11)     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            net.fxgear.b.j r6 = new net.fxgear.b.j     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r27 = 0
            r30 = 0
            r31 = 0
            r32 = 1
            r24 = r6
            r25 = r9
            r26 = r12
            r28 = r5
            r29 = r10
            r24.<init>(r25, r26, r27, r28, r29, r30, r31, r32)     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            net.fxgear.b.i r5 = r1.e((int) r14)     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r5.a((net.fxgear.b.j) r6)     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            net.fxgear.b.i r5 = r1.e((int) r14)     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r6 = 1
            r5.b((boolean) r6)     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
        L_0x030e:
            int r4 = r4 + 1
            r6 = r33
            r7 = r34
            r5 = 70
            r10 = 24
            r11 = 21
            goto L_0x0206
        L_0x031c:
            r33 = r6
            int r9 = r9 + 1
            r4 = 25
            r5 = 70
            r7 = 75
            r10 = 24
            r11 = 21
            r14 = 26
            goto L_0x0179
        L_0x032e:
            java.lang.String r4 = "FXNativeImporter : "
            java.lang.String r5 = "[c] No head FX! old version"
            android.util.Log.e(r4, r5)     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r4 = 0
            r1.d((int) r4)     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r3.rewind()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r4 = r3.getInt()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            float[] r5 = new float[r4]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r7 = 0
        L_0x0343:
            if (r7 >= r4) goto L_0x034e
            float r9 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r5[r7] = r9     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r7 = r7 + 1
            goto L_0x0343
        L_0x034e:
            float[] r7 = r1.h     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            if (r7 == 0) goto L_0x0362
            float[] r4 = r1.h     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            java.lang.Object r4 = r4.clone()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            float[] r4 = (float[]) r4     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r1.f((float[]) r4)     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r1.g((float[]) r4)     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
        L_0x0360:
            r4 = 1
            goto L_0x03c0
        L_0x0362:
            r7 = 26
            float[] r9 = new float[r7]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            if (r4 != r13) goto L_0x03a1
            r4 = 0
        L_0x0369:
            if (r4 >= r6) goto L_0x0372
            r7 = r5[r4]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r9[r4] = r7     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r4 = r4 + 1
            goto L_0x0369
        L_0x0372:
            r4 = r5[r6]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r5 = r5[r12]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r9[r6] = r4     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r9[r12] = r20     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r9[r13] = r4     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r6 = 17
            r9[r6] = r20     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r6 = 18
            r9[r6] = r4     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r6 = 19
            r9[r6] = r20     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r6 = 20
            r9[r6] = r4     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r4 = 21
            r9[r4] = r20     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r4 = 22
            r9[r4] = r5     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r4 = 23
            r9[r4] = r20     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r4 = 24
            r9[r4] = r5     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r4 = 25
            r9[r4] = r20     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            goto L_0x03a8
        L_0x03a1:
            java.lang.Object r4 = r5.clone()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r9 = r4
            float[] r9 = (float[]) r9     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
        L_0x03a8:
            if (r9 == 0) goto L_0x03b9
            r4 = 4
            r5 = r9[r4]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r5 = (r5 > r20 ? 1 : (r5 == r20 ? 0 : -1))
            if (r5 <= 0) goto L_0x03b9
            r5 = r9[r4]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r6 = 1028443341(0x3d4ccccd, float:0.05)
            float r5 = r5 - r6
            r9[r4] = r5     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
        L_0x03b9:
            r1.f((float[]) r9)     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r1.g((float[]) r9)     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            goto L_0x0360
        L_0x03c0:
            byte[] r5 = new byte[r4]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r3.get(r5)     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r4 = 0
            byte r5 = r5[r4]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            byte[] r4 = new byte[r5]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r3.get(r4)     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            java.lang.String r5 = new java.lang.String     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r5.<init>(r4)     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            java.lang.String r4 = "APose"
            boolean r4 = r5.equals(r4)     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            if (r4 == 0) goto L_0x0402
            int r4 = r3.getInt()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r5 = r4 * 3
            float[] r5 = new float[r5]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r6 = 0
        L_0x03e3:
            if (r6 >= r4) goto L_0x0402
            int r7 = r6 * 3
            int r9 = r7 + 0
            float r10 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r5[r9] = r10     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r9 = r7 + 1
            float r10 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r5[r9] = r10     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r7 = r7 + 2
            float r9 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r5[r7] = r9     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r6 = r6 + 1
            goto L_0x03e3
        L_0x0402:
            r4 = 3
            float[] r5 = new float[r4]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            float r4 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r6 = 0
            r5[r6] = r4     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            float r4 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r6 = 1
            r5[r6] = r4     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            float r4 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r6 = 2
            r5[r6] = r4     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r1.a((float[]) r5)     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r4 = 3
            float[] r5 = new float[r4]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r4 = 0
        L_0x0421:
            int r6 = r3.remaining()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            if (r6 <= 0) goto L_0x05b0
            r3.getFloat()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            float r6 = (float) r4     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r7 = 1106247680(0x41f00000, float:30.0)
            float r6 = r6 / r7
            int r7 = r3.getInt()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r9 = r7 * 3
            float[] r9 = new float[r9]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r10 = r7 * 4
            float[] r10 = new float[r10]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int[] r11 = new int[r7]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r12 = 0
        L_0x043d:
            if (r12 >= r7) goto L_0x045c
            int r13 = r12 * 3
            int r14 = r13 + 0
            float r15 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r9[r14] = r15     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r14 = r13 + 1
            float r15 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r9[r14] = r15     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r13 = r13 + 2
            float r14 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r9[r13] = r14     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r12 = r12 + 1
            goto L_0x043d
        L_0x045c:
            if (r4 != 0) goto L_0x0479
            r12 = 60
            r12 = r9[r12]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            float r12 = r12 * r19
            r13 = 0
            r5[r13] = r12     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r12 = 61
            r13 = r9[r12]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            float r13 = r13 * r19
            r12 = 1
            r5[r12] = r13     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r12 = 62
            r12 = r9[r12]     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            float r12 = r12 * r19
            r13 = 2
            r5[r13] = r12     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
        L_0x0479:
            r12 = 0
        L_0x047a:
            if (r12 >= r7) goto L_0x04a1
            int r13 = r12 * 4
            int r14 = r13 + 0
            float r15 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r10[r14] = r15     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r14 = r13 + 1
            float r15 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r10[r14] = r15     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r14 = r13 + 2
            float r15 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r10[r14] = r15     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r13 = r13 + 3
            float r14 = r3.getFloat()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r10[r13] = r14     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r12 = r12 + 1
            goto L_0x047a
        L_0x04a1:
            r12 = 0
        L_0x04a2:
            if (r12 >= r7) goto L_0x04ad
            int r13 = r3.getInt()     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r11[r12] = r13     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            int r12 = r12 + 1
            goto L_0x04a2
        L_0x04ad:
            r7 = 0
        L_0x04ae:
            r12 = 21
            if (r7 >= r12) goto L_0x05a3
            int r13 = a((int) r7)     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            r14 = -1
            if (r13 != r14) goto L_0x04c8
            r35 = r5
            r36 = r9
            r37 = r10
            r9 = 1
            r16 = 0
            r17 = 2
            r18 = 3
            goto L_0x0599
        L_0x04c8:
            r14 = 70
            if (r13 == r14) goto L_0x04d5
            r14 = 71
            if (r13 != r14) goto L_0x04d1
            goto L_0x04d5
        L_0x04d1:
            r14 = 0
        L_0x04d2:
            r15 = 61
            goto L_0x04d8
        L_0x04d5:
            float r14 = r1.g     // Catch:{ FileNotFoundException -> 0x05d6, IOException -> 0x05d2, all -> 0x05ce }
            goto L_0x04d2
        L_0x04d8:
            if (r13 == r15) goto L_0x050b
            r12 = 72
            if (r13 == r12) goto L_0x050b
            r12 = 89
            if (r13 == r12) goto L_0x050b
            r12 = 75
            if (r13 == r12) goto L_0x050b
            r12 = 70
            if (r13 == r12) goto L_0x050b
            if (r13 == 0) goto L_0x050b
            r12 = 2
            if (r13 == r12) goto L_0x050b
            r12 = 3
            if (r13 == r12) goto L_0x050b
            r12 =
