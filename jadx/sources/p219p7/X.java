package p219p7;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p177m7.C2663c;
import p233q7.b;

/* JADX INFO: loaded from: classes2.dex */
public final class X implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iR = b.r(parcel);
        Bundle bundleA = null;
        C2798e c2798e = null;
        int iM = 0;
        C2663c[] c2663cArr = null;
        while (parcel.dataPosition() < iR) {
            int iK = b.k(parcel);
            int i10 = b.i(iK);
            if (i10 == 1) {
                bundleA = b.a(parcel, iK);
            } else if (i10 == 2) {
                c2663cArr = (C2663c[]) b.f(parcel, iK, C2663c.CREATOR);
            } else if (i10 == 3) {
                iM = b.m(parcel, iK);
            } else if (i10 != 4) {
                b.q(parcel, iK);
            } else {
                c2798e = (C2798e) b.c(parcel, iK, C2798e.CREATOR);
            }
        }
        b.h(parcel, iR);
        return new W(bundleA, c2663cArr, iM, c2798e);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new W[i10];
    }
}
