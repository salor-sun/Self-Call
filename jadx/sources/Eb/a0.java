package Eb;

import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.g0;

/* JADX INFO: loaded from: classes2.dex */
public final class a0 extends b0 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Hb.g f4709n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Cb.c f4710o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(Db.k kVar, Hb.g gVar, Cb.c cVar) {
        super(kVar);
        p026bb.n.g(kVar, "c");
        p026bb.n.g(gVar, "jClass");
        p026bb.n.g(cVar, "ownerDescriptor");
        this.f4709n = gVar;
        this.f4710o = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m0(Hb.q qVar) {
        p026bb.n.g(qVar, "it");
        return qVar.T();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection n0(Qb.f fVar, p027bc.k kVar) {
        p026bb.n.g(kVar, "it");
        return kVar.c(fVar, p363zb.d.WHEN_GET_SUPER_MEMBERS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection o0(p027bc.k kVar) {
        p026bb.n.g(kVar, "it");
        return kVar.d();
    }

    private final Set p0(InterfaceC2931e interfaceC2931e, Set set, Function1 function1) {
        p266sc.b.b(AbstractC1199u.e(interfaceC2931e), Y.f4706a, new a(interfaceC2931e, set, function1));
        return set;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable q0(InterfaceC2931e interfaceC2931e) {
        Collection collectionM = interfaceC2931e.n().m();
        p026bb.n.f(collectionM, "getSupertypes(...)");
        return p294uc.l.u(p294uc.l.K(AbstractC1199u.Z(collectionM), Z.f4707q));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2931e r0(p126ic.S s10) {
        InterfaceC2934h interfaceC2934hR = s10.U0().r();
        if (interfaceC2934hR instanceof InterfaceC2931e) {
            return (InterfaceC2931e) interfaceC2934hR;
        }
        return null;
    }

    private final p251rb.Z t0(p251rb.Z z10) {
        if (z10.l().a()) {
            return z10;
        }
        Collection collectionD = z10.d();
        p026bb.n.f(collectionD, "getOverriddenDescriptors(...)");
        Collection<p251rb.Z> collection = collectionD;
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(collection, 10));
        for (p251rb.Z z11 : collection) {
            p026bb.n.d(z11);
            arrayList.add(t0(z11));
        }
        return (p251rb.Z) AbstractC1199u.I0(AbstractC1199u.c0(arrayList));
    }

    private final Set u0(Qb.f fVar, InterfaceC2931e interfaceC2931e) {
        a0 a0VarB = Cb.h.b(interfaceC2931e);
        return a0VarB == null ? Na.X.d() : AbstractC1199u.Y0(a0VarB.a(fVar, p363zb.d.WHEN_GET_SUPER_MEMBERS));
    }

    @Override // Eb.U
    protected void B(Collection collection, Qb.f fVar) {
        p026bb.n.g(collection, "result");
        p026bb.n.g(fVar, "name");
        Collection collectionE = Bb.a.e(fVar, u0(fVar, R()), collection, R(), L().a().c(), L().a().k().a());
        p026bb.n.f(collectionE, "resolveOverridesForStaticMembers(...)");
        collection.addAll(collectionE);
        if (this.f4709n.x()) {
            if (p026bb.n.c(fVar, p209ob.o.f40854f)) {
                g0 g0VarG = Ub.h.g(R());
                p026bb.n.f(g0VarG, "createEnumValueOfMethod(...)");
                collection.add(g0VarG);
            } else if (p026bb.n.c(fVar, p209ob.o.f40852d)) {
                g0 g0VarH = Ub.h.h(R());
                p026bb.n.f(g0VarH, "createEnumValuesMethod(...)");
                collection.add(g0VarH);
            }
        }
    }

    @Override // Eb.b0, Eb.U
    protected void C(Qb.f fVar, Collection collection) {
        Qb.f fVar2;
        Collection collection2;
        p026bb.n.g(fVar, "name");
        p026bb.n.g(collection, "result");
        Set setP0 = p0(R(), new LinkedHashSet(), new X(fVar));
        if (collection.isEmpty()) {
            fVar2 = fVar;
            collection2 = collection;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : setP0) {
                p251rb.Z zT0 = t0((p251rb.Z) obj);
                Object arrayList = linkedHashMap.get(zT0);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(zT0, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                Collection collectionE = Bb.a.e(fVar2, (Collection) ((Map.Entry) it.next()).getValue(), collection2, R(), L().a().c(), L().a().k().a());
                p026bb.n.f(collectionE, "resolveOverridesForStaticMembers(...)");
                AbstractC1199u.B(arrayList2, collectionE);
            }
            collection2.addAll(arrayList2);
        } else {
            fVar2 = fVar;
            collection2 = collection;
            Collection collectionE2 = Bb.a.e(fVar2, setP0, collection2, R(), L().a().c(), L().a().k().a());
            p026bb.n.f(collectionE2, "resolveOverridesForStaticMembers(...)");
            collection2.addAll(collectionE2);
        }
        if (this.f4709n.x() && p026bb.n.c(fVar2, p209ob.o.f40853e)) {
            p266sc.a.a(collection2, Ub.h.f(R()));
        }
    }

    @Override // Eb.U
    protected Set D(p027bc.d dVar, Function1 function1) {
        p026bb.n.g(dVar, "kindFilter");
        Set setX0 = AbstractC1199u.X0(((InterfaceC0773c) N().invoke()).e());
        p0(R(), setX0, W.f4704q);
        if (this.f4709n.x()) {
            setX0.add(p209ob.o.f40853e);
        }
        return setX0;
    }

    @Override // p027bc.l, p027bc.n
    public InterfaceC2934h f(Qb.f fVar, p363zb.b bVar) {
        p026bb.n.g(fVar, "name");
        p026bb.n.g(bVar, "location");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Eb.U
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public C0772b z() {
        return new C0772b(this.f4709n, V.f4703q);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Eb.U
    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
    public Cb.c R() {
        return this.f4710o;
    }

    @Override // Eb.U
    protected Set v(p027bc.d dVar, Function1 function1) {
        p026bb.n.g(dVar, "kindFilter");
        return Na.X.d();
    }

    @Override // Eb.U
    protected Set x(p027bc.d dVar, Function1 function1) {
        p026bb.n.g(dVar, "kindFilter");
        Set setX0 = AbstractC1199u.X0(((InterfaceC0773c) N().invoke()).a());
        a0 a0VarB = Cb.h.b(R());
        Set setB = a0VarB != null ? a0VarB.b() : null;
        if (setB == null) {
            setB = Na.X.d();
        }
        setX0.addAll(setB);
        if (this.f4709n.x()) {
            setX0.addAll(AbstractC1199u.o(p209ob.o.f40854f, p209ob.o.f40852d));
        }
        setX0.addAll(L().a().w().c(R(), L()));
        return setX0;
    }

    @Override // Eb.U
    protected void y(Collection collection, Qb.f fVar) {
        p026bb.n.g(collection, "result");
        p026bb.n.g(fVar, "name");
        L().a().w().e(R(), fVar, collection, L());
    }

    public static final class a extends p266sc.b.AbstractC0580b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC2931e f4711a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Set f4712b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1 f4713c;

        a(InterfaceC2931e interfaceC2931e, Set set, Function1 function1) {
            this.f4711a = interfaceC2931e;
            this.f4712b = set;
            this.f4713c = function1;
        }

        @Override // sc.b.d
        public /* bridge */ /* synthetic */ Object a() {
            e();
            return Ma.D.f10906a;
        }

        @Override // sc.b.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean c(InterfaceC2931e interfaceC2931e) {
            p026bb.n.g(interfaceC2931e, "current");
            if (interfaceC2931e == this.f4711a) {
                return true;
            }
            p027bc.k kVarQ0 = interfaceC2931e.q0();
            p026bb.n.f(kVarQ0, "getStaticScope(...)");
            if (!(kVarQ0 instanceof b0)) {
                return true;
            }
            this.f4712b.addAll((Collection) this.f4713c.c(kVarQ0));
            return false;
        }

        public void e() {
        }
    }
}
