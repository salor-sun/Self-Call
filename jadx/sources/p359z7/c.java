package p359z7;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import p233q7.b;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iR = b.r(parcel);
        Intent intent = null;
        int iM = 0;
        int iM2 = 0;
        while (parcel.dataPosition() < iR) {
            int iK = b.k(parcel);
            int i10 = b.i(iK);
            if (i10 == 1) {
                iM = b.m(parcel, iK);
            } else if (i10 == 2) {
                iM2 = b.m(parcel, iK);
            } else if (i10 != 3) {
                b.q(parcel, iK);
            } else {
                intent = (Intent) b.c(parcel, iK, Intent.CREATOR);
            }
        }
        b.h(parcel, iR);
        return new b(iM, iM2, intent);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new b[i10];
    }
}
