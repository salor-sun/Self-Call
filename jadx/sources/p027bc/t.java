package p027bc;

import Ma.j;
import Qb.f;
import Vb.e;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import p026bb.n;
import p126ic.E0;
import p126ic.G0;
import p251rb.InterfaceC2934h;
import p251rb.InterfaceC2939m;
import p251rb.j0;
import p266sc.a;
import p363zb.b;

/* JADX INFO: loaded from: classes2.dex */
public final class t implements k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f27417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f27418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final G0 f27419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map f27420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Lazy f27421f;

    public t(k kVar, G0 g10) {
        n.g(kVar, "workerScope");
        n.g(g10, "givenSubstitutor");
        this.f27417b = kVar;
        this.f27418c = j.b(new r(g10));
        E0 e0J = g10.j();
        n.f(e0J, "getSubstitution(...)");
        this.f27419d = e.h(e0J, false, 1, null).c();
        this.f27421f = j.b(new s(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection h(t tVar) {
        return tVar.l(n.a.a(tVar.f27417b, null, null, 3, null));
    }

    private final Collection k() {
        return (Collection) this.f27421f.getValue();
    }

    private final Collection l(Collection collection) {
        if (this.f27419d.k() || collection.isEmpty()) {
            return collection;
        }
        LinkedHashSet linkedHashSetG = a.g(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            linkedHashSetG.add(m((InterfaceC2939m) it.next()));
        }
        return linkedHashSetG;
    }

    private final InterfaceC2939m m(InterfaceC2939m interfaceC2939m) {
        if (this.f27419d.k()) {
            return interfaceC2939m;
        }
        if (this.f27420e == null) {
            this.f27420e = new HashMap();
        }
        Map map = this.f27420e;
        n.d(map);
        Object objC = map.get(interfaceC2939m);
        if (objC == null) {
            if (!(interfaceC2939m instanceof j0)) {
                throw new IllegalStateException(("Unknown descriptor in scope: " + interfaceC2939m).toString());
            }
            objC = ((j0) interfaceC2939m).c(this.f27419d);
            if (objC == null) {
                throw new AssertionError("We expect that no conflict should happen while substitution is guaranteed to generate invariant projection, but " + interfaceC2939m + " substitution fails");
            }
            map.put(interfaceC2939m, objC);
        }
        InterfaceC2939m interfaceC2939m2 = (InterfaceC2939m) objC;
        n.e(interfaceC2939m2, "null cannot be cast to non-null type D of org.jetbrains.kotlin.resolve.scopes.SubstitutingScope.substitute");
        return interfaceC2939m2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G0 n(G0 g10) {
        return g10.j().c();
    }

    @Override // p027bc.k
    public Collection a(f fVar, b bVar) {
        n.g(fVar, "name");
        n.g(bVar, "location");
        return l(this.f27417b.a(fVar, bVar));
    }

    @Override // p027bc.k
    public Set b() {
        return this.f27417b.b();
    }

    @Override // p027bc.k
    public Collection c(f fVar, b bVar) {
        n.g(fVar, "name");
        n.g(bVar, "location");
        return l(this.f27417b.c(fVar, bVar));
    }

    @Override // p027bc.k
    public Set d() {
        return this.f27417b.d();
    }

    @Override // p027bc.n
    public Collection e(d dVar, Function1 function1) {
        n.g(dVar, "kindFilter");
        n.g(function1, "nameFilter");
        return k();
    }

    @Override // p027bc.n
    public InterfaceC2934h f(f fVar, b bVar) {
        n.g(fVar, "name");
        n.g(bVar, "location");
        InterfaceC2934h interfaceC2934hF = this.f27417b.f(fVar, bVar);
        if (interfaceC2934hF != null) {
            return (InterfaceC2934h) m(interfaceC2934hF);
        }
        return null;
    }

    @Override // p027bc.k
    public Set g() {
        return this.f27417b.g();
    }
}
