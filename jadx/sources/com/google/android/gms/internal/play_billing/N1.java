package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
public abstract class N1 extends AbstractC2274w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object f31547a;

    /* synthetic */ N1(M1 m10) {
    }

    public static int v(A2 a10) {
        int iE = a10.e();
        return w(iE) + iE;
    }

    public static int w(int i10) {
        return (352 - (Integer.numberOfLeadingZeros(i10) * 9)) >>> 6;
    }

    public static int x(long j10) {
        return (640 - (Long.numberOfLeadingZeros(j10) * 9)) >>> 6;
    }

    public final void a() {
        if (b() > 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
        if (b() < 0) {
            throw new IllegalStateException("Wrote more data than expected.");
        }
    }

    public abstract int b();

    public abstract void c(byte b10);

    public abstract void d(int i10, boolean z10);

    abstract void e(byte[] bArr, int i10, int i11);

    public abstract void f(int i10, F1 f10);

    public abstract void g(F1 f10);

    public abstract void h(int i10, int i11);

    public abstract void i(int i10);

    public abstract void j(int i10, long j10);

    public abstract void k(long j10);

    public abstract void l(int i10, int i11);

    public abstract void m(int i10);

    public abstract void n(A2 a10);

    public abstract void o(int i10, String str);

    public abstract void p(String str);

    public abstract void q(int i10, int i11);

    public abstract void r(int i10, int i11);

    public abstract void s(int i10);

    public abstract void t(int i10, long j10);

    public abstract void u(long j10);
}
