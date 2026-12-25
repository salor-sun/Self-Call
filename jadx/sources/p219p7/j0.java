package p219p7;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import p317w7.n;
import p317w7.o;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j0 extends n implements InterfaceC2803j {
    public j0() {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
    }

    @Override // p317w7.n
    protected final boolean t(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            int i12 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) o.a(parcel, Bundle.CREATOR);
            o.c(parcel);
            o0(i12, strongBinder, bundle);
        } else if (i10 == 2) {
            int i13 = parcel.readInt();
            Bundle bundle2 = (Bundle) o.a(parcel, Bundle.CREATOR);
            o.c(parcel);
            r1(i13, bundle2);
        } else {
            if (i10 != 3) {
                return false;
            }
            int i14 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            W w10 = (W) o.a(parcel, W.CREATOR);
            o.c(parcel);
            s0(i14, strongBinder2, w10);
        }
        parcel2.writeNoException();
        return true;
    }
}
