package Y7;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends a implements f {
    d(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.inappreview.protocol.IInAppReviewService");
    }

    @Override // Y7.f
    public final void a0(String str, Bundle bundle, h hVar) {
        Parcel parcelT = t();
        parcelT.writeString(str);
        c.c(parcelT, bundle);
        c.d(parcelT, hVar);
        x(2, parcelT);
    }
}
