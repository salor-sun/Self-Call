package Oa;

import Na.AbstractC1189j;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends AbstractC1189j implements Set, Serializable, p040cb.f {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final a f12400r = new a(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final h f12401s = new h(d.f12375D.e());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final d f12402q;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public h(d dVar) {
        n.g(dVar, "backing");
        this.f12402q = dVar;
    }

    @Override // Na.AbstractC1189j
    public int a() {
        return this.f12402q.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        return this.f12402q.o(obj) >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(Collection collection) {
        n.g(collection, "elements");
        this.f12402q.r();
        return super.addAll(collection);
    }

    public final Set b() {
        this.f12402q.q();
        return size() > 0 ? this : f12401s;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f12402q.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f12402q.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f12402q.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return this.f12402q.K();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        return this.f12402q.T(obj);
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        n.g(collection, "elements");
        this.f12402q.r();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        n.g(collection, "elements");
        this.f12402q.r();
        return super.retainAll(collection);
    }

    public h() {
        this(new d());
    }
}
