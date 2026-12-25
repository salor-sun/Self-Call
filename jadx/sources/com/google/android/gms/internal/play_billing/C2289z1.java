package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.z1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C2289z1 extends C1 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final byte[] f31841s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f31842t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f31843u;

    C2289z1(byte[] bArr, int i10, int i11) {
        super(null);
        F1.q(i10, i10 + i11, bArr.length);
        this.f31841s = bArr;
        this.f31842t = i10;
        this.f31843u = i11;
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    final byte a(int i10) {
        return this.f31841s[this.f31842t + i10];
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    protected final int b(int i10, int i11, int i12) {
        return AbstractC2206i2.b(i10, this.f31841s, this.f31842t, i12);
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    public final int f() {
        return this.f31843u;
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    public final F1 j(int i10, int i11) {
        int iQ = F1.q(i10, i11, this.f31843u);
        return iQ == 0 ? F1.f31501r : new C2289z1(this.f31841s, this.f31842t + i10, iQ);
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    protected final void n(byte[] bArr, int i10, int i11, int i12) {
        System.arraycopy(this.f31841s, this.f31842t, bArr, 0, i12);
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    final void o(AbstractC2274w1 abstractC2274w1) throws L1 {
        ((K1) abstractC2274w1).y(this.f31841s, this.f31842t, this.f31843u);
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    protected final boolean p(F1 f10) {
        boolean z10 = f10 instanceof D1;
        if (!z10 && !(f10 instanceof C2289z1)) {
            return f10.p(this);
        }
        int i10 = this.f31843u;
        if (i10 > f10.f()) {
            throw new IllegalArgumentException("Length too large: " + i10 + i10);
        }
        if (i10 > f10.f()) {
            throw new IllegalArgumentException("Ran off end of other: 0, " + i10 + ", " + f10.f());
        }
        if (z10) {
            return F1.s(this.f31841s, this.f31842t, ((D1) f10).f31480s, 0, i10);
        }
        if (f10 instanceof C2289z1) {
            C2289z1 c2289z1 = (C2289z1) f10;
            return F1.s(this.f31841s, this.f31842t, c2289z1.f31841s, c2289z1.f31842t, i10);
        }
        F1 f1J = f10.j(0, i10);
        int i11 = this.f31842t;
        return f1J.equals(j(i11, i10 + i11));
    }
}
