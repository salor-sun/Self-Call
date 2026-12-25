package Na;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: Na.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1201w extends AbstractC1200v {
    public static ArrayList g(Object... objArr) {
        p026bb.n.g(objArr, "elements");
        return objArr.length == 0 ? new ArrayList() : new ArrayList(h(objArr, true));
    }

    public static final Collection h(Object[] objArr, boolean z10) {
        p026bb.n.g(objArr, "<this>");
        return new C1191l(objArr, z10);
    }

    public static /* synthetic */ Collection i(Object[] objArr, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return h(objArr, z10);
    }

    public static final int j(List list, Comparable comparable, int i10, int i11) {
        p026bb.n.g(list, "<this>");
        t(list.size(), i10, i11);
        int i12 = i11 - 1;
        while (i10 <= i12) {
            int i13 = (i10 + i12) >>> 1;
            int iD = Pa.a.d((Comparable) list.get(i13), comparable);
            if (iD < 0) {
                i10 = i13 + 1;
            } else {
                if (iD <= 0) {
                    return i13;
                }
                i12 = i13 - 1;
            }
        }
        return -(i10 + 1);
    }

    public static /* synthetic */ int k(List list, Comparable comparable, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = list.size();
        }
        return j(list, comparable, i10, i11);
    }

    public static List l() {
        return H.f11646q;
    }

    public static p111hb.f m(Collection collection) {
        p026bb.n.g(collection, "<this>");
        return new p111hb.f(0, collection.size() - 1);
    }

    public static int n(List list) {
        p026bb.n.g(list, "<this>");
        return list.size() - 1;
    }

    public static List o(Object... objArr) {
        p026bb.n.g(objArr, "elements");
        return objArr.length > 0 ? AbstractC1196q.e(objArr) : l();
    }

    public static List p(Object obj) {
        return obj != null ? AbstractC1200v.e(obj) : l();
    }

    public static List q(Object... objArr) {
        p026bb.n.g(objArr, "elements");
        return AbstractC1197s.O(objArr);
    }

    public static List r(Object... objArr) {
        p026bb.n.g(objArr, "elements");
        return objArr.length == 0 ? new ArrayList() : new ArrayList(h(objArr, true));
    }

    public static final List s(List list) {
        p026bb.n.g(list, "<this>");
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : AbstractC1200v.e(list.get(0));
        }
        return l();
    }

    private static final void t(int i10, int i11, int i12) {
        if (i11 > i12) {
            throw new IllegalArgumentException("fromIndex (" + i11 + ") is greater than toIndex (" + i12 + ").");
        }
        if (i11 < 0) {
            throw new IndexOutOfBoundsException("fromIndex (" + i11 + ") is less than zero.");
        }
        if (i12 <= i10) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i12 + ") is greater than size (" + i10 + ").");
    }

    public static void u() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    public static void v() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
