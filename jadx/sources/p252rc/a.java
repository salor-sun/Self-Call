package p252rc;

import java.util.Collection;
import java.util.LinkedHashSet;
import p026bb.n;
import p027bc.k;
import p266sc.j;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    public static final Collection a(Collection collection, Collection collection2) {
        n.g(collection2, "collection");
        if (collection2.isEmpty()) {
            return collection;
        }
        if (collection == null) {
            return collection2;
        }
        if (collection instanceof LinkedHashSet) {
            ((LinkedHashSet) collection).addAll(collection2);
            return collection;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        linkedHashSet.addAll(collection2);
        return linkedHashSet;
    }

    public static final j b(Iterable iterable) {
        n.g(iterable, "scopes");
        j jVar = new j();
        for (Object obj : iterable) {
            k kVar = (k) obj;
            if (kVar != null && kVar != k.b.f27407b) {
                jVar.add(obj);
            }
        }
        return jVar;
    }
}
