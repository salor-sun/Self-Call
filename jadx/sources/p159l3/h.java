package p159l3;

import java.util.Map;
import p061e3.n;
import p313w3.t;

/* JADX INFO: loaded from: classes.dex */
public final class h implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f38739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f38740b;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final n f38741a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f38742b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f38743c;

        public a(n nVar, Map map, long j10) {
            this.f38741a = nVar;
            this.f38742b = map;
            this.f38743c = j10;
        }

        public final Map a() {
            return this.f38742b;
        }

        public final n b() {
            return this.f38741a;
        }

        public final long c() {
            return this.f38743c;
        }
    }

    public static final class b extends t {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ h f38744d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(long j10, h hVar) {
            super(j10);
            this.f38744d = hVar;
        }

        @Override // p313w3.t
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void b(d.b bVar, a aVar, a aVar2) {
            this.f38744d.f38739a.e(bVar, aVar.b(), aVar.a(), aVar.c());
        }

        @Override // p313w3.t
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public long j(d.b bVar, a aVar) {
            return aVar.c();
        }
    }

    public h(long j10, k kVar) {
        this.f38739a = kVar;
        this.f38740b = new b(j10, this);
    }

    @Override // p159l3.j
    public long a() {
        return this.f38740b.e();
    }

    @Override // p159l3.j
    public d.c b(d.b bVar) {
        a aVar = (a) this.f38740b.c(bVar);
        if (aVar != null) {
            return new d.c(aVar.b(), aVar.a());
        }
        return null;
    }

    @Override // p159l3.j
    public boolean c(d.b bVar) {
        return this.f38740b.h(bVar) != null;
    }

    @Override // p159l3.j
    public void clear() {
        this.f38740b.a();
    }

    @Override // p159l3.j
    public void d(long j10) {
        this.f38740b.k(j10);
    }

    @Override // p159l3.j
    public void e(d.b bVar, n nVar, Map map, long j10) {
        if (j10 <= g()) {
            this.f38740b.f(bVar, new a(nVar, map, j10));
        } else {
            this.f38740b.h(bVar);
            this.f38739a.e(bVar, nVar, map, j10);
        }
    }

    public long g() {
        return this.f38740b.d();
    }
}
