package S;

import G.AbstractC0824h0;
import G.C0805b;
import G.D1;

/* JADX INFO: loaded from: classes.dex */
public final class y extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final D1 f15648b;

    public y(D1 d10) {
        this.f15648b = d10;
    }

    @Override // S.a
    public int d(C0805b c0805b) {
        D1 d10 = this.f15648b;
        return d10.f0(d10.C(c0805b));
    }

    @Override // S.a
    public AbstractC0824h0 g(C0805b c0805b) {
        D1 d10 = this.f15648b;
        return d10.b1(d10.C(c0805b));
    }
}
