package p221p9;

import Hc.C;
import Hc.x;
import Wc.InterfaceC1574i;
import Wc.K;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C f41363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f41364c;

    public b(C c10, c cVar) {
        n.g(c10, "requestBody");
        n.g(cVar, "progressListener");
        this.f41363b = c10;
        this.f41364c = cVar;
    }

    @Override // Hc.C
    public long a() {
        return this.f41363b.a();
    }

    @Override // Hc.C
    public x b() {
        return this.f41363b.b();
    }

    @Override // Hc.C
    public void f(InterfaceC1574i interfaceC1574i) {
        n.g(interfaceC1574i, "sink");
        InterfaceC1574i interfaceC1574iC = K.c(new d(interfaceC1574i, this, this.f41364c));
        this.f41363b.f(interfaceC1574iC);
        interfaceC1574iC.flush();
    }
}
