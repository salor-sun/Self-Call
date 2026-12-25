package p359z7;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p233q7.b;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iR = b.r(parcel);
        ArrayList arrayListE = null;
        String strD = null;
        while (parcel.dataPosition() < iR) {
            int iK = b.k(parcel);
            int i10 = b.i(iK);
            if (i10 == 1) {
                arrayListE = b.e(parcel, iK);
            } else if (i10 != 2) {
                b.q(parcel, iK);
            } else {
                strD = b.d(parcel, iK);
            }
        }
        b.h(parcel, iR);
        return new h(arrayListE, strD);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new h[i10];
    }
}
