package p154kc;

import Ma.j;
import Na.AbstractC1199u;
import Na.X;
import Qb.c;
import Qb.f;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import p026bb.n;
import p209ob.g;
import p209ob.i;
import p251rb.G;
import p251rb.H;
import p251rb.InterfaceC2939m;
import p251rb.InterfaceC2941o;
import p251rb.V;
import p265sb.h;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements H {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final e f38585q = new e();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final f f38586r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final List f38587s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final List f38588t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final Set f38589u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Lazy f38590v;

    static {
        f fVarO = f.o(b.ERROR_MODULE.f());
        n.f(fVarO, "special(...)");
        f38586r = fVarO;
        f38587s = AbstractC1199u.l();
        f38588t = AbstractC1199u.l();
        f38589u = X.d();
        f38590v = j.b(d.f38584q);
    }

    private e() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g x0() {
        return g.f40790h.a();
    }

    @Override // p251rb.H
    public Object D(G g10) {
        n.g(g10, "capability");
        return null;
    }

    @Override // p251rb.H
    public List D0() {
        return f38588t;
    }

    @Override // p251rb.H
    public V G(c cVar) {
        n.g(cVar, "fqName");
        throw new IllegalStateException("Should not be called!");
    }

    public f J0() {
        return f38586r;
    }

    @Override // p251rb.H
    public boolean O0(H h10) {
        n.g(h10, "targetModule");
        return false;
    }

    @Override // p251rb.InterfaceC2939m
    public Object U(InterfaceC2941o interfaceC2941o, Object obj) {
        n.g(interfaceC2941o, "visitor");
        return null;
    }

    @Override // p251rb.InterfaceC2939m
    public InterfaceC2939m b() {
        return null;
    }

    @Override // p265sb.a
    public h getAnnotations() {
        return h.f43060m.b();
    }

    @Override // p251rb.J
    public f getName() {
        return J0();
    }

    @Override // p251rb.H
    public i p() {
        return (i) f38590v.getValue();
    }

    @Override // p251rb.H
    public Collection t(c cVar, Function1 function1) {
        n.g(cVar, "fqName");
        n.g(function1, "nameFilter");
        return AbstractC1199u.l();
    }

    @Override // p251rb.InterfaceC2939m
    public InterfaceC2939m a() {
        return this;
    }
}
