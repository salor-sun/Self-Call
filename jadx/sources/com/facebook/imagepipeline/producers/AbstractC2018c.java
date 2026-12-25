package com.facebook.imagepipeline.producers;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2018c implements InterfaceC2029n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f28899a = false;

    public static boolean e(int i10) {
        return (i10 & 1) == 1;
    }

    public static boolean f(int i10) {
        return !e(i10);
    }

    public static int l(boolean z10) {
        return z10 ? 1 : 0;
    }

    public static boolean m(int i10, int i11) {
        return (i10 & i11) != 0;
    }

    public static boolean n(int i10, int i11) {
        return (i10 & i11) == i11;
    }

    public static int o(int i10, int i11) {
        return i10 & (~i11);
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC2029n
    public synchronized void a(Throwable th) {
        if (this.f28899a) {
            return;
        }
        this.f28899a = true;
        try {
            h(th);
        } catch (Exception e10) {
            k(e10);
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC2029n
    public synchronized void b() {
        if (this.f28899a) {
            return;
        }
        this.f28899a = true;
        try {
            g();
        } catch (Exception e10) {
            k(e10);
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC2029n
    public synchronized void c(Object obj, int i10) {
        if (this.f28899a) {
            return;
        }
        this.f28899a = e(i10);
        try {
            i(obj, i10);
        } catch (Exception e10) {
            k(e10);
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC2029n
    public synchronized void d(float f10) {
        if (this.f28899a) {
            return;
        }
        try {
            j(f10);
        } catch (Exception e10) {
            k(e10);
        }
    }

    protected abstract void g();

    protected abstract void h(Throwable th);

    protected abstract void i(Object obj, int i10);

    protected abstract void j(float f10);

    protected void k(Exception exc) {
        p146k4.a.M(getClass(), "unhandled exception", exc);
    }
}
