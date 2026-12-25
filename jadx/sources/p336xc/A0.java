package p336xc;

import Ma.D;
import Qa.e;
import Qa.i;
import Ra.b;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import p026bb.AbstractC1954l;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class A0 {

    /* synthetic */ class a extends AbstractC1954l implements Function1 {
        a(Object obj) {
            super(1, obj, B0.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0);
        }

        public final void J(Throwable th) {
            ((B0) this.f27342r).x(th);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            J((Throwable) obj);
            return D.f10906a;
        }
    }

    public static final InterfaceC3178z a(InterfaceC3173w0 interfaceC3173w0) {
        return new C3177y0(interfaceC3173w0);
    }

    public static /* synthetic */ InterfaceC3178z b(InterfaceC3173w0 interfaceC3173w0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            interfaceC3173w0 = null;
        }
        return AbstractC3179z0.a(interfaceC3173w0);
    }

    public static final void c(i iVar, CancellationException cancellationException) {
        InterfaceC3173w0 interfaceC3173w0 = (InterfaceC3173w0) iVar.m(InterfaceC3173w0.f45394o);
        if (interfaceC3173w0 != null) {
            interfaceC3173w0.j(cancellationException);
        }
    }

    public static final void d(InterfaceC3173w0 interfaceC3173w0, String str, Throwable th) {
        interfaceC3173w0.j(AbstractC3154m0.a(str, th));
    }

    public static /* synthetic */ void e(i iVar, CancellationException cancellationException, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cancellationException = null;
        }
        AbstractC3179z0.c(iVar, cancellationException);
    }

    public static /* synthetic */ void f(InterfaceC3173w0 interfaceC3173w0, String str, Throwable th, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            th = null;
        }
        AbstractC3179z0.d(interfaceC3173w0, str, th);
    }

    public static final Object g(InterfaceC3173w0 interfaceC3173w0, e eVar) {
        InterfaceC3173w0.a.a(interfaceC3173w0, null, 1, null);
        Object objN0 = interfaceC3173w0.N0(eVar);
        return objN0 == b.e() ? objN0 : D.f10906a;
    }

    public static final InterfaceC3136d0 h(InterfaceC3173w0 interfaceC3173w0, InterfaceC3136d0 interfaceC3136d0) {
        return m(interfaceC3173w0, false, new C3140f0(interfaceC3136d0), 1, null);
    }

    public static final void i(i iVar) {
        InterfaceC3173w0 interfaceC3173w0 = (InterfaceC3173w0) iVar.m(InterfaceC3173w0.f45394o);
        if (interfaceC3173w0 != null) {
            AbstractC3179z0.j(interfaceC3173w0);
        }
    }

    public static final void j(InterfaceC3173w0 interfaceC3173w0) {
        if (!interfaceC3173w0.b()) {
            throw interfaceC3173w0.J();
        }
    }

    public static final InterfaceC3173w0 k(i iVar) {
        InterfaceC3173w0 interfaceC3173w0 = (InterfaceC3173w0) iVar.m(InterfaceC3173w0.f45394o);
        if (interfaceC3173w0 != null) {
            return interfaceC3173w0;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + iVar).toString());
    }

    public static final InterfaceC3136d0 l(InterfaceC3173w0 interfaceC3173w0, boolean z10, B0 b10) {
        return interfaceC3173w0 instanceof C0 ? ((C0) interfaceC3173w0).n0(z10, b10) : interfaceC3173w0.E(b10.w(), z10, new a(b10));
    }

    public static /* synthetic */ InterfaceC3136d0 m(InterfaceC3173w0 interfaceC3173w0, boolean z10, B0 b10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return AbstractC3179z0.l(interfaceC3173w0, z10, b10);
    }

    public static final boolean n(i iVar) {
        InterfaceC3173w0 interfaceC3173w0 = (InterfaceC3173w0) iVar.m(InterfaceC3173w0.f45394o);
        if (interfaceC3173w0 != null) {
            return interfaceC3173w0.b();
        }
        return true;
    }
}
