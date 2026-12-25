package E2;

import G1.AbstractC0879a;
import G1.AbstractC0886h;
import android.os.Bundle;
import android.os.Parcel;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public d a(long j10, byte[] bArr, int i10, int i11) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, i10, i11);
        parcelObtain.setDataPosition(0);
        Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
        parcelObtain.recycle();
        return new d(AbstractC0886h.d(new F1.d(), (ArrayList) AbstractC0879a.e(bundle.getParcelableArrayList("c"))), j10, bundle.getLong("d"));
    }
}
