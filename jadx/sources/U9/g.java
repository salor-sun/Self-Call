package U9;

import p039ca.C1967b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private k f17450g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(String str, C1967b[] c1967bArr) {
        super(str, c1967bArr);
        p026bb.n.g(str, "name");
        p026bb.n.g(c1967bArr, "desiredArgsTypes");
        this.f17450g = m.DEFAULT;
    }

    protected final k m() {
        return this.f17450g;
    }

    public final g n(m mVar) {
        p026bb.n.g(mVar, "queue");
        this.f17450g = mVar;
        return this;
    }
}
