package p126ic;

import p012ab.a;
import p182mc.j;
import p182mc.r;

/* JADX INFO: renamed from: ic.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C2533f implements a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final u0 f37865q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final r f37866r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final j f37867s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final j f37868t;

    public C2533f(u0 u0Var, r rVar, j jVar, j jVar2) {
        this.f37865q = u0Var;
        this.f37866r = rVar;
        this.f37867s = jVar;
        this.f37868t = jVar2;
    }

    @Override // p012ab.a
    public Object invoke() {
        return Boolean.valueOf(C2535g.y(this.f37865q, this.f37866r, this.f37867s, this.f37868t));
    }
}
