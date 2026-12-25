package p219p7;

import android.os.Parcel;
import android.os.Parcelable;
import p233q7.b;

/* JADX INFO: loaded from: classes2.dex */
public final class N implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iR = b.r(parcel);
        int iM = 0;
        boolean zJ = false;
        boolean zJ2 = false;
        int iM2 = 0;
        int iM3 = 0;
        while (parcel.dataPosition() < iR) {
            int iK = b.k(parcel);
            int i10 = b.i(iK);
            if (i10 == 1) {
                iM = b.m(parcel, iK);
            } else if (i10 == 2) {
                zJ = b.j(parcel, iK);
            } else if (i10 == 3) {
                zJ2 = b.j(parcel, iK);
            } else if (i10 == 4) {
                iM2 = b.m(parcel, iK);
            } else if (i10 != 5) {
                b.q(parcel, iK);
            } else {
                iM3 = b.m(parcel, iK);
            }
        }
        b.h(parcel, iR);
        return new C2809p(iM, zJ, zJ2, iM2, iM3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C2809p[i10];
    }
}
