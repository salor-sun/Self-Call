package p023b8;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p009a8.i;
import p009a8.l;
import p009a8.m;

/* JADX INFO: renamed from: b8.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1941y {

    /* JADX INFO: renamed from: b8.y$a */
    class a extends AbstractC1919b {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Iterator f27288s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ m f27289t;

        a(Iterator it, m mVar) {
            this.f27288s = it;
            this.f27289t = mVar;
        }

        @Override // p023b8.AbstractC1919b
        protected Object a() {
            while (this.f27288s.hasNext()) {
                Object next = this.f27288s.next();
                if (this.f27289t.apply(next)) {
                    return next;
                }
            }
            return b();
        }
    }

    /* JADX INFO: renamed from: b8.y$b */
    private enum b implements Iterator {
        INSTANCE;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            AbstractC1925h.c(false);
        }
    }

    /* JADX INFO: renamed from: b8.y$c */
    private static final class c extends Y {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Object f27292q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f27293r;

        c(Object obj) {
            this.f27292q = obj;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f27293r;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f27293r) {
                throw new NoSuchElementException();
            }
            this.f27293r = true;
            return this.f27292q;
        }
    }

    public static boolean a(Collection collection, Iterator it) {
        l.j(collection);
        l.j(it);
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= collection.add(it.next());
        }
        return zAdd;
    }

    public static boolean b(Iterator it, m mVar) {
        return m(it, mVar) != -1;
    }

    static void c(Iterator it) {
        l.j(it);
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    public static boolean d(Iterator it, Object obj) {
        if (obj == null) {
            while (it.hasNext()) {
                if (it.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (obj.equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean e(Iterator it, Iterator it2) {
        while (it.hasNext()) {
            if (!it2.hasNext() || !i.a(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    static Iterator f() {
        return b.INSTANCE;
    }

    public static Y g(Iterator it, m mVar) {
        l.j(it);
        l.j(mVar);
        return new a(it, mVar);
    }

    public static Object h(Iterator it, m mVar) {
        l.j(it);
        l.j(mVar);
        while (it.hasNext()) {
            Object next = it.next();
            if (mVar.apply(next)) {
                return next;
            }
        }
        throw new NoSuchElementException();
    }

    public static Object i(Iterator it) {
        Object next;
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    public static Object j(Iterator it, Object obj) {
        return it.hasNext() ? i(it) : obj;
    }

    public static Object k(Iterator it, Object obj) {
        return it.hasNext() ? it.next() : obj;
    }

    public static Object l(Iterator it) {
        Object next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("expected one element but was: <");
        sb2.append(next);
        for (int i10 = 0; i10 < 4 && it.hasNext(); i10++) {
            sb2.append(", ");
            sb2.append(it.next());
        }
        if (it.hasNext()) {
            sb2.append(", ...");
        }
        sb2.append('>');
        throw new IllegalArgumentException(sb2.toString());
    }

    public static int m(Iterator it, m mVar) {
        l.k(mVar, "predicate");
        int i10 = 0;
        while (it.hasNext()) {
            if (mVar.apply(it.next())) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    static Object n(Iterator it) {
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        it.remove();
        return next;
    }

    public static boolean o(Iterator it, Collection collection) {
        l.j(collection);
        boolean z10 = false;
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z10 = true;
            }
        }
        return z10;
    }

    public static boolean p(Iterator it, m mVar) {
        l.j(mVar);
        boolean z10 = false;
        while (it.hasNext()) {
            if (mVar.apply(it.next())) {
                it.remove();
                z10 = true;
            }
        }
        return z10;
    }

    public static Y q(Object obj) {
        return new c(obj);
    }
}
