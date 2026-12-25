package Jb;

import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p070ec.EnumC2362d;
import p070ec.InterfaceC2366h;
import p070ec.N;
import p251rb.h0;

/* JADX INFO: renamed from: Jb.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0958e implements InterfaceC2366h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f7954b = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f7955a;

    /* JADX INFO: renamed from: Jb.e$a */
    public static abstract class a {
        public abstract Map a();
    }

    /* JADX INFO: renamed from: Jb.e$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final x a(N n10, boolean z10, boolean z11, Boolean bool, boolean z12, v vVar, Nb.c cVar) {
            N.a aVarH;
            p026bb.n.g(n10, "container");
            p026bb.n.g(vVar, "kotlinClassFinder");
            p026bb.n.g(cVar, "metadataVersion");
            if (z10) {
                if (bool == null) {
                    throw new IllegalStateException(("isConst should not be null for property (container=" + n10 + ')').toString());
                }
                if (n10 instanceof N.a) {
                    N.a aVar = (N.a) n10;
                    if (aVar.g() == Lb.c.EnumC0143c.INTERFACE) {
                        Qb.b bVarE = aVar.e();
                        Qb.f fVarL = Qb.f.l("DefaultImpls");
                        p026bb.n.f(fVarL, "identifier(...)");
                        return w.b(vVar, bVarE.d(fVarL), cVar);
                    }
                }
                if (bool.booleanValue() && (n10 instanceof N.b)) {
                    h0 h0VarC = n10.c();
                    r rVar = h0VarC instanceof r ? (r) h0VarC : null;
                    Zb.d dVarF = rVar != null ? rVar.f() : null;
                    if (dVarF != null) {
                        Qb.b.a aVar2 = Qb.b.f13822d;
                        String strF = dVarF.f();
                        p026bb.n.f(strF, "getInternalName(...)");
                        return w.b(vVar, aVar2.c(new Qb.c(p308vc.q.G(strF, '/', '.', false, 4, null))), cVar);
                    }
                }
            }
            if (z11 && (n10 instanceof N.a)) {
                N.a aVar3 = (N.a) n10;
                if (aVar3.g() == Lb.c.EnumC0143c.COMPANION_OBJECT && (aVarH = aVar3.h()) != null && (aVarH.g() == Lb.c.EnumC0143c.CLASS || aVarH.g() == Lb.c.EnumC0143c.ENUM_CLASS || (z12 && (aVarH.g() == Lb.c.EnumC0143c.INTERFACE || aVarH.g() == Lb.c.EnumC0143c.ANNOTATION_CLASS)))) {
                    h0 h0VarC2 = aVarH.c();
                    z zVar = h0VarC2 instanceof z ? (z) h0VarC2 : null;
                    if (zVar != null) {
                        return zVar.d();
                    }
                    return null;
                }
            }
            if (!(n10 instanceof N.b) || !(n10.c() instanceof r)) {
                return null;
            }
            h0 h0VarC3 = n10.c();
            p026bb.n.e(h0VarC3, "null cannot be cast to non-null type org.jetbrains.kotlin.load.kotlin.JvmPackagePartSource");
            r rVar2 = (r) h0VarC3;
            x xVarG = rVar2.g();
            return xVarG == null ? w.b(vVar, rVar2.d(), cVar) : xVarG;
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: Jb.e$c */
    private enum c {
        PROPERTY,
        BACKING_FIELD,
        DELEGATE_FIELD;


        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f7960u = Ta.a.a(a());
    }

    /* JADX INFO: renamed from: Jb.e$d */
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7961a;

        static {
            int[] iArr = new int[EnumC2362d.values().length];
            try {
                iArr[EnumC2362d.PROPERTY_GETTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2362d.PROPERTY_SETTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC2362d.PROPERTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f7961a = iArr;
        }
    }

    public AbstractC0958e(v vVar) {
        p026bb.n.g(vVar, "kotlinClassFinder");
        this.f7955a = vVar;
    }

    private final x A(N.a aVar) {
        h0 h0VarC = aVar.c();
        z zVar = h0VarC instanceof z ? (z) h0VarC : null;
        if (zVar != null) {
            return zVar.d();
        }
        return null;
    }

    private final int m(N n10, Sb.p pVar) {
        if (pVar instanceof Lb.j) {
            return Nb.g.g((Lb.j) pVar) ? 1 : 0;
        }
        if (pVar instanceof Lb.o) {
            return Nb.g.h((Lb.o) pVar) ? 1 : 0;
        }
        if (!(pVar instanceof Lb.e)) {
            throw new UnsupportedOperationException("Unsupported message: " + pVar.getClass());
        }
        p026bb.n.e(n10, "null cannot be cast to non-null type org.jetbrains.kotlin.serialization.deserialization.ProtoContainer.Class");
        N.a aVar = (N.a) n10;
        if (aVar.g() == Lb.c.EnumC0143c.ENUM_CLASS) {
            return 2;
        }
        return aVar.i() ? 1 : 0;
    }

    private final List n(N n10, A a10, boolean z10, boolean z11, Boolean bool, boolean z12) {
        x xVarP = p(n10, f7954b.a(n10, z10, z11, bool, z12, this.f7955a, v()));
        if (xVarP == null) {
            return AbstractC1199u.l();
        }
        List list = (List) q(xVarP).a().get(a10);
        return list == null ? AbstractC1199u.l() : list;
    }

    static /* synthetic */ List o(AbstractC0958e abstractC0958e, N n10, A a10, boolean z10, boolean z11, Boolean bool, boolean z12, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findClassAndLoadMemberAnnotations");
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        if ((i10 & 8) != 0) {
            z11 = false;
        }
        if ((i10 & 16) != 0) {
            bool = null;
        }
        if ((i10 & 32) != 0) {
            z12 = false;
        }
        return abstractC0958e.n(n10, a10, z10, z11, bool, z12);
    }

    public static /* synthetic */ A t(AbstractC0958e abstractC0958e, Sb.p pVar, Nb.d dVar, Nb.h hVar, EnumC2362d enumC2362d, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCallableSignature");
        }
        if ((i10 & 16) != 0) {
            z10 = false;
        }
        return abstractC0958e.s(pVar, dVar, hVar, enumC2362d, z10);
    }

    private final List z(N n10, Lb.o oVar, c cVar) {
        Boolean boolD = Nb.b.f11691B.d(oVar.e0());
        p026bb.n.f(boolD, "get(...)");
        boolD.booleanValue();
        boolean zF = Pb.h.f(oVar);
        if (cVar == c.PROPERTY) {
            A aB = AbstractC0959f.b(oVar, n10.b(), n10.d(), false, true, false, 40, null);
            return aB == null ? AbstractC1199u.l() : o(this, n10, aB, true, false, boolD, zF, 8, null);
        }
        A aB2 = AbstractC0959f.b(oVar, n10.b(), n10.d(), true, false, false, 48, null);
        if (aB2 == null) {
            return AbstractC1199u.l();
        }
        return p308vc.q.T(aB2.a(), "$delegate", false, 2, null) != (cVar == c.DELEGATE_FIELD) ? AbstractC1199u.l() : n(n10, aB2, true, true, boolD, zF);
    }

    @Override // p070ec.InterfaceC2366h
    public List a(N n10, Lb.o oVar) {
        p026bb.n.g(n10, "container");
        p026bb.n.g(oVar, "proto");
        return z(n10, oVar, c.BACKING_FIELD);
    }

    @Override // p070ec.InterfaceC2366h
    public List b(Lb.t tVar, Nb.d dVar) {
        p026bb.n.g(tVar, "proto");
        p026bb.n.g(dVar, "nameResolver");
        Object objU = tVar.u(Ob.a.f12410h);
        p026bb.n.f(objU, "getExtension(...)");
        Iterable<Lb.b> iterable = (Iterable) objU;
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(iterable, 10));
        for (Lb.b bVar : iterable) {
            p026bb.n.d(bVar);
            arrayList.add(l(bVar, dVar));
        }
        return arrayList;
    }

    @Override // p070ec.InterfaceC2366h
    public List c(N n10, Sb.p pVar, EnumC2362d enumC2362d) {
        p026bb.n.g(n10, "container");
        p026bb.n.g(pVar, "proto");
        p026bb.n.g(enumC2362d, "kind");
        if (enumC2362d == EnumC2362d.PROPERTY) {
            return z(n10, (Lb.o) pVar, c.PROPERTY);
        }
        A aT = t(this, pVar, n10.b(), n10.d(), enumC2362d, false, 16, null);
        return aT == null ? AbstractC1199u.l() : o(this, n10, aT, false, false, null, false, 60, null);
    }

    @Override // p070ec.InterfaceC2366h
    public List e(N n10, Lb.o oVar) {
        p026bb.n.g(n10, "container");
        p026bb.n.g(oVar, "proto");
        return z(n10, oVar, c.DELEGATE_FIELD);
    }

    @Override // p070ec.InterfaceC2366h
    public List f(N n10, Sb.p pVar, EnumC2362d enumC2362d) {
        p026bb.n.g(n10, "container");
        p026bb.n.g(pVar, "proto");
        p026bb.n.g(enumC2362d, "kind");
        A aT = t(this, pVar, n10.b(), n10.d(), enumC2362d, false, 16, null);
        return aT != null ? o(this, n10, A.f7914b.e(aT, 0), false, false, null, false, 60, null) : AbstractC1199u.l();
    }

    @Override // p070ec.InterfaceC2366h
    public List g(Lb.r rVar, Nb.d dVar) {
        p026bb.n.g(rVar, "proto");
        p026bb.n.g(dVar, "nameResolver");
        Object objU = rVar.u(Ob.a.f12408f);
        p026bb.n.f(objU, "getExtension(...)");
        Iterable<Lb.b> iterable = (Iterable) objU;
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(iterable, 10));
        for (Lb.b bVar : iterable) {
            p026bb.n.d(bVar);
            arrayList.add(l(bVar, dVar));
        }
        return arrayList;
    }

    @Override // p070ec.InterfaceC2366h
    public List h(N n10, Lb.h hVar) {
        p026bb.n.g(n10, "container");
        p026bb.n.g(hVar, "proto");
        return o(this, n10, A.f7914b.a(n10.b().getString(hVar.F()), Pb.b.b(((N.a) n10).e().b())), false, false, null, false, 60, null);
    }

    @Override // p070ec.InterfaceC2366h
    public List j(N.a aVar) {
        p026bb.n.g(aVar, "container");
        x xVarA = A(aVar);
        if (xVarA != null) {
            ArrayList arrayList = new ArrayList(1);
            xVarA.b(new C0120e(arrayList), r(xVarA));
            return arrayList;
        }
        throw new IllegalStateException(("Class for loading annotations is not found: " + aVar.a()).toString());
    }

    @Override // p070ec.InterfaceC2366h
    public List k(N n10, Sb.p pVar, EnumC2362d enumC2362d, int i10, Lb.v vVar) {
        p026bb.n.g(n10, "container");
        p026bb.n.g(pVar, "callableProto");
        p026bb.n.g(enumC2362d, "kind");
        p026bb.n.g(vVar, "proto");
        A aT = t(this, pVar, n10.b(), n10.d(), enumC2362d, false, 16, null);
        if (aT == null) {
            return AbstractC1199u.l();
        }
        return o(this, n10, A.f7914b.e(aT, i10 + m(n10, pVar)), false, false, null, false, 60, null);
    }

    @Override // p070ec.InterfaceC2366h
    public abstract Object l(Lb.b bVar, Nb.d dVar);

    protected final x p(N n10, x xVar) {
        p026bb.n.g(n10, "container");
        if (xVar != null) {
            return xVar;
        }
        if (n10 instanceof N.a) {
            return A((N.a) n10);
        }
        return null;
    }

    protected abstract a q(x xVar);

    protected byte[] r(x xVar) {
        p026bb.n.g(xVar, "kotlinClass");
        return null;
    }

    protected final A s(Sb.p pVar, Nb.d dVar, Nb.h hVar, EnumC2362d enumC2362d, boolean z10) {
        p026bb.n.g(pVar, "proto");
        p026bb.n.g(dVar, "nameResolver");
        p026bb.n.g(hVar, "typeTable");
        p026bb.n.g(enumC2362d, "kind");
        if (pVar instanceof Lb.e) {
            A.a aVar = A.f7914b;
            Pb.d.b bVarB = Pb.h.f12919a.b((Lb.e) pVar, dVar, hVar);
            if (bVarB == null) {
                return null;
            }
            return aVar.b(bVarB);
        }
        if (pVar instanceof Lb.j) {
            A.a aVar2 = A.f7914b;
            Pb.d.b bVarE = Pb.h.f12919a.e((Lb.j) pVar, dVar, hVar);
            if (bVarE == null) {
                return null;
            }
            return aVar2.b(bVarE);
        }
        if (pVar instanceof Lb.o) {
            Sb.i.f fVar = Ob.a.f12406d;
            p026bb.n.f(fVar, "propertySignature");
            Ob.a.d dVar2 = (Ob.a.d) Nb.f.a((Sb.i.d) pVar, fVar);
            if (dVar2 == null) {
                return null;
            }
            int i10 = d.f7961a[enumC2362d.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        return null;
                    }
                    return AbstractC0959f.a((Lb.o) pVar, dVar, hVar, true, true, z10);
                }
                if (!dVar2.H()) {
                    return null;
                }
                A.a aVar3 = A.f7914b;
                Ob.a.c cVarC = dVar2.C();
                p026bb.n.f(cVarC, "getSetter(...)");
                return aVar3.c(dVar, cVarC);
            }
            if (dVar2.G()) {
                A.a aVar4 = A.f7914b;
                Ob.a.c cVarB = dVar2.B();
                p026bb.n.f(cVarB, "getGetter(...)");
                return aVar4.c(dVar, cVarB);
            }
        }
        return null;
    }

    protected final v u() {
        return this.f7955a;
    }

    public abstract Nb.c v();

    protected final boolean w(Qb.b bVar) {
        x xVarB;
        p026bb.n.g(bVar, "classId");
        return bVar.e() != null && p026bb.n.c(bVar.h().f(), "Container") && (xVarB = w.b(this.f7955a, bVar, v())) != null && p195nb.a.f39913a.c(xVarB);
    }

    protected abstract x.a x(Qb.b bVar, h0 h0Var, List list);

    protected final x.a y(Qb.b bVar, h0 h0Var, List list) {
        p026bb.n.g(bVar, "annotationClassId");
        p026bb.n.g(h0Var, "source");
        p026bb.n.g(list, "result");
        if (p195nb.a.f39913a.b().contains(bVar)) {
            return null;
        }
        return x(bVar, h0Var, list);
    }

    /* JADX INFO: renamed from: Jb.e$e, reason: collision with other inner class name */
    public static final class C0120e implements x.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f7963b;

        C0120e(ArrayList arrayList) {
            this.f7963b = arrayList;
        }

        @Override // Jb.x.c
        public x.a c(Qb.b bVar, h0 h0Var) {
            p026bb.n.g(bVar, "classId");
            p026bb.n.g(h0Var, "source");
            return AbstractC0958e.this.y(bVar, h0Var, this.f7963b);
        }

        @Override // Jb.x.c
        public void a() {
        }
    }
}
