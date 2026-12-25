package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iR = p233q7.b.r(parcel);
        String strD = null;
        int iM = 0;
        while (parcel.dataPosition() < iR) {
            int iK = p233q7.b.k(parcel);
            int i10 = p233q7.b.i(iK);
            if (i10 == 1) {
                iM = p233q7.b.m(parcel, iK);
            } else if (i10 != 2) {
                p233q7.b.q(parcel, iK);
            } else {
                strD = p233q7.b.d(parcel, iK);
            }
        }
        p233q7.b.h(parcel, iR);
        return new Scope(iM, strD);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new Scope[i10];
    }
}
