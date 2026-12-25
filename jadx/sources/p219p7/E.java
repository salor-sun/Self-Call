package p219p7;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import p233q7.b;

/* JADX INFO: loaded from: classes2.dex */
public final class E implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iR = b.r(parcel);
        int iM = -1;
        int iM2 = 0;
        int iM3 = 0;
        int iM4 = 0;
        int iM5 = 0;
        String strD = null;
        String strD2 = null;
        long jO = 0;
        long jO2 = 0;
        while (parcel.dataPosition() < iR) {
            int iK = b.k(parcel);
            switch (b.i(iK)) {
                case 1:
                    iM2 = b.m(parcel, iK);
                    break;
                case 2:
                    iM3 = b.m(parcel, iK);
                    break;
                case 3:
                    iM4 = b.m(parcel, iK);
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    jO = b.o(parcel, iK);
                    break;
                case 5:
                    jO2 = b.o(parcel, iK);
                    break;
                case 6:
                    strD = b.d(parcel, iK);
                    break;
                case 7:
                    strD2 = b.d(parcel, iK);
                    break;
                case 8:
                    iM5 = b.m(parcel, iK);
                    break;
                case 9:
                    iM = b.m(parcel, iK);
                    break;
                default:
                    b.q(parcel, iK);
                    break;
            }
        }
        b.h(parcel, iR);
        return new C2805l(iM2, iM3, iM4, jO, jO2, strD, strD2, iM5, iM);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C2805l[i10];
    }
}
