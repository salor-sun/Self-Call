package X9;

import U9.r;

/* JADX INFO: loaded from: classes2.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f18671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private r f18672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private r f18673c;

    public m(String str) {
        p026bb.n.g(str, "name");
        this.f18671a = str;
    }

    public final l a() {
        return new l(this.f18671a, this.f18672b, this.f18673c);
    }

    public final void b(r rVar) {
        this.f18672b = rVar;
    }

    public final void c(r rVar) {
        this.f18673c = rVar;
    }
}
