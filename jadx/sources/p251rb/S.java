package p251rb;

import Na.AbstractC1199u;
import Qb.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p026bb.n;
import p294uc.l;

/* JADX INFO: loaded from: classes2.dex */
public final class S implements U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Collection f42510a;

    public S(Collection collection) {
        n.g(collection, "packageFragments");
        this.f42510a = collection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c f(N n10) {
        n.g(n10, "it");
        return n10.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(c cVar, c cVar2) {
        n.g(cVar2, "it");
        return !cVar2.c() && n.c(cVar2.d(), cVar);
    }

    @Override // p251rb.O
    public List a(c cVar) {
        n.g(cVar, "fqName");
        Collection collection = this.f42510a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            if (n.c(((N) obj).f(), cVar)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // p251rb.U
    public boolean b(c cVar) {
        n.g(cVar, "fqName");
        Collection collection = this.f42510a;
        if ((collection instanceof Collection) && collection.isEmpty()) {
            return true;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (n.c(((N) it.next()).f(), cVar)) {
                return false;
            }
        }
        return true;
    }

    @Override // p251rb.U
    public void c(c cVar, Collection collection) {
        n.g(cVar, "fqName");
        n.g(collection, "packageFragments");
        for (Object obj : this.f42510a) {
            if (n.c(((N) obj).f(), cVar)) {
                collection.add(obj);
            }
        }
    }

    @Override // p251rb.O
    public Collection t(c cVar, Function1 function1) {
        n.g(cVar, "fqName");
        n.g(function1, "nameFilter");
        return l.R(l.y(l.J(AbstractC1199u.Z(this.f42510a), P.f42508q), new Q(cVar)));
    }
}
