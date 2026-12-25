package Xc;

import Na.AbstractC1199u;
import Wc.C1573h;
import Wc.C1576k;
import Wc.Q;
import java.io.EOFException;
import java.util.ArrayList;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final C1576k f18719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final C1576k f18720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final C1576k f18721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final C1576k f18722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final C1576k f18723e;

    static {
        C1576k.a aVar = C1576k.f18363t;
        f18719a = aVar.g("/");
        f18720b = aVar.g("\\");
        f18721c = aVar.g("/\\");
        f18722d = aVar.g(".");
        f18723e = aVar.g("..");
    }

    public static final Q j(Q q10, Q q11, boolean z10) {
        n.g(q10, "<this>");
        n.g(q11, "child");
        if (q11.isAbsolute() || q11.s() != null) {
            return q11;
        }
        C1576k c1576kM = m(q10);
        if (c1576kM == null && (c1576kM = m(q11)) == null) {
            c1576kM = s(Q.f18288s);
        }
        C1573h c1573h = new C1573h();
        c1573h.S0(q10.f());
        if (c1573h.size() > 0) {
            c1573h.S0(c1576kM);
        }
        c1573h.S0(q11.f());
        return q(c1573h, z10);
    }

    public static final Q k(String str, boolean z10) {
        n.g(str, "<this>");
        return q(new C1573h().O(str), z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int l(Q q10) {
        int iB = C1576k.B(q10.f(), f18719a, 0, 2, null);
        return iB != -1 ? iB : C1576k.B(q10.f(), f18720b, 0, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C1576k m(Q q10) {
        C1576k c1576kF = q10.f();
        C1576k c1576k = f18719a;
        if (C1576k.w(c1576kF, c1576k, 0, 2, null) != -1) {
            return c1576k;
        }
        C1576k c1576kF2 = q10.f();
        C1576k c1576k2 = f18720b;
        if (C1576k.w(c1576kF2, c1576k2, 0, 2, null) != -1) {
            return c1576k2;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n(Q q10) {
        return q10.f().j(f18723e) && (q10.f().J() == 2 || q10.f().D(q10.f().J() + (-3), f18719a, 0, 1) || q10.f().D(q10.f().J() + (-3), f18720b, 0, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int o(Q q10) {
        if (q10.f().J() == 0) {
            return -1;
        }
        if (q10.f().l(0) == 47) {
            return 1;
        }
        if (q10.f().l(0) == 92) {
            if (q10.f().J() <= 2 || q10.f().l(1) != 92) {
                return 1;
            }
            int iR = q10.f().r(f18720b, 2);
            return iR == -1 ? q10.f().J() : iR;
        }
        if (q10.f().J() > 2 && q10.f().l(1) == 58 && q10.f().l(2) == 92) {
            char cL = (char) q10.f().l(0);
            if ('a' <= cL && cL < '{') {
                return 3;
            }
            if ('A' <= cL && cL < '[') {
                return 3;
            }
        }
        return -1;
    }

    private static final boolean p(C1573h c1573h, C1576k c1576k) {
        if (!n.c(c1576k, f18720b) || c1573h.size() < 2 || c1573h.S(1L) != 58) {
            return false;
        }
        char cS = (char) c1573h.S(0L);
        if ('a' > cS || cS >= '{') {
            return 'A' <= cS && cS < '[';
        }
        return true;
    }

    public static final Q q(C1573h c1573h, boolean z10) throws EOFException {
        C1576k c1576k;
        C1576k c1576kK0;
        n.g(c1573h, "<this>");
        C1573h c1573h2 = new C1573h();
        C1576k c1576kR = null;
        int i10 = 0;
        while (true) {
            if (!c1573h.l0(0L, f18719a)) {
                c1576k = f18720b;
                if (!c1573h.l0(0L, c1576k)) {
                    break;
                }
            }
            byte b10 = c1573h.readByte();
            if (c1576kR == null) {
                c1576kR = r(b10);
            }
            i10++;
        }
        boolean z11 = i10 >= 2 && n.c(c1576kR, c1576k);
        if (z11) {
            n.d(c1576kR);
            c1573h2.S0(c1576kR);
            c1573h2.S0(c1576kR);
        } else if (i10 > 0) {
            n.d(c1576kR);
            c1573h2.S0(c1576kR);
        } else {
            long jW = c1573h.W(f18721c);
            if (c1576kR == null) {
                c1576kR = jW == -1 ? s(Q.f18288s) : r(c1573h.S(jW));
            }
            if (p(c1573h, c1576kR)) {
                if (jW == 2) {
                    c1573h2.C(c1573h, 3L);
                } else {
                    c1573h2.C(c1573h, 2L);
                }
            }
        }
        boolean z12 = c1573h2.size() > 0;
        ArrayList arrayList = new ArrayList();
        while (!c1573h.t0()) {
            long jW2 = c1573h.W(f18721c);
            if (jW2 == -1) {
                c1576kK0 = c1573h.p0();
            } else {
                c1576kK0 = c1573h.k0(jW2);
                c1573h.readByte();
            }
            C1576k c1576k2 = f18723e;
            if (n.c(c1576kK0, c1576k2)) {
                if (!z12 || !arrayList.isEmpty()) {
                    if (!z10 || (!z12 && (arrayList.isEmpty() || n.c(AbstractC1199u.v0(arrayList), c1576k2)))) {
                        arrayList.add(c1576kK0);
                    } else if (!z11 || arrayList.size() != 1) {
                        AbstractC1199u.L(arrayList);
                    }
                }
            } else if (!n.c(c1576kK0, f18722d) && !n.c(c1576kK0, C1576k.f18364u)) {
                arrayList.add(c1576kK0);
            }
        }
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (i11 > 0) {
                c1573h2.S0(c1576kR);
            }
            c1573h2.S0((C1576k) arrayList.get(i11));
        }
        if (c1573h2.size() == 0) {
            c1573h2.S0(f18722d);
        }
        return new Q(c1573h2.p0());
    }

    private static final C1576k r(byte b10) {
        if (b10 == 47) {
            return f18719a;
        }
        if (b10 == 92) {
            return f18720b;
        }
        throw new IllegalArgumentException("not a directory separator: " + ((int) b10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C1576k s(String str) {
        if (n.c(str, "/")) {
            return f18719a;
        }
        if (n.c(str, "\\")) {
            return f18720b;
        }
        throw new IllegalArgumentException("not a directory separator: " + str);
    }
}
