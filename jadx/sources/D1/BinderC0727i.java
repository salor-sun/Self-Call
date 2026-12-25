package D1;

import G1.AbstractC0879a;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;
import p023b8.AbstractC1937u;

/* JADX INFO: renamed from: D1.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC0727i extends Binder {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f3226c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractC1937u f3227b;

    static {
        f3226c = Build.VERSION.SDK_INT >= 30 ? IBinder.getSuggestedMaxIpcSizeBytes() : 65536;
    }

    public BinderC0727i(List list) {
        this.f3227b = AbstractC1937u.z(list);
    }

    public static AbstractC1937u a(IBinder iBinder) {
        return iBinder instanceof BinderC0727i ? ((BinderC0727i) iBinder).f3227b : b(iBinder);
    }

    static AbstractC1937u b(IBinder iBinder) {
        int i10;
        AbstractC1937u.a aVarS = AbstractC1937u.s();
        int i11 = 0;
        int i12 = 1;
        while (i12 != 0) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInt(i11);
                try {
                    iBinder.transact(1, parcelObtain, parcelObtain2, 0);
                    while (true) {
                        i10 = parcelObtain2.readInt();
                        if (i10 == 1) {
                            aVarS.a((Bundle) AbstractC0879a.e(parcelObtain2.readBundle()));
                            i11++;
                        }
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    i12 = i10;
                } catch (RemoteException e10) {
                    throw new RuntimeException(e10);
                }
            } catch (Throwable th) {
                parcelObtain2.recycle();
                parcelObtain.recycle();
                throw th;
            }
        }
        return aVarS.k();
    }

    @Override // android.os.Binder
    protected boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return super.onTransact(i10, parcel, parcel2, i11);
        }
        if (parcel2 == null) {
            return false;
        }
        int size = this.f3227b.size();
        int i12 = parcel.readInt();
        while (i12 < size && parcel2.dataSize() < f3226c) {
            parcel2.writeInt(1);
            parcel2.writeBundle((Bundle) this.f3227b.get(i12));
            i12++;
        }
        parcel2.writeInt(i12 < size ? 2 : 0);
        return true;
    }
}
