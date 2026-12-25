package Ub;

import p126ic.v0;
import p251rb.InterfaceC2927a;

/* JADX INFO: loaded from: classes2.dex */
class e implements jc.e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f17484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC2927a f17485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC2927a f17486c;

    public e(boolean z10, InterfaceC2927a interfaceC2927a, InterfaceC2927a interfaceC2927a2) {
        this.f17484a = z10;
        this.f17485b = interfaceC2927a;
        this.f17486c = interfaceC2927a2;
    }

    @Override // jc.e.a
    public boolean a(v0 v0Var, v0 v0Var2) {
        return g.h(this.f17484a, this.f17485b, this.f17486c, v0Var, v0Var2);
    }
}
