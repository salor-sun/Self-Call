package p126ic;

import p026bb.n;
import p265sb.h;

/* JADX INFO: loaded from: classes2.dex */
public abstract class s0 {
    public static final r0 a(r0 r0Var, h hVar) {
        r0 r0VarZ;
        n.g(r0Var, "<this>");
        n.g(hVar, "newAnnotations");
        if (AbstractC2556t.a(r0Var) == hVar) {
            return r0Var;
        }
        C2555s c2555sB = AbstractC2556t.b(r0Var);
        if (c2555sB != null && (r0VarZ = r0Var.z(c2555sB)) != null) {
            r0Var = r0VarZ;
        }
        return (hVar.iterator().hasNext() || !hVar.isEmpty()) ? r0Var.y(new C2555s(hVar)) : r0Var;
    }

    public static final r0 b(h hVar) {
        n.g(hVar, "<this>");
        return q0.a.a(C2560x.f37939a, hVar, null, null, 6, null);
    }
}
