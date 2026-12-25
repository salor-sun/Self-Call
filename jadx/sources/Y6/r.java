package Y6;

/* JADX INFO: loaded from: classes2.dex */
final class r implements W6.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f18971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f18972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final W6.b f18973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final W6.e f18974d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s f18975e;

    r(o oVar, String str, W6.b bVar, W6.e eVar, s sVar) {
        this.f18971a = oVar;
        this.f18972b = str;
        this.f18973c = bVar;
        this.f18974d = eVar;
        this.f18975e = sVar;
    }

    public static /* synthetic */ void b(Exception exc) {
    }

    @Override // W6.f
    public void a(W6.c cVar) {
        c(cVar, new W6.h() { // from class: Y6.q
            @Override // W6.h
            public final void a(Exception exc) {
                r.b(exc);
            }
        });
    }

    public void c(W6.c cVar, W6.h hVar) {
        this.f18975e.a(n.a().e(this.f18971a).c(cVar).f(this.f18972b).d(this.f18974d).b(this.f18973c).a(), hVar);
    }
}
