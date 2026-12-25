package Jb;

import Na.AbstractC1199u;
import Na.X;
import java.util.Collection;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p070ec.C2367i;
import p070ec.C2372n;
import p070ec.C2382y;
import p098gc.M;
import p251rb.InterfaceC2931e;
import p251rb.N;

/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f7996b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set f7997c = X.c(Kb.a.EnumC0130a.CLASS);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set f7998d = X.g(Kb.a.EnumC0130a.FILE_FACADE, Kb.a.EnumC0130a.MULTIFILE_CLASS_PART);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Nb.c f7999e = new Nb.c(1, 1, 2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Nb.c f8000f = new Nb.c(1, 1, 11);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Nb.c f8001g = new Nb.c(1, 1, 13);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C2372n f8002a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Nb.c a() {
            return n.f8001g;
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection d() {
        return AbstractC1199u.l();
    }

    private final p098gc.r e(x xVar) {
        if (f().g().e()) {
            return p098gc.r.STABLE;
        }
        return xVar.d().j() ? p098gc.r.UNSTABLE : p098gc.r.STABLE;
    }

    private final C2382y g(x xVar) {
        if (i() || xVar.d().d().h(h())) {
            return null;
        }
        return new C2382y(xVar.d().d(), Nb.c.f11736i, h(), h().k(xVar.d().d().j()), xVar.a(), xVar.o());
    }

    private final Nb.c h() {
        return f().g().d();
    }

    private final boolean i() {
        return f().g().f();
    }

    private final boolean j(x xVar) {
        return !f().g().b() && xVar.d().i() && p026bb.n.c(xVar.d().d(), f8000f);
    }

    private final boolean k(x xVar) {
        return (f().g().g() && (xVar.d().i() || p026bb.n.c(xVar.d().d(), f7999e))) || j(xVar);
    }

    private final String[] m(x xVar, Set set) {
        Kb.a aVarD = xVar.d();
        String[] strArrA = aVarD.a();
        if (strArrA == null) {
            strArrA = aVarD.b();
        }
        if (strArrA == null || !set.contains(aVarD.c())) {
            return null;
        }
        return strArrA;
    }

    public final p027bc.k c(N n10, x xVar) {
        String[] strArrG;
        Pair pairM;
        p026bb.n.g(n10, "descriptor");
        p026bb.n.g(xVar, "kotlinClass");
        String[] strArrM = m(xVar, f7998d);
        if (strArrM == null || (strArrG = xVar.d().g()) == null) {
            return null;
        }
        try {
            try {
                pairM = Pb.h.m(strArrM, strArrG);
            } catch (Sb.k e10) {
                throw new IllegalStateException("Could not read data from " + xVar.a(), e10);
            }
        } catch (Throwable th) {
            if (i() || xVar.d().d().h(h())) {
                throw th;
            }
            pairM = null;
        }
        if (pairM == null) {
            return null;
        }
        Pb.e eVar = (Pb.e) pairM.getFirst();
        Lb.m mVar = (Lb.m) pairM.getSecond();
        r rVar = new r(xVar, mVar, eVar, g(xVar), k(xVar), e(xVar));
        return new M(n10, mVar, eVar, xVar.d().d(), rVar, f(), "scope for " + rVar + " in " + n10, m.f7995q);
    }

    public final C2372n f() {
        C2372n c2372n = this.f8002a;
        if (c2372n != null) {
            return c2372n;
        }
        p026bb.n.t("components");
        return null;
    }

    public final C2367i l(x xVar) {
        String[] strArrG;
        Pair pairI;
        p026bb.n.g(xVar, "kotlinClass");
        String[] strArrM = m(xVar, f7997c);
        if (strArrM == null || (strArrG = xVar.d().g()) == null) {
            return null;
        }
        try {
            try {
                pairI = Pb.h.i(strArrM, strArrG);
            } catch (Sb.k e10) {
                throw new IllegalStateException("Could not read data from " + xVar.a(), e10);
            }
        } catch (Throwable th) {
            if (i() || xVar.d().d().h(h())) {
                throw th;
            }
            pairI = null;
        }
        if (pairI == null) {
            return null;
        }
        return new C2367i((Pb.e) pairI.getFirst(), (Lb.c) pairI.getSecond(), xVar.d().d(), new z(xVar, g(xVar), k(xVar), e(xVar)));
    }

    public final InterfaceC2931e n(x xVar) {
        p026bb.n.g(xVar, "kotlinClass");
        C2367i c2367iL = l(xVar);
        if (c2367iL == null) {
            return null;
        }
        return f().f().e(xVar.o(), c2367iL);
    }

    public final void o(k kVar) {
        p026bb.n.g(kVar, "components");
        p(kVar.a());
    }

    public final void p(C2372n c2372n) {
        p026bb.n.g(c2372n, "<set-?>");
        this.f8002a = c2372n;
    }
}
