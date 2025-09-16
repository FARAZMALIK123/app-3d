package net.fxgear.fitnshop.a;

import android.app.FragmentManager;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.util.Log;
import android.widget.ImageView;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import net.fxgear.fitnshop.a.e;

/* compiled from: ImageWorker */
public abstract class ImageWorker {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public e f912a;

    /* renamed from: b  reason: collision with root package name */
    private e.a f913b;
    protected boolean c = false;
    protected Resources d;
    private Bitmap e;
    private Bitmap f;
    private Bitmap g;
    private boolean h = true;
    /* access modifiers changed from: private */
    public boolean i = false;
    /* access modifiers changed from: private */
    public final Object j = new Object();
    /* access modifiers changed from: private */
    public boolean k = false;

    /* compiled from: ImageWorker */
    public interface e {
        void a(ImageView imageView);
    }

    /* access modifiers changed from: protected */
    public abstract Bitmap a(Object obj);

    protected h(Context context) {
        this.d = context.getResources();
    }

    public void a(Object obj, ImageView imageView) {
        a(obj, imageView, (e) null);
    }

    public void a(Object obj, ImageView imageView, e eVar) {
        if (obj != null && imageView != null) {
            BitmapDrawable bitmapDrawable = null;
            if (this.f912a != null) {
                bitmapDrawable = this.f912a.a(String.valueOf(obj));
            }
            if (bitmapDrawable != null) {
                imageView.setImageDrawable(bitmapDrawable);
                if (eVar != null) {
                    eVar.a(imageView);
                }
            } else if (b(obj, imageView)) {
                b bVar = new b(obj, imageView, false, eVar);
                imageView.setImageDrawable(new a(this.d, this.f, bVar));
                bVar.a(a.c, (Params[]) new Void[0]);
            }
        }
    }

    public void a(HashMap<String, Object> hashMap, net.fxgear.fitnshop.b bVar) {
        Bitmap bitmap;
        if (hashMap != null && bVar != null) {
            Iterator<String> it = hashMap.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                BitmapDrawable a2 = this.f912a.a(String.valueOf(hashMap.get(next)));
                if (!(a2 == null || (bitmap = a2.getBitmap()) == null || bitmap.isRecycled())) {
                    if (next.equals("key_logo_url") || next.equals("key_background_url")) {
                        bVar.a(next, bitmap);
                        it.remove();
                    } else {
                        Log.e("ImageWorker", "Unknown key.");
                    }
                }
            }
            if (!hashMap.isEmpty() && b(hashMap, bVar)) {
                d dVar = new d(hashMap, bVar);
                bVar.setCacheTask(dVar);
                if (hashMap.containsKey("key_background_url")) {
                    bVar.a("key_background_url", this.g);
                }
                dVar.a(a.c, (Params[]) new Void[0]);
            }
        }
    }

    private void e() {
        Log.d("ImageWorker", "recycleLoadingBitmap()+");
        if (this.e != null) {
            if (!this.e.isRecycled()) {
                this.e.recycle();
            }
            this.e = null;
        }
        if (this.f != null) {
            if (!this.f.isRecycled()) {
                this.f.recycle();
            }
            this.f = null;
        }
        if (this.g != null) {
            if (!this.g.isRecycled()) {
                this.g.recycle();
            }
            this.g = null;
        }
    }

    public void a(FragmentManager fragmentManager, e.a aVar) {
        this.f913b = aVar;
        this.f912a = e.a(fragmentManager, this.f913b);
        new c().c((Params[]) new Object[]{1});
    }

    public void a(boolean z) {
        this.i = z;
        b(false);
    }

    public void f() {
        this.k = false;
    }

    public boolean g() {
        return this.k;
    }

    /* access modifiers changed from: protected */
    public e h() {
        return this.f912a;
    }

    public static boolean b(Object obj, ImageView imageView) {
        b b2 = b(imageView);
        if (b2 == null || b2.d()) {
            return true;
        }
        Object a2 = b2.e;
        if (a2 != null && a2.equals(obj)) {
            return false;
        }
        b2.a(true);
        if (net.fxgear.fitnshop.h.f1164b.a()) {
            Log.d("ImageWorker", "cancelPotentialWork - cancelled work for " + obj);
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static b b(ImageView imageView) {
        if (imageView == null) {
            return null;
        }
        Drawable drawable = imageView.getDrawable();
        if (drawable instanceof a) {
            return ((a) drawable).a();
        }
        return null;
    }

    /* compiled from: ImageWorker */
    private class b extends a<Void, Void, BitmapDrawable> {
        /* access modifiers changed from: private */
        public Object e;
        private boolean f;
        private boolean g = false;
        private final WeakReference<ImageView> h;
        private e i;

        public b(Object obj, ImageView imageView, boolean z, e eVar) {
            this.e = obj;
            this.f = z;
            this.h = new WeakReference<>(imageView);
            this.i = eVar;
        }

        /* access modifiers changed from: protected */
        /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001c */
        /* JADX WARNING: Removed duplicated region for block: B:5:0x001c A[LOOP:0: B:5:0x001c->B:48:0x001c, LOOP_START, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public android.graphics.drawable.BitmapDrawable a(java.lang.Void... r4) {
            /*
                r3 = this;
                net.fxgear.fitnshop.g r4 = net.fxgear.fitnshop.h.f1164b
                boolean r4 = r4.a()
                if (r4 == 0) goto L_0x000f
                java.lang.String r4 = "ImageWorker"
                java.lang.String r0 = "doInBackground - starting work"
                android.util.Log.d(r4, r0)
            L_0x000f:
                java.lang.Object r4 = r3.e
                java.lang.String r4 = java.lang.String.valueOf(r4)
                net.fxgear.fitnshop.a.h r0 = net.fxgear.fitnshop.a.h.this
                java.lang.Object r0 = r0.j
                monitor-enter(r0)
            L_0x001c:
                net.fxgear.fitnshop.a.h r1 = net.fxgear.fitnshop.a.h.this     // Catch:{ all -> 0x00b6 }
                boolean r1 = r1.c     // Catch:{ all -> 0x00b6 }
                if (r1 == 0) goto L_0x0032
                boolean r1 = r3.c()     // Catch:{ all -> 0x00b6 }
                if (r1 != 0) goto L_0x0032
                net.fxgear.fitnshop.a.h r1 = net.fxgear.fitnshop.a.h.this     // Catch:{ InterruptedException -> 0x001c }
                java.lang.Object r1 = r1.j     // Catch:{ InterruptedException -> 0x001c }
                r1.wait()     // Catch:{ InterruptedException -> 0x001c }
                goto L_0x001c
            L_0x0032:
                monitor-exit(r0)     // Catch:{ all -> 0x00b6 }
                net.fxgear.fitnshop.a.h r0 = net.fxgear.fitnshop.a.h.this
                net.fxgear.fitnshop.a.e r0 = r0.f912a
                r1 = 0
                if (r0 == 0) goto L_0x005b
                boolean r0 = r3.c()
                if (r0 != 0) goto L_0x005b
                android.widget.ImageView r0 = r3.e()
                if (r0 == 0) goto L_0x005b
                net.fxgear.fitnshop.a.h r0 = net.fxgear.fitnshop.a.h.this
                boolean r0 = r0.i
                if (r0 != 0) goto L_0x005b
                net.fxgear.fitnshop.a.h r0 = net.fxgear.fitnshop.a.h.this
                net.fxgear.fitnshop.a.e r0 = r0.f912a
                android.graphics.Bitmap r0 = r0.b(r4)
                goto L_0x005c
            L_0x005b:
                r0 = r1
            L_0x005c:
                if (r0 != 0) goto L_0x007a
                boolean r2 = r3.c()
                if (r2 != 0) goto L_0x007a
                android.widget.ImageView r2 = r3.e()
                if (r2 == 0) goto L_0x007a
                net.fxgear.fitnshop.a.h r2 = net.fxgear.fitnshop.a.h.this
                boolean r2 = r2.i
                if (r2 != 0) goto L_0x007a
                net.fxgear.fitnshop.a.h r0 = net.fxgear.fitnshop.a.h.this
                java.lang.Object r2 = r3.e
                android.graphics.Bitmap r0 = r0.a((java.lang.Object) r2)
            L_0x007a:
                if (r0 == 0) goto L_0x00a6
                boolean r1 = net.fxgear.fitnshop.a.j.c()
                if (r1 == 0) goto L_0x008c
                android.graphics.drawable.BitmapDrawable r1 = new android.graphics.drawable.BitmapDrawable
                net.fxgear.fitnshop.a.h r2 = net.fxgear.fitnshop.a.h.this
                android.content.res.Resources r2 = r2.d
                r1.<init>(r2, r0)
                goto L_0x0095
            L_0x008c:
                net.fxgear.fitnshop.a.i r1 = new net.fxgear.fitnshop.a.i
                net.fxgear.fitnshop.a.h r2 = net.fxgear.fitnshop.a.h.this
                android.content.res.Resources r2 = r2.d
                r1.<init>(r2, r0)
            L_0x0095:
                net.fxgear.fitnshop.a.h r0 = net.fxgear.fitnshop.a.h.this
                net.fxgear.fitnshop.a.e r0 = r0.f912a
                if (r0 == 0) goto L_0x00a6
                net.fxgear.fitnshop.a.h r0 = net.fxgear.fitnshop.a.h.this
                net.fxgear.fitnshop.a.e r0 = r0.f912a
                r0.a((java.lang.String) r4, (android.graphics.drawable.BitmapDrawable) r1)
            L_0x00a6:
                net.fxgear.fitnshop.g r4 = net.fxgear.fitnshop.h.f1164b
                boolean r4 = r4.a()
                if (r4 == 0) goto L_0x00b5
                java.lang.String r4 = "ImageWorker"
                java.lang.String r0 = "doInBackground - finished work"
                android.util.Log.d(r4, r0)
            L_0x00b5:
                return r1
            L_0x00b6:
                r4 = move-exception
                monitor-exit(r0)     // Catch:{ all -> 0x00b6 }
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: net.fxgear.fitnshop.a.h.b.a(java.lang.Void[]):android.graphics.drawable.BitmapDrawable");
        }

        /* access modifiers changed from: protected */
        public void a(BitmapDrawable bitmapDrawable) {
            if (c() || h.this.i) {
                this.g = true;
                if (!h.this.k) {
                    boolean unused = h.this.k = true;
                }
                bitmapDrawable = null;
            }
            ImageView e2 = e();
            if (!(bitmapDrawable == null || e2 == null)) {
                if (net.fxgear.fitnshop.h.f1164b.a()) {
                    Log.d("ImageWorker", "onPostExecute - setting bitmap");
                }
                h.this.a(e2, (Drawable) bitmapDrawable, this.f);
                if (this.i != null) {
                    this.i.a(e2);
                }
            }
            this.i = null;
        }

        /* access modifiers changed from: protected */
        public void b(BitmapDrawable bitmapDrawable) {
            super.b(bitmapDrawable);
            this.i = null;
            synchronized (h.this.j) {
                h.this.j.notifyAll();
            }
        }

        /* access modifiers changed from: private */
        public boolean d() {
            return this.g;
        }

        private ImageView e() {
            ImageView imageView = (ImageView) this.h.get();
            if (this == h.b(imageView)) {
                return imageView;
            }
            return null;
        }
    }

    public static boolean b(HashMap<String, Object> hashMap, net.fxgear.fitnshop.b bVar) {
        boolean z;
        d b2 = b(bVar);
        if (hashMap == null || b2 == null || b2.d()) {
            return true;
        }
        HashMap b3 = b2.f;
        if (b3 != null) {
            Iterator<String> it = hashMap.keySet().iterator();
            while (true) {
                if (it != null && it.hasNext()) {
                    if (!b3.containsValue(hashMap.get(it.next()))) {
                        z = false;
                        break;
                    }
                } else {
                    z = true;
                }
            }
            z = true;
            if (z) {
                Log.e("ImageWorker", "cancelPotentialWork(), return false");
                return false;
            }
        }
        b2.a(true);
        return true;
    }

    /* access modifiers changed from: private */
    public static d b(net.fxgear.fitnshop.b bVar) {
        Object cacheTask;
        if (bVar == null || (cacheTask = bVar.getCacheTask()) == null || !(cacheTask instanceof d)) {
            return null;
        }
        return (d) cacheTask;
    }

    /* compiled from: ImageWorker */
    private class d extends a<Void, Void, Boolean> {
        private boolean e = false;
        /* access modifiers changed from: private */
        public HashMap<String, Object> f;
        private HashMap<String, BitmapDrawable> g;
        private final WeakReference<net.fxgear.fitnshop.b> h;

        public d(HashMap<String, Object> hashMap, net.fxgear.fitnshop.b bVar) {
            this.f = hashMap;
            this.h = new WeakReference<>(bVar);
        }

        /* access modifiers changed from: protected */
        /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0016 */
        /* JADX WARNING: Removed duplicated region for block: B:5:0x0016 A[LOOP:0: B:5:0x0016->B:52:0x0016, LOOP_START, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.lang.Boolean a(java.lang.Void... r6) {
            /*
                r5 = this;
                net.fxgear.fitnshop.g r6 = net.fxgear.fitnshop.h.f1164b
                boolean r6 = r6.a()
                if (r6 == 0) goto L_0x000f
                java.lang.String r6 = "ImageWorker"
                java.lang.String r0 = "doInBackground - starting work"
                android.util.Log.d(r6, r0)
            L_0x000f:
                net.fxgear.fitnshop.a.h r6 = net.fxgear.fitnshop.a.h.this
                java.lang.Object r6 = r6.j
                monitor-enter(r6)
            L_0x0016:
                net.fxgear.fitnshop.a.h r0 = net.fxgear.fitnshop.a.h.this     // Catch:{ all -> 0x00df }
                boolean r0 = r0.c     // Catch:{ all -> 0x00df }
                if (r0 == 0) goto L_0x002c
                boolean r0 = r5.c()     // Catch:{ all -> 0x00df }
                if (r0 != 0) goto L_0x002c
                net.fxgear.fitnshop.a.h r0 = net.fxgear.fitnshop.a.h.this     // Catch:{ InterruptedException -> 0x0016 }
                java.lang.Object r0 = r0.j     // Catch:{ InterruptedException -> 0x0016 }
                r0.wait()     // Catch:{ InterruptedException -> 0x0016 }
                goto L_0x0016
            L_0x002c:
                monitor-exit(r6)     // Catch:{ all -> 0x00df }
                java.util.HashMap r6 = new java.util.HashMap
                r6.<init>()
                r5.g = r6
                java.util.HashMap<java.lang.String, java.lang.Object> r6 = r5.f
                java.util.Set r6 = r6.keySet()
                java.util.Iterator r6 = r6.iterator()
            L_0x003e:
                r0 = 0
                boolean r1 = r6.hasNext()
                if (r1 == 0) goto L_0x00ca
                java.lang.Object r1 = r6.next()
                java.lang.String r1 = (java.lang.String) r1
                java.util.HashMap<java.lang.String, java.lang.Object> r2 = r5.f
                java.lang.Object r2 = r2.get(r1)
                java.lang.String r3 = java.lang.String.valueOf(r2)
                net.fxgear.fitnshop.a.h r4 = net.fxgear.fitnshop.a.h.this
                net.fxgear.fitnshop.a.e r4 = r4.f912a
                if (r4 == 0) goto L_0x007b
                boolean r4 = r5.c()
                if (r4 != 0) goto L_0x007b
                net.fxgear.fitnshop.b r4 = r5.e()
                if (r4 == 0) goto L_0x007b
                net.fxgear.fitnshop.a.h r4 = net.fxgear.fitnshop.a.h.this
                boolean r4 = r4.i
                if (r4 != 0) goto L_0x007b
                net.fxgear.fitnshop.a.h r0 = net.fxgear.fitnshop.a.h.this
                net.fxgear.fitnshop.a.e r0 = r0.f912a
                android.graphics.Bitmap r0 = r0.b(r3)
            L_0x007b:
                if (r0 != 0) goto L_0x0097
                boolean r4 = r5.c()
                if (r4 != 0) goto L_0x0097
                net.fxgear.fitnshop.b r4 = r5.e()
                if (r4 == 0) goto L_0x0097
                net.fxgear.fitnshop.a.h r4 = net.fxgear.fitnshop.a.h.this
                boolean r4 = r4.i
                if (r4 != 0) goto L_0x0097
                net.fxgear.fitnshop.a.h r0 = net.fxgear.fitnshop.a.h.this
                android.graphics.Bitmap r0 = r0.a((java.lang.Object) r2)
            L_0x0097:
                if (r0 == 0) goto L_0x003e
                boolean r2 = net.fxgear.fitnshop.a.j.c()
                if (r2 == 0) goto L_0x00a9
                android.graphics.drawable.BitmapDrawable r2 = new android.graphics.drawable.BitmapDrawable
                net.fxgear.fitnshop.a.h r4 = net.fxgear.fitnshop.a.h.this
                android.content.res.Resources r4 = r4.d
                r2.<init>(r4, r0)
                goto L_0x00b2
            L_0x00a9:
                net.fxgear.fitnshop.a.i r2 = new net.fxgear.fitnshop.a.i
                net.fxgear.fitnshop.a.h r4 = net.fxgear.fitnshop.a.h.this
                android.content.res.Resources r4 = r4.d
                r2.<init>(r4, r0)
            L_0x00b2:
                net.fxgear.fitnshop.a.h r0 = net.fxgear.fitnshop.a.h.this
                net.fxgear.fitnshop.a.e r0 = r0.f912a
                if (r0 == 0) goto L_0x00c3
                net.fxgear.fitnshop.a.h r0 = net.fxgear.fitnshop.a.h.this
                net.fxgear.fitnshop.a.e r0 = r0.f912a
                r0.a((java.lang.String) r3, (android.graphics.drawable.BitmapDrawable) r2)
            L_0x00c3:
                java.util.HashMap<java.lang.String, android.graphics.drawable.BitmapDrawable> r0 = r5.g
                r0.put(r1, r2)
                goto L_0x003e
            L_0x00ca:
                net.fxgear.fitnshop.g r6 = net.fxgear.fitnshop.h.f1164b
                boolean r6 = r6.a()
                if (r6 == 0) goto L_0x00d9
                java.lang.String r6 = "ImageWorker"
                java.lang.String r0 = "doInBackground - finished work"
                android.util.Log.d(r6, r0)
            L_0x00d9:
                r6 = 1
                java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
                return r6
            L_0x00df:
                r0 = move-exception
                monitor-exit(r6)     // Catch:{ all -> 0x00df }
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: net.fxgear.fitnshop.a.h.d.a(java.lang.Void[]):java.lang.Boolean");
        }

        /* access modifiers changed from: protected */
        public void a(Boolean bool) {
            if (c() || h.this.i) {
                this.e = true;
                if (!h.this.k) {
                    boolean unused = h.this.k = true;
                }
                bool = null;
            }
            net.fxgear.fitnshop.b e2 = e();
            if (e2 != null) {
                e2.setCacheTask((Object) null);
                if (bool != null && bool.booleanValue()) {
                    if (net.fxgear.fitnshop.h.f1164b.a()) {
                        Log.d("ImageWorker", "onPostExecute - setting bitmap");
                    }
                    for (String next : this.g.keySet()) {
                        Bitmap bitmap = this.g.get(next).getBitmap();
                        if (bitmap != null && !bitmap.isRecycled()) {
                            if (next.equals("key_logo_url") || next.equals("key_background_url")) {
                                e2.a(next, bitmap);
                            } else {
                                Log.e("ImageWorker", "Unknown key.");
                            }
                        }
                    }
                }
            }
        }

        /* access modifiers changed from: protected */
        public void b(Boolean bool) {
            super.b(bool);
            net.fxgear.fitnshop.b e2 = e();
            if (e2 != null) {
                e2.setCacheTask((Object) null);
            }
            synchronized (h.this.j) {
                h.this.j.notifyAll();
            }
        }

        /* access modifiers changed from: private */
        public boolean d() {
            return this.e;
        }

        private net.fxgear.fitnshop.b e() {
            net.fxgear.fitnshop.b bVar = (net.fxgear.fitnshop.b) this.h.get();
            if (equals(h.b(bVar))) {
                return bVar;
            }
            return null;
        }
    }

    /* compiled from: ImageWorker */
    private static class a extends BitmapDrawable {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<b> f914a;

        public a(Resources resources, Bitmap bitmap, b bVar) {
            super(resources, bitmap);
            this.f914a = new WeakReference<>(bVar);
        }

        public b a() {
            return (b) this.f914a.get();
        }
    }

    /* access modifiers changed from: private */
    public void a(ImageView imageView, Drawable drawable, boolean z) {
        if (this.h) {
            TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{new ColorDrawable(17170445), drawable});
            Bitmap c2 = c(z);
            if (c2 != null) {
                imageView.setBackground(new BitmapDrawable(this.d, c2));
            }
            imageView.setImageDrawable(transitionDrawable);
            transitionDrawable.startTransition(200);
            return;
        }
        imageView.setImageDrawable(drawable);
    }

    private Bitmap c(boolean z) {
        return z ? this.e : this.f;
    }

    public void b(boolean z) {
        synchronized (this.j) {
            this.c = z;
            if (!this.c) {
                this.j.notifyAll();
            }
        }
    }

    /* compiled from: ImageWorker */
    protected class c extends a<Object, Void, Void> {
        protected c() {
        }

        /* access modifiers changed from: protected */
        /* renamed from: d */
        public Void a(Object... objArr) {
            switch (objArr[0].intValue()) {
                case 0:
                    h.this.b();
                    return null;
                case 1:
                    h.this.a();
                    return null;
                case 2:
                    h.this.c();
                    return null;
                case 3:
                    h.this.d();
                    return null;
                default:
                    return null;
            }
        }
    }

    /* access modifiers changed from: protected */
    public void a() {
        if (this.f912a != null) {
            this.f912a.a();
        }
    }

    /* access modifiers changed from: protected */
    public void b() {
        if (this.f912a != null) {
            this.f912a.c();
        }
    }

    /* access modifiers changed from: protected */
    public void c() {
        if (this.f912a != null) {
            this.f912a.d();
        }
    }

    /* access modifiers changed from: protected */
    public void d() {
        if (this.f912a != null) {
            this.f912a.e();
            this.f912a = null;
        }
    }

    public void i() {
        new c().c((Params[]) new Object[]{2});
    }

    public void j() {
        e();
        new c().c((Params[]) new Object[]{3});
    }
}
