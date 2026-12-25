package p023b8;

import java.io.Serializable;
import p009a8.l;

/* JADX INFO: loaded from: classes2.dex */
final class H extends K implements Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final H f27140q = new H();

    private H() {
    }

    @Override // p023b8.K
    public K e() {
        return Q.f27171q;
    }

    @Override // p023b8.K, java.util.Comparator
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable comparable, Comparable comparable2) {
        l.j(comparable);
        l.j(comparable2);
        return comparable.compareTo(comparable2);
    }

    public String toString() {
        return "Ordering.natural()";
    }
}
