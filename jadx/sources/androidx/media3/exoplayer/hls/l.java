package androidx.media3.exoplayer.hls;

import D1.C0734p;
import D1.C0739v;
import D1.I;
import D1.InterfaceC0730l;
import D1.J;
import D1.X;
import G1.AbstractC0879a;
import G1.AbstractC0899v;
import G1.H;
import G1.Y;
import I1.w;
import L1.M;
import Q1.t;
import Q1.u;
import Z1.B;
import Z1.C1614y;
import Z1.L;
import Z1.b0;
import Z1.c0;
import Z1.d0;
import Z1.n0;
import android.net.Uri;
import android.os.Handler;
import android.util.SparseIntArray;
import androidx.media3.exoplayer.C1849q0;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p023b8.AbstractC1937u;
import p023b8.AbstractC1940x;
import p031c2.A;
import p031c2.F;
import p046d2.m;
import p102h2.C2470n;
import p102h2.O;
import p102h2.r;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
public final class l implements m.b, m.f, d0, r, b0.d {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static final Set f24932o0 = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final L.a f24933A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final int f24934B;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final ArrayList f24936D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final List f24937E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final Runnable f24938F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final Runnable f24939G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final Handler f24940H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final ArrayList f24941I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final Map f24942J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private p003a2.e f24943K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private d[] f24944L;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private Set f24946N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private SparseIntArray f24947O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private O f24948P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private int f24949Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private int f24950R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private boolean f24951S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private boolean f24952T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private int f24953U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private C0739v f24954V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private C0739v f24955W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private boolean f24956X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private n0 f24957Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private Set f24958Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private int[] f24959a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private int f24960b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private boolean f24961c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private boolean[] f24962d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private boolean[] f24963e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private long f24964f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private long f24965g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private boolean f24966h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private boolean f24967i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private boolean f24968j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private boolean f24969k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private long f24970l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private C0734p f24971m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private e f24972n0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f24973q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f24974r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final b f24975s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final androidx.media3.exoplayer.hls.c f24976t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final p046d2.b f24977u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final C0739v f24978v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final u f24979w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final t.a f24980x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final p046d2.k f24981y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final m f24982z = new m("Loader:HlsSampleStreamWrapper");

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final androidx.media3.exoplayer.hls.c.b f24935C = new androidx.media3.exoplayer.hls.c.b();

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int[] f24945M = new int[0];

    public interface b extends d0.a {
        void f();

        void o(Uri uri);
    }

    private static class c implements O {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final C0739v f24983g = new C0739v.b().y0("application/id3").P();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final C0739v f24984h = new C0739v.b().y0("application/x-emsg").P();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p256s2.b f24985a = new p256s2.b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final O f24986b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final C0739v f24987c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private C0739v f24988d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private byte[] f24989e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f24990f;

        public c(O o10, int i10) {
            this.f24986b = o10;
            if (i10 == 1) {
                this.f24987c = f24983g;
            } else {
                if (i10 != 3) {
                    throw new IllegalArgumentException("Unknown metadataType: " + i10);
                }
                this.f24987c = f24984h;
            }
            this.f24989e = new byte[0];
            this.f24990f = 0;
        }

        private boolean h(p256s2.a aVar) {
            C0739v c0739vA = aVar.a();
            return c0739vA != null && Objects.equals(this.f24987c.f3357o, c0739vA.f3357o);
        }

        private void i(int i10) {
            byte[] bArr = this.f24989e;
            if (bArr.length < i10) {
                this.f24989e = Arrays.copyOf(bArr, i10 + (i10 / 2));
            }
        }

        private H j(int i10, int i11) {
            int i12 = this.f24990f - i11;
            H h10 = new H(Arrays.copyOfRange(this.f24989e, i12 - i10, i12));
            byte[] bArr = this.f24989e;
            System.arraycopy(bArr, i12, bArr, 0, i11);
            this.f24990f = i11;
            return h10;
        }

        @Override // p102h2.O
        public void a(long j10, int i10, int i11, int i12, O.a aVar) {
            AbstractC0879a.e(this.f24988d);
            H hJ = j(i11, i12);
            if (!Objects.equals(this.f24988d.f3357o, this.f24987c.f3357o)) {
                if (!"application/x-emsg".equals(this.f24988d.f3357o)) {
                    AbstractC0899v.i("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.f24988d.f3357o);
                    return;
                }
                p256s2.a aVarC = this.f24985a.c(hJ);
                if (!h(aVarC)) {
                    AbstractC0899v.i("HlsSampleStreamWrapper", String.format("Ignoring EMSG. Expected it to contain wrapped %s but actual wrapped format: %s", this.f24987c.f3357o, aVarC.a()));
                    return;
                }
                hJ = new H((byte[]) AbstractC0879a.e(aVarC.c()));
            }
            int iA = hJ.a();
            this.f24986b.c(hJ, iA);
            this.f24986b.a(j10, i10, iA, 0, aVar);
        }

        @Override // p102h2.O
        public int d(InterfaceC0730l interfaceC0730l, int i10, boolean z10, int i11) throws EOFException {
            i(this.f24990f + i10);
            int i12 = interfaceC0730l.read(this.f24989e, this.f24990f, i10);
            if (i12 != -1) {
                this.f24990f += i12;
                return i12;
            }
            if (z10) {
                return -1;
            }
            throw new EOFException();
        }

        @Override // p102h2.O
        public void e(C0739v c0739v) {
            this.f24988d = c0739v;
            this.f24986b.e(this.f24987c);
        }

        @Override // p102h2.O
        public void g(H h10, int i10, int i11) {
            i(this.f24990f + i10);
            h10.q(this.f24989e, this.f24990f, i10);
            this.f24990f += i10;
        }
    }

    private static final class d extends b0 {

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        private final Map f24991H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        private C0734p f24992I;

        private D1.H j0(D1.H h10) {
            if (h10 == null) {
                return null;
            }
            int iE = h10.e();
            int i10 = 0;
            int i11 = 0;
            while (true) {
                if (i11 >= iE) {
                    i11 = -1;
                    break;
                }
                D1.H.a aVarD = h10.d(i11);
                if ((aVarD instanceof p298v2.m) && "com.apple.streaming.transportStreamTimestamp".equals(((p298v2.m) aVarD).f44594b)) {
                    break;
                }
                i11++;
            }
            if (i11 == -1) {
                return h10;
            }
            if (iE == 1) {
                return null;
            }
            D1.H.a[] aVarArr = new D1.H.a[iE - 1];
            while (i10 < iE) {
                if (i10 != i11) {
                    aVarArr[i10 < i11 ? i10 : i10 - 1] = h10.d(i10);
                }
                i10++;
            }
            return new D1.H(aVarArr);
        }

        @Override // Z1.b0, p102h2.O
        public void a(long j10, int i10, int i11, int i12, O.a aVar) {
            super.a(j10, i10, i11, i12, aVar);
        }

        public void k0(C0734p c0734p) {
            this.f24992I = c0734p;
            L();
        }

        public void l0(e eVar) {
            h0(eVar.f24882k);
        }

        @Override // Z1.b0
        public C0739v z(C0739v c0739v) {
            C0734p c0734p;
            C0734p c0734p2 = this.f24992I;
            if (c0734p2 == null) {
                c0734p2 = c0739v.f3361s;
            }
            if (c0734p2 != null && (c0734p = (C0734p) this.f24991H.get(c0734p2.f3278s)) != null) {
                c0734p2 = c0734p;
            }
            D1.H hJ0 = j0(c0739v.f3354l);
            if (c0734p2 != c0739v.f3361s || hJ0 != c0739v.f3354l) {
                c0739v = c0739v.b().c0(c0734p2).r0(hJ0).P();
            }
            return super.z(c0739v);
        }

        private d(p046d2.b bVar, u uVar, t.a aVar, Map map) {
            super(bVar, uVar, aVar);
            this.f24991H = map;
        }
    }

    public l(String str, int i10, b bVar, androidx.media3.exoplayer.hls.c cVar, Map map, p046d2.b bVar2, long j10, C0739v c0739v, u uVar, t.a aVar, p046d2.k kVar, L.a aVar2, int i11) {
        this.f24973q = str;
        this.f24974r = i10;
        this.f24975s = bVar;
        this.f24976t = cVar;
        this.f24942J = map;
        this.f24977u = bVar2;
        this.f24978v = c0739v;
        this.f24979w = uVar;
        this.f24980x = aVar;
        this.f24981y = kVar;
        this.f24933A = aVar2;
        this.f24934B = i11;
        Set set = f24932o0;
        this.f24946N = new HashSet(set.size());
        this.f24947O = new SparseIntArray(set.size());
        this.f24944L = new d[0];
        this.f24963e0 = new boolean[0];
        this.f24962d0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.f24936D = arrayList;
        this.f24937E = Collections.unmodifiableList(arrayList);
        this.f24941I = new ArrayList();
        this.f24938F = new Runnable() { // from class: androidx.media3.exoplayer.hls.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f24930q.W();
            }
        };
        this.f24939G = new Runnable() { // from class: androidx.media3.exoplayer.hls.k
            @Override // java.lang.Runnable
            public final void run() {
                this.f24931q.g0();
            }
        };
        this.f24940H = Y.C();
        this.f24964f0 = j10;
        this.f24965g0 = j10;
    }

    private void B() {
        C0739v c0739v;
        int length = this.f24944L.length;
        int i10 = -2;
        int i11 = -1;
        int i12 = 0;
        while (true) {
            int i13 = 2;
            if (i12 >= length) {
                break;
            }
            String str = ((C0739v) AbstractC0879a.i(this.f24944L[i12].I())).f3357o;
            if (!I.t(str)) {
                i13 = I.o(str) ? 1 : I.s(str) ? 3 : -2;
            }
            if (O(i13) > O(i10)) {
                i11 = i12;
                i10 = i13;
            } else if (i13 == i10 && i11 != -1) {
                i11 = -1;
            }
            i12++;
        }
        X xL = this.f24976t.l();
        int i14 = xL.f3037a;
        this.f24960b0 = -1;
        this.f24959a0 = new int[length];
        for (int i15 = 0; i15 < length; i15++) {
            this.f24959a0[i15] = i15;
        }
        X[] xArr = new X[length];
        int i16 = 0;
        while (i16 < length) {
            C0739v c0739v2 = (C0739v) AbstractC0879a.i(this.f24944L[i16].I());
            if (i16 == i11) {
                C0739v[] c0739vArr = new C0739v[i14];
                for (int i17 = 0; i17 < i14; i17++) {
                    C0739v c0739vC = xL.c(i17);
                    if (i10 == 1 && (c0739v = this.f24978v) != null) {
                        c0739vC = c0739vC.m(c0739v);
                    }
                    c0739vArr[i17] = i14 == 1 ? c0739v2.m(c0739vC) : H(c0739vC, c0739v2, true);
                }
                xArr[i16] = new X(this.f24973q, c0739vArr);
                this.f24960b0 = i16;
            } else {
                C0739v c0739v3 = (i10 == 2 && I.o(c0739v2.f3357o)) ? this.f24978v : null;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.f24973q);
                sb2.append(":muxed:");
                sb2.append(i16 < i11 ? i16 : i16 - 1);
                xArr[i16] = new X(sb2.toString(), H(c0739v3, c0739v2, false));
            }
            i16++;
        }
        this.f24957Y = G(xArr);
        AbstractC0879a.g(this.f24958Z == null);
        this.f24958Z = Collections.EMPTY_SET;
    }

    private boolean C(int i10) {
        for (int i11 = i10; i11 < this.f24936D.size(); i11++) {
            if (((e) this.f24936D.get(i11)).x()) {
                return false;
            }
        }
        e eVar = (e) this.f24936D.get(i10);
        for (int i12 = 0; i12 < this.f24944L.length; i12++) {
            if (this.f24944L[i12].F() > eVar.n(i12)) {
                return false;
            }
        }
        return true;
    }

    private static C2470n E(int i10, int i11) {
        AbstractC0899v.i("HlsSampleStreamWrapper", "Unmapped track with id " + i10 + " of type " + i11);
        return new C2470n();
    }

    private b0 F(int i10, int i11) {
        int length = this.f24944L.length;
        boolean z10 = true;
        if (i11 != 1 && i11 != 2) {
            z10 = false;
        }
        d dVar = new d(this.f24977u, this.f24979w, this.f24980x, this.f24942J);
        dVar.d0(this.f24964f0);
        if (z10) {
            dVar.k0(this.f24971m0);
        }
        dVar.c0(this.f24970l0);
        e eVar = this.f24972n0;
        if (eVar != null) {
            dVar.l0(eVar);
        }
        dVar.f0(this);
        int i12 = length + 1;
        int[] iArrCopyOf = Arrays.copyOf(this.f24945M, i12);
        this.f24945M = iArrCopyOf;
        iArrCopyOf[length] = i10;
        this.f24944L = (d[]) Y.Y0(this.f24944L, dVar);
        boolean[] zArrCopyOf = Arrays.copyOf(this.f24963e0, i12);
        this.f24963e0 = zArrCopyOf;
        zArrCopyOf[length] = z10;
        this.f24961c0 |= z10;
        this.f24946N.add(Integer.valueOf(i11));
        this.f24947O.append(i11, length);
        if (O(i11) > O(this.f24949Q)) {
            this.f24950R = length;
            this.f24949Q = i11;
        }
        this.f24962d0 = Arrays.copyOf(this.f24962d0, i12);
        return dVar;
    }

    private n0 G(X[] xArr) {
        for (int i10 = 0; i10 < xArr.length; i10++) {
            X x10 = xArr[i10];
            C0739v[] c0739vArr = new C0739v[x10.f3037a];
            for (int i11 = 0; i11 < x10.f3037a; i11++) {
                C0739v c0739vC = x10.c(i11);
                c0739vArr[i11] = c0739vC.c(this.f24979w.b(c0739vC));
            }
            xArr[i10] = new X(x10.f3038b, c0739vArr);
        }
        return new n0(xArr);
    }

    private static C0739v H(C0739v c0739v, C0739v c0739v2, boolean z10) {
        String strD;
        String strG;
        if (c0739v == null) {
            return c0739v2;
        }
        int iK = I.k(c0739v2.f3357o);
        if (Y.V(c0739v.f3353k, iK) == 1) {
            strD = Y.W(c0739v.f3353k, iK);
            strG = I.g(strD);
        } else {
            strD = I.d(c0739v.f3353k, c0739v2.f3357o);
            strG = c0739v2.f3357o;
        }
        C0739v.b bVarU = c0739v2.b().j0(c0739v.f3343a).l0(c0739v.f3344b).m0(c0739v.f3345c).n0(c0739v.f3346d).A0(c0739v.f3347e).w0(c0739v.f3348f).S(z10 ? c0739v.f3350h : -1).t0(z10 ? c0739v.f3351i : -1).U(strD);
        if (iK == 2) {
            bVarU.F0(c0739v.f3364v).h0(c0739v.f3365w).f0(c0739v.f3368z);
        }
        if (strG != null) {
            bVarU.y0(strG);
        }
        int i10 = c0739v.f3332G;
        if (i10 != -1 && iK == 1) {
            bVarU.T(i10);
        }
        D1.H hB = c0739v.f3354l;
        if (hB != null) {
            D1.H h10 = c0739v2.f3354l;
            if (h10 != null) {
                hB = h10.b(hB);
            }
            bVarU.r0(hB);
        }
        return bVarU.P();
    }

    private void I(int i10) {
        AbstractC0879a.g(!this.f24982z.j());
        while (true) {
            if (i10 >= this.f24936D.size()) {
                i10 = -1;
                break;
            } else if (C(i10)) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 == -1) {
            return;
        }
        long j10 = M().f19837h;
        e eVarJ = J(i10);
        if (this.f24936D.isEmpty()) {
            this.f24965g0 = this.f24964f0;
        } else {
            ((e) AbstractC1940x.d(this.f24936D)).q();
        }
        this.f24968j0 = false;
        this.f24933A.y(this.f24949Q, eVarJ.f19836g, j10);
    }

    private e J(int i10) {
        e eVar = (e) this.f24936D.get(i10);
        ArrayList arrayList = this.f24936D;
        Y.j1(arrayList, i10, arrayList.size());
        for (int i11 = 0; i11 < this.f24944L.length; i11++) {
            this.f24944L[i11].w(eVar.n(i11));
        }
        return eVar;
    }

    private boolean K(e eVar) {
        int i10 = eVar.f24882k;
        int length = this.f24944L.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (this.f24962d0[i11] && this.f24944L[i11].S() == i10) {
                return false;
            }
        }
        return true;
    }

    private static boolean L(C0739v c0739v, C0739v c0739v2) {
        String str = c0739v.f3357o;
        String str2 = c0739v2.f3357o;
        int iK = I.k(str);
        if (iK != 3) {
            return iK == I.k(str2);
        }
        if (Objects.equals(str, str2)) {
            return !("application/cea-608".equals(str) || "application/cea-708".equals(str)) || c0739v.f3337L == c0739v2.f3337L;
        }
        return false;
    }

    private e M() {
        ArrayList arrayList = this.f24936D;
        return (e) arrayList.get(arrayList.size() - 1);
    }

    private O N(int i10, int i11) {
        AbstractC0879a.a(f24932o0.contains(Integer.valueOf(i11)));
        int i12 = this.f24947O.get(i11, -1);
        if (i12 == -1) {
            return null;
        }
        if (this.f24946N.add(Integer.valueOf(i11))) {
            this.f24945M[i12] = i10;
        }
        return this.f24945M[i12] == i10 ? this.f24944L[i12] : E(i10, i11);
    }

    private static int O(int i10) {
        if (i10 == 1) {
            return 2;
        }
        if (i10 != 2) {
            return i10 != 3 ? 0 : 1;
        }
        return 3;
    }

    private void P(e eVar) {
        this.f24972n0 = eVar;
        this.f24954V = eVar.f19833d;
        this.f24965g0 = -9223372036854775807L;
        this.f24936D.add(eVar);
        AbstractC1937u.a aVarS = AbstractC1937u.s();
        for (d dVar : this.f24944L) {
            aVarS.a(Integer.valueOf(dVar.J()));
        }
        eVar.p(this, aVarS.k());
        for (d dVar2 : this.f24944L) {
            dVar2.l0(eVar);
            if (eVar.x()) {
                dVar2.i0();
            }
        }
    }

    private static boolean Q(p003a2.e eVar) {
        return eVar instanceof e;
    }

    private boolean R() {
        return this.f24965g0 != -9223372036854775807L;
    }

    private void U() {
        int i10 = this.f24957Y.f19435a;
        int[] iArr = new int[i10];
        this.f24959a0 = iArr;
        Arrays.fill(iArr, -1);
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = 0;
            while (true) {
                d[] dVarArr = this.f24944L;
                if (i12 >= dVarArr.length) {
                    break;
                }
                if (L((C0739v) AbstractC0879a.i(dVarArr[i12].I()), this.f24957Y.b(i11).c(0))) {
                    this.f24959a0[i11] = i12;
                    break;
                }
                i12++;
            }
        }
        Iterator it = this.f24941I.iterator();
        while (it.hasNext()) {
            ((h) it.next()).a();
        }
    }

    private void V(e eVar) {
        if (this.f24936D.isEmpty()) {
            return;
        }
        if (!M().r()) {
            I(this.f24936D.size() - 1);
        }
        if (eVar.f24885n && eVar.x()) {
            for (int size = this.f24936D.size() - 1; size >= 0; size--) {
                long j10 = ((e) this.f24936D.get(size)).f19836g;
                long j11 = eVar.f19836g;
                if (j10 < j11) {
                    return;
                }
                if (j10 == j11 && C(size)) {
                    I(size);
                    eVar.j();
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W() {
        if (!this.f24956X && this.f24959a0 == null && this.f24951S) {
            for (d dVar : this.f24944L) {
                if (dVar.I() == null) {
                    return;
                }
            }
            if (this.f24957Y != null) {
                U();
                return;
            }
            B();
            p0();
            this.f24975s.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g0() {
        this.f24951S = true;
        W();
    }

    private void k0() {
        for (d dVar : this.f24944L) {
            dVar.Y(this.f24966h0);
        }
        this.f24966h0 = false;
    }

    private boolean l0(long j10, e eVar) throws Throwable {
        boolean zB0;
        int length = this.f24944L.length;
        int i10 = 0;
        while (true) {
            boolean z10 = true;
            if (i10 >= length) {
                return true;
            }
            d dVar = this.f24944L[i10];
            if (eVar != null) {
                zB0 = dVar.a0(eVar.n(i10));
            } else {
                long jC = c();
                if (jC != Long.MIN_VALUE && j10 >= jC) {
                    z10 = false;
                }
                zB0 = dVar.b0(j10, z10);
            }
            if (!zB0 && (this.f24963e0[i10] || !this.f24961c0)) {
                return false;
            }
            i10++;
        }
    }

    private void p0() {
        this.f24952T = true;
    }

    private void u0(c0[] c0VarArr) {
        this.f24941I.clear();
        for (c0 c0Var : c0VarArr) {
            if (c0Var != null) {
                this.f24941I.add((h) c0Var);
            }
        }
    }

    private void z() {
        AbstractC0879a.g(this.f24952T);
        AbstractC0879a.e(this.f24957Y);
        AbstractC0879a.e(this.f24958Z);
    }

    public int A(int i10) {
        z();
        AbstractC0879a.e(this.f24959a0);
        int i11 = this.f24959a0[i10];
        if (i11 == -1) {
            return this.f24958Z.contains(this.f24957Y.b(i10)) ? -3 : -2;
        }
        boolean[] zArr = this.f24962d0;
        if (zArr[i11]) {
            return -2;
        }
        zArr[i11] = true;
        return i11;
    }

    public void D() {
        if (this.f24952T) {
            return;
        }
        a(new C1849q0.b().f(this.f24964f0).d());
    }

    public boolean S(int i10) {
        return !R() && this.f24944L[i10].N(this.f24968j0);
    }

    public boolean T() {
        return this.f24949Q == 2;
    }

    public void X() {
        this.f24982z.b();
        this.f24976t.r();
    }

    public void Y(int i10) {
        X();
        this.f24944L[i10].P();
    }

    @Override // d2.m.b
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public void p(p003a2.e eVar, long j10, long j11, boolean z10) {
        this.f24943K = null;
        C1614y c1614y = new C1614y(eVar.f19830a, eVar.f19831b, eVar.f(), eVar.e(), j10, j11, eVar.a());
        this.f24981y.c(eVar.f19830a);
        this.f24933A.m(c1614y, eVar.f19832c, this.f24974r, eVar.f19833d, eVar.f19834e, eVar.f19835f, eVar.f19836g, eVar.f19837h);
        if (z10) {
            return;
        }
        if (R() || this.f24953U == 0) {
            k0();
        }
        if (this.f24953U > 0) {
            this.f24975s.g(this);
        }
    }

    @Override // Z1.d0
    public boolean a(C1849q0 c1849q0) {
        List list;
        long j10;
        long j11;
        if (this.f24968j0 || this.f24982z.j() || this.f24982z.i()) {
            return false;
        }
        if (R()) {
            List list2 = Collections.EMPTY_LIST;
            long j12 = this.f24965g0;
            for (d dVar : this.f24944L) {
                dVar.d0(this.f24965g0);
            }
            list = list2;
            j10 = j12;
            j11 = j10;
        } else {
            List list3 = this.f24937E;
            e eVarM = M();
            long jO = (eVarM.h() && eVarM.r()) ? eVarM.o() : Math.max(this.f24964f0, eVarM.f19836g);
            long jMax = this.f24964f0;
            if (this.f24951S) {
                for (d dVar2 : this.f24944L) {
                    jMax = Math.max(jMax, dVar2.D());
                }
            }
            list = list3;
            j10 = jO;
            j11 = jMax;
        }
        this.f24935C.a();
        this.f24976t.f(c1849q0, j10, j11, list, this.f24952T || !list.isEmpty(), this.f24935C);
        androidx.media3.exoplayer.hls.c.b bVar = this.f24935C;
        boolean z10 = bVar.f24855b;
        p003a2.e eVar = bVar.f24854a;
        Uri uri = bVar.f24856c;
        if (z10) {
            this.f24965g0 = -9223372036854775807L;
            this.f24968j0 = true;
            return true;
        }
        if (eVar == null) {
            if (uri != null) {
                this.f24975s.o(uri);
            }
            return false;
        }
        if (Q(eVar)) {
            e eVar2 = (e) eVar;
            V(eVar2);
            P(eVar2);
        }
        this.f24943K = eVar;
        this.f24982z.n(eVar, this, this.f24981y.b(eVar.f19832c));
        return true;
    }

    @Override // d2.m.b
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public void w(p003a2.e eVar, long j10, long j11) {
        this.f24943K = null;
        this.f24976t.t(eVar);
        C1614y c1614y = new C1614y(eVar.f19830a, eVar.f19831b, eVar.f(), eVar.e(), j10, j11, eVar.a());
        this.f24981y.c(eVar.f19830a);
        this.f24933A.p(c1614y, eVar.f19832c, this.f24974r, eVar.f19833d, eVar.f19834e, eVar.f19835f, eVar.f19836g, eVar.f19837h);
        if (this.f24952T) {
            this.f24975s.g(this);
        } else {
            a(new C1849q0.b().f(this.f24964f0).d());
        }
    }

    @Override // Z1.b0.d
    public void b(C0739v c0739v) {
        this.f24940H.post(this.f24938F);
    }

    @Override // d2.m.b
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public m.c t(p003a2.e eVar, long j10, long j11, IOException iOException, int i10) {
        m.c cVarH;
        int i11;
        boolean zQ = Q(eVar);
        if (zQ && !((e) eVar).r() && (iOException instanceof w) && ((i11 = ((w) iOException).f7476t) == 410 || i11 == 404)) {
            return m.f34158d;
        }
        long jA = eVar.a();
        C1614y c1614y = new C1614y(eVar.f19830a, eVar.f19831b, eVar.f(), eVar.e(), j10, j11, jA);
        d2.k.c cVar = new d2.k.c(c1614y, new B(eVar.f19832c, this.f24974r, eVar.f19833d, eVar.f19834e, eVar.f19835f, Y.B1(eVar.f19836g), Y.B1(eVar.f19837h)), iOException, i10);
        d2.k.b bVarD = this.f24981y.d(F.c(this.f24976t.m()), cVar);
        boolean zQ2 = (bVarD == null || bVarD.f34152a != 2) ? false : this.f24976t.q(eVar, bVarD.f34153b);
        if (zQ2) {
            if (zQ && jA == 0) {
                ArrayList arrayList = this.f24936D;
                AbstractC0879a.g(((e) arrayList.remove(arrayList.size() - 1)) == eVar);
                if (this.f24936D.isEmpty()) {
                    this.f24965g0 = this.f24964f0;
                } else {
                    ((e) AbstractC1940x.d(this.f24936D)).q();
                }
            }
            cVarH = m.f34160f;
        } else {
            long jA2 = this.f24981y.a(cVar);
            cVarH = jA2 != -9223372036854775807L ? m.h(false, jA2) : m.f34161g;
        }
        m.c cVar2 = cVarH;
        boolean zC = cVar2.c();
        this.f24933A.r(c1614y, eVar.f19832c, this.f24974r, eVar.f19833d, eVar.f19834e, eVar.f19835f, eVar.f19836g, eVar.f19837h, iOException, !zC);
        if (!zC) {
            this.f24943K = null;
            this.f24981y.c(eVar.f19830a);
        }
        if (zQ2) {
            if (!this.f24952T) {
                a(new C1849q0.b().f(this.f24964f0).d());
                return cVar2;
            }
            this.f24975s.g(this);
        }
        return cVar2;
    }

    @Override // Z1.d0
    public long c() {
        if (R()) {
            return this.f24965g0;
        }
        if (this.f24968j0) {
            return Long.MIN_VALUE;
        }
        return M().f19837h;
    }

    @Override // d2.m.b
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public void n(p003a2.e eVar, long j10, long j11, int i10) {
        this.f24933A.v(i10 == 0 ? new C1614y(eVar.f19830a, eVar.f19831b, j10) : new C1614y(eVar.f19830a, eVar.f19831b, eVar.f(), eVar.e(), j10, j11, eVar.a()), eVar.f19832c, this.f24974r, eVar.f19833d, eVar.f19834e, eVar.f19835f, eVar.f19836g, eVar.f19837h, i10);
    }

    @Override // Z1.d0
    public boolean d() {
        return this.f24982z.j();
    }

    public void d0() {
        this.f24946N.clear();
    }

    public long e(long j10, M m10) {
        return this.f24976t.c(j10, m10);
    }

    public boolean e0(Uri uri, d2.k.c cVar, boolean z10) {
        d2.k.b bVarD;
        if (this.f24976t.s(uri)) {
            return this.f24976t.u(uri, (z10 || (bVarD = this.f24981y.d(F.c(this.f24976t.m()), cVar)) == null || bVarD.f34152a != 2) ? -9223372036854775807L : bVarD.f34153b);
        }
        return true;
    }

    @Override // p102h2.r
    public O f(int i10, int i11) {
        O oF;
        if (!f24932o0.contains(Integer.valueOf(i11))) {
            int i12 = 0;
            while (true) {
                O[] oArr = this.f24944L;
                if (i12 >= oArr.length) {
                    oF = null;
                    break;
                }
                if (this.f24945M[i12] == i10) {
                    oF = oArr[i12];
                    break;
                }
                i12++;
            }
        } else {
            oF = N(i10, i11);
        }
        if (oF == null) {
            if (this.f24969k0) {
                return E(i10, i11);
            }
            oF = F(i10, i11);
        }
        if (i11 != 5) {
            return oF;
        }
        if (this.f24948P == null) {
            this.f24948P = new c(oF, this.f24934B);
        }
        return this.f24948P;
    }

    public void f0() {
        if (this.f24936D.isEmpty()) {
            return;
        }
        final e eVar = (e) AbstractC1940x.d(this.f24936D);
        int iD = this.f24976t.d(eVar);
        if (iD == 1) {
            if (eVar.r()) {
                return;
            }
            eVar.w(this.f24976t.j(eVar));
        } else if (iD == 0) {
            this.f24940H.post(new Runnable() { // from class: androidx.media3.exoplayer.hls.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f24928q.f24975s.o(eVar.f24884m);
                }
            });
        } else if (iD == 2 && !this.f24968j0 && this.f24982z.j()) {
            this.f24982z.f();
        }
    }

    @Override // Z1.d0
    public long h() {
        if (this.f24968j0) {
            return Long.MIN_VALUE;
        }
        if (R()) {
            return this.f24965g0;
        }
        long jMax = this.f24964f0;
        e eVarM = M();
        if (!eVarM.h()) {
            if (this.f24936D.size() > 1) {
                ArrayList arrayList = this.f24936D;
                eVarM = (e) arrayList.get(arrayList.size() - 2);
            } else {
                eVarM = null;
            }
        }
        if (eVarM != null) {
            jMax = Math.max(jMax, eVarM.f19837h);
        }
        if (this.f24951S) {
            for (d dVar : this.f24944L) {
                jMax = Math.max(jMax, dVar.C());
            }
        }
        return jMax;
    }

    public void h0(X[] xArr, int i10, int... iArr) {
        this.f24957Y = G(xArr);
        this.f24958Z = new HashSet();
        for (int i11 : iArr) {
            this.f24958Z.add(this.f24957Y.b(i11));
        }
        this.f24960b0 = i10;
        Handler handler = this.f24940H;
        final b bVar = this.f24975s;
        Objects.requireNonNull(bVar);
        handler.post(new Runnable() { // from class: R1.g
            @Override // java.lang.Runnable
            public final void run() {
                bVar.f();
            }
        });
        p0();
    }

    @Override // Z1.d0
    public void i(long j10) {
        if (this.f24982z.i() || R()) {
            return;
        }
        if (this.f24982z.j()) {
            AbstractC0879a.e(this.f24943K);
            if (this.f24976t.z(j10, this.f24943K, this.f24937E)) {
                this.f24982z.f();
                return;
            }
            return;
        }
        int size = this.f24937E.size();
        while (size > 0 && this.f24976t.d((e) this.f24937E.get(size - 1)) == 2) {
            size--;
        }
        if (size < this.f24937E.size()) {
            I(size);
        }
        int i10 = this.f24976t.i(j10, this.f24937E);
        if (i10 < this.f24936D.size()) {
            I(i10);
        }
    }

    public int i0(int i10, L1.F f10, K1.f fVar, int i11) {
        if (R()) {
            return -3;
        }
        int i12 = 0;
        if (!this.f24936D.isEmpty()) {
            int i13 = 0;
            while (i13 < this.f24936D.size() - 1 && K((e) this.f24936D.get(i13))) {
                i13++;
            }
            Y.j1(this.f24936D, 0, i13);
            e eVar = (e) this.f24936D.get(0);
            C0739v c0739v = eVar.f19833d;
            if (!c0739v.equals(this.f24955W)) {
                this.f24933A.j(this.f24974r, c0739v, eVar.f19834e, eVar.f19835f, eVar.f19836g);
            }
            this.f24955W = c0739v;
        }
        if (!this.f24936D.isEmpty() && !((e) this.f24936D.get(0)).r()) {
            return -3;
        }
        int iU = this.f24944L[i10].U(f10, fVar, i11, this.f24968j0);
        if (iU == -5) {
            C0739v c0739vM = (C0739v) AbstractC0879a.e(f10.f8466b);
            if (i10 == this.f24950R) {
                int iE = p066e8.f.e(this.f24944L[i10].S());
                while (i12 < this.f24936D.size() && ((e) this.f24936D.get(i12)).f24882k != iE) {
                    i12++;
                }
                c0739vM = c0739vM.m(i12 < this.f24936D.size() ? ((e) this.f24936D.get(i12)).f19833d : (C0739v) AbstractC0879a.e(this.f24954V));
            }
            f10.f8466b = c0739vM;
        }
        return iU;
    }

    public void j0() {
        if (this.f24952T) {
            for (d dVar : this.f24944L) {
                dVar.T();
            }
        }
        this.f24976t.v();
        this.f24982z.m(this);
        this.f24940H.removeCallbacksAndMessages(null);
        this.f24956X = true;
        this.f24941I.clear();
    }

    public boolean m0(long j10, boolean z10) {
        e eVar;
        this.f24964f0 = j10;
        if (R()) {
            this.f24965g0 = j10;
            return true;
        }
        if (!this.f24976t.n()) {
            eVar = null;
            break;
        }
        int i10 = 0;
        while (true) {
            if (i10 >= this.f24936D.size()) {
                eVar = null;
                break;
            }
            eVar = (e) this.f24936D.get(i10);
            if (eVar.f19836g == j10) {
                break;
            }
            i10++;
        }
        if (this.f24951S && !z10 && !this.f24936D.isEmpty() && l0(j10, eVar)) {
            return false;
        }
        this.f24965g0 = j10;
        this.f24968j0 = false;
        this.f24936D.clear();
        if (this.f24982z.j()) {
            if (this.f24951S) {
                for (d dVar : this.f24944L) {
                    dVar.s();
                }
            }
            this.f24982z.f();
        } else {
            this.f24982z.g();
            k0();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0114  */
    public boolean n0(A[] aArr, boolean[] zArr, c0[] c0VarArr, boolean[] zArr2, long j10, boolean z10) {
        boolean z11;
        z();
        int i10 = this.f24953U;
        int i11 = 0;
        for (int i12 = 0; i12 < aArr.length; i12++) {
            h hVar = (h) c0VarArr[i12];
            if (hVar != null && (aArr[i12] == null || !zArr[i12])) {
                this.f24953U--;
                hVar.d();
                c0VarArr[i12] = null;
            }
        }
        boolean z12 = z10 || (!this.f24967i0 ? j10 == this.f24964f0 : i10 != 0);
        A aM = this.f24976t.m();
        boolean z13 = z12;
        A a10 = aM;
        for (int i13 = 0; i13 < aArr.length; i13++) {
            A a11 = aArr[i13];
            if (a11 != null) {
                int iD = this.f24957Y.d(a11.l());
                if (iD == this.f24960b0) {
                    this.f24976t.y(a11);
                    a10 = a11;
                }
                if (c0VarArr[i13] == null) {
                    this.f24953U++;
                    h hVar2 = new h(this, iD);
                    c0VarArr[i13] = hVar2;
                    zArr2[i13] = true;
                    if (this.f24959a0 != null) {
                        hVar2.a();
                        if (!z13) {
                            d dVar = this.f24944L[this.f24959a0[iD]];
                            z13 = (dVar.F() == 0 || dVar.b0(j10, true)) ? false : true;
                        }
                    }
                }
            }
        }
        if (this.f24953U == 0) {
            this.f24976t.v();
            this.f24955W = null;
            this.f24966h0 = true;
            this.f24936D.clear();
            if (this.f24982z.j()) {
                if (this.f24951S) {
                    d[] dVarArr = this.f24944L;
                    int length = dVarArr.length;
                    while (i11 < length) {
                        dVarArr[i11].s();
                        i11++;
                    }
                }
                this.f24982z.f();
            } else {
                k0();
            }
        } else {
            if (this.f24936D.isEmpty() || Objects.equals(a10, aM)) {
                z11 = z10;
            } else {
                if (!this.f24967i0) {
                    long j11 = j10 < 0 ? -j10 : 0L;
                    e eVarM = M();
                    A a12 = a10;
                    a12.r(j10, j11, -9223372036854775807L, this.f24937E, this.f24976t.a(eVarM, j10));
                    if (a12.o() == this.f24976t.l().d(eVarM.f19833d)) {
                        z11 = z10;
                    }
                }
                this.f24966h0 = true;
                z11 = true;
                z13 = true;
            }
            if (z13) {
                m0(j10, z11);
                while (i11 < c0VarArr.length) {
                    if (c0VarArr[i11] != null) {
                        zArr2[i11] = true;
                    }
                    i11++;
                }
            }
        }
        u0(c0VarArr);
        this.f24967i0 = true;
        return z13;
    }

    @Override // d2.m.f
    public void o() {
        for (d dVar : this.f24944L) {
            dVar.V();
        }
    }

    public void o0(C0734p c0734p) {
        if (Objects.equals(this.f24971m0, c0734p)) {
            return;
        }
        this.f24971m0 = c0734p;
        int i10 = 0;
        while (true) {
            d[] dVarArr = this.f24944L;
            if (i10 >= dVarArr.length) {
                return;
            }
            if (this.f24963e0[i10]) {
                dVarArr[i10].k0(c0734p);
            }
            i10++;
        }
    }

    public void q() throws J {
        X();
        if (this.f24968j0 && !this.f24952T) {
            throw J.a("Loading finished before preparation is complete.", null);
        }
    }

    public void q0(boolean z10) {
        this.f24976t.x(z10);
    }

    @Override // p102h2.r
    public void r() {
        this.f24969k0 = true;
        this.f24940H.post(this.f24939G);
    }

    public void r0(long j10) {
        if (this.f24970l0 != j10) {
            this.f24970l0 = j10;
            for (d dVar : this.f24944L) {
                dVar.c0(j10);
            }
        }
    }

    public int s0(int i10, long j10) throws Throwable {
        if (R()) {
            return 0;
        }
        d dVar = this.f24944L[i10];
        int iH = dVar.H(j10, this.f24968j0);
        e eVar = (e) AbstractC1940x.e(this.f24936D, null);
        if (eVar != null && !eVar.r()) {
            iH = Math.min(iH, eVar.n(i10) - dVar.F());
        }
        dVar.g0(iH);
        return iH;
    }

    public void t0(int i10) {
        z();
        AbstractC0879a.e(this.f24959a0);
        int i11 = this.f24959a0[i10];
        AbstractC0879a.g(this.f24962d0[i11]);
        this.f24962d0[i11] = false;
    }

    public n0 u() {
        z();
        return this.f24957Y;
    }

    public void v(long j10, boolean z10) {
        if (!this.f24951S || R()) {
            return;
        }
        int length = this.f24944L.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f24944L[i10].r(j10, z10, this.f24962d0[i10]);
        }
    }

    @Override // p102h2.r
    public void g(p102h2.J j10) {
    }
}
