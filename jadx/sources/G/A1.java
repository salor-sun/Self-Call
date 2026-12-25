package G;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class A1 implements S.e, Iterable, p040cb.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private p225q.F f5588A;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f5590r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f5592t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f5593u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f5595w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f5596x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private HashMap f5598z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int[] f5589q = new int[0];

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Object[] f5591s = new Object[0];

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Object f5594v = new Object();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ArrayList f5597y = new ArrayList();

    private final C0805b P(int i10) {
        int i11;
        if (this.f5595w) {
            AbstractC0867w.t("use active SlotWriter to crate an anchor for location instead");
        }
        if (i10 < 0 || i10 >= (i11 = this.f5590r)) {
            return null;
        }
        return C1.n(this.f5597y, i10, i11);
    }

    public final Object[] B() {
        return this.f5591s;
    }

    public final int C() {
        return this.f5592t;
    }

    public final HashMap E() {
        return this.f5598z;
    }

    public final int F() {
        return this.f5596x;
    }

    public final boolean G() {
        return this.f5595w;
    }

    public final boolean H(int i10, C0805b c0805b) {
        if (this.f5595w) {
            AbstractC0867w.t("Writer is active");
        }
        if (!(i10 >= 0 && i10 < this.f5590r)) {
            AbstractC0867w.t("Invalid group index");
        }
        if (M(c0805b)) {
            int iO = C1.o(this.f5589q, i10) + i10;
            int iA = c0805b.a();
            if (i10 <= iA && iA < iO) {
                return true;
            }
        }
        return false;
    }

    public final boolean I(C0805b c0805b, C0805b c0805b2) {
        int iA = c0805b.a();
        int iO = C1.o(this.f5589q, iA) + iA;
        int iA2 = c0805b2.a();
        return iA <= iA2 && iA2 < iO;
    }

    public final C0878z1 J() {
        if (this.f5595w) {
            throw new IllegalStateException("Cannot read while a writer is pending");
        }
        this.f5593u++;
        return new C0878z1(this);
    }

    public final D1 L() {
        if (this.f5595w) {
            AbstractC0867w.t("Cannot start a writer when another writer is pending");
        }
        if (!(this.f5593u <= 0)) {
            AbstractC0867w.t("Cannot start a writer when a reader is pending");
        }
        this.f5595w = true;
        this.f5596x++;
        return new D1(this);
    }

    public final boolean M(C0805b c0805b) {
        int iS;
        return c0805b.b() && (iS = C1.s(this.f5597y, c0805b.a(), this.f5590r)) >= 0 && p026bb.n.c(this.f5597y.get(iS), c0805b);
    }

    public final void N(int[] iArr, int i10, Object[] objArr, int i11, ArrayList arrayList, HashMap map, p225q.F f10) {
        this.f5589q = iArr;
        this.f5590r = i10;
        this.f5591s = objArr;
        this.f5592t = i11;
        this.f5597y = arrayList;
        this.f5598z = map;
        this.f5588A = f10;
    }

    public final AbstractC0824h0 O(int i10) {
        C0805b c0805bP;
        HashMap map = this.f5598z;
        if (map == null || (c0805bP = P(i10)) == null) {
            return null;
        }
        return (AbstractC0824h0) map.get(c0805bP);
    }

    public final C0805b a(int i10) {
        if (this.f5595w) {
            AbstractC0867w.t("use active SlotWriter to create an anchor location instead");
        }
        boolean z10 = false;
        if (i10 >= 0 && i10 < this.f5590r) {
            z10 = true;
        }
        if (!z10) {
            S0.a("Parameter index is out of range");
        }
        ArrayList arrayList = this.f5597y;
        int iS = C1.s(arrayList, i10, this.f5590r);
        if (iS >= 0) {
            return (C0805b) arrayList.get(iS);
        }
        C0805b c0805b = new C0805b(i10);
        arrayList.add(-(iS + 1), c0805b);
        return c0805b;
    }

    public final int b(C0805b c0805b) {
        if (this.f5595w) {
            AbstractC0867w.t("Use active SlotWriter to determine anchor location instead");
        }
        if (!c0805b.b()) {
            S0.a("Anchor refers to a group that was removed");
        }
        return c0805b.a();
    }

    public boolean isEmpty() {
        return this.f5590r == 0;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new C0818f0(this, 0, this.f5590r);
    }

    public final void n(C0878z1 c0878z1, HashMap map) {
        if (!(c0878z1.z() == this && this.f5593u > 0)) {
            AbstractC0867w.t("Unexpected reader close()");
        }
        this.f5593u--;
        if (map != null) {
            synchronized (this.f5594v) {
                try {
                    HashMap map2 = this.f5598z;
                    if (map2 != null) {
                        map2.putAll(map);
                    } else {
                        this.f5598z = map;
                    }
                    Ma.D d10 = Ma.D.f10906a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void o(D1 d10, int[] iArr, int i10, Object[] objArr, int i11, ArrayList arrayList, HashMap map, p225q.F f10) {
        if (!(d10.c0() == this && this.f5595w)) {
            S0.a("Unexpected writer close()");
        }
        this.f5595w = false;
        N(iArr, i10, objArr, i11, arrayList, map, f10);
    }

    public final void p() {
        this.f5588A = new p225q.F(0, 1, null);
    }

    public final void q() {
        this.f5598z = new HashMap();
    }

    public final boolean r() {
        return this.f5590r > 0 && (this.f5589q[1] & 67108864) != 0;
    }

    public final ArrayList s() {
        return this.f5597y;
    }

    public final p225q.F x() {
        return this.f5588A;
    }

    public final int[] y() {
        return this.f5589q;
    }

    public final int z() {
        return this.f5590r;
    }
}
