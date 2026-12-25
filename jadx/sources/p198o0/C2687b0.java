package p198o0;

import Ma.g;
import androidx.compose.ui.e;
import p026bb.n;

/* JADX INFO: renamed from: o0.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2687b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final I f40195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f40196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C2716y f40197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AbstractC2691d0 f40198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e.c f40199e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private e.c f40200f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private I.c f40201g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private I.c f40202h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final I.c f40203i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a f40204j;

    /* JADX INFO: renamed from: o0.b0$a */
    private final class a implements InterfaceC2709q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private e.c f40205a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f40206b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private I.c f40207c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private I.c f40208d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f40209e;

        public a(e.c cVar, int i10, I.c cVar2, I.c cVar3, boolean z10) {
            this.f40205a = cVar;
            this.f40206b = i10;
            this.f40207c = cVar2;
            this.f40208d = cVar3;
            this.f40209e = z10;
        }

        @Override // p198o0.InterfaceC2709q
        public boolean a(int i10, int i11) {
            I.c cVar = this.f40207c;
            int i12 = this.f40206b;
            return AbstractC2689c0.c((e.b) cVar.f7230q[i10 + i12], (e.b) this.f40208d.f7230q[i12 + i11]) != 0;
        }

        @Override // p198o0.InterfaceC2709q
        public void b(int i10, int i11) {
            e.c cVarK1 = this.f40205a.k1();
            n.d(cVarK1);
            C2687b0.d(C2687b0.this);
            if ((AbstractC2695f0.a(2) & cVarK1.o1()) != 0) {
                AbstractC2691d0 abstractC2691d0L1 = cVarK1.l1();
                n.d(abstractC2691d0L1);
                AbstractC2691d0 abstractC2691d0T2 = abstractC2691d0L1.t2();
                AbstractC2691d0 abstractC2691d0S2 = abstractC2691d0L1.s2();
                n.d(abstractC2691d0S2);
                if (abstractC2691d0T2 != null) {
                    abstractC2691d0T2.Z2(abstractC2691d0S2);
                }
                abstractC2691d0S2.a3(abstractC2691d0T2);
                C2687b0.this.v(this.f40205a, abstractC2691d0S2);
            }
            this.f40205a = C2687b0.this.h(cVarK1);
        }

        @Override // p198o0.InterfaceC2709q
        public void c(int i10) {
            int i11 = this.f40206b + i10;
            this.f40205a = C2687b0.this.g((e.b) this.f40208d.f7230q[i11], this.f40205a);
            C2687b0.d(C2687b0.this);
            if (!this.f40209e) {
                this.f40205a.G1(true);
                return;
            }
            e.c cVarK1 = this.f40205a.k1();
            n.d(cVarK1);
            AbstractC2691d0 abstractC2691d0L1 = cVarK1.l1();
            n.d(abstractC2691d0L1);
            D d10 = AbstractC2703k.d(this.f40205a);
            if (d10 != null) {
                E e10 = new E(C2687b0.this.m(), d10);
                this.f40205a.L1(e10);
                C2687b0.this.v(this.f40205a, e10);
                e10.a3(abstractC2691d0L1.t2());
                e10.Z2(abstractC2691d0L1);
                abstractC2691d0L1.a3(e10);
            } else {
                this.f40205a.L1(abstractC2691d0L1);
            }
            this.f40205a.u1();
            this.f40205a.A1();
            AbstractC2697g0.a(this.f40205a);
        }

        @Override // p198o0.InterfaceC2709q
        public void d(int i10, int i11) {
            e.c cVarK1 = this.f40205a.k1();
            n.d(cVarK1);
            this.f40205a = cVarK1;
            I.c cVar = this.f40207c;
            int i12 = this.f40206b;
            e.b bVar = (e.b) cVar.f7230q[i10 + i12];
            e.b bVar2 = (e.b) this.f40208d.f7230q[i12 + i11];
            if (n.c(bVar, bVar2)) {
                C2687b0.d(C2687b0.this);
            } else {
                C2687b0.this.F(bVar, bVar2, this.f40205a);
                C2687b0.d(C2687b0.this);
            }
        }

        public final void e(I.c cVar) {
            this.f40208d = cVar;
        }

        public final void f(I.c cVar) {
            this.f40207c = cVar;
        }

        public final void g(e.c cVar) {
            this.f40205a = cVar;
        }

        public final void h(int i10) {
            this.f40206b = i10;
        }

        public final void i(boolean z10) {
            this.f40209e = z10;
        }
    }

    /* JADX INFO: renamed from: o0.b0$b */
    public interface b {
    }

    /* JADX INFO: renamed from: o0.b0$c */
    public static final class c extends e.c {
        c() {
        }

        public String toString() {
            return "<Head>";
        }
    }

    public C2687b0(I i10) {
        this.f40195a = i10;
        c cVar = new c();
        cVar.C1(-1);
        this.f40196b = cVar;
        C2716y c2716y = new C2716y(i10);
        this.f40197c = c2716y;
        this.f40198d = c2716y;
        B0 b0M3 = c2716y.r2();
        this.f40199e = b0M3;
        this.f40200f = b0M3;
        this.f40203i = new I.c(new e[16], 0);
    }

    private final void A(int i10, I.c cVar, I.c cVar2, e.c cVar3, boolean z10) {
        AbstractC2685a0.e(cVar.o() - i10, cVar2.o() - i10, j(cVar3, i10, cVar, cVar2, z10));
        B();
    }

    private final void B() {
        int iO1 = 0;
        for (e.c cVarQ1 = this.f40199e.q1(); cVarQ1 != null && cVarQ1 != this.f40196b; cVarQ1 = cVarQ1.q1()) {
            iO1 |= cVarQ1.o1();
            cVarQ1.C1(iO1);
        }
    }

    private final e.c D(e.c cVar) {
        if (!(cVar == this.f40196b)) {
            p156l0.a.b("trimChain called on already trimmed chain");
        }
        e.c cVarK1 = this.f40196b.k1();
        if (cVarK1 == null) {
            cVarK1 = this.f40199e;
        }
        cVarK1.J1(null);
        this.f40196b.E1(null);
        this.f40196b.C1(-1);
        this.f40196b.L1(null);
        if (!(cVarK1 != this.f40196b)) {
            p156l0.a.b("trimChain did not update the head");
        }
        return cVarK1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F(e.b bVar, e.b bVar2, e.c cVar) {
        if ((bVar instanceof X) && (bVar2 instanceof X)) {
            AbstractC2689c0.e((X) bVar2, cVar);
            if (cVar.t1()) {
                AbstractC2697g0.e(cVar);
                return;
            } else {
                cVar.K1(true);
                return;
            }
        }
        if (!(cVar instanceof C2688c)) {
            p156l0.a.b("Unknown Modifier.Node type");
            return;
        }
        ((C2688c) cVar).P1(bVar2);
        if (cVar.t1()) {
            AbstractC2697g0.e(cVar);
        } else {
            cVar.K1(true);
        }
    }

    public static final /* synthetic */ b d(C2687b0 c2687b0) {
        c2687b0.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final e.c g(e.b bVar, e.c cVar) {
        e.c c2688c;
        if (bVar instanceof X) {
            c2688c = ((X) bVar).e();
            c2688c.H1(AbstractC2697g0.h(c2688c));
        } else {
            c2688c = new C2688c(bVar);
        }
        if (c2688c.t1()) {
            p156l0.a.b("A ModifierNodeElement cannot return an already attached node from create() ");
        }
        c2688c.G1(true);
        return q(c2688c, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final e.c h(e.c cVar) {
        if (cVar.t1()) {
            AbstractC2697g0.d(cVar);
            cVar.B1();
            cVar.v1();
        }
        return w(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int i() {
        return this.f40200f.j1();
    }

    private final a j(e.c cVar, int i10, I.c cVar2, I.c cVar3, boolean z10) {
        a aVar = this.f40204j;
        if (aVar == null) {
            a aVar2 = new a(cVar, i10, cVar2, cVar3, z10);
            this.f40204j = aVar2;
            return aVar2;
        }
        aVar.g(cVar);
        aVar.h(i10);
        aVar.f(cVar2);
        aVar.e(cVar3);
        aVar.i(z10);
        return aVar;
    }

    private final e.c q(e.c cVar, e.c cVar2) {
        e.c cVarK1 = cVar2.k1();
        if (cVarK1 != null) {
            cVarK1.J1(cVar);
            cVar.E1(cVarK1);
        }
        cVar2.E1(cVar);
        cVar.J1(cVar2);
        return cVar;
    }

    private final e.c u() {
        if (!(this.f40200f != this.f40196b)) {
            p156l0.a.b("padChain called on already padded chain");
        }
        e.c cVar = this.f40200f;
        cVar.J1(this.f40196b);
        this.f40196b.E1(cVar);
        return this.f40196b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v(e.c cVar, AbstractC2691d0 abstractC2691d0) {
        for (e.c cVarQ1 = cVar.q1(); cVarQ1 != null; cVarQ1 = cVarQ1.q1()) {
            if (cVarQ1 == this.f40196b) {
                I iW0 = this.f40195a.w0();
                abstractC2691d0.a3(iW0 != null ? iW0.W() : null);
                this.f40198d = abstractC2691d0;
                return;
            } else {
                if ((AbstractC2695f0.a(2) & cVarQ1.o1()) != 0) {
                    return;
                }
                cVarQ1.L1(abstractC2691d0);
            }
        }
    }

    private final e.c w(e.c cVar) {
        e.c cVarK1 = cVar.k1();
        e.c cVarQ1 = cVar.q1();
        if (cVarK1 != null) {
            cVarK1.J1(cVarQ1);
            cVar.E1(null);
        }
        if (cVarQ1 != null) {
            cVarQ1.E1(cVarK1);
            cVar.J1(null);
        }
        n.d(cVarQ1);
        return cVarQ1;
    }

    public final void C() {
        AbstractC2691d0 e10;
        AbstractC2691d0 abstractC2691d0 = this.f40197c;
        for (e.c cVarQ1 = this.f40199e.q1(); cVarQ1 != null; cVarQ1 = cVarQ1.q1()) {
            D d10 = AbstractC2703k.d(cVarQ1);
            if (d10 != null) {
                if (cVarQ1.l1() != null) {
                    AbstractC2691d0 abstractC2691d0L1 = cVarQ1.l1();
                    n.e(abstractC2691d0L1, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
                    e10 = (E) abstractC2691d0L1;
                    D dN3 = e10.n3();
                    e10.q3(d10);
                    if (dN3 != cVarQ1) {
                        e10.I2();
                    }
                } else {
                    e10 = new E(this.f40195a, d10);
                    cVarQ1.L1(e10);
                }
                abstractC2691d0.a3(e10);
                e10.Z2(abstractC2691d0);
                abstractC2691d0 = e10;
            } else {
                cVarQ1.L1(abstractC2691d0);
            }
        }
        I iW0 = this.f40195a.w0();
        abstractC2691d0.a3(iW0 != null ? iW0.W() : null);
        this.f40198d = abstractC2691d0;
    }

    public final void E(e eVar) {
        C2687b0 c2687b0;
        e.c cVarU = u();
        I.c cVar = this.f40201g;
        int i10 = 0;
        int iO = cVar != null ? cVar.o() : 0;
        I.c cVar2 = this.f40202h;
        if (cVar2 == null) {
            cVar2 = new I.c(new e.b[16], 0);
        }
        I.c cVarD = AbstractC2689c0.d(eVar, cVar2, this.f40203i);
        I.c cVar3 = null;
        if (cVarD.o() == iO) {
            e.c cVarK1 = cVarU.k1();
            int i11 = 0;
            while (cVarK1 != null && i11 < iO) {
                if (cVar == null) {
                    p156l0.a.c("expected prior modifier list to be non-empty");
                    throw new g();
                }
                e.b bVar = (e.b) cVar.f7230q[i11];
                e.b bVar2 = (e.b) cVarD.f7230q[i11];
                int iC = AbstractC2689c0.c(bVar, bVar2);
                if (iC == 0) {
                    cVarK1 = cVarK1.q1();
                    break;
                }
                if (iC == 1) {
                    F(bVar, bVar2, cVarK1);
                }
                cVarK1 = cVarK1.k1();
                i11++;
            }
            e.c cVar4 = cVarK1;
            if (i11 >= iO) {
                c2687b0 = this;
            } else {
                if (cVar == null) {
                    p156l0.a.c("expected prior modifier list to be non-empty");
                    throw new g();
                }
                if (cVar4 == null) {
                    p156l0.a.c("structuralUpdate requires a non-null tail");
                    throw new g();
                }
                c2687b0 = this;
                c2687b0.A(i11, cVar, cVarD, cVar4, !this.f40195a.K());
                i10 = 1;
            }
        } else {
            c2687b0 = this;
            if (c2687b0.f40195a.K() && iO == 0) {
                e.c cVarG = cVarU;
                while (i10 < cVarD.o()) {
                    cVarG = g((e.b) cVarD.f7230q[i10], cVarG);
                    i10++;
                }
                B();
            } else if (cVarD.o() != 0) {
                if (cVar == null) {
                    cVar = new I.c(new e.b[16], 0);
                }
                I.c cVar5 = cVar;
                c2687b0.A(0, cVar5, cVarD, cVarU, !c2687b0.f40195a.K());
                c2687b0 = c2687b0;
                cVar = cVar5;
            } else {
                if (cVar == null) {
                    p156l0.a.c("expected prior modifier list to be non-empty");
                    throw new g();
                }
                e.c cVarK2 = cVarU.k1();
                for (int i12 = 0; cVarK2 != null && i12 < cVar.o(); i12++) {
                    cVarK2 = h(cVarK2).k1();
                }
                C2716y c2716y = c2687b0.f40197c;
                I iW0 = c2687b0.f40195a.w0();
                c2716y.a3(iW0 != null ? iW0.W() : null);
                c2687b0.f40198d = c2687b0.f40197c;
            }
            i10 = 1;
        }
        c2687b0.f40201g = cVarD;
        if (cVar != null) {
            cVar.l();
            cVar3 = cVar;
        }
        c2687b0.f40202h = cVar3;
        c2687b0.f40200f = D(cVarU);
        if (i10 != 0) {
            C();
        }
    }

    public final e.c k() {
        return this.f40200f;
    }

    public final C2716y l() {
        return this.f40197c;
    }

    public final I m() {
        return this.f40195a;
    }

    public final AbstractC2691d0 n() {
        return this.f40198d;
    }

    public final e.c o() {
        return this.f40199e;
    }

    public final boolean p(int i10) {
        return (i10 & i()) != 0;
    }

    public final boolean r() {
        return this.f40196b.k1() != null;
    }

    public final void s() {
        for (e.c cVarK = k(); cVarK != null; cVarK = cVarK.k1()) {
            cVarK.u1();
        }
    }

    public final void t() {
        for (e.c cVarO = o(); cVarO != null; cVarO = cVarO.q1()) {
            if (cVarO.t1()) {
                cVarO.v1();
            }
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        if (this.f40200f == this.f40199e) {
            sb2.append("]");
        } else {
            for (e.c cVarK = k(); cVarK != null && cVarK != o(); cVarK = cVarK.k1()) {
                sb2.append(String.valueOf(cVarK));
                if (cVarK.k1() == this.f40199e) {
                    sb2.append("]");
                    break;
                }
                sb2.append(",");
            }
        }
        String string = sb2.toString();
        n.f(string, "toString(...)");
        return string;
    }

    public final void x() {
        for (e.c cVarO = o(); cVarO != null; cVarO = cVarO.q1()) {
            if (cVarO.t1()) {
                cVarO.z1();
            }
        }
        z();
        t();
    }

    public final void y() {
        for (e.c cVarK = k(); cVarK != null; cVarK = cVarK.k1()) {
            cVarK.A1();
            if (cVarK.n1()) {
                AbstractC2697g0.a(cVarK);
            }
            if (cVarK.s1()) {
                AbstractC2697g0.e(cVarK);
            }
            cVarK.G1(false);
            cVarK.K1(false);
        }
    }

    public final void z() {
        for (e.c cVarO = o(); cVarO != null; cVarO = cVarO.q1()) {
            if (cVarO.t1()) {
                cVarO.B1();
            }
        }
    }
}
