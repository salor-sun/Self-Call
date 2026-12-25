package p003a2;

import D1.C0739v;
import I1.A;
import I1.f;
import I1.m;
import I1.n;
import p102h2.C2463g;
import p102h2.C2466j;

/* JADX INFO: loaded from: classes.dex */
public final class l extends e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final f f19879j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private f.b f19880k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private C2463g f19881l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f19882m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private volatile boolean f19883n;

    public l(f fVar, n nVar, C0739v c0739v, int i10, Object obj, f fVar2) {
        super(fVar, nVar, 2, c0739v, i10, obj, -9223372036854775807L, -9223372036854775807L);
        this.f19879j = fVar2;
    }

    @Override // d2.m.e
    public void b() {
        if (this.f19882m == 0) {
            this.f19879j.e(this.f19880k, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            n nVarE = this.f19831b.e(this.f19882m);
            A a10 = this.f19838i;
            C2466j c2466j = new C2466j(a10, nVarE.f7414g, a10.g(nVarE));
            while (!this.f19883n && this.f19879j.b(c2466j)) {
                try {
                } catch (Throwable th) {
                    this.f19882m = c2466j.getPosition() - this.f19831b.f7414g;
                    this.f19881l = this.f19879j.c();
                    throw th;
                }
            }
            this.f19882m = c2466j.getPosition() - this.f19831b.f7414g;
            this.f19881l = this.f19879j.c();
            m.a(this.f19838i);
        } catch (Throwable th2) {
            m.a(this.f19838i);
            throw th2;
        }
    }

    @Override // d2.m.e
    public void c() {
        this.f19883n = true;
    }

    public void g(f.b bVar) {
        this.f19880k = bVar;
    }
}
