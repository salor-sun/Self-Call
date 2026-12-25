package p070ec;

import Na.AbstractC1199u;
import Na.X;
import Qb.c;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p112hc.h;
import p112hc.n;
import p251rb.H;
import p251rb.N;
import p251rb.U;
import p266sc.a;

/* JADX INFO: renamed from: ec.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2361c implements U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f34715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final A f34716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final H f34717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected C2372n f34718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final h f34719e;

    public AbstractC2361c(n nVar, A a10, H h10) {
        p026bb.n.g(nVar, "storageManager");
        p026bb.n.g(a10, "finder");
        p026bb.n.g(h10, "moduleDescriptor");
        this.f34715a = nVar;
        this.f34716b = a10;
        this.f34717c = h10;
        this.f34719e = nVar.e(new C2360b(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final N f(AbstractC2361c abstractC2361c, c cVar) {
        p026bb.n.g(cVar, "fqName");
        r rVarE = abstractC2361c.e(cVar);
        if (rVarE == null) {
            return null;
        }
        rVarE.S0(abstractC2361c.g());
        return rVarE;
    }

    @Override // p251rb.O
    public List a(c cVar) {
        p026bb.n.g(cVar, "fqName");
        return AbstractC1199u.p(this.f34719e.c(cVar));
    }

    @Override // p251rb.U
    public boolean b(c cVar) {
        p026bb.n.g(cVar, "fqName");
        return (this.f34719e.v(cVar) ? (N) this.f34719e.c(cVar) : e(cVar)) == null;
    }

    @Override // p251rb.U
    public void c(c cVar, Collection collection) {
        p026bb.n.g(cVar, "fqName");
        p026bb.n.g(collection, "packageFragments");
        a.a(collection, this.f34719e.c(cVar));
    }

    protected abstract r e(c cVar);

    protected final C2372n g() {
        C2372n c2372n = this.f34718d;
        if (c2372n != null) {
            return c2372n;
        }
        p026bb.n.t("components");
        return null;
    }

    protected final A h() {
        return this.f34716b;
    }

    protected final H i() {
        return this.f34717c;
    }

    protected final n j() {
        return this.f34715a;
    }

    protected final void k(C2372n c2372n) {
        p026bb.n.g(c2372n, "<set-?>");
        this.f34718d = c2372n;
    }

    @Override // p251rb.O
    public Collection t(c cVar, Function1 function1) {
        p026bb.n.g(cVar, "fqName");
        p026bb.n.g(function1, "nameFilter");
        return X.d();
    }
}
