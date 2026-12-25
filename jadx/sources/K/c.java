package K;

import Na.AbstractC1183d;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends AbstractC1183d implements J.e {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(Collection collection, Object obj) {
        return collection.contains(obj);
    }

    @Override // java.util.Collection, java.util.List, J.e
    public J.e addAll(Collection collection) {
        J.e.a aVarBuilder = builder();
        aVarBuilder.addAll(collection);
        return aVarBuilder.build();
    }

    @Override // Na.AbstractC1181b, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // Na.AbstractC1181b, java.util.Collection, java.util.List
    public boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // Na.AbstractC1183d, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator();
    }

    @Override // Na.AbstractC1183d, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.Collection, java.util.List, J.e
    public J.e remove(Object obj) {
        int iIndexOf = indexOf(obj);
        return iIndexOf != -1 ? l(iIndexOf) : this;
    }

    @Override // java.util.Collection, java.util.List, J.e
    public J.e removeAll(final Collection collection) {
        return D(new Function1() { // from class: K.b
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return Boolean.valueOf(c.p(collection, obj));
            }
        });
    }

    @Override // Na.AbstractC1183d, java.util.List, J.c
    public J.c subList(int i10, int i11) {
        return super.subList(i10, i11);
    }
}
