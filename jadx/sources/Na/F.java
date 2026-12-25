package Na;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
public abstract class F extends D {

    public static final class a implements p294uc.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterable f11644a;

        public a(Iterable iterable) {
            this.f11644a = iterable;
        }

        @Override // p294uc.i
        public Iterator iterator() {
            return this.f11644a.iterator();
        }
    }

    public static Comparable A0(Iterable iterable) {
        p026bb.n.g(iterable, "<this>");
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) > 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static Float B0(Iterable iterable) {
        p026bb.n.g(iterable, "<this>");
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = ((Number) it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, ((Number) it.next()).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    public static List C0(Iterable iterable, Object obj) {
        p026bb.n.g(iterable, "<this>");
        ArrayList arrayList = new ArrayList(AbstractC1202x.w(iterable, 10));
        boolean z10 = false;
        for (Object obj2 : iterable) {
            boolean z11 = true;
            if (!z10 && p026bb.n.c(obj2, obj)) {
                z10 = true;
                z11 = false;
            }
            if (z11) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    public static List D0(Iterable iterable, Iterable iterable2) {
        p026bb.n.g(iterable, "<this>");
        p026bb.n.g(iterable2, "elements");
        if (iterable instanceof Collection) {
            return F0((Collection) iterable, iterable2);
        }
        ArrayList arrayList = new ArrayList();
        B.B(arrayList, iterable);
        B.B(arrayList, iterable2);
        return arrayList;
    }

    public static List E0(Iterable iterable, Object obj) {
        p026bb.n.g(iterable, "<this>");
        if (iterable instanceof Collection) {
            return G0((Collection) iterable, obj);
        }
        ArrayList arrayList = new ArrayList();
        B.B(arrayList, iterable);
        arrayList.add(obj);
        return arrayList;
    }

    public static List F0(Collection collection, Iterable iterable) {
        p026bb.n.g(collection, "<this>");
        p026bb.n.g(iterable, "elements");
        if (!(iterable instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            B.B(arrayList, iterable);
            return arrayList;
        }
        Collection collection2 = (Collection) iterable;
        ArrayList arrayList2 = new ArrayList(collection.size() + collection2.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    public static List G0(Collection collection, Object obj) {
        p026bb.n.g(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    public static Object H0(Iterable iterable) {
        p026bb.n.g(iterable, "<this>");
        if (iterable instanceof List) {
            return I0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        Object next = it.next();
        if (it.hasNext()) {
            throw new IllegalArgumentException("Collection has more than one element.");
        }
        return next;
    }

    public static Object I0(List list) {
        p026bb.n.g(list, "<this>");
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        }
        if (size == 1) {
            return list.get(0);
        }
        throw new IllegalArgumentException("List has more than one element.");
    }

    public static Object J0(Iterable iterable) {
        p026bb.n.g(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.size() == 1) {
                return list.get(0);
            }
            return null;
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            return null;
        }
        return next;
    }

    public static Object K0(List list) {
        p026bb.n.g(list, "<this>");
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    public static List L0(List list, p111hb.f fVar) {
        p026bb.n.g(list, "<this>");
        p026bb.n.g(fVar, "indices");
        return fVar.isEmpty() ? AbstractC1201w.l() : U0(list.subList(fVar.x().intValue(), fVar.s().intValue() + 1));
    }

    public static List M0(Iterable iterable) {
        p026bb.n.g(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            List listV0 = V0(iterable);
            A.z(listV0);
            return listV0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return U0(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        AbstractC1196q.E((Comparable[]) array);
        return AbstractC1196q.e(array);
    }

    public static List N0(Iterable iterable, Comparator comparator) {
        p026bb.n.g(iterable, "<this>");
        p026bb.n.g(comparator, "comparator");
        if (!(iterable instanceof Collection)) {
            List listV0 = V0(iterable);
            A.A(listV0, comparator);
            return listV0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return U0(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        AbstractC1196q.F(array, comparator);
        return AbstractC1196q.e(array);
    }

    public static List O0(Iterable iterable, int i10) {
        p026bb.n.g(iterable, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
        }
        if (i10 == 0) {
            return AbstractC1201w.l();
        }
        if (iterable instanceof Collection) {
            if (i10 >= ((Collection) iterable).size()) {
                return U0(iterable);
            }
            if (i10 == 1) {
                return AbstractC1200v.e(i0(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i10);
        Iterator it = iterable.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i11++;
            if (i11 == i10) {
                break;
            }
        }
        return AbstractC1201w.s(arrayList);
    }

    public static List P0(List list, int i10) {
        p026bb.n.g(list, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
        }
        if (i10 == 0) {
            return AbstractC1201w.l();
        }
        int size = list.size();
        if (i10 >= size) {
            return U0(list);
        }
        if (i10 == 1) {
            return AbstractC1200v.e(v0(list));
        }
        ArrayList arrayList = new ArrayList(i10);
        if (list instanceof RandomAccess) {
            for (int i11 = size - i10; i11 < size; i11++) {
                arrayList.add(list.get(i11));
            }
        } else {
            ListIterator listIterator = list.listIterator(size - i10);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    public static final Collection Q0(Iterable iterable, Collection collection) {
        p026bb.n.g(iterable, "<this>");
        p026bb.n.g(collection, "destination");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
        return collection;
    }

    public static double[] R0(Collection collection) {
        p026bb.n.g(collection, "<this>");
        double[] dArr = new double[collection.size()];
        Iterator it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            dArr[i10] = ((Number) it.next()).doubleValue();
            i10++;
        }
        return dArr;
    }

    public static float[] S0(Collection collection) {
        p026bb.n.g(collection, "<this>");
        float[] fArr = new float[collection.size()];
        Iterator it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            fArr[i10] = ((Number) it.next()).floatValue();
            i10++;
        }
        return fArr;
    }

    public static int[] T0(Collection collection) {
        p026bb.n.g(collection, "<this>");
        int[] iArr = new int[collection.size()];
        Iterator it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            iArr[i10] = ((Number) it.next()).intValue();
            i10++;
        }
        return iArr;
    }

    public static List U0(Iterable iterable) {
        p026bb.n.g(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return AbstractC1201w.s(V0(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return AbstractC1201w.l();
        }
        if (size != 1) {
            return W0(collection);
        }
        return AbstractC1200v.e(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    public static final List V0(Iterable iterable) {
        p026bb.n.g(iterable, "<this>");
        return iterable instanceof Collection ? W0((Collection) iterable) : (List) Q0(iterable, new ArrayList());
    }

    public static List W0(Collection collection) {
        p026bb.n.g(collection, "<this>");
        return new ArrayList(collection);
    }

    public static Set X0(Iterable iterable) {
        p026bb.n.g(iterable, "<this>");
        return iterable instanceof Collection ? new LinkedHashSet((Collection) iterable) : (Set) Q0(iterable, new LinkedHashSet());
    }

    public static boolean Y(Iterable iterable, Function1 function1) {
        p026bb.n.g(iterable, "<this>");
        p026bb.n.g(function1, "predicate");
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return true;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            if (!((Boolean) function1.c(it.next())).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static Set Y0(Iterable iterable) {
        p026bb.n.g(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return Z.f((Set) Q0(iterable, new LinkedHashSet()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return Z.d();
        }
        if (size != 1) {
            return (Set) Q0(iterable, new LinkedHashSet(Q.e(collection.size())));
        }
        return Y.c(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    public static p294uc.i Z(Iterable iterable) {
        p026bb.n.g(iterable, "<this>");
        return new a(iterable);
    }

    public static Set Z0(Iterable iterable, Iterable iterable2) {
        p026bb.n.g(iterable, "<this>");
        p026bb.n.g(iterable2, "other");
        Set setX0 = X0(iterable);
        B.B(setX0, iterable2);
        return setX0;
    }

    public static double a0(Iterable iterable) {
        p026bb.n.g(iterable, "<this>");
        Iterator it = iterable.iterator();
        double dFloatValue = 0.0d;
        int i10 = 0;
        while (it.hasNext()) {
            dFloatValue += (double) ((Number) it.next()).floatValue();
            i10++;
            if (i10 < 0) {
                AbstractC1201w.u();
            }
        }
        if (i10 == 0) {
            return Double.NaN;
        }
        return dFloatValue / ((double) i10);
    }

    public static Iterable a1(final Iterable iterable) {
        p026bb.n.g(iterable, "<this>");
        return new L(new p012ab.a() { // from class: Na.E
            @Override // p012ab.a
            public final Object invoke() {
                return F.b1(iterable);
            }
        });
    }

    public static boolean b0(Iterable iterable, Object obj) {
        p026bb.n.g(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(obj);
        }
        return n0(iterable, obj) >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterator b1(Iterable iterable) {
        return iterable.iterator();
    }

    public static List c0(Iterable iterable) {
        p026bb.n.g(iterable, "<this>");
        return U0(X0(iterable));
    }

    public static List c1(Iterable iterable, Iterable iterable2) {
        p026bb.n.g(iterable, "<this>");
        p026bb.n.g(iterable2, "other");
        Iterator it = iterable.iterator();
        Iterator it2 = iterable2.iterator();
        ArrayList arrayList = new ArrayList(Math.min(AbstractC1202x.w(iterable, 10), AbstractC1202x.w(iterable2, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(Ma.v.a(it.next(), it2.next()));
        }
        return arrayList;
    }

    public static List d0(Iterable iterable, int i10) {
        ArrayList arrayList;
        p026bb.n.g(iterable, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
        }
        if (i10 == 0) {
            return U0(iterable);
        }
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size() - i10;
            if (size <= 0) {
                return AbstractC1201w.l();
            }
            if (size == 1) {
                return AbstractC1200v.e(u0(iterable));
            }
            arrayList = new ArrayList(size);
            if (iterable instanceof List) {
                if (iterable instanceof RandomAccess) {
                    List list = (List) iterable;
                    int size2 = list.size();
                    while (i10 < size2) {
                        arrayList.add(list.get(i10));
                        i10++;
                    }
                } else {
                    ListIterator listIterator = ((List) iterable).listIterator(i10);
                    while (listIterator.hasNext()) {
                        arrayList.add(listIterator.next());
                    }
                }
                return arrayList;
            }
        } else {
            arrayList = new ArrayList();
        }
        int i11 = 0;
        for (Object obj : iterable) {
            if (i11 >= i10) {
                arrayList.add(obj);
            } else {
                i11++;
            }
        }
        return AbstractC1201w.s(arrayList);
    }

    public static List e0(List list, int i10) {
        p026bb.n.g(list, "<this>");
        if (i10 >= 0) {
            return O0(list, p111hb.g.e(list.size() - i10, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
    }

    public static List f0(Iterable iterable, Function1 function1) {
        p026bb.n.g(iterable, "<this>");
        p026bb.n.g(function1, "predicate");
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (((Boolean) function1.c(obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static List g0(Iterable iterable) {
        p026bb.n.g(iterable, "<this>");
        return (List) h0(iterable, new ArrayList());
    }

    public static Collection h0(Iterable iterable, Collection collection) {
        p026bb.n.g(iterable, "<this>");
        p026bb.n.g(collection, "destination");
        for (Object obj : iterable) {
            if (obj != null) {
                collection.add(obj);
            }
        }
        return collection;
    }

    public static Object i0(Iterable iterable) {
        p026bb.n.g(iterable, "<this>");
        if (iterable instanceof List) {
            return j0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static Object j0(List list) {
        p026bb.n.g(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    public static Object k0(Iterable iterable) {
        p026bb.n.g(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(0);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static Object l0(List list) {
        p026bb.n.g(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static Object m0(List list, int i10) {
        p026bb.n.g(list, "<this>");
        if (i10 < 0 || i10 >= list.size()) {
            return null;
        }
        return list.get(i10);
    }

    public static final int n0(Iterable iterable, Object obj) {
        p026bb.n.g(iterable, "<this>");
        if (iterable instanceof List) {
            return ((List) iterable).indexOf(obj);
        }
        int i10 = 0;
        for (Object obj2 : iterable) {
            if (i10 < 0) {
                AbstractC1201w.v();
            }
            if (p026bb.n.c(obj, obj2)) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public static int o0(List list, Object obj) {
        p026bb.n.g(list, "<this>");
        return list.indexOf(obj);
    }

    public static Set p0(Iterable iterable, Iterable iterable2) {
        p026bb.n.g(iterable, "<this>");
        p026bb.n.g(iterable2, "other");
        Set setX0 = X0(iterable);
        B.N(setX0, iterable2);
        return setX0;
    }

    public static final Appendable q0(Iterable iterable, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function1 function1) throws IOException {
        p026bb.n.g(iterable, "<this>");
        p026bb.n.g(appendable, "buffer");
        p026bb.n.g(charSequence, "separator");
        p026bb.n.g(charSequence2, "prefix");
        p026bb.n.g(charSequence3, "postfix");
        p026bb.n.g(charSequence4, "truncated");
        appendable.append(charSequence2);
        int i11 = 0;
        for (Object obj : iterable) {
            i11++;
            if (i11 > 1) {
                appendable.append(charSequence);
            }
            if (i10 >= 0 && i11 > i10) {
                break;
            }
            p308vc.q.a(appendable, obj, function1);
        }
        if (i10 >= 0 && i11 > i10) {
            appendable.append(charSequence4);
        }
        appendable.append(charSequence3);
        return appendable;
    }

    public static final String s0(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function1 function1) {
        p026bb.n.g(iterable, "<this>");
        p026bb.n.g(charSequence, "separator");
        p026bb.n.g(charSequence2, "prefix");
        p026bb.n.g(charSequence3, "postfix");
        p026bb.n.g(charSequence4, "truncated");
        return ((StringBuilder) q0(iterable, new StringBuilder(), charSequence, charSequence2, charSequence3, i10, charSequence4, function1)).toString();
    }

    public static /* synthetic */ String t0(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i11 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i11 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i11 & 32) != 0) {
            function1 = null;
        }
        CharSequence charSequence5 = charSequence4;
        Function1 function2 = function1;
        return s0(iterable, charSequence, charSequence2, charSequence3, i10, charSequence5, function2);
    }

    public static Object u0(Iterable iterable) {
        p026bb.n.g(iterable, "<this>");
        if (iterable instanceof List) {
            return v0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static Object v0(List list) {
        p026bb.n.g(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(AbstractC1201w.n(list));
    }

    public static Object w0(Iterable iterable) {
        p026bb.n.g(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(list.size() - 1);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static Object x0(List list) {
        p026bb.n.g(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    public static List y0(Iterable iterable, Function1 function1) {
        p026bb.n.g(iterable, "<this>");
        p026bb.n.g(function1, "transform");
        ArrayList arrayList = new ArrayList(AbstractC1202x.w(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(function1.c(it.next()));
        }
        return arrayList;
    }

    public static Float z0(Iterable iterable) {
        p026bb.n.g(iterable, "<this>");
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = ((Number) it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, ((Number) it.next()).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }
}
