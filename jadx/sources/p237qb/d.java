package p237qb;

import Na.AbstractC1199u;
import Na.X;
import Qb.b;
import Qb.c;
import Yb.e;
import java.util.Collection;
import p026bb.n;
import p209ob.i;
import p209ob.o;
import p251rb.InterfaceC2931e;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f42216a = new d();

    private d() {
    }

    public static /* synthetic */ InterfaceC2931e f(d dVar, c cVar, i iVar, Integer num, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            num = null;
        }
        return dVar.e(cVar, iVar, num);
    }

    public final InterfaceC2931e a(InterfaceC2931e interfaceC2931e) {
        n.g(interfaceC2931e, "mutable");
        c cVarO = c.f42196a.o(Ub.i.m(interfaceC2931e));
        if (cVarO != null) {
            InterfaceC2931e interfaceC2931eP = e.m(interfaceC2931e).p(cVarO);
            n.f(interfaceC2931eP, "getBuiltInClassByFqName(...)");
            return interfaceC2931eP;
        }
        throw new IllegalArgumentException("Given class " + interfaceC2931e + " is not a mutable collection");
    }

    public final InterfaceC2931e b(InterfaceC2931e interfaceC2931e) {
        n.g(interfaceC2931e, "readOnly");
        c cVarP = c.f42196a.p(Ub.i.m(interfaceC2931e));
        if (cVarP != null) {
            InterfaceC2931e interfaceC2931eP = e.m(interfaceC2931e).p(cVarP);
            n.f(interfaceC2931eP, "getBuiltInClassByFqName(...)");
            return interfaceC2931eP;
        }
        throw new IllegalArgumentException("Given class " + interfaceC2931e + " is not a read-only collection");
    }

    public final boolean c(InterfaceC2931e interfaceC2931e) {
        n.g(interfaceC2931e, "mutable");
        return c.f42196a.k(Ub.i.m(interfaceC2931e));
    }

    public final boolean d(InterfaceC2931e interfaceC2931e) {
        n.g(interfaceC2931e, "readOnly");
        return c.f42196a.l(Ub.i.m(interfaceC2931e));
    }

    public final InterfaceC2931e e(c cVar, i iVar, Integer num) {
        n.g(cVar, "fqName");
        n.g(iVar, "builtIns");
        b bVarM = (num == null || !n.c(cVar, c.f42196a.h())) ? c.f42196a.m(cVar) : o.a(num.intValue());
        if (bVarM != null) {
            return iVar.p(bVarM.a());
        }
        return null;
    }

    public final Collection g(c cVar, i iVar) {
        n.g(cVar, "fqName");
        n.g(iVar, "builtIns");
        InterfaceC2931e interfaceC2931eF = f(this, cVar, iVar, null, 4, null);
        if (interfaceC2931eF == null) {
            return X.d();
        }
        c cVarP = c.f42196a.p(e.p(interfaceC2931eF));
        return cVarP == null ? X.c(interfaceC2931eF) : AbstractC1199u.o(interfaceC2931eF, iVar.p(cVarP));
    }
}
