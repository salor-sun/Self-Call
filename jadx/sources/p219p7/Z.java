package p219p7;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.google.android.gms.common.api.Scope;
import p177m7.C2663c;
import p233q7.b;
import p233q7.c;

/* JADX INFO: loaded from: classes2.dex */
public final class Z implements Parcelable.Creator {
    static void a(C2799f c2799f, Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.f(parcel, 1, c2799f.f41304q);
        c.f(parcel, 2, c2799f.f41305r);
        c.f(parcel, 3, c2799f.f41306s);
        c.k(parcel, 4, c2799f.f41307t, false);
        c.e(parcel, 5, c2799f.f41308u, false);
        c.m(parcel, 6, c2799f.f41309v, i10, false);
        c.d(parcel, 7, c2799f.f41310w, false);
        c.j(parcel, 8, c2799f.f41311x, i10, false);
        c.m(parcel, 10, c2799f.f41312y, i10, false);
        c.m(parcel, 11, c2799f.f41313z, i10, false);
        c.c(parcel, 12, c2799f.f41300A);
        c.f(parcel, 13, c2799f.f41301B);
        c.c(parcel, 14, c2799f.f41302C);
        c.k(parcel, 15, c2799f.a(), false);
        c.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iR = b.r(parcel);
        Scope[] scopeArr = C2799f.f41298E;
        Bundle bundle = new Bundle();
        C2663c[] c2663cArr = C2799f.f41299F;
        C2663c[] c2663cArr2 = c2663cArr;
        String strD = null;
        IBinder iBinderL = null;
        Account account = null;
        String strD2 = null;
        int iM = 0;
        int iM2 = 0;
        int iM3 = 0;
        boolean zJ = false;
        int iM4 = 0;
        boolean zJ2 = false;
        while (parcel.dataPosition() < iR) {
            int iK = b.k(parcel);
            switch (b.i(iK)) {
                case 1:
                    iM = b.m(parcel, iK);
                    break;
                case 2:
                    iM2 = b.m(parcel, iK);
                    break;
                case 3:
                    iM3 = b.m(parcel, iK);
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    strD = b.d(parcel, iK);
                    break;
                case 5:
                    iBinderL = b.l(parcel, iK);
                    break;
                case 6:
                    scopeArr = (Scope[]) b.f(parcel, iK, Scope.CREATOR);
                    break;
                case 7:
                    bundle = b.a(parcel, iK);
                    break;
                case 8:
                    account = (Account) b.c(parcel, iK, Account.CREATOR);
                    break;
                case 9:
                default:
                    b.q(parcel, iK);
                    break;
                case 10:
                    c2663cArr = (C2663c[]) b.f(parcel, iK, C2663c.CREATOR);
                    break;
                case 11:
                    c2663cArr2 = (C2663c[]) b.f(parcel, iK, C2663c.CREATOR);
                    break;
                case 12:
                    zJ = b.j(parcel, iK);
                    break;
                case 13:
                    iM4 = b.m(parcel, iK);
                    break;
                case 14:
                    zJ2 = b.j(parcel, iK);
                    break;
                case 15:
                    strD2 = b.d(parcel, iK);
                    break;
            }
        }
        b.h(parcel, iR);
        return new C2799f(iM, iM2, iM3, strD, iBinderL, scopeArr, bundle, account, c2663cArr, c2663cArr2, zJ, iM4, zJ2, strD2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C2799f[i10];
    }
}
