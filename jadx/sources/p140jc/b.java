package p140jc;

import Qb.c;
import java.util.Collection;
import java.util.List;
import p026bb.E;
import p026bb.n;
import p126ic.AbstractC2530d0;
import p126ic.B0;
import p126ic.C2536g0;
import p126ic.C2561y;
import p126ic.G0;
import p126ic.H0;
import p126ic.I;
import p126ic.InterfaceC2524a0;
import p126ic.InterfaceC2528c0;
import p126ic.J0;
import p126ic.M0;
import p126ic.N0;
import p126ic.Q;
import p126ic.S;
import p126ic.V;
import p126ic.W;
import p126ic.u0;
import p126ic.v0;
import p126ic.w0;
import p182mc.e;
import p182mc.f;
import p182mc.g;
import p182mc.i;
import p182mc.j;
import p182mc.k;
import p182mc.l;
import p182mc.m;
import p182mc.p;
import p182mc.q;
import p182mc.s;
import p182mc.t;
import p182mc.v;
import p196nc.d;
import p209ob.o;
import p251rb.A;
import p251rb.EnumC2932f;
import p251rb.F;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.l0;
import p251rb.m0;

/* JADX INFO: loaded from: classes2.dex */
public interface b extends H0, t {

    public static final class a {

        /* JADX INFO: renamed from: jc.b$a$a, reason: collision with other inner class name */
        public static final class C0499a extends u0.c.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ b f38405a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ G0 f38406b;

            C0499a(b bVar, G0 g10) {
                this.f38405a = bVar;
                this.f38406b = g10;
            }

            @Override // ic.u0.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public k a(u0 u0Var, i iVar) {
                n.g(u0Var, "state");
                n.g(iVar, "type");
                b bVar = this.f38405a;
                G0 g10 = this.f38406b;
                i iVarC0 = bVar.c0(iVar);
                n.e(iVarC0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.KotlinType");
                S sN = g10.n((S) iVarC0, N0.INVARIANT);
                n.f(sN, "safeSubstitute(...)");
                k kVarE = bVar.e((i) sN);
                n.d(kVarE);
                return kVarE;
            }
        }

        public static boolean A(b bVar, i iVar, c cVar) {
            n.g(iVar, "$receiver");
            n.g(cVar, "fqName");
            if (iVar instanceof S) {
                return ((S) iVar).getAnnotations().k(cVar);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + E.b(iVar.getClass())).toString());
        }

        public static boolean B(b bVar, q qVar, p pVar) {
            n.g(qVar, "$receiver");
            if (!(qVar instanceof m0)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + qVar + ", " + E.b(qVar.getClass())).toString());
            }
            m0 m0Var = (m0) qVar;
            if (pVar == null ? true : pVar instanceof v0) {
                return d.r(m0Var, (v0) pVar, null, 4, null);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + m0Var + ", " + E.b(m0Var.getClass())).toString());
        }

        public static boolean C(b bVar, j jVar, j jVar2) {
            n.g(jVar, "a");
            n.g(jVar2, "b");
            if (!(jVar instanceof AbstractC2530d0)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + jVar + ", " + E.b(jVar.getClass())).toString());
            }
            if (jVar2 instanceof AbstractC2530d0) {
                return ((AbstractC2530d0) jVar).S0() == ((AbstractC2530d0) jVar2).S0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + jVar2 + ", " + E.b(jVar2.getClass())).toString());
        }

        public static i D(b bVar, Collection collection) {
            n.g(collection, "types");
            return d.a(collection);
        }

        public static boolean E(b bVar, p pVar) {
            n.g(pVar, "$receiver");
            if (pVar instanceof v0) {
                return p209ob.i.x0((v0) pVar, o.a.f40925b);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + pVar + ", " + E.b(pVar.getClass())).toString());
        }

        public static boolean F(b bVar, p pVar) {
            n.g(pVar, "$receiver");
            if (pVar instanceof v0) {
                return ((v0) pVar).r() instanceof InterfaceC2931e;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + pVar + ", " + E.b(pVar.getClass())).toString());
        }

        public static boolean G(b bVar, p pVar) {
            n.g(pVar, "$receiver");
            if (pVar instanceof v0) {
                InterfaceC2934h interfaceC2934hR = ((v0) pVar).r();
                InterfaceC2931e interfaceC2931e = interfaceC2934hR instanceof InterfaceC2931e ? (InterfaceC2931e) interfaceC2934hR : null;
                return (interfaceC2931e == null || !F.a(interfaceC2931e) || interfaceC2931e.l() == EnumC2932f.ENUM_ENTRY || interfaceC2931e.l() == EnumC2932f.ANNOTATION_CLASS) ? false : true;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + pVar + ", " + E.b(pVar.getClass())).toString());
        }

        public static boolean H(b bVar, p pVar) {
            n.g(pVar, "$receiver");
            if (pVar instanceof v0) {
                return ((v0) pVar).s();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + pVar + ", " + E.b(pVar.getClass())).toString());
        }

        public static boolean I(b bVar, i iVar) {
            n.g(iVar, "$receiver");
            if (iVar instanceof S) {
                return W.a((S) iVar);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + E.b(iVar.getClass())).toString());
        }

        public static boolean J(b bVar, p pVar) {
            n.g(pVar, "$receiver");
            if (pVar instanceof v0) {
                InterfaceC2934h interfaceC2934hR = ((v0) pVar).r();
                InterfaceC2931e interfaceC2931e = interfaceC2934hR instanceof InterfaceC2931e ? (InterfaceC2931e) interfaceC2934hR : null;
                return (interfaceC2931e != null ? interfaceC2931e.Z() : null) instanceof A;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + pVar + ", " + E.b(pVar.getClass())).toString());
        }

        public static boolean K(b bVar, p pVar) {
            n.g(pVar, "$receiver");
            if (pVar instanceof v0) {
                return pVar instanceof Wb.q;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + pVar + ", " + E.b(pVar.getClass())).toString());
        }

        public static boolean L(b bVar, p pVar) {
            n.g(pVar, "$receiver");
            if (pVar instanceof v0) {
                return pVar instanceof Q;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + pVar + ", " + E.b(pVar.getClass())).toString());
        }

        public static boolean M(b bVar) {
            return false;
        }

        public static boolean N(b bVar, i iVar) {
            n.g(iVar, "$receiver");
            return (iVar instanceof AbstractC2530d0) && ((AbstractC2530d0) iVar).V0();
        }

        public static boolean O(b bVar, i iVar) {
            n.g(iVar, "$receiver");
            return iVar instanceof InterfaceC2524a0;
        }

        public static boolean P(b bVar, p pVar) {
            n.g(pVar, "$receiver");
            if (pVar instanceof v0) {
                return p209ob.i.x0((v0) pVar, o.a.f40927c);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + pVar + ", " + E.b(pVar.getClass())).toString());
        }

        public static boolean Q(b bVar, i iVar) {
            n.g(iVar, "$receiver");
            if (iVar instanceof S) {
                return J0.l((S) iVar);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + E.b(iVar.getClass())).toString());
        }

        public static boolean R(b bVar, p182mc.d dVar) {
            n.g(dVar, "$receiver");
            return dVar instanceof Vb.a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static boolean S(b bVar, k kVar) {
            n.g(kVar, "$receiver");
            if (kVar instanceof S) {
                return p209ob.i.t0((S) kVar);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + kVar + ", " + E.b(kVar.getClass())).toString());
        }

        public static boolean T(b bVar, p182mc.d dVar) {
            n.g(dVar, "$receiver");
            if (dVar instanceof i) {
                return ((i) dVar).g1();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + dVar + ", " + E.b(dVar.getClass())).toString());
        }

        public static boolean U(b bVar, i iVar) {
            n.g(iVar, "$receiver");
            if (iVar instanceof S) {
                return iVar instanceof InterfaceC2528c0;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + E.b(iVar.getClass())).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static boolean V(b bVar, j jVar) {
            n.g(jVar, "$receiver");
            if (jVar instanceof AbstractC2530d0) {
                if (W.a((S) jVar)) {
                    return false;
                }
                AbstractC2530d0 abstractC2530d0 = (AbstractC2530d0) jVar;
                if (abstractC2530d0.U0().r() instanceof l0) {
                    return false;
                }
                return abstractC2530d0.U0().r() != null || (jVar instanceof Vb.a) || (jVar instanceof i) || (jVar instanceof C2561y) || (abstractC2530d0.U0() instanceof Wb.q) || W(bVar, (k) jVar);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + jVar + ", " + E.b(jVar.getClass())).toString());
        }

        private static boolean W(b bVar, k kVar) {
            return (kVar instanceof C2536g0) && bVar.c(((C2536g0) kVar).M0());
        }

        public static boolean X(b bVar, m mVar) {
            n.g(mVar, "$receiver");
            if (mVar instanceof B0) {
                return ((B0) mVar).a();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + mVar + ", " + E.b(mVar.getClass())).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static boolean Y(b bVar, j jVar) {
            n.g(jVar, "$receiver");
            if (jVar instanceof AbstractC2530d0) {
                return d.u((S) jVar);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + jVar + ", " + E.b(jVar.getClass())).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static boolean Z(b bVar, j jVar) {
            n.g(jVar, "$receiver");
            if (jVar instanceof AbstractC2530d0) {
                return d.v((S) jVar);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + jVar + ", " + E.b(jVar.getClass())).toString());
        }

        public static boolean a(b bVar, p pVar, p pVar2) {
            n.g(pVar, "c1");
            n.g(pVar2, "c2");
            if (!(pVar instanceof v0)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + pVar + ", " + E.b(pVar.getClass())).toString());
            }
            if (pVar2 instanceof v0) {
                return n.c(pVar, pVar2);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + pVar2 + ", " + E.b(pVar2.getClass())).toString());
        }

        public static boolean a0(b bVar, i iVar) {
            n.g(iVar, "$receiver");
            if (!(iVar instanceof M0)) {
                return false;
            }
            ((M0) iVar).U0();
            return false;
        }

        public static int b(b bVar, i iVar) {
            n.g(iVar, "$receiver");
            if (iVar instanceof S) {
                return ((S) iVar).S0().size();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + E.b(iVar.getClass())).toString());
        }

        public static boolean b0(b bVar, p pVar) {
            n.g(pVar, "$receiver");
            if (pVar instanceof v0) {
                InterfaceC2934h interfaceC2934hR = ((v0) pVar).r();
                return interfaceC2934hR != null && p209ob.i.C0(interfaceC2934hR);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + pVar + ", " + E.b(pVar.getClass())).toString());
        }

        public static l c(b bVar, j jVar) {
            n.g(jVar, "$receiver");
            if (jVar instanceof AbstractC2530d0) {
                return (l) jVar;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + jVar + ", " + E.b(jVar.getClass())).toString());
        }

        public static k c0(b bVar, g gVar) {
            n.g(gVar, "$receiver");
            if (gVar instanceof I) {
                return ((I) gVar).c1();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + gVar + ", " + E.b(gVar.getClass())).toString());
        }

        public static p182mc.d d(b bVar, k kVar) {
            n.g(kVar, "$receiver");
            if (kVar instanceof AbstractC2530d0) {
                if (kVar instanceof C2536g0) {
                    return bVar.f(((C2536g0) kVar).M0());
                }
                if (kVar instanceof i) {
                    return (i) kVar;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + kVar + ", " + E.b(kVar.getClass())).toString());
        }

        public static i d0(b bVar, p182mc.d dVar) {
            n.g(dVar, "$receiver");
            if (dVar instanceof i) {
                return ((i) dVar).f1();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + dVar + ", " + E.b(dVar.getClass())).toString());
        }

        public static e e(b bVar, j jVar) {
            n.g(jVar, "$receiver");
            if (jVar instanceof AbstractC2530d0) {
                if (jVar instanceof C2561y) {
                    return (C2561y) jVar;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + jVar + ", " + E.b(jVar.getClass())).toString());
        }

        public static i e0(b bVar, i iVar, boolean z10) {
            n.g(iVar, "$receiver");
            if (iVar instanceof M0) {
                return c.b((M0) iVar);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + E.b(iVar.getClass())).toString());
        }

        public static f f(b bVar, g gVar) {
            n.g(gVar, "$receiver");
            if (gVar instanceof I) {
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + gVar + ", " + E.b(gVar.getClass())).toString());
        }

        public static u0 f0(b bVar, boolean z10, boolean z11, boolean z12) {
            return AbstractC2585a.b(z10, z11, bVar, null, null, 24, null);
        }

        public static g g(b bVar, i iVar) {
            n.g(iVar, "$receiver");
            if (iVar instanceof S) {
                M0 m0X0 = ((S) iVar).X0();
                if (m0X0 instanceof I) {
                    return (I) m0X0;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + E.b(iVar.getClass())).toString());
        }

        public static k g0(b bVar, e eVar) {
            n.g(eVar, "$receiver");
            if (eVar instanceof C2561y) {
                return ((C2561y) eVar).g1();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + eVar + ", " + E.b(eVar.getClass())).toString());
        }

        public static k h(b bVar, i iVar) {
            n.g(iVar, "$receiver");
            if (iVar instanceof S) {
                M0 m0X0 = ((S) iVar).X0();
                if (m0X0 instanceof AbstractC2530d0) {
                    return (AbstractC2530d0) m0X0;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + E.b(iVar.getClass())).toString());
        }

        public static int h0(b bVar, p pVar) {
            n.g(pVar, "$receiver");
            if (pVar instanceof v0) {
                return ((v0) pVar).b().size();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + pVar + ", " + E.b(pVar.getClass())).toString());
        }

        public static m i(b bVar, i iVar) {
            n.g(iVar, "$receiver");
            if (iVar instanceof S) {
                return d.d((S) iVar);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + E.b(iVar.getClass())).toString());
        }

        public static Collection i0(b bVar, j jVar) {
            n.g(jVar, "$receiver");
            p pVarA = bVar.a(jVar);
            if (pVarA instanceof Wb.q) {
                return ((Wb.q) pVarA).g();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + jVar + ", " + E.b(jVar.getClass())).toString());
        }

        public static AbstractC2530d0 j(b bVar, j jVar, p182mc.b bVar2) {
            n.g(jVar, "type");
            n.g(bVar2, "status");
            if (jVar instanceof AbstractC2530d0) {
                return o.b((AbstractC2530d0) jVar, bVar2);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + jVar + ", " + E.b(jVar.getClass())).toString());
        }

        public static m j0(b bVar, p182mc.c cVar) {
            n.g(cVar, "$receiver");
            if (cVar instanceof n) {
                return ((n) cVar).a();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + cVar + ", " + E.b(cVar.getClass())).toString());
        }

        public static p182mc.b k(b bVar, p182mc.d dVar) {
            n.g(dVar, "$receiver");
            if (dVar instanceof i) {
                return ((i) dVar).d1();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + dVar + ", " + E.b(dVar.getClass())).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static u0.c k0(b bVar, j jVar) {
            n.g(jVar, "type");
            if (jVar instanceof AbstractC2530d0) {
                return new C0499a(bVar, w0.f37936c.a((S) jVar).c());
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + jVar + ", " + E.b(jVar.getClass())).toString());
        }

        public static i l(b bVar, j jVar, j jVar2) {
            n.g(jVar, "lowerBound");
            n.g(jVar2, "upperBound");
            if (!(jVar instanceof AbstractC2530d0)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + bVar + ", " + E.b(bVar.getClass())).toString());
            }
            if (jVar2 instanceof AbstractC2530d0) {
                return V.e((AbstractC2530d0) jVar, (AbstractC2530d0) jVar2);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + bVar + ", " + E.b(bVar.getClass())).toString());
        }

        public static Collection l0(b bVar, p pVar) {
            n.g(pVar, "$receiver");
            if (pVar instanceof v0) {
                Collection collectionM = ((v0) pVar).m();
                n.f(collectionM, "getSupertypes(...)");
                return collectionM;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + pVar + ", " + E.b(pVar.getClass())).toString());
        }

        public static m m(b bVar, i iVar, int i10) {
            n.g(iVar, "$receiver");
            if (iVar instanceof S) {
                return (m) ((S) iVar).S0().get(i10);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + E.b(iVar.getClass())).toString());
        }

        public static p182mc.c m0(b bVar, p182mc.d dVar) {
            n.g(dVar, "$receiver");
            if (dVar instanceof i) {
                return ((i) dVar).U0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + dVar + ", " + E.b(dVar.getClass())).toString());
        }

        public static List n(b bVar, i iVar) {
            n.g(iVar, "$receiver");
            if (iVar instanceof S) {
                return ((S) iVar).S0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + E.b(iVar.getClass())).toString());
        }

        public static p n0(b bVar, j jVar) {
            n.g(jVar, "$receiver");
            if (jVar instanceof AbstractC2530d0) {
                return ((AbstractC2530d0) jVar).U0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + jVar + ", " + E.b(jVar.getClass())).toString());
        }

        public static Qb.d o(b bVar, p pVar) {
            n.g(pVar, "$receiver");
            if (pVar instanceof v0) {
                InterfaceC2934h interfaceC2934hR = ((v0) pVar).r();
                n.e(interfaceC2934hR, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                return Yb.e.p((InterfaceC2931e) interfaceC2934hR);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + pVar + ", " + E.b(pVar.getClass())).toString());
        }

        public static k o0(b bVar, g gVar) {
            n.g(gVar, "$receiver");
            if (gVar instanceof I) {
                return ((I) gVar).d1();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + gVar + ", " + E.b(gVar.getClass())).toString());
        }

        public static q p(b bVar, p pVar, int i10) {
            n.g(pVar, "$receiver");
            if (pVar instanceof v0) {
                Object obj = ((v0) pVar).b().get(i10);
                n.f(obj, "get(...)");
                return (q) obj;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + pVar + ", " + E.b(pVar.getClass())).toString());
        }

        public static i p0(b bVar, i iVar, boolean z10) {
            n.g(iVar, "$receiver");
            if (iVar instanceof j) {
                return bVar.d((j) iVar, z10);
            }
            if (!(iVar instanceof g)) {
                throw new IllegalStateException("sealed");
            }
            g gVar = (g) iVar;
            return bVar.C(bVar.d((j) bVar.h(gVar), z10), bVar.d((j) bVar.g(gVar), z10));
        }

        public static List q(b bVar, p pVar) {
            n.g(pVar, "$receiver");
            if (pVar instanceof v0) {
                List listB = ((v0) pVar).b();
                n.f(listB, "getParameters(...)");
                return listB;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + pVar + ", " + E.b(pVar.getClass())).toString());
        }

        public static k q0(b bVar, j jVar, boolean z10) {
            n.g(jVar, "$receiver");
            if (jVar instanceof AbstractC2530d0) {
                return ((AbstractC2530d0) jVar).Y0(z10);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + jVar + ", " + E.b(jVar.getClass())).toString());
        }

        public static p209ob.l r(b bVar, p pVar) {
            n.g(pVar, "$receiver");
            if (pVar instanceof v0) {
                InterfaceC2934h interfaceC2934hR = ((v0) pVar).r();
                n.e(interfaceC2934hR, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                return p209ob.i.Q((InterfaceC2931e) interfaceC2934hR);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + pVar + ", " + E.b(pVar.getClass())).toString());
        }

        public static p209ob.l s(b bVar, p pVar) {
            n.g(pVar, "$receiver");
            if (pVar instanceof v0) {
                InterfaceC2934h interfaceC2934hR = ((v0) pVar).r();
                n.e(interfaceC2934hR, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                return p209ob.i.T((InterfaceC2931e) interfaceC2934hR);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + pVar + ", " + E.b(pVar.getClass())).toString());
        }

        public static i t(b bVar, q qVar) {
            n.g(qVar, "$receiver");
            if (qVar instanceof m0) {
                return d.o((m0) qVar);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + qVar + ", " + E.b(qVar.getClass())).toString());
        }

        public static i u(b bVar, m mVar) {
            n.g(mVar, "$receiver");
            if (bVar.b(mVar)) {
                return null;
            }
            if (mVar instanceof B0) {
                return ((B0) mVar).getType().X0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + mVar + ", " + E.b(mVar.getClass())).toString());
        }

        public static q v(b bVar, p pVar) {
            n.g(pVar, "$receiver");
            if (pVar instanceof v0) {
                InterfaceC2934h interfaceC2934hR = ((v0) pVar).r();
                if (interfaceC2934hR instanceof m0) {
                    return (m0) interfaceC2934hR;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + pVar + ", " + E.b(pVar.getClass())).toString());
        }

        public static i w(b bVar, i iVar) {
            n.g(iVar, "$receiver");
            if (iVar instanceof S) {
                return Ub.k.k((S) iVar);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + E.b(iVar.getClass())).toString());
        }

        public static List x(b bVar, q qVar) {
            n.g(qVar, "$receiver");
            if (qVar instanceof m0) {
                List upperBounds = ((m0) qVar).getUpperBounds();
                n.f(upperBounds, "getUpperBounds(...)");
                return upperBounds;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + qVar + ", " + E.b(qVar.getClass())).toString());
        }

        public static v y(b bVar, m mVar) {
            n.g(mVar, "$receiver");
            if (mVar instanceof B0) {
                N0 n0B = ((B0) mVar).b();
                n.f(n0B, "getProjectionKind(...)");
                return s.a(n0B);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + mVar + ", " + E.b(mVar.getClass())).toString());
        }

        public static v z(b bVar, q qVar) {
            n.g(qVar, "$receiver");
            if (qVar instanceof m0) {
                N0 n0O = ((m0) qVar).o();
                n.f(n0O, "getVariance(...)");
                return s.a(n0O);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + qVar + ", " + E.b(qVar.getClass())).toString());
        }
    }

    i C(j jVar, j jVar2);

    @Override // p182mc.r
    p a(j jVar);

    @Override // p182mc.r
    boolean b(m mVar);

    @Override // p182mc.r
    boolean c(j jVar);

    @Override // p182mc.r
    k d(j jVar, boolean z10);

    @Override // p182mc.r
    k e(i iVar);

    @Override // p182mc.r
    p182mc.d f(k kVar);

    @Override // p182mc.r
    k g(g gVar);

    @Override // p182mc.r
    k h(g gVar);
}
