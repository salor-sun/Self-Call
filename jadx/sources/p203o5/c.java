package p203o5;

import p020b5.e;

/* JADX INFO: loaded from: classes.dex */
public class c extends h {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private e f40394t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f40395u;

    public c(e eVar, boolean z10) {
        this.f40394t = eVar;
        this.f40395u = z10;
    }

    public synchronized p020b5.c T() {
        e eVar;
        eVar = this.f40394t;
        return eVar == null ? null : eVar.d();
    }

    @Override // p203o5.a, p203o5.e
    public boolean T0() {
        return this.f40395u;
    }

    public synchronized e U() {
        return this.f40394t;
    }

    @Override // p203o5.e, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            try {
                e eVar = this.f40394t;
                if (eVar == null) {
                    return;
                }
                this.f40394t = null;
                eVar.a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p203o5.e, p203o5.m
    public synchronized int getHeight() {
        e eVar;
        eVar = this.f40394t;
        return eVar == null ? 0 : eVar.d().getHeight();
    }

    @Override // p203o5.e, p203o5.m
    public synchronized int getWidth() {
        e eVar;
        eVar = this.f40394t;
        return eVar == null ? 0 : eVar.d().getWidth();
    }

    @Override // p203o5.e
    public synchronized boolean isClosed() {
        return this.f40394t == null;
    }

    @Override // p203o5.e
    public synchronized int k() {
        e eVar;
        eVar = this.f40394t;
        return eVar == null ? 0 : eVar.d().k();
    }
}
