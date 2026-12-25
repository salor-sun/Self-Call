package p317w7;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements IInterface {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IBinder f44955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f44956c;

    protected a(IBinder iBinder, String str) {
        this.f44955b = iBinder;
        this.f44956c = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f44955b;
    }

    protected final Parcel t(int i10, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f44955b.transact(i10, parcel, parcelObtain, 0);
                parcelObtain.readException();
                parcel.recycle();
                return parcelObtain;
            } catch (RuntimeException e10) {
                parcelObtain.recycle();
                throw e10;
            }
        } catch (Throwable th) {
            parcel.recycle();
            throw th;
        }
    }

    protected final Parcel x() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f44956c);
        return parcelObtain;
    }
}
