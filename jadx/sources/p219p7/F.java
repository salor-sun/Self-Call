package p219p7;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import p233q7.a;
import p233q7.c;

/* JADX INFO: loaded from: classes2.dex */
public final class F extends a {
    public static final Parcelable.Creator<F> CREATOR = new G();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f41190q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Account f41191r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f41192s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final GoogleSignInAccount f41193t;

    F(int i10, Account account, int i11, GoogleSignInAccount googleSignInAccount) {
        this.f41190q = i10;
        this.f41191r = account;
        this.f41192s = i11;
        this.f41193t = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f41190q;
        int iA = c.a(parcel);
        c.f(parcel, 1, i11);
        c.j(parcel, 2, this.f41191r, i10, false);
        c.f(parcel, 3, this.f41192s);
        c.j(parcel, 4, this.f41193t, i10, false);
        c.b(parcel, iA);
    }

    public F(Account account, int i10, GoogleSignInAccount googleSignInAccount) {
        this(2, account, i10, googleSignInAccount);
    }
}
