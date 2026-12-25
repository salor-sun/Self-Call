package expo.modules.kotlin.types;

import Na.AbstractC1199u;
import p026bb.n;
import p039ca.T;
import p039ca.a0;
import p039ca.d0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    public static final a0 a(a0 a0Var, a0 a0Var2) {
        n.g(a0Var, "<this>");
        n.g(a0Var2, "otherProvider");
        return new T(AbstractC1199u.o(a0Var, a0Var2));
    }

    public static final a0 b(a0 a0Var) {
        a0 a0VarA;
        return (a0Var == null || (a0VarA = a(a0Var, d0.f27875a)) == null) ? d0.f27875a : a0VarA;
    }
}
