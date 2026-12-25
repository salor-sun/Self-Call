package p126ic;

import Tb.w;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p140jc.e;
import p140jc.g;
import p196nc.d;
import p251rb.m0;

/* JADX INFO: loaded from: classes2.dex */
public final class J extends I implements InterfaceC2559w {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final a f37803u = new a(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static boolean f37804v;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f37805t;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(AbstractC2530d0 abstractC2530d0, AbstractC2530d0 abstractC2530d1) {
        super(abstractC2530d0, abstractC2530d1);
        n.g(abstractC2530d0, "lowerBound");
        n.g(abstractC2530d1, "upperBound");
    }

    private final void g1() {
        if (!f37804v || this.f37805t) {
            return;
        }
        this.f37805t = true;
        L.b(c1());
        L.b(d1());
        n.c(c1(), d1());
        e.f38407a.c(c1(), d1());
    }

    @Override // p126ic.InterfaceC2559w
    public boolean J0() {
        return (c1().U0().r() instanceof m0) && n.c(c1().U0(), d1().U0());
    }

    @Override // p126ic.M0
    public M0 Y0(boolean z10) {
        return V.e(c1().Y0(z10), d1().Y0(z10));
    }

    @Override // p126ic.M0
    public M0 a1(r0 r0Var) {
        n.g(r0Var, "newAttributes");
        return V.e(c1().a1(r0Var), d1().a1(r0Var));
    }

    @Override // p126ic.I
    public AbstractC2530d0 b1() {
        g1();
        return c1();
    }

    @Override // p126ic.I
    public String e1(Tb.n nVar, w wVar) {
        n.g(nVar, "renderer");
        n.g(wVar, "options");
        if (!wVar.g()) {
            return nVar.P(nVar.S(c1()), nVar.S(d1()), d.n(this));
        }
        return '(' + nVar.S(c1()) + ".." + nVar.S(d1()) + ')';
    }

    @Override // p126ic.M0
    /* JADX INFO: renamed from: f1, reason: merged with bridge method [inline-methods] */
    public I e1(g gVar) {
        n.g(gVar, "kotlinTypeRefiner");
        S sA = gVar.a(c1());
        n.e(sA, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        S sA2 = gVar.a(d1());
        n.e(sA2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new J((AbstractC2530d0) sA, (AbstractC2530d0) sA2);
    }

    @Override // p126ic.I
    public String toString() {
        return '(' + c1() + ".." + d1() + ')';
    }

    @Override // p126ic.InterfaceC2559w
    public S x0(S s10) {
        M0 m0E;
        n.g(s10, "replacement");
        M0 m0X0 = s10.X0();
        if (m0X0 instanceof I) {
            m0E = m0X0;
        } else {
            if (!(m0X0 instanceof AbstractC2530d0)) {
                throw new Ma.n();
            }
            AbstractC2530d0 abstractC2530d0 = (AbstractC2530d0) m0X0;
            m0E = V.e(abstractC2530d0, abstractC2530d0.Y0(true));
        }
        return L0.b(m0E, m0X0);
    }
}
