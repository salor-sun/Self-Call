package N4;

import Ma.D;
import P4.i;
import P4.j;
import P4.k;
import P4.l;
import java.util.concurrent.TimeUnit;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class f implements N4.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final K4.d f11459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final L4.c f11460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k f11461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f11462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f11463e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f11464f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f11465g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private j f11466h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f11467i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f11468j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final a f11469k;

    public static final class a implements i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f11470a;

        a() {
            this.f11470a = f.this.f11467i;
        }

        @Override // P4.i
        public int a() {
            return f.this.f11468j;
        }

        @Override // P4.i
        public void b(int i10) {
            if (i10 != f.this.f11468j) {
                f fVar = f.this;
                fVar.f11468j = p111hb.g.m(i10, 1, fVar.f11467i);
                j jVarM = f.this.m();
                if (jVarM != null) {
                    jVarM.d(f.this.f11468j);
                }
            }
        }

        @Override // P4.i
        public int c() {
            return this.f11470a;
        }
    }

    public f(String str, K4.d dVar, L4.c cVar, k kVar, boolean z10) {
        n.g(dVar, "animationInformation");
        n.g(cVar, "bitmapFrameRenderer");
        n.g(kVar, "frameLoaderFactory");
        this.f11459a = dVar;
        this.f11460b = cVar;
        this.f11461c = kVar;
        this.f11462d = z10;
        this.f11463e = str == null ? String.valueOf(hashCode()) : str;
        this.f11464f = dVar.n();
        this.f11465g = dVar.g();
        int iL = l(dVar);
        this.f11467i = iL;
        this.f11468j = iL;
        this.f11469k = new a();
    }

    private final g k(int i10, int i11) {
        if (!this.f11462d) {
            return new g(this.f11464f, this.f11465g);
        }
        int i12 = this.f11464f;
        int i13 = this.f11465g;
        if (i10 < i12 || i11 < i13) {
            double d10 = ((double) i12) / ((double) i13);
            if (i11 > i10) {
                i13 = p111hb.g.i(i11, i13);
                i12 = (int) (((double) i13) * d10);
            } else {
                i12 = p111hb.g.i(i10, i12);
                i13 = (int) (((double) i12) / d10);
            }
        }
        return new g(i12, i13);
    }

    private final int l(K4.d dVar) {
        return (int) p111hb.g.f(TimeUnit.SECONDS.toMillis(1L) / ((long) (dVar.k() / dVar.a())), 1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final j m() {
        if (this.f11466h == null) {
            this.f11466h = this.f11461c.b(this.f11463e, this.f11460b, this.f11459a);
        }
        return this.f11466h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D n() {
        return D.f10906a;
    }

    @Override // N4.a
    public void a() {
        j jVarM = m();
        if (jVarM != null) {
            jVarM.a();
        }
        e();
    }

    @Override // N4.a
    public void b(int i10, int i11, p012ab.a aVar) {
        if (i10 <= 0 || i11 <= 0 || this.f11464f <= 0 || this.f11465g <= 0) {
            return;
        }
        g gVarK = k(i10, i11);
        j jVarM = m();
        if (jVarM != null) {
            int iB = gVarK.b();
            int iB2 = gVarK.b();
            if (aVar == null) {
                aVar = new p012ab.a() { // from class: N4.e
                    @Override // p012ab.a
                    public final Object invoke() {
                        return f.n();
                    }
                };
            }
            jVarM.b(iB, iB2, aVar);
        }
    }

    @Override // N4.a
    public void c(b bVar, L4.b bVar2, K4.a aVar, int i10, p012ab.a aVar2) {
        N4.a.C0163a.e(this, bVar, bVar2, aVar, i10, aVar2);
    }

    @Override // N4.a
    public p188n4.a d(int i10, int i11, int i12) {
        g gVarK = k(i11, i12);
        j jVarM = m();
        l lVarC = jVarM != null ? jVarM.c(i10, gVarK.b(), gVarK.a()) : null;
        if (lVarC != null) {
            P4.e.f12787a.h(this.f11469k, lVarC);
        }
        if (lVarC != null) {
            return lVarC.a();
        }
        return null;
    }

    @Override // N4.a
    public void e() {
        j jVarM = m();
        if (jVarM != null) {
            k.f12816d.b(this.f11463e, jVarM);
        }
        this.f11466h = null;
    }
}
