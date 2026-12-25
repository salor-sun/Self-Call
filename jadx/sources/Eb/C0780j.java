package Eb;

import Hb.InterfaceC0913a;
import Hb.InterfaceC0914b;
import Hb.InterfaceC0915c;
import Na.AbstractC1199u;
import Wb.C1561a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p126ic.AbstractC2530d0;
import p126ic.I0;
import p126ic.N0;
import p251rb.AbstractC2950y;
import p251rb.InterfaceC2931e;
import p251rb.t0;

/* JADX INFO: renamed from: Eb.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0780j implements Cb.g {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final /* synthetic */ p125ib.k[] f4732i = {p026bb.E.j(new p026bb.x(C0780j.class, "fqName", "getFqName()Lorg/jetbrains/kotlin/name/FqName;", 0)), p026bb.E.j(new p026bb.x(C0780j.class, "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;", 0)), p026bb.E.j(new p026bb.x(C0780j.class, "allValueArguments", "getAllValueArguments()Ljava/util/Map;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Db.k f4733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0913a f4734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p112hc.j f4735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p112hc.i f4736d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Gb.a f4737e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p112hc.i f4738f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f4739g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f4740h;

    public C0780j(Db.k kVar, InterfaceC0913a interfaceC0913a, boolean z10) {
        p026bb.n.g(kVar, "c");
        p026bb.n.g(interfaceC0913a, "javaAnnotation");
        this.f4733a = kVar;
        this.f4734b = interfaceC0913a;
        this.f4735c = kVar.e().h(new C0777g(this));
        this.f4736d = kVar.e().c(new C0778h(this));
        this.f4737e = kVar.a().t().a(interfaceC0913a);
        this.f4738f = kVar.e().c(new C0779i(this));
        this.f4739g = interfaceC0913a.c();
        this.f4740h = interfaceC0913a.K() || z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map g(C0780j c0780j) {
        Collection<InterfaceC0914b> collectionN = c0780j.f4734b.n();
        ArrayList arrayList = new ArrayList();
        for (InterfaceC0914b interfaceC0914b : collectionN) {
            Qb.f name = interfaceC0914b.getName();
            if (name == null) {
                name = Ab.I.f510c;
            }
            Wb.g gVarN = c0780j.n(interfaceC0914b);
            Pair pairA = gVarN != null ? Ma.v.a(name, gVarN) : null;
            if (pairA != null) {
                arrayList.add(pairA);
            }
        }
        return Na.O.r(arrayList);
    }

    private final InterfaceC2931e h(Qb.c cVar) {
        return AbstractC2950y.d(this.f4733a.d(), Qb.b.f13822d.c(cVar), this.f4733a.a().b().f().r());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Qb.c i(C0780j c0780j) {
        Qb.b bVarO = c0780j.f4734b.o();
        if (bVarO != null) {
            return bVarO.a();
        }
        return null;
    }

    private final Wb.g n(InterfaceC0914b interfaceC0914b) {
        if (interfaceC0914b instanceof Hb.o) {
            return Wb.i.f(Wb.i.f18258a, ((Hb.o) interfaceC0914b).getValue(), null, 2, null);
        }
        if (interfaceC0914b instanceof Hb.m) {
            Hb.m mVar = (Hb.m) interfaceC0914b;
            return q(mVar.d(), mVar.e());
        }
        if (!(interfaceC0914b instanceof Hb.e)) {
            if (interfaceC0914b instanceof InterfaceC0915c) {
                return o(((InterfaceC0915c) interfaceC0914b).a());
            }
            if (interfaceC0914b instanceof Hb.h) {
                return r(((Hb.h) interfaceC0914b).b());
            }
            return null;
        }
        Hb.e eVar = (Hb.e) interfaceC0914b;
        Qb.f name = eVar.getName();
        if (name == null) {
            name = Ab.I.f510c;
        }
        p026bb.n.d(name);
        return p(name, eVar.c());
    }

    private final Wb.g o(InterfaceC0913a interfaceC0913a) {
        return new C1561a(new C0780j(this.f4733a, interfaceC0913a, false, 4, null));
    }

    private final Wb.g p(Qb.f fVar, List list) {
        p126ic.S sM;
        if (p126ic.W.a(getType())) {
            return null;
        }
        InterfaceC2931e interfaceC2931eL = Yb.e.l(this);
        p026bb.n.d(interfaceC2931eL);
        t0 t0VarB = Bb.a.b(fVar, interfaceC2931eL);
        if (t0VarB == null || (sM = t0VarB.getType()) == null) {
            sM = this.f4733a.a().m().p().m(N0.INVARIANT, p154kc.l.d(p154kc.k.f38656T0, new String[0]));
            p026bb.n.f(sM, "getArrayType(...)");
        }
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Wb.g gVarN = n((InterfaceC0914b) it.next());
            if (gVarN == null) {
                gVarN = new Wb.u();
            }
            arrayList.add(gVarN);
        }
        return Wb.i.f18258a.b(arrayList, sM);
    }

    private final Wb.g q(Qb.b bVar, Qb.f fVar) {
        if (bVar == null || fVar == null) {
            return null;
        }
        return new Wb.k(bVar, fVar);
    }

    private final Wb.g r(Hb.x xVar) {
        return Wb.s.f18276b.a(this.f4733a.g().p(xVar, Fb.b.b(I0.COMMON, false, false, null, 7, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2530d0 s(C0780j c0780j) {
        Qb.c cVarF = c0780j.f();
        if (cVarF == null) {
            return p154kc.l.d(p154kc.k.f38658U0, c0780j.f4734b.toString());
        }
        InterfaceC2931e interfaceC2931eF = p237qb.d.f(p237qb.d.f42216a, cVarF, c0780j.f4733a.d().p(), null, 4, null);
        if (interfaceC2931eF == null) {
            Hb.g gVarB = c0780j.f4734b.b();
            interfaceC2931eF = gVarB != null ? c0780j.f4733a.a().n().a(gVarB) : null;
            if (interfaceC2931eF == null) {
                interfaceC2931eF = c0780j.h(cVarF);
            }
        }
        return interfaceC2931eF.r();
    }

    @Override // p265sb.c
    public Map a() {
        return (Map) p112hc.m.a(this.f4738f, this, f4732i[2]);
    }

    @Override // Cb.g
    public boolean c() {
        return this.f4739g;
    }

    @Override // p265sb.c
    public Qb.c f() {
        return (Qb.c) p112hc.m.b(this.f4735c, this, f4732i[0]);
    }

    @Override // p265sb.c
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Gb.a m() {
        return this.f4737e;
    }

    @Override // p265sb.c
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public AbstractC2530d0 getType() {
        return (AbstractC2530d0) p112hc.m.a(this.f4736d, this, f4732i[1]);
    }

    public final boolean l() {
        return this.f4740h;
    }

    public String toString() {
        return Tb.n.O(Tb.n.f16886h, this, null, 2, null);
    }

    public /* synthetic */ C0780j(Db.k kVar, InterfaceC0913a interfaceC0913a, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(kVar, interfaceC0913a, (i10 & 4) != 0 ? false : z10);
    }
}
