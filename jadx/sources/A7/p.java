package A7;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import p219p7.AbstractC2807n;

/* JADX INFO: loaded from: classes2.dex */
final class p extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f196a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f197b = new m();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f198c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f199d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f200e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Exception f201f;

    p() {
    }

    private final void l() {
        AbstractC2807n.i(this.f198c, "Task is not yet complete");
    }

    private final void m() {
        if (this.f199d) {
            throw new CancellationException("Task is already canceled.");
        }
    }

    private final void n() {
        if (this.f198c) {
            throw a.a(this);
        }
    }

    private final void o() {
        synchronized (this.f196a) {
            try {
                if (this.f198c) {
                    this.f197b.b(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // A7.f
    public final f a(b bVar) {
        this.f197b.a(new k(h.f185a, bVar));
        o();
        return this;
    }

    @Override // A7.f
    public final f b(Executor executor, b bVar) {
        this.f197b.a(new k(executor, bVar));
        o();
        return this;
    }

    @Override // A7.f
    public final Exception c() {
        Exception exc;
        synchronized (this.f196a) {
            exc = this.f201f;
        }
        return exc;
    }

    @Override // A7.f
    public final Object d() {
        Object obj;
        synchronized (this.f196a) {
            try {
                l();
                m();
                Exception exc = this.f201f;
                if (exc != null) {
                    throw new e(exc);
                }
                obj = this.f200e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // A7.f
    public final boolean e() {
        return this.f199d;
    }

    @Override // A7.f
    public final boolean f() {
        boolean z10;
        synchronized (this.f196a) {
            z10 = this.f198c;
        }
        return z10;
    }

    @Override // A7.f
    public final boolean g() {
        boolean z10;
        synchronized (this.f196a) {
            try {
                z10 = false;
                if (this.f198c && !this.f199d && this.f201f == null) {
                    z10 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    public final void h(Exception exc) {
        AbstractC2807n.g(exc, "Exception must not be null");
        synchronized (this.f196a) {
            n();
            this.f198c = true;
            this.f201f = exc;
        }
        this.f197b.b(this);
    }

    public final void i(Object obj) {
        synchronized (this.f196a) {
            n();
            this.f198c = true;
            this.f200e = obj;
        }
        this.f197b.b(this);
    }

    public final boolean j(Exception exc) {
        AbstractC2807n.g(exc, "Exception must not be null");
        synchronized (this.f196a) {
            try {
                if (this.f198c) {
                    return false;
                }
                this.f198c = true;
                this.f201f = exc;
                this.f197b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean k(Object obj) {
        synchronized (this.f196a) {
            try {
                if (this.f198c) {
                    return false;
                }
                this.f198c = true;
                this.f200e = obj;
                this.f197b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
