package Sa;

import p026bb.E;
import p026bb.InterfaceC1952j;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class k extends j implements InterfaceC1952j {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f16263r;

    public k(int i10, Qa.e eVar) {
        super(eVar);
        this.f16263r = i10;
    }

    @Override // p026bb.InterfaceC1952j
    public int p() {
        return this.f16263r;
    }

    @Override // Sa.a
    public String toString() {
        if (n() != null) {
            return super.toString();
        }
        String strK = E.k(this);
        n.f(strK, "renderLambdaToString(...)");
        return strK;
    }
}
