package G;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: G.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0867w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f6062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f6063b = new F0("provider");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f6064c = new F0("provider");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f6065d = new F0("compositionLocalMap");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f6066e = new F0("providerValues");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f6067f = new F0("providers");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Object f6068g = new F0("reference");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Comparator f6069h = new Comparator() { // from class: G.u
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return AbstractC0867w.d((C0830j0) obj, (C0830j0) obj2);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final C0830j0 A(List list, int i10, int i11) {
        int iY = y(list, i10);
        if (iY >= list.size()) {
            return null;
        }
        C0830j0 c0830j0 = (C0830j0) list.get(iY);
        if (c0830j0.b() < i11) {
            return c0830j0;
        }
        return null;
    }

    public static final boolean B() {
        return f6062a;
    }

    public static final Object C() {
        return f6065d;
    }

    public static final Object D() {
        return f6063b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object E(C0839m0 c0839m0) {
        return c0839m0.d() != null ? new C0836l0(Integer.valueOf(c0839m0.a()), c0839m0.d()) : Integer.valueOf(c0839m0.a());
    }

    public static final Object F() {
        return f6064c;
    }

    public static final Object G() {
        return f6067f;
    }

    public static final Object H() {
        return f6068g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(List list, int i10, C0804a1 c0804a1, Object obj) {
        int iZ = z(list, i10);
        if (iZ < 0) {
            int i11 = -(iZ + 1);
            if (!(obj instanceof U)) {
                obj = null;
            }
            list.add(i11, new C0830j0(c0804a1, i10, obj));
            return;
        }
        C0830j0 c0830j0 = (C0830j0) list.get(iZ);
        if (!(obj instanceof U)) {
            c0830j0.e(null);
            return;
        }
        Object objA = c0830j0.a();
        if (objA == null) {
            c0830j0.e(obj);
        } else if (objA instanceof p225q.P) {
            ((p225q.P) objA).h(obj);
        } else {
            c0830j0.e(p225q.c0.c(objA, obj));
        }
    }

    public static final boolean J(C0878z1 c0878z1) {
        return c0878z1.k() > c0878z1.u() + 1;
    }

    public static final boolean K(D1 d10) {
        return d10.Z() > d10.a0() + 1;
    }

    public static final boolean L() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p225q.O M(int i10) {
        return I.b.d(new p225q.O(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int N(C0878z1 c0878z1, int i10, int i11, int i12) {
        if (i10 != i11) {
            if (i10 == i12 || i11 == i12) {
                return i12;
            }
            if (c0878z1.Q(i10) == i11) {
                return i11;
            }
            if (c0878z1.Q(i11) != i10) {
                if (c0878z1.Q(i10) == c0878z1.Q(i11)) {
                    return c0878z1.Q(i10);
                }
                int iX = x(c0878z1, i10, i12);
                int iX2 = x(c0878z1, i11, i12);
                int i13 = iX - iX2;
                for (int i14 = 0; i14 < i13; i14++) {
                    i10 = c0878z1.Q(i10);
                }
                int i15 = iX2 - iX;
                for (int i16 = 0; i16 < i15; i16++) {
                    i11 = c0878z1.Q(i11);
                }
                while (i10 != i11) {
                    i10 = c0878z1.Q(i10);
                    i11 = c0878z1.Q(i11);
                }
                return i10;
            }
        }
        return i10;
    }

    public static final void O(D1 d10, final InterfaceC0849p1 interfaceC0849p1) {
        d10.W(d10.Z(), new Function2() { // from class: G.v
            @Override // kotlin.jvm.functions.Function2
            public final Object w(Object obj, Object obj2) {
                return AbstractC0867w.P(interfaceC0849p1, ((Integer) obj).intValue(), obj2);
            }
        });
        d10.J0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D P(InterfaceC0849p1 interfaceC0849p1, int i10, Object obj) {
        if (obj instanceof InterfaceC0826i) {
            interfaceC0849p1.e((InterfaceC0826i) obj);
        }
        if (obj instanceof C0854r1) {
            interfaceC0849p1.b((C0854r1) obj);
        }
        if (obj instanceof C0804a1) {
            ((C0804a1) obj).A();
        }
        return Ma.D.f10906a;
    }

    private static final void Q(D1 d10, int i10, Object obj) {
        Object objH = d10.H(i10);
        if (obj == objH) {
            return;
        }
        t("Slot table is out of sync (expected " + obj + ", got " + objH + ')');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C0830j0 R(List list, int i10) {
        int iZ = z(list, i10);
        if (iZ >= 0) {
            return (C0830j0) list.remove(iZ);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S(List list, int i10, int i11) {
        int iY = y(list, i10);
        while (iY < list.size() && ((C0830j0) list.get(iY)).b() < i11) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int d(C0830j0 c0830j0, C0830j0 c0830j1) {
        return p026bb.n.h(c0830j0.b(), c0830j1.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(int i10) {
        return i10 != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List r(A1 a10, C0805b c0805b) {
        ArrayList arrayList = new ArrayList();
        C0878z1 c0878z1J = a10.J();
        try {
            s(c0878z1J, arrayList, a10.b(c0805b));
            Ma.D d10 = Ma.D.f10906a;
            return arrayList;
        } finally {
            c0878z1J.d();
        }
    }

    private static final void s(C0878z1 c0878z1, List list, int i10) {
        if (c0878z1.K(i10)) {
            list.add(c0878z1.M(i10));
            return;
        }
        int iF = i10 + 1;
        int iF2 = i10 + c0878z1.F(i10);
        while (iF < iF2) {
            s(c0878z1, list, iF);
            iF += c0878z1.F(iF);
        }
    }

    public static final void t(String str) {
        throw new C0832k("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (" + str + "). Please report to Google or use https://goo.gle/compose-feedback");
    }

    public static final Void u(String str) {
        throw new C0832k("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (" + str + "). Please report to Google or use https://goo.gle/compose-feedback");
    }

    public static final void v(final D1 d10, final InterfaceC0849p1 interfaceC0849p1) {
        d10.W(d10.Z(), new Function2() { // from class: G.t
            @Override // kotlin.jvm.functions.Function2
            public final Object w(Object obj, Object obj2) {
                return AbstractC0867w.w(interfaceC0849p1, d10, ((Integer) obj).intValue(), obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D w(InterfaceC0849p1 interfaceC0849p1, D1 d10, int i10, Object obj) {
        if (obj instanceof InterfaceC0826i) {
            interfaceC0849p1.a((InterfaceC0826i) obj);
        } else if (obj instanceof C0854r1) {
            C0854r1 c0854r1 = (C0854r1) obj;
            if (!(c0854r1.b() instanceof InterfaceC0863u1)) {
                Q(d10, i10, obj);
                interfaceC0849p1.b(c0854r1);
            }
        } else if (obj instanceof C0804a1) {
            Q(d10, i10, obj);
            ((C0804a1) obj).A();
        }
        return Ma.D.f10906a;
    }

    private static final int x(C0878z1 c0878z1, int i10, int i11) {
        int i12 = 0;
        while (i10 > 0 && i10 != i11) {
            i10 = c0878z1.Q(i10);
            i12++;
        }
        return i12;
    }

    private static final int y(List list, int i10) {
        int iZ = z(list, i10);
        return iZ < 0 ? -(iZ + 1) : iZ;
    }

    private static final int z(List list, int i10) {
        int size = list.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) >>> 1;
            int iH = p026bb.n.h(((C0830j0) list.get(i12)).b(), i10);
            if (iH < 0) {
                i11 = i12 + 1;
            } else {
                if (iH <= 0) {
                    return i12;
                }
                size = i12 - 1;
            }
        }
        return -(i11 + 1);
    }

    public static final void T() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int q(boolean z10) {
        return z10 ? 1 : 0;
    }

    public static final void U(int i10, int i11, int i12, String str) {
    }
}
