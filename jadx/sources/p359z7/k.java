package p359z7;

import android.os.Parcel;
import android.os.Parcelable;
import p219p7.F;
import p233q7.b;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iR = b.r(parcel);
        F f10 = null;
        int iM = 0;
        while (parcel.dataPosition() < iR) {
            int iK = b.k(parcel);
            int i10 = b.i(iK);
            if (i10 == 1) {
                iM = b.m(parcel, iK);
            } else if (i10 != 2) {
                b.q(parcel, iK);
            } else {
                f10 = (F) b.c(parcel, iK, F.CREATOR);
            }
        }
        b.h(parcel, iR);
        return new j(iM, f10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new j[i10];
    }
}
