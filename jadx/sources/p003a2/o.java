package p003a2;

import D1.C0739v;
import I1.f;
import I1.m;
import I1.n;
import p102h2.C2466j;
import p102h2.O;

/* JADX INFO: loaded from: classes.dex */
public final class o extends a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f19886o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final C0739v f19887p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f19888q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f19889r;

    public o(f fVar, n nVar, C0739v c0739v, int i10, Object obj, long j10, long j11, long j12, int i11, C0739v c0739v2) {
        super(fVar, nVar, c0739v, i10, obj, j10, j11, -9223372036854775807L, -9223372036854775807L, j12);
        this.f19886o = i11;
        this.f19887p = c0739v2;
    }

    @Override // d2.m.e
    public void b() {
        c cVarJ = j();
        cVarJ.b(0L);
        O oF = cVarJ.f(0, this.f19886o);
        oF.e(this.f19887p);
        try {
            long jG = this.f19838i.g(this.f19831b.e(this.f19888q));
            if (jG != -1) {
                jG += this.f19888q;
            }
            C2466j c2466j = new C2466j(this.f19838i, this.f19888q, jG);
            for (int iB = 0; iB != -1; iB = oF.b(c2466j, Integer.MAX_VALUE, true)) {
                this.f19888q += (long) iB;
            }
            oF.a(this.f19836g, 1, (int) this.f19888q, 0, null);
            m.a(this.f19838i);
            this.f19889r = true;
        } catch (Throwable th) {
            m.a(this.f19838i);
            throw th;
        }
    }

    @Override // p003a2.m
    public boolean h() {
        return this.f19889r;
    }

    @Override // d2.m.e
    public void c() {
    }
}
