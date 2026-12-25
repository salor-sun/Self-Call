package Na;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
public abstract class S extends Q {
    public static Map i() {
        I i10 = I.f11647q;
        p026bb.n.e(i10, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return i10;
    }

    public static Object j(Map map, Object obj) {
        p026bb.n.g(map, "<this>");
        return P.a(map, obj);
    }

    public static HashMap k(Pair... pairArr) {
        p026bb.n.g(pairArr, "pairs");
        HashMap map = new HashMap(Q.e(pairArr.length));
        q(map, pairArr);
        return map;
    }

    public static Map l(Pair... pairArr) {
        p026bb.n.g(pairArr, "pairs");
        return pairArr.length > 0 ? v(pairArr, new LinkedHashMap(Q.e(pairArr.length))) : i();
    }

    public static Map m(Pair... pairArr) {
        p026bb.n.g(pairArr, "pairs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(Q.e(pairArr.length));
        q(linkedHashMap, pairArr);
        return linkedHashMap;
    }

    public static final Map n(Map map) {
        p026bb.n.g(map, "<this>");
        int size = map.size();
        if (size != 0) {
            return size != 1 ? map : Q.g(map);
        }
        return i();
    }

    public static Map o(Map map, Map map2) {
        p026bb.n.g(map, "<this>");
        p026bb.n.g(map2, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    public static final void p(Map map, Iterable iterable) {
        p026bb.n.g(map, "<this>");
        p026bb.n.g(iterable, "pairs");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            map.put(pair.getFirst(), pair.getSecond());
        }
    }

    public static final void q(Map map, Pair[] pairArr) {
        p026bb.n.g(map, "<this>");
        p026bb.n.g(pairArr, "pairs");
        for (Pair pair : pairArr) {
            map.put(pair.getFirst(), pair.getSecond());
        }
    }

    public static Map r(Iterable iterable) {
        p026bb.n.g(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return n(s(iterable, new LinkedHashMap()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return i();
        }
        if (size != 1) {
            return s(iterable, new LinkedHashMap(Q.e(collection.size())));
        }
        return Q.f((Pair) (iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next()));
    }

    public static final Map s(Iterable iterable, Map map) {
        p026bb.n.g(iterable, "<this>");
        p026bb.n.g(map, "destination");
        p(map, iterable);
        return map;
    }

    public static Map t(Map map) {
        p026bb.n.g(map, "<this>");
        int size = map.size();
        if (size != 0) {
            return size != 1 ? w(map) : Q.g(map);
        }
        return i();
    }

    public static Map u(Pair[] pairArr) {
        p026bb.n.g(pairArr, "<this>");
        int length = pairArr.length;
        if (length != 0) {
            return length != 1 ? v(pairArr, new LinkedHashMap(Q.e(pairArr.length))) : Q.f(pairArr[0]);
        }
        return i();
    }

    public static final Map v(Pair[] pairArr, Map map) {
        p026bb.n.g(pairArr, "<this>");
        p026bb.n.g(map, "destination");
        q(map, pairArr);
        return map;
    }

    public static Map w(Map map) {
        p026bb.n.g(map, "<this>");
        return new LinkedHashMap(map);
    }
}
