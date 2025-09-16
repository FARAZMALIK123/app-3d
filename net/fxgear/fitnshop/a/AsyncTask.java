package net.fxgear.fitnshop.a;

import android.annotation.TargetApi;
import android.os.Handler;
import android.os.Message;
import android.os.Process;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: AsyncTask */
public abstract class AsyncTask<Params, Progress, Result> {

    /* renamed from: a  reason: collision with root package name */
    public static final Executor f857a = new ThreadPoolExecutor(5, 128, 1, TimeUnit.SECONDS, e, d, new ThreadPoolExecutor.DiscardOldestPolicy());

    /* renamed from: b  reason: collision with root package name */
    public static final Executor f858b;
    public static final Executor c = Executors.newFixedThreadPool(2, d);
    private static final ThreadFactory d = new ThreadFactory() {

        /* renamed from: a  reason: collision with root package name */
        private final AtomicInteger f859a = new AtomicInteger(1);

        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "AsyncTask #" + this.f859a.getAndIncrement());
        }
    };
    private static final BlockingQueue<Runnable> e = new LinkedBlockingQueue(10);
    private static final b f = new b();
    private static volatile Executor g = f858b;
    private final e<Params, Result> h = new e<Params, Result>() {
        public Result call() throws Exception {
            a.this.l.set(true);
            Process.setThreadPriority(10);
            return a.this.d(a.this.a((Params[]) this.f871b));
        }
    };
    private final FutureTask<Result> i = new FutureTask<Result>(this.h) {
        /* access modifiers changed from: protected */
        public void done() {
            try {
                a.this.c(get());
            } catch (InterruptedException e) {
                Log.w("AsyncTask", e);
            } catch (ExecutionException e2) {
                throw new RuntimeException("An error occured while executing doInBackground()", e2.getCause());
            } catch (CancellationException unused) {
                a.this.c(null);
            }
        }
    };
    private volatile d j = d.PENDING;
    private final AtomicBoolean k = new AtomicBoolean();
    /* access modifiers changed from: private */
    public final AtomicBoolean l = new AtomicBoolean();

    /* compiled from: AsyncTask */
    public enum d {
        PENDING,
        RUNNING,
        FINISHED
    }

    /* access modifiers changed from: protected */
    public abstract Result a(Params... paramsArr);

    /* access modifiers changed from: protected */
    public void a() {
    }

    /* access modifiers changed from: protected */
    public void a(Result result) {
    }

    /* access modifiers changed from: protected */
    public void b() {
    }

    /* access modifiers changed from: protected */
    public void b(Progress... progressArr) {
    }

    static {
        Executor executor;
        if (j.c()) {
            executor = new c();
        } else {
            executor = Executors.newSingleThreadExecutor(d);
        }
        f858b = executor;
    }

    @TargetApi(11)
    /* compiled from: AsyncTask */
    private static class c implements Executor {

        /* renamed from: a  reason: collision with root package name */
        final ArrayDeque<Runnable> f865a;

        /* renamed from: b  reason: collision with root package name */
        Runnable f866b;

        private c() {
            this.f865a = new ArrayDeque<>();
        }

        public synchronized void execute(final Runnable runnable) {
            this.f865a.offer(new Runnable() {
                public void run() {
                    try {
                        runnable.run();
                    } finally {
                        c.this.a();
                    }
                }
            });
            if (this.f866b == null) {
                a();
            }
        }

        /* access modifiers changed from: protected */
        public synchronized void a() {
            Runnable poll = this.f865a.poll();
            this.f866b = poll;
            if (poll != null) {
                a.f857a.execute(this.f866b);
            }
        }
    }

    /* access modifiers changed from: private */
    public void c(Result result) {
        if (!this.l.get()) {
            d(result);
        }
    }

    /* access modifiers changed from: private */
    public Result d(Result result) {
        f.obtainMessage(1, new C0028a(this, result)).sendToTarget();
        return result;
    }

    /* access modifiers changed from: protected */
    public void b(Result result) {
        b();
    }

    public final boolean c() {
        return this.k.get();
    }

    public final boolean a(boolean z) {
        this.k.set(true);
        return this.i.cancel(z);
    }

    public final a<Params, Progress, Result> c(Params... paramsArr) {
        return a(g, paramsArr);
    }

    public final a<Params, Progress, Result> a(Executor executor, Params... paramsArr) {
        if (this.j != d.PENDING) {
            switch (this.j) {
                case RUNNING:
                    throw new IllegalStateException("Cannot execute task: the task is already running.");
                case FINISHED:
                    throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
            }
        }
        this.j = d.RUNNING;
        a();
        this.h.f871b = paramsArr;
        executor.execute(this.i);
        return this;
    }

    /* access modifiers changed from: private */
    public void e(Result result) {
        if (c()) {
            b(result);
        } else {
            a(result);
        }
        this.j = d.FINISHED;
    }

    /* compiled from: AsyncTask */
    private static class b extends Handler {
        private b() {
        }

        public void handleMessage(Message message) {
            C0028a aVar = (C0028a) message.obj;
            switch (message.what) {
                case 1:
                    aVar.f863a.e(aVar.f864b[0]);
                    return;
                case 2:
                    aVar.f863a.b((Progress[]) aVar.f864b);
                    return;
                default:
                    return;
            }
        }
    }

    /* compiled from: AsyncTask */
    private static abstract class e<Params, Result> implements Callable<Result> {

        /* renamed from: b  reason: collision with root package name */
        Params[] f871b;

        private e() {
        }
    }

    /* renamed from: net.fxgear.fitnshop.a.a$a  reason: collision with other inner class name */
    /* compiled from: AsyncTask */
    private static class C0028a<Data> {

        /* renamed from: a  reason: collision with root package name */
        final a f863a;

        /* renamed from: b  reason: collision with root package name */
        final Data[] f864b;

        C0028a(a aVar, Data... dataArr) {
            this.f863a = aVar;
            this.f864b = dataArr;
        }
    }
}
