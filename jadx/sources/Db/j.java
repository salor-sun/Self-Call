package Db;

import Ab.AbstractC0646t;
import Eb.D;
import Hb.u;
import Na.AbstractC1199u;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p251rb.U;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f3780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p112hc.a f3781b;

    public j(d dVar) {
        p026bb.n.g(dVar, "components");
        k kVar = new k(dVar, p.a.f3793a, Ma.j.c(null));
        this.f3780a = kVar;
        this.f3781b = kVar.e().a();
    }

    private final D e(Qb.c cVar) {
        u uVarA = AbstractC0646t.a(this.f3780a.a().d(), cVar, false, 2, null);
        if (uVarA == null) {
            return null;
        }
        return (D) this.f3781b.a(cVar, new i(this, uVarA));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D f(j jVar, u uVar) {
        return new D(jVar.f3780a, uVar);
    }

    @Override // p251rb.O
    public List a(Qb.c cVar) {
        p026bb.n.g(cVar, "fqName");
        return AbstractC1199u.p(e(cVar));
    }

    @Override // p251rb.U
    public boolean b(Qb.c cVar) {
        p026bb.n.g(cVar, "fqName");
        return AbstractC0646t.a(this.f3780a.a().d(), cVar, false, 2, null) == null;
    }

    @Override // p251rb.U
    public void c(Qb.c cVar, Collection collection) {
        p026bb.n.g(cVar, "fqName");
        p026bb.n.g(collection, "packageFragments");
        p266sc.a.a(collection, e(cVar));
    }

    @Override // p251rb.O
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public List t(Qb.c cVar, Function1 function1) {
        p026bb.n.g(cVar, "fqName");
        p026bb.n.g(function1, "nameFilter");
        D dE = e(cVar);
        List listX0 = dE != null ? dE.X0() : null;
        return listX0 == null ? AbstractC1199u.l() : listX0;
    }

    public String toString() {
        return "LazyJavaPackageFragmentProvider of module " + this.f3780a.a().m();
    }
}
