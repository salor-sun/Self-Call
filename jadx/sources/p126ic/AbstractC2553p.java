package p126ic;

import Ma.D;
import Ma.j;
import Ma.m;
import Na.AbstractC1199u;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import p026bb.n;
import p112hc.i;
import p140jc.g;
import p140jc.h;
import p154kc.l;
import p251rb.InterfaceC2934h;
import p251rb.k0;

/* JADX INFO: renamed from: ic.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2553p extends AbstractC2558v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f37900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f37901c;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ic.p$a */
    final class a implements v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g f37902a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Lazy f37903b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AbstractC2553p f37904c;

        public a(AbstractC2553p abstractC2553p, g gVar) {
            n.g(gVar, "kotlinTypeRefiner");
            this.f37904c = abstractC2553p;
            this.f37902a = gVar;
            this.f37903b = j.a(m.PUBLICATION, new C2551o(this, abstractC2553p));
        }

        private final List d() {
            return (List) this.f37903b.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List f(a aVar, AbstractC2553p abstractC2553p) {
            return h.b(aVar.f37902a, abstractC2553p.m());
        }

        @Override // p126ic.v0
        public List b() {
            List listB = this.f37904c.b();
            n.f(listB, "getParameters(...)");
            return listB;
        }

        @Override // p126ic.v0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public List m() {
            return d();
        }

        public boolean equals(Object obj) {
            return this.f37904c.equals(obj);
        }

        public int hashCode() {
            return this.f37904c.hashCode();
        }

        @Override // p126ic.v0
        public p209ob.i p() {
            p209ob.i iVarP = this.f37904c.p();
            n.f(iVarP, "getBuiltIns(...)");
            return iVarP;
        }

        @Override // p126ic.v0
        public v0 q(g gVar) {
            n.g(gVar, "kotlinTypeRefiner");
            return this.f37904c.q(gVar);
        }

        @Override // p126ic.v0
        public InterfaceC2934h r() {
            return this.f37904c.r();
        }

        @Override // p126ic.v0
        public boolean s() {
            return this.f37904c.s();
        }

        public String toString() {
            return this.f37904c.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ic.p$b */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Collection f37905a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f37906b;

        public b(Collection collection) {
            n.g(collection, "allSupertypes");
            this.f37905a = collection;
            this.f37906b = AbstractC1199u.e(l.f38704a.l());
        }

        public final Collection a() {
            return this.f37905a;
        }

        public final List b() {
            return this.f37906b;
        }

        public final void c(List list) {
            n.g(list, "<set-?>");
            this.f37906b = list;
        }
    }

    public AbstractC2553p(p112hc.n nVar) {
        n.g(nVar, "storageManager");
        this.f37900b = nVar.b(new C2537h(this), C2539i.f37877q, new C2541j(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b B(AbstractC2553p abstractC2553p) {
        return new b(abstractC2553p.o());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b C(boolean z10) {
        return new b(AbstractC1199u.e(l.f38704a.l()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D D(AbstractC2553p abstractC2553p, b bVar) {
        n.g(bVar, "supertypes");
        Collection collectionA = abstractC2553p.w().a(abstractC2553p, bVar.a(), new C2543k(abstractC2553p), new C2545l(abstractC2553p));
        if (collectionA.isEmpty()) {
            S sT = abstractC2553p.t();
            collectionA = sT != null ? AbstractC1199u.e(sT) : null;
            if (collectionA == null) {
                collectionA = AbstractC1199u.l();
            }
        }
        if (abstractC2553p.v()) {
            abstractC2553p.w().a(abstractC2553p, collectionA, new C2547m(abstractC2553p), new C2549n(abstractC2553p));
        }
        List listU0 = collectionA instanceof List ? (List) collectionA : null;
        if (listU0 == null) {
            listU0 = AbstractC1199u.U0(collectionA);
        }
        bVar.c(abstractC2553p.y(listU0));
        return D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable E(AbstractC2553p abstractC2553p, v0 v0Var) {
        n.g(v0Var, "it");
        return abstractC2553p.n(v0Var, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D F(AbstractC2553p abstractC2553p, S s10) {
        n.g(s10, "it");
        abstractC2553p.A(s10);
        return D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable G(AbstractC2553p abstractC2553p, v0 v0Var) {
        n.g(v0Var, "it");
        return abstractC2553p.n(v0Var, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D H(AbstractC2553p abstractC2553p, S s10) {
        n.g(s10, "it");
        abstractC2553p.z(s10);
        return D.f10906a;
    }

    private final Collection n(v0 v0Var, boolean z10) {
        List listF0;
        AbstractC2553p abstractC2553p = v0Var instanceof AbstractC2553p ? (AbstractC2553p) v0Var : null;
        if (abstractC2553p != null && (listF0 = AbstractC1199u.F0(((b) abstractC2553p.f37900b.invoke()).a(), abstractC2553p.u(z10))) != null) {
            return listF0;
        }
        Collection collectionM = v0Var.m();
        n.f(collectionM, "getSupertypes(...)");
        return collectionM;
    }

    protected void A(S s10) {
        n.g(s10, "type");
    }

    protected abstract Collection o();

    @Override // p126ic.v0
    public v0 q(g gVar) {
        n.g(gVar, "kotlinTypeRefiner");
        return new a(this, gVar);
    }

    protected abstract S t();

    protected Collection u(boolean z10) {
        return AbstractC1199u.l();
    }

    protected boolean v() {
        return this.f37901c;
    }

    protected abstract k0 w();

    @Override // p126ic.v0
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public List m() {
        return ((b) this.f37900b.invoke()).b();
    }

    protected List y(List list) {
        n.g(list, "supertypes");
        return list;
    }

    protected void z(S s10) {
        n.g(s10, "type");
    }
}
