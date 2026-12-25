package p023b8;

import p009a8.l;

/* JADX INFO: loaded from: classes2.dex */
final class V extends AbstractC1939w {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final transient Object f27177s;

    V(Object obj) {
        this.f27177s = l.j(obj);
    }

    @Override // p023b8.AbstractC1939w, p023b8.AbstractC1935s
    public AbstractC1937u a() {
        return AbstractC1937u.G(this.f27177s);
    }

    @Override // p023b8.AbstractC1935s
    int b(Object[] objArr, int i10) {
        objArr[i10] = this.f27177s;
        return i10 + 1;
    }

    @Override // p023b8.AbstractC1935s, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f27177s.equals(obj);
    }

    @Override // p023b8.AbstractC1939w, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f27177s.hashCode();
    }

    @Override // p023b8.AbstractC1935s
    boolean o() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: p */
    public Y iterator() {
        return AbstractC1941y.q(this.f27177s);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return '[' + this.f27177s.toString() + ']';
    }
}
