package N9;

import Ma.q;
import java.io.Serializable;
import p336xc.C3157o;
import p336xc.InterfaceC3153m;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f {

    static final class a implements p071f.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3153m f11612a;

        a(InterfaceC3153m interfaceC3153m) {
            this.f11612a = interfaceC3153m;
        }

        @Override // p071f.b
        public final void a(Object obj) {
            if (this.f11612a.b()) {
                this.f11612a.H(q.b(obj));
            }
        }
    }

    public final Object a(Serializable serializable, Qa.e eVar) {
        C3157o c3157o = new C3157o(Ra.b.c(eVar), 1);
        c3157o.D();
        b(serializable, new a(c3157o));
        Object objW = c3157o.w();
        if (objW == Ra.b.e()) {
            Sa.h.c(eVar);
        }
        return objW;
    }

    public abstract void b(Serializable serializable, p071f.b bVar);
}
