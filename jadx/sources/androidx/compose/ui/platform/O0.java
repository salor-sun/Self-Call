package androidx.compose.ui.platform;

import G.InterfaceC0868w0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
final class O0 implements T.i {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InterfaceC0868w0 f22310q = G.T0.a(1.0f);

    @Override // T.i
    public float M() {
        return this.f22310q.a();
    }

    @Override // Qa.i
    public Object M0(Object obj, Function2 function2) {
        return T.i.a.a(this, obj, function2);
    }

    @Override // Qa.i
    public Qa.i R0(Qa.i iVar) {
        return T.i.a.d(this, iVar);
    }

    public void a(float f10) {
        this.f22310q.j(f10);
    }

    @Override // Qa.i.b, Qa.i
    public Qa.i.b m(Qa.i.c cVar) {
        return T.i.a.b(this, cVar);
    }

    @Override // Qa.i
    public Qa.i p0(Qa.i.c cVar) {
        return T.i.a.c(this, cVar);
    }
}
