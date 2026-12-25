package p219p7;

import android.accounts.Account;
import android.os.IBinder;
import android.os.IInterface;
import p317w7.n;

/* JADX INFO: renamed from: p7.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC2802i extends IInterface {

    /* JADX INFO: renamed from: p7.i$a */
    public static abstract class a extends n implements InterfaceC2802i {
        public static InterfaceC2802i x(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            return iInterfaceQueryLocalInterface instanceof InterfaceC2802i ? (InterfaceC2802i) iInterfaceQueryLocalInterface : new g0(iBinder);
        }
    }

    Account d();
}
