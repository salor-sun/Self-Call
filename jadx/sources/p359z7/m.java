package p359z7;

import android.os.Parcel;
import android.os.Parcelable;
import p177m7.C2661a;
import p219p7.H;
import p233q7.b;

/* JADX INFO: loaded from: classes2.dex */
public final class m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iR = b.r(parcel);
        C2661a c2661a = null;
        int iM = 0;
        H h10 = null;
        while (parcel.dataPosition() < iR) {
            int iK = b.k(parcel);
            int i10 = b.i(iK);
            if (i10 == 1) {
                iM = b.m(parcel, iK);
            } else if (i10 == 2) {
                c2661a = (C2661a) b.c(parcel, iK, C2661a.CREATOR);
            } else if (i10 != 3) {
                b.q(parcel, iK);
            } else {
                h10 = (H) b.c(parcel, iK, H.CREATOR);
            }
        }
        b.h(parcel, iR);
        return new l(iM, c2661a, h10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new l[i10];
    }
}
