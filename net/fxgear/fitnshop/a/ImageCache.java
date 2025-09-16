package net.fxgear.fitnshop.a;

import android.annotation.TargetApi;
import android.app.Fragment;
import android.app.FragmentManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import android.util.LruCache;
import java.io.File;
import java.io.IOException;
import java.lang.ref.SoftReference;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import net.fxgear.fitnshop.h;
import net.fxgear.util.FXUtil;

/* compiled from: ImageCache */
public class ImageCache {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public static final Bitmap.CompressFormat f904a = Bitmap.CompressFormat.PNG;

    /* renamed from: b  reason: collision with root package name */
    private b f905b;
    private LruCache<String, BitmapDrawable> c;
    private a d;
    private final Object e = new Object();
    private boolean f = true;
    /* access modifiers changed from: private */
    public Set<SoftReference<Bitmap>> g;

    private e(a aVar) {
        a(aVar);
    }

    public static e a(FragmentManager fragmentManager, a aVar) {
        b a2 = a(fragmentManager);
        e eVar = (e) a2.a();
        if (eVar != null) {
            return eVar;
        }
        e eVar2 = new e(aVar);
        a2.a(eVar2);
        return eVar2;
    }

    private void a(a aVar) {
        this.d = aVar;
        if (this.d.f) {
            if (h.f1164b.a()) {
                Log.d("ImageCache", "Memory cache created (size = " + this.d.f907a + ")");
            }
            if (j.c()) {
                this.g = Collections.synchronizedSet(new HashSet());
            }
            this.c = new LruCache<String, BitmapDrawable>(this.d.f907a) {
                /* access modifiers changed from: protected */
                /* renamed from: a */
                public void entryRemoved(boolean z, String str, BitmapDrawable bitmapDrawable, BitmapDrawable bitmapDrawable2) {
                    if (i.class.isInstance(bitmapDrawable)) {
                        ((i) bitmapDrawable).a(false);
                    } else if (j.c()) {
                        e.this.g.add(new SoftReference(bitmapDrawable.getBitmap()));
                    }
                }

                /* access modifiers changed from: protected */
                /* renamed from: a */
                public int sizeOf(String str, BitmapDrawable bitmapDrawable) {
                    int a2 = e.a(bitmapDrawable) / FXUtil.MAX_CUSTOM_FACE_IMAGE_SIZE;
                    if (a2 == 0) {
                        return 1;
                    }
                    return a2;
                }
            };
        }
        if (aVar.h) {
            a();
        }
    }

    public void a() {
        synchronized (this.e) {
            if (this.f905b == null || this.f905b.a()) {
                File file = this.d.c;
                if (this.d.g && file != null) {
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    if (a(file) > ((long) this.d.f908b)) {
                        try {
                            this.f905b = b.a(file, 1, 1, (long) this.d.f908b);
                            if (h.f1164b.a()) {
                                Log.d("ImageCache", "Disk cache initialized");
                            }
                        } catch (IOException e2) {
                            this.d.c = null;
                            Log.e("ImageCache", "initDiskCache - " + e2);
                        }
                    }
                }
            }
            this.f = false;
            this.e.notifyAll();
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(5:24|25|(2:46|47)|48|49) */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0066, code lost:
        if (r1 != null) goto L_0x0068;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x009f, code lost:
        if (r1 != null) goto L_0x0068;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:48:0x00a7 */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0087 A[Catch:{ IOException -> 0x0088, Exception -> 0x006e, all -> 0x006c }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00a4 A[SYNTHETIC, Splitter:B:46:0x00a4] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(java.lang.String r5, android.graphics.drawable.BitmapDrawable r6) {
        /*
            r4 = this;
            if (r5 == 0) goto L_0x00ad
            if (r6 != 0) goto L_0x0006
            goto L_0x00ad
        L_0x0006:
            android.util.LruCache<java.lang.String, android.graphics.drawable.BitmapDrawable> r0 = r4.c
            if (r0 == 0) goto L_0x001e
            java.lang.Class<net.fxgear.fitnshop.a.i> r0 = net.fxgear.fitnshop.a.i.class
            boolean r0 = r0.isInstance(r6)
            if (r0 == 0) goto L_0x0019
            r0 = r6
            net.fxgear.fitnshop.a.i r0 = (net.fxgear.fitnshop.a.i) r0
            r1 = 1
            r0.a(r1)
        L_0x0019:
            android.util.LruCache<java.lang.String, android.graphics.drawable.BitmapDrawable> r0 = r4.c
            r0.put(r5, r6)
        L_0x001e:
            java.lang.Object r0 = r4.e
            monitor-enter(r0)
            net.fxgear.fitnshop.a.b r1 = r4.f905b     // Catch:{ all -> 0x00aa }
            if (r1 == 0) goto L_0x00a8
            java.lang.String r5 = c(r5)     // Catch:{ all -> 0x00aa }
            r1 = 0
            net.fxgear.fitnshop.a.b r2 = r4.f905b     // Catch:{ IOException -> 0x0088, Exception -> 0x006e }
            net.fxgear.fitnshop.a.b$c r2 = r2.a((java.lang.String) r5)     // Catch:{ IOException -> 0x0088, Exception -> 0x006e }
            r3 = 0
            if (r2 != 0) goto L_0x005f
            net.fxgear.fitnshop.a.b r2 = r4.f905b     // Catch:{ IOException -> 0x0088, Exception -> 0x006e }
            net.fxgear.fitnshop.a.b$a r5 = r2.b((java.lang.String) r5)     // Catch:{ IOException -> 0x0088, Exception -> 0x006e }
            if (r5 == 0) goto L_0x0066
            java.io.OutputStream r2 = r5.a((int) r3)     // Catch:{ IOException -> 0x0088, Exception -> 0x006e }
            android.graphics.Bitmap r6 = r6.getBitmap()     // Catch:{ IOException -> 0x005c, Exception -> 0x0059, all -> 0x0056 }
            net.fxgear.fitnshop.a.e$a r1 = r4.d     // Catch:{ IOException -> 0x005c, Exception -> 0x0059, all -> 0x0056 }
            android.graphics.Bitmap$CompressFormat r1 = r1.d     // Catch:{ IOException -> 0x005c, Exception -> 0x0059, all -> 0x0056 }
            net.fxgear.fitnshop.a.e$a r3 = r4.d     // Catch:{ IOException -> 0x005c, Exception -> 0x0059, all -> 0x0056 }
            int r3 = r3.e     // Catch:{ IOException -> 0x005c, Exception -> 0x0059, all -> 0x0056 }
            r6.compress(r1, r3, r2)     // Catch:{ IOException -> 0x005c, Exception -> 0x0059, all -> 0x0056 }
            r5.a()     // Catch:{ IOException -> 0x005c, Exception -> 0x0059, all -> 0x0056 }
            r2.close()     // Catch:{ IOException -> 0x005c, Exception -> 0x0059, all -> 0x0056 }
            r1 = r2
            goto L_0x0066
        L_0x0056:
            r5 = move-exception
            r1 = r2
            goto L_0x00a2
        L_0x0059:
            r5 = move-exception
            r1 = r2
            goto L_0x006f
        L_0x005c:
            r5 = move-exception
            r1 = r2
            goto L_0x0089
        L_0x005f:
            java.io.InputStream r5 = r2.a(r3)     // Catch:{ IOException -> 0x0088, Exception -> 0x006e }
            r5.close()     // Catch:{ IOException -> 0x0088, Exception -> 0x006e }
        L_0x0066:
            if (r1 == 0) goto L_0x00a8
        L_0x0068:
            r1.close()     // Catch:{ IOException -> 0x00a8 }
            goto L_0x00a8
        L_0x006c:
            r5 = move-exception
            goto L_0x00a2
        L_0x006e:
            r5 = move-exception
        L_0x006f:
            java.lang.String r6 = "ImageCache"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x006c }
            r2.<init>()     // Catch:{ all -> 0x006c }
            java.lang.String r3 = "addBitmapToCache - "
            r2.append(r3)     // Catch:{ all -> 0x006c }
            r2.append(r5)     // Catch:{ all -> 0x006c }
            java.lang.String r5 = r2.toString()     // Catch:{ all -> 0x006c }
            android.util.Log.e(r6, r5)     // Catch:{ all -> 0x006c }
            if (r1 == 0) goto L_0x00a8
            goto L_0x0068
        L_0x0088:
            r5 = move-exception
        L_0x0089:
            java.lang.String r6 = "ImageCache"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x006c }
            r2.<init>()     // Catch:{ all -> 0x006c }
            java.lang.String r3 = "addBitmapToCache - "
            r2.append(r3)     // Catch:{ all -> 0x006c }
            r2.append(r5)     // Catch:{ all -> 0x006c }
            java.lang.String r5 = r2.toString()     // Catch:{ all -> 0x006c }
            android.util.Log.e(r6, r5)     // Catch:{ all -> 0x006c }
            if (r1 == 0) goto L_0x00a8
            goto L_0x0068
        L_0x00a2:
            if (r1 == 0) goto L_0x00a7
            r1.close()     // Catch:{ IOException -> 0x00a7 }
        L_0x00a7:
            throw r5     // Catch:{ all -> 0x00aa }
        L_0x00a8:
            monitor-exit(r0)     // Catch:{ all -> 0x00aa }
            return
        L_0x00aa:
            r5 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x00aa }
            throw r5
        L_0x00ad:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: net.fxgear.fitnshop.a.e.a(java.lang.String, android.graphics.drawable.BitmapDrawable):void");
    }

    public BitmapDrawable a(String str) {
        BitmapDrawable bitmapDrawable = this.c != null ? this.c.get(str) : null;
        if (h.f1164b.a() && bitmapDrawable != null) {
            Log.d("ImageCache", "Memory cache hit");
        }
        return bitmapDrawable;
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:2:0x0007 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:45:0x007c */
    /* JADX WARNING: Removed duplicated region for block: B:2:0x0007 A[LOOP:0: B:2:0x0007->B:53:0x0007, LOOP_START, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0072 A[SYNTHETIC, Splitter:B:39:0x0072] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0079 A[SYNTHETIC, Splitter:B:43:0x0079] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.graphics.Bitmap b(java.lang.String r8) {
        /*
            r7 = this;
            java.lang.String r8 = c(r8)
            java.lang.Object r0 = r7.e
            monitor-enter(r0)
        L_0x0007:
            boolean r1 = r7.f     // Catch:{ all -> 0x007f }
            if (r1 == 0) goto L_0x0011
            java.lang.Object r1 = r7.e     // Catch:{ InterruptedException -> 0x0007 }
            r1.wait()     // Catch:{ InterruptedException -> 0x0007 }
            goto L_0x0007
        L_0x0011:
            net.fxgear.fitnshop.a.b r1 = r7.f905b     // Catch:{ all -> 0x007f }
            r2 = 0
            if (r1 == 0) goto L_0x007d
            net.fxgear.fitnshop.a.b r1 = r7.f905b     // Catch:{ IOException -> 0x0058, all -> 0x0055 }
            net.fxgear.fitnshop.a.b$c r8 = r1.a((java.lang.String) r8)     // Catch:{ IOException -> 0x0058, all -> 0x0055 }
            if (r8 == 0) goto L_0x004e
            net.fxgear.fitnshop.g r1 = net.fxgear.fitnshop.h.f1164b     // Catch:{ IOException -> 0x0058, all -> 0x0055 }
            boolean r1 = r1.a()     // Catch:{ IOException -> 0x0058, all -> 0x0055 }
            if (r1 == 0) goto L_0x002d
            java.lang.String r1 = "ImageCache"
            java.lang.String r3 = "Disk cache hit"
            android.util.Log.d(r1, r3)     // Catch:{ IOException -> 0x0058, all -> 0x0055 }
        L_0x002d:
            r1 = 0
            java.io.InputStream r8 = r8.a(r1)     // Catch:{ IOException -> 0x0058, all -> 0x0055 }
            if (r8 == 0) goto L_0x004f
            r1 = r8
            java.io.FileInputStream r1 = (java.io.FileInputStream) r1     // Catch:{ IOException -> 0x0049, all -> 0x0044 }
            java.io.FileDescriptor r1 = r1.getFD()     // Catch:{ IOException -> 0x0049, all -> 0x0044 }
            r3 = 2147483647(0x7fffffff, float:NaN)
            android.graphics.Bitmap r1 = net.fxgear.fitnshop.a.g.a(r1, r3, r3, r7)     // Catch:{ IOException -> 0x0049, all -> 0x0044 }
            r2 = r1
            goto L_0x004f
        L_0x0044:
            r1 = move-exception
            r6 = r1
            r1 = r8
            r8 = r6
            goto L_0x0077
        L_0x0049:
            r1 = move-exception
            r6 = r1
            r1 = r8
            r8 = r6
            goto L_0x005a
        L_0x004e:
            r8 = r2
        L_0x004f:
            if (r8 == 0) goto L_0x007d
            r8.close()     // Catch:{ IOException -> 0x007d }
            goto L_0x007d
        L_0x0055:
            r8 = move-exception
            r1 = r2
            goto L_0x0077
        L_0x0058:
            r8 = move-exception
            r1 = r2
        L_0x005a:
            java.lang.String r3 = "ImageCache"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0076 }
            r4.<init>()     // Catch:{ all -> 0x0076 }
            java.lang.String r5 = "getBitmapFromDiskCache - "
            r4.append(r5)     // Catch:{ all -> 0x0076 }
            r4.append(r8)     // Catch:{ all -> 0x0076 }
            java.lang.String r8 = r4.toString()     // Catch:{ all -> 0x0076 }
            android.util.Log.e(r3, r8)     // Catch:{ all -> 0x0076 }
            if (r1 == 0) goto L_0x007d
            r1.close()     // Catch:{ IOException -> 0x007d }
            goto L_0x007d
        L_0x0076:
            r8 = move-exception
        L_0x0077:
            if (r1 == 0) goto L_0x007c
            r1.close()     // Catch:{ IOException -> 0x007c }
        L_0x007c:
            throw r8     // Catch:{ all -> 0x007f }
        L_0x007d:
            monitor-exit(r0)     // Catch:{ all -> 0x007f }
            return r2
        L_0x007f:
            r8 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x007f }
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: net.fxgear.fitnshop.a.e.b(java.lang.String):android.graphics.Bitmap");
    }

    /* access modifiers changed from: protected */
    public Bitmap a(BitmapFactory.Options options) {
        Bitmap bitmap = null;
        if (this.g != null && !this.g.isEmpty()) {
            synchronized (this.g) {
                Iterator<SoftReference<Bitmap>> it = this.g.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Bitmap bitmap2 = (Bitmap) it.next().get();
                    if (bitmap2 == null || !bitmap2.isMutable()) {
                        it.remove();
                    } else if (a(bitmap2, options)) {
                        it.remove();
                        bitmap = bitmap2;
                        break;
                    }
                }
            }
        }
        return bitmap;
    }

    /* access modifiers changed from: protected */
    public b b() {
        return this.f905b;
    }

    public void c() {
        if (this.c != null) {
            this.c.evictAll();
            if (h.f1164b.a()) {
                Log.d("ImageCache", "Memory cache cleared");
            }
        }
        synchronized (this.e) {
            this.f = true;
            if (this.f905b != null && !this.f905b.a()) {
                try {
                    this.f905b.c();
                    if (h.f1164b.a()) {
                        Log.d("ImageCache", "Disk cache cleared");
                    }
                } catch (IOException e2) {
                    Log.e("ImageCache", "clearCache - " + e2);
                }
                this.f905b = null;
                a();
            }
        }
    }

    public void d() {
        synchronized (this.e) {
            if (this.f905b != null) {
                try {
                    this.f905b.b();
                    if (h.f1164b.a()) {
                        Log.d("ImageCache", "Disk cache flushed");
                    }
                } catch (IOException e2) {
                    Log.e("ImageCache", "flush - " + e2);
                }
            }
        }
    }

    public void e() {
        synchronized (this.e) {
            if (this.f905b != null) {
                try {
                    if (!this.f905b.a()) {
                        this.f905b.close();
                        this.f905b = null;
                        if (h.f1164b.a()) {
                            Log.d("ImageCache", "Disk cache closed");
                        }
                    }
                } catch (IOException e2) {
                    Log.e("ImageCache", "close - " + e2);
                }
            }
        }
    }

    /* compiled from: ImageCache */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public int f907a = 5120;

        /* renamed from: b  reason: collision with root package name */
        public int f908b = 10485760;
        public File c;
        public Bitmap.CompressFormat d = e.f904a;
        public int e = 70;
        public boolean f = true;
        public boolean g = true;
        public boolean h = false;

        public a(Context context, String str) {
            this.c = e.a(context, str);
        }

        public void a(float f2) {
            if (f2 < 0.01f || f2 > 0.8f) {
                throw new IllegalArgumentException("setMemCacheSizePercent - percent must be between 0.01 and 0.8 (inclusive)");
            }
            this.f907a = Math.round((f2 * ((float) Runtime.getRuntime().maxMemory())) / 1024.0f);
        }
    }

    @TargetApi(19)
    private static boolean a(Bitmap bitmap, BitmapFactory.Options options) {
        if (!j.e()) {
            if (bitmap.getWidth() == options.outWidth && bitmap.getHeight() == options.outHeight && options.inSampleSize == 1) {
                return true;
            }
            return false;
        } else if ((options.outWidth / options.inSampleSize) * (options.outHeight / options.inSampleSize) * a(bitmap.getConfig()) <= bitmap.getAllocationByteCount()) {
            return true;
        } else {
            return false;
        }
    }

    private static int a(Bitmap.Config config) {
        if (config == Bitmap.Config.ARGB_8888) {
            return 4;
        }
        if (config == Bitmap.Config.RGB_565 || config == Bitmap.Config.ARGB_4444) {
            return 2;
        }
        return config == Bitmap.Config.ALPHA_8 ? 1 : 1;
    }

    public static File a(Context context, String str) {
        String path = (("mounted".equals(Environment.getExternalStorageState()) || !f()) ? a(context) : context.getCacheDir()).getPath();
        return new File(path + File.separator + str);
    }

    public static String c(String str) {
        try {
            MessageDigest instance = MessageDigest.getInstance("MD5");
            instance.update(str.getBytes());
            return a(instance.digest());
        } catch (NoSuchAlgorithmException unused) {
            return String.valueOf(str.hashCode());
        }
    }

    private static String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b2 : bArr) {
            String hexString = Integer.toHexString(b2 & 255);
            if (hexString.length() == 1) {
                sb.append('0');
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    @TargetApi(19)
    public static int a(BitmapDrawable bitmapDrawable) {
        Bitmap bitmap = bitmapDrawable.getBitmap();
        if (j.e()) {
            return bitmap.getAllocationByteCount();
        }
        if (j.d()) {
            return bitmap.getByteCount();
        }
        return bitmap.getRowBytes() * bitmap.getHeight();
    }

    @TargetApi(9)
    public static boolean f() {
        if (j.b()) {
            return Environment.isExternalStorageRemovable();
        }
        return true;
    }

    @TargetApi(8)
    public static File a(Context context) {
        File externalCacheDir;
        if (j.a() && (externalCacheDir = context.getExternalCacheDir()) != null) {
            return externalCacheDir;
        }
        return new File(Environment.getExternalStorageDirectory().getPath() + ("/Android/data/" + context.getPackageName() + "/cache/"));
    }

    @TargetApi(9)
    public static long a(File file) {
        return h.a(file);
    }

    private static b a(FragmentManager fragmentManager) {
        b bVar = (b) fragmentManager.findFragmentByTag("ImageCache");
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b();
        fragmentManager.beginTransaction().add(bVar2, "ImageCache").commitAllowingStateLoss();
        return bVar2;
    }

    /* compiled from: ImageCache */
    public static class b extends Fragment {

        /* renamed from: a  reason: collision with root package name */
        private Object f909a;

        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            setRetainInstance(true);
        }

        public void a(Object obj) {
            this.f909a = obj;
        }

        public Object a() {
            return this.f909a;
        }
    }
}
