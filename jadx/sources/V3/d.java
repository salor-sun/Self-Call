package V3;

import F3.q;
import Z3.l;
import android.graphics.drawable.Drawable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public class d implements b, e {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final a f17646A = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f17647q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f17648r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f17649s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final a f17650t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Object f17651u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private c f17652v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f17653w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f17654x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f17655y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private q f17656z;

    static class a {
        a() {
        }

        void a(Object obj) {
            obj.notifyAll();
        }

        void b(Object obj, long j10) throws InterruptedException {
            obj.wait(j10);
        }
    }

    public d(int i10, int i11) {
        this(i10, i11, true, f17646A);
    }

    private synchronized Object p(Long l10) {
        try {
            if (this.f17649s && !isDone()) {
                l.a();
            }
            if (this.f17653w) {
                throw new CancellationException();
            }
            if (this.f17655y) {
                throw new ExecutionException(this.f17656z);
            }
            if (this.f17654x) {
                return this.f17651u;
            }
            if (l10 == null) {
                this.f17650t.b(this, 0L);
            } else if (l10.longValue() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jLongValue = l10.longValue() + jCurrentTimeMillis;
                while (!isDone() && jCurrentTimeMillis < jLongValue) {
                    this.f17650t.b(this, jLongValue - jCurrentTimeMillis);
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            if (this.f17655y) {
                throw new ExecutionException(this.f17656z);
            }
            if (this.f17653w) {
                throw new CancellationException();
            }
            if (!this.f17654x) {
                throw new TimeoutException();
            }
            return this.f17651u;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // W3.d
    public synchronized c b() {
        return this.f17652v;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        synchronized (this) {
            try {
                if (isDone()) {
                    return false;
                }
                this.f17653w = true;
                this.f17650t.a(this);
                c cVar = null;
                if (z10) {
                    c cVar2 = this.f17652v;
                    this.f17652v = null;
                    cVar = cVar2;
                }
                if (cVar != null) {
                    cVar.clear();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // W3.d
    public void e(W3.c cVar) {
        cVar.c(this.f17647q, this.f17648r);
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        try {
            return p(null);
        } catch (TimeoutException e10) {
            throw new AssertionError(e10);
        }
    }

    @Override // V3.e
    public synchronized boolean i(q qVar, Object obj, W3.d dVar, boolean z10) {
        this.f17655y = true;
        this.f17656z = qVar;
        this.f17650t.a(this);
        return false;
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isCancelled() {
        return this.f17653w;
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isDone() {
        return this.f17653w || this.f17654x || this.f17655y;
    }

    @Override // W3.d
    public synchronized void j(Drawable drawable) {
    }

    @Override // W3.d
    public synchronized void k(Object obj, X3.b bVar) {
    }

    @Override // W3.d
    public synchronized void m(c cVar) {
        this.f17652v = cVar;
    }

    @Override // V3.e
    public synchronized boolean n(Object obj, Object obj2, W3.d dVar, D3.a aVar, boolean z10) {
        this.f17654x = true;
        this.f17651u = obj;
        this.f17650t.a(this);
        return false;
    }

    public String toString() {
        c cVar;
        String str;
        String str2 = super.toString() + "[status=";
        synchronized (this) {
            try {
                cVar = null;
                if (this.f17653w) {
                    str = "CANCELLED";
                } else if (this.f17655y) {
                    str = "FAILURE";
                } else if (this.f17654x) {
                    str = "SUCCESS";
                } else {
                    str = "PENDING";
                    cVar = this.f17652v;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (cVar == null) {
            return str2 + str + "]";
        }
        return str2 + str + ", request=[" + cVar + "]]";
    }

    d(int i10, int i11, boolean z10, a aVar) {
        this.f17647q = i10;
        this.f17648r = i11;
        this.f17649s = z10;
        this.f17650t = aVar;
    }

    @Override // java.util.concurrent.Future
    public Object get(long j10, TimeUnit timeUnit) {
        return p(Long.valueOf(timeUnit.toMillis(j10)));
    }

    @Override // S3.l
    public void a() {
    }

    @Override // S3.l
    public void c() {
    }

    @Override // S3.l
    public void d() {
    }

    @Override // W3.d
    public void f(Drawable drawable) {
    }

    @Override // W3.d
    public void g(Drawable drawable) {
    }

    @Override // W3.d
    public void h(W3.c cVar) {
    }
}
