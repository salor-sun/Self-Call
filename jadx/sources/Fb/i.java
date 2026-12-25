package Fb;

import Ma.v;
import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p126ic.A0;
import p126ic.AbstractC2530d0;
import p126ic.B0;
import p126ic.D0;
import p126ic.E0;
import p126ic.F;
import p126ic.I0;
import p126ic.L;
import p126ic.N0;
import p126ic.S;
import p126ic.V;
import p126ic.W;
import p126ic.r0;
import p126ic.v0;
import p154kc.l;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.m0;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends E0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f5580e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Fb.a f5581f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Fb.a f5582g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f5583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final A0 f5584d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        I0 i10 = I0.COMMON;
        f5581f = b.b(i10, false, true, null, 5, null).l(c.FLEXIBLE_LOWER_BOUND);
        f5582g = b.b(i10, false, true, null, 5, null).l(c.FLEXIBLE_UPPER_BOUND);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i(A0 a10) {
        g gVar = new g();
        this.f5583c = gVar;
        if (a10 == null) {
            a10 = new A0(gVar, null, 2, 0 == true ? 1 : 0);
        }
        this.f5584d = a10;
    }

    private final Pair j(AbstractC2530d0 abstractC2530d0, InterfaceC2931e interfaceC2931e, Fb.a aVar) {
        if (abstractC2530d0.U0().b().isEmpty()) {
            return v.a(abstractC2530d0, Boolean.FALSE);
        }
        if (p209ob.i.d0(abstractC2530d0)) {
            B0 b10 = (B0) abstractC2530d0.S0().get(0);
            N0 n0B = b10.b();
            S type = b10.getType();
            n.f(type, "getType(...)");
            return v.a(V.k(abstractC2530d0.T0(), abstractC2530d0.U0(), AbstractC1199u.e(new D0(n0B, l(type, aVar))), abstractC2530d0.V0(), null, 16, null), Boolean.FALSE);
        }
        if (W.a(abstractC2530d0)) {
            return v.a(l.d(p154kc.k.f38667Z, abstractC2530d0.U0().toString()), Boolean.FALSE);
        }
        p027bc.k kVarE0 = interfaceC2931e.e0(this);
        n.f(kVarE0, "getMemberScope(...)");
        r0 r0VarT0 = abstractC2530d0.T0();
        v0 v0VarN = interfaceC2931e.n();
        n.f(v0VarN, "getTypeConstructor(...)");
        List<m0> listB = interfaceC2931e.n().b();
        n.f(listB, "getParameters(...)");
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listB, 10));
        for (m0 m0Var : listB) {
            g gVar = this.f5583c;
            n.d(m0Var);
            arrayList.add(F.b(gVar, m0Var, aVar, this.f5584d, null, 8, null));
        }
        return v.a(V.n(r0VarT0, v0VarN, arrayList, abstractC2530d0.V0(), kVarE0, new h(interfaceC2931e, this, abstractC2530d0, aVar)), Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2530d0 k(InterfaceC2931e interfaceC2931e, i iVar, AbstractC2530d0 abstractC2530d0, Fb.a aVar, p140jc.g gVar) {
        InterfaceC2931e interfaceC2931eB;
        n.g(gVar, "kotlinTypeRefiner");
        Qb.b bVarN = Yb.e.n(interfaceC2931e);
        if (bVarN == null || (interfaceC2931eB = gVar.b(bVarN)) == null || n.c(interfaceC2931eB, interfaceC2931e)) {
            return null;
        }
        return (AbstractC2530d0) iVar.j(abstractC2530d0, interfaceC2931eB, aVar).c();
    }

    private final S l(S s10, Fb.a aVar) {
        InterfaceC2934h interfaceC2934hR = s10.U0().r();
        if (interfaceC2934hR instanceof m0) {
            return l(this.f5584d.e((m0) interfaceC2934hR, aVar.j(true)), aVar);
        }
        if (!(interfaceC2934hR instanceof InterfaceC2931e)) {
            throw new IllegalStateException(("Unexpected declaration kind: " + interfaceC2934hR).toString());
        }
        InterfaceC2934h interfaceC2934hR2 = L.d(s10).U0().r();
        if (interfaceC2934hR2 instanceof InterfaceC2931e) {
            Pair pairJ = j(L.c(s10), (InterfaceC2931e) interfaceC2934hR, f5581f);
            AbstractC2530d0 abstractC2530d0 = (AbstractC2530d0) pairJ.getFirst();
            boolean zBooleanValue = ((Boolean) pairJ.getSecond()).booleanValue();
            Pair pairJ2 = j(L.d(s10), (InterfaceC2931e) interfaceC2934hR2, f5582g);
            AbstractC2530d0 abstractC2530d1 = (AbstractC2530d0) pairJ2.getFirst();
            return (zBooleanValue || ((Boolean) pairJ2.getSecond()).booleanValue()) ? new k(abstractC2530d0, abstractC2530d1) : V.e(abstractC2530d0, abstractC2530d1);
        }
        throw new IllegalStateException(("For some reason declaration for upper bound is not a class but \"" + interfaceC2934hR2 + "\" while for lower it's \"" + interfaceC2934hR + '\"').toString());
    }

    static /* synthetic */ S m(i iVar, S s10, Fb.a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aVar = new Fb.a(I0.COMMON, null, false, false, null, null, 62, null);
        }
        return iVar.l(s10, aVar);
    }

    @Override // p126ic.E0
    public boolean f() {
        return false;
    }

    @Override // p126ic.E0
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public D0 e(S s10) {
        n.g(s10, "key");
        return new D0(m(this, s10, null, 2, null));
    }

    public /* synthetic */ i(A0 a10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : a10);
    }
}
