package Z1;

import D1.C0739v;
import G1.AbstractC0879a;
import androidx.media3.exoplayer.C1849q0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;

/* JADX INFO: loaded from: classes.dex */
final class O implements C, C.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C[] f19127q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean[] f19128r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final InterfaceC1600j f19130t;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private C.a f19133w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private n0 f19134x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private d0 f19136z;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final ArrayList f19131u = new ArrayList();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final HashMap f19132v = new HashMap();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final IdentityHashMap f19129s = new IdentityHashMap();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private C[] f19135y = new C[0];

    private static final class a extends p031c2.C {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final D1.X f19137b;

        public a(p031c2.A a10, D1.X x10) {
            super(a10);
            this.f19137b = x10;
        }

        @Override // p031c2.E
        public int d(C0739v c0739v) {
            return t().k(this.f19137b.d(c0739v));
        }

        @Override // p031c2.E
        public C0739v e(int i10) {
            return this.f19137b.c(t().f(i10));
        }

        @Override // p031c2.C
        public boolean equals(Object obj) {
            if (super.equals(obj) && (obj instanceof a)) {
                return this.f19137b.equals(((a) obj).f19137b);
            }
            return false;
        }

        @Override // p031c2.C
        public int hashCode() {
            return (super.hashCode() * 31) + this.f19137b.hashCode();
        }

        @Override // p031c2.E
        public D1.X l() {
            return this.f19137b;
        }

        @Override // p031c2.A
        public C0739v p() {
            return this.f19137b.c(t().o());
        }
    }

    public O(InterfaceC1600j interfaceC1600j, long[] jArr, C... cArr) {
        this.f19130t = interfaceC1600j;
        this.f19127q = cArr;
        this.f19136z = interfaceC1600j.empty();
        this.f19128r = new boolean[cArr.length];
        for (int i10 = 0; i10 < cArr.length; i10++) {
            long j10 = jArr[i10];
            if (j10 != 0) {
                this.f19128r[i10] = true;
                this.f19127q[i10] = new j0(cArr[i10], j10);
            }
        }
    }

    @Override // Z1.C, Z1.d0
    public boolean a(C1849q0 c1849q0) {
        if (this.f19131u.isEmpty()) {
            return this.f19136z.a(c1849q0);
        }
        int size = this.f19131u.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((C) this.f19131u.get(i10)).a(c1849q0);
        }
        return false;
    }

    @Override // Z1.C, Z1.d0
    public long c() {
        return this.f19136z.c();
    }

    @Override // Z1.C, Z1.d0
    public boolean d() {
        return this.f19136z.d();
    }

    @Override // Z1.C
    public long e(long j10, L1.M m10) {
        C[] cArr = this.f19135y;
        return (cArr.length > 0 ? cArr[0] : this.f19127q[0]).e(j10, m10);
    }

    @Override // Z1.C, Z1.d0
    public long h() {
        return this.f19136z.h();
    }

    @Override // Z1.C, Z1.d0
    public void i(long j10) {
        this.f19136z.i(j10);
    }

    @Override // Z1.C
    public long j(p031c2.A[] aArr, boolean[] zArr, c0[] c0VarArr, boolean[] zArr2, long j10) {
        int[] iArr = new int[aArr.length];
        int[] iArr2 = new int[aArr.length];
        int i10 = 0;
        for (int i11 = 0; i11 < aArr.length; i11++) {
            c0 c0Var = c0VarArr[i11];
            Integer num = c0Var == null ? null : (Integer) this.f19129s.get(c0Var);
            iArr[i11] = num == null ? -1 : num.intValue();
            p031c2.A a10 = aArr[i11];
            if (a10 != null) {
                String str = a10.l().f3038b;
                iArr2[i11] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr2[i11] = -1;
            }
        }
        this.f19129s.clear();
        int length = aArr.length;
        c0[] c0VarArr2 = new c0[length];
        c0[] c0VarArr3 = new c0[aArr.length];
        p031c2.A[] aArr2 = new p031c2.A[aArr.length];
        ArrayList arrayList = new ArrayList(this.f19127q.length);
        long j11 = j10;
        int i12 = 0;
        while (i12 < this.f19127q.length) {
            for (int i13 = i10; i13 < aArr.length; i13++) {
                c0VarArr3[i13] = iArr[i13] == i12 ? c0VarArr[i13] : null;
                if (iArr2[i13] == i12) {
                    p031c2.A a11 = (p031c2.A) AbstractC0879a.e(aArr[i13]);
                    aArr2[i13] = new a(a11, (D1.X) AbstractC0879a.e((D1.X) this.f19132v.get(a11.l())));
                } else {
                    aArr2[i13] = null;
                }
            }
            int i14 = i12;
            long j12 = this.f19127q[i12].j(aArr2, zArr, c0VarArr3, zArr2, j11);
            if (i14 == 0) {
                j11 = j12;
            } else if (j12 != j11) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z10 = false;
            for (int i15 = 0; i15 < aArr.length; i15++) {
                if (iArr2[i15] == i14) {
                    c0 c0Var2 = (c0) AbstractC0879a.e(c0VarArr3[i15]);
                    c0VarArr2[i15] = c0VarArr3[i15];
                    this.f19129s.put(c0Var2, Integer.valueOf(i14));
                    z10 = true;
                } else if (iArr[i15] == i14) {
                    AbstractC0879a.g(c0VarArr3[i15] == null);
                }
            }
            if (z10) {
                arrayList.add(this.f19127q[i14]);
            }
            i12 = i14 + 1;
            i10 = 0;
        }
        int i16 = i10;
        System.arraycopy(c0VarArr2, i16, c0VarArr, i16, length);
        this.f19135y = (C[]) arrayList.toArray(new C[i16]);
        this.f19136z = this.f19130t.a(arrayList, p023b8.A.k(arrayList, new p009a8.e() { // from class: Z1.N
            @Override // p009a8.e
            public final Object apply(Object obj) {
                return ((C) obj).u().c();
            }
        }));
        return j11;
    }

    @Override // Z1.C
    public long k(long j10) {
        long jK = this.f19135y[0].k(j10);
        int i10 = 1;
        while (true) {
            C[] cArr = this.f19135y;
            if (i10 >= cArr.length) {
                return jK;
            }
            if (cArr[i10].k(jK) != jK) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i10++;
        }
    }

    @Override // Z1.C
    public long l() {
        long j10 = -9223372036854775807L;
        for (C c10 : this.f19135y) {
            long jL = c10.l();
            if (jL == -9223372036854775807L) {
                if (j10 != -9223372036854775807L && c10.k(j10) != j10) {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else if (j10 == -9223372036854775807L) {
                for (C c11 : this.f19135y) {
                    if (c11 == c10) {
                        break;
                    }
                    if (c11.k(jL) != jL) {
                        throw new IllegalStateException("Unexpected child seekToUs result.");
                    }
                }
                j10 = jL;
            } else if (jL != j10) {
                throw new IllegalStateException("Conflicting discontinuities.");
            }
        }
        return j10;
    }

    @Override // Z1.C
    public void m(C.a aVar, long j10) {
        this.f19133w = aVar;
        Collections.addAll(this.f19131u, this.f19127q);
        for (C c10 : this.f19127q) {
            c10.m(this, j10);
        }
    }

    @Override // Z1.C.a
    public void n(C c10) {
        this.f19131u.remove(c10);
        if (!this.f19131u.isEmpty()) {
            return;
        }
        int i10 = 0;
        for (C c11 : this.f19127q) {
            i10 += c11.u().f19435a;
        }
        D1.X[] xArr = new D1.X[i10];
        int i11 = 0;
        int i12 = 0;
        while (true) {
            C[] cArr = this.f19127q;
            if (i11 >= cArr.length) {
                this.f19134x = new n0(xArr);
                ((C.a) AbstractC0879a.e(this.f19133w)).n(this);
                return;
            }
            n0 n0VarU = cArr[i11].u();
            int i13 = n0VarU.f19435a;
            int i14 = 0;
            while (i14 < i13) {
                D1.X xB = n0VarU.b(i14);
                C0739v[] c0739vArr = new C0739v[xB.f3037a];
                for (int i15 = 0; i15 < xB.f3037a; i15++) {
                    C0739v c0739vC = xB.c(i15);
                    C0739v.b bVarB = c0739vC.b();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i11);
                    sb2.append(":");
                    String str = c0739vC.f3343a;
                    if (str == null) {
                        str = "";
                    }
                    sb2.append(str);
                    c0739vArr[i15] = bVarB.j0(sb2.toString()).P();
                }
                D1.X x10 = new D1.X(i11 + ":" + xB.f3038b, c0739vArr);
                this.f19132v.put(x10, xB);
                xArr[i12] = x10;
                i14++;
                i12++;
            }
            i11++;
        }
    }

    public C p(int i10) {
        return this.f19128r[i10] ? ((j0) this.f19127q[i10]).b() : this.f19127q[i10];
    }

    @Override // Z1.C
    public void q() {
        for (C c10 : this.f19127q) {
            c10.q();
        }
    }

    @Override // Z1.d0.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void g(C c10) {
        ((C.a) AbstractC0879a.e(this.f19133w)).g(this);
    }

    @Override // Z1.C
    public n0 u() {
        return (n0) AbstractC0879a.e(this.f19134x);
    }

    @Override // Z1.C
    public void v(long j10, boolean z10) {
        for (C c10 : this.f19135y) {
            c10.v(j10, z10);
        }
    }
}
