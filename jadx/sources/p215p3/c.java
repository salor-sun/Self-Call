package p215p3;

import Hc.InterfaceC0921e;
import Hc.InterfaceC0922f;
import Ma.D;
import Ma.q;
import Ma.r;
import java.io.IOException;
import kotlin.jvm.functions.Function1;
import p336xc.InterfaceC3153m;

/* JADX INFO: loaded from: classes.dex */
final class c implements InterfaceC0922f, Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InterfaceC0921e f41057q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final InterfaceC3153m f41058r;

    public c(InterfaceC0921e interfaceC0921e, InterfaceC3153m interfaceC3153m) {
        this.f41057q = interfaceC0921e;
        this.f41058r = interfaceC3153m;
    }

    public void a(Throwable th) {
        try {
            this.f41057q.cancel();
        } catch (Throwable unused) {
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object c(Object obj) {
        a((Throwable) obj);
        return D.f10906a;
    }

    @Override // Hc.InterfaceC0922f
    public void e(InterfaceC0921e interfaceC0921e, IOException iOException) {
        if (interfaceC0921e.J()) {
            return;
        }
        InterfaceC3153m interfaceC3153m = this.f41058r;
        q.a aVar = q.f10928r;
        interfaceC3153m.H(q.b(r.a(iOException)));
    }

    @Override // Hc.InterfaceC0922f
    public void m(InterfaceC0921e interfaceC0921e, Hc.D d10) {
        this.f41058r.H(q.b(d10));
    }
}
