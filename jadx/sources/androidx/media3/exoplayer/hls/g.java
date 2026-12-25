package androidx.media3.exoplayer.hls;

import D1.C0734p;
import D1.C0739v;
import D1.H;
import D1.I;
import D1.J;
import D1.X;
import G1.AbstractC0879a;
import G1.Y;
import I1.B;
import L1.M;
import M1.K1;
import Q1.t;
import Q1.u;
import S1.m;
import Z1.C;
import Z1.InterfaceC1600j;
import Z1.L;
import Z1.c0;
import Z1.d0;
import Z1.n0;
import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.exoplayer.C1849q0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p023b8.AbstractC1937u;
import p031c2.A;

/* JADX INFO: loaded from: classes.dex */
final class g implements C, m.b {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final InterfaceC1600j f24899B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final boolean f24900C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final int f24901D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final boolean f24902E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final K1 f24903F;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final long f24905H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private C.a f24906I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f24907J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private n0 f24908K;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private int f24912O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private d0 f24913P;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final R1.e f24914q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final m f24915r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final R1.d f24916s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final B f24917t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final u f24918u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final t.a f24919v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final p046d2.k f24920w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final L.a f24921x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final p046d2.b f24922y;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final l.b f24904G = new b();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final IdentityHashMap f24923z = new IdentityHashMap();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final R1.j f24898A = new R1.j();

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private l[] f24909L = new l[0];

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private l[] f24910M = new l[0];

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private int[][] f24911N = new int[0][];

    private class b implements l.b {
        private b() {
        }

        @Override // Z1.d0.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void g(l lVar) {
            g.this.f24906I.g(g.this);
        }

        @Override // androidx.media3.exoplayer.hls.l.b
        public void f() {
            if (g.n(g.this) > 0) {
                return;
            }
            int i10 = 0;
            for (l lVar : g.this.f24909L) {
                i10 += lVar.u().f19435a;
            }
            X[] xArr = new X[i10];
            int i11 = 0;
            for (l lVar2 : g.this.f24909L) {
                int i12 = lVar2.u().f19435a;
                int i13 = 0;
                while (i13 < i12) {
                    xArr[i11] = lVar2.u().b(i13);
                    i13++;
                    i11++;
                }
            }
            g.this.f24908K = new n0(xArr);
            g.this.f24906I.n(g.this);
        }

        @Override // androidx.media3.exoplayer.hls.l.b
        public void o(Uri uri) {
            g.this.f24915r.f(uri);
        }
    }

    public g(R1.e eVar, m mVar, R1.d dVar, B b10, p046d2.e eVar2, u uVar, t.a aVar, p046d2.k kVar, L.a aVar2, p046d2.b bVar, InterfaceC1600j interfaceC1600j, boolean z10, int i10, boolean z11, K1 k10, long j10) {
        this.f24914q = eVar;
        this.f24915r = mVar;
        this.f24916s = dVar;
        this.f24917t = b10;
        this.f24918u = uVar;
        this.f24919v = aVar;
        this.f24920w = kVar;
        this.f24921x = aVar2;
        this.f24922y = bVar;
        this.f24899B = interfaceC1600j;
        this.f24900C = z10;
        this.f24901D = i10;
        this.f24902E = z11;
        this.f24903F = k10;
        this.f24905H = j10;
        this.f24913P = interfaceC1600j.empty();
    }

    private static C0739v A(C0739v c0739v, C0739v c0739v2, boolean z10) {
        H h10;
        int i10;
        String str;
        String str2;
        List list;
        int i11;
        int i12;
        String str3;
        AbstractC1937u abstractC1937uF = AbstractC1937u.F();
        if (c0739v2 != null) {
            str2 = c0739v2.f3353k;
            h10 = c0739v2.f3354l;
            i11 = c0739v2.f3332G;
            i10 = c0739v2.f3347e;
            i12 = c0739v2.f3348f;
            str = c0739v2.f3346d;
            str3 = c0739v2.f3344b;
            list = c0739v2.f3345c;
        } else {
            String strW = Y.W(c0739v.f3353k, 1);
            h10 = c0739v.f3354l;
            if (z10) {
                i11 = c0739v.f3332G;
                i10 = c0739v.f3347e;
                i12 = c0739v.f3348f;
                str = c0739v.f3346d;
                str3 = c0739v.f3344b;
                str2 = strW;
                list = c0739v.f3345c;
            } else {
                i10 = 0;
                str = null;
                str2 = strW;
                list = abstractC1937uF;
                i11 = -1;
                i12 = 0;
                str3 = null;
            }
        }
        return new C0739v.b().j0(c0739v.f3343a).l0(str3).m0(list).W(c0739v.f3356n).y0(I.g(str2)).U(str2).r0(h10).S(z10 ? c0739v.f3350h : -1).t0(z10 ? c0739v.f3351i : -1).T(i11).A0(i10).w0(i12).n0(str).P();
    }

    private static Map B(List list) {
        ArrayList arrayList = new ArrayList(list);
        HashMap map = new HashMap();
        int i10 = 0;
        while (i10 < arrayList.size()) {
            C0734p c0734pF = (C0734p) list.get(i10);
            String str = c0734pF.f3278s;
            i10++;
            int i11 = i10;
            while (i11 < arrayList.size()) {
                C0734p c0734p = (C0734p) arrayList.get(i11);
                if (TextUtils.equals(c0734p.f3278s, str)) {
                    c0734pF = c0734pF.f(c0734p);
                    arrayList.remove(i11);
                } else {
                    i11++;
                }
            }
            map.put(str, c0734pF);
        }
        return map;
    }

    private static C0739v C(C0739v c0739v) {
        String strW = Y.W(c0739v.f3353k, 2);
        return new C0739v.b().j0(c0739v.f3343a).l0(c0739v.f3344b).m0(c0739v.f3345c).W(c0739v.f3356n).y0(I.g(strW)).U(strW).r0(c0739v.f3354l).S(c0739v.f3350h).t0(c0739v.f3351i).F0(c0739v.f3364v).h0(c0739v.f3365w).f0(c0739v.f3368z).A0(c0739v.f3347e).w0(c0739v.f3348f).P();
    }

    static /* synthetic */ int n(g gVar) {
        int i10 = gVar.f24907J - 1;
        gVar.f24907J = i10;
        return i10;
    }

    private void t(long j10, List list, List list2, List list3, Map map) {
        ArrayList arrayList = new ArrayList(list.size());
        ArrayList arrayList2 = new ArrayList(list.size());
        ArrayList arrayList3 = new ArrayList(list.size());
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < list.size(); i10++) {
            String str = ((S1.i.a) list.get(i10)).f15790d;
            if (hashSet.add(str)) {
                arrayList.clear();
                arrayList2.clear();
                arrayList3.clear();
                boolean z10 = true;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    if (Objects.equals(str, ((S1.i.a) list.get(i11)).f15790d)) {
                        S1.i.a aVar = (S1.i.a) list.get(i11);
                        arrayList3.add(Integer.valueOf(i11));
                        arrayList.add(aVar.f15787a);
                        arrayList2.add(aVar.f15788b);
                        z10 &= Y.V(aVar.f15788b.f3353k, 1) == 1;
                    }
                }
                String str2 = "audio:" + str;
                l lVarZ = z(str2, 1, (Uri[]) arrayList.toArray((Uri[]) Y.m(new Uri[0])), (C0739v[]) arrayList2.toArray(new C0739v[0]), null, Collections.EMPTY_LIST, map, j10);
                list3.add(p066e8.f.o(arrayList3));
                list2.add(lVarZ);
                if (this.f24900C && z10) {
                    lVarZ.h0(new X[]{new X(str2, (C0739v[]) arrayList2.toArray(new C0739v[0]))}, 0, new int[0]);
                }
            }
        }
    }

    private void w(S1.i iVar, long j10, List list, List list2, Map map) {
        int i10;
        boolean z10;
        boolean z11;
        int size = iVar.f15778e.size();
        int[] iArr = new int[size];
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < iVar.f15778e.size(); i13++) {
            C0739v c0739v = ((S1.i.b) iVar.f15778e.get(i13)).f15792b;
            if (c0739v.f3365w > 0 || Y.W(c0739v.f3353k, 2) != null) {
                iArr[i13] = 2;
                i11++;
            } else if (Y.W(c0739v.f3353k, 1) != null) {
                iArr[i13] = 1;
                i12++;
            } else {
                iArr[i13] = -1;
            }
        }
        if (i11 > 0) {
            i10 = i11;
            z11 = false;
            z10 = true;
        } else if (i12 < size) {
            i10 = size - i12;
            z10 = false;
            z11 = true;
        } else {
            i10 = size;
            z10 = false;
            z11 = false;
        }
        Uri[] uriArr = new Uri[i10];
        C0739v[] c0739vArr = new C0739v[i10];
        int[] iArr2 = new int[i10];
        int i14 = 0;
        for (int i15 = 0; i15 < iVar.f15778e.size(); i15++) {
            if ((!z10 || iArr[i15] == 2) && (!z11 || iArr[i15] != 1)) {
                S1.i.b bVar = (S1.i.b) iVar.f15778e.get(i15);
                uriArr[i14] = bVar.f15791a;
                c0739vArr[i14] = bVar.f15792b;
                iArr2[i14] = i15;
                i14++;
            }
        }
        String str = c0739vArr[0].f3353k;
        int iV = Y.V(str, 2);
        int iV2 = Y.V(str, 1);
        boolean z12 = (iV2 == 1 || (iV2 == 0 && iVar.f15780g.isEmpty())) && iV <= 1 && iV2 + iV > 0;
        l lVarZ = z("main", (z10 || iV2 <= 0) ? 0 : 1, uriArr, c0739vArr, iVar.f15783j, iVar.f15784k, map, j10);
        list.add(lVarZ);
        list2.add(iArr2);
        if (this.f24900C && z12) {
            ArrayList arrayList = new ArrayList();
            if (iV > 0) {
                C0739v[] c0739vArr2 = new C0739v[i10];
                for (int i16 = 0; i16 < i10; i16++) {
                    c0739vArr2[i16] = C(c0739vArr[i16]);
                }
                arrayList.add(new X("main", c0739vArr2));
                if (iV2 > 0 && (iVar.f15783j != null || iVar.f15780g.isEmpty())) {
                    arrayList.add(new X("main:audio", A(c0739vArr[0], iVar.f15783j, false)));
                }
                List list3 = iVar.f15784k;
                if (list3 != null) {
                    for (int i17 = 0; i17 < list3.size(); i17++) {
                        arrayList.add(new X("main:cc:" + i17, this.f24914q.d((C0739v) list3.get(i17))));
                    }
                }
            } else {
                C0739v[] c0739vArr3 = new C0739v[i10];
                for (int i18 = 0; i18 < i10; i18++) {
                    c0739vArr3[i18] = A(c0739vArr[i18], iVar.f15783j, true);
                }
                arrayList.add(new X("main", c0739vArr3));
            }
            X x10 = new X("main:id3", new C0739v.b().j0("ID3").y0("application/id3").P());
            arrayList.add(x10);
            lVarZ.h0((X[]) arrayList.toArray(new X[0]), 0, arrayList.indexOf(x10));
        }
    }

    private void x(long j10) {
        long j11;
        S1.i iVar = (S1.i) AbstractC0879a.e(this.f24915r.e());
        Map mapB = this.f24902E ? B(iVar.f15786m) : Collections.EMPTY_MAP;
        boolean zIsEmpty = iVar.f15778e.isEmpty();
        List list = iVar.f15780g;
        List list2 = iVar.f15781h;
        this.f24907J = 0;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (zIsEmpty) {
            j11 = j10;
        } else {
            w(iVar, j10, arrayList, arrayList2, mapB);
            arrayList = arrayList;
            j11 = j10;
        }
        t(j11, list, arrayList, arrayList2, mapB);
        this.f24912O = arrayList.size();
        y(j11, list2, arrayList, arrayList2, mapB);
        this.f24909L = (l[]) arrayList.toArray(new l[0]);
        this.f24911N = (int[][]) arrayList2.toArray(new int[0][]);
        this.f24907J = this.f24909L.length;
        for (int i10 = 0; i10 < this.f24912O; i10++) {
            this.f24909L[i10].q0(true);
        }
        for (l lVar : this.f24909L) {
            lVar.D();
        }
        this.f24910M = this.f24909L;
    }

    private void y(long j10, List list, List list2, List list3, Map map) {
        List list4 = list;
        ArrayList arrayList = new ArrayList(list4.size());
        ArrayList arrayList2 = new ArrayList(list4.size());
        ArrayList arrayList3 = new ArrayList(list4.size());
        HashSet hashSet = new HashSet();
        int i10 = 0;
        int i11 = 0;
        while (i11 < list4.size()) {
            String str = ((S1.i.a) list4.get(i11)).f15790d;
            if (hashSet.add(str)) {
                arrayList.clear();
                arrayList2.clear();
                arrayList3.clear();
                for (int i12 = i10; i12 < list4.size(); i12++) {
                    if (Objects.equals(str, ((S1.i.a) list4.get(i12)).f15790d)) {
                        S1.i.a aVar = (S1.i.a) list4.get(i12);
                        arrayList3.add(Integer.valueOf(i12));
                        arrayList.add(aVar.f15787a);
                        arrayList2.add(aVar.f15788b);
                    }
                }
                String str2 = "subtitle:" + str;
                C0739v[] c0739vArr = (C0739v[]) arrayList2.toArray(new C0739v[i10]);
                l lVarZ = z(str2, 3, (Uri[]) arrayList.toArray((Uri[]) Y.m(new Uri[i10])), c0739vArr, null, AbstractC1937u.F(), map, j10);
                list3.add(p066e8.f.o(arrayList3));
                list2.add(lVarZ);
                int length = c0739vArr.length;
                C0739v[] c0739vArr2 = new C0739v[length];
                for (int i13 = i10; i13 < length; i13++) {
                    c0739vArr2[i13] = this.f24914q.d(c0739vArr[i13]);
                }
                i10 = 0;
                lVarZ.h0(new X[]{new X(str2, c0739vArr2)}, 0, new int[0]);
            }
            i11++;
            list4 = list;
        }
    }

    private l z(String str, int i10, Uri[] uriArr, C0739v[] c0739vArr, C0739v c0739v, List list, Map map, long j10) {
        return new l(str, i10, this.f24904G, new c(this.f24914q, this.f24915r, uriArr, c0739vArr, this.f24916s, this.f24917t, this.f24898A, this.f24905H, list, this.f24903F, null), map, this.f24922y, j10, c0739v, this.f24918u, this.f24919v, this.f24920w, this.f24921x, this.f24901D);
    }

    public void D() {
        this.f24915r.c(this);
        for (l lVar : this.f24909L) {
            lVar.j0();
        }
        this.f24906I = null;
    }

    @Override // Z1.C, Z1.d0
    public boolean a(C1849q0 c1849q0) {
        if (this.f24908K != null) {
            return this.f24913P.a(c1849q0);
        }
        for (l lVar : this.f24909L) {
            lVar.D();
        }
        return false;
    }

    @Override // S1.m.b
    public void b() {
        for (l lVar : this.f24909L) {
            lVar.f0();
        }
        this.f24906I.g(this);
    }

    @Override // Z1.C, Z1.d0
    public long c() {
        return this.f24913P.c();
    }

    @Override // Z1.C, Z1.d0
    public boolean d() {
        return this.f24913P.d();
    }

    @Override // Z1.C
    public long e(long j10, M m10) {
        for (l lVar : this.f24910M) {
            if (lVar.T()) {
                return lVar.e(j10, m10);
            }
        }
        return j10;
    }

    @Override // S1.m.b
    public boolean f(Uri uri, d2.k.c cVar, boolean z10) {
        boolean zE0 = true;
        for (l lVar : this.f24909L) {
            zE0 &= lVar.e0(uri, cVar, z10);
        }
        this.f24906I.g(this);
        return zE0;
    }

    @Override // Z1.C, Z1.d0
    public long h() {
        return this.f24913P.h();
    }

    @Override // Z1.C, Z1.d0
    public void i(long j10) {
        this.f24913P.i(j10);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00d8  */
    @Override // Z1.C
    public long j(A[] aArr, boolean[] zArr, c0[] c0VarArr, boolean[] zArr2, long j10) {
        int[] iArr = new int[aArr.length];
        int[] iArr2 = new int[aArr.length];
        for (int i10 = 0; i10 < aArr.length; i10++) {
            c0 c0Var = c0VarArr[i10];
            iArr[i10] = c0Var == null ? -1 : ((Integer) this.f24923z.get(c0Var)).intValue();
            iArr2[i10] = -1;
            A a10 = aArr[i10];
            if (a10 != null) {
                X xL = a10.l();
                int i11 = 0;
                while (true) {
                    l[] lVarArr = this.f24909L;
                    if (i11 >= lVarArr.length) {
                        break;
                    }
                    if (lVarArr[i11].u().d(xL) != -1) {
                        iArr2[i10] = i11;
                        break;
                    }
                    i11++;
                }
            }
        }
        this.f24923z.clear();
        int length = aArr.length;
        c0[] c0VarArr2 = new c0[length];
        c0[] c0VarArr3 = new c0[aArr.length];
        A[] aArr2 = new A[aArr.length];
        l[] lVarArr2 = new l[this.f24909L.length];
        int i12 = 0;
        int i13 = 0;
        boolean z10 = false;
        while (i12 < this.f24909L.length) {
            for (int i14 = 0; i14 < aArr.length; i14++) {
                A a11 = null;
                c0VarArr3[i14] = iArr[i14] == i12 ? c0VarArr[i14] : null;
                if (iArr2[i14] == i12) {
                    a11 = aArr[i14];
                }
                aArr2[i14] = a11;
            }
            l lVar = this.f24909L[i12];
            int[] iArr3 = iArr;
            int i15 = i12;
            int i16 = i13;
            boolean zN0 = lVar.n0(aArr2, zArr, c0VarArr3, zArr2, j10, z10);
            boolean z11 = false;
            for (int i17 = 0; i17 < aArr.length; i17++) {
                c0 c0Var2 = c0VarArr3[i17];
                if (iArr2[i17] == i15) {
                    AbstractC0879a.e(c0Var2);
                    c0VarArr2[i17] = c0Var2;
                    this.f24923z.put(c0Var2, Integer.valueOf(i15));
                    z11 = true;
                } else if (iArr3[i17] == i15) {
                    AbstractC0879a.g(c0Var2 == null);
                }
            }
            if (z11) {
                lVarArr2[i16] = lVar;
                i13 = i16 + 1;
                if (i16 == 0) {
                    lVar.q0(true);
                    if (zN0) {
                        this.f24898A.b();
                        z10 = true;
                    } else {
                        l[] lVarArr3 = this.f24910M;
                        if (lVarArr3.length == 0 || lVar != lVarArr3[0]) {
                            this.f24898A.b();
                            z10 = true;
                        }
                    }
                } else {
                    lVar.q0(i15 < this.f24912O);
                }
            } else {
                i13 = i16;
            }
            i12 = i15 + 1;
            iArr = iArr3;
        }
        System.arraycopy(c0VarArr2, 0, c0VarArr, 0, length);
        l[] lVarArr4 = (l[]) Y.a1(lVarArr2, i13);
        this.f24910M = lVarArr4;
        AbstractC1937u abstractC1937uB = AbstractC1937u.B(lVarArr4);
        this.f24913P = this.f24899B.a(abstractC1937uB, p023b8.A.k(abstractC1937uB, new p009a8.e() { // from class: androidx.media3.exoplayer.hls.f
            @Override // p009a8.e
            public final Object apply(Object obj) {
                return ((l) obj).u().c();
            }
        }));
        return j10;
    }

    @Override // Z1.C
    public long k(long j10) {
        l[] lVarArr = this.f24910M;
        if (lVarArr.length > 0) {
            boolean zM0 = lVarArr[0].m0(j10, false);
            int i10 = 1;
            while (true) {
                l[] lVarArr2 = this.f24910M;
                if (i10 >= lVarArr2.length) {
                    break;
                }
                lVarArr2[i10].m0(j10, zM0);
                i10++;
            }
            if (zM0) {
                this.f24898A.b();
            }
        }
        return j10;
    }

    @Override // Z1.C
    public long l() {
        return -9223372036854775807L;
    }

    @Override // Z1.C
    public void m(C.a aVar, long j10) {
        this.f24906I = aVar;
        this.f24915r.i(this);
        x(j10);
    }

    @Override // Z1.C
    public void q() throws J {
        for (l lVar : this.f24909L) {
            lVar.q();
        }
    }

    @Override // Z1.C
    public n0 u() {
        return (n0) AbstractC0879a.e(this.f24908K);
    }

    @Override // Z1.C
    public void v(long j10, boolean z10) {
        for (l lVar : this.f24910M) {
            lVar.v(j10, z10);
        }
    }
}
