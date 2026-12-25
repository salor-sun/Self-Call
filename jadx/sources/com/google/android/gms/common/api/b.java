package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import p177m7.C2661a;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iR = p233q7.b.r(parcel);
        String strD = null;
        C2661a c2661a = null;
        int iM = 0;
        PendingIntent pendingIntent = null;
        while (parcel.dataPosition() < iR) {
            int iK = p233q7.b.k(parcel);
            int i10 = p233q7.b.i(iK);
            if (i10 == 1) {
                iM = p233q7.b.m(parcel, iK);
            } else if (i10 == 2) {
                strD = p233q7.b.d(parcel, iK);
            } else if (i10 == 3) {
                pendingIntent = (PendingIntent) p233q7.b.c(parcel, iK, PendingIntent.CREATOR);
            } else if (i10 != 4) {
                p233q7.b.q(parcel, iK);
            } else {
                c2661a = (C2661a) p233q7.b.c(parcel, iK, C2661a.CREATOR);
            }
        }
        p233q7.b.h(parcel, iR);
        return new Status(iM, strD, pendingIntent, c2661a);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new Status[i10];
    }
}
