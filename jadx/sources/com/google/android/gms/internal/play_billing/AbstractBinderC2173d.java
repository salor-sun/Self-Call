package com.google.android.gms.internal.play_billing;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractBinderC2173d extends AbstractBinderC2218l implements InterfaceC2179e {
    public AbstractBinderC2173d() {
        super("com.android.vending.billing.IInAppBillingGetBillingConfigCallback");
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractBinderC2218l
    protected final boolean t(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return false;
        }
        Bundle bundle = (Bundle) AbstractC2223m.a(parcel, Bundle.CREATOR);
        x(parcel);
        B(bundle);
        parcel2.writeNoException();
        return true;
    }
}
