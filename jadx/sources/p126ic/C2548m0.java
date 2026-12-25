package p126ic;

import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p027bc.k;
import p154kc.l;
import p196nc.d;
import p251rb.InterfaceC2934h;
import p251rb.l0;
import p251rb.m0;
import p265sb.c;
import p265sb.h;

/* JADX INFO: renamed from: ic.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2548m0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f37887c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final C2548m0 f37888d = new C2548m0(InterfaceC2552o0.a.f37899a, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2552o0 f37889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f37890b;

    /* JADX INFO: renamed from: ic.m0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(int i10, l0 l0Var) {
            if (i10 <= 100) {
                return;
            }
            throw new AssertionError("Too deep recursion while expanding type alias " + l0Var.getName());
        }

        private a() {
        }
    }

    public C2548m0(InterfaceC2552o0 interfaceC2552o0, boolean z10) {
        n.g(interfaceC2552o0, "reportStrategy");
        this.f37889a = interfaceC2552o0;
        this.f37890b = z10;
    }

    private final void a(h hVar, h hVar2) {
        HashSet hashSet = new HashSet();
        Iterator it = hVar.iterator();
        while (it.hasNext()) {
            hashSet.add(((c) it.next()).f());
        }
        Iterator it2 = hVar2.iterator();
        while (it2.hasNext()) {
            c cVar = (c) it2.next();
            if (hashSet.contains(cVar.f())) {
                this.f37889a.d(cVar);
            }
        }
    }

    private final void b(S s10, S s11) {
        G0 g0F = G0.f(s11);
        n.f(g0F, "create(...)");
        int i10 = 0;
        for (Object obj : s11.S0()) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                AbstractC1199u.v();
            }
            B0 b10 = (B0) obj;
            if (!b10.a()) {
                S type = b10.getType();
                n.f(type, "getType(...)");
                if (!d.g(type)) {
                    B0 b11 = (B0) s10.S0().get(i10);
                    m0 m0Var = (m0) s10.U0().b().get(i10);
                    if (this.f37890b) {
                        InterfaceC2552o0 interfaceC2552o0 = this.f37889a;
                        S type2 = b11.getType();
                        n.f(type2, "getType(...)");
                        S type3 = b10.getType();
                        n.f(type3, "getType(...)");
                        n.d(m0Var);
                        interfaceC2552o0.b(g0F, type2, type3, m0Var);
                    }
                }
            }
            i10 = i11;
        }
    }

    private final AbstractC2530d0 c(AbstractC2530d0 abstractC2530d0, r0 r0Var) {
        return W.a(abstractC2530d0) ? abstractC2530d0 : F0.f(abstractC2530d0, null, g(abstractC2530d0, r0Var), 1, null);
    }

    private final AbstractC2530d0 d(AbstractC2530d0 abstractC2530d0, S s10) {
        AbstractC2530d0 abstractC2530d0R = J0.r(abstractC2530d0, s10.V0());
        n.f(abstractC2530d0R, "makeNullableIfNeeded(...)");
        return abstractC2530d0R;
    }

    private final AbstractC2530d0 e(AbstractC2530d0 abstractC2530d0, S s10) {
        return c(d(abstractC2530d0, s10), s10.T0());
    }

    private final AbstractC2530d0 f(C2550n0 c2550n0, r0 r0Var, boolean z10) {
        v0 v0VarN = c2550n0.b().n();
        n.f(v0VarN, "getTypeConstructor(...)");
        return V.m(r0Var, v0VarN, c2550n0.a(), z10, k.b.f27407b);
    }

    private final r0 g(S s10, r0 r0Var) {
        return W.a(s10) ? s10.T0() : r0Var.r(s10.T0());
    }

    private final B0 i(B0 b10, C2550n0 c2550n0, int i10) {
        M0 m0X0 = b10.getType().X0();
        if (!E.a(m0X0)) {
            AbstractC2530d0 abstractC2530d0A = F0.a(m0X0);
            if (!W.a(abstractC2530d0A) && d.E(abstractC2530d0A)) {
                v0 v0VarU0 = abstractC2530d0A.U0();
                InterfaceC2934h interfaceC2934hR = v0VarU0.r();
                v0VarU0.b().size();
                abstractC2530d0A.S0().size();
                if (!(interfaceC2934hR instanceof m0)) {
                    if (!(interfaceC2934hR instanceof l0)) {
                        AbstractC2530d0 abstractC2530d0L = l(abstractC2530d0A, c2550n0, i10);
                        b(abstractC2530d0A, abstractC2530d0L);
                        return new D0(b10.b(), abstractC2530d0L);
                    }
                    l0 l0Var = (l0) interfaceC2934hR;
                    if (c2550n0.d(l0Var)) {
                        this.f37889a.c(l0Var);
                        return new D0(N0.INVARIANT, l.d(p154kc.k.f38633I, l0Var.getName().toString()));
                    }
                    List listS0 = abstractC2530d0A.S0();
                    ArrayList arrayList = new ArrayList(AbstractC1199u.w(listS0, 10));
                    int i11 = 0;
                    for (Object obj : listS0) {
                        int i12 = i11 + 1;
                        if (i11 < 0) {
                            AbstractC1199u.v();
                        }
                        arrayList.add(k((B0) obj, c2550n0, (m0) v0VarU0.b().get(i11), i10 + 1));
                        i11 = i12;
                    }
                    AbstractC2530d0 abstractC2530d0J = j(C2550n0.f37892e.a(c2550n0, l0Var, arrayList), abstractC2530d0A.T0(), abstractC2530d0A.V0(), i10 + 1, false);
                    AbstractC2530d0 abstractC2530d0L2 = l(abstractC2530d0A, c2550n0, i10);
                    if (!E.a(abstractC2530d0J)) {
                        abstractC2530d0J = AbstractC2538h0.j(abstractC2530d0J, abstractC2530d0L2);
                    }
                    return new D0(b10.b(), abstractC2530d0J);
                }
            }
        }
        return b10;
    }

    private final AbstractC2530d0 j(C2550n0 c2550n0, r0 r0Var, boolean z10, int i10, boolean z11) {
        B0 b0K = k(new D0(N0.INVARIANT, c2550n0.b().w0()), c2550n0, null, i10);
        S type = b0K.getType();
        n.f(type, "getType(...)");
        AbstractC2530d0 abstractC2530d0A = F0.a(type);
        if (W.a(abstractC2530d0A)) {
            return abstractC2530d0A;
        }
        b0K.b();
        a(abstractC2530d0A.getAnnotations(), AbstractC2556t.a(r0Var));
        AbstractC2530d0 abstractC2530d0R = J0.r(c(abstractC2530d0A, r0Var), z10);
        n.f(abstractC2530d0R, "let(...)");
        return z11 ? AbstractC2538h0.j(abstractC2530d0R, f(c2550n0, r0Var, z10)) : abstractC2530d0R;
    }

    private final B0 k(B0 b10, C2550n0 c2550n0, m0 m0Var, int i10) {
        N0 n0O;
        N0 n10;
        N0 n11;
        f37887c.b(i10, c2550n0.b());
        if (b10.a()) {
            n.d(m0Var);
            B0 b0S = J0.s(m0Var);
            n.f(b0S, "makeStarProjection(...)");
            return b0S;
        }
        S type = b10.getType();
        n.f(type, "getType(...)");
        B0 b0C = c2550n0.c(type.U0());
        if (b0C == null) {
            return i(b10, c2550n0, i10);
        }
        if (b0C.a()) {
            n.d(m0Var);
            B0 b0S2 = J0.s(m0Var);
            n.f(b0S2, "makeStarProjection(...)");
            return b0S2;
        }
        M0 m0X0 = b0C.getType().X0();
        N0 n0B = b0C.b();
        n.f(n0B, "getProjectionKind(...)");
        N0 n0B2 = b10.b();
        n.f(n0B2, "getProjectionKind(...)");
        if (n0B2 != n0B && n0B2 != (n11 = N0.INVARIANT)) {
            if (n0B == n11) {
                n0B = n0B2;
            } else {
                this.f37889a.a(c2550n0.b(), m0Var, m0X0);
            }
        }
        if (m0Var == null || (n0O = m0Var.o()) == null) {
            n0O = N0.INVARIANT;
        }
        if (n0O != n0B && n0O != (n10 = N0.INVARIANT)) {
            if (n0B == n10) {
                n0B = n10;
            } else {
                this.f37889a.a(c2550n0.b(), m0Var, m0X0);
            }
        }
        a(type.getAnnotations(), m0X0.getAnnotations());
        return new D0(n0B, e(F0.a(m0X0), type));
    }

    private final AbstractC2530d0 l(AbstractC2530d0 abstractC2530d0, C2550n0 c2550n0, int i10) {
        v0 v0VarU0 = abstractC2530d0.U0();
        List listS0 = abstractC2530d0.S0();
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listS0, 10));
        int i11 = 0;
        for (Object obj : listS0) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                AbstractC1199u.v();
            }
            B0 b10 = (B0) obj;
            B0 b0K = k(b10, c2550n0, (m0) v0VarU0.b().get(i11), i10 + 1);
            if (!b0K.a()) {
                b0K = new D0(b0K.b(), J0.q(b0K.getType(), b10.getType().V0()));
            }
            arrayList.add(b0K);
            i11 = i12;
        }
        return F0.f(abstractC2530d0, arrayList, null, 2, null);
    }

    public final AbstractC2530d0 h(C2550n0 c2550n0, r0 r0Var) {
        n.g(c2550n0, "typeAliasExpansion");
        n.g(r0Var, "attributes");
        return j(c2550n0, r0Var, false, 0, true);
    }
}
