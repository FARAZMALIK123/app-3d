package net.fxgear.fitnshop.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import android.widget.ImageView;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import net.fxgear.fitnshop.a.c;

/* compiled from: FXImageCache */
public class FXImageCache {

    /* renamed from: a  reason: collision with root package name */
    public static final String f888a = "d";
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final String f889b;
    /* access modifiers changed from: private */
    public Context c;
    /* access modifiers changed from: private */
    public Handler d;
    private HandlerThread e;
    private HashMap<String, C0031d> f;
    private Object g = new Object();
    private int h;
    private long i;
    private int j;
    private c k;
    private Bitmap l = null;
    private final int m = 1;
    private final int n = 2;
    private Handler.Callback o = new Handler.Callback() {
        public boolean handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    Object obj = message.obj;
                    if (obj == null || !(obj instanceof c)) {
                        return false;
                    }
                    d.this.b((c) obj);
                    return false;
                case 2:
                    if (d.this.e()) {
                        return false;
                    }
                    d.this.f();
                    return false;
                default:
                    return false;
            }
        }
    };
    private Handler p = new Handler();

    /* compiled from: FXImageCache */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final long f898a = ((long) Math.round(((float) Runtime.getRuntime().maxMemory()) * 0.1f));

        /* renamed from: b  reason: collision with root package name */
        public c.a f899b = new c.a();
        public int c = 30;
        public long d = f898a;
        public int e = 3;
    }

    /* renamed from: net.fxgear.fitnshop.a.d$d  reason: collision with other inner class name */
    /* compiled from: FXImageCache */
    private class C0031d {

        /* renamed from: a  reason: collision with root package name */
        String f902a;

        /* renamed from: b  reason: collision with root package name */
        long f903b;
        BitmapDrawable c;

        C0031d(String str, long j, BitmapDrawable bitmapDrawable) {
            this.f902a = str;
            this.f903b = j;
            this.c = bitmapDrawable;
        }
    }

    /* compiled from: FXImageCache */
    private class c {

        /* renamed from: a  reason: collision with root package name */
        String f900a;

        /* renamed from: b  reason: collision with root package name */
        WeakReference<ImageView> f901b;
        Runnable c;
        int d = Integer.MAX_VALUE;
        int e = Integer.MAX_VALUE;
        boolean f = false;
        int g = 0;

        c(String str, ImageView imageView, Runnable runnable) {
            this.f900a = str;
            this.f901b = new WeakReference<>(imageView);
            this.c = runnable;
        }
    }

    /* compiled from: FXImageCache */
    private class a extends BitmapDrawable {

        /* renamed from: a  reason: collision with root package name */
        c f896a;

        a(Bitmap bitmap) {
            super(d.this.c.getResources(), bitmap);
        }
    }

    public d(Context context, String str, b bVar) {
        this.f889b = f888a + "_" + str;
        this.c = context.getApplicationContext();
        if (bVar == null) {
            this.h = 30;
            this.i = b.f898a;
            this.j = 3;
            this.k = new c(context, str);
        } else {
            this.h = bVar.c;
            this.i = bVar.d;
            this.j = bVar.e;
            this.k = new c(context, str, bVar.f899b);
        }
        this.e = new HandlerThread(this.f889b);
        this.e.start();
        this.d = new Handler(this.e.getLooper(), this.o);
        this.f = new HashMap<>();
    }

    public void a() {
        Log.d(this.f889b, "Pause()+");
        if (this.d != null) {
            this.d.removeMessages(1);
            this.d.removeMessages(2);
        }
    }

    public void b() {
        Log.d(this.f889b, "Destroy()+");
        if (this.p != null) {
            this.p.removeCallbacksAndMessages((Object) null);
            this.p = null;
        }
        if (this.d != null) {
            this.d.removeCallbacksAndMessages((Object) null);
            this.d = null;
        }
        if (this.e != null) {
            this.e.quitSafely();
            this.e = null;
        }
        if (this.k != null) {
            this.k.a();
        }
        if (this.f != null) {
            this.f.clear();
            this.f = null;
        }
        if (this.l != null) {
            if (!this.l.isRecycled()) {
                this.l.recycle();
            }
            this.l = null;
        }
    }

    public void a(ImageView imageView, String str, Runnable runnable) {
        a(imageView, str, Integer.MAX_VALUE, Integer.MAX_VALUE, runnable);
    }

    public void a(ImageView imageView, String str, int i2, int i3, Runnable runnable) {
        BitmapDrawable bitmapDrawable;
        if (imageView == null) {
            Log.e(this.f889b, "ERROR :: Image view is null.");
        } else if (str == null || str.isEmpty() || str.equalsIgnoreCase("null")) {
            Log.w(this.f889b, "WRANING :: Image URL is invalid.");
            a(imageView);
            imageView.setImageBitmap(this.l);
        } else {
            if (this.f == null || !this.f.containsKey(str)) {
                bitmapDrawable = null;
            } else {
                C0031d dVar = this.f.get(str);
                dVar.f903b = System.currentTimeMillis();
                bitmapDrawable = dVar.c;
            }
            if (bitmapDrawable != null) {
                Log.i(this.f889b, "Hit Image cache.");
                a(imageView, bitmapDrawable, runnable);
            } else if (a(str, imageView)) {
                a aVar = new a(this.l);
                aVar.f896a = new c(str, imageView, runnable);
                aVar.f896a.d = i2;
                aVar.f896a.e = i3;
                a(imageView, (BitmapDrawable) aVar, (Runnable) null);
                a(aVar.f896a);
            }
        }
    }

    private void a(ImageView imageView) {
        Drawable drawable;
        c cVar;
        if (imageView != null && (drawable = imageView.getDrawable()) != null && (drawable instanceof a) && (cVar = ((a) drawable).f896a) != null) {
            cVar.f = true;
        }
    }

    private boolean a(String str, ImageView imageView) {
        Drawable drawable;
        if (!(str == null || imageView == null || (drawable = imageView.getDrawable()) == null || !(drawable instanceof a))) {
            c cVar = ((a) drawable).f896a;
            if (cVar == null) {
                Log.i(this.f889b, "worker is null.");
            } else if (cVar.f900a.equals(str)) {
                return false;
            } else {
                cVar.f = true;
            }
        }
        return true;
    }

    private void a(final c cVar) {
        this.p.post(new Runnable() {
            public void run() {
                if (d.this.d != null) {
                    d.this.d.obtainMessage(1, cVar).sendToTarget();
                }
            }
        });
    }

    /* access modifiers changed from: private */
    public void b(final c cVar) {
        String str;
        if (cVar == null) {
            Log.e(this.f889b, "ERROR :: doCachingProcess, wrong param.");
            return;
        }
        String str2 = this.f889b;
        Log.e(str2, "doCachingProcess()+, key : " + cVar.f900a);
        cVar.g = cVar.g + 1;
        if (cVar.g > this.j && this.j != 0) {
            Log.w(this.f889b, "[WARNING] :: Over try_caching_count.");
        } else if (cVar.f || c()) {
            Log.d(this.f889b, "Cancel cache process.");
        } else if (cVar.f900a != null) {
            if (a(cVar.f900a)) {
                str = cVar.f900a;
            } else if (this.k != null) {
                str = this.k.a(cVar.f900a);
            } else {
                Log.e(this.f889b, "ERROR :: DiskCache is null.");
                return;
            }
            if (cVar.f || c()) {
                Log.d(this.f889b, "Cancel cache process.");
            } else if (str == null || str.isEmpty()) {
                Log.e(f888a, "ERROR :: Fail to download image. File path is invalid");
                a(cVar);
            } else if (cVar.f901b.get() != null) {
                File file = new File(str);
                if (!file.exists()) {
                    Log.e(this.f889b, "ERROR :: Cache file not exists.");
                    a(cVar);
                } else if (file.length() == 0) {
                    Log.e(this.f889b, "ERROR :: Cache file size is 0.");
                    file.delete();
                    a(cVar);
                } else {
                    Bitmap a2 = a(str, cVar.d, cVar.e);
                    if (a2 == null || this.c == null) {
                        Log.e(this.f889b, "ERROR :: Fail to load bitmap.");
                        return;
                    }
                    final BitmapDrawable bitmapDrawable = new BitmapDrawable(this.c.getResources(), a2);
                    if (this.p != null) {
                        a(cVar.f900a, bitmapDrawable);
                        this.p.post(new Runnable() {
                            public void run() {
                                Drawable drawable;
                                Runnable runnable = cVar.c;
                                ImageView imageView = (ImageView) cVar.f901b.get();
                                if (imageView != null && (drawable = imageView.getDrawable()) != null && (drawable instanceof a) && ((a) drawable).f896a.f900a.equals(cVar.f900a)) {
                                    if (cVar.f) {
                                        Log.d(d.this.f889b, "Cancel cache process on main thread.");
                                    } else {
                                        d.this.a(imageView, bitmapDrawable, runnable);
                                    }
                                }
                            }
                        });
                    }
                }
            } else {
                Log.w(this.f889b, "WARNING :: Lose image view reference.");
            }
        } else {
            Log.e(this.f889b, "ERROR :: Key is null.");
        }
    }

    private boolean a(String str) {
        File file = new File(str);
        return file.exists() && file.isFile();
    }

    private boolean c() {
        return Thread.currentThread().isInterrupted();
    }

    private void a(String str, BitmapDrawable bitmapDrawable) {
        synchronized (this.g) {
            if (str == null || bitmapDrawable == null) {
                Log.e(f888a, "ERROR :: wrong param");
                return;
            }
            if (this.f.containsKey(str)) {
                this.f.remove(str);
            }
            this.f.put(str, new C0031d(str, System.currentTimeMillis(), bitmapDrawable));
            d();
        }
    }

    /* access modifiers changed from: private */
    public void a(ImageView imageView, BitmapDrawable bitmapDrawable, Runnable runnable) {
        if (imageView == null || bitmapDrawable == null) {
            Log.d(this.f889b, "WARNING :: wrong param.");
            return;
        }
        imageView.setImageDrawable(bitmapDrawable);
        if (runnable != null) {
            runnable.run();
        }
    }

    private Bitmap a(String str, int i2, int i3) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        if (i2 > 0 && i3 > 0) {
            options.inSampleSize = a(options, i2, i3);
        }
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(str, options);
    }

    private int a(BitmapFactory.Options options, int i2, int i3) {
        int i4 = options.outHeight;
        int i5 = options.outWidth;
        int i6 = 1;
        if (i4 > i3 || i5 > i2) {
            int i7 = i4 / 2;
            int i8 = i5 / 2;
            while (i7 / i6 > i3 && i8 / i6 > i2) {
                i6 *= 2;
            }
        }
        return i6;
    }

    private long a(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        if (Build.VERSION.SDK_INT < 12) {
            return (long) (bitmap.getRowBytes() * bitmap.getHeight());
        }
        return (long) bitmap.getByteCount();
    }

    private long a(BitmapDrawable bitmapDrawable) {
        if (bitmapDrawable != null) {
            return a(bitmapDrawable.getBitmap());
        }
        return 0;
    }

    private void d() {
        if (this.d != null) {
            this.d.removeMessages(2);
            this.d.sendEmptyMessage(2);
        }
    }

    /* access modifiers changed from: private */
    public boolean e() {
        if (this.f == null) {
            return true;
        }
        if (this.h < this.f.size()) {
            Log.d(this.f889b, "Overflow cache size");
            return false;
        }
        long j2 = 0;
        for (String str : this.f.keySet()) {
            j2 += a(this.f.get(str).c);
            if (j2 > this.i) {
                Log.d(this.f889b, "Overflow memory size");
                return false;
            }
        }
        return true;
    }

    private long a(ArrayList<C0031d> arrayList) {
        long j2 = 0;
        if (arrayList != null) {
            Iterator<C0031d> it = arrayList.iterator();
            while (it.hasNext()) {
                j2 += a(it.next().c);
            }
        }
        return j2;
    }

    /* access modifiers changed from: private */
    public void f() {
        Log.i(this.f889b, "RemoveOldMemoryCache()+");
        synchronized (this.g) {
            if (this.f != null) {
                ArrayList arrayList = new ArrayList();
                for (String str : this.f.keySet()) {
                    arrayList.add(this.f.get(str));
                }
                if (!arrayList.isEmpty()) {
                    Collections.sort(arrayList, new Comparator<C0031d>() {
                        /* renamed from: a */
                        public int compare(C0031d dVar, C0031d dVar2) {
                            if (dVar.f903b > dVar2.f903b) {
                                return 1;
                            }
                            return dVar.f903b < dVar2.f903b ? -1 : 0;
                        }
                    });
                }
                while (true) {
                    if (arrayList.size() <= this.h / 2 && a((ArrayList<C0031d>) arrayList) <= this.i / 2) {
                        break;
                    }
                    C0031d dVar = (C0031d) arrayList.get(0);
                    arrayList.remove(dVar);
                    this.f.remove(dVar.f902a);
                }
            }
        }
    }
}
