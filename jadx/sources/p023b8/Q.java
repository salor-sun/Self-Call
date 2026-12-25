package p023b8;

import java.io.Serializable;
import p009a8.l;

/* JADX INFO: loaded from: classes2.dex */
final class Q extends K implements Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final Q f27171q = new Q();

    private Q() {
    }

    @Override // p023b8.K
    public K e() {
        return K.c();
    }

    @Override // p023b8.K, java.util.Comparator
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable comparable, Comparable comparable2) {
        l.j(comparable);
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    public String toString() {
        return "Ordering.natural().reverse()";
    }
}
