package G;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
final class W implements InterfaceC0852q1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Function1 f5754q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private X f5755r;

    public W(Function1 function1) {
        this.f5754q = function1;
    }

    @Override // G.InterfaceC0852q1
    public void a() {
        this.f5755r = (X) this.f5754q.c(AbstractC0806b0.f5796a);
    }

    @Override // G.InterfaceC0852q1
    public void d() {
        X x10 = this.f5755r;
        if (x10 != null) {
            x10.a();
        }
        this.f5755r = null;
    }

    @Override // G.InterfaceC0852q1
    public void c() {
    }
}
