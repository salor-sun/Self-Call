package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
public enum I3 implements InterfaceC2182e2 {
    BROADCAST_ACTION_UNSPECIFIED(0),
    PURCHASES_UPDATED_ACTION(1),
    LOCAL_PURCHASES_UPDATED_ACTION(2),
    ALTERNATIVE_BILLING_ACTION(3),
    IN_APP_BILLING_RESULT_UPDATE_ACTION(4),
    PLAY_BILLING_ACTIVITY_CREATED_ACTION(5);


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f31526q;

    I3(int i10) {
        this.f31526q = i10;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2182e2
    public final int c() {
        return this.f31526q;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f31526q);
    }
}
