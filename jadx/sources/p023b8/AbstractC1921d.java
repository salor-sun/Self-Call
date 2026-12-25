package p023b8;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: renamed from: b8.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC1921d extends AbstractC1923f implements Serializable {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private transient Map f27188u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private transient int f27189v;

    /* JADX INFO: renamed from: b8.d$b */
    class b extends AbstractC0370d {
        b() {
            super();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p023b8.AbstractC1921d.AbstractC0370d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry a(Object obj, Object obj2) {
            return C.d(obj, obj2);
        }
    }

    /* JADX INFO: renamed from: b8.d$c */
    private class c extends C.f {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final transient Map f27192s;

        /* JADX INFO: renamed from: b8.d$c$a */
        class a extends C.c {
            a() {
            }

            @Override // b8.C.c
            Map a() {
                return c.this;
            }

            @Override // b8.C.c, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return AbstractC1926i.c(c.this.f27192s.entrySet(), obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return c.this.new b();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!contains(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Objects.requireNonNull(entry);
                AbstractC1921d.this.w(entry.getKey());
                return true;
            }
        }

        /* JADX INFO: renamed from: b8.d$c$b */
        class b implements Iterator {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final Iterator f27195q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            Collection f27196r;

            b() {
                this.f27195q = c.this.f27192s.entrySet().iterator();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map.Entry next() {
                Map.Entry entry = (Map.Entry) this.f27195q.next();
                this.f27196r = (Collection) entry.getValue();
                return c.this.e(entry);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f27195q.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                p009a8.l.p(this.f27196r != null, "no calls to next() since the last call to remove()");
                this.f27195q.remove();
                AbstractC1921d.p(AbstractC1921d.this, this.f27196r.size());
                this.f27196r.clear();
                this.f27196r = null;
            }
        }

        c(Map map) {
            this.f27192s = map;
        }

        @Override // b8.C.f
        protected Set a() {
            return new a();
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Collection get(Object obj) {
            Collection collection = (Collection) C.h(this.f27192s, obj);
            if (collection == null) {
                return null;
            }
            return AbstractC1921d.this.y(obj, collection);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            if (this.f27192s == AbstractC1921d.this.f27188u) {
                AbstractC1921d.this.clear();
            } else {
                AbstractC1941y.c(new b());
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return C.g(this.f27192s, obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Collection remove(Object obj) {
            Collection collection = (Collection) this.f27192s.remove(obj);
            if (collection == null) {
                return null;
            }
            Collection collectionR = AbstractC1921d.this.r();
            collectionR.addAll(collection);
            AbstractC1921d.p(AbstractC1921d.this, collection.size());
            collection.clear();
            return collectionR;
        }

        Map.Entry e(Map.Entry entry) {
            Object key = entry.getKey();
            return C.d(key, AbstractC1921d.this.y(key, (Collection) entry.getValue()));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean equals(Object obj) {
            return this == obj || this.f27192s.equals(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int hashCode() {
            return this.f27192s.hashCode();
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: keySet */
        public Set h() {
            return AbstractC1921d.this.i();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f27192s.size();
        }

        @Override // java.util.AbstractMap
        public String toString() {
            return this.f27192s.toString();
        }
    }

    /* JADX INFO: renamed from: b8.d$d, reason: collision with other inner class name */
    private abstract class AbstractC0370d implements Iterator {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final Iterator f27198q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        Object f27199r = null;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Collection f27200s = null;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Iterator f27201t = AbstractC1941y.f();

        AbstractC0370d() {
            this.f27198q = AbstractC1921d.this.f27188u.entrySet().iterator();
        }

        abstract Object a(Object obj, Object obj2);

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f27198q.hasNext() || this.f27201t.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!this.f27201t.hasNext()) {
                Map.Entry entry = (Map.Entry) this.f27198q.next();
                this.f27199r = entry.getKey();
                Collection collection = (Collection) entry.getValue();
                this.f27200s = collection;
                this.f27201t = collection.iterator();
            }
            return a(I.a(this.f27199r), this.f27201t.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f27201t.remove();
            Collection collection = this.f27200s;
            Objects.requireNonNull(collection);
            if (collection.isEmpty()) {
                this.f27198q.remove();
            }
            AbstractC1921d.n(AbstractC1921d.this);
        }
    }

    /* JADX INFO: renamed from: b8.d$e */
    private class e extends C.d {

        /* JADX INFO: renamed from: b8.d$e$a */
        class a implements Iterator {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            Map.Entry f27204q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ Iterator f27205r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ e f27206s;

            a(e eVar, Iterator it) {
                this.f27205r = it;
                this.f27206s = eVar;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f27205r.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                Map.Entry entry = (Map.Entry) this.f27205r.next();
                this.f27204q = entry;
                return entry.getKey();
            }

            @Override // java.util.Iterator
            public void remove() {
                p009a8.l.p(this.f27204q != null, "no calls to next() since the last call to remove()");
                Collection collection = (Collection) this.f27204q.getValue();
                this.f27205r.remove();
                AbstractC1921d.p(AbstractC1921d.this, collection.size());
                collection.clear();
                this.f27204q = null;
            }
        }

        e(Map map) {
            super(map);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            AbstractC1941y.c(iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection collection) {
            return a().keySet().containsAll(collection);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return this == obj || a().keySet().equals(obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return a().keySet().hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new a(this, a().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int size;
            Collection collection = (Collection) a().remove(obj);
            if (collection != null) {
                size = collection.size();
                collection.clear();
                AbstractC1921d.p(AbstractC1921d.this, size);
            } else {
                size = 0;
            }
            return size > 0;
        }
    }

    /* JADX INFO: renamed from: b8.d$f */
    private final class f extends i implements NavigableMap {
        f(NavigableMap navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableMap
        public Map.Entry ceilingEntry(Object obj) {
            Map.Entry entryCeilingEntry = i().ceilingEntry(obj);
            if (entryCeilingEntry == null) {
                return null;
            }
            return e(entryCeilingEntry);
        }

        @Override // java.util.NavigableMap
        public Object ceilingKey(Object obj) {
            return i().ceilingKey(obj);
        }

        @Override // java.util.NavigableMap
        public NavigableSet descendingKeySet() {
            return descendingMap().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap descendingMap() {
            return AbstractC1921d.this.new f(i().descendingMap());
        }

        @Override // java.util.NavigableMap
        public Map.Entry firstEntry() {
            Map.Entry entryFirstEntry = i().firstEntry();
            if (entryFirstEntry == null) {
                return null;
            }
            return e(entryFirstEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry floorEntry(Object obj) {
            Map.Entry entryFloorEntry = i().floorEntry(obj);
            if (entryFloorEntry == null) {
                return null;
            }
            return e(entryFloorEntry);
        }

        @Override // java.util.NavigableMap
        public Object floorKey(Object obj) {
            return i().floorKey(obj);
        }

        @Override // java.util.NavigableMap
        public Map.Entry higherEntry(Object obj) {
            Map.Entry entryHigherEntry = i().higherEntry(obj);
            if (entryHigherEntry == null) {
                return null;
            }
            return e(entryHigherEntry);
        }

        @Override // java.util.NavigableMap
        public Object higherKey(Object obj) {
            return i().higherKey(obj);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p023b8.AbstractC1921d.i
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public NavigableSet g() {
            return AbstractC1921d.this.new g(i());
        }

        @Override // p023b8.AbstractC1921d.i, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public NavigableMap headMap(Object obj) {
            return headMap(obj, false);
        }

        @Override // java.util.NavigableMap
        public Map.Entry lastEntry() {
            Map.Entry entryLastEntry = i().lastEntry();
            if (entryLastEntry == null) {
                return null;
            }
            return e(entryLastEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry lowerEntry(Object obj) {
            Map.Entry entryLowerEntry = i().lowerEntry(obj);
            if (entryLowerEntry == null) {
                return null;
            }
            return e(entryLowerEntry);
        }

        @Override // java.util.NavigableMap
        public Object lowerKey(Object obj) {
            return i().lowerKey(obj);
        }

        Map.Entry m(Iterator it) {
            if (!it.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) it.next();
            Collection collectionR = AbstractC1921d.this.r();
            collectionR.addAll((Collection) entry.getValue());
            it.remove();
            return C.d(entry.getKey(), AbstractC1921d.this.x(collectionR));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p023b8.AbstractC1921d.i
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public NavigableMap i() {
            return (NavigableMap) super.i();
        }

        @Override // java.util.NavigableMap
        public NavigableSet navigableKeySet() {
            return h();
        }

        @Override // p023b8.AbstractC1921d.i, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public NavigableMap subMap(Object obj, Object obj2) {
            return subMap(obj, true, obj2, false);
        }

        @Override // p023b8.AbstractC1921d.i, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public NavigableMap tailMap(Object obj) {
            return tailMap(obj, true);
        }

        @Override // java.util.NavigableMap
        public Map.Entry pollFirstEntry() {
            return m(entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public Map.Entry pollLastEntry() {
            return m(descendingMap().entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public NavigableMap headMap(Object obj, boolean z10) {
            return AbstractC1921d.this.new f(i().headMap(obj, z10));
        }

        @Override // p023b8.AbstractC1921d.i, p023b8.AbstractC1921d.c, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: keySet, reason: merged with bridge method [inline-methods] */
        public NavigableSet h() {
            return (NavigableSet) super.h();
        }

        @Override // java.util.NavigableMap
        public NavigableMap subMap(Object obj, boolean z10, Object obj2, boolean z11) {
            return AbstractC1921d.this.new f(i().subMap(obj, z10, obj2, z11));
        }

        @Override // java.util.NavigableMap
        public NavigableMap tailMap(Object obj, boolean z10) {
            return AbstractC1921d.this.new f(i().tailMap(obj, z10));
        }
    }

    /* JADX INFO: renamed from: b8.d$g */
    private final class g extends j implements NavigableSet {
        g(NavigableMap navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableSet
        public Object ceiling(Object obj) {
            return b().ceilingKey(obj);
        }

        @Override // java.util.NavigableSet
        public Iterator descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet descendingSet() {
            return AbstractC1921d.this.new g(b().descendingMap());
        }

        @Override // p023b8.AbstractC1921d.j, java.util.SortedSet, java.util.NavigableSet
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public NavigableSet headSet(Object obj) {
            return headSet(obj, false);
        }

        @Override // java.util.NavigableSet
        public Object floor(Object obj) {
            return b().floorKey(obj);
        }

        @Override // java.util.NavigableSet
        public Object higher(Object obj) {
            return b().higherKey(obj);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p023b8.AbstractC1921d.j
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public NavigableMap b() {
            return (NavigableMap) super.b();
        }

        @Override // java.util.NavigableSet
        public Object lower(Object obj) {
            return b().lowerKey(obj);
        }

        @Override // p023b8.AbstractC1921d.j, java.util.SortedSet, java.util.NavigableSet
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public NavigableSet subSet(Object obj, Object obj2) {
            return subSet(obj, true, obj2, false);
        }

        @Override // p023b8.AbstractC1921d.j, java.util.SortedSet, java.util.NavigableSet
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public NavigableSet tailSet(Object obj) {
            return tailSet(obj, true);
        }

        @Override // java.util.NavigableSet
        public Object pollFirst() {
            return AbstractC1941y.n(iterator());
        }

        @Override // java.util.NavigableSet
        public Object pollLast() {
            return AbstractC1941y.n(descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet headSet(Object obj, boolean z10) {
            return AbstractC1921d.this.new g(b().headMap(obj, z10));
        }

        @Override // java.util.NavigableSet
        public NavigableSet subSet(Object obj, boolean z10, Object obj2, boolean z11) {
            return AbstractC1921d.this.new g(b().subMap(obj, z10, obj2, z11));
        }

        @Override // java.util.NavigableSet
        public NavigableSet tailSet(Object obj, boolean z10) {
            return AbstractC1921d.this.new g(b().tailMap(obj, z10));
        }
    }

    /* JADX INFO: renamed from: b8.d$h */
    private class h extends l implements RandomAccess {
        h(Object obj, List list, k kVar) {
            super(obj, list, kVar);
        }
    }

    /* JADX INFO: renamed from: b8.d$i */
    private class i extends c implements SortedMap {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        SortedSet f27210u;

        i(SortedMap sortedMap) {
            super(sortedMap);
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            return i().comparator();
        }

        @Override // java.util.SortedMap
        public Object firstKey() {
            return i().firstKey();
        }

        SortedSet g() {
            return AbstractC1921d.this.new j(i());
        }

        @Override // p023b8.AbstractC1921d.c, java.util.AbstractMap, java.util.Map
        public SortedSet h() {
            SortedSet sortedSet = this.f27210u;
            if (sortedSet != null) {
                return sortedSet;
            }
            SortedSet sortedSetG = g();
            this.f27210u = sortedSetG;
            return sortedSetG;
        }

        public SortedMap headMap(Object obj) {
            return AbstractC1921d.this.new i(i().headMap(obj));
        }

        SortedMap i() {
            return (SortedMap) this.f27192s;
        }

        @Override // java.util.SortedMap
        public Object lastKey() {
            return i().lastKey();
        }

        public SortedMap subMap(Object obj, Object obj2) {
            return AbstractC1921d.this.new i(i().subMap(obj, obj2));
        }

        public SortedMap tailMap(Object obj) {
            return AbstractC1921d.this.new i(i().tailMap(obj));
        }
    }

    /* JADX INFO: renamed from: b8.d$j */
    private class j extends e implements SortedSet {
        j(SortedMap sortedMap) {
            super(sortedMap);
        }

        SortedMap b() {
            return (SortedMap) super.a();
        }

        @Override // java.util.SortedSet
        public Comparator comparator() {
            return b().comparator();
        }

        @Override // java.util.SortedSet
        public Object first() {
            return b().firstKey();
        }

        public SortedSet headSet(Object obj) {
            return AbstractC1921d.this.new j(b().headMap(obj));
        }

        @Override // java.util.SortedSet
        public Object last() {
            return b().lastKey();
        }

        public SortedSet subSet(Object obj, Object obj2) {
            return AbstractC1921d.this.new j(b().subMap(obj, obj2));
        }

        public SortedSet tailSet(Object obj) {
            return AbstractC1921d.this.new j(b().tailMap(obj));
        }
    }

    protected AbstractC1921d(Map map) {
        p009a8.l.d(map.isEmpty());
        this.f27188u = map;
    }

    static /* synthetic */ int m(AbstractC1921d abstractC1921d) {
        int i10 = abstractC1921d.f27189v;
        abstractC1921d.f27189v = i10 + 1;
        return i10;
    }

    static /* synthetic */ int n(AbstractC1921d abstractC1921d) {
        int i10 = abstractC1921d.f27189v;
        abstractC1921d.f27189v = i10 - 1;
        return i10;
    }

    static /* synthetic */ int o(AbstractC1921d abstractC1921d, int i10) {
        int i11 = abstractC1921d.f27189v + i10;
        abstractC1921d.f27189v = i11;
        return i11;
    }

    static /* synthetic */ int p(AbstractC1921d abstractC1921d, int i10) {
        int i11 = abstractC1921d.f27189v - i10;
        abstractC1921d.f27189v = i11;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Iterator v(Collection collection) {
        return collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(Object obj) {
        Collection collection = (Collection) C.i(this.f27188u, obj);
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            this.f27189v -= size;
        }
    }

    @Override // p023b8.AbstractC1923f, p023b8.D
    public Collection a() {
        return super.a();
    }

    @Override // p023b8.D
    public void clear() {
        Iterator it = this.f27188u.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        this.f27188u.clear();
        this.f27189v = 0;
    }

    @Override // p023b8.AbstractC1923f
    Collection e() {
        return new AbstractC1923f.a();
    }

    @Override // p023b8.AbstractC1923f
    Collection g() {
        return new AbstractC1923f.b();
    }

    @Override // p023b8.D
    public Collection get(Object obj) {
        Collection collectionS = (Collection) this.f27188u.get(obj);
        if (collectionS == null) {
            collectionS = s(obj);
        }
        return y(obj, collectionS);
    }

    @Override // p023b8.AbstractC1923f
    Iterator h() {
        return new b();
    }

    @Override // p023b8.AbstractC1923f
    Iterator j() {
        return new a();
    }

    @Override // p023b8.D
    public boolean put(Object obj, Object obj2) {
        Collection collection = (Collection) this.f27188u.get(obj);
        if (collection != null) {
            if (!collection.add(obj2)) {
                return false;
            }
            this.f27189v++;
            return true;
        }
        Collection collectionS = s(obj);
        if (!collectionS.add(obj2)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.f27189v++;
        this.f27188u.put(obj, collectionS);
        return true;
    }

    abstract Collection r();

    Collection s(Object obj) {
        return r();
    }

    @Override // p023b8.D
    public int size() {
        return this.f27189v;
    }

    final Map t() {
        Map map = this.f27188u;
        if (map instanceof NavigableMap) {
            return new f((NavigableMap) this.f27188u);
        }
        return map instanceof SortedMap ? new i((SortedMap) this.f27188u) : new c(this.f27188u);
    }

    final Set u() {
        Map map = this.f27188u;
        if (map instanceof NavigableMap) {
            return new g((NavigableMap) this.f27188u);
        }
        return map instanceof SortedMap ? new j((SortedMap) this.f27188u) : new e(this.f27188u);
    }

    @Override // p023b8.AbstractC1923f, p023b8.D
    public Collection values() {
        return super.values();
    }

    abstract Collection x(Collection collection);

    abstract Collection y(Object obj, Collection collection);

    final List z(Object obj, List list, k kVar) {
        return list instanceof RandomAccess ? new h(obj, list, kVar) : new l(obj, list, kVar);
    }

    /* JADX INFO: renamed from: b8.d$k */
    class k extends AbstractCollection {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final Object f27213q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        Collection f27214r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final k f27215s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final Collection f27216t;

        k(Object obj, Collection collection, k kVar) {
            this.f27213q = obj;
            this.f27214r = collection;
            this.f27215s = kVar;
            this.f27216t = kVar == null ? null : kVar.f();
        }

        void a() {
            k kVar = this.f27215s;
            if (kVar != null) {
                kVar.a();
            } else {
                AbstractC1921d.this.f27188u.put(this.f27213q, this.f27214r);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(Object obj) {
            n();
            boolean zIsEmpty = this.f27214r.isEmpty();
            boolean zAdd = this.f27214r.add(obj);
            if (zAdd) {
                AbstractC1921d.m(AbstractC1921d.this);
                if (zIsEmpty) {
                    a();
                }
            }
            return zAdd;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = this.f27214r.addAll(collection);
            if (zAddAll) {
                AbstractC1921d.o(AbstractC1921d.this, this.f27214r.size() - size);
                if (size == 0) {
                    a();
                }
            }
            return zAddAll;
        }

        k b() {
            return this.f27215s;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            int size = size();
            if (size == 0) {
                return;
            }
            this.f27214r.clear();
            AbstractC1921d.p(AbstractC1921d.this, size);
            o();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            n();
            return this.f27214r.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection collection) {
            n();
            return this.f27214r.containsAll(collection);
        }

        @Override // java.util.Collection
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            n();
            return this.f27214r.equals(obj);
        }

        Collection f() {
            return this.f27214r;
        }

        @Override // java.util.Collection
        public int hashCode() {
            n();
            return this.f27214r.hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            n();
            return new a();
        }

        Object j() {
            return this.f27213q;
        }

        void n() {
            Collection collection;
            k kVar = this.f27215s;
            if (kVar != null) {
                kVar.n();
                if (this.f27215s.f() != this.f27216t) {
                    throw new ConcurrentModificationException();
                }
            } else {
                if (!this.f27214r.isEmpty() || (collection = (Collection) AbstractC1921d.this.f27188u.get(this.f27213q)) == null) {
                    return;
                }
                this.f27214r = collection;
            }
        }

        void o() {
            k kVar = this.f27215s;
            if (kVar != null) {
                kVar.o();
            } else if (this.f27214r.isEmpty()) {
                AbstractC1921d.this.f27188u.remove(this.f27213q);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            n();
            boolean zRemove = this.f27214r.remove(obj);
            if (zRemove) {
                AbstractC1921d.n(AbstractC1921d.this);
                o();
            }
            return zRemove;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zRemoveAll = this.f27214r.removeAll(collection);
            if (zRemoveAll) {
                AbstractC1921d.o(AbstractC1921d.this, this.f27214r.size() - size);
                o();
            }
            return zRemoveAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection collection) {
            p009a8.l.j(collection);
            int size = size();
            boolean zRetainAll = this.f27214r.retainAll(collection);
            if (zRetainAll) {
                AbstractC1921d.o(AbstractC1921d.this, this.f27214r.size() - size);
                o();
            }
            return zRetainAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            n();
            return this.f27214r.size();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            n();
            return this.f27214r.toString();
        }

        /* JADX INFO: renamed from: b8.d$k$a */
        class a implements Iterator {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final Iterator f27218q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final Collection f27219r;

            a() {
                Collection collection = k.this.f27214r;
                this.f27219r = collection;
                this.f27218q = AbstractC1921d.v(collection);
            }

            Iterator a() {
                b();
                return this.f27218q;
            }

            void b() {
                k.this.n();
                if (k.this.f27214r != this.f27219r) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                b();
                return this.f27218q.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                b();
                return this.f27218q.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f27218q.remove();
                AbstractC1921d.n(AbstractC1921d.this);
                k.this.o();
            }

            a(Iterator it) {
                this.f27219r = k.this.f27214r;
                this.f27218q = it;
            }
        }
    }

    /* JADX INFO: renamed from: b8.d$l */
    class l extends k implements List {

        /* JADX INFO: renamed from: b8.d$l$a */
        private class a extends k.a implements ListIterator {
            a() {
                super();
            }

            private ListIterator d() {
                return (ListIterator) a();
            }

            @Override // java.util.ListIterator
            public void add(Object obj) {
                boolean zIsEmpty = l.this.isEmpty();
                d().add(obj);
                AbstractC1921d.m(AbstractC1921d.this);
                if (zIsEmpty) {
                    l.this.a();
                }
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return d().hasPrevious();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return d().nextIndex();
            }

            @Override // java.util.ListIterator
            public Object previous() {
                return d().previous();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return d().previousIndex();
            }

            @Override // java.util.ListIterator
            public void set(Object obj) {
                d().set(obj);
            }

            public a(int i10) {
                super(l.this.p().listIterator(i10));
            }
        }

        l(Object obj, List list, k kVar) {
            super(obj, list, kVar);
        }

        @Override // java.util.List
        public void add(int i10, Object obj) {
            n();
            boolean zIsEmpty = f().isEmpty();
            p().add(i10, obj);
            AbstractC1921d.m(AbstractC1921d.this);
            if (zIsEmpty) {
                a();
            }
        }

        @Override // java.util.List
        public boolean addAll(int i10, Collection collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = p().addAll(i10, collection);
            if (zAddAll) {
                AbstractC1921d.o(AbstractC1921d.this, f().size() - size);
                if (size == 0) {
                    a();
                }
            }
            return zAddAll;
        }

        @Override // java.util.List
        public Object get(int i10) {
            n();
            return p().get(i10);
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            n();
            return p().indexOf(obj);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            n();
            return p().lastIndexOf(obj);
        }

        @Override // java.util.List
        public ListIterator listIterator() {
            n();
            return new a();
        }

        List p() {
            return (List) f();
        }

        @Override // java.util.List
        public Object remove(int i10) {
            n();
            Object objRemove = p().remove(i10);
            AbstractC1921d.n(AbstractC1921d.this);
            o();
            return objRemove;
        }

        @Override // java.util.List
        public Object set(int i10, Object obj) {
            n();
            return p().set(i10, obj);
        }

        @Override // java.util.List
        public List subList(int i10, int i11) {
            n();
            return AbstractC1921d.this.z(j(), p().subList(i10, i11), b() == null ? this : b());
        }

        @Override // java.util.List
        public ListIterator listIterator(int i10) {
            n();
            return new a(i10);
        }
    }

    /* JADX INFO: renamed from: b8.d$a */
    class a extends AbstractC0370d {
        a() {
            super();
        }

        @Override // p023b8.AbstractC1921d.AbstractC0370d
        Object a(Object obj, Object obj2) {
            return obj2;
        }
    }
}
