package p126ic;

import Na.AbstractC1199u;
import Wb.q;
import Yb.e;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p026bb.n;
import p027bc.k;
import p140jc.g;
import p154kc.h;
import p154kc.l;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.l0;
import p251rb.m0;
import p293ub.A;

/* JADX INFO: loaded from: classes2.dex */
public final class V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final V f37842a = new V();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Function1 f37843b = a.f37844q;

    static final class a implements Function1 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f37844q = new a();

        a() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void c(g gVar) {
            n.g(gVar, "<unused var>");
            return null;
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AbstractC2530d0 f37845a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final v0 f37846b;

        public b(AbstractC2530d0 abstractC2530d0, v0 v0Var) {
            this.f37845a = abstractC2530d0;
            this.f37846b = v0Var;
        }

        public final AbstractC2530d0 a() {
            return this.f37845a;
        }

        public final v0 b() {
            return this.f37846b;
        }
    }

    private V() {
    }

    public static final AbstractC2530d0 c(l0 l0Var, List list) {
        n.g(l0Var, "<this>");
        n.g(list, "arguments");
        return new C2548m0(InterfaceC2552o0.a.f37899a, false).h(C2550n0.f37892e.a(null, l0Var, list), r0.f37907r.k());
    }

    private final k d(v0 v0Var, List list, g gVar) {
        InterfaceC2934h interfaceC2934hR = v0Var.r();
        if (interfaceC2934hR instanceof m0) {
            return ((m0) interfaceC2934hR).r().q();
        }
        if (interfaceC2934hR instanceof InterfaceC2931e) {
            if (gVar == null) {
                gVar = e.r(e.s(interfaceC2934hR));
            }
            return list.isEmpty() ? A.b((InterfaceC2931e) interfaceC2934hR, gVar) : A.a((InterfaceC2931e) interfaceC2934hR, w0.f37936c.b(v0Var, list), gVar);
        }
        if (interfaceC2934hR instanceof l0) {
            return l.a(h.SCOPE_FOR_ABBREVIATION_TYPE, true, ((l0) interfaceC2934hR).getName().toString());
        }
        if (v0Var instanceof Q) {
            return ((Q) v0Var).f();
        }
        throw new IllegalStateException("Unsupported classifier: " + interfaceC2934hR + " for constructor: " + v0Var);
    }

    public static final M0 e(AbstractC2530d0 abstractC2530d0, AbstractC2530d0 abstractC2530d1) {
        n.g(abstractC2530d0, "lowerBound");
        n.g(abstractC2530d1, "upperBound");
        return n.c(abstractC2530d0, abstractC2530d1) ? abstractC2530d0 : new J(abstractC2530d0, abstractC2530d1);
    }

    public static final AbstractC2530d0 f(r0 r0Var, q qVar, boolean z10) {
        n.g(r0Var, "attributes");
        n.g(qVar, "constructor");
        return m(r0Var, qVar, AbstractC1199u.l(), z10, l.a(h.INTEGER_LITERAL_TYPE_SCOPE, true, "unknown integer literal type"));
    }

    private final b g(v0 v0Var, g gVar, List list) {
        InterfaceC2934h interfaceC2934hF;
        InterfaceC2934h interfaceC2934hR = v0Var.r();
        if (interfaceC2934hR == null || (interfaceC2934hF = gVar.f(interfaceC2934hR)) == null) {
            return null;
        }
        if (interfaceC2934hF instanceof l0) {
            return new b(c((l0) interfaceC2934hF, list), null);
        }
        v0 v0VarQ = interfaceC2934hF.n().q(gVar);
        n.f(v0VarQ, "refine(...)");
        return new b(null, v0VarQ);
    }

    public static final AbstractC2530d0 h(r0 r0Var, InterfaceC2931e interfaceC2931e, List list) {
        n.g(r0Var, "attributes");
        n.g(interfaceC2931e, "descriptor");
        n.g(list, "arguments");
        v0 v0VarN = interfaceC2931e.n();
        n.f(v0VarN, "getTypeConstructor(...)");
        return k(r0Var, v0VarN, list, false, null, 16, null);
    }

    public static final AbstractC2530d0 i(r0 r0Var, v0 v0Var, List list, boolean z10) {
        n.g(r0Var, "attributes");
        n.g(v0Var, "constructor");
        n.g(list, "arguments");
        return k(r0Var, v0Var, list, z10, null, 16, null);
    }

    public static final AbstractC2530d0 j(r0 r0Var, v0 v0Var, List list, boolean z10, g gVar) {
        n.g(r0Var, "attributes");
        n.g(v0Var, "constructor");
        n.g(list, "arguments");
        if (!r0Var.isEmpty() || !list.isEmpty() || z10 || v0Var.r() == null) {
            return n(r0Var, v0Var, list, z10, f37842a.d(v0Var, list, gVar), new T(v0Var, list, r0Var, z10));
        }
        InterfaceC2934h interfaceC2934hR = v0Var.r();
        n.d(interfaceC2934hR);
        AbstractC2530d0 abstractC2530d0R = interfaceC2934hR.r();
        n.f(abstractC2530d0R, "getDefaultType(...)");
        return abstractC2530d0R;
    }

    public static /* synthetic */ AbstractC2530d0 k(r0 r0Var, v0 v0Var, List list, boolean z10, g gVar, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            gVar = null;
        }
        return j(r0Var, v0Var, list, z10, gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2530d0 l(v0 v0Var, List list, r0 r0Var, boolean z10, g gVar) {
        n.g(gVar, "refiner");
        b bVarG = f37842a.g(v0Var, gVar, list);
        if (bVarG == null) {
            return null;
        }
        AbstractC2530d0 abstractC2530d0A = bVarG.a();
        if (abstractC2530d0A != null) {
            return abstractC2530d0A;
        }
        v0 v0VarB = bVarG.b();
        n.d(v0VarB);
        return j(r0Var, v0VarB, list, z10, gVar);
    }

    public static final AbstractC2530d0 m(r0 r0Var, v0 v0Var, List list, boolean z10, k kVar) {
        n.g(r0Var, "attributes");
        n.g(v0Var, "constructor");
        n.g(list, "arguments");
        n.g(kVar, "memberScope");
        C2532e0 c2532e0 = new C2532e0(v0Var, list, z10, kVar, new U(v0Var, list, r0Var, z10, kVar));
        return r0Var.isEmpty() ? c2532e0 : new C2534f0(c2532e0, r0Var);
    }

    public static final AbstractC2530d0 n(r0 r0Var, v0 v0Var, List list, boolean z10, k kVar, Function1 function1) {
        n.g(r0Var, "attributes");
        n.g(v0Var, "constructor");
        n.g(list, "arguments");
        n.g(kVar, "memberScope");
        n.g(function1, "refinedTypeFactory");
        C2532e0 c2532e0 = new C2532e0(v0Var, list, z10, kVar, function1);
        return r0Var.isEmpty() ? c2532e0 : new C2534f0(c2532e0, r0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2530d0 o(v0 v0Var, List list, r0 r0Var, boolean z10, k kVar, g gVar) {
        n.g(gVar, "kotlinTypeRefiner");
        b bVarG = f37842a.g(v0Var, gVar, list);
        if (bVarG == null) {
            return null;
        }
        AbstractC2530d0 abstractC2530d0A = bVarG.a();
        if (abstractC2530d0A != null) {
            return abstractC2530d0A;
        }
        v0 v0VarB = bVarG.b();
        n.d(v0VarB);
        return m(r0Var, v0VarB, list, z10, kVar);
    }
}
