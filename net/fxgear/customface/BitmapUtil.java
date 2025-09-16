package net.fxgear.customface;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.util.Log;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

public class BitmapUtil {

    /* renamed from: a  reason: collision with root package name */
    private static final String f713a = "BitmapUtil";

    private static boolean a(int i) {
        return i % 4 > 0;
    }

    public static int GetBitmapFileSize(Bitmap bitmap) {
        boolean z;
        int i = 0;
        if (bitmap != null) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            byte[] bArr = null;
            int i2 = width * 3;
            if (a(i2)) {
                bArr = new byte[(4 - (i2 % 4))];
                for (int i3 = 0; i3 < bArr.length; i3++) {
                    bArr[i3] = -1;
                }
                z = true;
            } else {
                z = false;
            }
            if (z) {
                i = bArr.length;
            }
            return ((i2 + i) * height) + 54;
        }
        Log.e(f713a, "bitmap is null");
        return 0;
    }

    public static Bitmap GetRotatedBitmap(Bitmap bitmap, int i) {
        if (i == 0) {
            Log.e(f713a, "degrees is 0, return the original bitmap");
            return bitmap;
        } else if (bitmap != null) {
            Matrix matrix = new Matrix();
            matrix.setRotate((float) i, ((float) bitmap.getWidth()) / 2.0f, ((float) bitmap.getHeight()) / 2.0f);
            try {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                if (bitmap == createBitmap) {
                    return bitmap;
                }
                bitmap.recycle();
                return createBitmap;
            } catch (OutOfMemoryError unused) {
                Log.e(f713a, "[ERROR] :: GetRotatedBitmap(), Out of memory to rotate, return the original bitmap");
                return bitmap;
            }
        } else {
            Log.e(f713a, "bitmap is null");
            return bitmap;
        }
    }

    public static boolean save(Bitmap bitmap, String str) {
        byte[] bArr;
        boolean z;
        String str2 = str;
        if (bitmap == null || str2 == null) {
            return false;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i = width * 3;
        if (a(i)) {
            byte[] bArr2 = new byte[(4 - (i % 4))];
            for (int i2 = 0; i2 < bArr2.length; i2++) {
                bArr2[i2] = -1;
            }
            bArr = bArr2;
            z = true;
        } else {
            bArr = null;
            z = false;
        }
        int i3 = width * height;
        int[] iArr = new int[i3];
        int length = (i + (z ? bArr.length : 0)) * height;
        int i4 = length + 54;
        int[] iArr2 = iArr;
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        ByteBuffer allocate = ByteBuffer.allocate(i4);
        try {
            allocate.put((byte) 66);
            allocate.put((byte) 77);
            allocate.put(b(i4));
            allocate.put(a(0));
            allocate.put(a(0));
            allocate.put(b(54));
            allocate.put(b(40));
            allocate.put(b(((!z || bArr.length != 3) ? 0 : 1) + width));
            allocate.put(b(height));
            allocate.put(a(1));
            allocate.put(a(24));
            allocate.put(b(0));
            allocate.put(b(length));
            allocate.put(b(0));
            allocate.put(b(0));
            allocate.put(b(0));
            allocate.put(b(0));
            int i5 = (height - 1) * width;
            while (true) {
                int i6 = i3;
                i3 = i5;
                int i7 = i6;
                if (height > 0) {
                    for (int i8 = i3; i8 < i7; i8++) {
                        allocate.put((byte) (iArr2[i8] & 255));
                        allocate.put((byte) ((iArr2[i8] & 65280) >> 8));
                        allocate.put((byte) ((iArr2[i8] & 16711680) >> 16));
                    }
                    if (z) {
                        allocate.put(bArr);
                    }
                    height--;
                    i5 = i3 - width;
                } else {
                    FileOutputStream fileOutputStream = new FileOutputStream(str2);
                    fileOutputStream.write(allocate.array());
                    fileOutputStream.close();
                    return true;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    private static byte[] b(int i) throws IOException {
        return new byte[]{(byte) (i & 255), (byte) ((65280 & i) >> 8), (byte) ((16711680 & i) >> 16), (byte) ((i & -16777216) >> 24)};
    }

    private static byte[] a(short s) throws IOException {
        return new byte[]{(byte) (s & 255), (byte) ((s & 65280) >> 8)};
    }
}
