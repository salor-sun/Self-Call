package p266sc;

import Na.AbstractC1189j;
import Na.AbstractC1193n;
import Na.X;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.AbstractC1945c;
import p026bb.J;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends AbstractC1189j {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final b f43166s = new b(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Object f43167q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f43168r;

    private static final class a implements Iterator, p040cb.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Iterator f43169q;

        public a(Object[] objArr) {
            n.g(objArr, "array");
            this.f43169q = AbstractC1945c.a(objArr);
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f43169q.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return this.f43169q.next();
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final k a() {
            return new k(null);
        }

        public final k b(Collection collection) {
            n.g(collection, "set");
            k kVar = new k(null);
            kVar.addAll(collection);
            return kVar;
        }

        private b() {
        }
    }

    private static final class c implements Iterator, p040cb.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Object f43170q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f43171r = true;

        public c(Object obj) {
            this.f43170q = obj;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f43171r;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!this.f43171r) {
                throw new NoSuchElementException();
            }
            this.f43171r = false;
            return this.f43170q;
        }
    }

    public /* synthetic */ k(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final k b() {
        return f43166s.a();
    }

    @Override // Na.AbstractC1189j
    public int a() {
        return this.f43168r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        Object obj2;
        if (size() == 0) {
            this.f43167q = obj;
        } else if (size() == 1) {
            if (n.c(this.f43167q, obj)) {
                return false;
            }
            this.f43167q = new Object[]{this.f43167q, obj};
        } else if (size() < 5) {
            Object obj3 = this.f43167q;
            n.e(obj3, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            Object[] objArr = (Object[]) obj3;
            if (AbstractC1193n.M(objArr, obj)) {
                return false;
            }
            if (size() == 4) {
                LinkedHashSet linkedHashSetE = X.e(Arrays.copyOf(objArr, objArr.length));
                linkedHashSetE.add(obj);
                obj2 = linkedHashSetE;
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(objArr, size() + 1);
                n.f(objArrCopyOf, "copyOf(...)");
                objArrCopyOf[objArrCopyOf.length - 1] = obj;
                obj2 = objArrCopyOf;
            }
            this.f43167q = obj2;
        } else {
            Object obj4 = this.f43167q;
            n.e(obj4, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
            if (!J.d(obj4).add(obj)) {
                return false;
            }
        }
        n(size() + 1);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f43167q = null;
        n(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (size() == 0) {
            return false;
        }
        if (size() == 1) {
            return n.c(this.f43167q, obj);
        }
        if (size() < 5) {
            Object obj2 = this.f43167q;
            n.e(obj2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return AbstractC1193n.M((Object[]) obj2, obj);
        }
        Object obj3 = this.f43167q;
        n.e(obj3, "null cannot be cast to non-null type kotlin.collections.Set<T of org.jetbrains.kotlin.utils.SmartSet>");
        return ((Set) obj3).contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        if (size() == 0) {
            return Collections.EMPTY_SET.iterator();
        }
        if (size() == 1) {
            return new c(this.f43167q);
        }
        if (size() < 5) {
            Object obj = this.f43167q;
            n.e(obj, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return new a((Object[]) obj);
        }
        Object obj2 = this.f43167q;
        n.e(obj2, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
        return J.d(obj2).iterator();
    }

    public void n(int i10) {
        this.f43168r = i10;
    }

    private k() {
    }
}
