package p154kc;

import Qb.f;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p026bb.n;
import p027bc.d;
import p251rb.InterfaceC2934h;
import p363zb.b;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(h hVar, String... strArr) {
        super(hVar, (String[]) Arrays.copyOf(strArr, strArr.length));
        n.g(hVar, "kind");
        n.g(strArr, "formatParams");
    }

    @Override // p154kc.g, p027bc.k
    public Set b() {
        throw new IllegalStateException();
    }

    @Override // p154kc.g, p027bc.k
    public Set d() {
        throw new IllegalStateException();
    }

    @Override // p154kc.g, p027bc.n
    public Collection e(d dVar, Function1 function1) {
        n.g(dVar, "kindFilter");
        n.g(function1, "nameFilter");
        throw new IllegalStateException(j());
    }

    @Override // p154kc.g, p027bc.n
    public InterfaceC2934h f(f fVar, b bVar) {
        n.g(fVar, "name");
        n.g(bVar, "location");
        throw new IllegalStateException(j() + ", required name: " + fVar);
    }

    @Override // p154kc.g, p027bc.k
    public Set g() {
        throw new IllegalStateException();
    }

    @Override // p154kc.g, p027bc.k
    /* JADX INFO: renamed from: h */
    public Set a(f fVar, b bVar) {
        n.g(fVar, "name");
        n.g(bVar, "location");
        throw new IllegalStateException(j() + ", required name: " + fVar);
    }

    @Override // p154kc.g, p027bc.k
    /* JADX INFO: renamed from: i */
    public Set c(f fVar, b bVar) {
        n.g(fVar, "name");
        n.g(bVar, "location");
        throw new IllegalStateException(j() + ", required name: " + fVar);
    }

    @Override // p154kc.g
    public String toString() {
        return "ThrowingScope{" + j() + '}';
    }
}
