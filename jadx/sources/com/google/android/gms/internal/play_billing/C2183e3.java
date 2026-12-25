package com.google.android.gms.internal.play_billing;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.e3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C2183e3 extends AbstractC2189f3 {
    C2183e3(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2189f3
    public final double a(Object obj, long j10) {
        return Double.longBitsToDouble(this.f31680a.getLong(obj, j10));
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2189f3
    public final float b(Object obj, long j10) {
        return Float.intBitsToFloat(this.f31680a.getInt(obj, j10));
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2189f3
    public final void c(Object obj, long j10, boolean z10) {
        if (AbstractC2195g3.f31690f) {
            AbstractC2195g3.i(obj, j10, z10);
        } else {
            AbstractC2195g3.j(obj, j10, z10);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2189f3
    public final void d(Object obj, long j10, double d10) {
        this.f31680a.putLong(obj, j10, Double.doubleToLongBits(d10));
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2189f3
    public final void e(Object obj, long j10, float f10) {
        this.f31680a.putInt(obj, j10, Float.floatToIntBits(f10));
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2189f3
    public final boolean f(Object obj, long j10) {
        return AbstractC2195g3.f31690f ? AbstractC2195g3.q(obj, j10) : AbstractC2195g3.r(obj, j10);
    }
}
