package Q;

import java.util.Set;
import p026bb.AbstractC1949g;

/* JADX INFO: renamed from: Q.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1244z implements Set, p040cb.f {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final H f13274q;

    public AbstractC1244z(H h10) {
        this.f13274q = h10;
    }

    public final H a() {
        return this.f13274q;
    }

    public int b() {
        return this.f13274q.size();
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        this.f13274q.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return this.f13274q.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ int size() {
        return b();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray() {
        return AbstractC1949g.a(this);
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return AbstractC1949g.b(this, objArr);
    }
}
