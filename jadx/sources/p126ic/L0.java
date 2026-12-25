package p126ic;

import kotlin.jvm.functions.Function1;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class L0 {
    /* JADX WARN: Multi-variable type inference failed */
    public static final S a(S s10) {
        n.g(s10, "<this>");
        if (s10 instanceof K0) {
            return ((K0) s10).m0();
        }
        return null;
    }

    public static final M0 b(M0 m10, S s10) {
        n.g(m10, "<this>");
        n.g(s10, "origin");
        return d(m10, a(s10));
    }

    public static final M0 c(M0 m10, S s10, Function1 function1) {
        n.g(m10, "<this>");
        n.g(s10, "origin");
        n.g(function1, "transform");
        S sA = a(s10);
        return d(m10, sA != null ? (S) function1.c(sA) : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final M0 d(M0 m10, S s10) {
        n.g(m10, "<this>");
        if (m10 instanceof K0) {
            return d(((K0) m10).M0(), s10);
        }
        if (s10 == null || n.c(s10, m10)) {
            return m10;
        }
        if (m10 instanceof AbstractC2530d0) {
            return new C2536g0((AbstractC2530d0) m10, s10);
        }
        if (m10 instanceof I) {
            return new K((I) m10, s10);
        }
        throw new Ma.n();
    }
}
