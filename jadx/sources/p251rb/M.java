package p251rb;

import Na.AbstractC1199u;
import Na.N;
import Na.X;
import Qb.c;
import Qb.f;
import Yb.e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p027bc.k;
import p112hc.g;
import p112hc.n;
import p126ic.C2557u;
import p126ic.N0;
import p265sb.h;
import p293ub.AbstractC3019j;
import p293ub.C3025p;
import p293ub.U;

/* JADX INFO: loaded from: classes2.dex */
public final class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f42499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final H f42500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f42501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g f42502d;

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Qb.b f42503a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f42504b;

        public a(Qb.b bVar, List list) {
            p026bb.n.g(bVar, "classId");
            p026bb.n.g(list, "typeParametersCount");
            this.f42503a = bVar;
            this.f42504b = list;
        }

        public final Qb.b a() {
            return this.f42503a;
        }

        public final List b() {
            return this.f42504b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return p026bb.n.c(this.f42503a, aVar.f42503a) && p026bb.n.c(this.f42504b, aVar.f42504b);
        }

        public int hashCode() {
            return (this.f42503a.hashCode() * 31) + this.f42504b.hashCode();
        }

        public String toString() {
            return "ClassRequest(classId=" + this.f42503a + ", typeParametersCount=" + this.f42504b + ')';
        }
    }

    public static final class b extends AbstractC3019j {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private final C2557u f42505A;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final boolean f42506y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final List f42507z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(n nVar, InterfaceC2939m interfaceC2939m, f fVar, boolean z10, int i10) {
            super(nVar, interfaceC2939m, fVar, h0.f42540a, false);
            p026bb.n.g(nVar, "storageManager");
            p026bb.n.g(interfaceC2939m, "container");
            p026bb.n.g(fVar, "name");
            this.f42506y = z10;
            p111hb.f fVarQ = p111hb.g.q(0, i10);
            ArrayList arrayList = new ArrayList(AbstractC1199u.w(fVarQ, 10));
            Iterator it = fVarQ.iterator();
            while (it.hasNext()) {
                int iNextInt = ((N) it).nextInt();
                h hVarB = h.f43060m.b();
                N0 n10 = N0.INVARIANT;
                StringBuilder sb2 = new StringBuilder();
                sb2.append('T');
                sb2.append(iNextInt);
                arrayList.add(U.Y0(this, hVarB, false, n10, f.l(sb2.toString()), iNextInt, nVar));
            }
            this.f42507z = arrayList;
            this.f42505A = new C2557u(this, q0.g(this), X.c(e.s(this).p().i()), nVar);
        }

        @Override // p251rb.InterfaceC2931e
        public Collection E() {
            return AbstractC1199u.l();
        }

        @Override // p251rb.InterfaceC2935i
        public boolean F() {
            return this.f42506y;
        }

        @Override // p251rb.InterfaceC2931e
        public InterfaceC2930d J() {
            return null;
        }

        @Override // p251rb.InterfaceC2931e
        public boolean P0() {
            return false;
        }

        @Override // p251rb.InterfaceC2931e
        /* JADX INFO: renamed from: R0, reason: merged with bridge method [inline-methods] */
        public k.b q0() {
            return k.b.f27407b;
        }

        @Override // p251rb.InterfaceC2934h
        /* JADX INFO: renamed from: S0, reason: merged with bridge method [inline-methods] */
        public C2557u n() {
            return this.f42505A;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p293ub.z
        /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
        public k.b x0(p140jc.g gVar) {
            p026bb.n.g(gVar, "kotlinTypeRefiner");
            return k.b.f27407b;
        }

        @Override // p251rb.InterfaceC2931e
        public r0 Z() {
            return null;
        }

        @Override // p251rb.D
        public boolean c0() {
            return false;
        }

        @Override // p251rb.InterfaceC2931e
        public boolean f0() {
            return false;
        }

        @Override // p251rb.InterfaceC2931e, p251rb.D, p251rb.InterfaceC2943q
        public AbstractC2946u g() {
            AbstractC2946u abstractC2946u = AbstractC2945t.f42552e;
            p026bb.n.f(abstractC2946u, "PUBLIC");
            return abstractC2946u;
        }

        @Override // p265sb.a
        public h getAnnotations() {
            return h.f43060m.b();
        }

        @Override // p251rb.InterfaceC2931e
        public Collection i() {
            return X.d();
        }

        @Override // p251rb.InterfaceC2931e
        public boolean j0() {
            return false;
        }

        @Override // p251rb.InterfaceC2931e
        public EnumC2932f l() {
            return EnumC2932f.CLASS;
        }

        @Override // p251rb.D
        public boolean o0() {
            return false;
        }

        @Override // p251rb.InterfaceC2931e
        public InterfaceC2931e r0() {
            return null;
        }

        public String toString() {
            return "class " + getName() + " (not found)";
        }

        @Override // p251rb.InterfaceC2931e, p251rb.InterfaceC2935i
        public List u() {
            return this.f42507z;
        }

        @Override // p293ub.AbstractC3019j, p251rb.D
        public boolean v() {
            return false;
        }

        @Override // p251rb.InterfaceC2931e, p251rb.D
        public E w() {
            return E.FINAL;
        }

        @Override // p251rb.InterfaceC2931e
        public boolean x() {
            return false;
        }

        @Override // p251rb.InterfaceC2931e
        public boolean z() {
            return false;
        }
    }

    public M(n nVar, H h10) {
        p026bb.n.g(nVar, "storageManager");
        p026bb.n.g(h10, "module");
        this.f42499a = nVar;
        this.f42500b = h10;
        this.f42501c = nVar.i(new K(this));
        this.f42502d = nVar.i(new L(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2931e c(M m10, a aVar) {
        InterfaceC2939m interfaceC2939mD;
        p026bb.n.g(aVar, "<destruct>");
        Qb.b bVarA = aVar.a();
        List listB = aVar.b();
        if (bVarA.i()) {
            throw new UnsupportedOperationException("Unresolved local class: " + bVarA);
        }
        Qb.b bVarE = bVarA.e();
        if (bVarE == null || (interfaceC2939mD = m10.d(bVarE, AbstractC1199u.d0(listB, 1))) == null) {
            interfaceC2939mD = (InterfaceC2933g) m10.f42501c.c(bVarA.f());
        }
        InterfaceC2939m interfaceC2939m = interfaceC2939mD;
        boolean zJ = bVarA.j();
        n nVar = m10.f42499a;
        f fVarH = bVarA.h();
        Integer num = (Integer) AbstractC1199u.l0(listB);
        return new b(nVar, interfaceC2939m, fVarH, zJ, num != null ? num.intValue() : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final N e(M m10, c cVar) {
        p026bb.n.g(cVar, "fqName");
        return new C3025p(m10.f42500b, cVar);
    }

    public final InterfaceC2931e d(Qb.b bVar, List list) {
        p026bb.n.g(bVar, "classId");
        p026bb.n.g(list, "typeParametersCount");
        return (InterfaceC2931e) this.f42502d.c(new a(bVar, list));
    }
}
