package D1;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public abstract class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f2968a = G1.Y.G0(0);

    O() {
    }

    public static O a(Bundle bundle) {
        int i10 = bundle.getInt(f2968a, -1);
        if (i10 == 0) {
            return C0741x.d(bundle);
        }
        if (i10 == 1) {
            return K.d(bundle);
        }
        if (i10 == 2) {
            return P.d(bundle);
        }
        if (i10 == 3) {
            return S.d(bundle);
        }
        throw new IllegalArgumentException("Unknown RatingType: " + i10);
    }

    public abstract boolean b();

    public abstract Bundle c();
}
