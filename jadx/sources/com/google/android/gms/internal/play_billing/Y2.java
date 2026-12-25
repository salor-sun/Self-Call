package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
public final class Y2 extends RuntimeException {
    public Y2(A2 a10) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final C2226m2 a() {
        return new C2226m2(getMessage());
    }
}
