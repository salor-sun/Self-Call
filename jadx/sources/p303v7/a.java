package p303v7;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements IInterface {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IBinder f44610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f44611c;

    protected a(IBinder iBinder, String str) {
        this.f44610b = iBinder;
        this.f44611c = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f44610b;
    }

    protected final Parcel t() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f44611c);
        return parcelObtain;
    }

    protected final void x(int i10, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f44610b.transact(i10, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    protected final void z(int i10, Parcel parcel) {
        try {
            this.f44610b.transact(1, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
