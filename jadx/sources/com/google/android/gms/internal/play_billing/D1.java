package com.google.android.gms.internal.play_billing;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class D1 extends C1 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final byte[] f31480s;

    D1(byte[] bArr) {
        super(null);
        this.f31480s = bArr;
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    final byte a(int i10) {
        return this.f31480s[i10];
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    protected final int b(int i10, int i11, int i12) {
        return AbstractC2206i2.b(i10, this.f31480s, 0, i12);
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    public final int f() {
        return this.f31480s.length;
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    public final F1 j(int i10, int i11) {
        byte[] bArr = this.f31480s;
        int iQ = F1.q(0, i11, bArr.length);
        return iQ == 0 ? F1.f31501r : new C2289z1(bArr, 0, iQ);
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    protected final void n(byte[] bArr, int i10, int i11, int i12) {
        System.arraycopy(this.f31480s, 0, bArr, 0, i12);
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    final void o(AbstractC2274w1 abstractC2274w1) throws L1 {
        byte[] bArr = this.f31480s;
        ((K1) abstractC2274w1).y(bArr, 0, bArr.length);
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    protected final boolean p(F1 f10) {
        boolean z10 = f10 instanceof D1;
        if (z10) {
            return Arrays.equals(this.f31480s, ((D1) f10).f31480s);
        }
        boolean z11 = f10 instanceof C2289z1;
        if (!z11) {
            return f10.p(this);
        }
        byte[] bArr = this.f31480s;
        int iF = f10.f();
        int length = bArr.length;
        if (length > iF) {
            throw new IllegalArgumentException("Length too large: " + length + length);
        }
        if (length <= f10.f()) {
            if (z10) {
                return F1.s(bArr, 0, ((D1) f10).f31480s, 0, length);
            }
            if (!z11) {
                return f10.j(0, length).equals(j(0, length));
            }
            C2289z1 c2289z1 = (C2289z1) f10;
            return F1.s(bArr, 0, c2289z1.f31841s, c2289z1.f31842t, length);
        }
        throw new IllegalArgumentException("Ran off end of other: 0, " + length + ", " + f10.f());
    }
}
