package p198o0;

import androidx.compose.ui.e;
import p026bb.n;
import p156l0.a;

/* JADX INFO: renamed from: o0.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2705m extends e.c {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final int f40311E = AbstractC2697g0.g(this);

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private e.c f40312F;

    private final void Q1(int i10, boolean z10) {
        e.c cVarK1;
        int iO1 = o1();
        H1(i10);
        if (iO1 != i10) {
            if (AbstractC2703k.g(this)) {
                C1(i10);
            }
            if (t1()) {
                e.c cVarE0 = e0();
                e.c cVarQ1 = this;
                while (cVarQ1 != null) {
                    i10 |= cVarQ1.o1();
                    cVarQ1.H1(i10);
                    if (cVarQ1 == cVarE0) {
                        break;
                    } else {
                        cVarQ1 = cVarQ1.q1();
                    }
                }
                if (z10 && cVarQ1 == cVarE0) {
                    i10 = AbstractC2697g0.h(cVarE0);
                    cVarE0.H1(i10);
                }
                int iJ1 = i10 | ((cVarQ1 == null || (cVarK1 = cVarQ1.k1()) == null) ? 0 : cVarK1.j1());
                while (cVarQ1 != null) {
                    iJ1 |= cVarQ1.o1();
                    cVarQ1.C1(iJ1);
                    cVarQ1 = cVarQ1.q1();
                }
            }
        }
    }

    private final void R1(int i10, e.c cVar) {
        int iO1 = o1();
        if ((i10 & AbstractC2695f0.a(2)) == 0 || (AbstractC2695f0.a(2) & iO1) == 0 || (this instanceof D)) {
            return;
        }
        a.b("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + cVar);
    }

    @Override // androidx.compose.ui.e.c
    public void A1() {
        for (e.c cVarN1 = N1(); cVarN1 != null; cVarN1 = cVarN1.k1()) {
            cVarN1.A1();
        }
        super.A1();
    }

    @Override // androidx.compose.ui.e.c
    public void B1() {
        super.B1();
        for (e.c cVarN1 = N1(); cVarN1 != null; cVarN1 = cVarN1.k1()) {
            cVarN1.B1();
        }
    }

    @Override // androidx.compose.ui.e.c
    public void D1(e.c cVar) {
        super.D1(cVar);
        for (e.c cVarN1 = N1(); cVarN1 != null; cVarN1 = cVarN1.k1()) {
            cVarN1.D1(cVar);
        }
    }

    @Override // androidx.compose.ui.e.c
    public void L1(AbstractC2691d0 abstractC2691d0) {
        super.L1(abstractC2691d0);
        for (e.c cVarN1 = N1(); cVarN1 != null; cVarN1 = cVarN1.k1()) {
            cVarN1.L1(abstractC2691d0);
        }
    }

    protected final InterfaceC2702j M1(InterfaceC2702j interfaceC2702j) {
        e.c cVarE0 = interfaceC2702j.e0();
        if (cVarE0 != interfaceC2702j) {
            e.c cVar = interfaceC2702j instanceof e.c ? (e.c) interfaceC2702j : null;
            e.c cVarQ1 = cVar != null ? cVar.q1() : null;
            if (cVarE0 == e0() && n.c(cVarQ1, this)) {
                return interfaceC2702j;
            }
            throw new IllegalStateException("Cannot delegate to an already delegated node");
        }
        if (cVarE0.t1()) {
            a.b("Cannot delegate to an already attached node");
        }
        cVarE0.D1(e0());
        int iO1 = o1();
        int iH = AbstractC2697g0.h(cVarE0);
        cVarE0.H1(iH);
        R1(iH, cVarE0);
        cVarE0.E1(this.f40312F);
        this.f40312F = cVarE0;
        cVarE0.J1(this);
        Q1(o1() | iH, false);
        if (t1()) {
            if ((iH & AbstractC2695f0.a(2)) == 0 || (iO1 & AbstractC2695f0.a(2)) != 0) {
                L1(l1());
            } else {
                C2687b0 c2687b0Q0 = AbstractC2703k.l(this).q0();
                e0().L1(null);
                c2687b0Q0.C();
            }
            cVarE0.u1();
            cVarE0.A1();
            AbstractC2697g0.a(cVarE0);
        }
        return interfaceC2702j;
    }

    public final e.c N1() {
        return this.f40312F;
    }

    public final int O1() {
        return this.f40311E;
    }

    protected final void P1(InterfaceC2702j interfaceC2702j) {
        e.c cVar = null;
        for (e.c cVarK1 = this.f40312F; cVarK1 != null; cVarK1 = cVarK1.k1()) {
            if (cVarK1 == interfaceC2702j) {
                if (cVarK1.t1()) {
                    AbstractC2697g0.d(cVarK1);
                    cVarK1.B1();
                    cVarK1.v1();
                }
                cVarK1.D1(cVarK1);
                cVarK1.C1(0);
                if (cVar == null) {
                    this.f40312F = cVarK1.k1();
                } else {
                    cVar.E1(cVarK1.k1());
                }
                cVarK1.E1(null);
                cVarK1.J1(null);
                int iO1 = o1();
                int iH = AbstractC2697g0.h(this);
                Q1(iH, true);
                if (t1() && (iO1 & AbstractC2695f0.a(2)) != 0 && (AbstractC2695f0.a(2) & iH) == 0) {
                    C2687b0 c2687b0Q0 = AbstractC2703k.l(this).q0();
                    e0().L1(null);
                    c2687b0Q0.C();
                    return;
                }
                return;
            }
            cVar = cVarK1;
        }
        throw new IllegalStateException(("Could not find delegate: " + interfaceC2702j).toString());
    }

    @Override // androidx.compose.ui.e.c
    public void u1() {
        super.u1();
        for (e.c cVarN1 = N1(); cVarN1 != null; cVarN1 = cVarN1.k1()) {
            cVarN1.L1(l1());
            if (!cVarN1.t1()) {
                cVarN1.u1();
            }
        }
    }

    @Override // androidx.compose.ui.e.c
    public void v1() {
        for (e.c cVarN1 = N1(); cVarN1 != null; cVarN1 = cVarN1.k1()) {
            cVarN1.v1();
        }
        super.v1();
    }

    @Override // androidx.compose.ui.e.c
    public void z1() {
        super.z1();
        for (e.c cVarN1 = N1(); cVarN1 != null; cVarN1 = cVarN1.k1()) {
            cVarN1.z1();
        }
    }
}
