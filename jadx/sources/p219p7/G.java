package p219p7;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import p233q7.b;

/* JADX INFO: loaded from: classes2.dex */
public final class G implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iR = b.r(parcel);
        Account account = null;
        int iM = 0;
        int iM2 = 0;
        GoogleSignInAccount googleSignInAccount = null;
        while (parcel.dataPosition() < iR) {
            int iK = b.k(parcel);
            int i10 = b.i(iK);
            if (i10 == 1) {
                iM = b.m(parcel, iK);
            } else if (i10 == 2) {
                account = (Account) b.c(parcel, iK, Account.CREATOR);
            } else if (i10 == 3) {
                iM2 = b.m(parcel, iK);
            } else if (i10 != 4) {
                b.q(parcel, iK);
            } else {
                googleSignInAccount = (GoogleSignInAccount) b.c(parcel, iK, GoogleSignInAccount.CREATOR);
            }
        }
        b.h(parcel, iR);
        return new F(iM, account, iM2, googleSignInAccount);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new F[i10];
    }
}
