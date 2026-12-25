package B2;

import D1.C0734p;
import D1.C0739v;
import D1.J;
import G1.AbstractC0879a;
import G1.AbstractC0899v;
import G1.H;
import G1.M;
import G1.Y;
import android.util.Pair;
import android.util.SparseArray;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import p023b8.AbstractC1937u;
import p102h2.AbstractC2459c;
import p102h2.AbstractC2462f;
import p102h2.B;
import p102h2.C2463g;
import p102h2.C2464h;
import p102h2.I;
import p102h2.InterfaceC2472p;
import p102h2.InterfaceC2473q;
import p102h2.N;
import p102h2.O;

/* JADX INFO: loaded from: classes.dex */
public class h implements InterfaceC2472p {

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final p102h2.u f1084P = new p102h2.u() { // from class: B2.f
        @Override // p102h2.u
        public final InterfaceC2472p[] f() {
            return h.c();
        }
    };

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private static final byte[] f1085Q = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private static final C0739v f1086R = new C0739v.b().y0("application/x-emsg").P();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f1087A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f1088B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private long f1089C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private b f1090D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f1091E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f1092F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f1093G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f1094H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f1095I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private p102h2.r f1096J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private O[] f1097K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private O[] f1098L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f1099M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f1100N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private long f1101O;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final E2.r.a f1102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t f1104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f1105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final SparseArray f1106e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final H f1107f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final H f1108g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final H f1109h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final byte[] f1110i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final H f1111j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final M f1112k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final p256s2.c f1113l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final H f1114m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ArrayDeque f1115n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ArrayDeque f1116o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final H1.k f1117p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final O f1118q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final C2464h f1119r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private AbstractC1937u f1120s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f1121t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f1122u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f1123v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f1124w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private H f1125x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f1126y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f1127z;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f1128a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f1129b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1130c;

        public a(long j10, boolean z10, int i10) {
            this.f1128a = j10;
            this.f1129b = z10;
            this.f1130c = i10;
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final O f1131a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public w f1134d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public c f1135e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f1136f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f1137g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f1138h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f1139i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final C0739v f1140j;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f1143m;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final v f1132b = new v();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final H f1133c = new H();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final H f1141k = new H(1);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final H f1142l = new H();

        public b(O o10, w wVar, c cVar, C0739v c0739v) {
            this.f1131a = o10;
            this.f1134d = wVar;
            this.f1135e = cVar;
            this.f1140j = c0739v;
            j(wVar, cVar);
        }

        public int c() {
            int i10;
            if (this.f1143m) {
                i10 = this.f1132b.f1226k[this.f1136f] ? 1 : 0;
            } else {
                i10 = this.f1134d.f1240g[this.f1136f];
            }
            return g() != null ? i10 | 1073741824 : i10;
        }

        public long d() {
            return !this.f1143m ? this.f1134d.f1236c[this.f1136f] : this.f1132b.f1222g[this.f1138h];
        }

        public long e() {
            return !this.f1143m ? this.f1134d.f1239f[this.f1136f] : this.f1132b.c(this.f1136f);
        }

        public int f() {
            return !this.f1143m ? this.f1134d.f1237d[this.f1136f] : this.f1132b.f1224i[this.f1136f];
        }

        public u g() {
            if (!this.f1143m) {
                return null;
            }
            int i10 = ((c) Y.l(this.f1132b.f1216a)).f1071a;
            u uVarB = this.f1132b.f1229n;
            if (uVarB == null) {
                uVarB = this.f1134d.f1234a.b(i10);
            }
            if (uVarB == null || !uVarB.f1211a) {
                return null;
            }
            return uVarB;
        }

        public boolean h() {
            this.f1136f++;
            if (!this.f1143m) {
                return false;
            }
            int i10 = this.f1137g + 1;
            this.f1137g = i10;
            int[] iArr = this.f1132b.f1223h;
            int i11 = this.f1138h;
            if (i10 != iArr[i11]) {
                return true;
            }
            this.f1138h = i11 + 1;
            this.f1137g = 0;
            return false;
        }

        public int i(int i10, int i11) {
            H h10;
            u uVarG = g();
            if (uVarG == null) {
                return 0;
            }
            int length = uVarG.f1214d;
            if (length != 0) {
                h10 = this.f1132b.f1230o;
            } else {
                byte[] bArr = (byte[]) Y.l(uVarG.f1215e);
                this.f1142l.Z(bArr, bArr.length);
                H h11 = this.f1142l;
                length = bArr.length;
                h10 = h11;
            }
            boolean zG = this.f1132b.g(this.f1136f);
            boolean z10 = zG || i11 != 0;
            this.f1141k.f()[0] = (byte) ((z10 ? IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT : 0) | length);
            this.f1141k.b0(0);
            this.f1131a.g(this.f1141k, 1, 1);
            this.f1131a.g(h10, length, 1);
            if (!z10) {
                return length + 1;
            }
            if (!zG) {
                this.f1133c.X(8);
                byte[] bArrF = this.f1133c.f();
                bArrF[0] = 0;
                bArrF[1] = 1;
                bArrF[2] = (byte) ((i11 >> 8) & 255);
                bArrF[3] = (byte) (i11 & 255);
                bArrF[4] = (byte) ((i10 >> 24) & 255);
                bArrF[5] = (byte) ((i10 >> 16) & 255);
                bArrF[6] = (byte) ((i10 >> 8) & 255);
                bArrF[7] = (byte) (i10 & 255);
                this.f1131a.g(this.f1133c, 8, 1);
                return length + 9;
            }
            H h12 = this.f1132b.f1230o;
            int iU = h12.U();
            h12.c0(-2);
            int i12 = (iU * 6) + 2;
            if (i11 != 0) {
                this.f1133c.X(i12);
                byte[] bArrF2 = this.f1133c.f();
                h12.q(bArrF2, 0, i12);
                int i13 = (((bArrF2[2] & 255) << 8) | (bArrF2[3] & 255)) + i11;
                bArrF2[2] = (byte) ((i13 >> 8) & 255);
                bArrF2[3] = (byte) (i13 & 255);
                h12 = this.f1133c;
            }
            this.f1131a.g(h12, i12, 1);
            return length + 1 + i12;
        }

        public void j(w wVar, c cVar) {
            this.f1134d = wVar;
            this.f1135e = cVar;
            this.f1131a.e(this.f1140j);
            k();
        }

        public void k() {
            this.f1132b.f();
            this.f1136f = 0;
            this.f1138h = 0;
            this.f1137g = 0;
            this.f1139i = 0;
            this.f1143m = false;
        }

        public void l(long j10) {
            int i10 = this.f1136f;
            while (true) {
                v vVar = this.f1132b;
                if (i10 >= vVar.f1221f || vVar.c(i10) > j10) {
                    return;
                }
                if (this.f1132b.f1226k[i10]) {
                    this.f1139i = i10;
                }
                i10++;
            }
        }

        public void m() {
            u uVarG = g();
            if (uVarG == null) {
                return;
            }
            H h10 = this.f1132b.f1230o;
            int i10 = uVarG.f1214d;
            if (i10 != 0) {
                h10.c0(i10);
            }
            if (this.f1132b.g(this.f1136f)) {
                h10.c0(h10.U() * 6);
            }
        }

        public void n(C0734p c0734p) {
            u uVarB = this.f1134d.f1234a.b(((c) Y.l(this.f1132b.f1216a)).f1071a);
            this.f1131a.e(this.f1140j.b().c0(c0734p.c(uVarB != null ? uVarB.f1212b : null)).P());
        }
    }

    public h(E2.r.a aVar, int i10) {
        this(aVar, i10, null, null, AbstractC1937u.F(), null);
    }

    private void A(long j10) {
        while (!this.f1116o.isEmpty()) {
            a aVar = (a) this.f1116o.removeFirst();
            this.f1127z -= aVar.f1130c;
            long jA = aVar.f1128a;
            if (aVar.f1129b) {
                jA += j10;
            }
            M m10 = this.f1112k;
            if (m10 != null) {
                jA = m10.a(jA);
            }
            long j11 = jA;
            for (O o10 : this.f1097K) {
                o10.a(j11, 1, aVar.f1130c, this.f1127z, null);
            }
        }
    }

    private static long B(H h10) {
        h10.b0(8);
        return B2.b.q(h10.v()) == 0 ? h10.O() : h10.T();
    }

    private static void C(H1.e.b bVar, SparseArray sparseArray, boolean z10, int i10, byte[] bArr) throws J {
        int size = bVar.f6539d.size();
        for (int i11 = 0; i11 < size; i11++) {
            H1.e.b bVar2 = (H1.e.b) bVar.f6539d.get(i11);
            if (bVar2.f6536a == 1953653094) {
                L(bVar2, sparseArray, z10, i10, bArr);
            }
        }
    }

    private static void D(H h10, v vVar) throws J {
        h10.b0(8);
        int iV = h10.v();
        if ((B2.b.p(iV) & 1) == 1) {
            h10.c0(8);
        }
        int iQ = h10.Q();
        if (iQ == 1) {
            vVar.f1219d += B2.b.q(iV) == 0 ? h10.O() : h10.T();
        } else {
            throw J.a("Unexpected saio entry count: " + iQ, null);
        }
    }

    private static void E(u uVar, H h10, v vVar) throws J {
        int i10;
        int i11 = uVar.f1214d;
        h10.b0(8);
        if ((B2.b.p(h10.v()) & 1) == 1) {
            h10.c0(8);
        }
        int iM = h10.M();
        int iQ = h10.Q();
        if (iQ > vVar.f1221f) {
            throw J.a("Saiz sample count " + iQ + " is greater than fragment sample count" + vVar.f1221f, null);
        }
        if (iM == 0) {
            boolean[] zArr = vVar.f1228m;
            i10 = 0;
            for (int i12 = 0; i12 < iQ; i12++) {
                int iM2 = h10.M();
                i10 += iM2;
                zArr[i12] = iM2 > i11;
            }
        } else {
            i10 = iM * iQ;
            Arrays.fill(vVar.f1228m, 0, iQ, iM > i11);
        }
        Arrays.fill(vVar.f1228m, iQ, vVar.f1221f, false);
        if (i10 > 0) {
            vVar.d(i10);
        }
    }

    private static void F(H1.e.b bVar, String str, v vVar) throws J {
        byte[] bArr = null;
        H h10 = null;
        H h11 = null;
        for (int i10 = 0; i10 < bVar.f6538c.size(); i10++) {
            H1.e.c cVar = (H1.e.c) bVar.f6538c.get(i10);
            H h12 = cVar.f6540b;
            int i11 = cVar.f6536a;
            if (i11 == 1935828848) {
                h12.b0(12);
                if (h12.v() == 1936025959) {
                    h10 = h12;
                }
            } else if (i11 == 1936158820) {
                h12.b0(12);
                if (h12.v() == 1936025959) {
                    h11 = h12;
                }
            }
        }
        if (h10 == null || h11 == null) {
            return;
        }
        h10.b0(8);
        int iQ = B2.b.q(h10.v());
        h10.c0(4);
        if (iQ == 1) {
            h10.c0(4);
        }
        if (h10.v() != 1) {
            throw J.d("Entry count in sbgp != 1 (unsupported).");
        }
        h11.b0(8);
        int iQ2 = B2.b.q(h11.v());
        h11.c0(4);
        if (iQ2 == 1) {
            if (h11.O() == 0) {
                throw J.d("Variable length description in sgpd found (unsupported)");
            }
        } else if (iQ2 >= 2) {
            h11.c0(4);
        }
        if (h11.O() != 1) {
            throw J.d("Entry count in sgpd != 1 (unsupported).");
        }
        h11.c0(1);
        int iM = h11.M();
        int i12 = (iM & 240) >> 4;
        int i13 = iM & 15;
        boolean z10 = h11.M() == 1;
        if (z10) {
            int iM2 = h11.M();
            byte[] bArr2 = new byte[16];
            h11.q(bArr2, 0, 16);
            if (iM2 == 0) {
                int iM3 = h11.M();
                bArr = new byte[iM3];
                h11.q(bArr, 0, iM3);
            }
            vVar.f1227l = true;
            vVar.f1229n = new u(z10, str, iM2, bArr2, i12, i13, bArr);
        }
    }

    private static void G(H h10, int i10, v vVar) throws J {
        h10.b0(i10 + 8);
        int iP = B2.b.p(h10.v());
        if ((iP & 1) != 0) {
            throw J.d("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z10 = (iP & 2) != 0;
        int iQ = h10.Q();
        if (iQ == 0) {
            Arrays.fill(vVar.f1228m, 0, vVar.f1221f, false);
            return;
        }
        if (iQ == vVar.f1221f) {
            Arrays.fill(vVar.f1228m, 0, iQ, z10);
            vVar.d(h10.a());
            vVar.a(h10);
        } else {
            throw J.a("Senc sample count " + iQ + " is different from fragment sample count" + vVar.f1221f, null);
        }
    }

    private static void H(H h10, v vVar) throws J {
        G(h10, 0, vVar);
    }

    private static Pair I(H h10, long j10) throws J {
        long jT;
        long jT2;
        h10.b0(8);
        int iQ = B2.b.q(h10.v());
        h10.c0(4);
        long jO = h10.O();
        if (iQ == 0) {
            jT = h10.O();
            jT2 = h10.O();
        } else {
            jT = h10.T();
            jT2 = h10.T();
        }
        long j11 = j10 + jT2;
        long jL1 = Y.l1(jT, 1000000L, jO);
        h10.c0(2);
        int iU = h10.U();
        int[] iArr = new int[iU];
        long[] jArr = new long[iU];
        long[] jArr2 = new long[iU];
        long[] jArr3 = new long[iU];
        long j12 = j11;
        long jL2 = jL1;
        int i10 = 0;
        while (i10 < iU) {
            int iV = h10.v();
            if ((Integer.MIN_VALUE & iV) != 0) {
                throw J.a("Unhandled indirect reference", null);
            }
            long jO2 = h10.O();
            iArr[i10] = iV & Integer.MAX_VALUE;
            jArr[i10] = j12;
            jArr3[i10] = jL2;
            jT += jO2;
            long[] jArr4 = jArr3;
            jL2 = Y.l1(jT, 1000000L, jO);
            jArr2[i10] = jL2 - jArr4[i10];
            h10.c0(4);
            j12 += (long) iArr[i10];
            i10++;
            jArr3 = jArr4;
        }
        return Pair.create(Long.valueOf(jL1), new C2463g(iArr, jArr, jArr2, jArr3));
    }

    private static long J(H h10) {
        h10.b0(8);
        return B2.b.q(h10.v()) == 1 ? h10.T() : h10.O();
    }

    private static b K(H h10, SparseArray sparseArray, boolean z10) {
        h10.b0(8);
        int iP = B2.b.p(h10.v());
        b bVar = (b) (z10 ? sparseArray.valueAt(0) : sparseArray.get(h10.v()));
        if (bVar == null) {
            return null;
        }
        if ((iP & 1) != 0) {
            long jT = h10.T();
            v vVar = bVar.f1132b;
            vVar.f1218c = jT;
            vVar.f1219d = jT;
        }
        c cVar = bVar.f1135e;
        bVar.f1132b.f1216a = new c((iP & 2) != 0 ? h10.v() - 1 : cVar.f1071a, (iP & 8) != 0 ? h10.v() : cVar.f1072b, (iP & 16) != 0 ? h10.v() : cVar.f1073c, (iP & 32) != 0 ? h10.v() : cVar.f1074d);
        return bVar;
    }

    private static void L(H1.e.b bVar, SparseArray sparseArray, boolean z10, int i10, byte[] bArr) throws J {
        b bVarK = K(((H1.e.c) AbstractC0879a.e(bVar.e(1952868452))).f6540b, sparseArray, z10);
        if (bVarK == null) {
            return;
        }
        v vVar = bVarK.f1132b;
        long j10 = vVar.f1232q;
        boolean z11 = vVar.f1233r;
        bVarK.k();
        bVarK.f1143m = true;
        H1.e.c cVarE = bVar.e(1952867444);
        if (cVarE == null || (i10 & 2) != 0) {
            vVar.f1232q = j10;
            vVar.f1233r = z11;
        } else {
            vVar.f1232q = J(cVarE.f6540b);
            vVar.f1233r = true;
        }
        O(bVar, bVarK, i10);
        u uVarB = bVarK.f1134d.f1234a.b(((c) AbstractC0879a.e(vVar.f1216a)).f1071a);
        H1.e.c cVarE2 = bVar.e(1935763834);
        if (cVarE2 != null) {
            E((u) AbstractC0879a.e(uVarB), cVarE2.f6540b, vVar);
        }
        H1.e.c cVarE3 = bVar.e(1935763823);
        if (cVarE3 != null) {
            D(cVarE3.f6540b, vVar);
        }
        H1.e.c cVarE4 = bVar.e(1936027235);
        if (cVarE4 != null) {
            H(cVarE4.f6540b, vVar);
        }
        F(bVar, uVarB != null ? uVarB.f1212b : null, vVar);
        int size = bVar.f6538c.size();
        for (int i11 = 0; i11 < size; i11++) {
            H1.e.c cVar = (H1.e.c) bVar.f6538c.get(i11);
            if (cVar.f6536a == 1970628964) {
                P(cVar.f6540b, vVar, bArr);
            }
        }
    }

    private static Pair M(H h10) {
        h10.b0(12);
        return Pair.create(Integer.valueOf(h10.v()), new c(h10.v() - 1, h10.v(), h10.v(), h10.v()));
    }

    private static int N(b bVar, int i10, int i11, H h10, int i12) throws J {
        int iV;
        h10.b0(8);
        int iP = B2.b.p(h10.v());
        t tVar = bVar.f1134d.f1234a;
        v vVar = bVar.f1132b;
        c cVar = (c) Y.l(vVar.f1216a);
        vVar.f1223h[i10] = h10.Q();
        long[] jArr = vVar.f1222g;
        long j10 = vVar.f1218c;
        jArr[i10] = j10;
        if ((iP & 1) != 0) {
            jArr[i10] = j10 + ((long) h10.v());
        }
        boolean z10 = (iP & 4) != 0;
        int iV2 = cVar.f1074d;
        if (z10) {
            iV2 = h10.v();
        }
        boolean z11 = (iP & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0;
        boolean z12 = (iP & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0;
        boolean z13 = (iP & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0;
        boolean z14 = (iP & 2048) != 0;
        long j11 = s(tVar) ? ((long[]) Y.l(tVar.f1208j))[0] : 0L;
        int[] iArr = vVar.f1224i;
        long[] jArr2 = vVar.f1225j;
        boolean[] zArr = vVar.f1226k;
        boolean z15 = z14;
        boolean z16 = tVar.f1200b == 2 && (i11 & 1) != 0;
        int i13 = i12 + vVar.f1223h[i10];
        boolean z17 = z10;
        long j12 = tVar.f1201c;
        long j13 = vVar.f1232q;
        int i14 = i12;
        while (i14 < i13) {
            int i15 = i(z11 ? h10.v() : cVar.f1072b);
            int i16 = i(z12 ? h10.v() : cVar.f1073c);
            if (z13) {
                iV = h10.v();
            } else {
                iV = (i14 == 0 && z17) ? iV2 : cVar.f1074d;
            }
            int i17 = i14;
            long jL1 = Y.l1((((long) (z15 ? h10.v() : 0)) + j13) - j11, 1000000L, j12);
            jArr2[i17] = jL1;
            if (!vVar.f1233r) {
                jArr2[i17] = jL1 + bVar.f1134d.f1241h;
            }
            iArr[i17] = i16;
            zArr[i17] = ((iV >> 16) & 1) == 0 && (!z16 || i17 == 0);
            j13 += (long) i15;
            i14 = i17 + 1;
            i13 = i13;
            z16 = z16;
        }
        int i18 = i13;
        vVar.f1232q = j13;
        return i18;
    }

    private static void O(H1.e.b bVar, b bVar2, int i10) throws J {
        List list = bVar.f6538c;
        int size = list.size();
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            H1.e.c cVar = (H1.e.c) list.get(i13);
            if (cVar.f6536a == 1953658222) {
                H h10 = cVar.f6540b;
                h10.b0(12);
                int iQ = h10.Q();
                if (iQ > 0) {
                    i12 += iQ;
                    i11++;
                }
            }
        }
        bVar2.f1138h = 0;
        bVar2.f1137g = 0;
        bVar2.f1136f = 0;
        bVar2.f1132b.e(i11, i12);
        int i14 = 0;
        int iN = 0;
        for (int i15 = 0; i15 < size; i15++) {
            H1.e.c cVar2 = (H1.e.c) list.get(i15);
            if (cVar2.f6536a == 1953658222) {
                iN = N(bVar2, i14, i10, cVar2.f6540b, iN);
                i14++;
            }
        }
    }

    private static void P(H h10, v vVar, byte[] bArr) throws J {
        h10.b0(8);
        h10.q(bArr, 0, 16);
        if (Arrays.equals(bArr, f1085Q)) {
            G(h10, 16, vVar);
        }
    }

    private void Q(long j10) throws J {
        while (!this.f1115n.isEmpty() && ((H1.e.b) this.f1115n.peek()).f6537b == j10) {
            v((H1.e.b) this.f1115n.pop());
        }
        l();
    }

    private boolean R(InterfaceC2473q interfaceC2473q) throws J {
        if (this.f1124w == 0) {
            if (!interfaceC2473q.e(this.f1114m.f(), 0, 8, true)) {
                return false;
            }
            this.f1124w = 8;
            this.f1114m.b0(0);
            this.f1123v = this.f1114m.O();
            this.f1122u = this.f1114m.v();
        }
        long j10 = this.f1123v;
        if (j10 == 1) {
            interfaceC2473q.readFully(this.f1114m.f(), 8, 8);
            this.f1124w += 8;
            this.f1123v = this.f1114m.T();
        } else if (j10 == 0) {
            long length = interfaceC2473q.getLength();
            if (length == -1 && !this.f1115n.isEmpty()) {
                length = ((H1.e.b) this.f1115n.peek()).f6537b;
            }
            if (length != -1) {
                this.f1123v = (length - interfaceC2473q.getPosition()) + ((long) this.f1124w);
            }
        }
        long j11 = this.f1123v;
        int i10 = this.f1124w;
        if (j11 < i10) {
            throw J.d("Atom size less than header length (unsupported).");
        }
        if (this.f1101O != -1) {
            if (this.f1122u == 1936286840) {
                this.f1111j.X((int) j11);
                System.arraycopy(this.f1114m.f(), 0, this.f1111j.f(), 0, 8);
                interfaceC2473q.readFully(this.f1111j.f(), 8, (int) (this.f1123v - ((long) this.f1124w)));
                this.f1119r.a((C2463g) I(new H1.e.c(1936286840, this.f1111j).f6540b, interfaceC2473q.j()).second);
            } else {
                interfaceC2473q.b((int) (j11 - ((long) i10)), true);
            }
            l();
            return true;
        }
        long position = interfaceC2473q.getPosition() - ((long) this.f1124w);
        int i11 = this.f1122u;
        if ((i11 == 1836019558 || i11 == 1835295092) && !this.f1099M) {
            this.f1096J.g(new h2.J.b(this.f1088B, position));
            this.f1099M = true;
        }
        if (this.f1122u == 1836019558) {
            int size = this.f1106e.size();
            for (int i12 = 0; i12 < size; i12++) {
                v vVar = ((b) this.f1106e.valueAt(i12)).f1132b;
                vVar.f1217b = position;
                vVar.f1219d = position;
                vVar.f1218c = position;
            }
        }
        int i13 = this.f1122u;
        if (i13 == 1835295092) {
            this.f1090D = null;
            this.f1126y = position + this.f1123v;
            this.f1121t = 2;
            return true;
        }
        if (V(i13)) {
            long position2 = interfaceC2473q.getPosition();
            long j12 = this.f1123v;
            long j13 = (position2 + j12) - 8;
            if (j12 != this.f1124w && this.f1122u == 1835365473) {
                t(interfaceC2473q);
            }
            this.f1115n.push(new H1.e.b(this.f1122u, j13));
            if (this.f1123v == this.f1124w) {
                Q(j13);
            } else {
                l();
            }
        } else if (W(this.f1122u)) {
            if (this.f1124w != 8) {
                throw J.d("Leaf atom defines extended atom size (unsupported).");
            }
            if (this.f1123v > 2147483647L) {
                throw J.d("Leaf atom with length > 2147483647 (unsupported).");
            }
            H h10 = new H((int) this.f1123v);
            System.arraycopy(this.f1114m.f(), 0, h10.f(), 0, 8);
            this.f1125x = h10;
            this.f1121t = 1;
        } else {
            if (this.f1123v > 2147483647L) {
                throw J.d("Skipping atom with length > 2147483647 (unsupported).");
            }
            this.f1125x = null;
            this.f1121t = 1;
        }
        return true;
    }

    private void S(InterfaceC2473q interfaceC2473q) throws J {
        int i10 = (int) (this.f1123v - ((long) this.f1124w));
        H h10 = this.f1125x;
        if (h10 != null) {
            interfaceC2473q.readFully(h10.f(), 8, i10);
            x(new H1.e.c(this.f1122u, h10), interfaceC2473q);
        } else {
            interfaceC2473q.m(i10);
        }
        Q(interfaceC2473q.getPosition());
    }

    private void T(InterfaceC2473q interfaceC2473q) throws J {
        int size = this.f1106e.size();
        long j10 = Long.MAX_VALUE;
        b bVar = null;
        for (int i10 = 0; i10 < size; i10++) {
            v vVar = ((b) this.f1106e.valueAt(i10)).f1132b;
            if (vVar.f1231p) {
                long j11 = vVar.f1219d;
                if (j11 < j10) {
                    bVar = (b) this.f1106e.valueAt(i10);
                    j10 = j11;
                }
            }
        }
        if (bVar == null) {
            this.f1121t = 3;
            return;
        }
        int position = (int) (j10 - interfaceC2473q.getPosition());
        if (position < 0) {
            throw J.a("Offset to encryption data was negative.", null);
        }
        interfaceC2473q.m(position);
        bVar.f1132b.b(interfaceC2473q);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0113  */
    private boolean U(InterfaceC2473q interfaceC2473q) throws J {
        int iB;
        int iO;
        b bVarP = this.f1090D;
        if (bVarP == null) {
            bVarP = p(this.f1106e);
            if (bVarP == null) {
                int position = (int) (this.f1126y - interfaceC2473q.getPosition());
                if (position < 0) {
                    throw J.a("Offset to end of mdat was negative.", null);
                }
                interfaceC2473q.m(position);
                l();
                return false;
            }
            int iD = (int) (bVarP.d() - interfaceC2473q.getPosition());
            if (iD < 0) {
                AbstractC0899v.i("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                iD = 0;
            }
            interfaceC2473q.m(iD);
            this.f1090D = bVarP;
        }
        if (this.f1121t == 3) {
            this.f1091E = bVarP.f();
            this.f1094H = !f(bVarP.f1134d.f1234a.f1205g);
            if (bVarP.f1136f < bVarP.f1139i) {
                interfaceC2473q.m(this.f1091E);
                bVarP.m();
                if (!bVarP.h()) {
                    this.f1090D = null;
                }
                this.f1121t = 3;
                return true;
            }
            if (bVarP.f1134d.f1234a.f1206h == 1) {
                this.f1091E -= 8;
                interfaceC2473q.m(8);
            }
            if ("audio/ac4".equals(bVarP.f1134d.f1234a.f1205g.f3357o)) {
                this.f1092F = bVarP.i(this.f1091E, 7);
                AbstractC2459c.b(this.f1091E, this.f1111j);
                bVarP.f1131a.c(this.f1111j, 7);
                this.f1092F += 7;
            } else {
                this.f1092F = bVarP.i(this.f1091E, 0);
            }
            this.f1091E += this.f1092F;
            this.f1121t = 4;
            this.f1093G = 0;
        }
        t tVar = bVarP.f1134d.f1234a;
        O o10 = bVarP.f1131a;
        long jE = bVarP.e();
        M m10 = this.f1112k;
        if (m10 != null) {
            jE = m10.a(jE);
        }
        if (tVar.f1209k == 0) {
            while (true) {
                int i10 = this.f1092F;
                int i11 = this.f1091E;
                if (i10 >= i11) {
                    break;
                }
                this.f1092F += o10.b(interfaceC2473q, i11 - i10, false);
            }
        } else {
            byte[] bArrF = this.f1108g.f();
            bArrF[0] = 0;
            bArrF[1] = 0;
            bArrF[2] = 0;
            int i12 = 4 - tVar.f1209k;
            while (this.f1092F < this.f1091E) {
                int i13 = this.f1093G;
                if (i13 == 0) {
                    if (this.f1098L.length > 0 || !this.f1094H) {
                        iO = H1.h.o(tVar.f1205g);
                        if (tVar.f1209k + iO > this.f1091E - this.f1092F) {
                            iO = 0;
                        }
                    } else {
                        iO = 0;
                    }
                    interfaceC2473q.readFully(bArrF, i12, tVar.f1209k + iO);
                    this.f1108g.b0(0);
                    int iV = this.f1108g.v();
                    if (iV < 0) {
                        throw J.a("Invalid NAL length", null);
                    }
                    this.f1093G = iV - iO;
                    this.f1107f.b0(0);
                    o10.c(this.f1107f, 4);
                    this.f1092F += 4;
                    this.f1091E += i12;
                    this.f1095I = this.f1098L.length > 0 && iO > 0 && H1.h.n(tVar.f1205g, bArrF[4]);
                    o10.c(this.f1108g, iO);
                    this.f1092F += iO;
                    if (iO > 0 && !this.f1094H && H1.h.k(bArrF, 4, iO, tVar.f1205g)) {
                        this.f1094H = true;
                    }
                } else {
                    if (this.f1095I) {
                        this.f1109h.X(i13);
                        interfaceC2473q.readFully(this.f1109h.f(), 0, this.f1093G);
                        o10.c(this.f1109h, this.f1093G);
                        iB = this.f1093G;
                        int iL = H1.h.L(this.f1109h.f(), this.f1109h.j());
                        this.f1109h.b0(0);
                        this.f1109h.a0(iL);
                        if (tVar.f1205g.f3359q != -1) {
                            int iF = this.f1117p.f();
                            int i14 = tVar.f1205g.f3359q;
                            if (iF != i14) {
                                this.f1117p.g(i14);
                            }
                        } else if (this.f1117p.f() != 0) {
                            this.f1117p.g(0);
                        }
                        this.f1117p.a(jE, this.f1109h);
                        if ((bVarP.c() & 4) != 0) {
                            this.f1117p.d();
                        }
                    } else {
                        iB = o10.b(interfaceC2473q, i13, false);
                    }
                    this.f1092F += iB;
                    this.f1093G -= iB;
                }
            }
        }
        int iC = bVarP.c();
        if (!this.f1094H) {
            iC |= 67108864;
        }
        int i15 = iC;
        u uVarG = bVarP.g();
        o10.a(jE, i15, this.f1091E, 0, uVarG != null ? uVarG.f1213c : null);
        A(jE);
        if (!bVarP.h()) {
            this.f1090D = null;
        }
        this.f1121t = 3;
        return true;
    }

    private static boolean V(int i10) {
        return i10 == 1836019574 || i10 == 1953653099 || i10 == 1835297121 || i10 == 1835626086 || i10 == 1937007212 || i10 == 1836019558 || i10 == 1953653094 || i10 == 1836475768 || i10 == 1701082227 || i10 == 1835365473;
    }

    private static boolean W(int i10) {
        return i10 == 1751411826 || i10 == 1835296868 || i10 == 1836476516 || i10 == 1936286840 || i10 == 1937011556 || i10 == 1937011827 || i10 == 1668576371 || i10 == 1937011555 || i10 == 1937011578 || i10 == 1937013298 || i10 == 1937007471 || i10 == 1668232756 || i10 == 1937011571 || i10 == 1952867444 || i10 == 1952868452 || i10 == 1953196132 || i10 == 1953654136 || i10 == 1953658222 || i10 == 1886614376 || i10 == 1935763834 || i10 == 1935763823 || i10 == 1936027235 || i10 == 1970628964 || i10 == 1935828848 || i10 == 1936158820 || i10 == 1701606260 || i10 == 1835362404 || i10 == 1701671783 || i10 == 1969517665 || i10 == 1801812339 || i10 == 1768715124;
    }

    public static /* synthetic */ InterfaceC2472p[] c() {
        return new InterfaceC2472p[]{new h(E2.r.a.f4536a, 32)};
    }

    private boolean f(C0739v c0739v) {
        if (Objects.equals(c0739v.f3357o, "video/avc")) {
            return (this.f1103b & 64) != 0;
        }
        return Objects.equals(c0739v.f3357o, "video/hevc") && (this.f1103b & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0;
    }

    private static int i(int i10) throws J {
        if (i10 >= 0) {
            return i10;
        }
        throw J.a("Unexpected negative value: " + i10, null);
    }

    public static int j(int i10) {
        int i11 = (i10 & 1) != 0 ? 64 : 0;
        return (i10 & 2) != 0 ? i11 | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT : i11;
    }

    private void l() {
        this.f1121t = 0;
        this.f1124w = 0;
    }

    private c m(SparseArray sparseArray, int i10) {
        return sparseArray.size() == 1 ? (c) sparseArray.valueAt(0) : (c) AbstractC0879a.e((c) sparseArray.get(i10));
    }

    private static C0734p o(List list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            H1.e.c cVar = (H1.e.c) list.get(i10);
            if (cVar.f6536a == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArrF = cVar.f6540b.f();
                UUID uuidF = p.f(bArrF);
                if (uuidF == null) {
                    AbstractC0899v.i("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new C0734p.b(uuidF, "video/mp4", bArrF));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new C0734p(arrayList);
    }

    private static b p(SparseArray sparseArray) {
        int size = sparseArray.size();
        b bVar = null;
        long j10 = Long.MAX_VALUE;
        for (int i10 = 0; i10 < size; i10++) {
            b bVar2 = (b) sparseArray.valueAt(i10);
            if ((bVar2.f1143m || bVar2.f1136f != bVar2.f1134d.f1235b) && (!bVar2.f1143m || bVar2.f1138h != bVar2.f1132b.f1220e)) {
                long jD = bVar2.d();
                if (jD < j10) {
                    bVar = bVar2;
                    j10 = jD;
                }
            }
        }
        return bVar;
    }

    private void r() {
        int i10;
        O[] oArr = new O[2];
        this.f1097K = oArr;
        O o10 = this.f1118q;
        int i11 = 0;
        if (o10 != null) {
            oArr[0] = o10;
            i10 = 1;
        } else {
            i10 = 0;
        }
        int i12 = 100;
        if ((this.f1103b & 4) != 0) {
            oArr[i10] = this.f1096J.f(100, 5);
            i12 = 101;
            i10++;
        }
        O[] oArr2 = (O[]) Y.a1(this.f1097K, i10);
        this.f1097K = oArr2;
        for (O o11 : oArr2) {
            o11.e(f1086R);
        }
        this.f1098L = new O[this.f1105d.size()];
        while (i11 < this.f1098L.length) {
            O oF = this.f1096J.f(i12, 3);
            oF.e((C0739v) this.f1105d.get(i11));
            this.f1098L[i11] = oF;
            i11++;
            i12++;
        }
    }

    private static boolean s(t tVar) {
        long[] jArr = tVar.f1207i;
        if (jArr != null && jArr.length == 1 && tVar.f1208j != null) {
            long j10 = jArr[0];
            if (j10 == 0 || Y.l1(j10, 1000000L, tVar.f1202d) + Y.l1(tVar.f1208j[0], 1000000L, tVar.f1201c) >= tVar.f1203e) {
                return true;
            }
        }
        return false;
    }

    private void t(InterfaceC2473q interfaceC2473q) {
        this.f1111j.X(8);
        interfaceC2473q.o(this.f1111j.f(), 0, 8);
        B2.b.g(this.f1111j);
        interfaceC2473q.m(this.f1111j.g());
        interfaceC2473q.d();
    }

    private void v(H1.e.b bVar) throws J {
        int i10 = bVar.f6536a;
        if (i10 == 1836019574) {
            z(bVar);
        } else if (i10 == 1836019558) {
            y(bVar);
        } else {
            if (this.f1115n.isEmpty()) {
                return;
            }
            ((H1.e.b) this.f1115n.peek()).b(bVar);
        }
    }

    private void w(H h10) {
        String str;
        String str2;
        long jL1;
        long jL2;
        long jO;
        long jA;
        if (this.f1097K.length == 0) {
            return;
        }
        h10.b0(8);
        int iQ = B2.b.q(h10.v());
        if (iQ == 0) {
            str = (String) AbstractC0879a.e(h10.G());
            str2 = (String) AbstractC0879a.e(h10.G());
            long jO2 = h10.O();
            jL1 = Y.l1(h10.O(), 1000000L, jO2);
            long j10 = this.f1089C;
            long j11 = j10 != -9223372036854775807L ? j10 + jL1 : -9223372036854775807L;
            jL2 = Y.l1(h10.O(), 1000L, jO2);
            jO = h10.O();
            jA = j11;
        } else {
            if (iQ != 1) {
                AbstractC0899v.i("FragmentedMp4Extractor", "Skipping unsupported emsg version: " + iQ);
                return;
            }
            long jO3 = h10.O();
            jA = Y.l1(h10.T(), 1000000L, jO3);
            long jL3 = Y.l1(h10.O(), 1000L, jO3);
            long jO4 = h10.O();
            str = (String) AbstractC0879a.e(h10.G());
            str2 = (String) AbstractC0879a.e(h10.G());
            jL2 = jL3;
            jO = jO4;
            jL1 = -9223372036854775807L;
        }
        String str3 = str;
        String str4 = str2;
        byte[] bArr = new byte[h10.a()];
        h10.q(bArr, 0, h10.a());
        H h11 = new H(this.f1113l.a(new p256s2.a(str3, str4, jL2, jO, bArr)));
        int iA = h11.a();
        for (O o10 : this.f1097K) {
            h11.b0(0);
            o10.c(h11, iA);
        }
        if (jA == -9223372036854775807L) {
            this.f1116o.addLast(new a(jL1, true, iA));
            this.f1127z += iA;
            return;
        }
        if (!this.f1116o.isEmpty()) {
            this.f1116o.addLast(new a(jA, false, iA));
            this.f1127z += iA;
            return;
        }
        M m10 = this.f1112k;
        if (m10 != null && !m10.g()) {
            this.f1116o.addLast(new a(jA, false, iA));
            this.f1127z += iA;
            return;
        }
        M m11 = this.f1112k;
        if (m11 != null) {
            jA = m11.a(jA);
        }
        long j12 = jA;
        for (O o11 : this.f1097K) {
            o11.a(j12, 1, iA, 0, null);
        }
    }

    private void x(H1.e.c cVar, InterfaceC2473q interfaceC2473q) throws J {
        if (!this.f1115n.isEmpty()) {
            ((H1.e.b) this.f1115n.peek()).c(cVar);
            return;
        }
        int i10 = cVar.f6536a;
        if (i10 != 1936286840) {
            if (i10 == 1701671783) {
                w(cVar.f6540b);
                return;
            }
            return;
        }
        Pair pairI = I(cVar.f6540b, interfaceC2473q.getPosition());
        this.f1119r.a((C2463g) pairI.second);
        if (!this.f1099M) {
            this.f1089C = ((Long) pairI.first).longValue();
            this.f1096J.g((p102h2.J) pairI.second);
            this.f1099M = true;
        } else {
            if ((this.f1103b & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 0 || this.f1100N || this.f1119r.c() <= 1) {
                return;
            }
            this.f1101O = interfaceC2473q.getPosition();
        }
    }

    private void y(H1.e.b bVar) throws J {
        C(bVar, this.f1106e, this.f1104c != null, this.f1103b, this.f1110i);
        C0734p c0734pO = o(bVar.f6538c);
        if (c0734pO != null) {
            int size = this.f1106e.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((b) this.f1106e.valueAt(i10)).n(c0734pO);
            }
        }
        if (this.f1087A != -9223372036854775807L) {
            int size2 = this.f1106e.size();
            for (int i11 = 0; i11 < size2; i11++) {
                ((b) this.f1106e.valueAt(i11)).l(this.f1087A);
            }
            this.f1087A = -9223372036854775807L;
        }
    }

    private void z(H1.e.b bVar) {
        int i10 = 0;
        AbstractC0879a.h(this.f1104c == null, "Unexpected moov box.");
        C0734p c0734pO = o(bVar.f6538c);
        H1.e.b bVar2 = (H1.e.b) AbstractC0879a.e(bVar.d(1836475768));
        SparseArray sparseArray = new SparseArray();
        int size = bVar2.f6538c.size();
        long jB = -9223372036854775807L;
        for (int i11 = 0; i11 < size; i11++) {
            H1.e.c cVar = (H1.e.c) bVar2.f6538c.get(i11);
            int i12 = cVar.f6536a;
            if (i12 == 1953654136) {
                Pair pairM = M(cVar.f6540b);
                sparseArray.put(((Integer) pairM.first).intValue(), (c) pairM.second);
            } else if (i12 == 1835362404) {
                jB = B(cVar.f6540b);
            }
        }
        H1.e.b bVarD = bVar.d(1835365473);
        D1.H hI = null;
        D1.H hU = bVarD != null ? B2.b.u(bVarD) : null;
        B b10 = new B();
        H1.e.c cVarE = bVar.e(1969517665);
        if (cVarE != null) {
            hI = B2.b.I(cVarE);
            b10.c(hI);
        }
        D1.H h10 = hI;
        D1.H h11 = new D1.H(B2.b.w(((H1.e.c) AbstractC0879a.e(bVar.e(1836476516))).f6540b));
        List listH = B2.b.H(bVar, b10, jB, c0734pO, (this.f1103b & 16) != 0, false, new p009a8.e() { // from class: B2.e
            @Override // p009a8.e
            public final Object apply(Object obj) {
                return this.f1082q.u((t) obj);
            }
        });
        int size2 = listH.size();
        if (this.f1106e.size() != 0) {
            AbstractC0879a.g(this.f1106e.size() == size2);
            while (i10 < size2) {
                w wVar = (w) listH.get(i10);
                t tVar = wVar.f1234a;
                ((b) this.f1106e.get(tVar.f1199a)).j(wVar, m(sparseArray, tVar.f1199a));
                i10++;
            }
            return;
        }
        String strB = k.b(listH);
        while (i10 < size2) {
            w wVar2 = (w) listH.get(i10);
            t tVar2 = wVar2.f1234a;
            O oF = this.f1096J.f(i10, tVar2.f1200b);
            oF.f(tVar2.f1203e);
            C0739v.b bVarB = tVar2.f1205g.b();
            bVarB.W(strB);
            j.l(tVar2.f1200b, b10, bVarB);
            j.m(tVar2.f1200b, hU, bVarB, tVar2.f1205g.f3354l, h10, h11);
            this.f1106e.put(tVar2.f1199a, new b(oF, wVar2, m(sparseArray, tVar2.f1199a), bVarB.P()));
            this.f1088B = Math.max(this.f1088B, tVar2.f1203e);
            i10++;
            b10 = b10;
        }
        this.f1096J.r();
    }

    @Override // p102h2.InterfaceC2472p
    public void b(long j10, long j11) {
        int size = this.f1106e.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((b) this.f1106e.valueAt(i10)).k();
        }
        this.f1116o.clear();
        this.f1127z = 0;
        this.f1117p.b();
        this.f1087A = j11;
        this.f1115n.clear();
        l();
    }

    @Override // p102h2.InterfaceC2472p
    public void d(p102h2.r rVar) {
        if ((this.f1103b & 32) == 0) {
            rVar = new E2.s(rVar, this.f1102a);
        }
        this.f1096J = rVar;
        l();
        r();
        t tVar = this.f1104c;
        if (tVar != null) {
            C0739v.b bVarB = tVar.f1205g.b();
            bVarB.W(k.a(this.f1104c.f1205g));
            this.f1106e.put(0, new b(this.f1096J.f(0, this.f1104c.f1200b), new w(this.f1104c, new long[0], new int[0], 0, new long[0], new int[0], 0L), new c(0, 0, 0, 0), bVarB.P()));
            this.f1096J.r();
        }
    }

    @Override // p102h2.InterfaceC2472p
    public boolean g(InterfaceC2473q interfaceC2473q) {
        N nB = s.b(interfaceC2473q);
        this.f1120s = nB != null ? AbstractC1937u.G(nB) : AbstractC1937u.F();
        return nB == null;
    }

    @Override // p102h2.InterfaceC2472p
    public int n(InterfaceC2473q interfaceC2473q, I i10) throws J {
        while (true) {
            int i11 = this.f1121t;
            if (i11 != 0) {
                if (i11 == 1) {
                    S(interfaceC2473q);
                } else if (i11 == 2) {
                    T(interfaceC2473q);
                } else if (U(interfaceC2473q)) {
                    return 0;
                }
            } else if (!R(interfaceC2473q)) {
                long j10 = this.f1101O;
                if (j10 == -1) {
                    this.f1117p.d();
                    return -1;
                }
                i10.f36864a = j10;
                this.f1101O = -1L;
                this.f1096J.g(this.f1119r.b());
                this.f1100N = true;
                return 1;
            }
        }
    }

    @Override // p102h2.InterfaceC2472p
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public AbstractC1937u k() {
        return this.f1120s;
    }

    public h(E2.r.a aVar, int i10, M m10, t tVar, List list, O o10) {
        this.f1102a = aVar;
        this.f1103b = i10;
        this.f1112k = m10;
        this.f1104c = tVar;
        this.f1105d = Collections.unmodifiableList(list);
        this.f1118q = o10;
        this.f1113l = new p256s2.c();
        this.f1114m = new H(16);
        this.f1107f = new H(H1.h.f6546a);
        this.f1108g = new H(6);
        this.f1109h = new H();
        byte[] bArr = new byte[16];
        this.f1110i = bArr;
        this.f1111j = new H(bArr);
        this.f1115n = new ArrayDeque();
        this.f1116o = new ArrayDeque();
        this.f1106e = new SparseArray();
        this.f1120s = AbstractC1937u.F();
        this.f1088B = -9223372036854775807L;
        this.f1087A = -9223372036854775807L;
        this.f1089C = -9223372036854775807L;
        this.f1096J = p102h2.r.f37039j;
        this.f1097K = new O[0];
        this.f1098L = new O[0];
        this.f1117p = new H1.k(new H1.k.b() { // from class: B2.g
            @Override // H1.k.b
            public final void a(long j10, H h10) {
                AbstractC2462f.a(j10, h10, this.f1083a.f1098L);
            }
        });
        this.f1119r = new C2464h();
        this.f1101O = -1L;
    }

    @Override // p102h2.InterfaceC2472p
    public void a() {
    }

    protected t u(t tVar) {
        return tVar;
    }
}
