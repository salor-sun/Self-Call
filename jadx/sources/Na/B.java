package Na;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.jvm.functions.Function1;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
public abstract class B extends A {
    public static boolean B(Collection collection, Iterable iterable) {
        p026bb.n.g(collection, "<this>");
        p026bb.n.g(iterable, "elements");
        if (iterable instanceof Collection) {
            return collection.addAll((Collection) iterable);
        }
        Iterator it = iterable.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            if (collection.add(it.next())) {
                z10 = true;
            }
        }
        return z10;
    }

    public static boolean C(Collection collection, p294uc.i iVar) {
        p026bb.n.g(collection, "<this>");
        p026bb.n.g(iVar, "elements");
        Iterator it = iVar.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            if (collection.add(it.next())) {
                z10 = true;
            }
        }
        return z10;
    }

    public static boolean D(Collection collection, Object[] objArr) {
        p026bb.n.g(collection, "<this>");
        p026bb.n.g(objArr, "elements");
        return collection.addAll(AbstractC1196q.e(objArr));
    }

    public static final Collection E(Iterable iterable) {
        p026bb.n.g(iterable, "<this>");
        return iterable instanceof Collection ? (Collection) iterable : F.U0(iterable);
    }

    private static final boolean F(Iterable iterable, Function1 function1, boolean z10) {
        Iterator it = iterable.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            if (((Boolean) function1.c(it.next())).booleanValue() == z10) {
                it.remove();
                z11 = true;
            }
        }
        return z11;
    }

    private static final boolean G(List list, Function1 function1, boolean z10) {
        int i10;
        if (!(list instanceof RandomAccess)) {
            p026bb.n.e(list, "null cannot be cast to non-null type kotlin.collections.MutableIterable<T of kotlin.collections.CollectionsKt__MutableCollectionsKt.filterInPlace>");
            return F(p026bb.J.b(list), function1, z10);
        }
        int iN = AbstractC1201w.n(list);
        if (iN >= 0) {
            int i11 = 0;
            i10 = 0;
            while (true) {
                Object obj = list.get(i11);
                if (((Boolean) function1.c(obj)).booleanValue() != z10) {
                    if (i10 != i11) {
                        list.set(i10, obj);
                    }
                    i10++;
                }
                if (i11 == iN) {
                    break;
                }
                i11++;
            }
        } else {
            i10 = 0;
        }
        if (i10 >= list.size()) {
            return false;
        }
        int iN2 = AbstractC1201w.n(list);
        if (i10 > iN2) {
            return true;
        }
        while (true) {
            list.remove(iN2);
            if (iN2 == i10) {
                return true;
            }
            iN2--;
        }
    }

    public static boolean H(Iterable iterable, Function1 function1) {
        p026bb.n.g(iterable, "<this>");
        p026bb.n.g(function1, "predicate");
        return F(iterable, function1, true);
    }

    public static boolean I(List list, Function1 function1) {
        p026bb.n.g(list, "<this>");
        p026bb.n.g(function1, "predicate");
        return G(list, function1, true);
    }

    public static Object J(List list) {
        p026bb.n.g(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(0);
    }

    public static Object K(List list) {
        p026bb.n.g(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(AbstractC1201w.n(list));
    }

    public static Object L(List list) {
        p026bb.n.g(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(AbstractC1201w.n(list));
    }

    public static boolean M(Iterable iterable, Function1 function1) {
        p026bb.n.g(iterable, "<this>");
        p026bb.n.g(function1, "predicate");
        return F(iterable, function1, false);
    }

    public static final boolean N(Collection collection, Iterable iterable) {
        p026bb.n.g(collection, "<this>");
        p026bb.n.g(iterable, "elements");
        return collection.retainAll(E(iterable));
    }
}
