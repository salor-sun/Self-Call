package com.google.android.gms.internal.play_billing;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractBinderC2161b extends AbstractBinderC2218l implements InterfaceC2167c {
    public AbstractBinderC2161b() {
        super("com.android.vending.billing.IInAppBillingDelegateToBackendCallback");
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractBinderC2218l
    protected boolean t(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return false;
        }
        Bundle bundle = (Bundle) AbstractC2223m.a(parcel, Bundle.CREATOR);
        x(parcel);
        v1(bundle);
        return true;
    }
}
