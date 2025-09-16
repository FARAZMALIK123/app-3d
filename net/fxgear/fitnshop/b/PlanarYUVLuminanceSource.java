package net.fxgear.fitnshop.b;

/* compiled from: PlanarYUVLuminanceSource */
public final class PlanarYUVLuminanceSource extends a.a.a.g {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f944a;

    /* renamed from: b  reason: collision with root package name */
    private final int f945b;
    private final int c;
    private final int d = 0;
    private final int e = 0;

    public g(byte[] bArr, int i, int i2) {
        super(i, i2);
        this.f944a = bArr;
        this.f945b = i;
        this.c = i2;
    }

    public byte[] a(int i, byte[] bArr) {
        if (i < 0 || i >= c()) {
            throw new IllegalArgumentException("Requested row is outside the image: " + i);
        }
        int b2 = b();
        if (bArr == null || bArr.length < b2) {
            bArr = new byte[b2];
        }
        System.arraycopy(this.f944a, ((i + this.e) * this.f945b) + this.d, bArr, 0, b2);
        return bArr;
    }

    public byte[] a() {
        int b2 = b();
        int c2 = c();
        if (b2 == this.f945b && c2 == this.c) {
            return this.f944a;
        }
        int i = b2 * c2;
        byte[] bArr = new byte[i];
        int i2 = (this.e * this.f945b) + this.d;
        if (b2 == this.f945b) {
            System.arraycopy(this.f944a, i2, bArr, 0, i);
            return bArr;
        }
        byte[] bArr2 = this.f944a;
        for (int i3 = 0; i3 < c2; i3++) {
            System.arraycopy(bArr2, i2, bArr, i3 * b2, b2);
            i2 += this.f945b;
        }
        return bArr;
    }
}
