package p219p7;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;
import p317w7.a;
import p317w7.o;

/* JADX INFO: loaded from: classes2.dex */
public final class g0 extends a implements InterfaceC2802i {
    g0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
    }

    @Override // p219p7.InterfaceC2802i
    public final Account d() {
        Parcel parcelT = t(2, x());
        Account account = (Account) o.a(parcelT, Account.CREATOR);
        parcelT.recycle();
        return account;
    }
}
