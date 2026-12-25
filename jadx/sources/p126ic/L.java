package p126ic;

import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class L {
    public static final I a(S s10) {
        n.g(s10, "<this>");
        M0 m0X0 = s10.X0();
        n.e(m0X0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType");
        return (I) m0X0;
    }

    public static final boolean b(S s10) {
        n.g(s10, "<this>");
        return s10.X0() instanceof I;
    }

    public static final AbstractC2530d0 c(S s10) {
        n.g(s10, "<this>");
        M0 m0X0 = s10.X0();
        if (m0X0 instanceof I) {
            return ((I) m0X0).c1();
        }
        if (m0X0 instanceof AbstractC2530d0) {
            return (AbstractC2530d0) m0X0;
        }
        throw new Ma.n();
    }

    public static final AbstractC2530d0 d(S s10) {
        n.g(s10, "<this>");
        M0 m0X0 = s10.X0();
        if (m0X0 instanceof I) {
            return ((I) m0X0).d1();
        }
        if (m0X0 instanceof AbstractC2530d0) {
            return (AbstractC2530d0) m0X0;
        }
        throw new Ma.n();
    }
}
