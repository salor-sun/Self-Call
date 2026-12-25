package Jb;

import p251rb.h0;
import p251rb.i0;

/* JADX INFO: loaded from: classes2.dex */
public final class y implements h0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Eb.D f8029b;

    public y(Eb.D d10) {
        p026bb.n.g(d10, "packageFragment");
        this.f8029b = d10;
    }

    @Override // p251rb.h0
    public i0 b() {
        i0 i0Var = i0.f42541a;
        p026bb.n.f(i0Var, "NO_SOURCE_FILE");
        return i0Var;
    }

    public String toString() {
        return this.f8029b + ": " + this.f8029b.V0().keySet();
    }
}
