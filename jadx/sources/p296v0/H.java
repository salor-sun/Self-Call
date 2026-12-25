package p296v0;

import Z.g;
import java.util.Comparator;
import kotlin.Pair;

/* JADX INFO: loaded from: classes.dex */
final class H implements Comparator {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final H f44384q = new H();

    private H() {
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(Pair pair, Pair pair2) {
        int iCompare = Float.compare(((g) pair.c()).h(), ((g) pair2.c()).h());
        return iCompare != 0 ? iCompare : Float.compare(((g) pair.c()).c(), ((g) pair2.c()).c());
    }
}
