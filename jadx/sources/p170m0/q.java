package p170m0;

import p026bb.n;
import p198o0.I;
import p198o0.T;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {
    public static final T a(T t10) {
        I iP1 = t10.p1();
        while (true) {
            I iW0 = iP1.w0();
            if ((iW0 != null ? iW0.h0() : null) == null) {
                T tM2 = iP1.s0().m2();
                n.d(tM2);
                return tM2;
            }
            I iW1 = iP1.w0();
            I iH0 = iW1 != null ? iW1.h0() : null;
            n.d(iH0);
            if (iH0.V0()) {
                iP1 = iP1.w0();
                n.d(iP1);
            } else {
                I iW2 = iP1.w0();
                n.d(iW2);
                iP1 = iW2.h0();
                n.d(iP1);
            }
        }
    }
}
