package p023b8;

import java.io.Serializable;
import p009a8.l;

/* JADX INFO: loaded from: classes2.dex */
final class S extends K implements Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final K f27172q;

    S(K k10) {
        this.f27172q = (K) l.j(k10);
    }

    @Override // p023b8.K, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return this.f27172q.compare(obj2, obj);
    }

    @Override // p023b8.K
    public K e() {
        return this.f27172q;
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof S) {
            return this.f27172q.equals(((S) obj).f27172q);
        }
        return false;
    }

    public int hashCode() {
        return -this.f27172q.hashCode();
    }

    public String toString() {
        return this.f27172q + ".reverse()";
    }
}
