package p225q;

import java.util.ConcurrentModificationException;
import p026bb.n;
import p239r.a;

/* JADX INFO: renamed from: q.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2859d {
    public static final void a(C2857b c2857b, int i10) {
        n.g(c2857b, "<this>");
        c2857b.s(new int[i10]);
        c2857b.r(new Object[i10]);
    }

    public static final int b(C2857b c2857b, int i10) {
        n.g(c2857b, "<this>");
        try {
            return a.a(c2857b.n(), c2857b.p(), i10);
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public static final int c(C2857b c2857b, Object obj, int i10) {
        n.g(c2857b, "<this>");
        int iP = c2857b.p();
        if (iP == 0) {
            return -1;
        }
        int iB = b(c2857b, i10);
        if (iB < 0 || n.c(obj, c2857b.b()[iB])) {
            return iB;
        }
        int i11 = iB + 1;
        while (i11 < iP && c2857b.n()[i11] == i10) {
            if (n.c(obj, c2857b.b()[i11])) {
                return i11;
            }
            i11++;
        }
        for (int i12 = iB - 1; i12 >= 0 && c2857b.n()[i12] == i10; i12--) {
            if (n.c(obj, c2857b.b()[i12])) {
                return i12;
            }
        }
        return ~i11;
    }

    public static final int d(C2857b c2857b) {
        n.g(c2857b, "<this>");
        return c(c2857b, null, 0);
    }
}
