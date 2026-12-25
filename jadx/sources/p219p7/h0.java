package p219p7;

import android.os.Parcel;
import p289u7.a;
import p317w7.n;
import p317w7.o;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h0 extends n implements i0 {
    public h0() {
        super("com.google.android.gms.common.internal.ICertData");
    }

    @Override // p317w7.n
    protected final boolean t(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            a aVarU1 = U1();
            parcel2.writeNoException();
            o.b(parcel2, aVarU1);
        } else {
            if (i10 != 2) {
                return false;
            }
            int iE = e();
            parcel2.writeNoException();
            parcel2.writeInt(iE);
        }
        return true;
    }
}
