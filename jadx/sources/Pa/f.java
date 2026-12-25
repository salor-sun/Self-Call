package Pa;

import java.util.Comparator;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
final class f implements Comparator {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final f f12896q = new f();

    private f() {
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable comparable, Comparable comparable2) {
        n.g(comparable, "a");
        n.g(comparable2, "b");
        return comparable.compareTo(comparable2);
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        return g.f12897q;
    }
}
