package androidx.media3.exoplayer;

import D1.C0720b;
import D1.C0739v;
import G1.AbstractC0879a;
import G1.AbstractC0899v;
import G1.C0890l;
import G1.InterfaceC0887i;
import M1.InterfaceC0978a;
import M1.K1;
import Q1.InterfaceC1257m;
import Z1.C1592b;
import android.content.Context;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p023b8.AbstractC1937u;

/* JADX INFO: renamed from: androidx.media3.exoplayer.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1845o0 implements Handler.Callback, Z1.C.a, c2.G.a, J0.d, C1836k.a, L0.a, C1828g.a, p074f2.s {

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private static final long f25085z0 = G1.Y.B1(10000);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final D1.V.d f25086A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final D1.V.b f25087B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final long f25088C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final boolean f25089D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final C1836k f25090E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final ArrayList f25091F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final InterfaceC0887i f25092G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final f f25093H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final C1856u0 f25094I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final J0 f25095J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final L1.G f25096K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final long f25097L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private final K1 f25098M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final boolean f25099N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private final InterfaceC0978a f25100O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final G1.r f25101P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final boolean f25102Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private final C1828g f25103R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private L1.M f25104S;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private L1.M f25106U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private boolean f25107V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private boolean f25108W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private h f25109X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private K0 f25110Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private e f25111Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private boolean f25112a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private boolean f25113b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private boolean f25114c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private boolean f25115d0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private boolean f25117f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private int f25118g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private boolean f25119h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private boolean f25120i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private boolean f25121j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private boolean f25122k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private int f25123l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private h f25124m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private long f25125n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private long f25126o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f25127p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final P0[] f25128q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private boolean f25129q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final O0[] f25130r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private C1851s f25131r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean[] f25132s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private long f25133s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final p031c2.G f25134t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final p031c2.H f25136u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private ExoPlayer.c f25137u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final InterfaceC1847p0 f25138v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final p046d2.d f25140w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final G1.r f25142x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private boolean f25143x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final L1.I f25144y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Looper f25146z;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private long f25141w0 = -9223372036854775807L;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private float f25145y0 = 1.0f;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private L1.L f25105T = L1.L.f8474i;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private long f25135t0 = -9223372036854775807L;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private long f25116e0 = -9223372036854775807L;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private D1.V f25139v0 = D1.V.f2983a;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.o0$a */
    class a implements N0.a {
        a() {
        }

        @Override // androidx.media3.exoplayer.N0.a
        public void a() {
            C1845o0.this.f25121j0 = true;
        }

        @Override // androidx.media3.exoplayer.N0.a
        public void b() {
            if (C1845o0.this.h0() || C1845o0.this.f25122k0) {
                C1845o0.this.f25142x.j(2);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.o0$b */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f25148a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Z1.e0 f25149b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f25150c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f25151d;

        /* synthetic */ b(List list, Z1.e0 e0Var, int i10, long j10, a aVar) {
            this(list, e0Var, i10, j10);
        }

        private b(List list, Z1.e0 e0Var, int i10, long j10) {
            this.f25148a = list;
            this.f25149b = e0Var;
            this.f25150c = i10;
            this.f25151d = j10;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.o0$c */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f25152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f25153b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f25154c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Z1.e0 f25155d;

        public c(int i10, int i11, int i12, Z1.e0 e0Var) {
            this.f25152a = i10;
            this.f25153b = i11;
            this.f25154c = i12;
            this.f25155d = e0Var;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.o0$d */
    private static final class d implements Comparable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final L0 f25156q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f25157r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public long f25158s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f25159t;

        public d(L0 l10) {
            this.f25156q = l10;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            Object obj = this.f25159t;
            if ((obj == null) != (dVar.f25159t == null)) {
                return obj != null ? -1 : 1;
            }
            if (obj == null) {
                return 0;
            }
            int i10 = this.f25157r - dVar.f25157r;
            return i10 != 0 ? i10 : Long.compare(this.f25158s, dVar.f25158s);
        }

        public void f(int i10, long j10, Object obj) {
            this.f25157r = i10;
            this.f25158s = j10;
            this.f25159t = obj;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.o0$e */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f25160a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public K0 f25161b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f25162c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f25163d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f25164e;

        public e(K0 k10) {
            this.f25161b = k10;
        }

        public void b(int i10) {
            this.f25160a |= i10 > 0;
            this.f25162c += i10;
        }

        public void c(K0 k10) {
            this.f25160a |= this.f25161b != k10;
            this.f25161b = k10;
        }

        public void d(int i10) {
            if (this.f25163d && this.f25164e != 5) {
                AbstractC0879a.a(i10 == 5);
                return;
            }
            this.f25160a = true;
            this.f25163d = true;
            this.f25164e = i10;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.o0$f */
    public interface f {
        void a(e eVar);
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.o0$g */
    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Z1.D.b f25165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f25166b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f25167c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f25168d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f25169e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f25170f;

        public g(Z1.D.b bVar, long j10, long j11, boolean z10, boolean z11, boolean z12) {
            this.f25165a = bVar;
            this.f25166b = j10;
            this.f25167c = j11;
            this.f25168d = z10;
            this.f25169e = z11;
            this.f25170f = z12;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.o0$h */
    private static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final D1.V f25171a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f25172b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f25173c;

        public h(D1.V v10, int i10, long j10) {
            this.f25171a = v10;
            this.f25172b = i10;
            this.f25173c = j10;
        }
    }

    public C1845o0(Context context, N0[] n0Arr, N0[] n0Arr2, p031c2.G g10, p031c2.H h10, InterfaceC1847p0 interfaceC1847p0, p046d2.d dVar, int i10, boolean z10, InterfaceC0978a interfaceC0978a, L1.M m10, L1.G g11, long j10, boolean z11, boolean z12, Looper looper, InterfaceC0887i interfaceC0887i, f fVar, K1 k10, L1.I i11, ExoPlayer.c cVar, final p074f2.s sVar) {
        this.f25093H = fVar;
        this.f25134t = g10;
        this.f25136u = h10;
        this.f25138v = interfaceC1847p0;
        this.f25140w = dVar;
        this.f25118g0 = i10;
        this.f25119h0 = z10;
        this.f25104S = m10;
        this.f25096K = g11;
        this.f25097L = j10;
        this.f25133s0 = j10;
        this.f25113b0 = z11;
        this.f25099N = z12;
        this.f25092G = interfaceC0887i;
        this.f25098M = k10;
        this.f25137u0 = cVar;
        this.f25100O = interfaceC0978a;
        this.f25088C = interfaceC1847p0.c(k10);
        this.f25089D = interfaceC1847p0.b(k10);
        K0 k0K = K0.k(h10);
        this.f25110Y = k0K;
        this.f25111Z = new e(k0K);
        this.f25130r = new O0[n0Arr.length];
        this.f25132s = new boolean[n0Arr.length];
        O0.a aVarD = g10.d();
        this.f25128q = new P0[n0Arr.length];
        boolean z13 = false;
        for (int i12 = 0; i12 < n0Arr.length; i12++) {
            n0Arr[i12].D(i12, k10, interfaceC0887i);
            this.f25130r[i12] = n0Arr[i12].G();
            if (aVarD != null) {
                this.f25130r[i12].H(aVarD);
            }
            N0 n10 = n0Arr2[i12];
            if (n10 != null) {
                n10.D(i12, k10, interfaceC0887i);
                z13 = true;
            }
            this.f25128q[i12] = new P0(n0Arr[i12], n0Arr2[i12], i12);
        }
        this.f25102Q = z13;
        this.f25090E = new C1836k(this, interfaceC0887i);
        this.f25091F = new ArrayList();
        this.f25086A = new D1.V.d();
        this.f25087B = new D1.V.b();
        g10.e(this, dVar);
        this.f25129q0 = true;
        G1.r rVarD = interfaceC0887i.d(looper, null);
        this.f25101P = rVarD;
        this.f25094I = new C1856u0(interfaceC0978a, rVarD, new C1850r0.a() { // from class: androidx.media3.exoplayer.m0
            @Override // androidx.media3.exoplayer.C1850r0.a
            public final C1850r0 a(C1852s0 c1852s0, long j11) {
                return this.f25073a.A(c1852s0, j11);
            }
        }, cVar);
        this.f25095J = new J0(this, interfaceC0978a, rVarD, k10);
        L1.I i13 = i11 == null ? new L1.I() : i11;
        this.f25144y = i13;
        Looper looperA = i13.a();
        this.f25146z = looperA;
        G1.r rVarD2 = interfaceC0887i.d(looperA, this);
        this.f25142x = rVarD2;
        this.f25103R = new C1828g(context, looperA, this);
        rVarD2.e(35, new p074f2.s() { // from class: androidx.media3.exoplayer.n0
            @Override // p074f2.s
            public final void e(long j11, long j12, C0739v c0739v, MediaFormat mediaFormat) {
                C1845o0.l(this.f25081q, sVar, j11, j12, c0739v, mediaFormat);
            }
        }).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C1850r0 A(C1852s0 c1852s0, long j10) {
        return new C1850r0(this.f25130r, j10, this.f25134t, this.f25138v.d(), this.f25095J, c1852s0, this.f25136u, this.f25137u0.f24364a);
    }

    private void A0() {
        C1850r0 c1850r0Y = this.f25094I.y();
        if (c1850r0Y == null) {
            return;
        }
        int i10 = 0;
        if (c1850r0Y.k() == null || this.f25114c0) {
            if (c1850r0Y.f25201h.f25227j || this.f25114c0) {
                P0[] p0Arr = this.f25128q;
                int length = p0Arr.length;
                while (i10 < length) {
                    P0 p10 = p0Arr[i10];
                    if (p10.x(c1850r0Y) && p10.r(c1850r0Y)) {
                        long j10 = c1850r0Y.f25201h.f25222e;
                        p10.O(c1850r0Y, (j10 == -9223372036854775807L || j10 == Long.MIN_VALUE) ? -9223372036854775807L : c1850r0Y.m() + c1850r0Y.f25201h.f25222e);
                    }
                    i10++;
                }
                return;
            }
            return;
        }
        if (g0()) {
            if (y() && this.f25094I.x() == this.f25094I.y()) {
                return;
            }
            if (c1850r0Y.k().f25199f || this.f25125n0 >= c1850r0Y.k().n()) {
                p031c2.H hP = c1850r0Y.p();
                C1850r0 c1850r0D = this.f25094I.d();
                p031c2.H hP2 = c1850r0D.p();
                D1.V v10 = this.f25110Y.f24412a;
                h2(v10, c1850r0D.f25201h.f25218a, v10, c1850r0Y.f25201h.f25218a, -9223372036854775807L, false);
                if (c1850r0D.f25199f && ((this.f25102Q && this.f25141w0 != -9223372036854775807L) || c1850r0D.f25194a.l() != -9223372036854775807L)) {
                    this.f25141w0 = -9223372036854775807L;
                    boolean z10 = this.f25102Q && !this.f25143x0;
                    if (z10) {
                        for (int i11 = 0; i11 < this.f25128q.length; i11++) {
                            if (hP2.c(i11) && this.f25128q[i11].m() != -2 && !D1.I.a(hP2.f27638c[i11].p().f3357o, hP2.f27638c[i11].p().f3353k) && !this.f25128q[i11].u()) {
                                z10 = false;
                                break;
                            }
                        }
                    }
                    if (!z10) {
                        k1(c1850r0D.n());
                        if (c1850r0D.s()) {
                            return;
                        }
                        this.f25094I.N(c1850r0D);
                        Z(false);
                        n0();
                        return;
                    }
                }
                P0[] p0Arr2 = this.f25128q;
                int length2 = p0Arr2.length;
                while (i10 < length2) {
                    p0Arr2[i10].F(hP, hP2, c1850r0D.n());
                    i10++;
                }
            }
        }
    }

    private void B(L0 l10) {
        if (l10.i()) {
            return;
        }
        try {
            l10.f().v(l10.h(), l10.d());
        } finally {
            l10.j(true);
        }
    }

    private void B0() {
        C1850r0 c1850r0Y = this.f25094I.y();
        if (c1850r0Y == null || this.f25094I.u() == c1850r0Y || c1850r0Y.f25202i || !k2()) {
            return;
        }
        this.f25094I.y().f25202i = true;
    }

    private void B1(boolean z10) throws Throwable {
        if (!z10) {
            this.f25108W = false;
            this.f25142x.l(37);
            h hVar = this.f25109X;
            if (hVar != null) {
                e1(hVar, false);
                this.f25109X = null;
            }
        }
        this.f25107V = z10;
        x();
    }

    private void C() {
        if (this.f25102Q && y()) {
            for (P0 p10 : this.f25128q) {
                int iH = p10.h();
                p10.c(this.f25090E);
                this.f25123l0 -= iH - p10.h();
            }
            this.f25141w0 = -9223372036854775807L;
        }
    }

    private void C0() throws Throwable {
        b0(this.f25095J.i(), true);
    }

    private void D(int i10) {
        int iH = this.f25128q[i10].h();
        this.f25128q[i10].b(this.f25090E);
        t0(i10, false);
        this.f25123l0 -= iH;
    }

    private void D0(c cVar) throws Throwable {
        this.f25111Z.b(1);
        b0(this.f25095J.v(cVar.f25152a, cVar.f25153b, cVar.f25154c, cVar.f25155d), false);
    }

    private void D1(L1.L l10) {
        this.f25105T = l10;
        x();
    }

    private void E() {
        for (int i10 = 0; i10 < this.f25128q.length; i10++) {
            D(i10);
        }
        this.f25141w0 = -9223372036854775807L;
    }

    private void E1(L1.M m10) {
        this.f25104S = m10;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0187  */
    /* JADX WARN: Code duplicated, block: B:103:0x0190  */
    /* JADX WARN: Code duplicated, block: B:106:0x0198  */
    /* JADX WARN: Code duplicated, block: B:109:0x019d  */
    /* JADX WARN: Code duplicated, block: B:113:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:116:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:119:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:134:0x013f A[EDGE_INSN: B:134:0x013f->B:84:0x013f BREAK  A[LOOP:1: B:78:0x012c->B:83:0x013c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x013c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:58:0x00db  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:73:0x011a  */
    /* JADX WARN: Code duplicated, block: B:77:0x012b  */
    /* JADX WARN: Code duplicated, block: B:80:0x0131  */
    /* JADX WARN: Code duplicated, block: B:82:0x0139  */
    /* JADX WARN: Code duplicated, block: B:86:0x0145  */
    private void F() throws C1851s {
        boolean z10;
        boolean z11;
        long j10;
        boolean z12;
        boolean z13;
        boolean z14;
        K0 k10;
        int i10;
        int i11;
        P0[] p0Arr;
        K0 k11;
        long jC = this.f25092G.c();
        this.f25142x.l(2);
        b2();
        int i12 = this.f25110Y.f24416e;
        if (i12 == 1 || i12 == 4) {
            return;
        }
        C1850r0 c1850r0U = this.f25094I.u();
        if (c1850r0U == null) {
            b1(jC);
            return;
        }
        G1.N.a("doSomeWork");
        g2();
        if (c1850r0U.f25199f) {
            this.f25126o0 = G1.Y.U0(this.f25092G.e());
            c1850r0U.f25194a.v(this.f25110Y.f24430s - this.f25088C, this.f25089D);
            z10 = true;
            z11 = true;
            int i13 = 0;
            while (true) {
                P0[] p0Arr2 = this.f25128q;
                if (i13 >= p0Arr2.length) {
                    break;
                }
                P0 p10 = p0Arr2[i13];
                if (p10.h() == 0) {
                    t0(i13, false);
                } else {
                    p10.I(this.f25125n0, this.f25126o0);
                    z10 = z10 && p10.t();
                    boolean zA = p10.a(c1850r0U);
                    t0(i13, zA);
                    z11 = z11 && zA;
                    if (!zA) {
                        s0(i13);
                    }
                }
                i13++;
            }
        } else {
            c1850r0U.f25194a.q();
            z10 = true;
            z11 = true;
        }
        long j11 = c1850r0U.f25201h.f25222e;
        if (z10 && c1850r0U.f25199f) {
            if (j11 != -9223372036854775807L) {
                j10 = -9223372036854775807L;
                if (j11 <= this.f25110Y.f24430s) {
                }
                if (z12 && this.f25114c0) {
                    this.f25114c0 = false;
                    u1(false, this.f25110Y.f24425n, false, 5);
                }
                if (!z12 && c1850r0U.f25201h.f25227j) {
                    I1(4);
                    W1();
                } else if (this.f25110Y.f24416e != 2 && R1(z11)) {
                    I1(3);
                    this.f25131r0 = null;
                    if (Q1()) {
                        j2(false, false);
                        this.f25090E.g();
                        T1();
                    }
                } else if (this.f25110Y.f24416e == 3 && (this.f25123l0 != 0 ? !z11 : !l0())) {
                    j2(Q1(), false);
                    I1(2);
                    if (this.f25115d0) {
                        H0();
                        this.f25096K.c();
                    }
                    W1();
                }
                if (this.f25110Y.f24416e == 2) {
                    i11 = 0;
                    while (true) {
                        p0Arr = this.f25128q;
                        if (i11 >= p0Arr.length) {
                            break;
                        }
                        if (p0Arr[i11].x(c1850r0U)) {
                            s0(i11);
                        }
                        i11++;
                    }
                    k11 = this.f25110Y;
                    if (!k11.f24418g || k11.f24429r >= 500000 || !j0(this.f25094I.n()) || !Q1()) {
                        this.f25135t0 = j10;
                    } else if (this.f25135t0 == j10) {
                        this.f25135t0 = this.f25092G.e();
                    } else if (this.f25092G.e() - this.f25135t0 >= 4000) {
                        throw new IllegalStateException("Playback stuck buffering and not loading");
                    }
                } else {
                    this.f25135t0 = j10;
                }
                if (Q1() || this.f25110Y.f24416e != 3) {
                    z13 = false;
                } else {
                    z13 = true;
                }
                z14 = !this.f25122k0 && this.f25121j0 && z13;
                k10 = this.f25110Y;
                if (k10.f24427p != z14) {
                    this.f25110Y = k10.i(z14);
                }
                this.f25121j0 = false;
                if (!z14 && (i10 = this.f25110Y.f24416e) != 4 && (z13 || i10 == 2 || (i10 == 3 && this.f25123l0 != 0))) {
                    b1(jC);
                }
                G1.N.b();
            }
            j10 = -9223372036854775807L;
            z12 = true;
            if (z12) {
                this.f25114c0 = false;
                u1(false, this.f25110Y.f24425n, false, 5);
            }
            if (!z12) {
                if (this.f25110Y.f24416e != 2) {
                    if (this.f25110Y.f24416e == 3) {
                        j2(Q1(), false);
                        I1(2);
                        if (this.f25115d0) {
                            H0();
                            this.f25096K.c();
                        }
                        W1();
                    }
                } else if (this.f25110Y.f24416e == 3) {
                    j2(Q1(), false);
                    I1(2);
                    if (this.f25115d0) {
                        H0();
                        this.f25096K.c();
                    }
                    W1();
                }
            } else if (this.f25110Y.f24416e != 2) {
                if (this.f25110Y.f24416e == 3) {
                    j2(Q1(), false);
                    I1(2);
                    if (this.f25115d0) {
                        H0();
                        this.f25096K.c();
                    }
                    W1();
                }
            } else if (this.f25110Y.f24416e == 3) {
                j2(Q1(), false);
                I1(2);
                if (this.f25115d0) {
                    H0();
                    this.f25096K.c();
                }
                W1();
            }
            if (this.f25110Y.f24416e == 2) {
                i11 = 0;
                while (true) {
                    p0Arr = this.f25128q;
                    if (i11 >= p0Arr.length) {
                        break;
                        break;
                    } else {
                        if (p0Arr[i11].x(c1850r0U)) {
                            s0(i11);
                        }
                        i11++;
                    }
                }
                k11 = this.f25110Y;
                if (!k11.f24418g) {
                    this.f25135t0 = j10;
                } else {
                    this.f25135t0 = j10;
                }
            } else {
                this.f25135t0 = j10;
            }
            if (Q1()) {
                z13 = false;
            } else {
                z13 = false;
            }
            if (this.f25122k0) {
            }
            k10 = this.f25110Y;
            if (k10.f24427p != z14) {
                this.f25110Y = k10.i(z14);
            }
            this.f25121j0 = false;
            if (!z14) {
                b1(jC);
            }
            G1.N.b();
        }
        j10 = -9223372036854775807L;
        z12 = false;
        if (z12) {
            this.f25114c0 = false;
            u1(false, this.f25110Y.f24425n, false, 5);
        }
        if (!z12) {
            if (this.f25110Y.f24416e != 2) {
                if (this.f25110Y.f24416e == 3) {
                    j2(Q1(), false);
                    I1(2);
                    if (this.f25115d0) {
                        H0();
                        this.f25096K.c();
                    }
                    W1();
                }
            } else if (this.f25110Y.f24416e == 3) {
                j2(Q1(), false);
                I1(2);
                if (this.f25115d0) {
                    H0();
                    this.f25096K.c();
                }
                W1();
            }
        } else if (this.f25110Y.f24416e != 2) {
            if (this.f25110Y.f24416e == 3) {
                j2(Q1(), false);
                I1(2);
                if (this.f25115d0) {
                    H0();
                    this.f25096K.c();
                }
                W1();
            }
        } else if (this.f25110Y.f24416e == 3) {
            j2(Q1(), false);
            I1(2);
            if (this.f25115d0) {
                H0();
                this.f25096K.c();
            }
            W1();
        }
        if (this.f25110Y.f24416e == 2) {
            i11 = 0;
            while (true) {
                p0Arr = this.f25128q;
                if (i11 >= p0Arr.length) {
                    break;
                    break;
                } else {
                    if (p0Arr[i11].x(c1850r0U)) {
                        s0(i11);
                    }
                    i11++;
                }
            }
            k11 = this.f25110Y;
            if (!k11.f24418g) {
                this.f25135t0 = j10;
            } else {
                this.f25135t0 = j10;
            }
        } else {
            this.f25135t0 = j10;
        }
        if (Q1()) {
            z13 = false;
        } else {
            z13 = false;
        }
        if (this.f25122k0) {
        }
        k10 = this.f25110Y;
        if (k10.f24427p != z14) {
            this.f25110Y = k10.i(z14);
        }
        this.f25121j0 = false;
        if (!z14) {
            b1(jC);
        }
        G1.N.b();
    }

    private void F0() {
        for (C1850r0 c1850r0U = this.f25094I.u(); c1850r0U != null; c1850r0U = c1850r0U.k()) {
            for (p031c2.A a10 : c1850r0U.p().f27638c) {
                if (a10 != null) {
                    a10.j();
                }
            }
        }
    }

    private void G(C1850r0 c1850r0, int i10, boolean z10, long j10) throws C1851s {
        P0 p10 = this.f25128q[i10];
        if (p10.y()) {
            return;
        }
        boolean z11 = c1850r0 == this.f25094I.u();
        p031c2.H hP = c1850r0.p();
        L1.J j11 = hP.f27637b[i10];
        p031c2.A a10 = hP.f27638c[i10];
        boolean z12 = Q1() && this.f25110Y.f24416e == 3;
        boolean z13 = !z10 && z12;
        this.f25123l0++;
        p10.e(j11, a10, c1850r0.f25196c[i10], this.f25125n0, z13, z11, j10, c1850r0.m(), c1850r0.f25201h.f25218a, this.f25090E);
        p10.n(11, new a(), c1850r0);
        if (z12 && z11) {
            p10.W();
        }
    }

    private void G0(boolean z10) {
        for (C1850r0 c1850r0U = this.f25094I.u(); c1850r0U != null; c1850r0U = c1850r0U.k()) {
            for (p031c2.A a10 : c1850r0U.p().f27638c) {
                if (a10 != null) {
                    a10.m(z10);
                }
            }
        }
    }

    private void G1(boolean z10) throws C1851s {
        this.f25119h0 = z10;
        int iY = this.f25094I.Y(this.f25110Y.f24412a, z10);
        if ((iY & 1) != 0) {
            d1(true);
        } else if ((iY & 2) != 0) {
            C();
        }
        Z(false);
    }

    private void H() throws C1851s {
        I(new boolean[this.f25128q.length], this.f25094I.y().n());
    }

    private void H0() {
        for (C1850r0 c1850r0U = this.f25094I.u(); c1850r0U != null; c1850r0U = c1850r0U.k()) {
            for (p031c2.A a10 : c1850r0U.p().f27638c) {
                if (a10 != null) {
                    a10.s();
                }
            }
        }
    }

    private void H1(Z1.e0 e0Var) throws Throwable {
        this.f25111Z.b(1);
        b0(this.f25095J.D(e0Var), false);
    }

    private void I(boolean[] zArr, long j10) throws C1851s {
        long j11;
        C1850r0 c1850r0Y = this.f25094I.y();
        p031c2.H hP = c1850r0Y.p();
        for (int i10 = 0; i10 < this.f25128q.length; i10++) {
            if (!hP.c(i10)) {
                this.f25128q[i10].L();
            }
        }
        int i11 = 0;
        while (i11 < this.f25128q.length) {
            if (!hP.c(i11) || this.f25128q[i11].x(c1850r0Y)) {
                j11 = j10;
            } else {
                j11 = j10;
                G(c1850r0Y, i11, zArr[i11], j11);
            }
            i11++;
            j10 = j11;
        }
    }

    private void I1(int i10) {
        K0 k10 = this.f25110Y;
        if (k10.f24416e != i10) {
            if (i10 != 2) {
                this.f25135t0 = -9223372036854775807L;
            }
            if (i10 != 3 && k10.f24427p) {
                this.f25110Y = k10.i(false);
            }
            this.f25110Y = this.f25110Y.h(i10);
        }
    }

    private void J1(p074f2.s sVar) {
        for (P0 p10 : this.f25128q) {
            p10.T(sVar);
        }
    }

    private AbstractC1937u K(p031c2.A[] aArr) {
        AbstractC1937u.a aVar = new AbstractC1937u.a();
        boolean z10 = false;
        for (p031c2.A a10 : aArr) {
            if (a10 != null) {
                D1.H h10 = a10.e(0).f3354l;
                if (h10 == null) {
                    aVar.a(new D1.H(new D1.H.a[0]));
                } else {
                    aVar.a(h10);
                    z10 = true;
                }
            }
        }
        return z10 ? aVar.k() : AbstractC1937u.F();
    }

    private void K0() {
        this.f25111Z.b(1);
        S0(false, false, false, true);
        this.f25138v.j(this.f25098M);
        I1(this.f25110Y.f24412a.u() ? 4 : 2);
        d2();
        this.f25095J.w(this.f25140w.f());
        this.f25142x.j(2);
    }

    private long L() {
        K0 k10 = this.f25110Y;
        return N(k10.f24412a, k10.f24413b.f19094a, k10.f24430s);
    }

    private void L1(Object obj, C0890l c0890l) {
        for (P0 p10 : this.f25128q) {
            p10.U(obj);
        }
        int i10 = this.f25110Y.f24416e;
        if (i10 == 3 || i10 == 2) {
            this.f25142x.j(2);
        }
        if (c0890l != null) {
            c0890l.f();
        }
    }

    private long M() {
        long jMin = this.f25110Y.f24416e == 3 ? 1000L : f25085z0;
        for (P0 p10 : this.f25128q) {
            jMin = Math.min(jMin, G1.Y.B1(p10.j(this.f25125n0, this.f25126o0)));
        }
        if (!this.f25110Y.n()) {
            return jMin;
        }
        C1850r0 c1850r0K = this.f25094I.u() != null ? this.f25094I.u().k() : null;
        return (c1850r0K == null || ((float) this.f25125n0) + (((float) G1.Y.U0(jMin)) * this.f25110Y.f24426o.f2942a) < ((float) c1850r0K.n())) ? jMin : Math.min(jMin, f25085z0);
    }

    private void M0(C0890l c0890l) {
        try {
            S0(true, false, true, false);
            N0();
            this.f25138v.f(this.f25098M);
            this.f25103R.h();
            this.f25134t.j();
            I1(1);
        } finally {
            this.f25142x.f(null);
            this.f25144y.b();
            c0890l.f();
        }
    }

    private long N(D1.V v10, Object obj, long j10) {
        v10.r(v10.l(obj, this.f25087B).f2994c, this.f25086A);
        D1.V.d dVar = this.f25086A;
        if (dVar.f3024f != -9223372036854775807L && dVar.g()) {
            D1.V.d dVar2 = this.f25086A;
            if (dVar2.f3027i) {
                return G1.Y.U0(dVar2.b() - this.f25086A.f3024f) - (j10 + this.f25087B.o());
            }
        }
        return -9223372036854775807L;
    }

    private void N0() {
        for (int i10 = 0; i10 < this.f25128q.length; i10++) {
            this.f25130r[i10].h();
            this.f25128q[i10].H();
        }
    }

    private void N1(float f10) {
        this.f25145y0 = f10;
        float f11 = f10 * this.f25103R.f();
        for (P0 p10 : this.f25128q) {
            p10.V(f11);
        }
    }

    private long O(C1850r0 c1850r0) {
        if (c1850r0 == null) {
            return 0L;
        }
        long jM = c1850r0.m();
        if (!c1850r0.f25199f) {
            return jM;
        }
        int i10 = 0;
        while (true) {
            P0[] p0Arr = this.f25128q;
            if (i10 >= p0Arr.length) {
                return jM;
            }
            if (p0Arr[i10].x(c1850r0)) {
                long jK = this.f25128q[i10].k(c1850r0);
                if (jK == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                jM = Math.max(jK, jM);
            }
            i10++;
        }
    }

    private void O0(int i10, int i11, Z1.e0 e0Var) throws Throwable {
        this.f25111Z.b(1);
        b0(this.f25095J.A(i10, i11, e0Var), false);
    }

    private boolean O1() {
        C1850r0 c1850r0U;
        C1850r0 c1850r0K;
        return Q1() && !this.f25114c0 && (c1850r0U = this.f25094I.u()) != null && (c1850r0K = c1850r0U.k()) != null && this.f25125n0 >= c1850r0K.n() && c1850r0K.f25202i;
    }

    private Pair P(D1.V v10) {
        if (v10.u()) {
            return Pair.create(K0.l(), 0L);
        }
        Pair pairN = v10.n(this.f25086A, this.f25087B, v10.e(this.f25119h0), -9223372036854775807L);
        Z1.D.b bVarQ = this.f25094I.Q(v10, pairN.first, 0L);
        long jLongValue = ((Long) pairN.second).longValue();
        if (bVarQ.b()) {
            v10.l(bVarQ.f19094a, this.f25087B);
            jLongValue = bVarQ.f19096c == this.f25087B.l(bVarQ.f19095b) ? this.f25087B.h() : 0L;
        }
        return Pair.create(bVarQ, Long.valueOf(jLongValue));
    }

    private boolean P1() {
        if (!j0(this.f25094I.n())) {
            return false;
        }
        C1850r0 c1850r0N = this.f25094I.n();
        long jU = U(c1850r0N.l());
        InterfaceC1847p0.a aVar = new InterfaceC1847p0.a(this.f25098M, this.f25110Y.f24412a, c1850r0N.f25201h.f25218a, c1850r0N == this.f25094I.u() ? c1850r0N.C(this.f25125n0) : c1850r0N.C(this.f25125n0) - c1850r0N.f25201h.f25219b, jU, this.f25090E.e().f2942a, this.f25110Y.f24423l, this.f25115d0, S1(this.f25110Y.f24412a, c1850r0N.f25201h.f25218a) ? this.f25096K.b() : -9223372036854775807L, this.f25116e0);
        boolean zE = this.f25138v.e(aVar);
        C1850r0 c1850r0U = this.f25094I.u();
        if (zE || !c1850r0U.f25199f || jU >= 500000) {
            return zE;
        }
        if (this.f25088C <= 0 && !this.f25089D) {
            return zE;
        }
        c1850r0U.f25194a.v(this.f25110Y.f24430s, false);
        return this.f25138v.e(aVar);
    }

    private void Q0() throws C1851s {
        float f10 = this.f25090E.e().f2942a;
        C1850r0 c1850r0Y = this.f25094I.y();
        p031c2.H h10 = null;
        boolean z10 = true;
        for (C1850r0 c1850r0U = this.f25094I.u(); c1850r0U != null && c1850r0U.f25199f; c1850r0U = c1850r0U.k()) {
            K0 k10 = this.f25110Y;
            p031c2.H hZ = c1850r0U.z(f10, k10.f24412a, k10.f24423l);
            if (c1850r0U == this.f25094I.u()) {
                h10 = hZ;
            }
            if (!hZ.a(c1850r0U.p())) {
                if (z10) {
                    C1850r0 c1850r0U2 = this.f25094I.u();
                    boolean z11 = (this.f25094I.N(c1850r0U2) & 1) != 0;
                    boolean[] zArr = new boolean[this.f25128q.length];
                    long jB = c1850r0U2.b((p031c2.H) AbstractC0879a.e(h10), this.f25110Y.f24430s, z11, zArr);
                    K0 k11 = this.f25110Y;
                    boolean z12 = (k11.f24416e == 4 || jB == k11.f24430s) ? false : true;
                    K0 k12 = this.f25110Y;
                    this.f25110Y = f0(k12.f24413b, jB, k12.f24414c, k12.f24415d, z12, 5);
                    if (z12) {
                        U0(jB);
                    }
                    C();
                    boolean[] zArr2 = new boolean[this.f25128q.length];
                    int i10 = 0;
                    while (true) {
                        P0[] p0Arr = this.f25128q;
                        if (i10 >= p0Arr.length) {
                            break;
                        }
                        int iH = p0Arr[i10].h();
                        zArr2[i10] = this.f25128q[i10].y();
                        this.f25128q[i10].B(c1850r0U2.f25196c[i10], this.f25090E, this.f25125n0, zArr[i10]);
                        if (iH - this.f25128q[i10].h() > 0) {
                            t0(i10, false);
                        }
                        this.f25123l0 -= iH - this.f25128q[i10].h();
                        i10++;
                    }
                    I(zArr2, this.f25125n0);
                    c1850r0U2.f25202i = true;
                } else {
                    this.f25094I.N(c1850r0U);
                    if (c1850r0U.f25199f) {
                        long jMax = Math.max(c1850r0U.f25201h.f25219b, c1850r0U.C(this.f25125n0));
                        if (this.f25102Q && y() && this.f25094I.x() == c1850r0U) {
                            C();
                        }
                        c1850r0U.a(hZ, jMax, false);
                    }
                }
                Z(true);
                if (this.f25110Y.f24416e != 4) {
                    n0();
                    g2();
                    this.f25142x.j(2);
                    return;
                }
                return;
            }
            if (c1850r0U == c1850r0Y) {
                z10 = false;
            }
        }
    }

    private boolean Q1() {
        K0 k10 = this.f25110Y;
        return k10.f24423l && k10.f24425n == 0;
    }

    private L1.M R(long j10) {
        L1.L l10;
        Double d10;
        if (!this.f25107V || j10 == -9223372036854775807L || (d10 = (l10 = this.f25105T).f8476b) == null || l10.f8477c == null) {
            return this.f25104S;
        }
        double d11 = j10;
        double dDoubleValue = d10.doubleValue() * d11;
        RoundingMode roundingMode = RoundingMode.FLOOR;
        long jF = p052d8.b.f(dDoubleValue, roundingMode);
        long jF2 = p052d8.b.f(this.f25105T.f8477c.doubleValue() * d11, roundingMode);
        L1.M m10 = this.f25106U;
        if (m10 == null || m10.f8495a != jF || m10.f8496b != jF2) {
            this.f25106U = new L1.M(jF, jF2);
        }
        return this.f25106U;
    }

    private void R0() throws C1851s {
        Q0();
        d1(true);
    }

    private boolean R1(boolean z10) {
        if (this.f25123l0 == 0) {
            return l0();
        }
        boolean z11 = false;
        if (!z10) {
            return false;
        }
        if (!this.f25110Y.f24418g) {
            return true;
        }
        C1850r0 c1850r0U = this.f25094I.u();
        long jB = S1(this.f25110Y.f24412a, c1850r0U.f25201h.f25218a) ? this.f25096K.b() : -9223372036854775807L;
        C1850r0 c1850r0N = this.f25094I.n();
        boolean z12 = c1850r0N.s() && c1850r0N.f25201h.f25227j;
        if (c1850r0N.f25201h.f25218a.b() && !c1850r0N.f25199f) {
            z11 = true;
        }
        if (z12 || z11) {
            return true;
        }
        return this.f25138v.a(new InterfaceC1847p0.a(this.f25098M, this.f25110Y.f24412a, c1850r0U.f25201h.f25218a, c1850r0U.C(this.f25125n0), U(c1850r0N.j()), this.f25090E.e().f2942a, this.f25110Y.f24423l, this.f25115d0, jB, this.f25116e0));
    }

    private long S() {
        if (this.f25110Y.f24416e != 3 || Q1()) {
            return f25085z0;
        }
        return 1000L;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0095 A[PHI: r2 r6 r8
      0x0095: PHI (r2v2 Z1.D$b) = (r2v1 Z1.D$b), (r2v12 Z1.D$b) binds: [B:25:0x006b, B:27:0x0090] A[DONT_GENERATE, DONT_INLINE]
      0x0095: PHI (r6v3 long) = (r6v2 long), (r6v10 long) binds: [B:25:0x006b, B:27:0x0090] A[DONT_GENERATE, DONT_INLINE]
      0x0095: PHI (r8v2 long) = (r8v1 long), (r8v7 long) binds: [B:25:0x006b, B:27:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x00dc A[PHI: r0
      0x00dc: PHI (r0v11 D1.V) = (r0v10 D1.V), (r0v10 D1.V), (r0v21 D1.V), (r0v21 D1.V) binds: [B:31:0x00a2, B:33:0x00a6, B:35:0x00b7, B:37:0x00ce] A[DONT_GENERATE, DONT_INLINE]] */
    private void S0(boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14;
        D1.V v10;
        Z1.D.b bVar;
        this.f25142x.l(2);
        this.f25108W = false;
        this.f25109X = null;
        this.f25131r0 = null;
        j2(false, true);
        this.f25090E.h();
        this.f25125n0 = 1000000000000L;
        try {
            E();
        } catch (C1851s | RuntimeException e10) {
            AbstractC0899v.e("ExoPlayerImplInternal", "Disable failed.", e10);
        }
        if (z10) {
            for (P0 p10 : this.f25128q) {
                try {
                    p10.L();
                } catch (RuntimeException e11) {
                    AbstractC0899v.e("ExoPlayerImplInternal", "Reset failed.", e11);
                }
            }
        }
        this.f25123l0 = 0;
        K0 k10 = this.f25110Y;
        Z1.D.b bVar2 = k10.f24413b;
        long jLongValue = k10.f24430s;
        long j10 = (this.f25110Y.f24413b.b() || m0(this.f25110Y, this.f25087B)) ? this.f25110Y.f24414c : this.f25110Y.f24430s;
        if (z11) {
            this.f25124m0 = null;
            Pair pairP = P(this.f25110Y.f24412a);
            bVar2 = (Z1.D.b) pairP.first;
            jLongValue = ((Long) pairP.second).longValue();
            j10 = -9223372036854775807L;
            z14 = bVar2.equals(this.f25110Y.f24413b) ? false : true;
        }
        long j11 = jLongValue;
        long j12 = j10;
        this.f25094I.g();
        this.f25117f0 = false;
        D1.V vJ = this.f25110Y.f24412a;
        if (z12 && (vJ instanceof M0)) {
            vJ = ((M0) vJ).J(this.f25095J.q());
            if (bVar2.f19095b != -1) {
                vJ.l(bVar2.f19094a, this.f25087B);
                if (vJ.r(this.f25087B.f2994c, this.f25086A).g()) {
                    v10 = vJ;
                    bVar = new Z1.D.b(bVar2.f19094a, bVar2.f19097d);
                } else {
                    v10 = vJ;
                    bVar = bVar2;
                }
            } else {
                v10 = vJ;
                bVar = bVar2;
            }
        } else {
            v10 = vJ;
            bVar = bVar2;
        }
        K0 k11 = this.f25110Y;
        int i10 = k11.f24416e;
        C1851s c1851s = z13 ? null : k11.f24417f;
        Z1.n0 n0Var = z14 ? Z1.n0.f19433d : k11.f24419h;
        p031c2.H h10 = z14 ? this.f25136u : k11.f24420i;
        List listF = z14 ? AbstractC1937u.F() : k11.f24421j;
        K0 k12 = this.f25110Y;
        this.f25110Y = new K0(v10, bVar, j12, j11, i10, c1851s, false, n0Var, h10, listF, bVar, k12.f24423l, k12.f24424m, k12.f24425n, k12.f24426o, j11, 0L, j11, 0L, false);
        if (z12) {
            this.f25094I.M();
            this.f25095J.y();
        }
    }

    private boolean S1(D1.V v10, Z1.D.b bVar) {
        if (!bVar.b() && !v10.u()) {
            v10.r(v10.l(bVar.f19094a, this.f25087B).f2994c, this.f25086A);
            if (this.f25086A.g()) {
                D1.V.d dVar = this.f25086A;
                if (dVar.f3027i && dVar.f3024f != -9223372036854775807L) {
                    return true;
                }
            }
        }
        return false;
    }

    private long T() {
        return U(this.f25110Y.f24428q);
    }

    private void T0() {
        C1850r0 c1850r0U = this.f25094I.u();
        this.f25114c0 = c1850r0U != null && c1850r0U.f25201h.f25226i && this.f25113b0;
    }

    private void T1() {
        C1850r0 c1850r0U = this.f25094I.u();
        if (c1850r0U == null) {
            return;
        }
        p031c2.H hP = c1850r0U.p();
        for (int i10 = 0; i10 < this.f25128q.length; i10++) {
            if (hP.c(i10)) {
                this.f25128q[i10].W();
            }
        }
    }

    private long U(long j10) {
        C1850r0 c1850r0N = this.f25094I.n();
        if (c1850r0N == null) {
            return 0L;
        }
        return Math.max(0L, j10 - c1850r0N.C(this.f25125n0));
    }

    private void U0(long j10) {
        C1850r0 c1850r0U = this.f25094I.u();
        long jD = c1850r0U == null ? j10 + 1000000000000L : c1850r0U.D(j10);
        this.f25125n0 = jD;
        this.f25090E.c(jD);
        for (P0 p10 : this.f25128q) {
            p10.M(c1850r0U, this.f25125n0);
        }
        F0();
    }

    private void V(int i10) {
        K0 k10 = this.f25110Y;
        f2(k10.f24423l, i10, k10.f24425n, k10.f24424m);
    }

    private static void V0(D1.V v10, d dVar, D1.V.d dVar2, D1.V.b bVar) {
        int i10 = v10.r(v10.l(dVar.f25159t, bVar).f2994c, dVar2).f3033o;
        Object obj = v10.k(i10, bVar, true).f2993b;
        long j10 = bVar.f2995d;
        dVar.f(i10, j10 != -9223372036854775807L ? j10 - 1 : Long.MAX_VALUE, obj);
    }

    private void V1(boolean z10, boolean z11) {
        S0(z10 || !this.f25120i0, false, true, false);
        this.f25111Z.b(z11 ? 1 : 0);
        this.f25138v.i(this.f25098M);
        this.f25103R.n(this.f25110Y.f24423l, 1);
        I1(1);
    }

    private void W() {
        N1(this.f25145y0);
    }

    private static boolean W0(d dVar, D1.V v10, D1.V v11, int i10, boolean z10, D1.V.d dVar2, D1.V.b bVar) {
        Object obj = dVar.f25159t;
        if (obj == null) {
            Pair pairZ0 = Z0(v10, new h(dVar.f25156q.g(), dVar.f25156q.c(), dVar.f25156q.e() == Long.MIN_VALUE ? -9223372036854775807L : G1.Y.U0(dVar.f25156q.e())), false, i10, z10, dVar2, bVar);
            if (pairZ0 == null) {
                return false;
            }
            dVar.f(v10.f(pairZ0.first), ((Long) pairZ0.second).longValue(), pairZ0.first);
            if (dVar.f25156q.e() == Long.MIN_VALUE) {
                V0(v10, dVar, dVar2, bVar);
            }
            return true;
        }
        int iF = v10.f(obj);
        if (iF == -1) {
            return false;
        }
        if (dVar.f25156q.e() == Long.MIN_VALUE) {
            V0(v10, dVar, dVar2, bVar);
            return true;
        }
        dVar.f25157r = iF;
        v11.l(dVar.f25159t, bVar);
        if (bVar.f2997f && v11.r(bVar.f2994c, dVar2).f3032n == v11.f(dVar.f25159t)) {
            Pair pairN = v10.n(dVar2, bVar, v10.l(dVar.f25159t, bVar).f2994c, dVar.f25158s + bVar.o());
            dVar.f(v10.f(pairN.first), ((Long) pairN.second).longValue(), pairN.first);
        }
        return true;
    }

    private void W1() {
        this.f25090E.h();
        for (P0 p10 : this.f25128q) {
            p10.Y();
        }
    }

    private void X(Z1.C c10) {
        if (this.f25094I.F(c10)) {
            this.f25094I.K(this.f25125n0);
            n0();
        } else if (this.f25094I.G(c10)) {
            o0();
        }
    }

    private void X0(D1.V v10, D1.V v11) {
        if (v10.u() && v11.u()) {
            return;
        }
        int size = this.f25091F.size() - 1;
        while (size >= 0) {
            D1.V v12 = v10;
            D1.V v13 = v11;
            if (!W0((d) this.f25091F.get(size), v12, v13, this.f25118g0, this.f25119h0, this.f25086A, this.f25087B)) {
                ((d) this.f25091F.get(size)).f25156q.j(false);
                this.f25091F.remove(size);
            }
            size--;
            v10 = v12;
            v11 = v13;
        }
        Collections.sort(this.f25091F);
    }

    private void X1() {
        C1850r0 c1850r0N = this.f25094I.n();
        boolean z10 = this.f25117f0 || (c1850r0N != null && c1850r0N.f25194a.d());
        K0 k10 = this.f25110Y;
        if (z10 != k10.f24418g) {
            this.f25110Y = k10.b(z10);
        }
    }

    private void Y(IOException iOException, int i10) {
        C1851s c1851sJ = C1851s.j(iOException, i10);
        C1850r0 c1850r0U = this.f25094I.u();
        if (c1850r0U != null) {
            c1851sJ = c1851sJ.h(c1850r0U.f25201h.f25218a);
        }
        AbstractC0899v.e("ExoPlayerImplInternal", "Playback error", c1851sJ);
        V1(false, false);
        this.f25110Y = this.f25110Y.f(c1851sJ);
    }

    private static g Y0(D1.V v10, K0 k10, h hVar, C1856u0 c1856u0, int i10, boolean z10, D1.V.d dVar, D1.V.b bVar) {
        D1.V v11;
        D1.V.b bVar2;
        int iE;
        long jS;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        long jH;
        long j10;
        int i11;
        long jLongValue;
        boolean z15;
        boolean z16;
        boolean z17;
        if (v10.u()) {
            return new g(K0.l(), 0L, -9223372036854775807L, false, true, false);
        }
        Z1.D.b bVar3 = k10.f24413b;
        Object obj = bVar3.f19094a;
        boolean zM0 = m0(k10, bVar);
        long j11 = (k10.f24413b.b() || zM0) ? k10.f24414c : k10.f24430s;
        boolean z18 = false;
        int i12 = -1;
        if (hVar != null) {
            v11 = v10;
            Pair pairZ0 = Z0(v11, hVar, true, i10, z10, dVar, bVar);
            if (pairZ0 == null) {
                iE = v11.e(z10);
                jLongValue = j11;
                z15 = false;
                z16 = false;
                z17 = true;
            } else {
                if (hVar.f25173c == -9223372036854775807L) {
                    iE = v11.l(pairZ0.first, bVar).f2994c;
                    jLongValue = j11;
                    z15 = false;
                } else {
                    obj = pairZ0.first;
                    jLongValue = ((Long) pairZ0.second).longValue();
                    iE = -1;
                    z15 = true;
                }
                z16 = k10.f24416e == 4;
                z17 = false;
            }
            z13 = z15;
            z11 = z16;
            z12 = z17;
            bVar2 = bVar;
            i12 = -1;
            jS = jLongValue;
        } else {
            v11 = v10;
            if (k10.f24412a.u()) {
                iE = v11.e(z10);
            } else if (v11.f(obj) == -1) {
                int iA1 = a1(dVar, bVar, i10, z10, obj, k10.f24412a, v11);
                v11 = v11;
                if (iA1 == -1) {
                    iA1 = v11.e(z10);
                    z14 = true;
                } else {
                    z14 = false;
                }
                iE = iA1;
                obj = obj;
                bVar2 = bVar;
                z12 = z14;
                z11 = false;
                z13 = false;
                jS = j11;
            } else if (j11 == -9223372036854775807L) {
                iE = v11.l(obj, bVar).f2994c;
                obj = obj;
            } else if (zM0) {
                k10.f24412a.l(bVar3.f19094a, bVar);
                if (k10.f24412a.r(bVar.f2994c, dVar).f3032n == k10.f24412a.f(bVar3.f19094a)) {
                    bVar2 = bVar;
                    Pair pairN = v11.n(dVar, bVar2, v11.l(obj, bVar).f2994c, bVar.o() + j11);
                    obj = pairN.first;
                    i12 = -1;
                    jS = ((Long) pairN.second).longValue();
                } else {
                    bVar2 = bVar;
                    if (v11.l(obj, bVar2).f2995d != -9223372036854775807L) {
                        i12 = -1;
                        jS = G1.Y.s(j11, 0L, bVar2.f2995d - 1);
                        obj = obj;
                    } else {
                        i12 = -1;
                        obj = obj;
                        jS = j11;
                    }
                }
                iE = i12;
                z11 = false;
                z12 = false;
                z13 = true;
            } else {
                bVar2 = bVar;
                i12 = -1;
                obj = obj;
                iE = -1;
                jS = j11;
                z11 = false;
                z12 = false;
                z13 = false;
            }
            bVar2 = bVar;
            z11 = false;
            z12 = false;
            z13 = false;
            jS = j11;
        }
        if (iE != i12) {
            Pair pairN2 = v11.n(dVar, bVar2, iE, -9223372036854775807L);
            obj = pairN2.first;
            jH = ((Long) pairN2.second).longValue();
            j10 = -9223372036854775807L;
        } else {
            jH = jS;
            j10 = jH;
        }
        Z1.D.b bVarQ = c1856u0.Q(v11, obj, jH);
        int i13 = bVarQ.f19098e;
        boolean z19 = i13 == i12 || ((i11 = bVar3.f19098e) != i12 && i13 >= i11);
        if (bVar3.f19094a.equals(obj) && !bVar3.b() && !bVarQ.b() && z19) {
            z18 = true;
        }
        Z1.D.b bVar4 = bVarQ;
        boolean zI0 = i0(zM0, bVar3, j11, bVar4, v11.l(obj, bVar2), j10);
        if (z18 || zI0) {
            bVar4 = bVar3;
        }
        if (bVar4.b()) {
            if (bVar4.equals(bVar3)) {
                jH = k10.f24430s;
            } else {
                v11.l(bVar4.f19094a, bVar2);
                jH = bVar4.f19096c == bVar2.l(bVar4.f19095b) ? bVar2.h() : 0L;
            }
        }
        return new g(bVar4, jH, j10, z11, z12, z13);
    }

    private void Y1(Z1.D.b bVar, Z1.n0 n0Var, p031c2.H h10) {
        C1850r0 c1850r0 = (C1850r0) AbstractC0879a.e(this.f25094I.n());
        this.f25138v.h(new InterfaceC1847p0.a(this.f25098M, this.f25110Y.f24412a, bVar, c1850r0 == this.f25094I.u() ? c1850r0.C(this.f25125n0) : c1850r0.C(this.f25125n0) - c1850r0.f25201h.f25219b, U(c1850r0.j()), this.f25090E.e().f2942a, this.f25110Y.f24423l, this.f25115d0, S1(this.f25110Y.f24412a, c1850r0.f25201h.f25218a) ? this.f25096K.b() : -9223372036854775807L, this.f25116e0), n0Var, h10.f27638c);
    }

    private void Z(boolean z10) {
        C1850r0 c1850r0N = this.f25094I.n();
        Z1.D.b bVar = c1850r0N == null ? this.f25110Y.f24413b : c1850r0N.f25201h.f25218a;
        boolean zEquals = this.f25110Y.f24422k.equals(bVar);
        if (!zEquals) {
            this.f25110Y = this.f25110Y.c(bVar);
        }
        K0 k10 = this.f25110Y;
        k10.f24428q = c1850r0N == null ? k10.f24430s : c1850r0N.j();
        this.f25110Y.f24429r = T();
        if ((!zEquals || z10) && c1850r0N != null && c1850r0N.f25199f) {
            Y1(c1850r0N.f25201h.f25218a, c1850r0N.o(), c1850r0N.p());
        }
    }

    private static Pair Z0(D1.V v10, h hVar, boolean z10, int i10, boolean z11, D1.V.d dVar, D1.V.b bVar) {
        int iA1;
        D1.V v11 = hVar.f25171a;
        if (v10.u()) {
            return null;
        }
        boolean zU = v11.u();
        D1.V v12 = v11;
        if (zU) {
            v12 = v10;
        }
        try {
            Pair pairN = v12.n(dVar, bVar, hVar.f25172b, hVar.f25173c);
            D1.V v13 = v12;
            if (v10.equals(v13)) {
                return pairN;
            }
            if (v10.f(pairN.first) != -1) {
                return (v13.l(pairN.first, bVar).f2997f && v13.r(bVar.f2994c, dVar).f3032n == v13.f(pairN.first)) ? v10.n(dVar, bVar, v10.l(pairN.first, bVar).f2994c, hVar.f25173c) : pairN;
            }
            if (z10 && (iA1 = a1(dVar, bVar, i10, z11, pairN.first, v13, v10)) != -1) {
                return v10.n(dVar, bVar, iA1, -9223372036854775807L);
            }
            return null;
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    private void a0(C1850r0 c1850r0) throws C1851s {
        if (!c1850r0.f25199f) {
            float f10 = this.f25090E.e().f2942a;
            K0 k10 = this.f25110Y;
            c1850r0.q(f10, k10.f24412a, k10.f24423l);
        }
        Y1(c1850r0.f25201h.f25218a, c1850r0.o(), c1850r0.p());
        if (c1850r0 == this.f25094I.u()) {
            U0(c1850r0.f25201h.f25219b);
            H();
            c1850r0.f25202i = true;
            K0 k11 = this.f25110Y;
            Z1.D.b bVar = k11.f24413b;
            long j10 = c1850r0.f25201h.f25219b;
            this.f25110Y = f0(bVar, j10, k11.f24414c, j10, false, 5);
        }
        n0();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0052 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0053  */
    static int a1(D1.V.d dVar, D1.V.b bVar, int i10, boolean z10, Object obj, D1.V v10, D1.V v11) {
        D1.V.b bVar2;
        Object obj2 = v10.r(v10.l(obj, bVar).f2994c, dVar).f3019a;
        int i11 = 0;
        for (int i12 = 0; i12 < v11.t(); i12++) {
            if (v11.r(i12, dVar).f3019a.equals(obj2)) {
                return i12;
            }
        }
        int iF = v10.f(obj);
        int iM = v10.m();
        int iH = iF;
        int iF2 = -1;
        while (i11 < iM && iF2 == -1) {
            D1.V.d dVar2 = dVar;
            bVar2 = bVar;
            int i13 = i10;
            boolean z11 = z10;
            D1.V v12 = v10;
            iH = v12.h(iH, bVar2, dVar2, i13, z11);
            if (iH == -1) {
                if (iF2 == -1) {
                    return -1;
                }
                return v11.j(iF2, bVar2).f2994c;
            }
            iF2 = v11.f(v12.q(iH));
            i11++;
            v10 = v12;
            bVar = bVar2;
            dVar = dVar2;
            i10 = i13;
            z10 = z11;
        }
        bVar2 = bVar;
        if (iF2 == -1) {
            return -1;
        }
        return v11.j(iF2, bVar2).f2994c;
    }

    private void a2(int i10, int i11, List list) throws Throwable {
        this.f25111Z.b(1);
        b0(this.f25095J.E(i10, i11, list), false);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:103:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:105:0x01db  */
    /* JADX WARN: Code duplicated, block: B:107:0x01e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:113:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:116:0x0205  */
    /* JADX WARN: Code duplicated, block: B:118:0x020b  */
    /* JADX WARN: Code duplicated, block: B:122:0x022c  */
    /* JADX WARN: Code duplicated, block: B:99:0x01c6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [long] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16, types: [long] */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r21v1, types: [long] */
    /* JADX WARN: Type inference failed for: r21v10 */
    /* JADX WARN: Type inference failed for: r21v11 */
    /* JADX WARN: Type inference failed for: r21v12 */
    /* JADX WARN: Type inference failed for: r21v13 */
    /* JADX WARN: Type inference failed for: r21v14 */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r21v5 */
    /* JADX WARN: Type inference failed for: r21v6, types: [long] */
    /* JADX WARN: Type inference failed for: r21v7 */
    /* JADX WARN: Type inference failed for: r21v8 */
    /* JADX WARN: Type inference failed for: r21v9 */
    /* JADX WARN: Type inference failed for: r28v0, types: [androidx.media3.exoplayer.o0] */
    /* JADX WARN: Type inference failed for: r5v3, types: [long] */
    /* JADX WARN: Type inference failed for: r5v7, types: [long] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v3 */
    private void b0(D1.V v10, boolean z10) throws Throwable {
        Z1.D.b bVar;
        boolean z11;
        boolean z12;
        ?? r21;
        int i10;
        ?? r12;
        long j10;
        Z1.D.b bVar2;
        Object obj;
        ?? r10;
        int i11;
        ?? r22;
        int i12;
        ?? r23;
        boolean z13;
        D1.V v11 = v10;
        g gVarY0 = Y0(v11, this.f25110Y, this.f25124m0, this.f25094I, this.f25118g0, this.f25119h0, this.f25086A, this.f25087B);
        Z1.D.b bVar3 = gVarY0.f25165a;
        ?? r13 = gVarY0.f25167c;
        boolean z14 = gVarY0.f25168d;
        long jF1 = gVarY0.f25166b;
        boolean z15 = (this.f25110Y.f24413b.equals(bVar3) && jF1 == this.f25110Y.f24430s) ? false : true;
        int i13 = 4;
        try {
            if (gVarY0.f25169e) {
                if (this.f25110Y.f24416e != 1) {
                    I1(4);
                }
                S0(false, false, false, true);
            }
            for (P0 p10 : this.f25128q) {
                try {
                    p10.S(v11);
                } catch (Throwable th) {
                    th = th;
                    bVar = bVar3;
                    z12 = false;
                    z11 = true;
                    i10 = -1;
                    r12 = z12;
                    r21 = r13;
                    K0 k10 = this.f25110Y;
                    D1.V v12 = k10.f24412a;
                    Z1.D.b bVar4 = k10.f24413b;
                    if (gVarY0.f25170f) {
                        j10 = jF1;
                    } else {
                        j10 = -9223372036854775807L;
                    }
                    bVar2 = bVar;
                    h2(v11, bVar2, v12, bVar4, j10, false);
                    if (z15 || r21 != this.f25110Y.f24414c) {
                        K0 k11 = this.f25110Y;
                        obj = k11.f24413b.f19094a;
                        D1.V v13 = k11.f24412a;
                        if (z15 || !z10 || v13.u() || v13.l(obj, this.f25087B).f2997f) {
                            r10 = r12;
                        } else {
                            r10 = z11;
                        }
                        long j11 = this.f25110Y.f24415d;
                        if (v11.f(obj) == i10) {
                            i11 = i13;
                        } else {
                            i11 = 3;
                        }
                        this.f25110Y = f0(bVar2, jF1, r21, j11, r10, i11);
                    }
                    T0();
                    X0(v11, this.f25110Y.f24412a);
                    this.f25110Y = this.f25110Y.j(v11);
                    if (!v11.u()) {
                        this.f25124m0 = null;
                    }
                    Z(r12);
                    this.f25142x.j(2);
                    throw th;
                }
            }
            try {
                if (z15) {
                    i12 = 2;
                    i13 = 4;
                    ?? r24 = r13;
                    z13 = false;
                    z13 = false;
                    z11 = true;
                    i10 = -1;
                    r23 = r24;
                    if (!v11.u()) {
                        for (C1850r0 c1850r0U = this.f25094I.u(); c1850r0U != null; c1850r0U = c1850r0U.k()) {
                            if (c1850r0U.f25201h.f25218a.equals(bVar3)) {
                                c1850r0U.f25201h = this.f25094I.z(v11, c1850r0U.f25201h);
                                c1850r0U.E();
                            }
                        }
                        jF1 = f1(bVar3, jF1, z14);
                        r23 = r24;
                    }
                } else {
                    try {
                        long jO = 0;
                        long jO2 = this.f25094I.y() == null ? 0L : O(this.f25094I.y());
                        if (y() && this.f25094I.x() != null) {
                            jO = O(this.f25094I.x());
                        }
                        try {
                            try {
                                i12 = 2;
                                z11 = true;
                                i13 = 4;
                                ?? r25 = r13;
                                r13 = 0;
                                z13 = false;
                                z13 = false;
                                z13 = false;
                                i10 = -1;
                                try {
                                    int iW = this.f25094I.W(v10, this.f25125n0, jO2, jO);
                                    v11 = v10;
                                    if ((iW & 1) != 0) {
                                        d1(false);
                                        r23 = r25;
                                    } else {
                                        r23 = r25;
                                        if ((iW & 2) != 0) {
                                            C();
                                            r23 = r25;
                                        }
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    v11 = v10;
                                    r22 = r25;
                                    v11 = v11;
                                    bVar = bVar3;
                                    r12 = r13;
                                    r21 = r22;
                                    K0 k12 = this.f25110Y;
                                    D1.V v14 = k12.f24412a;
                                    Z1.D.b bVar5 = k12.f24413b;
                                    if (gVarY0.f25170f) {
                                        j10 = jF1;
                                    } else {
                                        j10 = -9223372036854775807L;
                                    }
                                    bVar2 = bVar;
                                    h2(v11, bVar2, v14, bVar5, j10, false);
                                    if (z15) {
                                        K0 k13 = this.f25110Y;
                                        obj = k13.f24413b.f19094a;
                                        D1.V v15 = k13.f24412a;
                                        if (z15) {
                                            r10 = r12;
                                        } else {
                                            r10 = r12;
                                        }
                                        long j12 = this.f25110Y.f24415d;
                                        if (v11.f(obj) == i10) {
                                            i11 = i13;
                                        } else {
                                            i11 = 3;
                                        }
                                        this.f25110Y = f0(bVar2, jF1, r21, j12, r10, i11);
                                    } else {
                                        K0 k14 = this.f25110Y;
                                        obj = k14.f24413b.f19094a;
                                        D1.V v16 = k14.f24412a;
                                        if (z15) {
                                            r10 = r12;
                                        } else {
                                            r10 = r12;
                                        }
                                        long j13 = this.f25110Y.f24415d;
                                        if (v11.f(obj) == i10) {
                                            i11 = i13;
                                        } else {
                                            i11 = 3;
                                        }
                                        this.f25110Y = f0(bVar2, jF1, r21, j13, r10, i11);
                                    }
                                    T0();
                                    X0(v11, this.f25110Y.f24412a);
                                    this.f25110Y = this.f25110Y.j(v11);
                                    if (!v11.u()) {
                                        this.f25124m0 = null;
                                    }
                                    Z(r12);
                                    this.f25142x.j(2);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                v11 = v10;
                                i13 = 4;
                                r22 = r13;
                                r13 = 0;
                                z11 = true;
                                i10 = -1;
                                v11 = v11;
                                bVar = bVar3;
                                r12 = r13;
                                r21 = r22;
                                K0 k15 = this.f25110Y;
                                D1.V v17 = k15.f24412a;
                                Z1.D.b bVar6 = k15.f24413b;
                                if (gVarY0.f25170f) {
                                    j10 = jF1;
                                } else {
                                    j10 = -9223372036854775807L;
                                }
                                bVar2 = bVar;
                                h2(v11, bVar2, v17, bVar6, j10, false);
                                if (z15) {
                                    K0 k16 = this.f25110Y;
                                    obj = k16.f24413b.f19094a;
                                    D1.V v18 = k16.f24412a;
                                    if (z15) {
                                        r10 = r12;
                                    } else {
                                        r10 = r12;
                                    }
                                    long j14 = this.f25110Y.f24415d;
                                    if (v11.f(obj) == i10) {
                                        i11 = i13;
                                    } else {
                                        i11 = 3;
                                    }
                                    this.f25110Y = f0(bVar2, jF1, r21, j14, r10, i11);
                                } else {
                                    K0 k17 = this.f25110Y;
                                    obj = k17.f24413b.f19094a;
                                    D1.V v19 = k17.f24412a;
                                    if (z15) {
                                        r10 = r12;
                                    } else {
                                        r10 = r12;
                                    }
                                    long j15 = this.f25110Y.f24415d;
                                    if (v11.f(obj) == i10) {
                                        i11 = i13;
                                    } else {
                                        i11 = 3;
                                    }
                                    this.f25110Y = f0(bVar2, jF1, r21, j15, r10, i11);
                                }
                                T0();
                                X0(v11, this.f25110Y.f24412a);
                                this.f25110Y = this.f25110Y.j(v11);
                                if (!v11.u()) {
                                    this.f25124m0 = null;
                                }
                                Z(r12);
                                this.f25142x.j(2);
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            v11 = v10;
                            i13 = 4;
                            r22 = r13;
                            r13 = 0;
                            z11 = true;
                            i10 = -1;
                            v11 = v11;
                            bVar = bVar3;
                            r12 = r13;
                            r21 = r22;
                            K0 k18 = this.f25110Y;
                            D1.V v110 = k18.f24412a;
                            Z1.D.b bVar7 = k18.f24413b;
                            if (gVarY0.f25170f) {
                                j10 = jF1;
                            } else {
                                j10 = -9223372036854775807L;
                            }
                            bVar2 = bVar;
                            h2(v11, bVar2, v110, bVar7, j10, false);
                            if (z15) {
                                K0 k19 = this.f25110Y;
                                obj = k19.f24413b.f19094a;
                                D1.V v111 = k19.f24412a;
                                if (z15) {
                                    r10 = r12;
                                } else {
                                    r10 = r12;
                                }
                                long j16 = this.f25110Y.f24415d;
                                if (v11.f(obj) == i10) {
                                    i11 = i13;
                                } else {
                                    i11 = 3;
                                }
                                this.f25110Y = f0(bVar2, jF1, r21, j16, r10, i11);
                            } else {
                                K0 k110 = this.f25110Y;
                                obj = k110.f24413b.f19094a;
                                D1.V v112 = k110.f24412a;
                                if (z15) {
                                    r10 = r12;
                                } else {
                                    r10 = r12;
                                }
                                long j17 = this.f25110Y.f24415d;
                                if (v11.f(obj) == i10) {
                                    i11 = i13;
                                } else {
                                    i11 = 3;
                                }
                                this.f25110Y = f0(bVar2, jF1, r21, j17, r10, i11);
                            }
                            T0();
                            X0(v11, this.f25110Y.f24412a);
                            this.f25110Y = this.f25110Y.j(v11);
                            if (!v11.u()) {
                                this.f25124m0 = null;
                            }
                            Z(r12);
                            this.f25142x.j(2);
                            throw th;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                }
                K0 k20 = this.f25110Y;
                h2(v11, bVar3, k20.f24412a, k20.f24413b, gVarY0.f25170f ? jF1 : -9223372036854775807L, false);
                D1.V v20 = v11;
                if (z15 || r23 != this.f25110Y.f24414c) {
                    K0 k21 = this.f25110Y;
                    Object obj2 = k21.f24413b.f19094a;
                    D1.V v21 = k21.f24412a;
                    this.f25110Y = f0(bVar3, jF1, r23, this.f25110Y.f24415d, (!z15 || !z10 || v21.u() || v21.l(obj2, this.f25087B).f2997f) ? z13 : z11, v20.f(obj2) == i10 ? i13 : 3);
                }
                T0();
                X0(v20, this.f25110Y.f24412a);
                this.f25110Y = this.f25110Y.j(v20);
                if (!v20.u()) {
                    this.f25124m0 = null;
                }
                Z(z13);
                this.f25142x.j(i12);
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Throwable th7) {
            th = th7;
            bVar = bVar3;
            z11 = true;
            z12 = false;
        }
    }

    private void b1(long j10) {
        this.f25142x.k(2, j10 + (h0() ? M() : S()));
    }

    private void b2() throws C1851s {
        if (this.f25110Y.f24412a.u() || !this.f25095J.t()) {
            return;
        }
        boolean zV0 = v0();
        z0();
        A0();
        B0();
        x0();
        y0(zV0);
    }

    private void c0(Z1.C c10) throws C1851s {
        if (this.f25094I.F(c10)) {
            a0((C1850r0) AbstractC0879a.e(this.f25094I.n()));
            return;
        }
        C1850r0 c1850r0V = this.f25094I.v(c10);
        if (c1850r0V != null) {
            AbstractC0879a.g(!c1850r0V.f25199f);
            float f10 = this.f25090E.e().f2942a;
            K0 k10 = this.f25110Y;
            c1850r0V.q(f10, k10.f24412a, k10.f24423l);
            if (this.f25094I.G(c10)) {
                o0();
            }
        }
    }

    private static int c2(int i10, int i11) {
        if (i10 == -1) {
            return 2;
        }
        if (i11 == 2) {
            return 1;
        }
        return i11;
    }

    private void d0(D1.M m10, float f10, boolean z10, boolean z11) {
        if (z10) {
            if (z11) {
                this.f25111Z.b(1);
            }
            this.f25110Y = this.f25110Y.g(m10);
        }
        l2(m10.f2942a);
        for (P0 p10 : this.f25128q) {
            p10.Q(f10, m10.f2942a);
        }
    }

    private void d1(boolean z10) throws C1851s {
        Z1.D.b bVar = this.f25094I.u().f25201h.f25218a;
        long jG1 = g1(bVar, this.f25110Y.f24430s, true, false);
        if (jG1 != this.f25110Y.f24430s) {
            K0 k10 = this.f25110Y;
            this.f25110Y = f0(bVar, jG1, k10.f24414c, k10.f24415d, z10, 5);
        }
    }

    private void d2() {
        K0 k10 = this.f25110Y;
        e2(k10.f24423l, k10.f24425n, k10.f24424m);
    }

    private void e0(D1.M m10, boolean z10) {
        d0(m10, m10.f2942a, true, z10);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00aa A[Catch: all -> 0x00ad, TryCatch #2 {all -> 0x00ad, blocks: (B:26:0x00a0, B:28:0x00aa, B:33:0x00b5, B:35:0x00bb, B:36:0x00be, B:38:0x00c5, B:40:0x00cf, B:42:0x00d7, B:46:0x00df, B:48:0x00ef, B:65:0x0122, B:69:0x012f), top: B:90:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b5 A[Catch: all -> 0x00ad, TryCatch #2 {all -> 0x00ad, blocks: (B:26:0x00a0, B:28:0x00aa, B:33:0x00b5, B:35:0x00bb, B:36:0x00be, B:38:0x00c5, B:40:0x00cf, B:42:0x00d7, B:46:0x00df, B:48:0x00ef, B:65:0x0122, B:69:0x012f), top: B:90:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00bb A[Catch: all -> 0x00ad, TryCatch #2 {all -> 0x00ad, blocks: (B:26:0x00a0, B:28:0x00aa, B:33:0x00b5, B:35:0x00bb, B:36:0x00be, B:38:0x00c5, B:40:0x00cf, B:42:0x00d7, B:46:0x00df, B:48:0x00ef, B:65:0x0122, B:69:0x012f), top: B:90:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00c5 A[Catch: all -> 0x00ad, TryCatch #2 {all -> 0x00ad, blocks: (B:26:0x00a0, B:28:0x00aa, B:33:0x00b5, B:35:0x00bb, B:36:0x00be, B:38:0x00c5, B:40:0x00cf, B:42:0x00d7, B:46:0x00df, B:48:0x00ef, B:65:0x0122, B:69:0x012f), top: B:90:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00cf A[Catch: all -> 0x00ad, TryCatch #2 {all -> 0x00ad, blocks: (B:26:0x00a0, B:28:0x00aa, B:33:0x00b5, B:35:0x00bb, B:36:0x00be, B:38:0x00c5, B:40:0x00cf, B:42:0x00d7, B:46:0x00df, B:48:0x00ef, B:65:0x0122, B:69:0x012f), top: B:90:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:64:0x0121  */
    /* JADX WARN: Code duplicated, block: B:67:0x012c  */
    /* JADX WARN: Code duplicated, block: B:68:0x012e  */
    /* JADX WARN: Code duplicated, block: B:72:0x0137  */
    private void e1(h hVar, boolean z10) throws Throwable {
        long jLongValue;
        Z1.D.b bVarQ;
        long j10;
        boolean z11;
        long j11;
        Z1.D.b bVar;
        long j12;
        long jE;
        boolean z12;
        long jF1;
        long j13;
        Z1.D.b bVar2;
        Z1.D.b bVar3;
        long j14;
        C1850r0 c1850r0U;
        boolean z13;
        K0 k10;
        int i10;
        int i11;
        long j15;
        C1845o0 c1845o0 = this;
        c1845o0.f25111Z.b(z10 ? 1 : 0);
        if (c1845o0.f25108W) {
            c1845o0.f25109X = hVar;
            return;
        }
        Pair pairZ0 = Z0(c1845o0.f25110Y.f24412a, hVar, true, c1845o0.f25118g0, c1845o0.f25119h0, c1845o0.f25086A, c1845o0.f25087B);
        try {
            if (pairZ0 != null) {
                Object obj = pairZ0.first;
                jLongValue = ((Long) pairZ0.second).longValue();
                long j16 = hVar.f25173c == -9223372036854775807L ? -9223372036854775807L : jLongValue;
                bVarQ = c1845o0.f25094I.Q(c1845o0.f25110Y.f24412a, obj, jLongValue);
                if (bVarQ.b()) {
                    c1845o0.f25110Y.f24412a.l(bVarQ.f19094a, c1845o0.f25087B);
                    jLongValue = c1845o0.f25087B.l(bVarQ.f19095b) == bVarQ.f19096c ? c1845o0.f25087B.h() : 0L;
                    z11 = true;
                    j11 = j16;
                } else {
                    j10 = 0;
                    z11 = hVar.f25173c == -9223372036854775807L;
                    j11 = j16;
                }
                if (c1845o0.f25110Y.f24412a.u()) {
                    if (pairZ0 == null) {
                        if (c1845o0.f25110Y.f24416e != 1) {
                            c1845o0.I1(4);
                        }
                        c1845o0.S0(false, true, false, true);
                    } else {
                        if (bVarQ.equals(c1845o0.f25110Y.f24413b)) {
                            c1850r0U = c1845o0.f25094I.u();
                            if (c1850r0U == null && c1850r0U.f25199f && jLongValue != j10) {
                                jE = c1850r0U.f25194a.e(jLongValue, c1845o0.R(c1845o0.f25086A.f3031m));
                            } else {
                                jE = jLongValue;
                            }
                            z13 = z11;
                            try {
                                if (G1.Y.B1(jE) == G1.Y.B1(c1845o0.f25110Y.f24430s) || !((i10 = (k10 = c1845o0.f25110Y).f24416e) == 2 || i10 == 3)) {
                                    z11 = z13;
                                } else {
                                    j14 = k10.f24430s;
                                    bVar3 = bVarQ;
                                    i11 = 2;
                                    j15 = j14;
                                    z11 = z13;
                                }
                            } catch (Throwable th) {
                                th = th;
                                z11 = z13;
                                bVar = bVarQ;
                                j12 = jLongValue;
                                c1845o0.f25110Y = c1845o0.f0(bVar, j12, j11, j12, z11, 2);
                                throw th;
                            }
                        } else {
                            jE = jLongValue;
                        }
                        c1845o0.f25108W = c1845o0.f25107V;
                        if (c1845o0.f25110Y.f24416e == 4) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        jF1 = c1845o0.f1(bVarQ, jE, z12);
                        z11 |= jLongValue != jF1;
                        try {
                            K0 k11 = c1845o0.f25110Y;
                            D1.V v10 = k11.f24412a;
                            j13 = j11;
                            bVar2 = bVarQ;
                            try {
                                c1845o0.h2(v10, bVar2, v10, k11.f24413b, j13, true);
                                bVar3 = bVar2;
                                j11 = j13;
                                j14 = jF1;
                                i11 = 2;
                                j15 = j14;
                                c1845o0 = this;
                            } catch (Throwable th2) {
                                th = th2;
                                bVar = bVar2;
                                j11 = j13;
                                j12 = jF1;
                                c1845o0.f25110Y = c1845o0.f0(bVar, j12, j11, j12, z11, 2);
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            bVar = bVarQ;
                        }
                    }
                    c1845o0.f25110Y = c1845o0.f0(bVar3, j14, j11, j15, z11, i11);
                    return;
                }
                c1845o0.f25124m0 = hVar;
                bVar3 = bVarQ;
                j14 = jLongValue;
                i11 = 2;
                j15 = j14;
                c1845o0 = this;
                c1845o0.f25110Y = c1845o0.f0(bVar3, j14, j11, j15, z11, i11);
                return;
            }
            Pair pairP = c1845o0.P(c1845o0.f25110Y.f24412a);
            bVarQ = (Z1.D.b) pairP.first;
            jLongValue = ((Long) pairP.second).longValue();
            z11 = !c1845o0.f25110Y.f24412a.u();
            j11 = -9223372036854775807L;
            if (c1845o0.f25110Y.f24412a.u()) {
                if (pairZ0 == null) {
                    if (c1845o0.f25110Y.f24416e != 1) {
                        c1845o0.I1(4);
                    }
                    c1845o0.S0(false, true, false, true);
                } else {
                    if (bVarQ.equals(c1845o0.f25110Y.f24413b)) {
                        c1850r0U = c1845o0.f25094I.u();
                        if (c1850r0U == null) {
                            jE = jLongValue;
                        } else {
                            jE = jLongValue;
                        }
                        z13 = z11;
                        if (G1.Y.B1(jE) == G1.Y.B1(c1845o0.f25110Y.f24430s)) {
                        }
                        z11 = z13;
                    } else {
                        jE = jLongValue;
                    }
                    c1845o0.f25108W = c1845o0.f25107V;
                    if (c1845o0.f25110Y.f24416e == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    jF1 = c1845o0.f1(bVarQ, jE, z12);
                    z11 |= jLongValue != jF1;
                    K0 k12 = c1845o0.f25110Y;
                    D1.V v11 = k12.f24412a;
                    j13 = j11;
                    bVar2 = bVarQ;
                    c1845o0.h2(v11, bVar2, v11, k12.f24413b, j13, true);
                    bVar3 = bVar2;
                    j11 = j13;
                    j14 = jF1;
                    i11 = 2;
                    j15 = j14;
                    c1845o0 = this;
                }
                c1845o0.f25110Y = c1845o0.f0(bVar3, j14, j11, j15, z11, i11);
                return;
            }
            c1845o0.f25124m0 = hVar;
            bVar3 = bVarQ;
            j14 = jLongValue;
            i11 = 2;
            j15 = j14;
            c1845o0 = this;
            c1845o0.f25110Y = c1845o0.f0(bVar3, j14, j11, j15, z11, i11);
            return;
        } catch (Throwable th4) {
            th = th4;
        }
        j10 = 0;
    }

    private void e2(boolean z10, int i10, int i11) {
        f2(z10, this.f25103R.n(z10, this.f25110Y.f24416e), i10, i11);
    }

    private K0 f0(Z1.D.b bVar, long j10, long j11, long j12, boolean z10, int i10) {
        List list;
        Z1.n0 n0Var;
        p031c2.H h10;
        this.f25129q0 = (!this.f25129q0 && j10 == this.f25110Y.f24430s && bVar.equals(this.f25110Y.f24413b)) ? false : true;
        T0();
        K0 k10 = this.f25110Y;
        Z1.n0 n0Var2 = k10.f24419h;
        p031c2.H h11 = k10.f24420i;
        List listF = k10.f24421j;
        if (this.f25095J.t()) {
            C1850r0 c1850r0U = this.f25094I.u();
            Z1.n0 n0VarO = c1850r0U == null ? Z1.n0.f19433d : c1850r0U.o();
            p031c2.H hP = c1850r0U == null ? this.f25136u : c1850r0U.p();
            AbstractC1937u abstractC1937uK = K(hP.f27638c);
            if (c1850r0U != null) {
                C1852s0 c1852s0 = c1850r0U.f25201h;
                if (c1852s0.f25220c != j11) {
                    c1850r0U.f25201h = c1852s0.a(j11);
                }
            }
            w0();
            n0Var = n0VarO;
            h10 = hP;
            list = abstractC1937uK;
        } else {
            if (!bVar.equals(this.f25110Y.f24413b)) {
                n0Var2 = Z1.n0.f19433d;
                h11 = this.f25136u;
                listF = AbstractC1937u.F();
            }
            list = listF;
            n0Var = n0Var2;
            h10 = h11;
        }
        if (z10) {
            this.f25111Z.d(i10);
        }
        return this.f25110Y.d(bVar, j10, j11, j12, T(), n0Var, h10, list);
    }

    private long f1(Z1.D.b bVar, long j10, boolean z10) {
        return g1(bVar, j10, this.f25094I.u() != this.f25094I.y(), z10);
    }

    private void f2(boolean z10, int i10, int i11, int i12) {
        boolean z11 = z10 && i10 != -1;
        int iC2 = c2(i10, i12);
        int iI2 = i2(i10, i11);
        K0 k10 = this.f25110Y;
        if (k10.f24423l == z11 && k10.f24425n == iI2 && k10.f24424m == iC2) {
            return;
        }
        this.f25110Y = k10.e(z11, iC2, iI2);
        j2(false, false);
        G0(z11);
        if (!Q1()) {
            W1();
            g2();
            K0 k11 = this.f25110Y;
            if (k11.f24427p) {
                this.f25110Y = k11.i(false);
            }
            this.f25094I.K(this.f25125n0);
            return;
        }
        int i13 = this.f25110Y.f24416e;
        if (i13 == 3) {
            this.f25090E.g();
            T1();
            this.f25142x.j(2);
        } else if (i13 == 2) {
            this.f25142x.j(2);
        }
    }

    private boolean g0() {
        C1850r0 c1850r0Y = this.f25094I.y();
        if (!c1850r0Y.f25199f) {
            return false;
        }
        int i10 = 0;
        while (true) {
            P0[] p0Arr = this.f25128q;
            if (i10 >= p0Arr.length) {
                return true;
            }
            if (!p0Arr[i10].o(c1850r0Y)) {
                return false;
            }
            i10++;
        }
    }

    private long g1(Z1.D.b bVar, long j10, boolean z10, boolean z11) throws C1851s {
        W1();
        j2(false, true);
        if (z11 || this.f25110Y.f24416e == 3) {
            I1(2);
        }
        C1850r0 c1850r0U = this.f25094I.u();
        C1850r0 c1850r0K = c1850r0U;
        while (c1850r0K != null && !bVar.equals(c1850r0K.f25201h.f25218a)) {
            c1850r0K = c1850r0K.k();
        }
        if (z10 || c1850r0U != c1850r0K || (c1850r0K != null && c1850r0K.D(j10) < 0)) {
            E();
            if (c1850r0K != null) {
                while (this.f25094I.u() != c1850r0K) {
                    this.f25094I.b();
                }
                this.f25094I.N(c1850r0K);
                c1850r0K.B(1000000000000L);
                H();
                c1850r0K.f25202i = true;
            }
        }
        C();
        if (c1850r0K != null) {
            this.f25094I.N(c1850r0K);
            if (!c1850r0K.f25199f) {
                c1850r0K.f25201h = c1850r0K.f25201h.b(j10);
            } else if (c1850r0K.f25200g) {
                j10 = c1850r0K.f25194a.k(j10);
                c1850r0K.f25194a.v(j10 - this.f25088C, this.f25089D);
            }
            U0(j10);
            n0();
        } else {
            this.f25094I.g();
            U0(j10);
        }
        Z(false);
        this.f25142x.j(2);
        return j10;
    }

    private void g2() {
        C1850r0 c1850r0U = this.f25094I.u();
        if (c1850r0U == null) {
            return;
        }
        long jL = c1850r0U.f25199f ? c1850r0U.f25194a.l() : -9223372036854775807L;
        if (jL != -9223372036854775807L) {
            if (!c1850r0U.s()) {
                this.f25094I.N(c1850r0U);
                Z(false);
                n0();
            }
            U0(jL);
            if (jL != this.f25110Y.f24430s) {
                K0 k10 = this.f25110Y;
                long j10 = jL;
                this.f25110Y = f0(k10.f24413b, j10, k10.f24414c, j10, true, 5);
            }
        } else {
            long jI = this.f25090E.i(c1850r0U != this.f25094I.y());
            this.f25125n0 = jI;
            long jC = c1850r0U.C(jI);
            u0(this.f25110Y.f24430s, jC);
            if (this.f25090E.u()) {
                boolean z10 = !this.f25111Z.f25163d;
                K0 k11 = this.f25110Y;
                this.f25110Y = f0(k11.f24413b, jC, k11.f24414c, jC, z10, 6);
            } else {
                this.f25110Y.o(jC);
            }
        }
        this.f25110Y.f24428q = this.f25094I.n().j();
        this.f25110Y.f24429r = T();
        K0 k12 = this.f25110Y;
        if (k12.f24423l && k12.f24416e == 3 && S1(k12.f24412a, k12.f24413b) && this.f25110Y.f24426o.f2942a == 1.0f) {
            float fA = this.f25096K.a(L(), this.f25110Y.f24429r);
            if (this.f25090E.e().f2942a != fA) {
                o1(this.f25110Y.f24426o.d(fA));
                d0(this.f25110Y.f24426o, this.f25090E.e().f2942a, false, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean h0() {
        if (this.f25099N) {
            return true;
        }
        return this.f25107V && this.f25105T.f8481g;
    }

    private void h1(L0 l10) {
        if (l10.e() == -9223372036854775807L) {
            i1(l10);
            return;
        }
        if (this.f25110Y.f24412a.u()) {
            this.f25091F.add(new d(l10));
            return;
        }
        d dVar = new d(l10);
        D1.V v10 = this.f25110Y.f24412a;
        if (!W0(dVar, v10, v10, this.f25118g0, this.f25119h0, this.f25086A, this.f25087B)) {
            l10.j(false);
        } else {
            this.f25091F.add(dVar);
            Collections.sort(this.f25091F);
        }
    }

    private void h2(D1.V v10, Z1.D.b bVar, D1.V v11, Z1.D.b bVar2, long j10, boolean z10) {
        if (!S1(v10, bVar)) {
            D1.M m10 = bVar.b() ? D1.M.f2939d : this.f25110Y.f24426o;
            if (this.f25090E.e().equals(m10)) {
                return;
            }
            o1(m10);
            d0(this.f25110Y.f24426o, m10.f2942a, false, false);
            return;
        }
        v10.r(v10.l(bVar.f19094a, this.f25087B).f2994c, this.f25086A);
        this.f25096K.d((D1.A.g) G1.Y.l(this.f25086A.f3028j));
        if (j10 != -9223372036854775807L) {
            this.f25096K.e(N(v10, bVar.f19094a, j10));
            return;
        }
        if (!Objects.equals(!v11.u() ? v11.r(v11.l(bVar2.f19094a, this.f25087B).f2994c, this.f25086A).f3019a : null, this.f25086A.f3019a) || z10) {
            this.f25096K.e(-9223372036854775807L);
        }
    }

    private static boolean i0(boolean z10, Z1.D.b bVar, long j10, Z1.D.b bVar2, D1.V.b bVar3, long j11) {
        if (!z10 && j10 == j11 && bVar.f19094a.equals(bVar2.f19094a)) {
            if (bVar.b() && bVar3.s(bVar.f19095b)) {
                return (bVar3.i(bVar.f19095b, bVar.f19096c) == 4 || bVar3.i(bVar.f19095b, bVar.f19096c) == 2) ? false : true;
            }
            if (bVar2.b() && bVar3.s(bVar2.f19095b)) {
                return true;
            }
        }
        return false;
    }

    private void i1(L0 l10) {
        if (l10.b() != this.f25146z) {
            this.f25142x.e(15, l10).a();
            return;
        }
        B(l10);
        int i10 = this.f25110Y.f24416e;
        if (i10 == 3 || i10 == 2) {
            this.f25142x.j(2);
        }
    }

    private static int i2(int i10, int i11) {
        if (i10 == 0) {
            return 1;
        }
        if (i11 == 1) {
            return 0;
        }
        return i11;
    }

    private boolean j0(C1850r0 c1850r0) {
        return (c1850r0 == null || c1850r0.r() || c1850r0.l() == Long.MIN_VALUE) ? false : true;
    }

    private void j1(final L0 l10) {
        Looper looperB = l10.b();
        if (looperB.getThread().isAlive()) {
            this.f25092G.d(looperB, null).i(new Runnable() { // from class: androidx.media3.exoplayer.l0
                @Override // java.lang.Runnable
                public final void run() {
                    C1845o0.m(this.f25068q, l10);
                }
            });
        } else {
            AbstractC0899v.i("TAG", "Trying to send message on a dead thread.");
            l10.j(false);
        }
    }

    private void j2(boolean z10, boolean z11) {
        this.f25115d0 = z10;
        this.f25116e0 = (!z10 || z11) ? -9223372036854775807L : this.f25092G.e();
    }

    private boolean k0(int i10, Z1.D.b bVar) {
        if (this.f25094I.x() == null || !this.f25094I.x().f25201h.f25218a.equals(bVar)) {
            return false;
        }
        return this.f25128q[i10].v(this.f25094I.x());
    }

    private void k1(long j10) {
        for (P0 p10 : this.f25128q) {
            p10.N(j10);
        }
    }

    private boolean k2() throws C1851s {
        C1850r0 c1850r0Y = this.f25094I.y();
        p031c2.H hP = c1850r0Y.p();
        boolean z10 = true;
        int i10 = 0;
        while (true) {
            P0[] p0Arr = this.f25128q;
            if (i10 >= p0Arr.length) {
                break;
            }
            int iH = p0Arr[i10].h();
            int iJ = this.f25128q[i10].J(c1850r0Y, hP, this.f25090E);
            if ((iJ & 2) != 0 && this.f25122k0) {
                r1(false);
            }
            this.f25123l0 -= iH - this.f25128q[i10].h();
            z10 &= (iJ & 1) != 0;
            i10++;
        }
        if (z10) {
            for (int i11 = 0; i11 < this.f25128q.length; i11++) {
                if (hP.c(i11) && !this.f25128q[i11].x(c1850r0Y)) {
                    G(c1850r0Y, i11, false, c1850r0Y.n());
                }
            }
        }
        return z10;
    }

    public static /* synthetic */ void l(C1845o0 c1845o0, p074f2.s sVar, long j10, long j11, C0739v c0739v, MediaFormat mediaFormat) {
        c1845o0.getClass();
        sVar.e(j10, j11, c0739v, mediaFormat);
        c1845o0.e(j10, j11, c0739v, mediaFormat);
    }

    private boolean l0() {
        C1850r0 c1850r0U = this.f25094I.u();
        long j10 = c1850r0U.f25201h.f25222e;
        if (c1850r0U.f25199f) {
            return j10 == -9223372036854775807L || this.f25110Y.f24430s < j10 || !Q1();
        }
        return false;
    }

    private void l2(float f10) {
        for (C1850r0 c1850r0U = this.f25094I.u(); c1850r0U != null; c1850r0U = c1850r0U.k()) {
            for (p031c2.A a10 : c1850r0U.p().f27638c) {
                if (a10 != null) {
                    a10.h(f10);
                }
            }
        }
    }

    public static /* synthetic */ void m(C1845o0 c1845o0, L0 l10) {
        c1845o0.getClass();
        try {
            c1845o0.B(l10);
        } catch (C1851s e10) {
            AbstractC0899v.e("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e10);
            throw new RuntimeException(e10);
        }
    }

    private static boolean m0(K0 k10, D1.V.b bVar) {
        Z1.D.b bVar2 = k10.f24413b;
        D1.V v10 = k10.f24412a;
        return v10.u() || v10.l(bVar2.f19094a, bVar).f2997f;
    }

    private void m1(C0720b c0720b, boolean z10) {
        this.f25134t.l(c0720b);
        C1828g c1828g = this.f25103R;
        if (!z10) {
            c0720b = null;
        }
        c1828g.k(c0720b);
        d2();
    }

    private void n0() {
        boolean zP1 = P1();
        this.f25117f0 = zP1;
        if (zP1) {
            C1850r0 c1850r0 = (C1850r0) AbstractC0879a.e(this.f25094I.n());
            c1850r0.e(new C1849q0.b().f(c1850r0.C(this.f25125n0)).g(this.f25090E.e().f2942a).e(this.f25116e0).d());
        }
        X1();
    }

    private void n1(boolean z10, C0890l c0890l) {
        if (this.f25120i0 != z10) {
            this.f25120i0 = z10;
            if (!z10) {
                for (P0 p10 : this.f25128q) {
                    p10.L();
                }
            }
        }
        if (c0890l != null) {
            c0890l.f();
        }
    }

    private void o0() {
        this.f25094I.I();
        C1850r0 c1850r0W = this.f25094I.w();
        if (c1850r0W != null) {
            if ((!c1850r0W.f25198e || c1850r0W.f25199f) && !c1850r0W.f25194a.d()) {
                if (this.f25138v.g(this.f25110Y.f24412a, c1850r0W.f25201h.f25218a, c1850r0W.f25199f ? c1850r0W.f25194a.h() : 0L)) {
                    if (c1850r0W.f25198e) {
                        c1850r0W.e(new C1849q0.b().f(c1850r0W.C(this.f25125n0)).g(this.f25090E.e().f2942a).e(this.f25116e0).d());
                    } else {
                        c1850r0W.v(this, c1850r0W.f25201h.f25219b);
                    }
                }
            }
        }
    }

    private void o1(D1.M m10) {
        this.f25142x.l(16);
        this.f25090E.f(m10);
    }

    private void p0() {
        for (P0 p10 : this.f25128q) {
            p10.D();
        }
    }

    private void p1(b bVar) throws Throwable {
        this.f25111Z.b(1);
        if (bVar.f25150c != -1) {
            this.f25124m0 = new h(new M0(bVar.f25148a, bVar.f25149b), bVar.f25150c, bVar.f25151d);
        }
        b0(this.f25095J.C(bVar.f25148a, bVar.f25149b), false);
    }

    private void q0() {
        this.f25111Z.c(this.f25110Y);
        if (this.f25111Z.f25160a) {
            this.f25093H.a(this.f25111Z);
            this.f25111Z = new e(this.f25110Y);
        }
    }

    private void r0() throws C1851s {
        C1850r0 c1850r0X = this.f25094I.x();
        if (c1850r0X == null) {
            return;
        }
        p031c2.H hP = c1850r0X.p();
        for (int i10 = 0; i10 < this.f25128q.length; i10++) {
            if (hP.c(i10) && this.f25128q[i10].s() && !this.f25128q[i10].u()) {
                this.f25128q[i10].X();
                G(c1850r0X, i10, false, c1850r0X.n());
            }
        }
        if (y()) {
            this.f25141w0 = c1850r0X.f25194a.l();
            if (c1850r0X.s()) {
                return;
            }
            this.f25094I.N(c1850r0X);
            Z(false);
            n0();
        }
    }

    private void r1(boolean z10) {
        if (z10 == this.f25122k0) {
            return;
        }
        this.f25122k0 = z10;
        if (z10 || !this.f25110Y.f24427p) {
            return;
        }
        this.f25142x.j(2);
    }

    private void s0(int i10) {
        P0 p10 = this.f25128q[i10];
        try {
            p10.G((C1850r0) AbstractC0879a.e(this.f25094I.u()));
        } catch (IOException | RuntimeException e10) {
            int iM = p10.m();
            if (iM != 3 && iM != 5) {
                throw e10;
            }
            p031c2.H hP = this.f25094I.u().p();
            AbstractC0899v.e("ExoPlayerImplInternal", "Disabling track due to error: " + C0739v.l(hP.f27638c[i10].p()), e10);
            p031c2.H h10 = new p031c2.H((L1.J[]) hP.f27637b.clone(), (p031c2.A[]) hP.f27638c.clone(), hP.f27639d, hP.f27640e);
            h10.f27637b[i10] = null;
            h10.f27638c[i10] = null;
            D(i10);
            this.f25094I.u().a(h10, this.f25110Y.f24430s, false);
        }
    }

    private void s1(boolean z10) throws C1851s {
        this.f25113b0 = z10;
        T0();
        if (!this.f25114c0 || this.f25094I.y() == this.f25094I.u()) {
            return;
        }
        d1(true);
        Z(false);
    }

    private void t0(final int i10, final boolean z10) {
        boolean[] zArr = this.f25132s;
        if (zArr[i10] != z10) {
            zArr[i10] = z10;
            this.f25101P.i(new Runnable() { // from class: androidx.media3.exoplayer.k0
                @Override // java.lang.Runnable
                public final void run() {
                    C1845o0 c1845o0 = this.f25050q;
                    int i11 = i10;
                    c1845o0.f25100O.o0(i11, c1845o0.f25128q[i11].m(), z10);
                }
            });
        }
    }

    private void u(b bVar, int i10) throws Throwable {
        this.f25111Z.b(1);
        J0 j10 = this.f25095J;
        if (i10 == -1) {
            i10 = j10.r();
        }
        b0(j10.f(i10, bVar.f25148a, bVar.f25149b), false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0079, code lost:
    
        r3 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void u0(long r9, long r11) {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.C1845o0.u0(long, long):void");
    }

    private void u1(boolean z10, int i10, boolean z11, int i11) {
        this.f25111Z.b(z11 ? 1 : 0);
        e2(z10, i10, i11);
    }

    private boolean v0() {
        C1852s0 c1852s0T;
        this.f25094I.K(this.f25125n0);
        boolean z10 = false;
        if (this.f25094I.T() && (c1852s0T = this.f25094I.t(this.f25125n0, this.f25110Y)) != null) {
            C1850r0 c1850r0H = this.f25094I.h(c1852s0T);
            if (!c1850r0H.f25198e) {
                c1850r0H.v(this, c1852s0T.f25219b);
            } else if (c1850r0H.f25199f) {
                this.f25142x.e(8, c1850r0H.f25194a).a();
            }
            if (this.f25094I.u() == c1850r0H) {
                U0(c1852s0T.f25219b);
            }
            Z(false);
            z10 = true;
        }
        if (!this.f25117f0) {
            n0();
            return z10;
        }
        this.f25117f0 = j0(this.f25094I.n());
        X1();
        return z10;
    }

    private void w() {
        p031c2.H hP = this.f25094I.u().p();
        for (int i10 = 0; i10 < this.f25128q.length; i10++) {
            if (hP.c(i10)) {
                this.f25128q[i10].f();
            }
        }
    }

    private void w0() {
        C1850r0 c1850r0U;
        boolean z10;
        if (this.f25094I.u() == this.f25094I.y() && (c1850r0U = this.f25094I.u()) != null) {
            p031c2.H hP = c1850r0U.p();
            boolean z11 = false;
            int i10 = 0;
            boolean z12 = false;
            while (true) {
                if (i10 >= this.f25128q.length) {
                    z10 = true;
                    break;
                }
                if (hP.c(i10)) {
                    if (this.f25128q[i10].m() != 1) {
                        z10 = false;
                        break;
                    } else if (hP.f27637b[i10].f8472a != 0) {
                        z12 = true;
                    }
                }
                i10++;
            }
            if (z12 && z10) {
                z11 = true;
            }
            r1(z11);
        }
    }

    private void w1(D1.M m10) {
        o1(m10);
        e0(this.f25090E.e(), true);
    }

    private void x() {
        for (P0 p10 : this.f25128q) {
            p10.R(this.f25107V ? this.f25105T : null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0047  */
    private void x0() {
        boolean z10;
        boolean z11 = false;
        while (O1()) {
            if (z11) {
                q0();
            }
            this.f25143x0 = false;
            C1850r0 c1850r0 = (C1850r0) AbstractC0879a.e(this.f25094I.b());
            if (this.f25110Y.f24413b.f19094a.equals(c1850r0.f25201h.f25218a.f19094a)) {
                Z1.D.b bVar = this.f25110Y.f24413b;
                if (bVar.f19095b == -1) {
                    Z1.D.b bVar2 = c1850r0.f25201h.f25218a;
                    if (bVar2.f19095b != -1 || bVar.f19098e == bVar2.f19098e) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            C1852s0 c1852s0 = c1850r0.f25201h;
            Z1.D.b bVar3 = c1852s0.f25218a;
            long j10 = c1852s0.f25219b;
            this.f25110Y = f0(bVar3, j10, c1852s0.f25220c, j10, !z10, 0);
            T0();
            g2();
            if (y() && c1850r0 == this.f25094I.x()) {
                p0();
            }
            if (this.f25110Y.f24416e == 3) {
                T1();
            }
            w();
            z11 = true;
        }
    }

    private void x1(ExoPlayer.c cVar) {
        this.f25137u0 = cVar;
        this.f25094I.V(this.f25110Y.f24412a, cVar);
    }

    private boolean y() {
        if (!this.f25102Q) {
            return false;
        }
        for (P0 p10 : this.f25128q) {
            if (p10.u()) {
                return true;
            }
        }
        return false;
    }

    private void y0(boolean z10) {
        if (this.f25137u0.f24364a == -9223372036854775807L) {
            return;
        }
        if (z10 || !this.f25110Y.f24412a.equals(this.f25139v0)) {
            D1.V v10 = this.f25110Y.f24412a;
            this.f25139v0 = v10;
            this.f25094I.B(v10);
        }
        o0();
    }

    private void z() throws C1851s {
        R0();
    }

    private void z0() throws C1851s {
        C1850r0 c1850r0X;
        if (this.f25114c0 || !this.f25102Q || this.f25143x0 || y() || (c1850r0X = this.f25094I.x()) == null || c1850r0X != this.f25094I.y() || c1850r0X.k() == null || !c1850r0X.k().f25199f) {
            return;
        }
        this.f25094I.c();
        r0();
    }

    private void z1(int i10) throws C1851s {
        this.f25118g0 = i10;
        int iX = this.f25094I.X(this.f25110Y.f24412a, i10);
        if ((iX & 1) != 0) {
            d1(true);
        } else if ((iX & 2) != 0) {
            C();
        }
        Z(false);
    }

    public void A1(boolean z10) {
        this.f25142x.e(36, Boolean.valueOf(z10)).a();
    }

    public void C1(L1.L l10) {
        this.f25142x.e(38, l10).a();
    }

    public void E0(int i10, int i11, int i12, Z1.e0 e0Var) {
        this.f25142x.e(19, new c(i10, i11, i12, e0Var)).a();
    }

    public void F1(boolean z10) {
        this.f25142x.h(12, z10 ? 1 : 0, 0).a();
    }

    @Override // Z1.d0.a
    /* JADX INFO: renamed from: I0, reason: merged with bridge method [inline-methods] */
    public void g(Z1.C c10) {
        this.f25142x.e(9, c10).a();
    }

    public void J(long j10) {
        this.f25133s0 = j10;
    }

    public void J0() {
        this.f25142x.a(29).a();
    }

    public boolean K1(Object obj, long j10) {
        if (!this.f25112a0 && this.f25146z.getThread().isAlive()) {
            C0890l c0890l = new C0890l(this.f25092G);
            this.f25142x.e(30, new Pair(obj, c0890l)).a();
            if (j10 != -9223372036854775807L) {
                return c0890l.c(j10);
            }
        }
        return true;
    }

    public boolean L0() {
        if (this.f25112a0 || !this.f25146z.getThread().isAlive()) {
            return true;
        }
        this.f25112a0 = true;
        C0890l c0890l = new C0890l(this.f25092G);
        this.f25142x.e(7, c0890l).a();
        return c0890l.c(this.f25097L);
    }

    public void M1(float f10) {
        this.f25142x.e(32, Float.valueOf(f10)).a();
    }

    public void P0(int i10, int i11, Z1.e0 e0Var) {
        this.f25142x.d(20, i10, i11, e0Var).a();
    }

    public Looper Q() {
        return this.f25146z;
    }

    public void U1() {
        this.f25142x.a(6).a();
    }

    public void Z1(int i10, int i11, List list) {
        this.f25142x.d(27, i10, i11, list).a();
    }

    @Override // c2.G.a
    public void a(N0 n10) {
        this.f25142x.j(26);
    }

    @Override // c2.G.a
    public void b() {
        this.f25142x.j(10);
    }

    @Override // androidx.media3.exoplayer.J0.d
    public void c() {
        this.f25142x.l(2);
        this.f25142x.j(22);
    }

    public void c1(D1.V v10, int i10, long j10) {
        this.f25142x.e(3, new h(v10, i10, j10)).a();
    }

    @Override // androidx.media3.exoplayer.C1828g.a
    public void d(float f10) {
        this.f25142x.j(34);
    }

    @Override // p074f2.s
    public void e(long j10, long j11, C0739v c0739v, MediaFormat mediaFormat) {
        if (this.f25108W) {
            this.f25142x.a(37).a();
        }
    }

    @Override // androidx.media3.exoplayer.C1828g.a
    public void h(int i10) {
        this.f25142x.h(33, i10, 0).a();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) throws Throwable {
        int i10;
        Z1.D.b bVar;
        C1850r0 c1850r0Y;
        int i11 = 1000;
        try {
            switch (message.what) {
                case 1:
                    boolean z10 = message.arg1 != 0;
                    int i12 = message.arg2;
                    u1(z10, i12 >> 4, true, i12 & 15);
                    break;
                case 2:
                    F();
                    break;
                case 3:
                    e1((h) message.obj, true);
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    w1((D1.M) message.obj);
                    break;
                case 5:
                    E1((L1.M) message.obj);
                    break;
                case 6:
                    V1(false, true);
                    break;
                case 7:
                    M0((C0890l) message.obj);
                    return true;
                case 8:
                    c0((Z1.C) message.obj);
                    break;
                case 9:
                    X((Z1.C) message.obj);
                    break;
                case 10:
                    Q0();
                    break;
                case 11:
                    z1(message.arg1);
                    break;
                case 12:
                    G1(message.arg1 != 0);
                    break;
                case 13:
                    n1(message.arg1 != 0, (C0890l) message.obj);
                    break;
                case 14:
                    h1((L0) message.obj);
                    break;
                case 15:
                    j1((L0) message.obj);
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                    e0((D1.M) message.obj, false);
                    break;
                case 17:
                    p1((b) message.obj);
                    break;
                case 18:
                    u((b) message.obj, message.arg1);
                    break;
                case 19:
                    D0((c) message.obj);
                    break;
                case 20:
                    O0(message.arg1, message.arg2, (Z1.e0) message.obj);
                    break;
                case 21:
                    H1((Z1.e0) message.obj);
                    break;
                case 22:
                    C0();
                    break;
                case 23:
                    s1(message.arg1 != 0);
                    break;
                case 24:
                default:
                    return false;
                case 25:
                    z();
                    break;
                case 26:
                    R0();
                    break;
                case 27:
                    a2(message.arg1, message.arg2, (List) message.obj);
                    break;
                case 28:
                    x1((ExoPlayer.c) message.obj);
                    break;
                case 29:
                    K0();
                    break;
                case 30:
                    Pair pair = (Pair) message.obj;
                    L1(pair.first, (C0890l) pair.second);
                    break;
                case 31:
                    m1((C0720b) message.obj, message.arg1 != 0);
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                    N1(((Float) message.obj).floatValue());
                    break;
                case 33:
                    V(message.arg1);
                    break;
                case 34:
                    W();
                    break;
                case 35:
                    J1((p074f2.s) message.obj);
                    break;
                case 36:
                    B1(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.f25108W = false;
                    h hVar = this.f25109X;
                    if (hVar != null) {
                        e1(hVar, false);
                        this.f25109X = null;
                    }
                    break;
                case 38:
                    D1((L1.L) message.obj);
                    break;
            }
        } catch (D1.J e10) {
            int i13 = e10.f2927r;
            if (i13 == 1) {
                i11 = e10.f2926q ? 3001 : 3003;
            } else if (i13 == 4) {
                i11 = e10.f2926q ? 3002 : 3004;
            }
            Y(e10, i11);
        } catch (I1.k e11) {
            Y(e11, e11.f7401q);
        } catch (InterfaceC1257m.a e12) {
            Y(e12, e12.f13600q);
        } catch (C1592b e13) {
            Y(e13, 1002);
        } catch (C1851s e14) {
            e = e14;
            if (e.f25217z == 1 && (c1850r0Y = this.f25094I.y()) != null && e.f25215E == null) {
                e = e.h(c1850r0Y.f25201h.f25218a);
            }
            if (e.f25217z == 1 && (bVar = e.f25215E) != null && k0(e.f25212B, bVar)) {
                this.f25143x0 = true;
                C();
                C1850r0 c1850r0X = this.f25094I.x();
                C1850r0 c1850r0U = this.f25094I.u();
                if (this.f25094I.u() != c1850r0X) {
                    while (c1850r0U != null && c1850r0U.k() != c1850r0X) {
                        c1850r0U = c1850r0U.k();
                    }
                }
                this.f25094I.N(c1850r0U);
                if (this.f25110Y.f24416e != 4) {
                    n0();
                    this.f25142x.j(2);
                }
            } else {
                C1851s c1851s = this.f25131r0;
                if (c1851s != null) {
                    c1851s.addSuppressed(e);
                    e = this.f25131r0;
                }
                if (e.f25217z == 1 && this.f25094I.u() != this.f25094I.y()) {
                    while (this.f25094I.u() != this.f25094I.y()) {
                        this.f25094I.b();
                    }
                    C1850r0 c1850r0 = (C1850r0) AbstractC0879a.e(this.f25094I.u());
                    q0();
                    C1852s0 c1852s0 = c1850r0.f25201h;
                    Z1.D.b bVar2 = c1852s0.f25218a;
                    long j10 = c1852s0.f25219b;
                    this.f25110Y = f0(bVar2, j10, c1852s0.f25220c, j10, true, 0);
                }
                if (e.f25216F && (this.f25131r0 == null || (i10 = e.f2936q) == 5004 || i10 == 5003)) {
                    AbstractC0899v.j("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.f25131r0 == null) {
                        this.f25131r0 = e;
                    }
                    G1.r rVar = this.f25142x;
                    rVar.c(rVar.e(25, e));
                } else {
                    AbstractC0899v.e("ExoPlayerImplInternal", "Playback error", e);
                    V1(true, false);
                    this.f25110Y = this.f25110Y.f(e);
                }
            }
        } catch (IOException e15) {
            Y(e15, 2000);
        } catch (RuntimeException e16) {
            C1851s c1851sK = C1851s.k(e16, ((e16 instanceof IllegalStateException) || (e16 instanceof IllegalArgumentException)) ? 1004 : 1000);
            AbstractC0899v.e("ExoPlayerImplInternal", "Playback error", c1851sK);
            V1(true, false);
            this.f25110Y = this.f25110Y.f(c1851sK);
        }
        q0();
        return true;
    }

    @Override // androidx.media3.exoplayer.L0.a
    public void i(L0 l10) {
        if (!this.f25112a0 && this.f25146z.getThread().isAlive()) {
            this.f25142x.e(14, l10).a();
        } else {
            AbstractC0899v.i("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            l10.j(false);
        }
    }

    public void l1(C0720b c0720b, boolean z10) {
        this.f25142x.d(31, z10 ? 1 : 0, 0, c0720b).a();
    }

    @Override // Z1.C.a
    public void n(Z1.C c10) {
        this.f25142x.e(8, c10).a();
    }

    @Override // androidx.media3.exoplayer.C1836k.a
    public void p(D1.M m10) {
        this.f25142x.e(16, m10).a();
    }

    public void q1(List list, int i10, long j10, Z1.e0 e0Var) {
        this.f25142x.e(17, new b(list, e0Var, i10, j10, null)).a();
    }

    public void t1(boolean z10, int i10, int i11) {
        this.f25142x.h(1, z10 ? 1 : 0, i10 | (i11 << 4)).a();
    }

    public void v(int i10, List list, Z1.e0 e0Var) {
        this.f25142x.d(18, i10, 0, new b(list, e0Var, -1, -9223372036854775807L, null)).a();
    }

    public void v1(D1.M m10) {
        this.f25142x.e(4, m10).a();
    }

    public void y1(int i10) {
        this.f25142x.h(11, i10, 0).a();
    }
}
