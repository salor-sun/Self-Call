package A4;

import V4.j;

/* JADX INFO: loaded from: classes.dex */
public class a extends p231q5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p230q4.b f151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f152b;

    public a(p230q4.b bVar, j jVar) {
        this.f151a = bVar;
        this.f152b = jVar;
    }

    @Override // p231q5.e
    public void a(p287u5.b bVar, String str, boolean z10) {
        this.f152b.J(this.f151a.now());
        this.f152b.I(bVar);
        this.f152b.P(str);
        this.f152b.O(z10);
    }

    @Override // p231q5.e
    public void e(p287u5.b bVar, Object obj, String str, boolean z10) {
        this.f152b.K(this.f151a.now());
        this.f152b.I(bVar);
        this.f152b.y(obj);
        this.f152b.P(str);
        this.f152b.O(z10);
    }

    @Override // p231q5.e
    public void g(p287u5.b bVar, String str, Throwable th, boolean z10) {
        this.f152b.J(this.f151a.now());
        this.f152b.I(bVar);
        this.f152b.P(str);
        this.f152b.O(z10);
    }

    @Override // p231q5.e
    public void k(String str) {
        this.f152b.J(this.f151a.now());
        this.f152b.P(str);
    }
}
