package androidx.media3.exoplayer.dash;

import D1.C0739v;
import D1.X;
import G1.Y;
import I1.B;
import L1.M;
import M1.K1;
import P1.g;
import P1.j;
import Q1.t;
import Q1.u;
import Z1.C;
import Z1.C1608s;
import Z1.InterfaceC1600j;
import Z1.L;
import Z1.c0;
import Z1.d0;
import Z1.n0;
import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.exoplayer.C1849q0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p003a2.h;
import p023b8.AbstractC1937u;
import p031c2.A;
import p046d2.k;
import p046d2.n;

/* JADX INFO: loaded from: classes.dex */
final class c implements C, d0.a, h.b {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private static final Pattern f24659Q = Pattern.compile("CC([1-4])=(.+)");

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private static final Pattern f24660R = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final a[] f24661A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final InterfaceC1600j f24662B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final f f24663C;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final L.a f24665E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final t.a f24666F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final K1 f24667G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private C.a f24668H;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private d0 f24671K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private P1.c f24672L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f24673M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private List f24674N;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private long f24676P;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f24677q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final androidx.media3.exoplayer.dash.a.InterfaceC0337a f24678r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final B f24679s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final u f24680t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final k f24681u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final O1.b f24682v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final long f24683w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final n f24684x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final p046d2.b f24685y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final n0 f24686z;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private boolean f24675O = true;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private h[] f24669I = I(0);

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private e[] f24670J = new e[0];

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final IdentityHashMap f24664D = new IdentityHashMap();

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f24687a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f24688b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f24689c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f24690d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f24691e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f24692f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f24693g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final AbstractC1937u f24694h;

        private a(int i10, int i11, int[] iArr, int i12, int i13, int i14, int i15, AbstractC1937u abstractC1937u) {
            this.f24688b = i10;
            this.f24687a = iArr;
            this.f24689c = i11;
            this.f24691e = i12;
            this.f24692f = i13;
            this.f24693g = i14;
            this.f24690d = i15;
            this.f24694h = abstractC1937u;
        }

        public static a a(int[] iArr, int i10, AbstractC1937u abstractC1937u) {
            return new a(3, 1, iArr, i10, -1, -1, -1, abstractC1937u);
        }

        public static a b(int[] iArr, int i10) {
            return new a(5, 1, iArr, i10, -1, -1, -1, AbstractC1937u.F());
        }

        public static a c(int i10) {
            return new a(5, 2, new int[0], -1, -1, -1, i10, AbstractC1937u.F());
        }

        public static a d(int i10, int[] iArr, int i11, int i12, int i13) {
            return new a(i10, 0, iArr, i11, i12, i13, -1, AbstractC1937u.F());
        }
    }

    public c(int i10, P1.c cVar, O1.b bVar, int i11, androidx.media3.exoplayer.dash.a.InterfaceC0337a interfaceC0337a, B b10, p046d2.e eVar, u uVar, t.a aVar, k kVar, L.a aVar2, long j10, n nVar, p046d2.b bVar2, InterfaceC1600j interfaceC1600j, f.b bVar3, K1 k10) {
        this.f24677q = i10;
        this.f24672L = cVar;
        this.f24682v = bVar;
        this.f24673M = i11;
        this.f24678r = interfaceC0337a;
        this.f24679s = b10;
        this.f24680t = uVar;
        this.f24666F = aVar;
        this.f24681u = kVar;
        this.f24665E = aVar2;
        this.f24683w = j10;
        this.f24684x = nVar;
        this.f24685y = bVar2;
        this.f24662B = interfaceC1600j;
        this.f24667G = k10;
        this.f24663C = new f(cVar, bVar3, bVar2);
        this.f24671K = interfaceC1600j.empty();
        g gVarD = cVar.d(i11);
        List list = gVarD.f12686d;
        this.f24674N = list;
        Pair pairW = w(uVar, interfaceC0337a, gVarD.f12685c, list);
        this.f24686z = (n0) pairW.first;
        this.f24661A = (a[]) pairW.second;
    }

    private static P1.e A(List list) {
        return z(list, "http://dashif.org/guidelines/trickmode");
    }

    private static C0739v[] B(List list, int[] iArr) {
        for (int i10 : iArr) {
            P1.a aVar = (P1.a) list.get(i10);
            List list2 = ((P1.a) list.get(i10)).f12640d;
            for (int i11 = 0; i11 < list2.size(); i11++) {
                P1.e eVar = (P1.e) list2.get(i11);
                if ("urn:scte:dash:cc:cea-608:2015".equals(eVar.f12675a)) {
                    return K(eVar, f24659Q, new C0739v.b().y0("application/cea-608").j0(aVar.f12637a + ":cea608").P());
                }
                if ("urn:scte:dash:cc:cea-708:2015".equals(eVar.f12675a)) {
                    return K(eVar, f24660R, new C0739v.b().y0("application/cea-708").j0(aVar.f12637a + ":cea708").P());
                }
            }
        }
        return new C0739v[0];
    }

    private static int[][] C(List list) {
        P1.e eVarY;
        Integer num;
        int size = list.size();
        HashMap mapE = p023b8.C.e(size);
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i10 = 0; i10 < size; i10++) {
            mapE.put(Long.valueOf(((P1.a) list.get(i10)).f12637a), Integer.valueOf(i10));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i10));
            arrayList.add(arrayList2);
            sparseArray.put(i10, arrayList2);
        }
        for (int i11 = 0; i11 < size; i11++) {
            P1.a aVar = (P1.a) list.get(i11);
            P1.e eVarA = A(aVar.f12641e);
            if (eVarA == null) {
                eVarA = A(aVar.f12642f);
            }
            int iIntValue = (eVarA == null || (num = (Integer) mapE.get(Long.valueOf(Long.parseLong(eVarA.f12676b)))) == null || !x(aVar, (P1.a) list.get(num.intValue()))) ? i11 : num.intValue();
            if (iIntValue == i11 && (eVarY = y(aVar.f12642f)) != null) {
                for (String str : Y.t1(eVarY.f12676b, ",")) {
                    Integer num2 = (Integer) mapE.get(Long.valueOf(Long.parseLong(str)));
                    if (num2 != null && x(aVar, (P1.a) list.get(num2.intValue()))) {
                        iIntValue = Math.min(iIntValue, num2.intValue());
                    }
                }
            }
            if (iIntValue != i11) {
                List list2 = (List) sparseArray.get(i11);
                List list3 = (List) sparseArray.get(iIntValue);
                list3.addAll(list2);
                sparseArray.put(i11, list3);
                arrayList.remove(list2);
            }
        }
        int size2 = arrayList.size();
        int[][] iArr = new int[size2][];
        for (int i12 = 0; i12 < size2; i12++) {
            int[] iArrO = p066e8.f.o((Collection) arrayList.get(i12));
            iArr[i12] = iArrO;
            Arrays.sort(iArrO);
        }
        return iArr;
    }

    private int D(int i10, int[] iArr) {
        int i11 = iArr[i10];
        if (i11 == -1) {
            return -1;
        }
        int i12 = this.f24661A[i11].f24691e;
        for (int i13 = 0; i13 < iArr.length; i13++) {
            int i14 = iArr[i13];
            if (i14 == i12 && this.f24661A[i14].f24689c == 0) {
                return i13;
            }
        }
        return -1;
    }

    private int[] E(A[] aArr) {
        int[] iArr = new int[aArr.length];
        for (int i10 = 0; i10 < aArr.length; i10++) {
            A a10 = aArr[i10];
            if (a10 != null) {
                iArr[i10] = this.f24686z.d(a10.l());
            } else {
                iArr[i10] = -1;
            }
        }
        return iArr;
    }

    private static boolean F(List list, int[] iArr) {
        for (int i10 : iArr) {
            List list2 = ((P1.a) list.get(i10)).f12639c;
            for (int i11 = 0; i11 < list2.size(); i11++) {
                if (!((j) list2.get(i11)).f12701e.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    private static int G(int i10, List list, int[][] iArr, boolean[] zArr, C0739v[][] c0739vArr) {
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            if (F(list, iArr[i12])) {
                zArr[i12] = true;
                i11++;
            }
            C0739v[] c0739vArrB = B(list, iArr[i12]);
            c0739vArr[i12] = c0739vArrB;
            if (c0739vArrB.length != 0) {
                i11++;
            }
        }
        return i11;
    }

    private static void H(androidx.media3.exoplayer.dash.a.InterfaceC0337a interfaceC0337a, C0739v[] c0739vArr) {
        for (int i10 = 0; i10 < c0739vArr.length; i10++) {
            c0739vArr[i10] = interfaceC0337a.d(c0739vArr[i10]);
        }
    }

    private static h[] I(int i10) {
        return new h[i10];
    }

    private static C0739v[] K(P1.e eVar, Pattern pattern, C0739v c0739v) {
        String str = eVar.f12676b;
        if (str == null) {
            return new C0739v[]{c0739v};
        }
        String[] strArrT1 = Y.t1(str, ";");
        C0739v[] c0739vArr = new C0739v[strArrT1.length];
        for (int i10 = 0; i10 < strArrT1.length; i10++) {
            Matcher matcher = pattern.matcher(strArrT1[i10]);
            if (!matcher.matches()) {
                return new C0739v[]{c0739v};
            }
            int i11 = Integer.parseInt(matcher.group(1));
            c0739vArr[i10] = c0739v.b().j0(c0739v.f3343a + ":" + i11).Q(i11).n0(matcher.group(2)).P();
        }
        return c0739vArr;
    }

    private void M(A[] aArr, boolean[] zArr, c0[] c0VarArr) {
        for (int i10 = 0; i10 < aArr.length; i10++) {
            if (aArr[i10] == null || !zArr[i10]) {
                c0 c0Var = c0VarArr[i10];
                if (c0Var instanceof h) {
                    ((h) c0Var).U(this);
                } else if (c0Var instanceof h.a) {
                    ((h.a) c0Var).c();
                }
                c0VarArr[i10] = null;
            }
        }
    }

    private void N(A[] aArr, c0[] c0VarArr, int[] iArr) {
        boolean z10;
        for (int i10 = 0; i10 < aArr.length; i10++) {
            c0 c0Var = c0VarArr[i10];
            if ((c0Var instanceof C1608s) || (c0Var instanceof h.a)) {
                int iD = D(i10, iArr);
                if (iD == -1) {
                    z10 = c0VarArr[i10] instanceof C1608s;
                } else {
                    c0 c0Var2 = c0VarArr[i10];
                    z10 = (c0Var2 instanceof h.a) && ((h.a) c0Var2).f19866q == c0VarArr[iD];
                }
                if (!z10) {
                    c0 c0Var3 = c0VarArr[i10];
                    if (c0Var3 instanceof h.a) {
                        ((h.a) c0Var3).c();
                    }
                    c0VarArr[i10] = null;
                }
            }
        }
    }

    private void O(A[] aArr, c0[] c0VarArr, boolean[] zArr, long j10, int[] iArr) {
        for (int i10 = 0; i10 < aArr.length; i10++) {
            A a10 = aArr[i10];
            if (a10 != null) {
                c0 c0Var = c0VarArr[i10];
                if (c0Var == null) {
                    zArr[i10] = true;
                    a aVar = this.f24661A[iArr[i10]];
                    int i11 = aVar.f24689c;
                    if (i11 == 0) {
                        c0VarArr[i10] = t(aVar, a10, j10);
                    } else if (i11 == 2) {
                        c0VarArr[i10] = new e((P1.f) this.f24674N.get(aVar.f24690d), a10.l().c(0), this.f24672L.f12650d);
                    }
                } else if (c0Var instanceof h) {
                    ((androidx.media3.exoplayer.dash.a) ((h) c0Var).H()).c(a10);
                }
            }
        }
        for (int i12 = 0; i12 < aArr.length; i12++) {
            if (c0VarArr[i12] == null && aArr[i12] != null) {
                a aVar2 = this.f24661A[iArr[i12]];
                if (aVar2.f24689c == 1) {
                    int iD = D(i12, iArr);
                    if (iD == -1) {
                        c0VarArr[i12] = new C1608s();
                    } else {
                        c0VarArr[i12] = ((h) c0VarArr[iD]).X(j10, aVar2.f24688b);
                    }
                }
            }
        }
    }

    private static void r(List list, X[] xArr, a[] aVarArr, int i10) {
        int i11 = 0;
        while (i11 < list.size()) {
            P1.f fVar = (P1.f) list.get(i11);
            xArr[i10] = new X(fVar.a() + ":" + i11, new C0739v.b().j0(fVar.a()).y0("application/x-emsg").P());
            aVarArr[i10] = a.c(i11);
            i11++;
            i10++;
        }
    }

    private static int s(u uVar, androidx.media3.exoplayer.dash.a.InterfaceC0337a interfaceC0337a, List list, int[][] iArr, int i10, boolean[] zArr, C0739v[][] c0739vArr, X[] xArr, a[] aVarArr) {
        int i11;
        int i12;
        int i13 = 0;
        int i14 = 0;
        while (i13 < i10) {
            int[] iArr2 = iArr[i13];
            ArrayList arrayList = new ArrayList();
            for (int i15 : iArr2) {
                arrayList.addAll(((P1.a) list.get(i15)).f12639c);
            }
            int size = arrayList.size();
            C0739v[] c0739vArr2 = new C0739v[size];
            for (int i16 = 0; i16 < size; i16++) {
                C0739v c0739v = ((j) arrayList.get(i16)).f12698b;
                c0739vArr2[i16] = c0739v.b().X(uVar.b(c0739v)).P();
            }
            P1.a aVar = (P1.a) list.get(iArr2[0]);
            long j10 = aVar.f12637a;
            String string = j10 != -1 ? Long.toString(j10) : "unset:" + i13;
            int i17 = i14 + 1;
            if (zArr[i13]) {
                i11 = i14 + 2;
            } else {
                i11 = i17;
                i17 = -1;
            }
            if (c0739vArr[i13].length != 0) {
                i12 = i11 + 1;
            } else {
                i12 = i11;
                i11 = -1;
            }
            H(interfaceC0337a, c0739vArr2);
            xArr[i14] = new X(string, c0739vArr2);
            aVarArr[i14] = a.d(aVar.f12638b, iArr2, i14, i17, i11);
            if (i17 != -1) {
                String str = string + ":emsg";
                xArr[i17] = new X(str, new C0739v.b().j0(str).y0("application/x-emsg").P());
                aVarArr[i17] = a.b(iArr2, i14);
            }
            if (i11 != -1) {
                aVarArr[i11] = a.a(iArr2, i14, AbstractC1937u.B(c0739vArr[i13]));
                H(interfaceC0337a, c0739vArr[i13]);
                xArr[i11] = new X(string + ":cc", c0739vArr[i13]);
            }
            i13++;
            i14 = i12;
        }
        return i14;
    }

    private h t(a aVar, A a10, long j10) {
        int i10;
        X xB;
        int i11;
        int i12 = aVar.f24692f;
        boolean z10 = i12 != -1;
        f.c cVarK = null;
        if (z10) {
            xB = this.f24686z.b(i12);
            i10 = 1;
        } else {
            i10 = 0;
            xB = null;
        }
        int i13 = aVar.f24693g;
        AbstractC1937u abstractC1937uF = i13 != -1 ? this.f24661A[i13].f24694h : AbstractC1937u.F();
        int size = i10 + abstractC1937uF.size();
        C0739v[] c0739vArr = new C0739v[size];
        int[] iArr = new int[size];
        if (z10) {
            c0739vArr[0] = xB.c(0);
            iArr[0] = 5;
            i11 = 1;
        } else {
            i11 = 0;
        }
        ArrayList arrayList = new ArrayList();
        for (int i14 = 0; i14 < abstractC1937uF.size(); i14++) {
            C0739v c0739v = (C0739v) abstractC1937uF.get(i14);
            c0739vArr[i11] = c0739v;
            iArr[i11] = 3;
            arrayList.add(c0739v);
            i11++;
        }
        if (this.f24672L.f12650d && z10) {
            cVarK = this.f24663C.k();
        }
        f.c cVar = cVarK;
        h hVar = new h(aVar.f24688b, iArr, c0739vArr, this.f24678r.e(this.f24684x, this.f24672L, this.f24682v, this.f24673M, aVar.f24687a, a10, aVar.f24688b, this.f24683w, z10, arrayList, cVar, this.f24679s, this.f24667G, null), this, this.f24685y, j10, this.f24680t, this.f24666F, this.f24681u, this.f24665E, this.f24675O, null);
        synchronized (this) {
            this.f24664D.put(hVar, cVar);
        }
        return hVar;
    }

    private static Pair w(u uVar, androidx.media3.exoplayer.dash.a.InterfaceC0337a interfaceC0337a, List list, List list2) {
        int[][] iArrC = C(list);
        int length = iArrC.length;
        boolean[] zArr = new boolean[length];
        C0739v[][] c0739vArr = new C0739v[length][];
        int iG = G(length, list, iArrC, zArr, c0739vArr) + length + list2.size();
        X[] xArr = new X[iG];
        a[] aVarArr = new a[iG];
        r(list2, xArr, aVarArr, s(uVar, interfaceC0337a, list, iArrC, length, zArr, c0739vArr, xArr, aVarArr));
        return Pair.create(new n0(xArr), aVarArr);
    }

    private static boolean x(P1.a aVar, P1.a aVar2) {
        if (aVar.f12638b != aVar2.f12638b) {
            return false;
        }
        if (aVar.f12639c.isEmpty() || aVar2.f12639c.isEmpty()) {
            return true;
        }
        C0739v c0739v = ((j) aVar.f12639c.get(0)).f12698b;
        C0739v c0739v2 = ((j) aVar2.f12639c.get(0)).f12698b;
        return Objects.equals(c0739v.f3346d, c0739v2.f3346d) && (c0739v.f3348f & (-16385)) == (c0739v2.f3348f & (-16385));
    }

    private static P1.e y(List list) {
        return z(list, "urn:mpeg:dash:adaptation-set-switching:2016");
    }

    private static P1.e z(List list, String str) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            P1.e eVar = (P1.e) list.get(i10);
            if (str.equals(eVar.f12675a)) {
                return eVar;
            }
        }
        return null;
    }

    @Override // Z1.d0.a
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void g(h hVar) {
        this.f24668H.g(this);
    }

    public void L() {
        this.f24663C.o();
        for (h hVar : this.f24669I) {
            hVar.U(this);
        }
        this.f24668H = null;
    }

    public void P(P1.c cVar, int i10) {
        this.f24672L = cVar;
        this.f24673M = i10;
        this.f24663C.q(cVar);
        h[] hVarArr = this.f24669I;
        if (hVarArr != null) {
            for (h hVar : hVarArr) {
                ((androidx.media3.exoplayer.dash.a) hVar.H()).h(cVar, i10);
            }
            this.f24668H.g(this);
        }
        this.f24674N = cVar.d(i10).f12686d;
        for (e eVar : this.f24670J) {
            for (P1.f fVar : this.f24674N) {
                if (fVar.a().equals(eVar.a())) {
                    eVar.d(fVar, cVar.f12650d && i10 == cVar.e() - 1);
                    break;
                }
            }
        }
    }

    @Override // Z1.C, Z1.d0
    public boolean a(C1849q0 c1849q0) {
        return this.f24671K.a(c1849q0);
    }

    @Override // a2.h.b
    public synchronized void b(h hVar) {
        f.c cVar = (f.c) this.f24664D.remove(hVar);
        if (cVar != null) {
            cVar.o();
        }
    }

    @Override // Z1.C, Z1.d0
    public long c() {
        return this.f24671K.c();
    }

    @Override // Z1.C, Z1.d0
    public boolean d() {
        return this.f24671K.d();
    }

    @Override // Z1.C
    public long e(long j10, M m10) {
        for (h hVar : this.f24669I) {
            if (hVar.f19856q == 2) {
                return hVar.e(j10, m10);
            }
        }
        return j10;
    }

    @Override // Z1.C, Z1.d0
    public long h() {
        return this.f24671K.h();
    }

    @Override // Z1.C, Z1.d0
    public void i(long j10) {
        for (h hVar : this.f24669I) {
            if (!hVar.d()) {
                hVar.G(this.f24672L.g(this.f24673M));
            }
        }
        this.f24671K.i(j10);
    }

    @Override // Z1.C
    public long j(A[] aArr, boolean[] zArr, c0[] c0VarArr, boolean[] zArr2, long j10) {
        int[] iArrE = E(aArr);
        M(aArr, zArr, c0VarArr);
        N(aArr, c0VarArr, iArrE);
        O(aArr, c0VarArr, zArr2, j10, iArrE);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (c0 c0Var : c0VarArr) {
            if (c0Var instanceof h) {
                arrayList.add((h) c0Var);
            } else if (c0Var instanceof e) {
                arrayList2.add((e) c0Var);
            }
        }
        h[] hVarArrI = I(arrayList.size());
        this.f24669I = hVarArrI;
        arrayList.toArray(hVarArrI);
        e[] eVarArr = new e[arrayList2.size()];
        this.f24670J = eVarArr;
        arrayList2.toArray(eVarArr);
        this.f24671K = this.f24662B.a(arrayList, p023b8.A.k(arrayList, new p009a8.e() { // from class: androidx.media3.exoplayer.dash.b
            @Override // p009a8.e
            public final Object apply(Object obj) {
                return AbstractC1937u.G(Integer.valueOf(((h) obj).f19856q));
            }
        }));
        if (this.f24675O) {
            this.f24675O = false;
            this.f24676P = j10;
        }
        return j10;
    }

    @Override // Z1.C
    public long k(long j10) throws Throwable {
        for (h hVar : this.f24669I) {
            hVar.W(j10);
        }
        for (e eVar : this.f24670J) {
            eVar.c(j10);
        }
        return j10;
    }

    @Override // Z1.C
    public long l() {
        for (h hVar : this.f24669I) {
            if (hVar.C()) {
                return this.f24676P;
            }
        }
        return -9223372036854775807L;
    }

    @Override // Z1.C
    public void m(C.a aVar, long j10) {
        this.f24668H = aVar;
        aVar.n(this);
    }

    @Override // Z1.C
    public void q() {
        this.f24684x.b();
    }

    @Override // Z1.C
    public n0 u() {
        return this.f24686z;
    }

    @Override // Z1.C
    public void v(long j10, boolean z10) {
        for (h hVar : this.f24669I) {
            hVar.v(j10, z10);
        }
    }
}
