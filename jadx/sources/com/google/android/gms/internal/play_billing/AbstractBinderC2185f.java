package com.google.android.gms.internal.play_billing;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractBinderC2185f extends AbstractBinderC2218l implements InterfaceC2191g {
    public AbstractBinderC2185f() {
        super("com.android.vending.billing.IInAppBillingInitializeCallback");
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractBinderC2218l
    protected final boolean t(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return false;
        }
        Bundle bundle = (Bundle) AbstractC2223m.a(parcel, Bundle.CREATOR);
        x(parcel);
        B(bundle);
        return true;
    }
}
