package p359z7;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p303v7.a;
import p303v7.c;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends a implements IInterface {
    g(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.signin.internal.ISignInService");
    }

    public final void o2(j jVar, f fVar) {
        Parcel parcelT = t();
        c.c(parcelT, jVar);
        c.d(parcelT, fVar);
        x(12, parcelT);
    }
}
