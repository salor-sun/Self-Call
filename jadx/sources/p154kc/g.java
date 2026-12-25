package p154kc;

import Na.AbstractC1199u;
import Na.X;
import Qb.f;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p026bb.n;
import p027bc.d;
import p027bc.k;
import p251rb.InterfaceC2934h;
import p363zb.b;

/* JADX INFO: loaded from: classes2.dex */
public class g implements k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f38592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f38593c;

    public g(h hVar, String... strArr) {
        n.g(hVar, "kind");
        n.g(strArr, "formatParams");
        this.f38592b = hVar;
        String strF = hVar.f();
        Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length);
        String str = String.format(strF, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        n.f(str, "format(...)");
        this.f38593c = str;
    }

    @Override // p027bc.k
    public Set b() {
        return X.d();
    }

    @Override // p027bc.k
    public Set d() {
        return X.d();
    }

    @Override // p027bc.n
    public Collection e(d dVar, Function1 function1) {
        n.g(dVar, "kindFilter");
        n.g(function1, "nameFilter");
        return AbstractC1199u.l();
    }

    @Override // p027bc.n
    public InterfaceC2934h f(f fVar, b bVar) {
        n.g(fVar, "name");
        n.g(bVar, "location");
        String str = String.format(b.ERROR_CLASS.f(), Arrays.copyOf(new Object[]{fVar}, 1));
        n.f(str, "format(...)");
        f fVarO = f.o(str);
        n.f(fVarO, "special(...)");
        return new a(fVarO);
    }

    @Override // p027bc.k
    public Set g() {
        return X.d();
    }

    @Override // p027bc.k
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Set a(f fVar, b bVar) {
        n.g(fVar, "name");
        n.g(bVar, "location");
        return X.c(new c(l.f38704a.h()));
    }

    @Override // p027bc.k
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Set c(f fVar, b bVar) {
        n.g(fVar, "name");
        n.g(bVar, "location");
        return l.f38704a.j();
    }

    protected final String j() {
        return this.f38593c;
    }

    public String toString() {
        return "ErrorScope{" + this.f38593c + '}';
    }
}
