package p293ub;

import Na.AbstractC1199u;
import Qb.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p026bb.n;
import p251rb.O;
import p251rb.T;
import p251rb.U;

/* JADX INFO: renamed from: ub.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3021l implements U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f43986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f43987b;

    public C3021l(List list, String str) {
        n.g(list, "providers");
        n.g(str, "debugName");
        this.f43986a = list;
        this.f43987b = str;
        list.size();
        AbstractC1199u.Y0(list).size();
    }

    @Override // p251rb.O
    public List a(c cVar) {
        n.g(cVar, "fqName");
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f43986a.iterator();
        while (it.hasNext()) {
            T.a((O) it.next(), cVar, arrayList);
        }
        return AbstractC1199u.U0(arrayList);
    }

    @Override // p251rb.U
    public boolean b(c cVar) {
        n.g(cVar, "fqName");
        List list = this.f43986a;
        if (list != null && list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!T.b((O) it.next(), cVar)) {
                return false;
            }
        }
        return true;
    }

    @Override // p251rb.U
    public void c(c cVar, Collection collection) {
        n.g(cVar, "fqName");
        n.g(collection, "packageFragments");
        Iterator it = this.f43986a.iterator();
        while (it.hasNext()) {
            T.a((O) it.next(), cVar, collection);
        }
    }

    @Override // p251rb.O
    public Collection t(c cVar, Function1 function1) {
        n.g(cVar, "fqName");
        n.g(function1, "nameFilter");
        HashSet hashSet = new HashSet();
        Iterator it = this.f43986a.iterator();
        while (it.hasNext()) {
            hashSet.addAll(((O) it.next()).t(cVar, function1));
        }
        return hashSet;
    }

    public String toString() {
        return this.f43987b;
    }
}
