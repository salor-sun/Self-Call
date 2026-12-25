package com.google.android.gms.internal.play_billing;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2228n extends AbstractC2213k implements InterfaceC2243q {
    C2228n(IBinder iBinder) {
        super(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2243q
    public final void y1(String str, String str2, InterfaceC2252s interfaceC2252s) {
        Parcel parcelT = t();
        parcelT.writeString(str);
        parcelT.writeString(str2);
        AbstractC2223m.c(parcelT, interfaceC2252s);
        o2(1, parcelT);
    }
}
