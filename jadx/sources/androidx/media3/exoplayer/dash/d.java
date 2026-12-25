package androidx.media3.exoplayer.dash;

import D1.C0739v;
import D1.I;
import E2.r;
import G1.AbstractC0879a;
import G1.O;
import G1.Y;
import I1.B;
import I1.w;
import L1.M;
import M1.K1;
import O1.h;
import P1.i;
import P1.j;
import Z1.C1592b;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.exoplayer.C1849q0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p003a2.g;
import p003a2.l;
import p003a2.m;
import p003a2.o;
import p023b8.AbstractC1938v;
import p031c2.A;
import p046d2.k;
import p046d2.n;
import p102h2.C2463g;

/* JADX INFO: loaded from: classes.dex */
public class d implements androidx.media3.exoplayer.dash.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f24695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final O1.b f24696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int[] f24697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f24698d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final I1.f f24699e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f24700f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f24701g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final f.c f24702h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final b[] f24703i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private A f24704j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private P1.c f24705k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f24706l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private IOException f24707m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f24708n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f24709o = -9223372036854775807L;

    public static final class a implements androidx.media3.exoplayer.dash.a.InterfaceC0337a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final I1.f.a f24710a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f24711b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final a2.f.a f24712c;

        public a(I1.f.a aVar) {
            this(aVar, 1);
        }

        @Override // androidx.media3.exoplayer.dash.a.InterfaceC0337a
        public C0739v d(C0739v c0739v) {
            return this.f24712c.d(c0739v);
        }

        @Override // androidx.media3.exoplayer.dash.a.InterfaceC0337a
        public androidx.media3.exoplayer.dash.a e(n nVar, P1.c cVar, O1.b bVar, int i10, int[] iArr, A a10, int i11, long j10, boolean z10, List list, f.c cVar2, B b10, K1 k10, p046d2.e eVar) {
            I1.f fVarA = this.f24710a.a();
            if (b10 != null) {
                fVarA.i(b10);
            }
            return new d(this.f24712c, nVar, cVar, bVar, i10, iArr, a10, i11, fVarA, j10, this.f24711b, z10, list, cVar2, k10, eVar);
        }

        @Override // androidx.media3.exoplayer.dash.a.InterfaceC0337a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public a b(boolean z10) {
            this.f24712c.b(z10);
            return this;
        }

        @Override // androidx.media3.exoplayer.dash.a.InterfaceC0337a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public a c(int i10) {
            this.f24712c.c(i10);
            return this;
        }

        @Override // androidx.media3.exoplayer.dash.a.InterfaceC0337a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public a a(r.a aVar) {
            this.f24712c.a(aVar);
            return this;
        }

        public a(I1.f.a aVar, int i10) {
            this(new a2.d.b(), aVar, i10);
        }

        public a(a2.f.a aVar, I1.f.a aVar2, int i10) {
            this.f24712c = aVar;
            this.f24710a = aVar2;
            this.f24711b = i10;
        }
    }

    protected static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final p003a2.f f24713a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final j f24714b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final P1.b f24715c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final O1.f f24716d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final long f24717e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f24718f;

        b(long j10, j jVar, P1.b bVar, p003a2.f fVar, long j11, O1.f fVar2) {
            this.f24717e = j10;
            this.f24714b = jVar;
            this.f24715c = bVar;
            this.f24718f = j11;
            this.f24713a = fVar;
            this.f24716d = fVar2;
        }

        b b(long j10, j jVar) throws C1592b {
            long jF;
            long jF2;
            O1.f fVarL = this.f24714b.l();
            O1.f fVarL2 = jVar.l();
            if (fVarL == null) {
                return new b(j10, jVar, this.f24715c, this.f24713a, this.f24718f, fVarL);
            }
            if (!fVarL.h()) {
                return new b(j10, jVar, this.f24715c, this.f24713a, this.f24718f, fVarL2);
            }
            long jG = fVarL.g(j10);
            if (jG == 0) {
                return new b(j10, jVar, this.f24715c, this.f24713a, this.f24718f, fVarL2);
            }
            AbstractC0879a.i(fVarL2);
            long jI = fVarL.i();
            long jC = fVarL.c(jI);
            long j11 = jG + jI;
            long j12 = j11 - 1;
            long jC2 = fVarL.c(j12) + fVarL.a(j12, j10);
            long jI2 = fVarL2.i();
            long jC3 = fVarL2.c(jI2);
            long j13 = this.f24718f;
            if (jC2 != jC3) {
                if (jC2 < jC3) {
                    throw new C1592b();
                }
                if (jC3 < jC) {
                    jF2 = j13 - (fVarL2.f(jC, j10) - jI);
                } else {
                    jF = fVarL.f(jC3, j10) - jI2;
                }
                return new b(j10, jVar, this.f24715c, this.f24713a, jF2, fVarL2);
            }
            jF = j11 - jI2;
            jF2 = j13 + jF;
            return new b(j10, jVar, this.f24715c, this.f24713a, jF2, fVarL2);
        }

        b c(O1.f fVar) {
            return new b(this.f24717e, this.f24714b, this.f24715c, this.f24713a, this.f24718f, fVar);
        }

        b d(P1.b bVar) {
            return new b(this.f24717e, this.f24714b, bVar, this.f24713a, this.f24718f, this.f24716d);
        }

        public long e(long j10) {
            return ((O1.f) AbstractC0879a.i(this.f24716d)).b(this.f24717e, j10) + this.f24718f;
        }

        public long f() {
            return ((O1.f) AbstractC0879a.i(this.f24716d)).i() + this.f24718f;
        }

        public long g(long j10) {
            return (e(j10) + ((O1.f) AbstractC0879a.i(this.f24716d)).j(this.f24717e, j10)) - 1;
        }

        public long h() {
            return ((O1.f) AbstractC0879a.i(this.f24716d)).g(this.f24717e);
        }

        public long i(long j10) {
            return k(j10) + ((O1.f) AbstractC0879a.i(this.f24716d)).a(j10 - this.f24718f, this.f24717e);
        }

        public long j(long j10) {
            return ((O1.f) AbstractC0879a.i(this.f24716d)).f(j10, this.f24717e) + this.f24718f;
        }

        public long k(long j10) {
            return ((O1.f) AbstractC0879a.i(this.f24716d)).c(j10 - this.f24718f);
        }

        public i l(long j10) {
            return ((O1.f) AbstractC0879a.i(this.f24716d)).e(j10 - this.f24718f);
        }

        public boolean m(long j10, long j11) {
            return ((O1.f) AbstractC0879a.i(this.f24716d)).h() || j11 == -9223372036854775807L || i(j10) <= j11;
        }
    }

    protected static final class c extends p003a2.b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final b f24719e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f24720f;

        public c(b bVar, long j10, long j11, long j12) {
            super(j10, j11);
            this.f24719e = bVar;
            this.f24720f = j12;
        }

        @Override // p003a2.n
        public long a() {
            c();
            return this.f24719e.k(d());
        }

        @Override // p003a2.n
        public long b() {
            c();
            return this.f24719e.i(d());
        }
    }

    public d(a2.f.a aVar, n nVar, P1.c cVar, O1.b bVar, int i10, int[] iArr, A a10, int i11, I1.f fVar, long j10, int i12, boolean z10, List list, f.c cVar2, K1 k10, p046d2.e eVar) {
        this.f24695a = nVar;
        this.f24705k = cVar;
        this.f24696b = bVar;
        this.f24697c = iArr;
        this.f24704j = a10;
        int i13 = i11;
        this.f24698d = i13;
        this.f24699e = fVar;
        this.f24706l = i10;
        this.f24700f = j10;
        this.f24701g = i12;
        f.c cVar3 = cVar2;
        this.f24702h = cVar3;
        long jG = cVar.g(i10);
        ArrayList arrayListP = p();
        this.f24703i = new b[a10.length()];
        int i14 = 0;
        while (i14 < this.f24703i.length) {
            j jVar = (j) arrayListP.get(a10.f(i14));
            P1.b bVarJ = bVar.j(jVar.f12699c);
            b[] bVarArr = this.f24703i;
            P1.b bVar2 = bVarJ == null ? (P1.b) jVar.f12699c.get(0) : bVarJ;
            p003a2.f fVarE = aVar.e(i13, jVar.f12698b, z10, list, cVar3, k10);
            long j11 = jG;
            int i15 = i14;
            bVarArr[i15] = new b(j11, jVar, bVar2, fVarE, 0L, jVar.l());
            i14 = i15 + 1;
            i13 = i11;
            jG = j11;
            cVar3 = cVar2;
        }
    }

    private k.a l(A a10, List list) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int length = a10.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            if (a10.a(i11, jElapsedRealtime)) {
                i10++;
            }
        }
        int iF = O1.b.f(list);
        return new k.a(iF, iF - this.f24696b.g(list), length, i10);
    }

    private long m(long j10, long j11) {
        if (!this.f24705k.f12650d || this.f24703i[0].h() == 0) {
            return -9223372036854775807L;
        }
        return Math.max(0L, Math.min(o(j10), this.f24703i[0].i(this.f24703i[0].g(j10))) - j11);
    }

    private Pair n(long j10, i iVar, b bVar) {
        long j11 = j10 + 1;
        if (j11 >= bVar.h()) {
            return null;
        }
        i iVarL = bVar.l(j11);
        String strA = O.a(iVar.b(bVar.f24715c.f12643a), iVarL.b(bVar.f24715c.f12643a));
        String str = iVarL.f12693a + "-";
        if (iVarL.f12694b != -1) {
            str = str + (iVarL.f12693a + iVarL.f12694b);
        }
        return new Pair(strA, str);
    }

    private long o(long j10) {
        P1.c cVar = this.f24705k;
        long j11 = cVar.f12647a;
        if (j11 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return j10 - Y.U0(j11 + cVar.d(this.f24706l).f12684b);
    }

    private ArrayList p() {
        List list = this.f24705k.d(this.f24706l).f12685c;
        ArrayList arrayList = new ArrayList();
        for (int i10 : this.f24697c) {
            arrayList.addAll(((P1.a) list.get(i10)).f12639c);
        }
        return arrayList;
    }

    private long q(b bVar, m mVar, long j10, long j11, long j12) {
        return mVar != null ? mVar.g() : Y.s(bVar.j(j10), j11, j12);
    }

    private b t(int i10) {
        b bVar = this.f24703i[i10];
        P1.b bVarJ = this.f24696b.j(bVar.f24714b.f12699c);
        if (bVarJ == null || bVarJ.equals(bVar.f24715c)) {
            return bVar;
        }
        b bVarD = bVar.d(bVarJ);
        this.f24703i[i10] = bVarD;
        return bVarD;
    }

    @Override // p003a2.i
    public void a() {
        for (b bVar : this.f24703i) {
            p003a2.f fVar = bVar.f24713a;
            if (fVar != null) {
                fVar.a();
            }
        }
    }

    @Override // p003a2.i
    public void b() throws IOException {
        IOException iOException = this.f24707m;
        if (iOException != null) {
            throw iOException;
        }
        this.f24695a.b();
    }

    @Override // androidx.media3.exoplayer.dash.a
    public void c(A a10) {
        this.f24704j = a10;
    }

    @Override // p003a2.i
    public long e(long j10, M m10) {
        for (b bVar : this.f24703i) {
            if (bVar.f24716d != null) {
                long jH = bVar.h();
                if (jH != 0) {
                    long j11 = bVar.j(j10);
                    long jK = bVar.k(j11);
                    return m10.a(j10, jK, (jK >= j10 || (jH != -1 && j11 >= (bVar.f() + jH) - 1)) ? jK : bVar.k(j11 + 1));
                }
            }
        }
        return j10;
    }

    @Override // p003a2.i
    public void f(C1849q0 c1849q0, long j10, List list, g gVar) {
        boolean z10;
        p003a2.n[] nVarArr;
        long j11;
        int i10;
        int i11;
        d dVar;
        m mVar;
        d dVar2 = this;
        if (dVar2.f24707m != null) {
            return;
        }
        long j12 = c1849q0.f25186a;
        long j13 = j10 - j12;
        long jU0 = Y.U0(dVar2.f24705k.f12647a) + Y.U0(dVar2.f24705k.d(dVar2.f24706l).f12684b) + j10;
        f.c cVar = dVar2.f24702h;
        if (cVar == null || !cVar.i(jU0)) {
            long jU1 = Y.U0(Y.l0(dVar2.f24700f));
            long jO = dVar2.o(jU1);
            boolean z11 = true;
            m mVar2 = list.isEmpty() ? null : (m) list.get(list.size() - 1);
            int length = dVar2.f24704j.length();
            p003a2.n[] nVarArr2 = new p003a2.n[length];
            int i12 = 0;
            while (i12 < length) {
                b bVar = dVar2.f24703i[i12];
                if (bVar.f24716d == null) {
                    nVarArr2[i12] = p003a2.n.f19885a;
                    dVar = dVar2;
                    mVar = mVar2;
                    z10 = z11;
                    nVarArr = nVarArr2;
                    j11 = j13;
                    i11 = length;
                    i10 = i12;
                } else {
                    p003a2.n[] nVarArr3 = nVarArr2;
                    long jE = bVar.e(jU1);
                    z10 = z11;
                    nVarArr = nVarArr3;
                    m mVar3 = mVar2;
                    long jG = bVar.g(jU1);
                    j11 = j13;
                    i10 = i12;
                    i11 = length;
                    long jQ = dVar2.q(bVar, mVar3, j10, jE, jG);
                    dVar = dVar2;
                    mVar = mVar3;
                    if (jQ < jE) {
                        nVarArr[i10] = p003a2.n.f19885a;
                    } else {
                        nVarArr[i10] = new c(dVar.t(i10), jQ, jG, jO);
                    }
                }
                i12 = i10 + 1;
                dVar2 = dVar;
                length = i11;
                mVar2 = mVar;
                nVarArr2 = nVarArr;
                z11 = z10;
                j13 = j11;
            }
            d dVar3 = dVar2;
            m mVar4 = mVar2;
            boolean z12 = z11;
            dVar3.f24704j.r(j12, j13, dVar3.m(jU1, j12), list, nVarArr2);
            int iC = dVar3.f24704j.c();
            dVar3.f24709o = SystemClock.elapsedRealtime();
            b bVarT = dVar3.t(iC);
            p003a2.f fVar = bVarT.f24713a;
            if (fVar != null) {
                j jVar = bVarT.f24714b;
                i iVarN = fVar.d() == null ? jVar.n() : null;
                i iVarM = bVarT.f24716d == null ? jVar.m() : null;
                if (iVarN != null || iVarM != null) {
                    gVar.f19839a = dVar3.r(bVarT, dVar3.f24699e, dVar3.f24704j.p(), dVar3.f24704j.q(), dVar3.f24704j.i(), iVarN, iVarM, null);
                    return;
                }
            }
            long j14 = bVarT.f24717e;
            P1.c cVar2 = dVar3.f24705k;
            boolean z13 = (cVar2.f12650d && dVar3.f24706l == cVar2.e() + (-1)) ? z12 : false;
            boolean z14 = (z13 && j14 == -9223372036854775807L) ? false : z12;
            if (bVarT.h() == 0) {
                gVar.f19840b = z14;
                return;
            }
            long jE2 = bVarT.e(jU1);
            long jG2 = bVarT.g(jU1);
            if (z13) {
                long jI = bVarT.i(jG2);
                z14 &= jI + (jI - bVarT.k(jG2)) >= j14 ? z12 : false;
            }
            boolean z15 = z14;
            long jQ2 = dVar3.q(bVarT, mVar4, j10, jE2, jG2);
            if (jQ2 < jE2) {
                dVar3.f24707m = new C1592b();
                return;
            }
            if (jQ2 > jG2 || (dVar3.f24708n && jQ2 >= jG2)) {
                gVar.f19840b = z15;
                return;
            }
            if (z15 && bVarT.k(jQ2) >= j14) {
                gVar.f19840b = z12;
                return;
            }
            int iMin = (int) Math.min(dVar3.f24701g, (jG2 - jQ2) + 1);
            if (j14 != -9223372036854775807L) {
                while (iMin > 1 && bVarT.k((((long) iMin) + jQ2) - 1) >= j14) {
                    iMin--;
                }
            }
            gVar.f19839a = dVar3.s(bVarT, dVar3.f24699e, dVar3.f24698d, dVar3.f24704j.p(), dVar3.f24704j.q(), dVar3.f24704j.i(), jQ2, iMin, list.isEmpty() ? j10 : -9223372036854775807L, jO, null);
        }
    }

    @Override // p003a2.i
    public boolean g(long j10, p003a2.e eVar, List list) {
        if (this.f24707m != null) {
            return false;
        }
        return this.f24704j.b(j10, eVar, list);
    }

    @Override // androidx.media3.exoplayer.dash.a
    public void h(P1.c cVar, int i10) {
        try {
            this.f24705k = cVar;
            this.f24706l = i10;
            long jG = cVar.g(i10);
            ArrayList arrayListP = p();
            for (int i11 = 0; i11 < this.f24703i.length; i11++) {
                j jVar = (j) arrayListP.get(this.f24704j.f(i11));
                b[] bVarArr = this.f24703i;
                bVarArr[i11] = bVarArr[i11].b(jG, jVar);
            }
        } catch (C1592b e10) {
            this.f24707m = e10;
        }
    }

    @Override // p003a2.i
    public void i(p003a2.e eVar) {
        C2463g c2463gC;
        if (eVar instanceof l) {
            int iD = this.f24704j.d(((l) eVar).f19833d);
            b bVar = this.f24703i[iD];
            if (bVar.f24716d == null && (c2463gC = ((p003a2.f) AbstractC0879a.i(bVar.f24713a)).c()) != null) {
                this.f24703i[iD] = bVar.c(new h(c2463gC, bVar.f24714b.f12700d));
            }
        }
        f.c cVar = this.f24702h;
        if (cVar != null) {
            cVar.j(eVar);
        }
    }

    @Override // p003a2.i
    public int j(long j10, List list) {
        return (this.f24707m != null || this.f24704j.length() < 2) ? list.size() : this.f24704j.n(j10, list);
    }

    @Override // p003a2.i
    public boolean k(p003a2.e eVar, boolean z10, k.c cVar, k kVar) {
        k.b bVarD;
        if (!z10) {
            return false;
        }
        f.c cVar2 = this.f24702h;
        if (cVar2 != null && cVar2.k(eVar)) {
            return true;
        }
        if (!this.f24705k.f12650d && (eVar instanceof m)) {
            IOException iOException = cVar.f34156c;
            if ((iOException instanceof w) && ((w) iOException).f7476t == 404) {
                b bVar = this.f24703i[this.f24704j.d(eVar.f19833d)];
                long jH = bVar.h();
                if (jH != -1 && jH != 0) {
                    if (((m) eVar).g() > (bVar.f() + jH) - 1) {
                        this.f24708n = true;
                        return true;
                    }
                }
            }
        }
        b bVar2 = this.f24703i[this.f24704j.d(eVar.f19833d)];
        P1.b bVarJ = this.f24696b.j(bVar2.f24714b.f12699c);
        if (bVarJ != null && !bVar2.f24715c.equals(bVarJ)) {
            return true;
        }
        k.a aVarL = l(this.f24704j, bVar2.f24714b.f12699c);
        if ((aVarL.a(2) || aVarL.a(1)) && (bVarD = kVar.d(aVarL, cVar)) != null && aVarL.a(bVarD.f34152a)) {
            int i10 = bVarD.f34152a;
            if (i10 == 2) {
                A a10 = this.f24704j;
                return a10.g(a10.d(eVar.f19833d), bVarD.f34153b);
            }
            if (i10 == 1) {
                this.f24696b.e(bVar2.f24715c, bVarD.f34153b);
                return true;
            }
        }
        return false;
    }

    protected p003a2.e r(b bVar, I1.f fVar, C0739v c0739v, int i10, Object obj, i iVar, i iVar2, d2.f.a aVar) {
        i iVar3 = iVar;
        j jVar = bVar.f24714b;
        if (iVar3 != null) {
            i iVarA = iVar3.a(iVar2, bVar.f24715c.f12643a);
            if (iVarA != null) {
                iVar3 = iVarA;
            }
        } else {
            iVar3 = (i) AbstractC0879a.e(iVar2);
        }
        return new l(fVar, O1.g.a(jVar, bVar.f24715c.f12643a, iVar3, 0, AbstractC1938v.l()), c0739v, i10, obj, bVar.f24713a);
    }

    protected p003a2.e s(b bVar, I1.f fVar, int i10, C0739v c0739v, int i11, Object obj, long j10, int i12, long j11, long j12, d2.f.a aVar) {
        j jVar = bVar.f24714b;
        long jK = bVar.k(j10);
        i iVarL = bVar.l(j10);
        if (bVar.f24713a == null) {
            int i13 = 8;
            long jI = bVar.i(j10);
            if (bVar.m(j10, j12)) {
                i13 = 0;
            }
            return new o(fVar, O1.g.a(jVar, bVar.f24715c.f12643a, iVarL, i13, AbstractC1938v.l()), c0739v, i11, obj, jK, jI, j10, i10, c0739v);
        }
        int i14 = 8;
        int i15 = 1;
        int i16 = 1;
        while (i15 < i12) {
            i iVarA = iVarL.a(bVar.l(j10 + ((long) i15)), bVar.f24715c.f12643a);
            if (iVarA == null) {
                break;
            }
            i16++;
            i15++;
            iVarL = iVarA;
        }
        long j13 = (j10 + ((long) i16)) - 1;
        int i17 = i16;
        long jI2 = bVar.i(j13);
        long j14 = bVar.f24717e;
        if (j14 == -9223372036854775807L || j14 > jI2) {
            j14 = -9223372036854775807L;
        }
        if (bVar.m(j13, j12)) {
            i14 = 0;
        }
        I1.n nVarA = O1.g.a(jVar, bVar.f24715c.f12643a, iVarL, i14, AbstractC1938v.l());
        long j15 = -jVar.f12700d;
        if (I.q(c0739v.f3357o)) {
            j15 += jK;
        }
        return new p003a2.j(fVar, nVarA, c0739v, i11, obj, jK, jI2, j11, j14, j10, i17, j15, bVar.f24713a);
    }
}
