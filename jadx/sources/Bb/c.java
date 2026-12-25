package Bb;

import Hb.InterfaceC0913a;
import Hb.InterfaceC0914b;
import Na.AbstractC1199u;
import Na.O;
import java.util.Collection;
import java.util.Map;
import p026bb.E;
import p026bb.x;
import p126ic.AbstractC2530d0;
import p251rb.h0;

/* JADX INFO: loaded from: classes2.dex */
public class c implements Cb.g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final /* synthetic */ p125ib.k[] f2143f = {E.j(new x(c.class, "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Qb.c f2144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h0 f2145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p112hc.i f2146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InterfaceC0914b f2147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f2148e;

    public c(Db.k kVar, InterfaceC0913a interfaceC0913a, Qb.c cVar) {
        h0 h0VarA;
        Collection collectionN;
        p026bb.n.g(kVar, "c");
        p026bb.n.g(cVar, "fqName");
        this.f2144a = cVar;
        if (interfaceC0913a == null || (h0VarA = kVar.a().t().a(interfaceC0913a)) == null) {
            h0VarA = h0.f42540a;
            p026bb.n.f(h0VarA, "NO_SOURCE");
        }
        this.f2145b = h0VarA;
        this.f2146c = kVar.e().c(new b(kVar, this));
        this.f2147d = (interfaceC0913a == null || (collectionN = interfaceC0913a.n()) == null) ? null : (InterfaceC0914b) AbstractC1199u.k0(collectionN);
        boolean z10 = false;
        if (interfaceC0913a != null && interfaceC0913a.c()) {
            z10 = true;
        }
        this.f2148e = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2530d0 g(Db.k kVar, c cVar) {
        AbstractC2530d0 abstractC2530d0R = kVar.d().p().p(cVar.f()).r();
        p026bb.n.f(abstractC2530d0R, "getDefaultType(...)");
        return abstractC2530d0R;
    }

    @Override // p265sb.c
    public Map a() {
        return O.i();
    }

    @Override // Cb.g
    public boolean c() {
        return this.f2148e;
    }

    protected final InterfaceC0914b d() {
        return this.f2147d;
    }

    @Override // p265sb.c
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public AbstractC2530d0 getType() {
        return (AbstractC2530d0) p112hc.m.a(this.f2146c, this, f2143f[0]);
    }

    @Override // p265sb.c
    public Qb.c f() {
        return this.f2144a;
    }

    @Override // p265sb.c
    public h0 m() {
        return this.f2145b;
    }
}
