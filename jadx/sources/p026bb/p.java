package p026bb;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class p implements InterfaceC1952j, Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f27355q;

    public p(int i10) {
        this.f27355q = i10;
    }

    @Override // p026bb.InterfaceC1952j
    public int p() {
        return this.f27355q;
    }

    public String toString() {
        String strL = E.l(this);
        n.f(strL, "renderLambdaToString(...)");
        return strL;
    }
}
