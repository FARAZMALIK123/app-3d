package net.fxgear.fitnshop.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import net.fxgear.fitnshop.h;

/* compiled from: ImageFetcher */
public class ImageFetcher extends g {
    private b e;
    private File f;
    private boolean g = true;
    private final Object h = new Object();
    private boolean i = false;

    public f(Context context, int i2) {
        super(context, i2);
        a(context);
    }

    private void a(Context context) {
        b(context);
        this.f = e.a(context, "http");
    }

    /* access modifiers changed from: protected */
    public void a() {
        super.a();
        k();
    }

    private void k() {
        if (!this.f.exists()) {
            this.f.mkdirs();
        }
        synchronized (this.h) {
            if (e.a(this.f) > 10485760) {
                try {
                    this.e = b.a(this.f, 1, 1, 10485760);
                    if (h.f1164b.a()) {
                        Log.d("ImageFetcher", "HTTP cache initialized");
                    }
                } catch (IOException unused) {
                    this.e = null;
                }
            }
            this.g = false;
            this.h.notifyAll();
        }
    }

    /* access modifiers changed from: protected */
    public void b() {
        super.b();
        synchronized (this.h) {
            if (this.e != null && !this.e.a()) {
                try {
                    this.e.c();
                    if (h.f1164b.a()) {
                        Log.d("ImageFetcher", "HTTP cache cleared");
                    }
                } catch (IOException e2) {
                    Log.e("ImageFetcher", "clearCacheInternal - " + e2);
                }
                this.e = null;
                this.g = true;
                k();
            }
        }
    }

    /* access modifiers changed from: protected */
    public void c() {
        super.c();
        synchronized (this.h) {
            if (this.e != null) {
                try {
                    this.e.b();
                    if (h.f1164b.a()) {
                        Log.d("ImageFetcher", "HTTP cache flushed");
                    }
                } catch (IOException e2) {
                    Log.e("ImageFetcher", "flush - " + e2);
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void d() {
        super.d();
        synchronized (this.h) {
            if (this.e != null) {
                try {
                    if (!this.e.a()) {
                        this.e.close();
                        this.e = null;
                        if (h.f1164b.a()) {
                            Log.d("ImageFetcher", "HTTP cache closed");
                        }
                    }
                } catch (IOException e2) {
                    Log.e("ImageFetcher", "closeCacheInternal - " + e2);
                }
            }
        }
    }

    private void b(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnectedOrConnecting()) {
            Log.e("ImageFetcher", "checkConnection - no connection found");
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v7, resolved type: net.fxgear.fitnshop.a.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v14, resolved type: net.fxgear.fitnshop.a.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v15, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v22, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v32, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v33, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v34, resolved type: java.io.FileInputStream} */
    /* JADX WARNING: type inference failed for: r2v31 */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x00d7, code lost:
        if (r2 != null) goto L_0x00d9;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0025 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:68:0x00e5 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00be A[Catch:{ IOException -> 0x00bf, IllegalStateException -> 0x00a4, all -> 0x00a1, all -> 0x00df }] */
    /* JADX WARNING: Removed duplicated region for block: B:5:0x0025 A[LOOP:0: B:5:0x0025->B:101:0x0025, LOOP_START, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00e2 A[SYNTHETIC, Splitter:B:66:0x00e2] */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x00eb A[SYNTHETIC, Splitter:B:74:0x00eb] */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0112 A[SYNTHETIC, Splitter:B:91:0x0112] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private android.graphics.Bitmap a(java.lang.String r9) {
        /*
            r8 = this;
            net.fxgear.fitnshop.g r0 = net.fxgear.fitnshop.h.f1164b
            boolean r0 = r0.a()
            if (r0 == 0) goto L_0x001e
            java.lang.String r0 = "ImageFetcher"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "processBitmap - "
            r1.append(r2)
            r1.append(r9)
            java.lang.String r1 = r1.toString()
            android.util.Log.d(r0, r1)
        L_0x001e:
            java.lang.String r0 = net.fxgear.fitnshop.a.e.c(r9)
            java.lang.Object r1 = r8.h
            monitor-enter(r1)
        L_0x0025:
            boolean r2 = r8.g     // Catch:{ all -> 0x011e }
            if (r2 == 0) goto L_0x002f
            java.lang.Object r2 = r8.h     // Catch:{ InterruptedException -> 0x0025 }
            r2.wait()     // Catch:{ InterruptedException -> 0x0025 }
            goto L_0x0025
        L_0x002f:
            boolean r2 = r8.i     // Catch:{ all -> 0x011e }
            if (r2 == 0) goto L_0x0036
            net.fxgear.fitnshop.a.b r2 = r8.e     // Catch:{ all -> 0x011e }
            goto L_0x0044
        L_0x0036:
            net.fxgear.fitnshop.a.e r2 = r8.h()     // Catch:{ all -> 0x011e }
            if (r2 == 0) goto L_0x0116
            net.fxgear.fitnshop.a.e r2 = r8.h()     // Catch:{ all -> 0x011e }
            net.fxgear.fitnshop.a.b r2 = r2.b()     // Catch:{ all -> 0x011e }
        L_0x0044:
            r3 = 0
            if (r2 == 0) goto L_0x00e6
            net.fxgear.fitnshop.a.b$c r4 = r2.a((java.lang.String) r0)     // Catch:{ IOException -> 0x00bf, IllegalStateException -> 0x00a4, all -> 0x00a1 }
            r5 = 0
            if (r4 != 0) goto L_0x007b
            net.fxgear.fitnshop.g r4 = net.fxgear.fitnshop.h.f1164b     // Catch:{ IOException -> 0x00bf, IllegalStateException -> 0x00a4, all -> 0x00a1 }
            boolean r4 = r4.a()     // Catch:{ IOException -> 0x00bf, IllegalStateException -> 0x00a4, all -> 0x00a1 }
            if (r4 == 0) goto L_0x005d
            java.lang.String r4 = "ImageFetcher"
            java.lang.String r6 = "processBitmap, not found in http cache, downloading..."
            android.util.Log.d(r4, r6)     // Catch:{ IOException -> 0x00bf, IllegalStateException -> 0x00a4, all -> 0x00a1 }
        L_0x005d:
            net.fxgear.fitnshop.a.b$a r4 = r2.b((java.lang.String) r0)     // Catch:{ IOException -> 0x00bf, IllegalStateException -> 0x00a4, all -> 0x00a1 }
            if (r4 == 0) goto L_0x0077
            java.io.OutputStream r6 = r4.a((int) r5)     // Catch:{ IOException -> 0x00bf, IllegalStateException -> 0x00a4, all -> 0x00a1 }
            boolean r9 = r8.a(r9, r6)     // Catch:{ IOException -> 0x00bf, IllegalStateException -> 0x00a4, all -> 0x00a1 }
            if (r9 == 0) goto L_0x0071
            r4.a()     // Catch:{ IOException -> 0x00bf, IllegalStateException -> 0x00a4, all -> 0x00a1 }
            goto L_0x0077
        L_0x0071:
            r4.b()     // Catch:{ IOException -> 0x00bf, IllegalStateException -> 0x00a4, all -> 0x00a1 }
            r4.c()     // Catch:{ IOException -> 0x00bf, IllegalStateException -> 0x00a4, all -> 0x00a1 }
        L_0x0077:
            net.fxgear.fitnshop.a.b$c r4 = r2.a((java.lang.String) r0)     // Catch:{ IOException -> 0x00bf, IllegalStateException -> 0x00a4, all -> 0x00a1 }
        L_0x007b:
            if (r4 == 0) goto L_0x0097
            java.io.InputStream r9 = r4.a(r5)     // Catch:{ IOException -> 0x00bf, IllegalStateException -> 0x00a4, all -> 0x00a1 }
            java.io.FileInputStream r9 = (java.io.FileInputStream) r9     // Catch:{ IOException -> 0x00bf, IllegalStateException -> 0x00a4, all -> 0x00a1 }
            java.io.FileDescriptor r2 = r9.getFD()     // Catch:{ IOException -> 0x0092, IllegalStateException -> 0x008d, all -> 0x0088 }
            goto L_0x0099
        L_0x0088:
            r0 = move-exception
            r2 = r9
            r9 = r0
            goto L_0x00e0
        L_0x008d:
            r2 = move-exception
            r7 = r2
            r2 = r9
            r9 = r7
            goto L_0x00a6
        L_0x0092:
            r2 = move-exception
            r7 = r2
            r2 = r9
            r9 = r7
            goto L_0x00c1
        L_0x0097:
            r9 = r3
            r2 = r9
        L_0x0099:
            if (r2 != 0) goto L_0x00e8
            if (r9 == 0) goto L_0x00e8
            r9.close()     // Catch:{ IOException -> 0x00e8 }
            goto L_0x00e8
        L_0x00a1:
            r9 = move-exception
            r2 = r3
            goto L_0x00e0
        L_0x00a4:
            r9 = move-exception
            r2 = r3
        L_0x00a6:
            java.lang.String r4 = "ImageFetcher"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x00df }
            r5.<init>()     // Catch:{ all -> 0x00df }
            java.lang.String r6 = "processBitmap - "
            r5.append(r6)     // Catch:{ all -> 0x00df }
            r5.append(r9)     // Catch:{ all -> 0x00df }
            java.lang.String r9 = r5.toString()     // Catch:{ all -> 0x00df }
            android.util.Log.e(r4, r9)     // Catch:{ all -> 0x00df }
            if (r2 == 0) goto L_0x00dc
            goto L_0x00d9
        L_0x00bf:
            r9 = move-exception
            r2 = r3
        L_0x00c1:
            java.lang.String r4 = "ImageFetcher"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x00df }
            r5.<init>()     // Catch:{ all -> 0x00df }
            java.lang.String r6 = "processBitmap - "
            r5.append(r6)     // Catch:{ all -> 0x00df }
            r5.append(r9)     // Catch:{ all -> 0x00df }
            java.lang.String r9 = r5.toString()     // Catch:{ all -> 0x00df }
            android.util.Log.e(r4, r9)     // Catch:{ all -> 0x00df }
            if (r2 == 0) goto L_0x00dc
        L_0x00d9:
            r2.close()     // Catch:{ IOException -> 0x00dc }
        L_0x00dc:
            r9 = r2
            r2 = r3
            goto L_0x00e8
        L_0x00df:
            r9 = move-exception
        L_0x00e0:
            if (r2 == 0) goto L_0x00e5
            r2.close()     // Catch:{ IOException -> 0x00e5 }
        L_0x00e5:
            throw r9     // Catch:{ all -> 0x011e }
        L_0x00e6:
            r9 = r3
            r2 = r9
        L_0x00e8:
            monitor-exit(r1)     // Catch:{ all -> 0x011e }
            if (r2 == 0) goto L_0x010f
            int r1 = r8.f910a     // Catch:{ IllegalArgumentException -> 0x00f8 }
            int r4 = r8.f911b     // Catch:{ IllegalArgumentException -> 0x00f8 }
            net.fxgear.fitnshop.a.e r5 = r8.h()     // Catch:{ IllegalArgumentException -> 0x00f8 }
            android.graphics.Bitmap r1 = a(r2, r1, r4, r5)     // Catch:{ IllegalArgumentException -> 0x00f8 }
            goto L_0x0110
        L_0x00f8:
            r1 = move-exception
            r1.printStackTrace()
            java.lang.Object r1 = r8.h
            monitor-enter(r1)
            net.fxgear.fitnshop.a.b r2 = r8.e     // Catch:{ IOException -> 0x0107 }
            r2.c((java.lang.String) r0)     // Catch:{ IOException -> 0x0107 }
            goto L_0x010b
        L_0x0105:
            r9 = move-exception
            goto L_0x010d
        L_0x0107:
            r0 = move-exception
            r0.printStackTrace()     // Catch:{ all -> 0x0105 }
        L_0x010b:
            monitor-exit(r1)     // Catch:{ all -> 0x0105 }
            goto L_0x010f
        L_0x010d:
            monitor-exit(r1)     // Catch:{ all -> 0x0105 }
            throw r9
        L_0x010f:
            r1 = r3
        L_0x0110:
            if (r9 == 0) goto L_0x0115
            r9.close()     // Catch:{ IOException -> 0x0115 }
        L_0x0115:
            return r1
        L_0x0116:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch:{ all -> 0x011e }
            java.lang.String r0 = "imageCache null"
            r9.<init>(r0)     // Catch:{ all -> 0x011e }
            throw r9     // Catch:{ all -> 0x011e }
        L_0x011e:
            r9 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x011e }
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: net.fxgear.fitnshop.a.f.a(java.lang.String):android.graphics.Bitmap");
    }

    /* access modifiers changed from: protected */
    public Bitmap a(Object obj) {
        return a(String.valueOf(obj));
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: java.io.BufferedOutputStream} */
    /* JADX WARNING: type inference failed for: r1v0 */
    /* JADX WARNING: type inference failed for: r1v2 */
    /* JADX WARNING: type inference failed for: r1v3, types: [java.net.HttpURLConnection] */
    /* JADX WARNING: type inference failed for: r1v4 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0098  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x009d A[SYNTHETIC, Splitter:B:51:0x009d] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00a2 A[Catch:{ IOException -> 0x00a5 }] */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00ab  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00b0 A[SYNTHETIC, Splitter:B:63:0x00b0] */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00b5 A[Catch:{ IOException -> 0x00b8 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean a(java.lang.String r7, java.io.OutputStream r8) {
        /*
            r6 = this;
            e()
            r0 = 0
            r1 = 0
            java.net.URL r2 = new java.net.URL     // Catch:{ IOException -> 0x007d, all -> 0x0079 }
            r2.<init>(r7)     // Catch:{ IOException -> 0x007d, all -> 0x0079 }
            java.net.URLConnection r7 = r2.openConnection()     // Catch:{ IOException -> 0x007d, all -> 0x0079 }
            java.net.HttpURLConnection r7 = (java.net.HttpURLConnection) r7     // Catch:{ IOException -> 0x007d, all -> 0x0079 }
            int r2 = r7.getResponseCode()     // Catch:{ IOException -> 0x0074, all -> 0x0071 }
            r3 = 200(0xc8, float:2.8E-43)
            r4 = 1
            if (r2 == r3) goto L_0x0027
            r3 = 302(0x12e, float:4.23E-43)
            if (r2 == r3) goto L_0x0025
            r3 = 301(0x12d, float:4.22E-43)
            if (r2 == r3) goto L_0x0025
            r3 = 303(0x12f, float:4.25E-43)
            if (r2 != r3) goto L_0x0027
        L_0x0025:
            r2 = 1
            goto L_0x0028
        L_0x0027:
            r2 = 0
        L_0x0028:
            if (r2 == 0) goto L_0x0041
            if (r7 == 0) goto L_0x002f
            r7.disconnect()     // Catch:{ IOException -> 0x0074, all -> 0x0071 }
        L_0x002f:
            java.net.URL r2 = new java.net.URL     // Catch:{ IOException -> 0x0074, all -> 0x0071 }
            java.lang.String r3 = "Location"
            java.lang.String r3 = r7.getHeaderField(r3)     // Catch:{ IOException -> 0x0074, all -> 0x0071 }
            r2.<init>(r3)     // Catch:{ IOException -> 0x0074, all -> 0x0071 }
            java.net.URLConnection r2 = r2.openConnection()     // Catch:{ IOException -> 0x0074, all -> 0x0071 }
            java.net.HttpURLConnection r2 = (java.net.HttpURLConnection) r2     // Catch:{ IOException -> 0x0074, all -> 0x0071 }
            r7 = r2
        L_0x0041:
            java.io.BufferedInputStream r2 = new java.io.BufferedInputStream     // Catch:{ IOException -> 0x0074, all -> 0x0071 }
            java.io.InputStream r3 = r7.getInputStream()     // Catch:{ IOException -> 0x0074, all -> 0x0071 }
            r5 = 8192(0x2000, float:1.14794E-41)
            r2.<init>(r3, r5)     // Catch:{ IOException -> 0x0074, all -> 0x0071 }
            java.io.BufferedOutputStream r3 = new java.io.BufferedOutputStream     // Catch:{ IOException -> 0x006e, all -> 0x006c }
            r3.<init>(r8, r5)     // Catch:{ IOException -> 0x006e, all -> 0x006c }
        L_0x0051:
            int r8 = r2.read()     // Catch:{ IOException -> 0x006a, all -> 0x0068 }
            r1 = -1
            if (r8 == r1) goto L_0x005c
            r3.write(r8)     // Catch:{ IOException -> 0x006a, all -> 0x0068 }
            goto L_0x0051
        L_0x005c:
            if (r7 == 0) goto L_0x0061
            r7.disconnect()
        L_0x0061:
            r3.close()     // Catch:{ IOException -> 0x0067 }
            r2.close()     // Catch:{ IOException -> 0x0067 }
        L_0x0067:
            return r4
        L_0x0068:
            r8 = move-exception
            goto L_0x00a8
        L_0x006a:
            r8 = move-exception
            goto L_0x0077
        L_0x006c:
            r8 = move-exception
            goto L_0x00a9
        L_0x006e:
            r8 = move-exception
            r3 = r1
            goto L_0x0077
        L_0x0071:
            r8 = move-exception
            r2 = r1
            goto L_0x00a9
        L_0x0074:
            r8 = move-exception
            r2 = r1
            r3 = r2
        L_0x0077:
            r1 = r7
            goto L_0x0080
        L_0x0079:
            r8 = move-exception
            r7 = r1
            r2 = r7
            goto L_0x00a9
        L_0x007d:
            r8 = move-exception
            r2 = r1
            r3 = r2
        L_0x0080:
            java.lang.String r7 = "ImageFetcher"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x00a6 }
            r4.<init>()     // Catch:{ all -> 0x00a6 }
            java.lang.String r5 = "Error in downloadBitmap - "
            r4.append(r5)     // Catch:{ all -> 0x00a6 }
            r4.append(r8)     // Catch:{ all -> 0x00a6 }
            java.lang.String r8 = r4.toString()     // Catch:{ all -> 0x00a6 }
            android.util.Log.e(r7, r8)     // Catch:{ all -> 0x00a6 }
            if (r1 == 0) goto L_0x009b
            r1.disconnect()
        L_0x009b:
            if (r3 == 0) goto L_0x00a0
            r3.close()     // Catch:{ IOException -> 0x00a5 }
        L_0x00a0:
            if (r2 == 0) goto L_0x00a5
            r2.close()     // Catch:{ IOException -> 0x00a5 }
        L_0x00a5:
            return r0
        L_0x00a6:
            r8 = move-exception
            r7 = r1
        L_0x00a8:
            r1 = r3
        L_0x00a9:
            if (r7 == 0) goto L_0x00ae
            r7.disconnect()
        L_0x00ae:
            if (r1 == 0) goto L_0x00b3
            r1.close()     // Catch:{ IOException -> 0x00b8 }
        L_0x00b3:
            if (r2 == 0) goto L_0x00b8
            r2.close()     // Catch:{ IOException -> 0x00b8 }
        L_0x00b8:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: net.fxgear.fitnshop.a.f.a(java.lang.String, java.io.OutputStream):boolean");
    }

    public static void e() {
        if (Build.VERSION.SDK_INT < 8) {
            System.setProperty("http.keepAlive", "false");
        }
    }
}
