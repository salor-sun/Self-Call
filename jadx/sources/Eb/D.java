package Eb;

import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import p251rb.InterfaceC2931e;
import p251rb.h0;

/* JADX INFO: loaded from: classes2.dex */
public final class D extends p293ub.H {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    static final /* synthetic */ p125ib.k[] f4644E = {p026bb.E.j(new p026bb.x(D.class, "binaryClasses", "getBinaryClasses$descriptors_jvm()Ljava/util/Map;", 0)), p026bb.E.j(new p026bb.x(D.class, "partToFacade", "getPartToFacade()Ljava/util/HashMap;", 0))};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final C0776f f4645A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final p112hc.i f4646B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final p265sb.h f4647C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final p112hc.i f4648D;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Hb.u f4649w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Db.k f4650x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Nb.c f4651y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final p112hc.i f4652z;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4653a;

        static {
            int[] iArr = new int[Kb.a.EnumC0130a.values().length];
            try {
                iArr[Kb.a.EnumC0130a.MULTIFILE_CLASS_PART.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Kb.a.EnumC0130a.FILE_FACADE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f4653a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(Db.k kVar, Hb.u uVar) {
        super(kVar.d(), uVar.f());
        p026bb.n.g(kVar, "outerContext");
        p026bb.n.g(uVar, "jPackage");
        this.f4649w = uVar;
        Db.k kVarF = Db.c.f(kVar, this, null, 0, 6, null);
        this.f4650x = kVarF;
        this.f4651y = kVar.a().b().f().g().d();
        this.f4652z = kVarF.e().c(new A(this));
        this.f4645A = new C0776f(kVarF, uVar, this);
        this.f4646B = kVarF.e().f(new B(this), AbstractC1199u.l());
        this.f4647C = kVarF.a().i().b() ? p265sb.h.f43060m.b() : Db.h.a(kVarF, uVar);
        this.f4648D = kVarF.e().c(new C(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map T0(D d10) {
        List<String> listA = d10.f4650x.a().o().a(d10.f().a());
        ArrayList arrayList = new ArrayList();
        for (String str : listA) {
            Qb.b.a aVar = Qb.b.f13822d;
            Qb.c cVarE = Zb.d.d(str).e();
            p026bb.n.f(cVarE, "getFqNameForTopLevelClassMaybeWithDollars(...)");
            Jb.x xVarB = Jb.w.b(d10.f4650x.a().j(), aVar.c(cVarE), d10.f4651y);
            Pair pairA = xVarB != null ? Ma.v.a(str, xVarB) : null;
            if (pairA != null) {
                arrayList.add(pairA);
            }
        }
        return Na.O.r(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HashMap Y0(D d10) {
        HashMap map = new HashMap();
        for (Map.Entry entry : d10.V0().entrySet()) {
            String str = (String) entry.getKey();
            Jb.x xVar = (Jb.x) entry.getValue();
            Zb.d dVarD = Zb.d.d(str);
            p026bb.n.f(dVarD, "byInternalName(...)");
            Kb.a aVarD = xVar.d();
            int i10 = a.f4653a[aVarD.c().ordinal()];
            if (i10 == 1) {
                String strE = aVarD.e();
                if (strE != null) {
                    map.put(dVarD, Zb.d.d(strE));
                }
            } else if (i10 == 2) {
                map.put(dVarD, dVarD);
            }
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List Z0(D d10) {
        Collection collectionW = d10.f4649w.w();
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(collectionW, 10));
        Iterator it = collectionW.iterator();
        while (it.hasNext()) {
            arrayList.add(((Hb.u) it.next()).f());
        }
        return arrayList;
    }

    public final InterfaceC2931e U0(Hb.g gVar) {
        p026bb.n.g(gVar, "jClass");
        return this.f4645A.i().k0(gVar);
    }

    public final Map V0() {
        return (Map) p112hc.m.a(this.f4652z, this, f4644E[0]);
    }

    @Override // p251rb.N
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public C0776f q() {
        return this.f4645A;
    }

    public final List X0() {
        return (List) this.f4646B.invoke();
    }

    @Override // p265sb.b, p265sb.a
    public p265sb.h getAnnotations() {
        return this.f4647C;
    }

    @Override // p293ub.H, p293ub.AbstractC3023n, p251rb.InterfaceC2942p
    public h0 m() {
        return new Jb.y(this);
    }

    @Override // p293ub.H, p293ub.AbstractC3022m
    public String toString() {
        return "Lazy Java package fragment: " + f() + " of module " + this.f4650x.a().m();
    }
}
