package p023b8;

import java.io.Serializable;
import java.util.Comparator;
import p009a8.l;

/* JADX INFO: renamed from: b8.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1929l extends K implements Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final Comparator f27256q;

    C1929l(Comparator comparator) {
        this.f27256q = (Comparator) l.j(comparator);
    }

    @Override // p023b8.K, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return this.f27256q.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1929l) {
            return this.f27256q.equals(((C1929l) obj).f27256q);
        }
        return false;
    }

    public int hashCode() {
        return this.f27256q.hashCode();
    }

    public String toString() {
        return this.f27256q.toString();
    }
}
