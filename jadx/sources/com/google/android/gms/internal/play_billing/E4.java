package com.google.android.gms.internal.play_billing;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class E4 extends A4 {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final /* synthetic */ F4 f31500x;

    E4(F4 f10) {
        Objects.requireNonNull(f10);
        this.f31500x = f10;
    }

    @Override // com.google.android.gms.internal.play_billing.A4
    protected final String a() {
        B4 b10 = (B4) this.f31500x.f31503q.get();
        if (b10 == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + String.valueOf(b10.f31470a) + "]";
    }
}
