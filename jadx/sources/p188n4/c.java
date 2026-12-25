package p188n4;

import p146k4.a;

/* JADX INFO: loaded from: classes.dex */
public class c extends a {
    c(Object obj, h hVar, a.c cVar, Throwable th) {
        super(obj, hVar, cVar, th, true);
    }

    protected void finalize() throws Throwable {
        try {
            synchronized (this) {
                if (this.f39689q) {
                    super.finalize();
                    return;
                }
                Object objF = this.f39690r.f();
                a.K("FinalizerCloseableReference", "Finalized without closing: %x %x (type = %s)", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(this.f39690r)), objF == null ? null : objF.getClass().getName());
                this.f39690r.d();
                super.finalize();
            }
        } catch (Throwable th) {
            super.finalize();
            throw th;
        }
    }

    @Override // p188n4.a, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // p188n4.a
    /* JADX INFO: renamed from: j */
    public a clone() {
        return this;
    }
}
