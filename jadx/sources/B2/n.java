package B2;

import D1.C0739v;
import G1.AbstractC0879a;
import G1.H;
import G1.Y;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import p023b8.AbstractC1937u;
import p102h2.AbstractC2459c;
import p102h2.B;
import p102h2.I;
import p102h2.InterfaceC2472p;
import p102h2.InterfaceC2473q;
import p102h2.J;
import p102h2.K;
import p102h2.N;
import p102h2.O;
import p102h2.P;

/* JADX INFO: loaded from: classes.dex */
public final class n implements InterfaceC2472p, J {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final p102h2.u f1147G = new p102h2.u() { // from class: B2.m
        @Override // p102h2.u
        public final InterfaceC2472p[] f() {
            return n.p();
        }
    };

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private a[] f1148A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long[][] f1149B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f1150C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private long f1151D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f1152E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private p312w2.a f1153F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final E2.r.a f1154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final H f1156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final H f1157d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final H f1158e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final H f1159f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ArrayDeque f1160g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final q f1161h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f1162i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private AbstractC1937u f1163j = AbstractC1937u.F();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f1164k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f1165l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f1166m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f1167n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private H f1168o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f1169p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f1170q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f1171r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f1172s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f1173t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f1174u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f1175v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f1176w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f1177x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f1178y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private p102h2.r f1179z;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final t f1180a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final w f1181b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final O f1182c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final P f1183d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1184e;

        public a(t tVar, w wVar, O o10) {
            this.f1180a = tVar;
            this.f1181b = wVar;
            this.f1182c = o10;
            this.f1183d = "audio/true-hd".equals(tVar.f1205g.f3357o) ? new P() : null;
        }
    }

    public n(E2.r.a aVar, int i10) {
        this.f1154a = aVar;
        this.f1155b = i10;
        this.f1164k = (i10 & 4) != 0 ? 3 : 0;
        this.f1161h = new q();
        this.f1162i = new ArrayList();
        this.f1159f = new H(16);
        this.f1160g = new ArrayDeque();
        this.f1156c = new H(H1.h.f6546a);
        this.f1157d = new H(6);
        this.f1158e = new H();
        this.f1169p = -1;
        this.f1179z = p102h2.r.f37039j;
        this.f1148A = new a[0];
    }

    private static long A(w wVar, long j10, long j11) {
        int iY = y(wVar, j10);
        return iY == -1 ? j11 : Math.min(wVar.f1236c[iY], j11);
    }

    private void B(D1.H h10) {
        H1.c cVarA = j.a(h10, "auxiliary.tracks.interleaved");
        if (cVarA == null || cVarA.f6532b[0] != 0) {
            return;
        }
        this.f1178y = this.f1176w + 16;
    }

    private void C(InterfaceC2473q interfaceC2473q) {
        this.f1158e.X(8);
        interfaceC2473q.o(this.f1158e.f(), 0, 8);
        b.g(this.f1158e);
        interfaceC2473q.m(this.f1158e.g());
        interfaceC2473q.d();
    }

    private void D(long j10) {
        while (!this.f1160g.isEmpty() && ((H1.e.b) this.f1160g.peek()).f6537b == j10) {
            H1.e.b bVar = (H1.e.b) this.f1160g.pop();
            if (bVar.f6536a == 1836019574) {
                G(bVar);
                this.f1160g.clear();
                if (!this.f1175v) {
                    this.f1164k = 2;
                }
            } else if (!this.f1160g.isEmpty()) {
                ((H1.e.b) this.f1160g.peek()).b(bVar);
            }
        }
        if (this.f1164k != 2) {
            u();
        }
    }

    private void E() {
        if (this.f1152E != 2 || (this.f1155b & 2) == 0) {
            return;
        }
        O oF = this.f1179z.f(0, 4);
        p312w2.a aVar = this.f1153F;
        oF.e(new C0739v.b().r0(aVar == null ? null : new D1.H(aVar)).P());
        this.f1179z.r();
        this.f1179z.g(new J.b(-9223372036854775807L));
    }

    private static int F(H h10) {
        h10.b0(8);
        int iQ = q(h10.v());
        if (iQ != 0) {
            return iQ;
        }
        h10.c0(4);
        while (h10.a() > 0) {
            int iQ2 = q(h10.v());
            if (iQ2 != 0) {
                return iQ2;
            }
        }
        return 0;
    }

    private void G(H1.e.b bVar) {
        List list;
        D1.H h10;
        D1.H h11;
        D1.H h12;
        String str;
        ArrayList arrayList;
        H1.e.b bVarD = bVar.d(1835365473);
        List arrayList2 = new ArrayList();
        if (bVarD != null) {
            D1.H hU = b.u(bVarD);
            if (this.f1177x) {
                AbstractC0879a.i(hU);
                B(hU);
                arrayList2 = v(hU);
            } else if (O(hU)) {
                this.f1175v = true;
                return;
            }
            h10 = hU;
            list = arrayList2;
        } else {
            list = arrayList2;
            h10 = null;
        }
        ArrayList arrayList3 = new ArrayList();
        boolean z10 = this.f1152E == 1;
        B b10 = new B();
        H1.e.c cVarE = bVar.e(1969517665);
        if (cVarE != null) {
            D1.H hI = b.I(cVarE);
            b10.c(hI);
            h11 = hI;
        } else {
            h11 = null;
        }
        D1.H h13 = new D1.H(b.w(((H1.e.c) AbstractC0879a.e(bVar.e(1836476516))).f6540b));
        List listH = b.H(bVar, b10, -9223372036854775807L, null, (this.f1155b & 1) != 0, z10, new p009a8.e() { // from class: B2.l
            @Override // p009a8.e
            public final Object apply(Object obj) {
                return n.o((t) obj);
            }
        });
        if (this.f1177x) {
            AbstractC0879a.h(list.size() == listH.size(), String.format(Locale.US, "The number of auxiliary track types from metadata (%d) is not same as the number of auxiliary tracks (%d)", Integer.valueOf(list.size()), Integer.valueOf(listH.size())));
        }
        String strB = k.b(listH);
        int i10 = 0;
        int i11 = 0;
        long jMax = -9223372036854775807L;
        int size = -1;
        while (i10 < listH.size()) {
            w wVar = (w) listH.get(i10);
            if (wVar.f1235b == 0) {
                b10 = b10;
                str = strB;
                h12 = h10;
                arrayList = arrayList3;
            } else {
                t tVar = wVar.f1234a;
                ArrayList arrayList4 = arrayList3;
                int i12 = i11 + 1;
                String str2 = strB;
                a aVar = new a(tVar, wVar, this.f1179z.f(i11, tVar.f1200b));
                h12 = h10;
                long j10 = tVar.f1203e;
                if (j10 == -9223372036854775807L) {
                    j10 = wVar.f1241h;
                }
                aVar.f1182c.f(j10);
                jMax = Math.max(jMax, j10);
                int i13 = "audio/true-hd".equals(tVar.f1205g.f3357o) ? wVar.f1238e * 16 : wVar.f1238e + 30;
                C0739v.b bVarB = tVar.f1205g.b();
                bVarB.o0(i13);
                if (tVar.f1200b == 2) {
                    int i14 = tVar.f1205g.f3348f;
                    if ((this.f1155b & 8) != 0) {
                        i14 |= size == -1 ? 1 : 2;
                    }
                    if (this.f1177x) {
                        i14 |= 32768;
                        bVarB.R(((Integer) list.get(i10)).intValue());
                    }
                    bVarB.w0(i14);
                }
                j.l(tVar.f1200b, b10, bVarB);
                j.m(tVar.f1200b, h12, bVarB, tVar.f1205g.f3354l, this.f1162i.isEmpty() ? null : new D1.H(this.f1162i), h11, h13);
                str = str2;
                bVarB.W(str);
                aVar.f1182c.e(bVarB.P());
                if (tVar.f1200b == 2 && size == -1) {
                    size = arrayList4.size();
                }
                arrayList = arrayList4;
                arrayList.add(aVar);
                i11 = i12;
            }
            i10++;
            h10 = h12;
            arrayList3 = arrayList;
            listH = listH;
            strB = str;
            b10 = b10;
        }
        this.f1150C = size;
        this.f1151D = jMax;
        a[] aVarArr = (a[]) arrayList3.toArray(new a[0]);
        this.f1148A = aVarArr;
        this.f1149B = r(aVarArr);
        this.f1179z.r();
        this.f1179z.g(this);
    }

    private void H(long j10) {
        if (this.f1165l == 1836086884) {
            int i10 = this.f1167n;
            this.f1153F = new p312w2.a(0L, j10, -9223372036854775807L, j10 + ((long) i10), this.f1166m - ((long) i10));
        }
    }

    private boolean I(InterfaceC2473q interfaceC2473q) throws D1.J {
        H1.e.b bVar;
        if (this.f1167n == 0) {
            if (!interfaceC2473q.e(this.f1159f.f(), 0, 8, true)) {
                E();
                return false;
            }
            this.f1167n = 8;
            this.f1159f.b0(0);
            this.f1166m = this.f1159f.O();
            this.f1165l = this.f1159f.v();
        }
        long j10 = this.f1166m;
        if (j10 == 1) {
            interfaceC2473q.readFully(this.f1159f.f(), 8, 8);
            this.f1167n += 8;
            this.f1166m = this.f1159f.T();
        } else if (j10 == 0) {
            long length = interfaceC2473q.getLength();
            if (length == -1 && (bVar = (H1.e.b) this.f1160g.peek()) != null) {
                length = bVar.f6537b;
            }
            if (length != -1) {
                this.f1166m = (length - interfaceC2473q.getPosition()) + ((long) this.f1167n);
            }
        }
        if (this.f1166m < this.f1167n) {
            throw D1.J.d("Atom size less than header length (unsupported).");
        }
        if (M(this.f1165l)) {
            long position = interfaceC2473q.getPosition();
            long j11 = this.f1166m;
            int i10 = this.f1167n;
            long j12 = (position + j11) - ((long) i10);
            if (j11 != i10 && this.f1165l == 1835365473) {
                C(interfaceC2473q);
            }
            this.f1160g.push(new H1.e.b(this.f1165l, j12));
            if (this.f1166m == this.f1167n) {
                D(j12);
            } else {
                u();
            }
        } else if (N(this.f1165l)) {
            AbstractC0879a.g(this.f1167n == 8);
            AbstractC0879a.g(this.f1166m <= 2147483647L);
            H h10 = new H((int) this.f1166m);
            System.arraycopy(this.f1159f.f(), 0, h10.f(), 0, 8);
            this.f1168o = h10;
            this.f1164k = 1;
        } else {
            H(interfaceC2473q.getPosition() - ((long) this.f1167n));
            this.f1168o = null;
            this.f1164k = 1;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006f  */
    private boolean J(InterfaceC2473q interfaceC2473q, I i10) {
        boolean z10;
        long j10 = this.f1166m - ((long) this.f1167n);
        long position = interfaceC2473q.getPosition() + j10;
        H h10 = this.f1168o;
        if (h10 == null) {
            if (!this.f1174u && this.f1165l == 1835295092) {
                this.f1152E = 1;
            }
            if (j10 < 262144) {
                interfaceC2473q.m((int) j10);
            } else {
                i10.f36864a = interfaceC2473q.getPosition() + j10;
                z10 = true;
            }
            D(position);
            if (this.f1175v) {
                this.f1177x = true;
                i10.f36864a = this.f1176w;
                this.f1175v = false;
                z10 = true;
            }
            return (z10 || this.f1164k == 2) ? false : true;
        }
        interfaceC2473q.readFully(h10.f(), this.f1167n, (int) j10);
        if (this.f1165l == 1718909296) {
            this.f1174u = true;
            this.f1152E = F(h10);
        } else if (!this.f1160g.isEmpty()) {
            ((H1.e.b) this.f1160g.peek()).c(new H1.e.c(this.f1165l, h10));
        }
        z10 = false;
        D(position);
        if (this.f1175v) {
            this.f1177x = true;
            i10.f36864a = this.f1176w;
            this.f1175v = false;
            z10 = true;
        }
        if (z10) {
        }
    }

    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [boolean, int] */
    private int K(InterfaceC2473q interfaceC2473q, I i10) throws D1.J {
        O.a aVar;
        ?? r10;
        int iO;
        long position = interfaceC2473q.getPosition();
        if (this.f1169p == -1) {
            int iZ = z(position);
            this.f1169p = iZ;
            if (iZ == -1) {
                return -1;
            }
        }
        a aVar2 = this.f1148A[this.f1169p];
        O o10 = aVar2.f1182c;
        int i11 = aVar2.f1184e;
        w wVar = aVar2.f1181b;
        long j10 = wVar.f1236c[i11] + this.f1178y;
        int i12 = wVar.f1237d[i11];
        P p10 = aVar2.f1183d;
        long j11 = (j10 - position) + ((long) this.f1170q);
        if (j11 < 0 || j11 >= 262144) {
            i10.f36864a = j10;
            return 1;
        }
        if (aVar2.f1180a.f1206h == 1) {
            j11 += 8;
            i12 -= 8;
        }
        interfaceC2473q.m((int) j11);
        if (!s(aVar2.f1180a.f1205g)) {
            this.f1173t = true;
        }
        t tVar = aVar2.f1180a;
        if (tVar.f1209k == 0) {
            aVar = null;
            if ("audio/ac4".equals(tVar.f1205g.f3357o)) {
                if (this.f1171r == 0) {
                    AbstractC2459c.b(i12, this.f1158e);
                    o10.c(this.f1158e, 7);
                    this.f1171r += 7;
                }
                i12 += 7;
            } else if (p10 != null) {
                p10.d(interfaceC2473q);
            }
            while (true) {
                int i13 = this.f1171r;
                if (i13 >= i12) {
                    break;
                }
                int iB = o10.b(interfaceC2473q, i12 - i13, false);
                this.f1170q += iB;
                this.f1171r += iB;
                this.f1172s -= iB;
            }
        } else {
            byte[] bArrF = this.f1157d.f();
            bArrF[0] = 0;
            bArrF[1] = 0;
            bArrF[2] = 0;
            int i14 = 4 - aVar2.f1180a.f1209k;
            i12 += i14;
            while (this.f1171r < i12) {
                int i15 = this.f1172s;
                if (i15 == 0) {
                    t tVar2 = aVar2.f1180a;
                    int i16 = tVar2.f1209k;
                    if (this.f1173t || H1.h.o(tVar2.f1205g) + i16 > aVar2.f1181b.f1237d[i11] - this.f1170q) {
                        iO = 0;
                    } else {
                        iO = H1.h.o(aVar2.f1180a.f1205g);
                        i16 = aVar2.f1180a.f1209k + iO;
                    }
                    interfaceC2473q.readFully(bArrF, i14, i16);
                    this.f1170q += i16;
                    this.f1157d.b0(0);
                    int iV = this.f1157d.v();
                    if (iV < 0) {
                        throw D1.J.a("Invalid NAL length", null);
                    }
                    this.f1172s = iV - iO;
                    this.f1156c.b0(0);
                    o10.c(this.f1156c, 4);
                    this.f1171r += 4;
                    if (iO > 0) {
                        o10.c(this.f1157d, iO);
                        this.f1171r += iO;
                        if (H1.h.k(bArrF, 4, iO, aVar2.f1180a.f1205g)) {
                            this.f1173t = true;
                        }
                    }
                } else {
                    int iB2 = o10.b(interfaceC2473q, i15, false);
                    this.f1170q += iB2;
                    this.f1171r += iB2;
                    this.f1172s -= iB2;
                }
            }
            aVar = null;
        }
        int i17 = i12;
        w wVar2 = aVar2.f1181b;
        long j12 = wVar2.f1239f[i11];
        int i18 = wVar2.f1240g[i11];
        if (!this.f1173t) {
            i18 |= 67108864;
        }
        int i19 = i18;
        if (p10 != null) {
            boolean z10 = false;
            p10.c(o10, j12, i19, i17, 0, null);
            r10 = z10;
            if (i11 + 1 == aVar2.f1181b.f1235b) {
                p10.a(o10, aVar);
                r10 = z10;
            }
        } else {
            r10 = 0;
            o10.a(j12, i19, i17, 0, null);
        }
        aVar2.f1184e++;
        this.f1169p = -1;
        this.f1170q = r10;
        this.f1171r = r10;
        this.f1172s = r10;
        this.f1173t = r10;
        return r10;
    }

    private int L(InterfaceC2473q interfaceC2473q, I i10) throws D1.J {
        int iC = this.f1161h.c(interfaceC2473q, i10, this.f1162i);
        if (iC == 1 && i10.f36864a == 0) {
            u();
        }
        return iC;
    }

    private static boolean M(int i10) {
        return i10 == 1836019574 || i10 == 1953653099 || i10 == 1835297121 || i10 == 1835626086 || i10 == 1937007212 || i10 == 1701082227 || i10 == 1835365473 || i10 == 1635284069;
    }

    private static boolean N(int i10) {
        return i10 == 1835296868 || i10 == 1836476516 || i10 == 1751411826 || i10 == 1937011556 || i10 == 1937011827 || i10 == 1937011571 || i10 == 1668576371 || i10 == 1701606260 || i10 == 1937011555 || i10 == 1937011578 || i10 == 1937013298 || i10 == 1937007471 || i10 == 1668232756 || i10 == 1953196132 || i10 == 1718909296 || i10 == 1969517665 || i10 == 1801812339 || i10 == 1768715124;
    }

    private boolean O(D1.H h10) {
        H1.c cVarA;
        if (h10 != null && (this.f1155b & 64) != 0 && (cVarA = j.a(h10, "auxiliary.tracks.offset")) != null) {
            long jT = new H(cVarA.f6532b).T();
            if (jT > 0) {
                this.f1176w = jT;
                return true;
            }
        }
        return false;
    }

    private void P(a aVar, long j10) {
        w wVar = aVar.f1181b;
        int iA = wVar.a(j10);
        if (iA == -1) {
            iA = wVar.b(j10);
        }
        aVar.f1184e = iA;
    }

    public static /* synthetic */ t o(t tVar) {
        return tVar;
    }

    public static /* synthetic */ InterfaceC2472p[] p() {
        return new InterfaceC2472p[]{new n(E2.r.a.f4536a, 16)};
    }

    private static int q(int i10) {
        if (i10 != 1751476579) {
            return i10 != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    private static long[][] r(a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length][];
        int[] iArr = new int[aVarArr.length];
        long[] jArr2 = new long[aVarArr.length];
        boolean[] zArr = new boolean[aVarArr.length];
        for (int i10 = 0; i10 < aVarArr.length; i10++) {
            jArr[i10] = new long[aVarArr[i10].f1181b.f1235b];
            jArr2[i10] = aVarArr[i10].f1181b.f1239f[0];
        }
        long j10 = 0;
        int i11 = 0;
        while (i11 < aVarArr.length) {
            long j11 = Long.MAX_VALUE;
            int i12 = -1;
            for (int i13 = 0; i13 < aVarArr.length; i13++) {
                if (!zArr[i13]) {
                    long j12 = jArr2[i13];
                    if (j12 <= j11) {
                        i12 = i13;
                        j11 = j12;
                    }
                }
            }
            int i14 = iArr[i12];
            long[] jArr3 = jArr[i12];
            jArr3[i14] = j10;
            w wVar = aVarArr[i12].f1181b;
            j10 += (long) wVar.f1237d[i14];
            int i15 = i14 + 1;
            iArr[i12] = i15;
            if (i15 < jArr3.length) {
                jArr2[i12] = wVar.f1239f[i15];
            } else {
                zArr[i12] = true;
                i11++;
            }
        }
        return jArr;
    }

    private boolean s(C0739v c0739v) {
        if (Objects.equals(c0739v.f3357o, "video/avc")) {
            return (this.f1155b & 32) != 0;
        }
        return Objects.equals(c0739v.f3357o, "video/hevc") && (this.f1155b & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0;
    }

    public static int t(int i10) {
        int i11 = (i10 & 1) != 0 ? 32 : 0;
        return (i10 & 2) != 0 ? i11 | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT : i11;
    }

    private void u() {
        this.f1164k = 0;
        this.f1167n = 0;
    }

    private List v(D1.H h10) {
        List listD = ((H1.c) AbstractC0879a.i(j.a(h10, "auxiliary.tracks.map"))).d();
        ArrayList arrayList = new ArrayList(listD.size());
        for (int i10 = 0; i10 < listD.size(); i10++) {
            int iIntValue = ((Integer) listD.get(i10)).intValue();
            int i11 = 1;
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    i11 = 3;
                    if (iIntValue != 2) {
                        i11 = iIntValue != 3 ? 0 : 4;
                    }
                } else {
                    i11 = 2;
                }
            }
            arrayList.add(Integer.valueOf(i11));
        }
        return arrayList;
    }

    private static int y(w wVar, long j10) {
        int iA = wVar.a(j10);
        return iA == -1 ? wVar.b(j10) : iA;
    }

    private int z(long j10) {
        int i10 = -1;
        int i11 = -1;
        int i12 = 0;
        long j11 = Long.MAX_VALUE;
        boolean z10 = true;
        long j12 = Long.MAX_VALUE;
        boolean z11 = true;
        long j13 = Long.MAX_VALUE;
        while (true) {
            a[] aVarArr = this.f1148A;
            if (i12 >= aVarArr.length) {
                break;
            }
            a aVar = aVarArr[i12];
            int i13 = aVar.f1184e;
            w wVar = aVar.f1181b;
            if (i13 != wVar.f1235b) {
                long j14 = wVar.f1236c[i13];
                long j15 = ((long[][]) Y.l(this.f1149B))[i12][i13];
                long j16 = j14 - j10;
                boolean z12 = j16 < 0 || j16 >= 262144;
                if ((!z12 && z11) || (z12 == z11 && j16 < j13)) {
                    z11 = z12;
                    j12 = j15;
                    i11 = i12;
                    j13 = j16;
                }
                if (j15 < j11) {
                    z10 = z12;
                    j11 = j15;
                    i10 = i12;
                }
            }
            i12++;
        }
        return (j11 == Long.MAX_VALUE || !z10 || j12 < j11 + 10485760) ? i11 : i10;
    }

    @Override // p102h2.InterfaceC2472p
    public void b(long j10, long j11) {
        this.f1160g.clear();
        this.f1167n = 0;
        this.f1169p = -1;
        this.f1170q = 0;
        this.f1171r = 0;
        this.f1172s = 0;
        this.f1173t = false;
        if (j10 == 0) {
            if (this.f1164k != 3) {
                u();
                return;
            } else {
                this.f1161h.g();
                this.f1162i.clear();
                return;
            }
        }
        for (a aVar : this.f1148A) {
            P(aVar, j11);
            P p10 = aVar.f1183d;
            if (p10 != null) {
                p10.b();
            }
        }
    }

    @Override // p102h2.InterfaceC2472p
    public void d(p102h2.r rVar) {
        if ((this.f1155b & 16) == 0) {
            rVar = new E2.s(rVar, this.f1154a);
        }
        this.f1179z = rVar;
    }

    @Override // p102h2.J
    public J.a f(long j10) {
        return w(j10, -1);
    }

    @Override // p102h2.InterfaceC2472p
    public boolean g(InterfaceC2473q interfaceC2473q) {
        N nD = s.d(interfaceC2473q, (this.f1155b & 2) != 0);
        this.f1163j = nD != null ? AbstractC1937u.G(nD) : AbstractC1937u.F();
        return nD == null;
    }

    @Override // p102h2.J
    public boolean j() {
        return true;
    }

    @Override // p102h2.J
    public long m() {
        return this.f1151D;
    }

    @Override // p102h2.InterfaceC2472p
    public int n(InterfaceC2473q interfaceC2473q, I i10) {
        while (true) {
            int i11 = this.f1164k;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 == 2) {
                        return K(interfaceC2473q, i10);
                    }
                    if (i11 == 3) {
                        return L(interfaceC2473q, i10);
                    }
                    throw new IllegalStateException();
                }
                if (J(interfaceC2473q, i10)) {
                    return 1;
                }
            } else if (!I(interfaceC2473q)) {
                return -1;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0062  */
    /* JADX WARN: Code duplicated, block: B:30:0x0068  */
    /* JADX WARN: Code duplicated, block: B:32:0x006c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0078  */
    /* JADX WARN: Code duplicated, block: B:39:0x0089  */
    /* JADX WARN: Code duplicated, block: B:41:0x008f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0080 A[EDGE_INSN: B:43:0x0080->B:37:0x0080 BREAK  A[LOOP:0: B:28:0x0063->B:36:0x007d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x007d A[SYNTHETIC] */
    public J.a w(long j10, int i10) {
        long j11;
        long j12;
        long jA;
        long j13;
        int i11;
        a[] aVarArr;
        w wVar;
        int iB;
        a[] aVarArr2 = this.f1148A;
        if (aVarArr2.length == 0) {
            return new J.a(K.f36869c);
        }
        int i12 = i10 != -1 ? i10 : this.f1150C;
        if (i12 != -1) {
            w wVar2 = aVarArr2[i12].f1181b;
            int iY = y(wVar2, j10);
            if (iY == -1) {
                return new J.a(K.f36869c);
            }
            j12 = wVar2.f1239f[iY];
            j11 = wVar2.f1236c[iY];
            if (j12 < j10 && iY < wVar2.f1235b - 1 && (iB = wVar2.b(j10)) != -1 && iB != iY) {
                j13 = wVar2.f1239f[iB];
                jA = wVar2.f1236c[iB];
            }
            if (i10 == -1) {
                i11 = 0;
                while (true) {
                    aVarArr = this.f1148A;
                    if (i11 < aVarArr.length) {
                        break;
                    }
                    if (i11 != this.f1150C) {
                        wVar = aVarArr[i11].f1181b;
                        long jA2 = A(wVar, j12, j11);
                        if (j13 != -9223372036854775807L) {
                            jA = A(wVar, j13, jA);
                        }
                        j11 = jA2;
                    }
                    i11++;
                }
            }
            K k10 = new K(j12, j11);
            return j13 == -9223372036854775807L ? new J.a(k10) : new J.a(k10, new K(j13, jA));
        }
        j11 = Long.MAX_VALUE;
        j12 = j10;
        jA = -1;
        j13 = -9223372036854775807L;
        if (i10 == -1) {
            i11 = 0;
            while (true) {
                aVarArr = this.f1148A;
                if (i11 < aVarArr.length) {
                    break;
                    break;
                }
                if (i11 != this.f1150C) {
                    wVar = aVarArr[i11].f1181b;
                    long jA3 = A(wVar, j12, j11);
                    if (j13 != -9223372036854775807L) {
                        jA = A(wVar, j13, jA);
                    }
                    j11 = jA3;
                }
                i11++;
            }
        }
        K k11 = new K(j12, j11);
        if (j13 == -9223372036854775807L) {
        }
    }

    @Override // p102h2.InterfaceC2472p
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public AbstractC1937u k() {
        return this.f1163j;
    }

    @Override // p102h2.InterfaceC2472p
    public void a() {
    }
}
