package p126ic;

import p026bb.n;
import p154kc.i;

/* JADX INFO: loaded from: classes2.dex */
public abstract class W {
    public static final boolean a(S s10) {
        n.g(s10, "<this>");
        M0 m0X0 = s10.X0();
        if (m0X0 instanceof i) {
            return true;
        }
        return (m0X0 instanceof I) && (((I) m0X0).b1() instanceof i);
    }

    public static final boolean b(S s10) {
        n.g(s10, "<this>");
        return J0.l(s10);
    }
}
