package E2;

import G1.AbstractC0886h;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public byte[] a(List list, long j10) {
        ArrayList<? extends Parcelable> arrayListH = AbstractC0886h.h(list, new p009a8.e() { // from class: E2.b
            @Override // p009a8.e
            public final Object apply(Object obj) {
                return ((F1.a) obj).e();
            }
        });
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayListH);
        bundle.putLong("d", j10);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeBundle(bundle);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return bArrMarshall;
    }
}
