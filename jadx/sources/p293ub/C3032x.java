package p293ub;

import Na.AbstractC1199u;
import Qb.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p026bb.E;
import p026bb.x;
import p027bc.b;
import p112hc.i;
import p112hc.m;
import p112hc.n;
import p125ib.k;
import p251rb.InterfaceC2941o;
import p251rb.N;
import p251rb.T;
import p251rb.V;
import p265sb.h;

/* JADX INFO: renamed from: ub.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3032x extends AbstractC3022m implements V {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final /* synthetic */ k[] f44066x = {E.j(new x(C3032x.class, "fragments", "getFragments()Ljava/util/List;", 0)), E.j(new x(C3032x.class, "empty", "getEmpty()Z", 0))};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final F f44067s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final c f44068t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final i f44069u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final i f44070v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final p027bc.k f44071w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3032x(F f10, c cVar, n nVar) {
        super(h.f43060m.b(), cVar.g());
        p026bb.n.g(f10, "module");
        p026bb.n.g(cVar, "fqName");
        p026bb.n.g(nVar, "storageManager");
        this.f44067s = f10;
        this.f44068t = cVar;
        this.f44069u = nVar.c(new C3029u(this));
        this.f44070v = nVar.c(new C3030v(this));
        this.f44071w = new p027bc.i(nVar, new C3031w(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean S0(C3032x c3032x) {
        return T.b(c3032x.G0().T0(), c3032x.f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List T0(C3032x c3032x) {
        return T.c(c3032x.G0().T0(), c3032x.f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p027bc.k X0(C3032x c3032x) {
        if (c3032x.isEmpty()) {
            return bc.k.b.f27407b;
        }
        List listN0 = c3032x.n0();
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listN0, 10));
        Iterator it = listN0.iterator();
        while (it.hasNext()) {
            arrayList.add(((N) it.next()).q());
        }
        List listG0 = AbstractC1199u.G0(arrayList, new P(c3032x.G0(), c3032x.f()));
        return b.f27360d.a("package view scope for " + c3032x.f() + " in " + c3032x.G0().getName(), listG0);
    }

    @Override // p251rb.InterfaceC2939m
    public Object U(InterfaceC2941o interfaceC2941o, Object obj) {
        p026bb.n.g(interfaceC2941o, "visitor");
        return interfaceC2941o.c(this, obj);
    }

    @Override // p251rb.InterfaceC2939m
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public V b() {
        if (f().c()) {
            return null;
        }
        return G0().G(f().d());
    }

    protected final boolean V0() {
        return ((Boolean) m.a(this.f44070v, this, f44066x[1])).booleanValue();
    }

    @Override // p251rb.V
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public F G0() {
        return this.f44067s;
    }

    public boolean equals(Object obj) {
        V v10 = obj instanceof V ? (V) obj : null;
        return v10 != null && p026bb.n.c(f(), v10.f()) && p026bb.n.c(G0(), v10.G0());
    }

    @Override // p251rb.V
    public c f() {
        return this.f44068t;
    }

    public int hashCode() {
        return (G0().hashCode() * 31) + f().hashCode();
    }

    @Override // p251rb.V
    public boolean isEmpty() {
        return V0();
    }

    @Override // p251rb.V
    public List n0() {
        return (List) m.a(this.f44069u, this, f44066x[0]);
    }

    @Override // p251rb.V
    public p027bc.k q() {
        return this.f44071w;
    }
}
