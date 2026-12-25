package p177m7;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import p233q7.b;

/* JADX INFO: loaded from: classes2.dex */
public final class t implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iR = b.r(parcel);
        PendingIntent pendingIntent = null;
        String strD = null;
        Integer numN = null;
        int iM = 0;
        int iM2 = 0;
        while (parcel.dataPosition() < iR) {
            int iK = b.k(parcel);
            int i10 = b.i(iK);
            if (i10 == 1) {
                iM = b.m(parcel, iK);
            } else if (i10 == 2) {
                iM2 = b.m(parcel, iK);
            } else if (i10 == 3) {
                pendingIntent = (PendingIntent) b.c(parcel, iK, PendingIntent.CREATOR);
            } else if (i10 == 4) {
                strD = b.d(parcel, iK);
            } else if (i10 != 5) {
                b.q(parcel, iK);
            } else {
                numN = b.n(parcel, iK);
            }
        }
        b.h(parcel, iR);
        return new C2661a(iM, iM2, pendingIntent, strD, numN);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C2661a[i10];
    }
}
