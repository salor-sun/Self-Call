package Pa;

import java.util.Comparator;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
final class g implements Comparator {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final g f12897q = new g();

    private g() {
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable comparable, Comparable comparable2) {
        n.g(comparable, "a");
        n.g(comparable2, "b");
        return comparable2.compareTo(comparable);
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        return f.f12896q;
    }
}
