package p198o0;

import I.c;
import K0.d;
import Ma.g;
import androidx.compose.ui.e;
import p026bb.n;
import p156l0.a;
import p170m0.i;

/* JADX INFO: renamed from: o0.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2703k {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(c cVar, e.c cVar2, boolean z10) {
        c cVarE = e(l(cVar2), z10);
        int iO = cVarE.o() - 1;
        Object[] objArr = cVarE.f7230q;
        if (iO < objArr.length) {
            while (iO >= 0) {
                cVar.b(((I) objArr[iO]).q0().k());
                iO--;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final D d(e.c cVar) {
        if ((AbstractC2695f0.a(2) & cVar.o1()) != 0) {
            if (cVar instanceof D) {
                return (D) cVar;
            }
            if (cVar instanceof AbstractC2705m) {
                e.c cVarN1 = ((AbstractC2705m) cVar).N1();
                while (cVarN1 != 0) {
                    if (cVarN1 instanceof D) {
                        return (D) cVarN1;
                    }
                    cVarN1 = (!(cVarN1 instanceof AbstractC2705m) || (AbstractC2695f0.a(2) & cVarN1.o1()) == 0) ? cVarN1.k1() : ((AbstractC2705m) cVarN1).N1();
                }
            }
        }
        return null;
    }

    private static final c e(I i10, boolean z10) {
        return z10 ? i10.E0() : i10.F0();
    }

    public static final boolean f(InterfaceC2702j interfaceC2702j, int i10) {
        return (interfaceC2702j.e0().j1() & i10) != 0;
    }

    public static final boolean g(InterfaceC2702j interfaceC2702j) {
        return interfaceC2702j.e0() == interfaceC2702j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e.c h(c cVar) {
        if (cVar == null || cVar.o() == 0) {
            return null;
        }
        return (e.c) cVar.t(cVar.o() - 1);
    }

    public static final AbstractC2691d0 i(InterfaceC2702j interfaceC2702j, int i10) {
        AbstractC2691d0 abstractC2691d0L1 = interfaceC2702j.e0().l1();
        n.d(abstractC2691d0L1);
        if (abstractC2691d0L1.r2() != interfaceC2702j || !AbstractC2697g0.i(i10)) {
            return abstractC2691d0L1;
        }
        AbstractC2691d0 abstractC2691d0S2 = abstractC2691d0L1.s2();
        n.d(abstractC2691d0S2);
        return abstractC2691d0S2;
    }

    public static final d j(InterfaceC2702j interfaceC2702j) {
        return l(interfaceC2702j).Q();
    }

    public static final i k(InterfaceC2702j interfaceC2702j) {
        if (!interfaceC2702j.e0().t1()) {
            a.b("Cannot get LayoutCoordinates, Modifier.Node is not attached.");
        }
        i iVarV = i(interfaceC2702j, AbstractC2695f0.a(2)).v();
        if (!iVarV.a()) {
            a.b("LayoutCoordinates is not attached.");
        }
        return iVarV;
    }

    public static final I l(InterfaceC2702j interfaceC2702j) {
        AbstractC2691d0 abstractC2691d0L1 = interfaceC2702j.e0().l1();
        if (abstractC2691d0L1 != null) {
            return abstractC2691d0L1.p1();
        }
        a.c("Cannot obtain node coordinator. Is the Modifier.Node attached?");
        throw new g();
    }

    public static final n0 m(InterfaceC2702j interfaceC2702j) {
        n0 n0VarV0 = l(interfaceC2702j).v0();
        if (n0VarV0 != null) {
            return n0VarV0;
        }
        a.c("This node does not have an owner.");
        throw new g();
    }

    public static final p296v0.n n(InterfaceC2702j interfaceC2702j) {
        return l(interfaceC2702j);
    }
}
