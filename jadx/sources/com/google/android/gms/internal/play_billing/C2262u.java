package com.google.android.gms.internal.play_billing;

import android.os.SystemClock;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C2262u extends G {
    C2262u() {
    }

    @Override // com.google.android.gms.internal.play_billing.G
    public final long a() {
        return SystemClock.elapsedRealtime() * 1000000;
    }
}
