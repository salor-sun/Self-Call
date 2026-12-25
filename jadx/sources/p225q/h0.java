package p225q;

import p026bb.n;
import p239r.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f41754a = new Object();

    public static final Object c(g0 g0Var, int i10) {
        Object obj;
        n.g(g0Var, "<this>");
        int iA = a.a(g0Var.f41751r, g0Var.f41753t, i10);
        if (iA < 0 || (obj = g0Var.f41752s[iA]) == f41754a) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(g0 g0Var) {
        int i10 = g0Var.f41753t;
        int[] iArr = g0Var.f41751r;
        Object[] objArr = g0Var.f41752s;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (obj != f41754a) {
                if (i12 != i11) {
                    iArr[i11] = iArr[i12];
                    objArr[i11] = obj;
                    objArr[i12] = null;
                }
                i11++;
            }
        }
        g0Var.f41750q = false;
        g0Var.f41753t = i11;
    }
}
