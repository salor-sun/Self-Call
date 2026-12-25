package p219p7;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p233q7.b;

/* JADX INFO: renamed from: p7.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2813u implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iR = b.r(parcel);
        ArrayList arrayListG = null;
        int iM = 0;
        while (parcel.dataPosition() < iR) {
            int iK = b.k(parcel);
            int i10 = b.i(iK);
            if (i10 == 1) {
                iM = b.m(parcel, iK);
            } else if (i10 != 2) {
                b.q(parcel, iK);
            } else {
                arrayListG = b.g(parcel, iK, C2805l.CREATOR);
            }
        }
        b.h(parcel, iR);
        return new C2810q(iM, arrayListG);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C2810q[i10];
    }
}
