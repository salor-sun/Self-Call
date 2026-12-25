package androidx.media3.exoplayer.smoothstreaming;

import B2.h;
import B2.t;
import B2.u;
import D1.C0739v;
import E2.g;
import E2.r;
import G1.AbstractC0879a;
import I1.B;
import L1.M;
import Z1.C1592b;
import android.net.Uri;
import android.os.SystemClock;
import androidx.media3.exoplayer.C1849q0;
import java.io.IOException;
import java.util.List;
import p003a2.f;
import p003a2.j;
import p003a2.m;
import p023b8.AbstractC1937u;
import p031c2.A;
import p031c2.F;
import p046d2.e;
import p046d2.k;
import p046d2.n;

/* JADX INFO: loaded from: classes.dex */
public class a implements androidx.media3.exoplayer.smoothstreaming.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f25255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f25256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f[] f25257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final I1.f f25258d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private A f25259e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Y1.a f25260f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f25261g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private IOException f25262h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f25263i = -9223372036854775807L;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.smoothstreaming.a$a, reason: collision with other inner class name */
    public static final class C0339a implements androidx.media3.exoplayer.smoothstreaming.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final I1.f.a f25264a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private r.a f25265b = new g();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f25266c;

        public C0339a(I1.f.a aVar) {
            this.f25264a = aVar;
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.b.a
        public androidx.media3.exoplayer.smoothstreaming.b c(n nVar, Y1.a aVar, int i10, A a10, B b10, e eVar) {
            I1.f fVarA = this.f25264a.a();
            if (b10 != null) {
                fVarA.i(b10);
            }
            return new a(nVar, aVar, i10, a10, fVarA, eVar, this.f25265b, this.f25266c);
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.b.a
        public C0739v d(C0739v c0739v) {
            String str;
            if (!this.f25266c || !this.f25265b.b(c0739v)) {
                return c0739v;
            }
            C0739v.b bVarY = c0739v.b().y0("application/x-media3-cues").Y(this.f25265b.d(c0739v));
            StringBuilder sb2 = new StringBuilder();
            sb2.append(c0739v.f3357o);
            if (c0739v.f3353k != null) {
                str = " " + c0739v.f3353k;
            } else {
                str = "";
            }
            sb2.append(str);
            return bVarY.U(sb2.toString()).C0(Long.MAX_VALUE).P();
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.b.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public C0339a b(boolean z10) {
            this.f25266c = z10;
            return this;
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.b.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public C0339a a(r.a aVar) {
            this.f25265b = aVar;
            return this;
        }
    }

    private static final class b extends p003a2.b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Y1.a.b f25267e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f25268f;

        public b(Y1.a.b bVar, int i10, int i11) {
            super(i11, bVar.f18815k - 1);
            this.f25267e = bVar;
            this.f25268f = i10;
        }

        @Override // p003a2.n
        public long a() {
            c();
            return this.f25267e.e((int) d());
        }

        @Override // p003a2.n
        public long b() {
            return a() + this.f25267e.c((int) d());
        }
    }

    public a(n nVar, Y1.a aVar, int i10, A a10, I1.f fVar, e eVar, r.a aVar2, boolean z10) {
        this.f25255a = nVar;
        this.f25260f = aVar;
        this.f25256b = i10;
        this.f25259e = a10;
        this.f25258d = fVar;
        Y1.a.b bVar = aVar.f18799f[i10];
        this.f25257c = new f[a10.length()];
        for (int i11 = 0; i11 < this.f25257c.length; i11++) {
            int iF = a10.f(i11);
            C0739v c0739v = bVar.f18814j[iF];
            u[] uVarArr = c0739v.f3361s != null ? ((Y1.a.C0274a) AbstractC0879a.e(aVar.f18798e)).f18804c : null;
            int i12 = bVar.f18805a;
            int i13 = i12 == 2 ? 4 : 0;
            long j10 = bVar.f18807c;
            long j11 = aVar.f18800g;
            this.f25257c[i11] = new p003a2.d(new h(aVar2, !z10 ? 35 : 3, null, new t(iF, i12, j10, -9223372036854775807L, j11, j11, c0739v, 0, uVarArr, i13, null, null), AbstractC1937u.F(), null), bVar.f18805a, c0739v);
        }
    }

    private static m l(C0739v c0739v, I1.f fVar, Uri uri, int i10, long j10, long j11, long j12, int i11, Object obj, f fVar2, d2.f.a aVar) {
        return new j(fVar, new I1.n.b().i(uri).a(), c0739v, i11, obj, j10, j11, j12, -9223372036854775807L, i10, 1, j10, fVar2);
    }

    private long m(long j10) {
        Y1.a aVar = this.f25260f;
        if (!aVar.f18797d) {
            return -9223372036854775807L;
        }
        Y1.a.b bVar = aVar.f18799f[this.f25256b];
        int i10 = bVar.f18815k - 1;
        return (bVar.e(i10) + bVar.c(i10)) - j10;
    }

    @Override // p003a2.i
    public void a() {
        for (f fVar : this.f25257c) {
            fVar.a();
        }
    }

    @Override // p003a2.i
    public void b() throws IOException {
        IOException iOException = this.f25262h;
        if (iOException != null) {
            throw iOException;
        }
        this.f25255a.b();
    }

    @Override // androidx.media3.exoplayer.smoothstreaming.b
    public void c(A a10) {
        this.f25259e = a10;
    }

    @Override // androidx.media3.exoplayer.smoothstreaming.b
    public void d(Y1.a aVar) {
        Y1.a.b[] bVarArr = this.f25260f.f18799f;
        int i10 = this.f25256b;
        Y1.a.b bVar = bVarArr[i10];
        int i11 = bVar.f18815k;
        Y1.a.b bVar2 = aVar.f18799f[i10];
        if (i11 == 0 || bVar2.f18815k == 0) {
            this.f25261g += i11;
        } else {
            int i12 = i11 - 1;
            long jE = bVar.e(i12) + bVar.c(i12);
            long jE2 = bVar2.e(0);
            if (jE <= jE2) {
                this.f25261g += i11;
            } else {
                this.f25261g += bVar.d(jE2);
            }
        }
        this.f25260f = aVar;
    }

    @Override // p003a2.i
    public long e(long j10, M m10) {
        Y1.a.b bVar = this.f25260f.f18799f[this.f25256b];
        int iD = bVar.d(j10);
        long jE = bVar.e(iD);
        return m10.a(j10, jE, (jE >= j10 || iD >= bVar.f18815k + (-1)) ? jE : bVar.e(iD + 1));
    }

    @Override // p003a2.i
    public final void f(C1849q0 c1849q0, long j10, List list, p003a2.g gVar) {
        List list2;
        int iG;
        if (this.f25262h != null) {
            return;
        }
        Y1.a aVar = this.f25260f;
        Y1.a.b bVar = aVar.f18799f[this.f25256b];
        if (bVar.f18815k == 0) {
            gVar.f19840b = !aVar.f18797d;
            return;
        }
        if (list.isEmpty()) {
            iG = bVar.d(j10);
            list2 = list;
        } else {
            list2 = list;
            iG = (int) (((m) list2.get(list.size() - 1)).g() - ((long) this.f25261g));
            if (iG < 0) {
                this.f25262h = new C1592b();
                return;
            }
        }
        if (iG >= bVar.f18815k) {
            gVar.f19840b = !this.f25260f.f18797d;
            return;
        }
        long j11 = c1849q0.f25186a;
        long j12 = j10 - j11;
        long jM = m(j11);
        int length = this.f25259e.length();
        p003a2.n[] nVarArr = new p003a2.n[length];
        for (int i10 = 0; i10 < length; i10++) {
            nVarArr[i10] = new b(bVar, this.f25259e.f(i10), iG);
        }
        this.f25259e.r(j11, j12, jM, list2, nVarArr);
        long jE = bVar.e(iG);
        long jC = jE + bVar.c(iG);
        long j13 = list.isEmpty() ? j10 : -9223372036854775807L;
        int i11 = iG + this.f25261g;
        int iC = this.f25259e.c();
        f fVar = this.f25257c[iC];
        Uri uriA = bVar.a(this.f25259e.f(iC), iG);
        this.f25263i = SystemClock.elapsedRealtime();
        gVar.f19839a = l(this.f25259e.p(), this.f25258d, uriA, i11, jE, jC, j13, this.f25259e.q(), this.f25259e.i(), fVar, null);
    }

    @Override // p003a2.i
    public boolean g(long j10, p003a2.e eVar, List list) {
        if (this.f25262h != null) {
            return false;
        }
        return this.f25259e.b(j10, eVar, list);
    }

    @Override // p003a2.i
    public int j(long j10, List list) {
        return (this.f25262h != null || this.f25259e.length() < 2) ? list.size() : this.f25259e.n(j10, list);
    }

    @Override // p003a2.i
    public boolean k(p003a2.e eVar, boolean z10, k.c cVar, k kVar) {
        k.b bVarD = kVar.d(F.c(this.f25259e), cVar);
        if (!z10 || bVarD == null || bVarD.f34152a != 2) {
            return false;
        }
        A a10 = this.f25259e;
        return a10.g(a10.d(eVar.f19833d), bVarD.f34153b);
    }

    @Override // p003a2.i
    public void i(p003a2.e eVar) {
    }
}
