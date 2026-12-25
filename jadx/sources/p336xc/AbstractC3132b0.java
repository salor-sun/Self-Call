package p336xc;

import Cc.C0710h;
import Cc.K;
import Ma.D;
import Ma.q;
import Ma.r;
import Qa.e;
import Qa.i;
import p026bb.n;

/* JADX INFO: renamed from: xc.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3132b0 {
    public static final void a(AbstractC3130a0 abstractC3130a0, int i10) {
        e eVarE = abstractC3130a0.e();
        boolean z10 = i10 == 4;
        if (z10 || !(eVarE instanceof C0710h) || b(i10) != b(abstractC3130a0.f45338s)) {
            d(abstractC3130a0, eVarE, z10);
            return;
        }
        C0710h c0710h = (C0710h) eVarE;
        J j10 = c0710h.f2624t;
        i iVarA = c0710h.a();
        if (j10.W0(iVarA)) {
            j10.V0(iVarA, abstractC3130a0);
        } else {
            e(abstractC3130a0);
        }
    }

    public static final boolean b(int i10) {
        return i10 == 1 || i10 == 2;
    }

    public static final boolean c(int i10) {
        return i10 == 2;
    }

    public static final void d(AbstractC3130a0 abstractC3130a0, e eVar, boolean z10) {
        Object objH;
        Object objJ = abstractC3130a0.j();
        Throwable thG = abstractC3130a0.g(objJ);
        if (thG != null) {
            q.a aVar = q.f10928r;
            objH = r.a(thG);
        } else {
            q.a aVar2 = q.f10928r;
            objH = abstractC3130a0.h(objJ);
        }
        Object objB = q.b(objH);
        if (!z10) {
            eVar.H(objB);
            return;
        }
        n.e(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        C0710h c0710h = (C0710h) eVar;
        e eVar2 = c0710h.f2625u;
        Object obj = c0710h.f2627w;
        i iVarA = eVar2.a();
        Object objI = K.i(iVarA, obj);
        Y0 y0M = objI != K.f2607a ? H.m(eVar2, iVarA, objI) : null;
        try {
            c0710h.f2625u.H(objB);
            D d10 = D.f10906a;
        } finally {
            if (y0M == null || y0M.b1()) {
                K.f(iVarA, objI);
            }
        }
    }

    private static final void e(AbstractC3130a0 abstractC3130a0) {
        AbstractC3144h0 abstractC3144h0B = S0.f45317a.b();
        if (abstractC3144h0B.g1()) {
            abstractC3144h0B.c1(abstractC3130a0);
            return;
        }
        abstractC3144h0B.e1(true);
        try {
            d(abstractC3130a0, abstractC3130a0.e(), true);
            do {
            } while (abstractC3144h0B.j1());
        } catch (Throwable th) {
            try {
                abstractC3130a0.i(th);
            } finally {
                abstractC3144h0B.Z0(true);
            }
        }
    }
}
