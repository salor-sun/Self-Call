package Fb;

import Na.X;
import p026bb.n;
import p126ic.I0;
import p251rb.m0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    public static final a a(I0 i10, boolean z10, boolean z11, m0 m0Var) {
        n.g(i10, "<this>");
        return new a(i10, null, z11, z10, m0Var != null ? X.c(m0Var) : null, null, 34, null);
    }

    public static /* synthetic */ a b(I0 i10, boolean z10, boolean z11, m0 m0Var, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        if ((i11 & 4) != 0) {
            m0Var = null;
        }
        return a(i10, z10, z11, m0Var);
    }
}
