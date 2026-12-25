package L;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class h extends a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final f f8433q;

    public h(f fVar) {
        this.f8433q = fVar;
    }

    @Override // Na.AbstractC1189j
    public int a() {
        return this.f8433q.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f8433q.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new i(this.f8433q);
    }

    @Override // L.a
    public boolean n(Map.Entry entry) {
        Object obj = this.f8433q.get(entry.getKey());
        if (obj != null) {
            return p026bb.n.c(obj, entry.getValue());
        }
        return entry.getValue() == null && this.f8433q.containsKey(entry.getKey());
    }

    @Override // L.a
    public boolean p(Map.Entry entry) {
        return this.f8433q.remove(entry.getKey(), entry.getValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public boolean add(Map.Entry entry) {
        throw new UnsupportedOperationException();
    }
}
