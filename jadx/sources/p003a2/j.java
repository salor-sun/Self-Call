package p003a2;

import D1.C0739v;
import D1.I;
import G1.H;
import I1.A;
import I1.f;
import I1.m;
import I1.n;
import p102h2.C2466j;
import p102h2.O;

/* JADX INFO: loaded from: classes.dex */
public class j extends a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f19871o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final long f19872p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final f f19873q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f19874r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private volatile boolean f19875s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f19876t;

    public j(f fVar, n nVar, C0739v c0739v, int i10, Object obj, long j10, long j11, long j12, long j13, long j14, int i11, long j15, f fVar2) {
        super(fVar, nVar, c0739v, i10, obj, j10, j11, j12, j13, j14);
        this.f19871o = i11;
        this.f19872p = j15;
        this.f19873q = fVar2;
    }

    private void m(c cVar) {
        if (I.q(this.f19833d.f3356n)) {
            C0739v c0739v = this.f19833d;
            int i10 = c0739v.f3339N;
            if ((i10 <= 1 && c0739v.f3340O <= 1) || i10 == -1 || c0739v.f3340O == -1) {
                return;
            }
            O oF = cVar.f(0, 4);
            C0739v c0739v2 = this.f19833d;
            int i11 = c0739v2.f3339N * c0739v2.f3340O;
            long j10 = (this.f19837h - this.f19836g) / ((long) i11);
            for (int i12 = 1; i12 < i11; i12++) {
                oF.c(new H(), 0);
                oF.a(((long) i12) * j10, 0, 0, 0, null);
            }
        }
    }

    @Override // d2.m.e
    public final void b() {
        c cVarJ = j();
        if (this.f19874r == 0) {
            cVarJ.b(this.f19872p);
            f fVar = this.f19873q;
            f.b bVarL = l(cVarJ);
            long j10 = this.f19800k;
            long j11 = j10 == -9223372036854775807L ? -9223372036854775807L : j10 - this.f19872p;
            long j12 = this.f19801l;
            fVar.e(bVarL, j11, j12 != -9223372036854775807L ? j12 - this.f19872p : -9223372036854775807L);
        }
        try {
            n nVarE = this.f19831b.e(this.f19874r);
            A a10 = this.f19838i;
            C2466j c2466j = new C2466j(a10, nVarE.f7414g, a10.g(nVarE));
            do {
                try {
                    if (this.f19875s) {
                        break;
                    }
                } catch (Throwable th) {
                    this.f19874r = c2466j.getPosition() - this.f19831b.f7414g;
                    throw th;
                }
            } while (this.f19873q.b(c2466j));
            m(cVarJ);
            this.f19874r = c2466j.getPosition() - this.f19831b.f7414g;
            n();
            m.a(this.f19838i);
            this.f19876t = !this.f19875s;
        } catch (Throwable th2) {
            n();
            m.a(this.f19838i);
            throw th2;
        }
    }

    @Override // d2.m.e
    public final void c() {
        this.f19875s = true;
    }

    @Override // p003a2.m
    public long g() {
        return this.f19884j + ((long) this.f19871o);
    }

    @Override // p003a2.m
    public boolean h() {
        return this.f19876t;
    }

    protected void n() {
    }

    protected f.b l(c cVar) {
        return cVar;
    }
}
