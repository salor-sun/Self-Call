package p251rb;

import Qb.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class T {
    public static final void a(O o10, c cVar, Collection collection) {
        n.g(o10, "<this>");
        n.g(cVar, "fqName");
        n.g(collection, "packageFragments");
        if (o10 instanceof U) {
            ((U) o10).c(cVar, collection);
        } else {
            collection.addAll(o10.a(cVar));
        }
    }

    public static final boolean b(O o10, c cVar) {
        n.g(o10, "<this>");
        n.g(cVar, "fqName");
        return o10 instanceof U ? ((U) o10).b(cVar) : c(o10, cVar).isEmpty();
    }

    public static final List c(O o10, c cVar) {
        n.g(o10, "<this>");
        n.g(cVar, "fqName");
        ArrayList arrayList = new ArrayList();
        a(o10, cVar, arrayList);
        return arrayList;
    }
}
