package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
final class H3 implements InterfaceC2188f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final InterfaceC2188f2 f31510a = new H3();

    private H3() {
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2188f2
    public final boolean y(int i10) {
        I3 i11;
        if (i10 == 0) {
            i11 = I3.BROADCAST_ACTION_UNSPECIFIED;
        } else if (i10 == 1) {
            i11 = I3.PURCHASES_UPDATED_ACTION;
        } else if (i10 == 2) {
            i11 = I3.LOCAL_PURCHASES_UPDATED_ACTION;
        } else if (i10 == 3) {
            i11 = I3.ALTERNATIVE_BILLING_ACTION;
        } else if (i10 != 4) {
            i11 = i10 != 5 ? null : I3.PLAY_BILLING_ACTIVITY_CREATED_ACTION;
        } else {
            i11 = I3.IN_APP_BILLING_RESULT_UPDATE_ACTION;
        }
        return i11 != null;
    }
}
