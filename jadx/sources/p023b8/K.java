package p023b8;

import java.util.Comparator;
import p009a8.e;
import p009a8.l;

/* JADX INFO: loaded from: classes2.dex */
public abstract class K implements Comparator {
    protected K() {
    }

    public static K b(Comparator comparator) {
        return comparator instanceof K ? (K) comparator : new C1929l(comparator);
    }

    public static K c() {
        return H.f27140q;
    }

    public K a(Comparator comparator) {
        return new C1931n(this, (Comparator) l.j(comparator));
    }

    @Override // java.util.Comparator
    public abstract int compare(Object obj, Object obj2);

    public K d(e eVar) {
        return new C1924g(eVar, this);
    }

    public K e() {
        return new S(this);
    }
}
