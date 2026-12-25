package p167lb;

import Lb.o;
import Ma.j;
import Ma.m;
import Ma.u;
import Na.AbstractC1199u;
import Nb.c;
import Pb.e;
import Pb.h;
import Sb.i;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import p026bb.AbstractC1954l;
import p026bb.E;
import p026bb.n;
import p026bb.x;
import p070ec.K;
import p125ib.k;
import p251rb.Z;
import p308vc.q;
import p321wb.f;
import p335xb.AbstractC3126f;
import p363zb.d;

/* JADX INFO: renamed from: lb.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2649v0 extends AbstractC2614d0 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Class f39125t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Lazy f39126u;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: lb.v0$a */
    final class a extends AbstractC2614d0.b {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final /* synthetic */ k[] f39127j = {E.j(new x(a.class, "kotlinClass", "getKotlinClass()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;", 0)), E.j(new x(a.class, "scope", "getScope()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", 0)), E.j(new x(a.class, "members", "getMembers()Ljava/util/Collection;", 0))};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final a1.a f39128d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final a1.a f39129e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Lazy f39130f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Lazy f39131g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final a1.a f39132h;

        public a() {
            super();
            this.f39128d = a1.b(new C2640q0(C2649v0.this));
            this.f39129e = a1.b(new C2641r0(this));
            m mVar = m.PUBLICATION;
            this.f39130f = j.a(mVar, new C2643s0(this, C2649v0.this));
            this.f39131g = j.a(mVar, new C2645t0(this));
            this.f39132h = a1.b(new C2647u0(C2649v0.this, this));
        }

        private final f i() {
            return (f) this.f39128d.b(this, f39127j[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final f m(C2649v0 c2649v0) {
            return f.f45077c.a(c2649v0.c());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection n(C2649v0 c2649v0, a aVar) {
            return c2649v0.Q(aVar.l(), AbstractC2614d0.d.DECLARED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final u o(a aVar) {
            Kb.a aVarD;
            f fVarI = aVar.i();
            if (fVarI != null && (aVarD = fVarI.d()) != null) {
                String[] strArrA = aVarD.a();
                String[] strArrG = aVarD.g();
                if (strArrA != null && strArrG != null) {
                    Pair pairM = h.m(strArrA, strArrG);
                    return new u((e) pairM.getFirst(), (Lb.m) pairM.getSecond(), aVarD.d());
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Class p(a aVar, C2649v0 c2649v0) {
            Kb.a aVarD;
            f fVarI = aVar.i();
            String strE = (fVarI == null || (aVarD = fVarI.d()) == null) ? null : aVarD.e();
            if (strE == null || strE.length() <= 0) {
                return null;
            }
            return c2649v0.c().getClassLoader().loadClass(q.G(strE, '/', '.', false, 4, null));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p027bc.k q(a aVar) {
            f fVarI = aVar.i();
            return fVarI != null ? aVar.b().c().a(fVarI) : bc.k.b.f27407b;
        }

        public final u j() {
            return (u) this.f39131g.getValue();
        }

        public final Class k() {
            return (Class) this.f39130f.getValue();
        }

        public final p027bc.k l() {
            Object objB = this.f39129e.b(this, f39127j[1]);
            n.f(objB, "getValue(...)");
            return (p027bc.k) objB;
        }
    }

    /* JADX INFO: renamed from: lb.v0$b */
    /* synthetic */ class b extends AbstractC1954l implements Function2 {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final b f39134z = new b();

        b() {
            super(2, K.class, "loadProperty", "loadProperty(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Property;)Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public final Z w(K k10, o oVar) {
            n.g(k10, "p0");
            n.g(oVar, "p1");
            return k10.u(oVar);
        }
    }

    public C2649v0(Class cls) {
        n.g(cls, "jClass");
        this.f39125t = cls;
        this.f39126u = j.a(m.PUBLICATION, new C2638p0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a Z(C2649v0 c2649v0) {
        return c2649v0.new a();
    }

    private final p027bc.k a0() {
        return ((a) this.f39126u.getValue()).l();
    }

    @Override // p167lb.AbstractC2614d0
    public Collection N() {
        return AbstractC1199u.l();
    }

    @Override // p167lb.AbstractC2614d0
    public Collection O(Qb.f fVar) {
        n.g(fVar, "name");
        return a0().a(fVar, d.FROM_REFLECTION);
    }

    @Override // p167lb.AbstractC2614d0
    public Z P(int i10) {
        u uVarJ = ((a) this.f39126u.getValue()).j();
        if (uVarJ != null) {
            e eVar = (e) uVarJ.a();
            Lb.m mVar = (Lb.m) uVarJ.b();
            c cVar = (c) uVarJ.c();
            i.f fVar = Ob.a.f12416n;
            n.f(fVar, "packageLocalVariable");
            o oVar = (o) Nb.f.b(mVar, fVar, i10);
            if (oVar != null) {
                Class clsC = c();
                Lb.u uVarV = mVar.V();
                n.f(uVarV, "getTypeTable(...)");
                return (Z) j1.h(clsC, oVar, eVar, new Nb.h(uVarV), cVar, b.f39134z);
            }
        }
        return null;
    }

    @Override // p167lb.AbstractC2614d0
    protected Class R() {
        Class clsK = ((a) this.f39126u.getValue()).k();
        return clsK == null ? c() : clsK;
    }

    @Override // p167lb.AbstractC2614d0
    public Collection S(Qb.f fVar) {
        n.g(fVar, "name");
        return a0().c(fVar, d.FROM_REFLECTION);
    }

    @Override // p026bb.InterfaceC1947e
    public Class c() {
        return this.f39125t;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C2649v0) && n.c(c(), ((C2649v0) obj).c());
    }

    public int hashCode() {
        return c().hashCode();
    }

    public String toString() {
        return "file class " + AbstractC3126f.e(c()).a();
    }
}
