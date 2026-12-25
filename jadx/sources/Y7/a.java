package Y7;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements IInterface {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IBinder f18986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f18987c = "com.google.android.play.core.inappreview.protocol.IInAppReviewService";

    protected a(IBinder iBinder, String str) {
        this.f18986b = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f18986b;
    }

    protected final Parcel t() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f18987c);
        return parcelObtain;
    }

    protected final void x(int i10, Parcel parcel) {
        try {
            this.f18986b.transact(2, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
