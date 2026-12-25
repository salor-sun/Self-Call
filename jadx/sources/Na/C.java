package Na;

import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
public abstract class C extends B {
    public static List R(List list) {
        p026bb.n.g(list, "<this>");
        return new W(list);
    }

    public static List S(List list) {
        p026bb.n.g(list, "<this>");
        return new V(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int T(List list, int i10) {
        if (i10 >= 0 && i10 <= AbstractC1201w.n(list)) {
            return AbstractC1201w.n(list) - i10;
        }
        throw new IndexOutOfBoundsException("Element index " + i10 + " must be in range [" + new p111hb.f(0, AbstractC1201w.n(list)) + "].");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int U(List list, int i10) {
        return AbstractC1201w.n(list) - i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int V(List list, int i10) {
        if (i10 >= 0 && i10 <= list.size()) {
            return list.size() - i10;
        }
        throw new IndexOutOfBoundsException("Position index " + i10 + " must be in range [" + new p111hb.f(0, list.size()) + "].");
    }
}
