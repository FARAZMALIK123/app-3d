package net.fxgear.customface;

import android.util.Log;
import java.io.FileInputStream;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: FaceImport */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static final String f722a = "b";

    /* renamed from: net.fxgear.customface.b$b  reason: collision with other inner class name */
    /* compiled from: FaceImport */
    public static class C0024b {

        /* renamed from: a  reason: collision with root package name */
        public float[] f725a;

        /* renamed from: b  reason: collision with root package name */
        public float[] f726b;
        public float[] c;
        public short[] d;
        public float[] e;
    }

    /* compiled from: FaceImport */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public float[] f723a;

        /* renamed from: b  reason: collision with root package name */
        public float[] f724b;

        public a(float[] fArr, float[] fArr2) {
            this.f723a = fArr;
            this.f724b = fArr2;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:67:0x01f7 A[SYNTHETIC, Splitter:B:67:0x01f7] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static net.fxgear.customface.b.C0024b a(java.lang.String r15) {
        /*
            java.lang.String r0 = f722a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "[c] ReadMeshByte()+ "
            r1.append(r2)
            r1.append(r15)
            java.lang.String r1 = r1.toString()
            android.util.Log.i(r0, r1)
            net.fxgear.customface.b$b r0 = new net.fxgear.customface.b$b
            r0.<init>()
            r1 = 0
            java.io.DataInputStream r2 = new java.io.DataInputStream     // Catch:{ Exception -> 0x01f0 }
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch:{ Exception -> 0x01f0 }
            r3.<init>(r15)     // Catch:{ Exception -> 0x01f0 }
            r2.<init>(r3)     // Catch:{ Exception -> 0x01f0 }
            r15 = 4
            byte[] r1 = new byte[r15]     // Catch:{ Exception -> 0x01ee }
            r2.read(r1)     // Catch:{ Exception -> 0x01ee }
            java.nio.ByteBuffer r3 = java.nio.ByteBuffer.wrap(r1)     // Catch:{ Exception -> 0x01ee }
            java.nio.ByteOrder r4 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ Exception -> 0x01ee }
            java.nio.ByteBuffer r3 = r3.order(r4)     // Catch:{ Exception -> 0x01ee }
            int r3 = r3.getInt()     // Catch:{ Exception -> 0x01ee }
            r4 = r3 & 1
            r5 = 0
            r6 = 1
            if (r4 == 0) goto L_0x0042
            r4 = 1
            goto L_0x0043
        L_0x0042:
            r4 = 0
        L_0x0043:
            r7 = r3 & 2
            if (r7 == 0) goto L_0x0049
            r7 = 1
            goto L_0x004a
        L_0x0049:
            r7 = 0
        L_0x004a:
            r8 = r3 & 4
            if (r8 == 0) goto L_0x0050
            r8 = 1
            goto L_0x0051
        L_0x0050:
            r8 = 0
        L_0x0051:
            r9 = r3 & 8
            if (r9 == 0) goto L_0x0057
            r9 = 1
            goto L_0x0058
        L_0x0057:
            r9 = 0
        L_0x0058:
            r10 = r3 & 16
            if (r10 == 0) goto L_0x005e
            r10 = 1
            goto L_0x005f
        L_0x005e:
            r10 = 0
        L_0x005f:
            r11 = r3 & 32
            if (r11 == 0) goto L_0x0065
            r11 = 1
            goto L_0x0066
        L_0x0065:
            r11 = 0
        L_0x0066:
            r3 = r3 & 64
            if (r3 == 0) goto L_0x006b
            goto L_0x006c
        L_0x006b:
            r6 = 0
        L_0x006c:
            if (r4 == 0) goto L_0x00a8
            r2.read(r1)     // Catch:{ Exception -> 0x01ee }
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.wrap(r1)     // Catch:{ Exception -> 0x01ee }
            java.nio.ByteOrder r3 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ Exception -> 0x01ee }
            java.nio.ByteBuffer r1 = r1.order(r3)     // Catch:{ Exception -> 0x01ee }
            int r1 = r1.getInt()     // Catch:{ Exception -> 0x01ee }
            int r3 = r1 * 12
            byte[] r3 = new byte[r3]     // Catch:{ Exception -> 0x01ee }
            r2.read(r3)     // Catch:{ Exception -> 0x01ee }
            java.nio.ByteBuffer r3 = java.nio.ByteBuffer.wrap(r3)     // Catch:{ Exception -> 0x01ee }
            java.nio.ByteOrder r4 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ Exception -> 0x01ee }
            java.nio.ByteBuffer r3 = r3.order(r4)     // Catch:{ Exception -> 0x01ee }
            int r4 = r1 * 3
            float[] r12 = new float[r4]     // Catch:{ Exception -> 0x01ee }
            r0.f725a = r12     // Catch:{ Exception -> 0x01ee }
            java.nio.FloatBuffer r3 = r3.asFloatBuffer()     // Catch:{ Exception -> 0x01ee }
            r12 = 0
        L_0x009b:
            if (r12 >= r4) goto L_0x00a9
            float[] r13 = r0.f725a     // Catch:{ Exception -> 0x01ee }
            float r14 = r3.get(r12)     // Catch:{ Exception -> 0x01ee }
            r13[r12] = r14     // Catch:{ Exception -> 0x01ee }
            int r12 = r12 + 1
            goto L_0x009b
        L_0x00a8:
            r1 = 0
        L_0x00a9:
            if (r7 == 0) goto L_0x00d4
            int r3 = r1 * 12
            byte[] r3 = new byte[r3]     // Catch:{ Exception -> 0x01ee }
            r2.read(r3)     // Catch:{ Exception -> 0x01ee }
            java.nio.ByteBuffer r3 = java.nio.ByteBuffer.wrap(r3)     // Catch:{ Exception -> 0x01ee }
            java.nio.ByteOrder r4 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ Exception -> 0x01ee }
            java.nio.ByteBuffer r3 = r3.order(r4)     // Catch:{ Exception -> 0x01ee }
            int r4 = r1 * 3
            float[] r7 = new float[r4]     // Catch:{ Exception -> 0x01ee }
            r0.f726b = r7     // Catch:{ Exception -> 0x01ee }
            java.nio.FloatBuffer r3 = r3.asFloatBuffer()     // Catch:{ Exception -> 0x01ee }
            r7 = 0
        L_0x00c7:
            if (r7 >= r4) goto L_0x00d4
            float[] r12 = r0.f726b     // Catch:{ Exception -> 0x01ee }
            float r13 = r3.get(r7)     // Catch:{ Exception -> 0x01ee }
            r12[r7] = r13     // Catch:{ Exception -> 0x01ee }
            int r7 = r7 + 1
            goto L_0x00c7
        L_0x00d4:
            if (r8 == 0) goto L_0x00ff
            int r3 = r1 * 8
            byte[] r3 = new byte[r3]     // Catch:{ Exception -> 0x01ee }
            r2.read(r3)     // Catch:{ Exception -> 0x01ee }
            java.nio.ByteBuffer r3 = java.nio.ByteBuffer.wrap(r3)     // Catch:{ Exception -> 0x01ee }
            java.nio.ByteOrder r4 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ Exception -> 0x01ee }
            java.nio.ByteBuffer r3 = r3.order(r4)     // Catch:{ Exception -> 0x01ee }
            int r1 = r1 * 2
            float[] r4 = new float[r1]     // Catch:{ Exception -> 0x01ee }
            r0.c = r4     // Catch:{ Exception -> 0x01ee }
            java.nio.FloatBuffer r3 = r3.asFloatBuffer()     // Catch:{ Exception -> 0x01ee }
            r4 = 0
        L_0x00f2:
            if (r4 >= r1) goto L_0x00ff
            float[] r7 = r0.c     // Catch:{ Exception -> 0x01ee }
            float r8 = r3.get(r4)     // Catch:{ Exception -> 0x01ee }
            r7[r4] = r8     // Catch:{ Exception -> 0x01ee }
            int r4 = r4 + 1
            goto L_0x00f2
        L_0x00ff:
            if (r9 == 0) goto L_0x013c
            byte[] r1 = new byte[r15]     // Catch:{ Exception -> 0x01ee }
            r2.read(r1)     // Catch:{ Exception -> 0x01ee }
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.wrap(r1)     // Catch:{ Exception -> 0x01ee }
            java.nio.ByteOrder r3 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ Exception -> 0x01ee }
            java.nio.ByteBuffer r1 = r1.order(r3)     // Catch:{ Exception -> 0x01ee }
            int r1 = r1.getInt()     // Catch:{ Exception -> 0x01ee }
            int r3 = r1 * 4
            byte[] r3 = new byte[r3]     // Catch:{ Exception -> 0x01ee }
            r2.read(r3)     // Catch:{ Exception -> 0x01ee }
            java.nio.ByteBuffer r3 = java.nio.ByteBuffer.wrap(r3)     // Catch:{ Exception -> 0x01ee }
            java.nio.ByteOrder r4 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ Exception -> 0x01ee }
            java.nio.ByteBuffer r3 = r3.order(r4)     // Catch:{ Exception -> 0x01ee }
            short[] r4 = new short[r1]     // Catch:{ Exception -> 0x01ee }
            r0.d = r4     // Catch:{ Exception -> 0x01ee }
            java.nio.IntBuffer r3 = r3.asIntBuffer()     // Catch:{ Exception -> 0x01ee }
            r4 = 0
        L_0x012e:
            if (r4 >= r1) goto L_0x013c
            short[] r7 = r0.d     // Catch:{ Exception -> 0x01ee }
            int r8 = r3.get(r4)     // Catch:{ Exception -> 0x01ee }
            short r8 = (short) r8     // Catch:{ Exception -> 0x01ee }
            r7[r4] = r8     // Catch:{ Exception -> 0x01ee }
            int r4 = r4 + 1
            goto L_0x012e
        L_0x013c:
            if (r10 == 0) goto L_0x0156
            byte[] r1 = new byte[r15]     // Catch:{ Exception -> 0x01ee }
            r2.read(r1)     // Catch:{ Exception -> 0x01ee }
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.wrap(r1)     // Catch:{ Exception -> 0x01ee }
            java.nio.ByteOrder r3 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ Exception -> 0x01ee }
            java.nio.ByteBuffer r1 = r1.order(r3)     // Catch:{ Exception -> 0x01ee }
            int r1 = r1.getInt()     // Catch:{ Exception -> 0x01ee }
            int r1 = r1 * 4
            r2.skipBytes(r1)     // Catch:{ Exception -> 0x01ee }
        L_0x0156:
            if (r11 == 0) goto L_0x01ad
            java.lang.String r1 = f722a     // Catch:{ Exception -> 0x01ee }
            java.lang.String r3 = "[c] useSkin skipped!"
            android.util.Log.e(r1, r3)     // Catch:{ Exception -> 0x01ee }
            byte[] r1 = new byte[r15]     // Catch:{ Exception -> 0x01ee }
            r2.read(r1)     // Catch:{ Exception -> 0x01ee }
            java.nio.ByteBuffer r3 = java.nio.ByteBuffer.wrap(r1)     // Catch:{ Exception -> 0x01ee }
            java.nio.ByteOrder r4 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ Exception -> 0x01ee }
            java.nio.ByteBuffer r3 = r3.order(r4)     // Catch:{ Exception -> 0x01ee }
            int r3 = r3.getInt()     // Catch:{ Exception -> 0x01ee }
            int r4 = r3 * 4
            r2.skipBytes(r4)     // Catch:{ Exception -> 0x01ee }
            r4 = 0
        L_0x0178:
            if (r4 >= r3) goto L_0x0191
            r2.read(r1)     // Catch:{ Exception -> 0x01ee }
            java.nio.ByteBuffer r7 = java.nio.ByteBuffer.wrap(r1)     // Catch:{ Exception -> 0x01ee }
            java.nio.ByteOrder r8 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ Exception -> 0x01ee }
            java.nio.ByteBuffer r7 = r7.order(r8)     // Catch:{ Exception -> 0x01ee }
            int r7 = r7.getInt()     // Catch:{ Exception -> 0x01ee }
            r2.skipBytes(r7)     // Catch:{ Exception -> 0x01ee }
            int r4 = r4 + 1
            goto L_0x0178
        L_0x0191:
            byte[] r1 = new byte[r15]     // Catch:{ Exception -> 0x01ee }
            r2.read(r1)     // Catch:{ Exception -> 0x01ee }
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.wrap(r1)     // Catch:{ Exception -> 0x01ee }
            java.nio.ByteOrder r3 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ Exception -> 0x01ee }
            java.nio.ByteBuffer r1 = r1.order(r3)     // Catch:{ Exception -> 0x01ee }
            int r1 = r1.getInt()     // Catch:{ Exception -> 0x01ee }
            int r1 = r1 * 4
            int r1 = r1 * 2
            int r1 = r1 * 4
            r2.skipBytes(r1)     // Catch:{ Exception -> 0x01ee }
        L_0x01ad:
            if (r6 == 0) goto L_0x01ea
            byte[] r15 = new byte[r15]     // Catch:{ Exception -> 0x01ee }
            r2.read(r15)     // Catch:{ Exception -> 0x01ee }
            java.nio.ByteBuffer r15 = java.nio.ByteBuffer.wrap(r15)     // Catch:{ Exception -> 0x01ee }
            java.nio.ByteOrder r1 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ Exception -> 0x01ee }
            java.nio.ByteBuffer r15 = r15.order(r1)     // Catch:{ Exception -> 0x01ee }
            int r15 = r15.getInt()     // Catch:{ Exception -> 0x01ee }
            int r1 = r15 * 3
            float[] r3 = new float[r1]     // Catch:{ Exception -> 0x01ee }
            r0.e = r3     // Catch:{ Exception -> 0x01ee }
            int r15 = r15 * 12
            byte[] r15 = new byte[r15]     // Catch:{ Exception -> 0x01ee }
            r2.read(r15)     // Catch:{ Exception -> 0x01ee }
            java.nio.ByteBuffer r15 = java.nio.ByteBuffer.wrap(r15)     // Catch:{ Exception -> 0x01ee }
            java.nio.ByteOrder r3 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ Exception -> 0x01ee }
            java.nio.ByteBuffer r15 = r15.order(r3)     // Catch:{ Exception -> 0x01ee }
            java.nio.FloatBuffer r15 = r15.asFloatBuffer()     // Catch:{ Exception -> 0x01ee }
        L_0x01dd:
            if (r5 >= r1) goto L_0x01ea
            float[] r3 = r0.e     // Catch:{ Exception -> 0x01ee }
            float r4 = r15.get(r5)     // Catch:{ Exception -> 0x01ee }
            r3[r5] = r4     // Catch:{ Exception -> 0x01ee }
            int r5 = r5 + 1
            goto L_0x01dd
        L_0x01ea:
            r2.close()     // Catch:{ Exception -> 0x01ee }
            goto L_0x01ff
        L_0x01ee:
            r15 = move-exception
            goto L_0x01f2
        L_0x01f0:
            r15 = move-exception
            r2 = r1
        L_0x01f2:
            r15.printStackTrace()
            if (r2 == 0) goto L_0x01ff
            r2.close()     // Catch:{ IOException -> 0x01fb }
            goto L_0x01ff
        L_0x01fb:
            r15 = move-exception
            r15.printStackTrace()
        L_0x01ff:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: net.fxgear.customface.b.a(java.lang.String):net.fxgear.customface.b$b");
    }

    /* JADX WARNING: Removed duplicated region for block: B:52:0x00d4 A[SYNTHETIC, Splitter:B:52:0x00d4] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int[] b(java.lang.String r10) {
        /*
            r0 = 0
            java.io.DataInputStream r1 = new java.io.DataInputStream     // Catch:{ Exception -> 0x00cd }
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch:{ Exception -> 0x00cd }
            r2.<init>(r10)     // Catch:{ Exception -> 0x00cd }
            r1.<init>(r2)     // Catch:{ Exception -> 0x00cd }
            r10 = 4
            byte[] r2 = new byte[r10]     // Catch:{ Exception -> 0x00cb }
            r1.read(r2)     // Catch:{ Exception -> 0x00cb }
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.wrap(r2)     // Catch:{ Exception -> 0x00cb }
            java.nio.ByteOrder r3 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ Exception -> 0x00cb }
            java.nio.ByteBuffer r2 = r2.order(r3)     // Catch:{ Exception -> 0x00cb }
            int r2 = r2.getInt()     // Catch:{ Exception -> 0x00cb }
            r3 = r2 & 1
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L_0x0027
            r3 = 1
            goto L_0x0028
        L_0x0027:
            r3 = 0
        L_0x0028:
            r6 = r2 & 2
            if (r6 == 0) goto L_0x002e
            r6 = 1
            goto L_0x002f
        L_0x002e:
            r6 = 0
        L_0x002f:
            r7 = r2 & 4
            if (r7 == 0) goto L_0x0035
            r7 = 1
            goto L_0x0036
        L_0x0035:
            r7 = 0
        L_0x0036:
            r8 = r2 & 8
            if (r8 == 0) goto L_0x003c
            r8 = 1
            goto L_0x003d
        L_0x003c:
            r8 = 0
        L_0x003d:
            r9 = r2 & 16
            if (r9 == 0) goto L_0x0042
            goto L_0x0043
        L_0x0042:
            r5 = 0
        L_0x0043:
            r9 = r2 & 32
            r2 = r2 & 64
            if (r3 == 0) goto L_0x0062
            byte[] r2 = new byte[r10]     // Catch:{ Exception -> 0x00cb }
            r1.read(r2)     // Catch:{ Exception -> 0x00cb }
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.wrap(r2)     // Catch:{ Exception -> 0x00cb }
            java.nio.ByteOrder r3 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ Exception -> 0x00cb }
            java.nio.ByteBuffer r2 = r2.order(r3)     // Catch:{ Exception -> 0x00cb }
            int r2 = r2.getInt()     // Catch:{ Exception -> 0x00cb }
            int r3 = r2 * 12
            r1.skipBytes(r3)     // Catch:{ Exception -> 0x00cb }
            goto L_0x0063
        L_0x0062:
            r2 = 0
        L_0x0063:
            if (r6 == 0) goto L_0x006a
            int r3 = r2 * 12
            r1.skipBytes(r3)     // Catch:{ Exception -> 0x00cb }
        L_0x006a:
            if (r7 == 0) goto L_0x0071
            int r2 = r2 * 8
            r1.skipBytes(r2)     // Catch:{ Exception -> 0x00cb }
        L_0x0071:
            if (r8 == 0) goto L_0x008b
            byte[] r2 = new byte[r10]     // Catch:{ Exception -> 0x00cb }
            r1.read(r2)     // Catch:{ Exception -> 0x00cb }
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.wrap(r2)     // Catch:{ Exception -> 0x00cb }
            java.nio.ByteOrder r3 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ Exception -> 0x00cb }
            java.nio.ByteBuffer r2 = r2.order(r3)     // Catch:{ Exception -> 0x00cb }
            int r2 = r2.getInt()     // Catch:{ Exception -> 0x00cb }
            int r2 = r2 * 4
            r1.skipBytes(r2)     // Catch:{ Exception -> 0x00cb }
        L_0x008b:
            if (r5 == 0) goto L_0x00c7
            byte[] r10 = new byte[r10]     // Catch:{ Exception -> 0x00cb }
            r1.read(r10)     // Catch:{ Exception -> 0x00cb }
            java.nio.ByteBuffer r10 = java.nio.ByteBuffer.wrap(r10)     // Catch:{ Exception -> 0x00cb }
            java.nio.ByteOrder r2 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ Exception -> 0x00cb }
            java.nio.ByteBuffer r10 = r10.order(r2)     // Catch:{ Exception -> 0x00cb }
            int r10 = r10.getInt()     // Catch:{ Exception -> 0x00cb }
            int r2 = r10 * 4
            byte[] r2 = new byte[r2]     // Catch:{ Exception -> 0x00cb }
            r1.read(r2)     // Catch:{ Exception -> 0x00cb }
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.wrap(r2)     // Catch:{ Exception -> 0x00cb }
            java.nio.ByteOrder r3 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ Exception -> 0x00cb }
            java.nio.ByteBuffer r2 = r2.order(r3)     // Catch:{ Exception -> 0x00cb }
            int[] r3 = new int[r10]     // Catch:{ Exception -> 0x00cb }
            java.nio.IntBuffer r0 = r2.asIntBuffer()     // Catch:{ Exception -> 0x00c4 }
        L_0x00b7:
            if (r4 >= r10) goto L_0x00c2
            int r2 = r0.get(r4)     // Catch:{ Exception -> 0x00c4 }
            r3[r4] = r2     // Catch:{ Exception -> 0x00c4 }
            int r4 = r4 + 1
            goto L_0x00b7
        L_0x00c2:
            r0 = r3
            goto L_0x00c7
        L_0x00c4:
            r10 = move-exception
            r0 = r3
            goto L_0x00cf
        L_0x00c7:
            r1.close()     // Catch:{ Exception -> 0x00cb }
            goto L_0x00dc
        L_0x00cb:
            r10 = move-exception
            goto L_0x00cf
        L_0x00cd:
            r10 = move-exception
            r1 = r0
        L_0x00cf:
            r10.printStackTrace()
            if (r1 == 0) goto L_0x00dc
            r1.close()     // Catch:{ IOException -> 0x00d8 }
            goto L_0x00dc
        L_0x00d8:
            r10 = move-exception
            r10.printStackTrace()
        L_0x00dc:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: net.fxgear.customface.b.b(java.lang.String):int[]");
    }

    /* JADX WARNING: Removed duplicated region for block: B:67:0x0167 A[SYNTHETIC, Splitter:B:67:0x0167] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static float[] c(java.lang.String r11) {
        /*
            java.lang.String r0 = f722a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "[c] ReadPositionBytes()+ "
            r1.append(r2)
            r1.append(r11)
            java.lang.String r1 = r1.toString()
            android.util.Log.i(r0, r1)
            r0 = 0
            java.io.DataInputStream r1 = new java.io.DataInputStream     // Catch:{ Exception -> 0x0160 }
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch:{ Exception -> 0x0160 }
            r2.<init>(r11)     // Catch:{ Exception -> 0x0160 }
            r1.<init>(r2)     // Catch:{ Exception -> 0x0160 }
            r11 = 4
            byte[] r2 = new byte[r11]     // Catch:{ Exception -> 0x015e }
            r1.read(r2)     // Catch:{ Exception -> 0x015e }
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.wrap(r2)     // Catch:{ Exception -> 0x015e }
            java.nio.ByteOrder r3 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ Exception -> 0x015e }
            java.nio.ByteBuffer r2 = r2.order(r3)     // Catch:{ Exception -> 0x015e }
            int r2 = r2.getInt()     // Catch:{ Exception -> 0x015e }
            r3 = r2 & 1
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L_0x003d
            r3 = 1
            goto L_0x003e
        L_0x003d:
            r3 = 0
        L_0x003e:
            r6 = r2 & 2
            if (r6 == 0) goto L_0x0044
            r6 = 1
            goto L_0x0045
        L_0x0044:
            r6 = 0
        L_0x0045:
            r7 = r2 & 4
            if (r7 == 0) goto L_0x004b
            r7 = 1
            goto L_0x004c
        L_0x004b:
            r7 = 0
        L_0x004c:
            r8 = r2 & 8
            if (r8 == 0) goto L_0x0052
            r8 = 1
            goto L_0x0053
        L_0x0052:
            r8 = 0
        L_0x0053:
            r9 = r2 & 16
            if (r9 == 0) goto L_0x0059
            r9 = 1
            goto L_0x005a
        L_0x0059:
            r9 = 0
        L_0x005a:
            r10 = r2 & 32
            if (r10 == 0) goto L_0x0060
            r10 = 1
            goto L_0x0061
        L_0x0060:
            r10 = 0
        L_0x0061:
            r2 = r2 & 64
            if (r2 == 0) goto L_0x0066
            goto L_0x0067
        L_0x0066:
            r5 = 0
        L_0x0067:
            if (r3 == 0) goto L_0x0082
            byte[] r2 = new byte[r11]     // Catch:{ Exception -> 0x015e }
            r1.read(r2)     // Catch:{ Exception -> 0x015e }
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.wrap(r2)     // Catch:{ Exception -> 0x015e }
            java.nio.ByteOrder r3 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ Exception -> 0x015e }
            java.nio.ByteBuffer r2 = r2.order(r3)     // Catch:{ Exception -> 0x015e }
            int r2 = r2.getInt()     // Catch:{ Exception -> 0x015e }
            int r3 = r2 * 12
            r1.skipBytes(r3)     // Catch:{ Exception -> 0x015e }
            goto L_0x0083
        L_0x0082:
            r2 = 0
        L_0x0083:
            if (r6 == 0) goto L_0x008a
            int r3 = r2 * 12
            r1.skipBytes(r3)     // Catch:{ Exception -> 0x015e }
        L_0x008a:
            if (r7 == 0) goto L_0x0091
            int r2 = r2 * 8
            r1.skipBytes(r2)     // Catch:{ Exception -> 0x015e }
        L_0x0091:
            if (r8 == 0) goto L_0x00ab
            byte[] r2 = new byte[r11]     // Catch:{ Exception -> 0x015e }
            r1.read(r2)     // Catch:{ Exception -> 0x015e }
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.wrap(r2)     // Catch:{ Exception -> 0x015e }
            java.nio.ByteOrder r3 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ Exception -> 0x015e }
            java.nio.ByteBuffer r2 = r2.order(r3)     // Catch:{ Exception -> 0x015e }
            int r2 = r2.getInt()     // Catch:{ Exception -> 0x015e }
            int r2 = r2 * 4
            r1.skipBytes(r2)     // Catch:{ Exception -> 0x015e }
        L_0x00ab:
            if (r9 == 0) goto L_0x00c5
            byte[] r2 = new byte[r11]     // Catch:{ Exception -> 0x015e }
            r1.read(r2)     // Catch:{ Exception -> 0x015e }
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.wrap(r2)     // Catch:{ Exception -> 0x015e }
            java.nio.ByteOrder r3 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ Exception -> 0x015e }
            java.nio.ByteBuffer r2 = r2.order(r3)     // Catch:{ Exception -> 0x015e }
            int r2 = r2.getInt()     // Catch:{ Exception -> 0x015e }
            int r2 = r2 * 4
            r1.skipBytes(r2)     // Catch:{ Exception -> 0x015e }
        L_0x00c5:
            if (r10 == 0) goto L_0x011c
            java.lang.String r2 = f722a     // Catch:{ Exception -> 0x015e }
            java.lang.String r3 = "[c] useSkin skipped!"
            android.util.Log.e(r2, r3)     // Catch:{ Exception -> 0x015e }
            byte[] r2 = new byte[r11]     // Catch:{ Exception -> 0x015e }
            r1.read(r2)     // Catch:{ Exception -> 0x015e }
            java.nio.ByteBuffer r3 = java.nio.ByteBuffer.wrap(r2)     // Catch:{ Exception -> 0x015e }
            java.nio.ByteOrder r6 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ Exception -> 0x015e }
            java.nio.ByteBuffer r3 = r3.order(r6)     // Catch:{ Exception -> 0x015e }
            int r3 = r3.getInt()     // Catch:{ Exception -> 0x015e }
            int r6 = r3 * 4
            r1.skipBytes(r6)     // Catch:{ Exception -> 0x015e }
            r6 = 0
        L_0x00e7:
            if (r6 >= r3) goto L_0x0100
            r1.read(r2)     // Catch:{ Exception -> 0x015e }
            java.nio.ByteBuffer r7 = java.nio.ByteBuffer.wrap(r2)     // Catch:{ Exception -> 0x015e }
            java.nio.ByteOrder r8 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ Exception -> 0x015e }
            java.nio.ByteBuffer r7 = r7.order(r8)     // Catch:{ Exception -> 0x015e }
            int r7 = r7.getInt()     // Catch:{ Exception -> 0x015e }
            r1.skipBytes(r7)     // Catch:{ Exception -> 0x015e }
            int r6 = r6 + 1
            goto L_0x00e7
        L_0x0100:
            byte[] r2 = new byte[r11]     // Catch:{ Exception -> 0x015e }
            r1.read(r2)     // Catch:{ Exception -> 0x015e }
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.wrap(r2)     // Catch:{ Exception -> 0x015e }
            java.nio.ByteOrder r3 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ Exception -> 0x015e }
            java.nio.ByteBuffer r2 = r2.order(r3)     // Catch:{ Exception -> 0x015e }
            int r2 = r2.getInt()     // Catch:{ Exception -> 0x015e }
            int r2 = r2 * 4
            int r2 = r2 * 2
            int r2 = r2 * 4
            r1.skipBytes(r2)     // Catch:{ Exception -> 0x015e }
        L_0x011c:
            if (r5 == 0) goto L_0x015a
            byte[] r11 = new byte[r11]     // Catch:{ Exception -> 0x015e }
            r1.read(r11)     // Catch:{ Exception -> 0x015e }
            java.nio.ByteBuffer r11 = java.nio.ByteBuffer.wrap(r11)     // Catch:{ Exception -> 0x015e }
            java.nio.ByteOrder r2 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ Exception -> 0x015e }
            java.nio.ByteBuffer r11 = r11.order(r2)     // Catch:{ Exception -> 0x015e }
            int r11 = r11.getInt()     // Catch:{ Exception -> 0x015e }
            int r2 = r11 * 3
            float[] r3 = new float[r2]     // Catch:{ Exception -> 0x015e }
            int r11 = r11 * 12
            byte[] r11 = new byte[r11]     // Catch:{ Exception -> 0x0157 }
            r1.read(r11)     // Catch:{ Exception -> 0x0157 }
            java.nio.ByteBuffer r11 = java.nio.ByteBuffer.wrap(r11)     // Catch:{ Exception -> 0x0157 }
            java.nio.ByteOrder r0 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ Exception -> 0x0157 }
            java.nio.ByteBuffer r11 = r11.order(r0)     // Catch:{ Exception -> 0x0157 }
            java.nio.FloatBuffer r11 = r11.asFloatBuffer()     // Catch:{ Exception -> 0x0157 }
        L_0x014a:
            if (r4 >= r2) goto L_0x0155
            float r0 = r11.get(r4)     // Catch:{ Exception -> 0x0157 }
            r3[r4] = r0     // Catch:{ Exception -> 0x0157 }
            int r4 = r4 + 1
            goto L_0x014a
        L_0x0155:
            r0 = r3
            goto L_0x015a
        L_0x0157:
            r11 = move-exception
            r0 = r3
            goto L_0x0162
        L_0x015a:
            r1.close()     // Catch:{ Exception -> 0x015e }
            goto L_0x016f
        L_0x015e:
            r11 = move-exception
            goto L_0x0162
        L_0x0160:
            r11 = move-exception
            r1 = r0
        L_0x0162:
            r11.printStackTrace()
            if (r1 == 0) goto L_0x016f
            r1.close()     // Catch:{ IOException -> 0x016b }
            goto L_0x016f
        L_0x016b:
            r11 = move-exception
            r11.printStackTrace()
        L_0x016f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: net.fxgear.customface.b.c(java.lang.String):float[]");
    }

    public static a a(String str, int i) {
        float[] fArr;
        float[] fArr2;
        Log.i(f722a, "[c] ReadClusterDataBytes()+ " + str + ", " + i);
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            XmlPullParserFactory newInstance = XmlPullParserFactory.newInstance();
            newInstance.setNamespaceAware(true);
            XmlPullParser newPullParser = newInstance.newPullParser();
            newPullParser.setInput(fileInputStream, "UTF-8");
            fArr = new float[i];
            int i2 = 0;
            while (i2 < fArr.length) {
                try {
                    fArr[i2] = 0.0f;
                    i2++;
                } catch (Exception e) {
                    e = e;
                    fArr2 = null;
                    e.printStackTrace();
                    return new a(fArr2, fArr);
                }
            }
            float[] fArr3 = null;
            float[] fArr4 = null;
            float[] fArr5 = null;
            boolean z = false;
            for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
                switch (eventType) {
                    case 2:
                        String name = newPullParser.getName();
                        if (!name.equals("shape")) {
                            if (!name.equals("weights")) {
                                if (name.equals("point")) {
                                    if (!z) {
                                        String attributeValue = newPullParser.getAttributeValue(0);
                                        String attributeValue2 = newPullParser.getAttributeValue(1);
                                        int intValue = Integer.valueOf(attributeValue.trim()).intValue();
                                        String[] split = attributeValue2.trim().split("[ ]");
                                        fArr3[intValue] = Float.valueOf(split[0]).floatValue();
                                        fArr4[intValue] = Float.valueOf(split[1]).floatValue();
                                        fArr5[intValue] = Float.valueOf(split[2]).floatValue();
                                        break;
                                    } else {
                                        fArr[Integer.valueOf(newPullParser.getAttributeValue(0).trim()).intValue()] = Float.valueOf(newPullParser.getAttributeValue(1).trim()).floatValue();
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            } else {
                                int intValue2 = Integer.valueOf(newPullParser.getAttributeValue((String) null, "max")).intValue();
                                z = true;
                                break;
                            }
                        } else {
                            int intValue3 = Integer.valueOf(newPullParser.getAttributeValue((String) null, "size")).intValue();
                            if (intValue3 <= 0) {
                                break;
                            } else {
                                fArr3 = new float[intValue3];
                                fArr4 = new float[intValue3];
                                fArr5 = new float[intValue3];
                                break;
                            }
                        }
                    case 3:
                    case 4:
                        break;
                }
            }
            float b2 = b(fArr3);
            float b3 = b(fArr4);
            float b4 = b(fArr5);
            float a2 = a(fArr3);
            float a3 = a(fArr4);
            float a4 = a(fArr5);
            fArr2 = new float[3];
            try {
                fArr2[0] = (b2 + a2) / 2.0f;
                fArr2[1] = (b3 + a3) / 2.0f;
                fArr2[2] = (b4 + a4) / 2.0f;
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Exception e3) {
            e = e3;
            fArr = null;
            fArr2 = null;
            e.printStackTrace();
            return new a(fArr2, fArr);
        }
        return new a(fArr2, fArr);
    }

    private static float a(float[] fArr) {
        float f = fArr[0];
        for (int i = 0; i < fArr.length; i++) {
            if (fArr[i] > f) {
                f = fArr[i];
            }
        }
        return f;
    }

    private static float b(float[] fArr) {
        float f = fArr[0];
        for (int i = 0; i < fArr.length; i++) {
            if (fArr[i] < f) {
                f = fArr[i];
            }
        }
        return f;
    }
}
