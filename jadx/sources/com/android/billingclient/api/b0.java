package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.B3;
import com.google.android.gms.internal.play_billing.I3;

/* JADX INFO: loaded from: classes.dex */
abstract class b0 {
    static void a(B3 b10, C1995e c1995e, Z z10, int i10, int i11) {
        int i12 = Y.f28021a;
        z10.l(Y.b(b10, i10, c1995e, null, I3.BROADCAST_ACTION_UNSPECIFIED), i11);
    }

    static void b(B3 b10, C1995e c1995e, Z z10, int i10, int i11, String str) {
        int i12 = Y.f28021a;
        z10.l(Y.b(b10, i10, c1995e, str, I3.BROADCAST_ACTION_UNSPECIFIED), i11);
    }
}
