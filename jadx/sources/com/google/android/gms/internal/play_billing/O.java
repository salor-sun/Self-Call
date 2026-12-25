package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
final class O extends I {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final S f31548s;

    O(S s10, int i10) {
        super(s10.size(), i10);
        this.f31548s = s10;
    }

    @Override // com.google.android.gms.internal.play_billing.I
    final Object a(int i10) {
        return this.f31548s.get(i10);
    }
}
