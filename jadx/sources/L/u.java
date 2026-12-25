package L;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class u implements Iterator, p040cb.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Object[] f8449q = t.f8440e.a().p();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f8450r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f8451s;

    public final Object a() {
        N.a.a(m());
        return this.f8449q[this.f8451s];
    }

    public final t b() {
        N.a.a(n());
        Object obj = this.f8449q[this.f8451s];
        p026bb.n.e(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>");
        return (t) obj;
    }

    protected final Object[] d() {
        return this.f8449q;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return m();
    }

    protected final int i() {
        return this.f8451s;
    }

    public final boolean m() {
        return this.f8451s < this.f8450r;
    }

    public final boolean n() {
        N.a.a(this.f8451s >= this.f8450r);
        return this.f8451s < this.f8449q.length;
    }

    public final void o() {
        N.a.a(m());
        this.f8451s += 2;
    }

    public final void p() {
        N.a.a(n());
        this.f8451s++;
    }

    public final void q(Object[] objArr, int i10) {
        r(objArr, i10, 0);
    }

    public final void r(Object[] objArr, int i10, int i11) {
        this.f8449q = objArr;
        this.f8450r = i10;
        this.f8451s = i11;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    protected final void s(int i10) {
        this.f8451s = i10;
    }
}
