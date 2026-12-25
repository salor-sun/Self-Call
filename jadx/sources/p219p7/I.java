package p219p7;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import p177m7.C2661a;
import p233q7.b;

/* JADX INFO: loaded from: classes2.dex */
public final class I implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iR = b.r(parcel);
        int iM = 0;
        boolean zJ = false;
        boolean zJ2 = false;
        IBinder iBinderL = null;
        C2661a c2661a = null;
        while (parcel.dataPosition() < iR) {
            int iK = b.k(parcel);
            int i10 = b.i(iK);
            if (i10 == 1) {
                iM = b.m(parcel, iK);
            } else if (i10 == 2) {
                iBinderL = b.l(parcel, iK);
            } else if (i10 == 3) {
                c2661a = (C2661a) b.c(parcel, iK, C2661a.CREATOR);
            } else if (i10 == 4) {
                zJ = b.j(parcel, iK);
            } else if (i10 != 5) {
                b.q(parcel, iK);
            } else {
                zJ2 = b.j(parcel, iK);
            }
        }
        b.h(parcel, iR);
        return new H(iM, iBinderL, c2661a, zJ, zJ2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new H[i10];
    }
}
