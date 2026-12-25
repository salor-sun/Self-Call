package K;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class m extends a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f8065s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Object[] f8066t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f8067u;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public m(Object[] objArr, int i10, int i11, int i12) {
        super(i10, i11);
        this.f8065s = i12;
        Object[] objArr2 = new Object[i12];
        this.f8066t = objArr2;
        ?? r10 = i10 == i11 ? 1 : 0;
        this.f8067u = r10;
        objArr2[0] = objArr;
        p(i10 - r10, 1);
    }

    private final Object o() {
        int iD = d() & 31;
        Object obj = this.f8066t[this.f8065s - 1];
        p026bb.n.e(obj, "null cannot be cast to non-null type kotlin.Array<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator>");
        return ((Object[]) obj)[iD];
    }

    private final void p(int i10, int i11) {
        int i12 = (this.f8065s - i11) * 5;
        while (i11 < this.f8065s) {
            Object[] objArr = this.f8066t;
            Object obj = objArr[i11 - 1];
            p026bb.n.e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr[i11] = ((Object[]) obj)[n.a(i10, i12)];
            i12 -= 5;
            i11++;
        }
    }

    private final void q(int i10) {
        int i11 = 0;
        while (n.a(d(), i11) == i10) {
            i11 += 5;
        }
        if (i11 > 0) {
            p(d(), ((this.f8065s - 1) - (i11 / 5)) + 1);
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objO = o();
        m(d() + 1);
        if (d() == i()) {
            this.f8067u = true;
            return objO;
        }
        q(0);
        return objO;
    }

    @Override // java.util.ListIterator
    public Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        m(d() - 1);
        if (this.f8067u) {
            this.f8067u = false;
            return o();
        }
        q(31);
        return o();
    }

    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    public final void r(Object[] objArr, int i10, int i11, int i12) {
        m(i10);
        n(i11);
        this.f8065s = i12;
        if (this.f8066t.length < i12) {
            this.f8066t = new Object[i12];
        }
        this.f8066t[0] = objArr;
        ?? r10 = i10 == i11 ? 1 : 0;
        this.f8067u = r10;
        p(i10 - r10, 1);
    }
}
