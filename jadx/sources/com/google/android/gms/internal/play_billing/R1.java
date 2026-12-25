package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
final class R1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f31563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f31564b;

    R1(Object obj, int i10) {
        this.f31563a = obj;
        this.f31564b = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof R1)) {
            return false;
        }
        R1 r10 = (R1) obj;
        return this.f31563a == r10.f31563a && this.f31564b == r10.f31564b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f31563a) * 65535) + this.f31564b;
    }
}
