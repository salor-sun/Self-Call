package p219p7;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
final class K implements InterfaceC2804k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IBinder f41202b;

    K(IBinder iBinder) {
        this.f41202b = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f41202b;
    }

    @Override // p219p7.InterfaceC2804k
    public final void w1(InterfaceC2803j interfaceC2803j, C2799f c2799f) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            parcelObtain.writeStrongBinder(interfaceC2803j != null ? interfaceC2803j.asBinder() : null);
            if (c2799f != null) {
                parcelObtain.writeInt(1);
                Z.a(c2799f, parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            this.f41202b.transact(46, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
