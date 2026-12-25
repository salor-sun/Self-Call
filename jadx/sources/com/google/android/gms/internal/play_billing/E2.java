package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
final class E2 implements L2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final A2 f31496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Z2 f31497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f31498c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final T1 f31499d;

    private E2(Z2 z10, T1 t10, A2 a10) {
        this.f31497b = z10;
        this.f31499d = t10;
        this.f31496a = a10;
    }

    static E2 j(Z2 z10, T1 t10, A2 a10) {
        return new E2(z10, t10, a10);
    }

    @Override // com.google.android.gms.internal.play_billing.L2
    public final int a(Object obj) {
        int iHashCode = ((AbstractC2170c2) obj).zzc.hashCode();
        if (!this.f31498c) {
            return iHashCode;
        }
        android.support.v4.media.session.b.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.L2
    public final void b(Object obj) {
        ((AbstractC2170c2) obj).zzc.h();
        android.support.v4.media.session.b.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.L2
    public final void c(Object obj, InterfaceC2251r3 interfaceC2251r3) {
        android.support.v4.media.session.b.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.L2
    public final int d(Object obj) {
        int iB = ((AbstractC2170c2) obj).zzc.b();
        if (!this.f31498c) {
            return iB;
        }
        android.support.v4.media.session.b.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.L2
    public final Object e() {
        A2 a10 = this.f31496a;
        return a10 instanceof AbstractC2170c2 ? ((AbstractC2170c2) a10).u() : a10.c().z();
    }

    @Override // com.google.android.gms.internal.play_billing.L2
    public final void f(Object obj, Object obj2) {
        M2.u(this.f31497b, obj, obj2);
        if (this.f31498c) {
            M2.t(this.f31499d, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.L2
    public final boolean g(Object obj, Object obj2) {
        if (!((AbstractC2170c2) obj).zzc.equals(((AbstractC2170c2) obj2).zzc)) {
            return false;
        }
        if (!this.f31498c) {
            return true;
        }
        android.support.v4.media.session.b.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.L2
    public final boolean h(Object obj) {
        android.support.v4.media.session.b.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.L2
    public final void i(Object obj, byte[] bArr, int i10, int i11, C2264u1 c2264u1) {
        AbstractC2170c2 abstractC2170c2 = (AbstractC2170c2) obj;
        if (abstractC2170c2.zzc == C2159a3.c()) {
            abstractC2170c2.zzc = C2159a3.f();
        }
        android.support.v4.media.session.b.a(obj);
        throw null;
    }
}
