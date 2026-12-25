package A4;

import F4.F;
import V4.e;
import V4.i;
import V4.j;
import V4.n;
import java.io.Closeable;
import p203o5.m;

/* JADX INFO: loaded from: classes.dex */
public class b extends V4.a implements Closeable, F {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final p230q4.b f153s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final j f154t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final i f155u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private i f156v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final boolean f157w;

    public b(p230q4.b bVar, j jVar, i iVar) {
        this(bVar, jVar, iVar, true);
    }

    private void B(j jVar, long j10) {
        jVar.R(false);
        jVar.L(j10);
        P(jVar, n.INVISIBLE);
    }

    private void M(j jVar, e eVar) {
        jVar.H(eVar);
        this.f155u.b(jVar, eVar);
        i iVar = this.f156v;
        if (iVar != null) {
            iVar.b(jVar, eVar);
        }
    }

    private void P(j jVar, n nVar) {
        this.f155u.a(jVar, nVar);
        i iVar = this.f156v;
        if (iVar != null) {
            iVar.a(jVar, nVar);
        }
    }

    public void E(j jVar, long j10) {
        jVar.R(true);
        jVar.Q(j10);
        P(jVar, n.VISIBLE);
    }

    public void J() {
        this.f154t.w();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        J();
    }

    @Override // V4.a, V4.b
    public void e(String str, Throwable th, V4.b.a aVar) {
        long jNow = this.f153s.now();
        j jVar = this.f154t;
        jVar.F(aVar);
        jVar.z(jNow);
        jVar.B(str);
        jVar.E(th);
        M(jVar, e.ERROR);
        B(jVar, jNow);
    }

    @Override // V4.a, V4.b
    public void j(String str, V4.b.a aVar) {
        long jNow = this.f153s.now();
        j jVar = this.f154t;
        jVar.F(aVar);
        jVar.B(str);
        M(jVar, e.RELEASED);
        if (this.f157w) {
            B(jVar, jNow);
        }
    }

    @Override // F4.F
    public void o(boolean z10) {
        if (z10) {
            E(this.f154t, this.f153s.now());
        } else {
            B(this.f154t, this.f153s.now());
        }
    }

    @Override // V4.a, V4.b
    public void s(String str, Object obj, V4.b.a aVar) {
        long jNow = this.f153s.now();
        j jVar = this.f154t;
        jVar.x();
        jVar.D(jNow);
        jVar.B(str);
        jVar.y(obj);
        jVar.F(aVar);
        M(jVar, e.REQUESTED);
        if (this.f157w) {
            E(jVar, jNow);
        }
    }

    @Override // V4.a, V4.b
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void b(String str, m mVar, V4.b.a aVar) {
        long jNow = this.f153s.now();
        j jVar = this.f154t;
        jVar.F(aVar);
        jVar.A(jNow);
        jVar.J(jNow);
        jVar.B(str);
        jVar.G(mVar);
        M(jVar, e.SUCCESS);
    }

    @Override // V4.a, V4.b
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void a(String str, m mVar) {
        long jNow = this.f153s.now();
        j jVar = this.f154t;
        jVar.C(jNow);
        jVar.B(str);
        jVar.G(mVar);
        M(jVar, e.INTERMEDIATE_AVAILABLE);
    }

    public b(p230q4.b bVar, j jVar, i iVar, boolean z10) {
        this.f156v = null;
        this.f153s = bVar;
        this.f154t = jVar;
        this.f155u = iVar;
        this.f157w = z10;
    }

    @Override // F4.F
    public void onDraw() {
    }
}
