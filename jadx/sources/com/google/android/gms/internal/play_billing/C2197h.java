package com.google.android.gms.internal.play_billing;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2197h extends AbstractC2213k implements InterfaceC2208j {
    C2197h(IBinder iBinder) {
        super(iBinder, "com.android.vending.billing.IInAppBillingService");
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2208j
    public final Bundle D0(int i10, String str, String str2, String str3, String str4, Bundle bundle) {
        Parcel parcelT = t();
        parcelT.writeInt(i10);
        parcelT.writeString(str);
        parcelT.writeString(str2);
        parcelT.writeString(str3);
        parcelT.writeString(null);
        AbstractC2223m.b(parcelT, bundle);
        Parcel parcelX = x(8, parcelT);
        Bundle bundle2 = (Bundle) AbstractC2223m.a(parcelX, Bundle.CREATOR);
        parcelX.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2208j
    public final int G(int i10, String str, String str2) {
        Parcel parcelT = t();
        parcelT.writeInt(3);
        parcelT.writeString(str);
        parcelT.writeString(str2);
        Parcel parcelX = x(5, parcelT);
        int i11 = parcelX.readInt();
        parcelX.recycle();
        return i11;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2208j
    public final Bundle L0(int i10, String str, String str2, String str3, Bundle bundle) {
        Parcel parcelT = t();
        parcelT.writeInt(i10);
        parcelT.writeString(str);
        parcelT.writeString(str2);
        parcelT.writeString(str3);
        AbstractC2223m.b(parcelT, bundle);
        Parcel parcelX = x(11, parcelT);
        Bundle bundle2 = (Bundle) AbstractC2223m.a(parcelX, Bundle.CREATOR);
        parcelX.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2208j
    public final void P(int i10, String str, Bundle bundle, InterfaceC2179e interfaceC2179e) {
        Parcel parcelT = t();
        parcelT.writeInt(18);
        parcelT.writeString(str);
        AbstractC2223m.b(parcelT, bundle);
        AbstractC2223m.c(parcelT, interfaceC2179e);
        z(1301, parcelT);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2208j
    public final void T1(int i10, String str, Bundle bundle, InterfaceC2191g interfaceC2191g) {
        Parcel parcelT = t();
        parcelT.writeInt(25);
        parcelT.writeString(str);
        AbstractC2223m.b(parcelT, bundle);
        AbstractC2223m.c(parcelT, interfaceC2191g);
        o2(2101, parcelT);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2208j
    public final void U(Bundle bundle, InterfaceC2167c interfaceC2167c) {
        Parcel parcelT = t();
        AbstractC2223m.b(parcelT, bundle);
        AbstractC2223m.c(parcelT, interfaceC2167c);
        o2(2001, parcelT);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2208j
    public final int c2(int i10, String str, String str2, Bundle bundle) {
        Parcel parcelT = t();
        parcelT.writeInt(i10);
        parcelT.writeString(str);
        parcelT.writeString(str2);
        AbstractC2223m.b(parcelT, bundle);
        Parcel parcelX = x(10, parcelT);
        int i11 = parcelX.readInt();
        parcelX.recycle();
        return i11;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2208j
    public final Bundle g1(int i10, String str, String str2, Bundle bundle) {
        Parcel parcelT = t();
        parcelT.writeInt(9);
        parcelT.writeString(str);
        parcelT.writeString(str2);
        AbstractC2223m.b(parcelT, bundle);
        Parcel parcelX = x(12, parcelT);
        Bundle bundle2 = (Bundle) AbstractC2223m.a(parcelX, Bundle.CREATOR);
        parcelX.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2208j
    public final Bundle g2(int i10, String str, String str2, Bundle bundle, Bundle bundle2) {
        Parcel parcelT = t();
        parcelT.writeInt(i10);
        parcelT.writeString(str);
        parcelT.writeString(str2);
        AbstractC2223m.b(parcelT, bundle);
        AbstractC2223m.b(parcelT, bundle2);
        Parcel parcelX = x(901, parcelT);
        Bundle bundle3 = (Bundle) AbstractC2223m.a(parcelX, Bundle.CREATOR);
        parcelX.recycle();
        return bundle3;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2208j
    public final int j0(int i10, String str, String str2) {
        Parcel parcelT = t();
        parcelT.writeInt(i10);
        parcelT.writeString(str);
        parcelT.writeString(str2);
        Parcel parcelX = x(1, parcelT);
        int i11 = parcelX.readInt();
        parcelX.recycle();
        return i11;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2208j
    public final Bundle m0(int i10, String str, String str2, String str3) {
        Parcel parcelT = t();
        parcelT.writeInt(3);
        parcelT.writeString(str);
        parcelT.writeString(str2);
        parcelT.writeString(str3);
        Parcel parcelX = x(4, parcelT);
        Bundle bundle = (Bundle) AbstractC2223m.a(parcelX, Bundle.CREATOR);
        parcelX.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2208j
    public final Bundle n2(int i10, String str, String str2, Bundle bundle) {
        Parcel parcelT = t();
        parcelT.writeInt(9);
        parcelT.writeString(str);
        parcelT.writeString(str2);
        AbstractC2223m.b(parcelT, bundle);
        Parcel parcelX = x(902, parcelT);
        Bundle bundle2 = (Bundle) AbstractC2223m.a(parcelX, Bundle.CREATOR);
        parcelX.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2208j
    public final Bundle x1(int i10, String str, String str2, String str3, String str4) {
        Parcel parcelT = t();
        parcelT.writeInt(3);
        parcelT.writeString(str);
        parcelT.writeString(str2);
        parcelT.writeString(str3);
        parcelT.writeString(null);
        Parcel parcelX = x(3, parcelT);
        Bundle bundle = (Bundle) AbstractC2223m.a(parcelX, Bundle.CREATOR);
        parcelX.recycle();
        return bundle;
    }
}
