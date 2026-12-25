package p198o0;

import K0.n;
import p156l0.a;
import p170m0.AbstractC2658a;
import p170m0.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class F {
    /* JADX INFO: Access modifiers changed from: private */
    public static final int b(S s10, AbstractC2658a abstractC2658a) {
        S sN1 = s10.n1();
        if (!(sN1 != null)) {
            a.b("Child of " + s10 + " cannot be null when calculating alignment line");
        }
        if (s10.q1().y().containsKey(abstractC2658a)) {
            Integer num = (Integer) s10.q1().y().get(abstractC2658a);
            if (num != null) {
                return num.intValue();
            }
            return Integer.MIN_VALUE;
        }
        int iL = sN1.L(abstractC2658a);
        if (iL == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        sN1.F1(true);
        s10.E1(true);
        s10.C1();
        sN1.F1(false);
        s10.E1(false);
        return iL + (abstractC2658a instanceof f ? n.h(sN1.t1()) : n.g(sN1.t1()));
    }
}
