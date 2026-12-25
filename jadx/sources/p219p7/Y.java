package p219p7;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import p233q7.b;

/* JADX INFO: loaded from: classes2.dex */
public final class Y implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iR = b.r(parcel);
        C2809p c2809p = null;
        int[] iArrB = null;
        int[] iArrB2 = null;
        boolean zJ = false;
        boolean zJ2 = false;
        int iM = 0;
        while (parcel.dataPosition() < iR) {
            int iK = b.k(parcel);
            switch (b.i(iK)) {
                case 1:
                    c2809p = (C2809p) b.c(parcel, iK, C2809p.CREATOR);
                    break;
                case 2:
                    zJ = b.j(parcel, iK);
                    break;
                case 3:
                    zJ2 = b.j(parcel, iK);
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    iArrB = b.b(parcel, iK);
                    break;
                case 5:
                    iM = b.m(parcel, iK);
                    break;
                case 6:
                    iArrB2 = b.b(parcel, iK);
                    break;
                default:
                    b.q(parcel, iK);
                    break;
            }
        }
        b.h(parcel, iR);
        return new C2798e(c2809p, zJ, zJ2, iArrB, iM, iArrB2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C2798e[i10];
    }
}
