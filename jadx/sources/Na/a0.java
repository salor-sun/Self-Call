package Na;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a0 extends Z {
    public static Set h(Set set, Iterable iterable) {
        p026bb.n.g(set, "<this>");
        p026bb.n.g(iterable, "elements");
        Collection<?> collectionE = B.E(iterable);
        if (collectionE.isEmpty()) {
            return F.Y0(set);
        }
        if (!(collectionE instanceof Set)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(set);
            linkedHashSet.removeAll(collectionE);
            return linkedHashSet;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (Object obj : set) {
            if (!((Set) collectionE).contains(obj)) {
                linkedHashSet2.add(obj);
            }
        }
        return linkedHashSet2;
    }

    public static Set i(Set set, Object obj) {
        p026bb.n.g(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(Q.e(set.size()));
        boolean z10 = false;
        for (Object obj2 : set) {
            boolean z11 = true;
            if (!z10 && p026bb.n.c(obj2, obj)) {
                z10 = true;
                z11 = false;
            }
            if (z11) {
                linkedHashSet.add(obj2);
            }
        }
        return linkedHashSet;
    }

    public static Set j(Set set, Iterable iterable) {
        int size;
        p026bb.n.g(set, "<this>");
        p026bb.n.g(iterable, "elements");
        Integer numX = AbstractC1202x.x(iterable);
        if (numX != null) {
            size = set.size() + numX.intValue();
        } else {
            size = set.size() * 2;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(Q.e(size));
        linkedHashSet.addAll(set);
        B.B(linkedHashSet, iterable);
        return linkedHashSet;
    }

    public static Set k(Set set, Object obj) {
        p026bb.n.g(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(Q.e(set.size() + 1));
        linkedHashSet.addAll(set);
        linkedHashSet.add(obj);
        return linkedHashSet;
    }
}
