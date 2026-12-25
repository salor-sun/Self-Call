package p027bc;

import Na.AbstractC1199u;
import Qb.f;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p026bb.n;
import p251rb.InterfaceC2934h;
import p251rb.g0;
import p266sc.i;
import p363zb.b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class l implements k {
    @Override // p027bc.k
    public Collection a(f fVar, b bVar) {
        n.g(fVar, "name");
        n.g(bVar, "location");
        return AbstractC1199u.l();
    }

    @Override // p027bc.k
    public Set b() {
        Collection collectionE = e(d.f27385v, i.k());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : collectionE) {
            if (obj instanceof g0) {
                f name = ((g0) obj).getName();
                n.f(name, "getName(...)");
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // p027bc.k
    public Collection c(f fVar, b bVar) {
        n.g(fVar, "name");
        n.g(bVar, "location");
        return AbstractC1199u.l();
    }

    @Override // p027bc.k
    public Set d() {
        Collection collectionE = e(d.f27386w, i.k());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : collectionE) {
            if (obj instanceof g0) {
                f name = ((g0) obj).getName();
                n.f(name, "getName(...)");
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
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
        return null;
    }

    @Override // p027bc.k
    public Set g() {
        return null;
    }
}
