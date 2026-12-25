package p177m7;

import android.os.Parcel;
import android.os.Parcelable;
import p233q7.b;

/* JADX INFO: loaded from: classes2.dex */
public final class u implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iR = b.r(parcel);
        int iM = 0;
        boolean zJ = false;
        long jO = -1;
        String strD = null;
        while (parcel.dataPosition() < iR) {
            int iK = b.k(parcel);
            int i10 = b.i(iK);
            if (i10 == 1) {
                strD = b.d(parcel, iK);
            } else if (i10 == 2) {
                iM = b.m(parcel, iK);
            } else if (i10 == 3) {
                jO = b.o(parcel, iK);
            } else if (i10 != 4) {
                b.q(parcel, iK);
            } else {
                zJ = b.j(parcel, iK);
            }
        }
        b.h(parcel, iR);
        return new C2663c(strD, iM, jO, zJ);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C2663c[i10];
    }
}
