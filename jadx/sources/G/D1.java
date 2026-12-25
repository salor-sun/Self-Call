package G;

import Na.AbstractC1193n;
import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p225q.AbstractC2872q;

/* JADX INFO: loaded from: classes.dex */
public final class D1 {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final a f5635y = new a(null);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f5636z = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final A1 f5637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f5638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f5639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ArrayList f5640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private HashMap f5641e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private p225q.F f5642f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f5643g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f5644h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f5645i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f5646j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f5647k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f5648l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f5649m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f5650n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f5651o;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private p225q.F f5655s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f5656t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f5657u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f5659w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private p225q.E f5660x;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final C0827i0 f5652p = new C0827i0();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C0827i0 f5653q = new C0827i0();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final C0827i0 f5654r = new C0827i0();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f5658v = -1;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List b(D1 d10, int i10, D1 d11, boolean z10, boolean z11, boolean z12) {
            boolean zK0;
            List listL;
            int iH0 = d10.h0(i10);
            int i11 = i10 + iH0;
            int iN = d10.N(i10);
            int iN2 = d10.N(i11);
            int i12 = iN2 - iN;
            boolean zK = d10.K(i10);
            d11.m0(iH0);
            d11.n0(i12, d11.Z());
            if (d10.f5643g < i11) {
                d10.v0(i11);
            }
            if (d10.f5647k < iN2) {
                d10.x0(iN2, i11);
            }
            int[] iArr = d11.f5638b;
            int iZ = d11.Z();
            int i13 = iZ * 5;
            AbstractC1193n.j(d10.f5638b, iArr, i13, i10 * 5, i11 * 5);
            Object[] objArr = d11.f5639c;
            int i14 = d11.f5645i;
            System.arraycopy(d10.f5639c, iN, objArr, i14, i12);
            int iA0 = d11.a0();
            iArr[i13 + 2] = iA0;
            int i15 = iZ - i10;
            int i16 = iZ + iH0;
            int iO = i14 - d11.O(iArr, iZ);
            int i17 = d11.f5649m;
            int i18 = d11.f5648l;
            int length = objArr.length;
            int i19 = i17;
            int i20 = iZ;
            while (true) {
                zK0 = false;
                if (i20 >= i16) {
                    break;
                }
                if (i20 != iZ) {
                    int i21 = (i20 * 5) + 2;
                    iArr[i21] = iArr[i21] + i15;
                }
                int[] iArr2 = iArr;
                int i22 = iZ;
                iArr2[(i20 * 5) + 4] = d11.Q(d11.O(iArr, i20) + iO, i19 >= i20 ? d11.f5647k : 0, i18, length);
                if (i20 == i19) {
                    i19++;
                }
                i20++;
                iZ = i22;
                iArr = iArr2;
            }
            int[] iArr3 = iArr;
            d11.f5649m = i19;
            int iQ = C1.q(d10.f5640d, i10, d10.b0());
            int iQ2 = C1.q(d10.f5640d, i11, d10.b0());
            if (iQ < iQ2) {
                ArrayList arrayList = d10.f5640d;
                ArrayList arrayList2 = new ArrayList(iQ2 - iQ);
                for (int i23 = iQ; i23 < iQ2; i23++) {
                    C0805b c0805b = (C0805b) arrayList.get(i23);
                    c0805b.c(c0805b.a() + i15);
                    arrayList2.add(c0805b);
                }
                d11.f5640d.addAll(C1.q(d11.f5640d, d11.Z(), d11.b0()), arrayList2);
                arrayList.subList(iQ, iQ2).clear();
                listL = arrayList2;
            } else {
                listL = AbstractC1199u.l();
            }
            if (!listL.isEmpty()) {
                HashMap map = d10.f5641e;
                HashMap map2 = d11.f5641e;
                if (map != null && map2 != null) {
                    int size = listL.size();
                    for (int i24 = 0; i24 < size; i24++) {
                    }
                }
            }
            d11.a0();
            d11.b1(iA0);
            int iC0 = d10.C0(i10);
            if (z12) {
                if (z10) {
                    boolean z13 = iC0 >= 0;
                    if (z13) {
                        d10.d1();
                        d10.A(iC0 - d10.Z());
                        d10.d1();
                    }
                    d10.A(i10 - d10.Z());
                    boolean zJ0 = d10.J0();
                    if (z13) {
                        d10.U0();
                        d10.R();
                        d10.U0();
                        d10.R();
                    }
                    zK0 = zJ0;
                } else {
                    zK0 = d10.K0(i10, iH0);
                    d10.L0(iN, i12, i10 - 1);
                }
            }
            if (zK0) {
                AbstractC0867w.t("Unexpectedly removed anchors");
            }
            int i25 = d11.f5651o;
            int i26 = iArr3[i13 + 1];
            d11.f5651o = i25 + ((1073741824 & i26) == 0 ? i26 & 67108863 : 1);
            if (z11) {
                d11.f5656t = i16;
                d11.f5645i = i14 + i12;
            }
            if (zK) {
                d11.m1(iA0);
            }
            return listL;
        }

        static /* synthetic */ List c(a aVar, D1 d10, int i10, D1 d11, boolean z10, boolean z11, boolean z12, int i11, Object obj) {
            if ((i11 & 32) != 0) {
                z12 = true;
            }
            return aVar.b(d10, i10, d11, z10, z11, z12);
        }

        private a() {
        }
    }

    public D1(A1 a10) {
        this.f5637a = a10;
        this.f5638b = a10.y();
        this.f5639c = a10.B();
        this.f5640d = a10.s();
        this.f5641e = a10.E();
        this.f5642f = a10.x();
        this.f5643g = a10.z();
        this.f5644h = (this.f5638b.length / 5) - a10.z();
        this.f5647k = a10.C();
        this.f5648l = this.f5639c.length - a10.C();
        this.f5649m = a10.z();
        this.f5657u = a10.z();
    }

    private final int B0(int[] iArr, int i10) {
        return O(iArr, i10);
    }

    private final int D0(int[] iArr, int i10) {
        return E0(iArr[(e0(i10) * 5) + 2]);
    }

    private final int E(int[] iArr, int i10) {
        return O(iArr, i10) + Integer.bitCount(iArr[(i10 * 5) + 1] >> 29);
    }

    private final int E0(int i10) {
        return i10 > -2 ? i10 : (b0() + i10) - (-2);
    }

    private final int F0(int i10, int i11) {
        return i10 < i11 ? i10 : -((b0() - i10) + 2);
    }

    private final boolean G(int i10) {
        int iH0 = i10 + 1;
        int iH1 = i10 + h0(i10);
        while (iH0 < iH1) {
            if ((this.f5638b[(e0(iH0) * 5) + 1] & 201326592) != 0) {
                return true;
            }
            iH0 += h0(iH0);
        }
        return false;
    }

    private final Object G0(Object obj) {
        Object objS0 = S0();
        R0(obj);
        return objS0;
    }

    private final void H0() {
        p225q.E e10 = this.f5660x;
        if (e10 != null) {
            while (V0.d(e10)) {
                n1(V0.f(e10), e10);
            }
        }
    }

    private final void I() {
        int i10 = this.f5647k;
        AbstractC1193n.v(this.f5639c, null, i10, this.f5648l + i10);
    }

    private final boolean I0(int i10, int i11, HashMap map) {
        int i12 = i11 + i10;
        int iQ = C1.q(this.f5640d, i12, X() - this.f5644h);
        if (iQ >= this.f5640d.size()) {
            iQ--;
        }
        int i13 = iQ + 1;
        int i14 = 0;
        while (iQ >= 0) {
            C0805b c0805b = (C0805b) this.f5640d.get(iQ);
            int iC = C(c0805b);
            if (iC < i10) {
                break;
            }
            if (iC < i12) {
                c0805b.c(Integer.MIN_VALUE);
                if (map != null) {
                }
                if (i14 == 0) {
                    i14 = iQ + 1;
                }
                i13 = iQ;
            }
            iQ--;
        }
        boolean z10 = i13 < i14;
        if (z10) {
            this.f5640d.subList(i13, i14).clear();
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean K(int i10) {
        return i10 >= 0 && (this.f5638b[(e0(i10) * 5) + 1] & 201326592) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean K0(int i10, int i11) {
        boolean zI0 = false;
        if (i11 > 0) {
            ArrayList arrayList = this.f5640d;
            v0(i10);
            zI0 = arrayList.isEmpty() ? false : I0(i10, i11, this.f5641e);
            this.f5643g = i10;
            this.f5644h += i11;
            int i12 = this.f5649m;
            if (i12 > i10) {
                this.f5649m = Math.max(i10, i12 - i11);
            }
            int i13 = this.f5657u;
            if (i13 >= this.f5643g) {
                this.f5657u = i13 - i11;
            }
            int i14 = this.f5658v;
            if (L(i14)) {
                m1(i14);
            }
        }
        return zI0;
    }

    private final boolean L(int i10) {
        return i10 >= 0 && (this.f5638b[(e0(i10) * 5) + 1] & 67108864) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L0(int i10, int i11, int i12) {
        if (i11 > 0) {
            int i13 = this.f5648l;
            int i14 = i10 + i11;
            x0(i14, i12);
            this.f5647k = i10;
            this.f5648l = i13 + i11;
            AbstractC1193n.v(this.f5639c, null, i10, i14);
            int i15 = this.f5646j;
            if (i15 >= i10) {
                this.f5646j = i15 - i11;
            }
        }
    }

    private final int M(int i10, int i11, int i12) {
        return i10 < 0 ? (i12 - i11) + i10 + 1 : i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int N(int i10) {
        return O(this.f5638b, e0(i10));
    }

    private final int N0() {
        int iX = (X() - this.f5644h) - this.f5653q.g();
        this.f5657u = iX;
        return iX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int O(int[] iArr, int i10) {
        return i10 >= X() ? this.f5639c.length - this.f5648l : M(iArr[(i10 * 5) + 4], this.f5648l, this.f5639c.length);
    }

    private final void O0() {
        this.f5653q.h((X() - this.f5644h) - this.f5657u);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int P(int i10) {
        return i10 + (this.f5648l * (i10 < this.f5647k ? 0 : 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int Q(int i10, int i11, int i12, int i13) {
        return i10 > i11 ? -(((i13 - i12) - i10) + 1) : i10;
    }

    private final void V(int i10, int i11, int i12) {
        int iF0 = F0(i10, this.f5643g);
        while (i12 < i11) {
            this.f5638b[(e0(i12) * 5) + 2] = iF0;
            int iO = C1.o(this.f5638b, e0(i12)) + i12;
            V(i12, iO, i12 + 1);
            i12 = iO;
        }
    }

    private final int X() {
        return this.f5638b.length / 5;
    }

    private final int X0(int[] iArr, int i10) {
        return i10 >= X() ? this.f5639c.length - this.f5648l : M(C1.t(iArr, i10), this.f5648l, this.f5639c.length);
    }

    private final int e0(int i10) {
        return i10 + (this.f5644h * (i10 < this.f5643g ? 0 : 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v2 */
    private final void f1(int i10, Object obj, boolean z10, Object obj2) {
        int iO;
        int i11 = this.f5658v;
        Object[] objArr = this.f5650n > 0;
        this.f5654r.h(this.f5651o);
        if (objArr == true) {
            int i12 = this.f5656t;
            int iO2 = O(this.f5638b, e0(i12));
            m0(1);
            this.f5645i = iO2;
            this.f5646j = iO2;
            int iE0 = e0(i12);
            InterfaceC0838m.a aVar = InterfaceC0838m.f5942a;
            ?? r12 = obj != aVar.a() ? 1 : 0;
            ?? r13 = (z10 || obj2 == aVar.a()) ? 0 : 1;
            int iQ = Q(iO2, this.f5647k, this.f5648l, this.f5639c.length);
            if (iQ >= 0 && this.f5649m < i12) {
                iQ = -(((this.f5639c.length - this.f5648l) - iQ) + 1);
            }
            C1.p(this.f5638b, iE0, i10, z10, r12, r13, this.f5658v, iQ);
            int i13 = (z10 ? 1 : 0) + r12 + r13;
            if (i13 > 0) {
                n0(i13, i12);
                Object[] objArr2 = this.f5639c;
                int i14 = this.f5645i;
                if (z10) {
                    objArr2[i14] = obj2;
                    i14++;
                }
                if (r12 != 0) {
                    objArr2[i14] = obj;
                    i14++;
                }
                if (r13 != 0) {
                    objArr2[i14] = obj2;
                    i14++;
                }
                this.f5645i = i14;
            }
            this.f5651o = 0;
            iO = i12 + 1;
            this.f5658v = i12;
            this.f5656t = iO;
            if (i11 >= 0) {
                b1(i11);
            }
        } else {
            this.f5652p.h(i11);
            O0();
            int i15 = this.f5656t;
            int iE1 = e0(i15);
            if (!p026bb.n.c(obj2, InterfaceC0838m.f5942a.a())) {
                if (z10) {
                    q1(obj2);
                } else {
                    l1(obj2);
                }
            }
            this.f5645i = X0(this.f5638b, iE1);
            this.f5646j = O(this.f5638b, e0(this.f5656t + 1));
            int[] iArr = this.f5638b;
            this.f5651o = iArr[(iE1 * 5) + 1] & 67108863;
            this.f5658v = i15;
            this.f5656t = i15 + 1;
            iO = i15 + C1.o(iArr, iE1);
        }
        this.f5657u = iO;
    }

    private final void k1(int i10, int i11) {
        C0805b c0805b;
        int iA;
        C0805b c0805b2;
        int iA2;
        int i12;
        int iX = X() - this.f5644h;
        if (i10 >= i11) {
            for (int iQ = C1.q(this.f5640d, i11, iX); iQ < this.f5640d.size() && (iA = (c0805b = (C0805b) this.f5640d.get(iQ)).a()) >= 0; iQ++) {
                c0805b.c(-(iX - iA));
            }
            return;
        }
        for (int iQ2 = C1.q(this.f5640d, i10, iX); iQ2 < this.f5640d.size() && (iA2 = (c0805b2 = (C0805b) this.f5640d.get(iQ2)).a()) < 0 && (i12 = iA2 + iX) < i11; iQ2++) {
            c0805b2.c(i12);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m0(int i10) {
        if (i10 > 0) {
            int i11 = this.f5656t;
            v0(i11);
            int i12 = this.f5643g;
            int i13 = this.f5644h;
            int[] iArr = this.f5638b;
            int length = iArr.length / 5;
            int i14 = length - i13;
            if (i13 < i10) {
                int iMax = Math.max(Math.max(length * 2, i14 + i10), 32);
                int[] iArr2 = new int[iMax * 5];
                int i15 = iMax - i14;
                AbstractC1193n.j(iArr, iArr2, 0, 0, i12 * 5);
                AbstractC1193n.j(iArr, iArr2, (i12 + i15) * 5, (i13 + i12) * 5, length * 5);
                this.f5638b = iArr2;
                i13 = i15;
            }
            int i16 = this.f5657u;
            if (i16 >= i12) {
                this.f5657u = i16 + i10;
            }
            int i17 = i12 + i10;
            this.f5643g = i17;
            this.f5644h = i13 - i10;
            int iQ = Q(i14 > 0 ? N(i11 + i10) : 0, this.f5649m >= i12 ? this.f5647k : 0, this.f5648l, this.f5639c.length);
            for (int i18 = i12; i18 < i17; i18++) {
                this.f5638b[(i18 * 5) + 4] = iQ;
            }
            int i19 = this.f5649m;
            if (i19 >= i12) {
                this.f5649m = i19 + i10;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m1(int i10) {
        if (i10 >= 0) {
            p225q.E eC = this.f5660x;
            if (eC == null) {
                eC = V0.c(null, 1, null);
                this.f5660x = eC;
            }
            V0.a(eC, i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n0(int i10, int i11) {
        if (i10 > 0) {
            x0(this.f5645i, i11);
            int i12 = this.f5647k;
            int i13 = this.f5648l;
            if (i13 < i10) {
                Object[] objArr = this.f5639c;
                int length = objArr.length;
                int i14 = length - i13;
                int iMax = Math.max(Math.max(length * 2, i14 + i10), 32);
                Object[] objArr2 = new Object[iMax];
                for (int i15 = 0; i15 < iMax; i15++) {
                    objArr2[i15] = null;
                }
                int i16 = iMax - i14;
                int i17 = i13 + i12;
                System.arraycopy(objArr, 0, objArr2, 0, i12);
                System.arraycopy(objArr, i17, objArr2, i12 + i16, length - i17);
                this.f5639c = objArr2;
                i13 = i16;
            }
            int i18 = this.f5646j;
            if (i18 >= i12) {
                this.f5646j = i18 + i10;
            }
            this.f5647k = i12 + i10;
            this.f5648l = i13 - i10;
        }
    }

    private final void n1(int i10, p225q.E e10) {
        int iE0 = e0(i10);
        boolean zG = G(i10);
        int[] iArr = this.f5638b;
        if (((iArr[(iE0 * 5) + 1] & 67108864) != 0) != zG) {
            C1.v(iArr, iE0, zG);
            int iC0 = C0(i10);
            if (iC0 >= 0) {
                V0.a(e10, iC0);
            }
        }
    }

    private final void o1(int[] iArr, int i10, int i11) {
        iArr[(i10 * 5) + 4] = Q(i11, this.f5647k, this.f5648l, this.f5639c.length);
    }

    public static /* synthetic */ void r0(D1 d10, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = d10.f5658v;
        }
        d10.q0(i10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    private final void r1(int i10, Object obj) {
        boolean z10;
        int iE0 = e0(i10);
        int[] iArr = this.f5638b;
        if (iE0 < iArr.length) {
            z10 = (iArr[(iE0 * 5) + 1] & 1073741824) != 0;
        }
        if (!z10) {
            AbstractC0867w.t("Updating the node of a group at " + i10 + " that was not created with as a node group");
        }
        this.f5639c[P(B0(this.f5638b, iE0))] = obj;
    }

    private final void s0(int i10, int i11, int i12) {
        C0805b c0805b;
        int iC;
        int i13 = i12 + i10;
        int iB0 = b0();
        int iQ = C1.q(this.f5640d, i10, iB0);
        ArrayList arrayList = new ArrayList();
        if (iQ >= 0) {
            while (iQ < this.f5640d.size() && (iC = C((c0805b = (C0805b) this.f5640d.get(iQ)))) >= i10 && iC < i13) {
                arrayList.add(c0805b);
            }
        }
        int i14 = i11 - i10;
        int size = arrayList.size();
        for (int i15 = 0; i15 < size; i15++) {
            C0805b c0805b2 = (C0805b) arrayList.get(i15);
            int iC2 = C(c0805b2) + i14;
            if (iC2 >= this.f5643g) {
                c0805b2.c(-(iB0 - iC2));
            } else {
                c0805b2.c(iC2);
            }
            this.f5640d.add(C1.q(this.f5640d, iC2, iB0), c0805b2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v0(int i10) {
        int i11 = this.f5644h;
        int i12 = this.f5643g;
        if (i12 != i10) {
            if (!this.f5640d.isEmpty()) {
                k1(i12, i10);
            }
            if (i11 > 0) {
                int[] iArr = this.f5638b;
                int i13 = i10 * 5;
                int i14 = i11 * 5;
                int i15 = i12 * 5;
                if (i10 < i12) {
                    AbstractC1193n.j(iArr, iArr, i14 + i13, i13, i15);
                } else {
                    AbstractC1193n.j(iArr, iArr, i15, i15 + i14, i13 + i14);
                }
            }
            if (i10 < i12) {
                i12 = i10 + i11;
            }
            int iX = X();
            if (!(i12 < iX)) {
                AbstractC0867w.t("Check failed");
            }
            while (i12 < iX) {
                int i16 = (i12 * 5) + 2;
                int i17 = this.f5638b[i16];
                int iF0 = F0(E0(i17), i10);
                if (iF0 != i17) {
                    this.f5638b[i16] = iF0;
                }
                i12++;
                if (i12 == i10) {
                    i12 += i11;
                }
            }
        }
        this.f5643g = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x0(int i10, int i11) {
        int i12 = this.f5648l;
        int i13 = this.f5647k;
        int i14 = this.f5649m;
        if (i13 != i10) {
            Object[] objArr = this.f5639c;
            if (i10 < i13) {
                System.arraycopy(objArr, i10, objArr, i10 + i12, i13 - i10);
            } else {
                int i15 = i13 + i12;
                System.arraycopy(objArr, i15, objArr, i13, (i10 + i12) - i15);
            }
        }
        int iMin = Math.min(i11 + 1, b0());
        if (i14 != iMin) {
            int length = this.f5639c.length - i12;
            if (iMin < i14) {
                int iE0 = e0(iMin);
                int iE1 = e0(i14);
                int i16 = this.f5643g;
                while (iE0 < iE1) {
                    int i17 = (iE0 * 5) + 4;
                    int i18 = this.f5638b[i17];
                    if (!(i18 >= 0)) {
                        AbstractC0867w.t("Unexpected anchor value, expected a positive anchor");
                    }
                    this.f5638b[i17] = -((length - i18) + 1);
                    iE0++;
                    if (iE0 == i16) {
                        iE0 += this.f5644h;
                    }
                }
            } else {
                int iE2 = e0(i14);
                int iE3 = e0(iMin);
                while (iE2 < iE3) {
                    int i19 = (iE2 * 5) + 4;
                    int i20 = this.f5638b[i19];
                    if (!(i20 < 0)) {
                        AbstractC0867w.t("Unexpected anchor value, expected a negative anchor");
                    }
                    this.f5638b[i19] = i20 + length + 1;
                    iE2++;
                    if (iE2 == this.f5643g) {
                        iE2 += this.f5644h;
                    }
                }
            }
            this.f5649m = iMin;
        }
        this.f5647k = i10;
    }

    public final void A(int i10) {
        boolean z10 = false;
        if (!(i10 >= 0)) {
            AbstractC0867w.t("Cannot seek backwards");
        }
        if (!(this.f5650n <= 0)) {
            S0.b("Cannot call seek() while inserting");
        }
        if (i10 == 0) {
            return;
        }
        int i11 = this.f5656t + i10;
        if (i11 >= this.f5658v && i11 <= this.f5657u) {
            z10 = true;
        }
        if (!z10) {
            AbstractC0867w.t("Cannot seek outside the current group (" + this.f5658v + '-' + this.f5657u + ')');
        }
        this.f5656t = i11;
        int iO = O(this.f5638b, e0(i11));
        this.f5645i = iO;
        this.f5646j = iO;
    }

    public final int A0(int i10) {
        return this.f5638b[(e0(i10) * 5) + 1] & 67108863;
    }

    public final C0805b B(int i10) {
        ArrayList arrayList = this.f5640d;
        int iS = C1.s(arrayList, i10, b0());
        if (iS >= 0) {
            return (C0805b) arrayList.get(iS);
        }
        if (i10 > this.f5643g) {
            i10 = -(b0() - i10);
        }
        C0805b c0805b = new C0805b(i10);
        arrayList.add(-(iS + 1), c0805b);
        return c0805b;
    }

    public final int C(C0805b c0805b) {
        int iA = c0805b.a();
        return iA < 0 ? b0() + iA : iA;
    }

    public final int C0(int i10) {
        return D0(this.f5638b, i10);
    }

    public final void D(C0805b c0805b, Object obj) {
        if (!(this.f5650n == 0)) {
            AbstractC0867w.t("Can only append a slot if not current inserting");
        }
        int i10 = this.f5645i;
        int i11 = this.f5646j;
        int iC = C(c0805b);
        int iO = O(this.f5638b, e0(iC + 1));
        this.f5645i = iO;
        this.f5646j = iO;
        n0(1, iC);
        if (i10 >= iO) {
            i10++;
            i11++;
        }
        this.f5639c[iO] = obj;
        this.f5645i = i10;
        this.f5646j = i11;
    }

    public final void F() {
        int i10 = this.f5650n;
        this.f5650n = i10 + 1;
        if (i10 == 0) {
            O0();
        }
    }

    public final Object H(int i10) {
        int iP = P(i10);
        Object[] objArr = this.f5639c;
        Object obj = objArr[iP];
        objArr[iP] = InterfaceC0838m.f5942a.a();
        return obj;
    }

    public final void J(boolean z10) {
        this.f5659w = true;
        if (z10 && this.f5652p.f5838b == 0) {
            v0(b0());
            x0(this.f5639c.length - this.f5648l, this.f5643g);
            I();
            H0();
        }
        this.f5637a.o(this, this.f5638b, this.f5643g, this.f5639c, this.f5647k, this.f5640d, this.f5641e, this.f5642f);
    }

    public final boolean J0() {
        if (!(this.f5650n == 0)) {
            AbstractC0867w.t("Cannot remove group while inserting");
        }
        int i10 = this.f5656t;
        int i11 = this.f5645i;
        int iO = O(this.f5638b, e0(i10));
        int iT0 = T0();
        b1(this.f5658v);
        p225q.E e10 = this.f5660x;
        if (e10 != null) {
            while (V0.d(e10) && V0.e(e10) >= i10) {
                V0.f(e10);
            }
        }
        boolean zK0 = K0(i10, this.f5656t - i10);
        L0(iO, this.f5645i - iO, i10 - 1);
        this.f5656t = i10;
        this.f5645i = i11;
        this.f5651o -= iT0;
        return zK0;
    }

    public final void M0() {
        if (!(this.f5650n == 0)) {
            AbstractC0867w.t("Cannot reset when inserting");
        }
        H0();
        this.f5656t = 0;
        this.f5657u = X() - this.f5644h;
        this.f5645i = 0;
        this.f5646j = 0;
        this.f5651o = 0;
    }

    public final void P0(C0805b c0805b) {
        A(c0805b.e(this) - this.f5656t);
    }

    public final Object Q0(int i10, int i11, Object obj) {
        int iP = P(Y0(i10, i11));
        Object[] objArr = this.f5639c;
        Object obj2 = objArr[iP];
        objArr[iP] = obj;
        return obj2;
    }

    public final int R() {
        p225q.L l10;
        boolean z10 = this.f5650n > 0;
        int i10 = this.f5656t;
        int i11 = this.f5657u;
        int i12 = this.f5658v;
        int iE0 = e0(i12);
        int i13 = this.f5651o;
        int i14 = i10 - i12;
        int i15 = (iE0 * 5) + 1;
        boolean z11 = (this.f5638b[i15] & 1073741824) != 0;
        if (z10) {
            p225q.F f10 = this.f5655s;
            if (f10 != null && (l10 = (p225q.L) f10.b(i12)) != null) {
                Object[] objArr = l10.f41685a;
                int i16 = l10.f41686b;
                for (int i17 = 0; i17 < i16; i17++) {
                    G0(objArr[i17]);
                }
            }
            C1.w(this.f5638b, iE0, i14);
            C1.y(this.f5638b, iE0, i13);
            this.f5651o = this.f5654r.g() + (z11 ? 1 : i13);
            int iD0 = D0(this.f5638b, i12);
            this.f5658v = iD0;
            int iB0 = iD0 < 0 ? b0() : e0(iD0 + 1);
            int iO = iB0 >= 0 ? O(this.f5638b, iB0) : 0;
            this.f5645i = iO;
            this.f5646j = iO;
            return i13;
        }
        if (!(i10 == i11)) {
            AbstractC0867w.t("Expected to be at the end of a group");
        }
        int iO2 = C1.o(this.f5638b, iE0);
        int[] iArr = this.f5638b;
        int i18 = iArr[i15] & 67108863;
        C1.w(iArr, iE0, i14);
        C1.y(this.f5638b, iE0, i13);
        int iG = this.f5652p.g();
        N0();
        this.f5658v = iG;
        int iD1 = D0(this.f5638b, i12);
        int iG2 = this.f5654r.g();
        this.f5651o = iG2;
        if (iD1 == iG) {
            this.f5651o = iG2 + (z11 ? 0 : i13 - i18);
            return i13;
        }
        int i19 = i14 - iO2;
        int i20 = z11 ? 0 : i13 - i18;
        if (i19 != 0 || i20 != 0) {
            while (iD1 != 0 && iD1 != iG && (i20 != 0 || i19 != 0)) {
                int iE1 = e0(iD1);
                if (i19 != 0) {
                    C1.w(this.f5638b, iE1, C1.o(this.f5638b, iE1) + i19);
                }
                if (i20 != 0) {
                    int[] iArr2 = this.f5638b;
                    C1.y(iArr2, iE1, (iArr2[(iE1 * 5) + 1] & 67108863) + i20);
                }
                int[] iArr3 = this.f5638b;
                if ((iArr3[(iE1 * 5) + 1] & 1073741824) != 0) {
                    i20 = 0;
                }
                iD1 = D0(iArr3, iD1);
            }
        }
        this.f5651o += i20;
        return i13;
    }

    public final void R0(Object obj) {
        if (!(this.f5645i <= this.f5646j)) {
            AbstractC0867w.t("Writing to an invalid slot");
        }
        this.f5639c[P(this.f5645i - 1)] = obj;
    }

    public final void S() {
        if (!(this.f5650n > 0)) {
            S0.b("Unbalanced begin/end insert");
        }
        int i10 = this.f5650n - 1;
        this.f5650n = i10;
        if (i10 == 0) {
            if (!(this.f5654r.f5838b == this.f5652p.f5838b)) {
                AbstractC0867w.t("startGroup/endGroup mismatch while inserting");
            }
            N0();
        }
    }

    public final Object S0() {
        if (this.f5650n > 0) {
            n0(1, this.f5658v);
        }
        Object[] objArr = this.f5639c;
        int i10 = this.f5645i;
        this.f5645i = i10 + 1;
        return objArr[P(i10)];
    }

    public final void T(int i10) {
        boolean z10 = false;
        if (!(this.f5650n <= 0)) {
            AbstractC0867w.t("Cannot call ensureStarted() while inserting");
        }
        int i11 = this.f5658v;
        if (i11 != i10) {
            if (i10 >= i11 && i10 < this.f5657u) {
                z10 = true;
            }
            if (!z10) {
                AbstractC0867w.t("Started group at " + i10 + " must be a subgroup of the group at " + i11);
            }
            int i12 = this.f5656t;
            int i13 = this.f5645i;
            int i14 = this.f5646j;
            this.f5656t = i10;
            d1();
            this.f5656t = i12;
            this.f5645i = i13;
            this.f5646j = i14;
        }
    }

    public final int T0() {
        int iE0 = e0(this.f5656t);
        int iO = this.f5656t + C1.o(this.f5638b, iE0);
        this.f5656t = iO;
        this.f5645i = O(this.f5638b, e0(iO));
        int i10 = this.f5638b[(iE0 * 5) + 1];
        if ((1073741824 & i10) != 0) {
            return 1;
        }
        return i10 & 67108863;
    }

    public final void U(C0805b c0805b) {
        T(c0805b.e(this));
    }

    public final void U0() {
        int i10 = this.f5657u;
        this.f5656t = i10;
        this.f5645i = O(this.f5638b, e0(i10));
    }

    public final Object V0(int i10, int i11) {
        int iX0 = X0(this.f5638b, e0(i10));
        int iO = O(this.f5638b, e0(i10 + 1));
        int i12 = i11 + iX0;
        if (iX0 > i12 || i12 >= iO) {
            return InterfaceC0838m.f5942a.a();
        }
        return this.f5639c[P(i12)];
    }

    public final void W(int i10, Function2 function2) {
        int i11;
        int i12;
        C0805b c0805bA;
        int iC0 = C0(i10);
        int iB0 = b0();
        int iH0 = h0(i10) + i10;
        DefaultConstructorMarker defaultConstructorMarker = null;
        int i13 = i10;
        p225q.G gB = null;
        p225q.E e10 = null;
        while (i13 < iH0) {
            int iN = N(i13);
            int i14 = i13 + 1;
            int iN2 = N(i14);
            while (true) {
                i11 = 0;
                if (iN >= iN2) {
                    break;
                }
                Object obj = this.f5639c[P(iN)];
                if ((obj instanceof C0854r1) && (c0805bA = ((C0854r1) obj).a()) != null && c0805bA.b()) {
                    int iC = C(c0805bA);
                    if (gB == null) {
                        gB = AbstractC2872q.b();
                    }
                    if (e10 == null) {
                        e10 = new p225q.E(i11, 1, defaultConstructorMarker);
                    }
                    gB.g(iC);
                    e10.f(iC);
                    e10.f(iN);
                } else {
                    function2.w(Integer.valueOf(iN), obj);
                }
                iN++;
            }
            int iC1 = i14 < iB0 ? C0(i14) : -1;
            if (iC1 != i13) {
                while (true) {
                    if (e10 == null || gB == null || !gB.r(i13)) {
                        i12 = iB0;
                    } else {
                        int i15 = e10.f41776b;
                        int i16 = i15 / 2;
                        int i17 = i11;
                        int i18 = i17;
                        while (i18 < i16) {
                            int i19 = i18 * 2;
                            int i20 = iB0;
                            int iB = e10.b(i19);
                            if (iB == i13) {
                                int iB2 = e10.b(i19 + 1);
                                function2.w(Integer.valueOf(iB2), this.f5639c[P(iB2)]);
                            } else if (i19 != i17) {
                                int i21 = i17 + 1;
                                e10.l(i17, iB);
                                i17 += 2;
                                e10.l(i21, e10.b(i19 + 1));
                            } else {
                                i17 += 2;
                            }
                            i18++;
                            function2 = function2;
                            iB0 = i20;
                        }
                        i12 = iB0;
                        if (i17 != i15) {
                            e10.k(i17, i15);
                        }
                    }
                    if (i13 == i10 || iC0 == iC1) {
                        break;
                    }
                    i13 = iC0;
                    iB0 = i12;
                    i11 = 0;
                    iC0 = C0(iC0);
                    function2 = function2;
                }
            } else {
                i12 = iB0;
            }
            iC0 = iC1;
            i13 = i14;
            iB0 = i12;
            defaultConstructorMarker = null;
        }
    }

    public final Object W0(C0805b c0805b, int i10) {
        return V0(C(c0805b), i10);
    }

    public final boolean Y() {
        return this.f5659w;
    }

    public final int Y0(int i10, int i11) {
        int iX0 = X0(this.f5638b, e0(i10));
        int i12 = iX0 + i11;
        if (!(i12 >= iX0 && i12 < O(this.f5638b, e0(i10 + 1)))) {
            AbstractC0867w.t("Write to an invalid slot index " + i11 + " for group " + i10);
        }
        return i12;
    }

    public final int Z() {
        return this.f5656t;
    }

    public final int Z0(int i10) {
        return O(this.f5638b, e0(i10 + 1));
    }

    public final int a0() {
        return this.f5658v;
    }

    public final int a1(int i10) {
        return X0(this.f5638b, e0(i10));
    }

    public final int b0() {
        return X() - this.f5644h;
    }

    public final AbstractC0824h0 b1(int i10) {
        C0805b c0805bI1;
        HashMap map = this.f5641e;
        if (map == null || (c0805bI1 = i1(i10)) == null) {
            return null;
        }
        return (AbstractC0824h0) map.get(c0805bI1);
    }

    public final A1 c0() {
        return this.f5637a;
    }

    public final void c1(int i10, Object obj, Object obj2) {
        f1(i10, obj, false, obj2);
    }

    public final Object d0(int i10) {
        int iE0 = e0(i10);
        int[] iArr = this.f5638b;
        return (iArr[(iE0 * 5) + 1] & 268435456) != 0 ? this.f5639c[E(iArr, iE0)] : InterfaceC0838m.f5942a.a();
    }

    public final void d1() {
        if (!(this.f5650n == 0)) {
            AbstractC0867w.t("Key must be supplied when inserting");
        }
        InterfaceC0838m.a aVar = InterfaceC0838m.f5942a;
        f1(0, aVar.a(), false, aVar.a());
    }

    public final void e1(int i10, Object obj) {
        f1(i10, obj, false, InterfaceC0838m.f5942a.a());
    }

    public final int f0(int i10) {
        return this.f5638b[e0(i10) * 5];
    }

    public final Object g0(int i10) {
        int iE0 = e0(i10);
        int[] iArr = this.f5638b;
        if ((iArr[(iE0 * 5) + 1] & 536870912) != 0) {
            return this.f5639c[C1.r(iArr, iE0)];
        }
        return null;
    }

    public final void g1(int i10, Object obj) {
        f1(i10, obj, true, InterfaceC0838m.f5942a.a());
    }

    public final int h0(int i10) {
        return C1.o(this.f5638b, e0(i10));
    }

    public final void h1(int i10) {
        if (!(i10 > 0)) {
            AbstractC0867w.t("Check failed");
        }
        int i11 = this.f5658v;
        int iX0 = X0(this.f5638b, e0(i11));
        int iO = O(this.f5638b, e0(i11 + 1)) - i10;
        if (!(iO >= iX0)) {
            AbstractC0867w.t("Check failed");
        }
        L0(iO, i10, i11);
        int i12 = this.f5645i;
        if (i12 >= iX0) {
            this.f5645i = i12 - i10;
        }
    }

    public final int i0(int i10) {
        p225q.L l10;
        int iA1 = this.f5645i - a1(i10);
        p225q.F f10 = this.f5655s;
        return iA1 + ((f10 == null || (l10 = (p225q.L) f10.b(i10)) == null) ? 0 : l10.d());
    }

    public final C0805b i1(int i10) {
        if (i10 < 0 || i10 >= b0()) {
            return null;
        }
        return C1.n(this.f5640d, i10, b0());
    }

    public final boolean j0(int i10) {
        return k0(i10, this.f5656t);
    }

    public final Object j1(Object obj) {
        if (this.f5650n <= 0 || this.f5645i == this.f5647k) {
            return G0(obj);
        }
        p225q.F f10 = this.f5655s;
        DefaultConstructorMarker defaultConstructorMarker = null;
        int i10 = 1;
        int i11 = 0;
        if (f10 == null) {
            f10 = new p225q.F(i11, i10, defaultConstructorMarker);
        }
        this.f5655s = f10;
        int i12 = this.f5658v;
        Object objB = f10.b(i12);
        if (objB == null) {
            objB = new p225q.L(i11, i10, defaultConstructorMarker);
            f10.q(i12, objB);
        }
        ((p225q.L) objB).k(obj);
        return InterfaceC0838m.f5942a.a();
    }

    public final boolean k0(int i10, int i11) {
        int iB;
        int iX;
        if (i11 == this.f5658v) {
            iX = this.f5657u;
        } else if (i11 <= this.f5652p.f(0) && (iB = this.f5652p.b(i11)) >= 0) {
            iX = (X() - this.f5644h) - this.f5653q.d(iB);
        } else {
            int iH0 = h0(i11);
            iX = iH0 + i11;
        }
        return i10 > i11 && i10 < iX;
    }

    public final boolean l0(int i10) {
        int i11 = this.f5658v;
        if (i10 <= i11 || i10 >= this.f5657u) {
            return i11 == 0 && i10 == 0;
        }
        return true;
    }

    public final void l1(Object obj) {
        int iE0 = e0(this.f5656t);
        if (!((this.f5638b[(iE0 * 5) + 1] & 268435456) != 0)) {
            AbstractC0867w.t("Updating the data of a group that was not created with a data slot");
        }
        this.f5639c[P(E(this.f5638b, iE0))] = obj;
    }

    public final boolean o0() {
        int i10 = this.f5656t;
        return i10 < this.f5657u && (this.f5638b[(e0(i10) * 5) + 1] & 1073741824) != 0;
    }

    public final boolean p0(int i10) {
        return (this.f5638b[(e0(i10) * 5) + 1] & 1073741824) != 0;
    }

    public final void p1(C0805b c0805b, Object obj) {
        r1(c0805b.e(this), obj);
    }

    public final void q0(int i10) {
        int iE0 = e0(i10);
        int[] iArr = this.f5638b;
        int i11 = (iE0 * 5) + 1;
        if ((iArr[i11] & 134217728) != 0) {
            return;
        }
        C1.x(iArr, iE0, true);
        if ((this.f5638b[i11] & 67108864) != 0) {
            return;
        }
        m1(C0(i10));
    }

    public final void q1(Object obj) {
        r1(this.f5656t, obj);
    }

    public final void s1() {
        this.f5641e = this.f5637a.E();
        this.f5642f = this.f5637a.x();
    }

    public final List t0(A1 a10, int i10, boolean z10) {
        boolean z11 = false;
        if (!(this.f5650n > 0 ? true : z11)) {
            AbstractC0867w.t("Check failed");
        }
        if (i10 != 0 || this.f5656t != 0 || this.f5637a.z() != 0 || C1.o(a10.y(), i10) != a10.z()) {
            D1 d1L = a10.L();
            try {
                return f5635y.b(d1L, i10, this, true, true, z10);
            } finally {
                d1L.J(z11);
            }
        }
        int[] iArr = this.f5638b;
        Object[] objArr = this.f5639c;
        ArrayList arrayList = this.f5640d;
        HashMap map = this.f5641e;
        p225q.F f10 = this.f5642f;
        int[] iArrY = a10.y();
        int iZ = a10.z();
        Object[] objArrB = a10.B();
        int iC = a10.C();
        HashMap mapE = a10.E();
        p225q.F fX = a10.x();
        this.f5638b = iArrY;
        this.f5639c = objArrB;
        this.f5640d = a10.s();
        this.f5643g = iZ;
        this.f5644h = (iArrY.length / 5) - iZ;
        this.f5647k = iC;
        this.f5648l = objArrB.length - iC;
        this.f5649m = iZ;
        this.f5641e = mapE;
        this.f5642f = fX;
        a10.N(iArr, 0, objArr, 0, arrayList, map, f10);
        return this.f5640d;
    }

    public String toString() {
        return "SlotWriter(current = " + this.f5656t + " end=" + this.f5657u + " size = " + b0() + " gap=" + this.f5643g + '-' + (this.f5643g + this.f5644h) + ')';
    }

    public final void u0(int i10) {
        boolean z10 = true;
        if (!(this.f5650n == 0)) {
            AbstractC0867w.t("Cannot move a group while inserting");
        }
        if (!(i10 >= 0)) {
            AbstractC0867w.t("Parameter offset is out of bounds");
        }
        if (i10 == 0) {
            return;
        }
        int i11 = this.f5656t;
        int i12 = this.f5658v;
        int i13 = this.f5657u;
        int iO = i11;
        for (int i14 = i10; i14 > 0; i14--) {
            iO += C1.o(this.f5638b, e0(iO));
            if (!(iO <= i13)) {
                AbstractC0867w.t("Parameter offset is out of bounds");
            }
        }
        int iO2 = C1.o(this.f5638b, e0(iO));
        int iO3 = O(this.f5638b, e0(this.f5656t));
        int iO4 = O(this.f5638b, e0(iO));
        int i15 = iO + iO2;
        int iO5 = O(this.f5638b, e0(i15));
        int i16 = iO5 - iO4;
        n0(i16, Math.max(this.f5656t - 1, 0));
        m0(iO2);
        int[] iArr = this.f5638b;
        int iE0 = e0(i15) * 5;
        AbstractC1193n.j(iArr, iArr, e0(i11) * 5, iE0, (iO2 * 5) + iE0);
        if (i16 > 0) {
            Object[] objArr = this.f5639c;
            int iP = P(iO4 + i16);
            System.arraycopy(objArr, iP, objArr, iO3, P(iO5 + i16) - iP);
        }
        int i17 = iO4 + i16;
        int i18 = i17 - iO3;
        int i19 = this.f5647k;
        int i20 = this.f5648l;
        int length = this.f5639c.length;
        int i21 = this.f5649m;
        int i22 = i11 + iO2;
        int i23 = i11;
        while (i23 < i22) {
            boolean z11 = z10;
            int iE1 = e0(i23);
            int i24 = i23;
            int i25 = i18;
            o1(iArr, iE1, Q(O(iArr, iE1) - i18, i21 < iE1 ? 0 : i19, i20, length));
            i23 = i24 + 1;
            z10 = z11;
            i18 = i25;
        }
        s0(i15, i11, iO2);
        if (K0(i15, iO2)) {
            AbstractC0867w.t("Unexpectedly removed anchors");
        }
        V(i12, this.f5657u, i11);
        if (i16 > 0) {
            L0(i17, i16, i15 - 1);
        }
    }

    public final List w0(int i10, A1 a10, int i11) {
        if (!(this.f5650n <= 0 && h0(this.f5656t + i10) == 1)) {
            AbstractC0867w.t("Check failed");
        }
        int i12 = this.f5656t;
        int i13 = this.f5645i;
        int i14 = this.f5646j;
        A(i10);
        d1();
        F();
        D1 d1L = a10.L();
        try {
            List listC = a.c(f5635y, d1L, i11, this, false, true, false, 32, null);
            d1L.J(true);
            S();
            R();
            this.f5656t = i12;
            this.f5645i = i13;
            this.f5646j = i14;
            return listC;
        } catch (Throwable th) {
            d1L.J(false);
            throw th;
        }
    }

    public final Object y0(int i10) {
        int iE0 = e0(i10);
        int[] iArr = this.f5638b;
        if ((iArr[(iE0 * 5) + 1] & 1073741824) != 0) {
            return this.f5639c[P(B0(iArr, iE0))];
        }
        return null;
    }

    public final Object z0(C0805b c0805b) {
        return y0(c0805b.e(this));
    }
}
