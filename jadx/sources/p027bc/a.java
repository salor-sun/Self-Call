package p027bc;

import Qb.f;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p026bb.n;
import p251rb.InterfaceC2934h;
import p363zb.b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements k {
    @Override // p027bc.k
    public Collection a(f fVar, b bVar) {
        n.g(fVar, "name");
        n.g(bVar, "location");
        return i().a(fVar, bVar);
    }

    @Override // p027bc.k
    public Set b() {
        return i().b();
    }

    @Override // p027bc.k
    public Collection c(f fVar, b bVar) {
        n.g(fVar, "name");
        n.g(bVar, "location");
        return i().c(fVar, bVar);
    }

    @Override // p027bc.k
    public Set d() {
        return i().d();
    }

    @Override // p027bc.n
    public Collection e(d dVar, Function1 function1) {
        n.g(dVar, "kindFilter");
        n.g(function1, "nameFilter");
        return i().e(dVar, function1);
    }

    @Override // p027bc.n
    public InterfaceC2934h f(f fVar, b bVar) {
        n.g(fVar, "name");
        n.g(bVar, "location");
        return i().f(fVar, bVar);
    }

    @Override // p027bc.k
    public Set g() {
        return i().g();
    }

    public final k h() {
        if (!(i() instanceof a)) {
            return i();
        }
        k kVarI = i();
        n.e(kVarI, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.AbstractScopeAdapter");
        return ((a) kVarI).h();
    }

    protected abstract k i();
}
