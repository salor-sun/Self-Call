package p247r7;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p219p7.C2810q;
import p303v7.c;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends p303v7.a implements IInterface {
    a(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService");
    }

    public final void o2(C2810q c2810q) {
        Parcel parcelT = t();
        c.c(parcelT, c2810q);
        z(1, parcelT);
    }
}
