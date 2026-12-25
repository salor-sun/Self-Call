package androidx.media3.exoplayer.hls;

import D1.C0739v;
import D1.X;
import G1.AbstractC0879a;
import G1.O;
import G1.Y;
import I1.B;
import I1.n;
import L1.M;
import M1.K1;
import S1.m;
import Z1.C1592b;
import android.net.Uri;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.exoplayer.C1849q0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p023b8.AbstractC1937u;
import p023b8.AbstractC1940x;
import p031c2.A;
import p031c2.AbstractC1960c;

/* JADX INFO: loaded from: classes.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final R1.e f24832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final I1.f f24833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final I1.f f24834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final R1.j f24835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Uri[] f24836e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C0739v[] f24837f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final m f24838g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final X f24839h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f24840i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final K1 f24842k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f24843l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f24844m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private IOException f24846o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Uri f24847p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Uri f24848q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f24849r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private A f24850s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f24852u = -9223372036854775807L;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final androidx.media3.exoplayer.hls.b f24841j = new androidx.media3.exoplayer.hls.b(4);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private byte[] f24845n = Y.f6145f;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f24851t = -9223372036854775807L;

    private static final class a extends p003a2.k {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private byte[] f24853l;

        public a(I1.f fVar, n nVar, C0739v c0739v, int i10, Object obj, byte[] bArr) {
            super(fVar, nVar, 3, c0739v, i10, obj, bArr);
        }

        @Override // p003a2.k
        protected void g(byte[] bArr, int i10) {
            this.f24853l = Arrays.copyOf(bArr, i10);
        }

        public byte[] j() {
            return this.f24853l;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p003a2.e f24854a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f24855b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Uri f24856c;

        public b() {
            a();
        }

        public void a() {
            this.f24854a = null;
            this.f24855b = false;
            this.f24856c = null;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.hls.c$c, reason: collision with other inner class name */
    static final class C0338c extends p003a2.b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List f24857e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f24858f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final String f24859g;

        public C0338c(String str, long j10, List list) {
            super(0L, list.size() - 1);
            this.f24859g = str;
            this.f24858f = j10;
            this.f24857e = list;
        }

        @Override // p003a2.n
        public long a() {
            c();
            return this.f24858f + ((S1.f.g) this.f24857e.get((int) d())).f15765u;
        }

        @Override // p003a2.n
        public long b() {
            c();
            S1.f.g gVar = (S1.f.g) this.f24857e.get((int) d());
            return this.f24858f + gVar.f15765u + gVar.f15763s;
        }
    }

    private static final class d extends AbstractC1960c {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f24860i;

        public d(X x10, int[] iArr) {
            super(x10, iArr);
            this.f24860i = d(x10.c(iArr[0]));
        }

        @Override // p031c2.A
        public int c() {
            return this.f24860i;
        }

        @Override // p031c2.A
        public Object i() {
            return null;
        }

        @Override // p031c2.A
        public int q() {
            return 0;
        }

        @Override // p031c2.A
        public void r(long j10, long j11, long j12, List list, p003a2.n[] nVarArr) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (a(this.f24860i, jElapsedRealtime)) {
                for (int i10 = this.f27668b - 1; i10 >= 0; i10--) {
                    if (!a(i10, jElapsedRealtime)) {
                        this.f24860i = i10;
                        return;
                    }
                }
                throw new IllegalStateException();
            }
        }
    }

    static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final S1.f.g f24861a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f24862b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f24863c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f24864d;

        public e(S1.f.g gVar, long j10, int i10) {
            this.f24861a = gVar;
            this.f24862b = j10;
            this.f24863c = i10;
            this.f24864d = (gVar instanceof S1.f.d) && ((S1.f.d) gVar).f15754C;
        }
    }

    public c(R1.e eVar, m mVar, Uri[] uriArr, C0739v[] c0739vArr, R1.d dVar, B b10, R1.j jVar, long j10, List list, K1 k10, p046d2.e eVar2) {
        this.f24832a = eVar;
        this.f24838g = mVar;
        this.f24836e = uriArr;
        this.f24837f = c0739vArr;
        this.f24835d = jVar;
        this.f24843l = j10;
        this.f24840i = list;
        this.f24842k = k10;
        I1.f fVarA = dVar.a(1);
        this.f24833b = fVarA;
        if (b10 != null) {
            fVarA.i(b10);
        }
        this.f24834c = dVar.a(3);
        this.f24839h = new X(c0739vArr);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < uriArr.length; i10++) {
            if ((c0739vArr[i10].f3348f & 16384) == 0) {
                arrayList.add(Integer.valueOf(i10));
            }
        }
        this.f24850s = new d(this.f24839h, p066e8.f.o(arrayList));
    }

    private static boolean A(boolean z10, S1.f fVar, long j10, int i10, androidx.media3.exoplayer.hls.e eVar, long j11, long j12) {
        if (!z10 || eVar == null) {
            return false;
        }
        if (j10 < fVar.f15702k) {
            return true;
        }
        e eVarH = h(fVar, j10, i10);
        return eVarH != null && j11 + eVarH.f24861a.f15765u < j12;
    }

    private void B(S1.f fVar) {
        this.f24851t = fVar.f15706o ? -9223372036854775807L : fVar.e() - this.f24838g.d();
    }

    private void b() {
        this.f24838g.a(this.f24836e[this.f24850s.o()]);
    }

    private static Uri e(S1.f fVar, S1.f.g gVar) {
        String str;
        if (gVar == null || (str = gVar.f15767w) == null) {
            return null;
        }
        return O.g(fVar.f15797a, str);
    }

    private Pair g(androidx.media3.exoplayer.hls.e eVar, boolean z10, S1.f fVar, long j10, long j11) {
        int i10 = -1;
        if (eVar != null && !z10) {
            if (!eVar.h()) {
                return new Pair(Long.valueOf(eVar.f19884j), Integer.valueOf(eVar.f24886o));
            }
            Long lValueOf = Long.valueOf(eVar.f24886o == -1 ? eVar.g() : eVar.f19884j);
            int i11 = eVar.f24886o;
            return new Pair(lValueOf, Integer.valueOf(i11 != -1 ? i11 + 1 : -1));
        }
        long j12 = fVar.f15712u + j10;
        if (eVar != null && !this.f24849r) {
            j11 = eVar.f19836g;
        }
        if (!fVar.f15706o && j11 >= j12) {
            return new Pair(Long.valueOf(fVar.f15702k + ((long) fVar.f15709r.size())), -1);
        }
        long j13 = j11 - j10;
        int i12 = Y.i(fVar.f15709r, Long.valueOf(j13), true, !this.f24838g.j() || eVar == null);
        long j14 = ((long) i12) + fVar.f15702k;
        if (i12 >= 0) {
            S1.f.C0220f c0220f = (S1.f.C0220f) fVar.f15709r.get(i12);
            List list = j13 < c0220f.f15765u + c0220f.f15763s ? c0220f.f15759C : fVar.f15710s;
            for (int i13 = 0; i13 < list.size(); i13++) {
                S1.f.d dVar = (S1.f.d) list.get(i13);
                if (j13 < dVar.f15765u + dVar.f15763s) {
                    if (!dVar.f15753B) {
                        break;
                    }
                    j14 += list == fVar.f15710s ? 1L : 0L;
                    i10 = i13;
                    break;
                }
            }
        }
        return new Pair(Long.valueOf(j14), Integer.valueOf(i10));
    }

    private static e h(S1.f fVar, long j10, int i10) {
        int i11 = (int) (j10 - fVar.f15702k);
        if (i11 == fVar.f15709r.size()) {
            if (i10 == -1) {
                i10 = 0;
            }
            if (i10 < fVar.f15710s.size()) {
                return new e((S1.f.g) fVar.f15710s.get(i10), j10, i10);
            }
            return null;
        }
        S1.f.C0220f c0220f = (S1.f.C0220f) fVar.f15709r.get(i11);
        if (i10 == -1) {
            return new e(c0220f, j10, -1);
        }
        if (i10 < c0220f.f15759C.size()) {
            return new e((S1.f.g) c0220f.f15759C.get(i10), j10, i10);
        }
        int i12 = i11 + 1;
        if (i12 < fVar.f15709r.size()) {
            return new e((S1.f.g) fVar.f15709r.get(i12), j10 + 1, -1);
        }
        if (fVar.f15710s.isEmpty()) {
            return null;
        }
        return new e((S1.f.g) fVar.f15710s.get(0), j10 + 1, 0);
    }

    static List k(S1.f fVar, long j10, int i10) {
        int i11 = (int) (j10 - fVar.f15702k);
        if (i11 < 0 || fVar.f15709r.size() < i11) {
            return AbstractC1937u.F();
        }
        ArrayList arrayList = new ArrayList();
        if (i11 < fVar.f15709r.size()) {
            if (i10 != -1) {
                S1.f.C0220f c0220f = (S1.f.C0220f) fVar.f15709r.get(i11);
                if (i10 == 0) {
                    arrayList.add(c0220f);
                } else if (i10 < c0220f.f15759C.size()) {
                    List list = c0220f.f15759C;
                    arrayList.addAll(list.subList(i10, list.size()));
                }
                i11++;
            }
            List list2 = fVar.f15709r;
            arrayList.addAll(list2.subList(i11, list2.size()));
            i10 = 0;
        }
        if (fVar.f15705n != -9223372036854775807L) {
            int i12 = i10 != -1 ? i10 : 0;
            if (i12 < fVar.f15710s.size()) {
                List list3 = fVar.f15710s;
                arrayList.addAll(list3.subList(i12, list3.size()));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    private static boolean o(e eVar, S1.f fVar) {
        S1.f.g gVar = eVar.f24861a;
        if (!(gVar instanceof S1.f.d)) {
            return fVar.f15799c;
        }
        if (((S1.f.d) gVar).f15753B) {
            return true;
        }
        return eVar.f24863c == 0 && fVar.f15799c;
    }

    private p003a2.e p(Uri uri, int i10, boolean z10, d2.f.a aVar) {
        if (uri == null) {
            return null;
        }
        byte[] bArrC = this.f24841j.c(uri);
        if (bArrC != null) {
            this.f24841j.b(uri, bArrC);
            return null;
        }
        return new a(this.f24834c, new n.b().i(uri).b(1).a(), this.f24837f[i10], this.f24850s.q(), this.f24850s.i(), this.f24845n);
    }

    private long w(long j10) {
        long j11 = this.f24851t;
        if (j11 != -9223372036854775807L) {
            return j11 - j10;
        }
        return -9223372036854775807L;
    }

    public p003a2.n[] a(androidx.media3.exoplayer.hls.e eVar, long j10) {
        int iD = eVar == null ? -1 : this.f24839h.d(eVar.f19833d);
        int length = this.f24850s.length();
        p003a2.n[] nVarArr = new p003a2.n[length];
        for (int i10 = 0; i10 < length; i10++) {
            int iF = this.f24850s.f(i10);
            Uri uri = this.f24836e[iF];
            if (this.f24838g.h(uri)) {
                S1.f fVarM = this.f24838g.m(uri, false);
                AbstractC0879a.e(fVarM);
                long jD = fVarM.f15699h - this.f24838g.d();
                Pair pairG = g(eVar, iF != iD, fVarM, jD, j10);
                nVarArr[i10] = new C0338c(fVarM.f15797a, jD, k(fVarM, ((Long) pairG.first).longValue(), ((Integer) pairG.second).intValue()));
            } else {
                nVarArr[i10] = p003a2.n.f19885a;
            }
        }
        return nVarArr;
    }

    public long c(long j10, M m10) {
        int iC = this.f24850s.c();
        Uri[] uriArr = this.f24836e;
        S1.f fVarM = (iC >= uriArr.length || iC == -1) ? null : this.f24838g.m(uriArr[this.f24850s.o()], true);
        if (fVarM == null || fVarM.f15709r.isEmpty()) {
            return j10;
        }
        long jD = fVarM.f15699h - this.f24838g.d();
        long j11 = j10 - jD;
        int i10 = Y.i(fVarM.f15709r, Long.valueOf(j11), true, true);
        long j12 = ((S1.f.C0220f) fVarM.f15709r.get(i10)).f15765u;
        return m10.a(j11, j12, (!fVarM.f15799c || i10 == fVarM.f15709r.size() - 1) ? j12 : ((S1.f.C0220f) fVarM.f15709r.get(i10 + 1)).f15765u) + jD;
    }

    public int d(androidx.media3.exoplayer.hls.e eVar) {
        if (eVar.f24886o == -1) {
            return 1;
        }
        S1.f fVar = (S1.f) AbstractC0879a.e(this.f24838g.m(this.f24836e[this.f24839h.d(eVar.f19833d)], false));
        int i10 = (int) (eVar.f19884j - fVar.f15702k);
        if (i10 < 0) {
            return 1;
        }
        List list = i10 < fVar.f15709r.size() ? ((S1.f.C0220f) fVar.f15709r.get(i10)).f15759C : fVar.f15710s;
        if (eVar.f24886o >= list.size()) {
            return 2;
        }
        S1.f.d dVar = (S1.f.d) list.get(eVar.f24886o);
        if (dVar.f15754C) {
            return 0;
        }
        return Objects.equals(Uri.parse(O.f(fVar.f15797a, dVar.f15761q)), eVar.f19831b.f7408a) ? 1 : 2;
    }

    public void f(C1849q0 c1849q0, long j10, long j11, List list, boolean z10, b bVar) {
        int i10;
        Uri uri;
        long j12;
        boolean z11;
        e eVar;
        androidx.media3.exoplayer.hls.e eVar2 = list.isEmpty() ? null : (androidx.media3.exoplayer.hls.e) AbstractC1940x.d(list);
        int iD = eVar2 == null ? -1 : this.f24839h.d(eVar2.f19833d);
        long j13 = c1849q0.f25186a;
        long jMax = j10 - j13;
        long jW = w(j13);
        if (eVar2 != null && !this.f24849r) {
            long jD = eVar2.d();
            jMax = Math.max(0L, jMax - jD);
            if (jW != -9223372036854775807L) {
                jW = Math.max(0L, jW - jD);
            }
        }
        this.f24850s.r(j13, jMax, jW, list, a(eVar2, j10));
        int iO = this.f24850s.o();
        boolean z12 = iD != iO;
        Uri uri2 = this.f24836e[iO];
        if (!this.f24838g.h(uri2)) {
            bVar.f24856c = uri2;
            this.f24848q = uri2;
            return;
        }
        S1.f fVarM = this.f24838g.m(uri2, true);
        AbstractC0879a.e(fVarM);
        this.f24849r = fVarM.f15799c;
        B(fVarM);
        long jD2 = fVarM.f15699h - this.f24838g.d();
        Pair pairG = g(eVar2, z12, fVarM, jD2, j10);
        long jLongValue = ((Long) pairG.first).longValue();
        int iIntValue = ((Integer) pairG.second).intValue();
        boolean z13 = z12;
        int i11 = iD;
        S1.f fVar = fVarM;
        androidx.media3.exoplayer.hls.e eVar3 = eVar2;
        long j14 = jLongValue;
        if (A(z13, fVar, j14, iIntValue, eVar3, jD2, j11)) {
            Uri uri3 = this.f24836e[i11];
            S1.f fVarM2 = this.f24838g.m(uri3, true);
            AbstractC0879a.e(fVarM2);
            long jD3 = fVarM2.f15699h - this.f24838g.d();
            i10 = i11;
            Pair pairG2 = g(eVar3, false, fVarM2, jD3, j10);
            long jLongValue2 = ((Long) pairG2.first).longValue();
            iIntValue = ((Integer) pairG2.second).intValue();
            fVar = fVarM2;
            uri = uri3;
            j14 = jLongValue2;
            j12 = jD3;
            iO = i10;
        } else {
            i10 = i11;
            uri = uri2;
            j12 = jD2;
        }
        if (iO != i10 && i10 != -1) {
            this.f24838g.a(this.f24836e[i10]);
        }
        if (j14 < fVar.f15702k) {
            this.f24846o = new C1592b();
            return;
        }
        e eVarH = h(fVar, j14, iIntValue);
        if (eVarH != null) {
            z11 = true;
            eVar = eVarH;
        } else if (!fVar.f15706o) {
            bVar.f24856c = uri;
            this.f24848q = uri;
            return;
        } else if (z10 || fVar.f15709r.isEmpty()) {
            bVar.f24855b = true;
            return;
        } else {
            eVar = new e((S1.f.g) AbstractC1940x.d(fVar.f15709r), (fVar.f15702k + ((long) fVar.f15709r.size())) - 1, -1);
            z11 = true;
        }
        this.f24848q = null;
        this.f24852u = SystemClock.elapsedRealtime();
        Uri uriE = e(fVar, eVar.f24861a.f15762r);
        p003a2.e eVarP = p(uriE, iO, z11, null);
        bVar.f24854a = eVarP;
        if (eVarP == null) {
            Uri uriE2 = e(fVar, eVar.f24861a);
            p003a2.e eVarP2 = p(uriE2, iO, false, null);
            bVar.f24854a = eVarP2;
            if (eVarP2 == null) {
                boolean zO = o(eVar, fVar);
                boolean zY = androidx.media3.exoplayer.hls.e.y(eVar3, j10, uri, zO, eVar, j12);
                Uri uri4 = uri;
                if (zY && eVar.f24864d) {
                    return;
                }
                bVar.f24854a = androidx.media3.exoplayer.hls.e.k(this.f24832a, this.f24833b, this.f24837f[iO], j12, fVar, eVar, uri4, this.f24840i, this.f24850s.q(), this.f24850s.i(), this.f24844m, this.f24835d, this.f24843l, eVar3, this.f24841j.a(uriE2), this.f24841j.a(uriE), zY, zO, this.f24842k, null);
            }
        }
    }

    public int i(long j10, List list) {
        return (this.f24846o != null || this.f24850s.length() < 2) ? list.size() : this.f24850s.n(j10, list);
    }

    public long j(androidx.media3.exoplayer.hls.e eVar) {
        AbstractC0879a.g(eVar.f24886o != -1);
        S1.f fVar = (S1.f) AbstractC0879a.e(this.f24838g.m(this.f24836e[this.f24839h.d(eVar.f19833d)], false));
        int i10 = (int) (eVar.f19884j - fVar.f15702k);
        if (i10 < 0) {
            return 0L;
        }
        return ((S1.f.d) (i10 < fVar.f15709r.size() ? ((S1.f.C0220f) fVar.f15709r.get(i10)).f15759C : fVar.f15710s).get(eVar.f24886o)).f15763s;
    }

    public X l() {
        return this.f24839h;
    }

    public A m() {
        return this.f24850s;
    }

    public boolean n() {
        return this.f24849r;
    }

    public boolean q(p003a2.e eVar, long j10) {
        A a10 = this.f24850s;
        return a10.g(a10.k(this.f24839h.d(eVar.f19833d)), j10);
    }

    public void r() throws IOException {
        IOException iOException = this.f24846o;
        if (iOException != null) {
            throw iOException;
        }
        Uri uri = this.f24847p;
        if (uri == null || !uri.equals(this.f24848q)) {
            return;
        }
        this.f24838g.b(this.f24847p);
    }

    public boolean s(Uri uri) {
        return Y.u(this.f24836e, uri);
    }

    public void t(p003a2.e eVar) {
        if (eVar instanceof a) {
            a aVar = (a) eVar;
            this.f24845n = aVar.h();
            this.f24841j.b(aVar.f19831b.f7408a, (byte[]) AbstractC0879a.e(aVar.j()));
        }
    }

    public boolean u(Uri uri, long j10) {
        int iK;
        int i10 = 0;
        while (true) {
            Uri[] uriArr = this.f24836e;
            if (i10 >= uriArr.length) {
                i10 = -1;
                break;
            }
            if (uriArr[i10].equals(uri)) {
                break;
            }
            i10++;
        }
        if (i10 == -1 || (iK = this.f24850s.k(i10)) == -1) {
            return true;
        }
        this.f24847p = uri;
        return j10 != -9223372036854775807L && this.f24850s.g(iK, j10) && this.f24838g.k(uri, j10);
    }

    public void v() {
        b();
        this.f24846o = null;
    }

    public void x(boolean z10) {
        this.f24844m = z10;
    }

    public void y(A a10) {
        b();
        this.f24850s = a10;
    }

    public boolean z(long j10, p003a2.e eVar, List list) {
        if (this.f24846o != null) {
            return false;
        }
        return this.f24850s.b(j10, eVar, list);
    }
}
