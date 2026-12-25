package O;

import G.C0854r1;
import G.InterfaceC0852q1;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class j implements InterfaceC0852q1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Set f11793q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final I.c f11794r = new I.c(new C0854r1[16], 0);

    public j(Set set) {
        this.f11793q = set;
    }

    @Override // G.InterfaceC0852q1
    public void a() {
        I.c cVar = this.f11794r;
        Object[] objArr = cVar.f7230q;
        int iO = cVar.o();
        for (int i10 = 0; i10 < iO; i10++) {
            InterfaceC0852q1 interfaceC0852q1B = ((C0854r1) objArr[i10]).b();
            this.f11793q.remove(interfaceC0852q1B);
            interfaceC0852q1B.a();
        }
    }

    public final I.c b() {
        return this.f11794r;
    }

    @Override // G.InterfaceC0852q1
    public void c() {
    }

    @Override // G.InterfaceC0852q1
    public void d() {
    }
}
