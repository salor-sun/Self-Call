package P8;

import M8.C1111m;
import M8.G1;
import com.android.billingclient.api.C1995e;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    public static final C1111m a(C1995e c1995e) {
        n.g(c1995e, "<this>");
        return new C1111m(c1995e.a(), c1995e.c(), b(c1995e.b()));
    }

    public static final G1 b(int i10) {
        if (i10 == 0) {
            return G1.NoApplicableSubResponseCode;
        }
        if (i10 == 1) {
            return G1.PaymentDeclinedDueToInsufficientFunds;
        }
        if (i10 != 2) {
            return null;
        }
        return G1.UserIneligible;
    }
}
