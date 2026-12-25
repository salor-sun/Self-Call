package p293ub;

import Na.AbstractC1199u;
import Na.X;
import Qb.c;
import Qb.f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p026bb.n;
import p027bc.d;
import p027bc.l;
import p251rb.H;
import p251rb.V;
import p266sc.a;

/* JADX INFO: loaded from: classes2.dex */
public class P extends l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final H f43918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f43919c;

    public P(H h10, c cVar) {
        n.g(h10, "moduleDescriptor");
        n.g(cVar, "fqName");
        this.f43918b = h10;
        this.f43919c = cVar;
    }

    @Override // p027bc.l, p027bc.n
    public Collection e(d dVar, Function1 function1) {
        n.g(dVar, "kindFilter");
        n.g(function1, "nameFilter");
        if (!dVar.a(d.f27366c.f())) {
            return AbstractC1199u.l();
        }
        if (this.f43919c.c() && dVar.l().contains(bc.c.b.f27365a)) {
            return AbstractC1199u.l();
        }
        Collection collectionT = this.f43918b.t(this.f43919c, function1);
        ArrayList arrayList = new ArrayList(collectionT.size());
        Iterator it = collectionT.iterator();
        while (it.hasNext()) {
            f fVarF = ((c) it.next()).f();
            if (((Boolean) function1.c(fVarF)).booleanValue()) {
                a.a(arrayList, h(fVarF));
            }
        }
        return arrayList;
    }

    @Override // p027bc.l, p027bc.k
    public Set g() {
        return X.d();
    }

    protected final V h(f fVar) {
        n.g(fVar, "name");
        if (fVar.m()) {
            return null;
        }
        V vG = this.f43918b.G(this.f43919c.b(fVar));
        if (vG.isEmpty()) {
            return null;
        }
        return vG;
    }

    public String toString() {
        return "subpackages of " + this.f43919c + " from " + this.f43918b;
    }
}
