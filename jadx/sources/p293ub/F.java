package p293ub;

import Ma.j;
import Na.AbstractC1193n;
import Na.AbstractC1199u;
import Na.X;
import Qb.c;
import Qb.f;
import Rb.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p112hc.g;
import p112hc.n;
import p209ob.i;
import p251rb.C;
import p251rb.G;
import p251rb.H;
import p251rb.InterfaceC2939m;
import p251rb.InterfaceC2941o;
import p251rb.O;
import p251rb.V;
import p265sb.h;

/* JADX INFO: loaded from: classes2.dex */
public final class F extends AbstractC3022m implements H {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final g f43847A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Lazy f43848B;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final n f43849s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final i f43850t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final f f43851u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Map f43852v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final I f43853w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private B f43854x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private O f43855y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f43856z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public F(f fVar, n nVar, i iVar, a aVar) {
        this(fVar, nVar, iVar, aVar, null, null, 48, null);
        p026bb.n.g(fVar, "moduleName");
        p026bb.n.g(nVar, "storageManager");
        p026bb.n.g(iVar, "builtIns");
    }

    private final String S0() {
        String string = getName().toString();
        p026bb.n.f(string, "toString(...)");
        return string;
    }

    private final C3021l U0() {
        return (C3021l) this.f43848B.getValue();
    }

    private final boolean W0() {
        return this.f43855y != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3021l Y0(F f10) {
        B b10 = f10.f43854x;
        if (b10 == null) {
            throw new AssertionError("Dependencies of module " + f10.S0() + " were not set before querying module content");
        }
        List listA = b10.a();
        f10.R0();
        listA.contains(f10);
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            ((F) it.next()).W0();
        }
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listA, 10));
        Iterator it2 = listA.iterator();
        while (it2.hasNext()) {
            O o10 = ((F) it2.next()).f43855y;
            p026bb.n.d(o10);
            arrayList.add(o10);
        }
        return new C3021l(arrayList, "CompositeProvider@ModuleDescriptor for " + f10.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final V Z0(F f10, c cVar) {
        p026bb.n.g(cVar, "fqName");
        return f10.f43853w.a(f10, cVar, f10.f43849s);
    }

    @Override // p251rb.H
    public Object D(G g10) {
        p026bb.n.g(g10, "capability");
        Object obj = this.f43852v.get(g10);
        if (obj == null) {
            return null;
        }
        return obj;
    }

    @Override // p251rb.H
    public List D0() {
        B b10 = this.f43854x;
        if (b10 != null) {
            return b10.b();
        }
        throw new AssertionError("Dependencies of module " + S0() + " were not set");
    }

    @Override // p251rb.H
    public V G(c cVar) {
        p026bb.n.g(cVar, "fqName");
        R0();
        return (V) this.f43847A.c(cVar);
    }

    @Override // p251rb.H
    public boolean O0(H h10) {
        p026bb.n.g(h10, "targetModule");
        if (p026bb.n.c(this, h10)) {
            return true;
        }
        B b10 = this.f43854x;
        p026bb.n.d(b10);
        return AbstractC1199u.b0(b10.c(), h10) || D0().contains(h10) || h10.D0().contains(this);
    }

    public void R0() {
        if (X0()) {
            return;
        }
        C.a(this);
    }

    public final O T0() {
        R0();
        return U0();
    }

    @Override // p251rb.InterfaceC2939m
    public Object U(InterfaceC2941o interfaceC2941o, Object obj) {
        return H.a.a(this, interfaceC2941o, obj);
    }

    public final void V0(O o10) {
        p026bb.n.g(o10, "providerForModuleContent");
        W0();
        this.f43855y = o10;
    }

    public boolean X0() {
        return this.f43856z;
    }

    public final void a1(List list) {
        p026bb.n.g(list, "descriptors");
        b1(list, X.d());
    }

    @Override // p251rb.InterfaceC2939m
    public InterfaceC2939m b() {
        return H.a.b(this);
    }

    public final void b1(List list, Set set) {
        p026bb.n.g(list, "descriptors");
        p026bb.n.g(set, "friends");
        c1(new C(list, set, AbstractC1199u.l(), X.d()));
    }

    public final void c1(B b10) {
        p026bb.n.g(b10, "dependencies");
        this.f43854x = b10;
    }

    public final void d1(F... fArr) {
        p026bb.n.g(fArr, "descriptors");
        a1(AbstractC1193n.I0(fArr));
    }

    @Override // p251rb.H
    public i p() {
        return this.f43850t;
    }

    @Override // p251rb.H
    public Collection t(c cVar, Function1 function1) {
        p026bb.n.g(cVar, "fqName");
        p026bb.n.g(function1, "nameFilter");
        R0();
        return T0().t(cVar, function1);
    }

    @Override // p293ub.AbstractC3022m
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        if (!X0()) {
            sb2.append(" !isValid");
        }
        sb2.append(" packageFragmentProvider: ");
        O o10 = this.f43855y;
        sb2.append(o10 != null ? o10.getClass().getSimpleName() : null);
        return sb2.toString();
    }

    public /* synthetic */ F(f fVar, n nVar, i iVar, a aVar, Map map, f fVar2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, nVar, iVar, (i10 & 8) != 0 ? null : aVar, (i10 & 16) != 0 ? Na.O.i() : map, (i10 & 32) != 0 ? null : fVar2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(f fVar, n nVar, i iVar, a aVar, Map map, f fVar2) {
        super(h.f43060m.b(), fVar);
        p026bb.n.g(fVar, "moduleName");
        p026bb.n.g(nVar, "storageManager");
        p026bb.n.g(iVar, "builtIns");
        p026bb.n.g(map, "capabilities");
        this.f43849s = nVar;
        this.f43850t = iVar;
        this.f43851u = fVar2;
        if (fVar.m()) {
            this.f43852v = map;
            I i10 = (I) D(I.f43867a.a());
            this.f43853w = i10 == null ? I.b.f43870b : i10;
            this.f43856z = true;
            this.f43847A = nVar.i(new D(this));
            this.f43848B = j.b(new E(this));
            return;
        }
        throw new IllegalArgumentException("Module name must be special: " + fVar);
    }
}
