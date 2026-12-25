package androidx.media3.exoplayer.hls;

import D1.C0734p;
import D1.C0739v;
import G1.AbstractC0879a;
import G1.H;
import G1.M;
import G1.O;
import I1.n;
import M1.K1;
import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import p003a2.m;
import p023b8.AbstractC1937u;
import p102h2.C2466j;
import p102h2.InterfaceC2473q;

/* JADX INFO: loaded from: classes.dex */
final class e extends m {

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private static final AtomicInteger f24867O = new AtomicInteger();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final boolean f24868A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final boolean f24869B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final K1 f24870C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final long f24871D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private R1.f f24872E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private l f24873F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f24874G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f24875H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private volatile boolean f24876I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f24877J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private AbstractC1937u f24878K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f24879L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private long f24880M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f24881N;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f24882k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f24883l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Uri f24884m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f24885n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f24886o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final I1.f f24887p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final n f24888q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final R1.f f24889r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f24890s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean f24891t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final M f24892u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final R1.e f24893v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final List f24894w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final C0734p f24895x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final p298v2.h f24896y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final H f24897z;

    private e(R1.e eVar, I1.f fVar, n nVar, C0739v c0739v, boolean z10, I1.f fVar2, n nVar2, boolean z11, Uri uri, List list, int i10, Object obj, long j10, long j11, long j12, int i11, boolean z12, int i12, boolean z13, boolean z14, M m10, long j13, C0734p c0734p, R1.f fVar3, p298v2.h hVar, H h10, boolean z15, boolean z16, K1 k10) {
        super(fVar, nVar, c0739v, i10, obj, j10, j11, j12);
        this.f24868A = z10;
        this.f24886o = i11;
        this.f24880M = z12 ? j11 - j10 : -9223372036854775807L;
        this.f24883l = i12;
        this.f24888q = nVar2;
        this.f24887p = fVar2;
        this.f24875H = nVar2 != null;
        this.f24869B = z11;
        this.f24884m = uri;
        this.f24890s = z14;
        this.f24892u = m10;
        this.f24871D = j13;
        this.f24891t = z13;
        this.f24893v = eVar;
        this.f24894w = list;
        this.f24895x = c0734p;
        this.f24889r = fVar3;
        this.f24896y = hVar;
        this.f24897z = h10;
        this.f24881N = z15;
        this.f24885n = z16;
        this.f24870C = k10;
        this.f24878K = AbstractC1937u.F();
        this.f24882k = f24867O.getAndIncrement();
    }

    private static I1.f i(I1.f fVar, byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return fVar;
        }
        AbstractC0879a.e(bArr2);
        return new a(fVar, bArr, bArr2);
    }

    public static e k(R1.e eVar, I1.f fVar, C0739v c0739v, long j10, S1.f fVar2, c.e eVar2, Uri uri, List list, int i10, Object obj, boolean z10, R1.j jVar, long j11, e eVar3, byte[] bArr, byte[] bArr2, boolean z11, boolean z12, K1 k10, d2.f.a aVar) {
        boolean z13;
        I1.f fVarI;
        n nVarA;
        boolean z14;
        Uri uri2;
        p298v2.h hVar;
        H h10;
        R1.f fVar3;
        S1.f.g gVar = eVar2.f24861a;
        n nVarA2 = new n.b().i(O.g(fVar2.f15797a, gVar.f15761q)).h(gVar.f15769y).g(gVar.f15770z).b(eVar2.f24864d ? 8 : 0).a();
        boolean z15 = bArr != null;
        I1.f fVarI2 = i(fVar, bArr, z15 ? m((String) AbstractC0879a.e(gVar.f15768x)) : null);
        S1.f.C0220f c0220f = gVar.f15762r;
        if (c0220f != null) {
            boolean z16 = bArr2 != null;
            byte[] bArrM = z16 ? m((String) AbstractC0879a.e(c0220f.f15768x)) : null;
            z13 = true;
            nVarA = new n.b().i(O.g(fVar2.f15797a, c0220f.f15761q)).h(c0220f.f15769y).g(c0220f.f15770z).a();
            fVarI = i(fVar, bArr2, bArrM);
            z14 = z16;
        } else {
            z13 = true;
            fVarI = null;
            nVarA = null;
            z14 = false;
        }
        long j12 = j10 + gVar.f15765u;
        long j13 = j12 + gVar.f15763s;
        int i11 = fVar2.f15701j + gVar.f15764t;
        if (eVar3 != null) {
            n nVar = eVar3.f24888q;
            boolean z17 = (nVarA == nVar || (nVarA != null && nVar != null && nVarA.f7408a.equals(nVar.f7408a) && nVarA.f7414g == eVar3.f24888q.f7414g)) ? z13 : false;
            uri2 = uri;
            boolean z18 = (uri2.equals(eVar3.f24884m) && eVar3.f24877J) ? z13 : false;
            hVar = eVar3.f24896y;
            h10 = eVar3.f24897z;
            fVar3 = (z17 && z18 && !eVar3.f24879L && eVar3.f24883l == i11) ? eVar3.f24872E : null;
        } else {
            uri2 = uri;
            hVar = new p298v2.h();
            h10 = new H(10);
            fVar3 = null;
        }
        return new e(eVar, fVarI2, nVarA2, c0739v, z15, fVarI, nVarA, z14, uri2, list, i10, obj, j12, j13, eVar2.f24862b, eVar2.f24863c, !eVar2.f24864d, i11, gVar.f15760A, z10, jVar.a(i11), j11, gVar.f15766v, fVar3, hVar, h10, z11, z12, k10);
    }

    private void l(I1.f fVar, n nVar, boolean z10, boolean z11) {
        n nVarE;
        long position;
        long j10;
        boolean z12 = false;
        if (z10) {
            z12 = this.f24874G != 0;
            nVarE = nVar;
        } else {
            nVarE = nVar.e(this.f24874G);
        }
        try {
            C2466j c2466jV = v(fVar, nVarE, z11);
            if (z12) {
                c2466jV.m(this.f24874G);
            }
            while (!this.f24876I && this.f24872E.b(c2466jV)) {
                try {
                    try {
                    } catch (EOFException e10) {
                        if ((this.f19833d.f3348f & 16384) == 0) {
                            throw e10;
                        }
                        this.f24872E.e();
                        position = c2466jV.getPosition();
                        j10 = nVar.f7414g;
                    }
                } catch (Throwable th) {
                    this.f24874G = (int) (c2466jV.getPosition() - nVar.f7414g);
                    throw th;
                }
            }
            position = c2466jV.getPosition();
            j10 = nVar.f7414g;
            this.f24874G = (int) (position - j10);
            I1.m.a(fVar);
        } catch (Throwable th2) {
            I1.m.a(fVar);
            throw th2;
        }
    }

    private static byte[] m(String str) {
        if (p009a8.b.e(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    private void s() {
        l(this.f19838i, this.f19831b, this.f24868A, true);
    }

    private void t() {
        if (this.f24875H) {
            AbstractC0879a.e(this.f24887p);
            AbstractC0879a.e(this.f24888q);
            l(this.f24887p, this.f24888q, this.f24869B, false);
            this.f24874G = 0;
            this.f24875H = false;
        }
    }

    private long u(InterfaceC2473q interfaceC2473q) throws Throwable {
        interfaceC2473q.d();
        try {
            this.f24897z.X(10);
            interfaceC2473q.o(this.f24897z.f(), 0, 10);
            if (this.f24897z.P() != 4801587) {
                return -9223372036854775807L;
            }
            this.f24897z.c0(3);
            int iL = this.f24897z.L();
            int i10 = iL + 10;
            if (i10 > this.f24897z.b()) {
                byte[] bArrF = this.f24897z.f();
                this.f24897z.X(i10);
                System.arraycopy(bArrF, 0, this.f24897z.f(), 0, 10);
            }
            interfaceC2473q.o(this.f24897z.f(), 10, iL);
            D1.H hE = this.f24896y.e(this.f24897z.f(), iL);
            if (hE == null) {
                return -9223372036854775807L;
            }
            int iE = hE.e();
            for (int i11 = 0; i11 < iE; i11++) {
                D1.H.a aVarD = hE.d(i11);
                if (aVarD instanceof p298v2.m) {
                    p298v2.m mVar = (p298v2.m) aVarD;
                    if ("com.apple.streaming.transportStreamTimestamp".equals(mVar.f44594b)) {
                        System.arraycopy(mVar.f44595c, 0, this.f24897z.f(), 0, 8);
                        this.f24897z.b0(0);
                        this.f24897z.a0(8);
                        return this.f24897z.F() & 8589934591L;
                    }
                }
            }
            return -9223372036854775807L;
        } catch (EOFException unused) {
        }
    }

    private C2466j v(I1.f fVar, n nVar, boolean z10) throws Throwable {
        R1.f fVarE;
        long jG = fVar.g(nVar);
        if (z10) {
            try {
                this.f24892u.j(this.f24890s, this.f19836g, this.f24871D);
            } catch (InterruptedException unused) {
                throw new InterruptedIOException();
            } catch (TimeoutException e10) {
                throw new IOException(e10);
            }
        }
        C2466j c2466j = new C2466j(fVar, nVar.f7414g, jG);
        if (this.f24872E == null) {
            long jU = u(c2466j);
            c2466j.d();
            R1.f fVar2 = this.f24889r;
            if (fVar2 != null) {
                fVarE = fVar2.h();
            } else {
                fVarE = this.f24893v.e(nVar.f7408a, this.f19833d, this.f24894w, this.f24892u, fVar.h(), c2466j, this.f24870C);
                c2466j = c2466j;
            }
            this.f24872E = fVarE;
            if (fVarE.g()) {
                this.f24873F.r0(jU != -9223372036854775807L ? this.f24892u.b(jU) : this.f19836g);
            } else {
                this.f24873F.r0(0L);
            }
            this.f24873F.d0();
            this.f24872E.d(this.f24873F);
        }
        this.f24873F.o0(this.f24895x);
        return c2466j;
    }

    public static boolean y(e eVar, long j10, Uri uri, boolean z10, c.e eVar2, long j11) {
        if (eVar == null) {
            return false;
        }
        if (uri.equals(eVar.f24884m) && eVar.f24877J) {
            return false;
        }
        return !z10 || j11 + eVar2.f24861a.f15765u < j10;
    }

    @Override // d2.m.e
    public void b() {
        R1.f fVar;
        AbstractC0879a.e(this.f24873F);
        if (this.f24872E == null && (fVar = this.f24889r) != null && fVar.f()) {
            this.f24872E = this.f24889r;
            this.f24875H = false;
        }
        t();
        if (this.f24876I) {
            return;
        }
        if (!this.f24891t) {
            s();
        }
        this.f24877J = !this.f24876I;
    }

    @Override // d2.m.e
    public void c() {
        this.f24876I = true;
    }

    @Override // p003a2.m
    public boolean h() {
        return this.f24877J;
    }

    public void j() {
        this.f24881N = false;
    }

    public int n(int i10) {
        AbstractC0879a.g(!this.f24881N);
        if (i10 >= this.f24878K.size()) {
            return 0;
        }
        return ((Integer) this.f24878K.get(i10)).intValue();
    }

    public long o() {
        long j10 = this.f24880M;
        if (j10 != -9223372036854775807L) {
            return this.f19836g + j10;
        }
        return -9223372036854775807L;
    }

    public void p(l lVar, AbstractC1937u abstractC1937u) {
        this.f24873F = lVar;
        this.f24878K = abstractC1937u;
    }

    public void q() {
        this.f24879L = true;
    }

    public boolean r() {
        return this.f24880M != -9223372036854775807L;
    }

    public void w(long j10) {
        this.f24880M = j10;
    }

    public boolean x() {
        return this.f24881N;
    }
}
