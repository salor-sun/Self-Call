package p221p9;

import Hc.C;
import Wc.AbstractC1582q;
import Wc.C1573h;
import Wc.Y;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
final class d extends AbstractC1582q {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final C f41365r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final c f41366s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f41367t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Y y10, C c10, c cVar) {
        super(y10);
        n.g(y10, "sink");
        n.g(c10, "requestBody");
        n.g(cVar, "progressListener");
        this.f41365r = c10;
        this.f41366s = cVar;
    }

    @Override // Wc.AbstractC1582q, Wc.Y
    public void C(C1573h c1573h, long j10) {
        n.g(c1573h, "source");
        super.C(c1573h, j10);
        long j11 = this.f41367t + j10;
        this.f41367t = j11;
        this.f41366s.a(j11, this.f41365r.a());
    }
}
