package p027bc;

import Na.AbstractC1199u;
import Qb.f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p026bb.n;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.InterfaceC2935i;
import p251rb.l0;
import p363zb.b;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f27400b;

    public g(k kVar) {
        n.g(kVar, "workerScope");
        this.f27400b = kVar;
    }

    @Override // p027bc.l, p027bc.k
    public Set b() {
        return this.f27400b.b();
    }

    @Override // p027bc.l, p027bc.k
    public Set d() {
        return this.f27400b.d();
    }

    @Override // p027bc.l, p027bc.n
    public InterfaceC2934h f(f fVar, b bVar) {
        n.g(fVar, "name");
        n.g(bVar, "location");
        InterfaceC2934h interfaceC2934hF = this.f27400b.f(fVar, bVar);
        if (interfaceC2934hF != null) {
            InterfaceC2931e interfaceC2931e = interfaceC2934hF instanceof InterfaceC2931e ? (InterfaceC2931e) interfaceC2934hF : null;
            if (interfaceC2931e != null) {
                return interfaceC2931e;
            }
            if (interfaceC2934hF instanceof l0) {
                return (l0) interfaceC2934hF;
            }
        }
        return null;
    }

    @Override // p027bc.l, p027bc.k
    public Set g() {
        return this.f27400b.g();
    }

    @Override // p027bc.l, p027bc.n
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public List e(d dVar, Function1 function1) {
        n.g(dVar, "kindFilter");
        n.g(function1, "nameFilter");
        d dVarN = dVar.n(d.f27366c.c());
        if (dVarN == null) {
            return AbstractC1199u.l();
        }
        Collection collectionE = this.f27400b.e(dVarN, function1);
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionE) {
            if (obj instanceof InterfaceC2935i) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public String toString() {
        return "Classes from " + this.f27400b;
    }
}
