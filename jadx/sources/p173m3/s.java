package p173m3;

import Ma.AbstractC1151c;
import Ma.D;
import Qa.e;
import Sa.b;
import Wc.AbstractC1580o;
import Wc.InterfaceC1574i;
import Wc.InterfaceC1575j;
import Wc.K;
import Wc.Q;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
final class s implements r {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InterfaceC1575j f39307q;

    private /* synthetic */ s(InterfaceC1575j interfaceC1575j) {
        this.f39307q = interfaceC1575j;
    }

    public static final /* synthetic */ s a(InterfaceC1575j interfaceC1575j) {
        return new s(interfaceC1575j);
    }

    public static void b(InterfaceC1575j interfaceC1575j) {
        interfaceC1575j.close();
    }

    public static boolean j(InterfaceC1575j interfaceC1575j, Object obj) {
        return (obj instanceof s) && n.c(interfaceC1575j, ((s) obj).s());
    }

    public static int m(InterfaceC1575j interfaceC1575j) {
        return interfaceC1575j.hashCode();
    }

    public static String o(InterfaceC1575j interfaceC1575j) {
        return "SourceResponseBody(source=" + interfaceC1575j + ')';
    }

    public static Object u(InterfaceC1575j interfaceC1575j, InterfaceC1574i interfaceC1574i, e eVar) {
        interfaceC1575j.m0(interfaceC1574i);
        return D.f10906a;
    }

    public static Object z(InterfaceC1575j interfaceC1575j, AbstractC1580o abstractC1580o, Q q10, e eVar) throws Throwable {
        InterfaceC1574i interfaceC1574iC = K.c(abstractC1580o.p(q10, false));
        try {
            b.d(interfaceC1575j.m0(interfaceC1574iC));
            if (interfaceC1574iC != null) {
                try {
                    interfaceC1574iC.close();
                } catch (Throwable th) {
                    th = th;
                }
            }
            th = null;
        } catch (Throwable th2) {
            th = th2;
            if (interfaceC1574iC != null) {
                try {
                    interfaceC1574iC.close();
                } catch (Throwable th3) {
                    AbstractC1151c.a(th, th3);
                }
            }
        }
        if (th == null) {
            return D.f10906a;
        }
        throw th;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        b(this.f39307q);
    }

    public boolean equals(Object obj) {
        return j(this.f39307q, obj);
    }

    public int hashCode() {
        return m(this.f39307q);
    }

    @Override // p173m3.r
    public Object n0(AbstractC1580o abstractC1580o, Q q10, e eVar) {
        return z(this.f39307q, abstractC1580o, q10, eVar);
    }

    public final /* synthetic */ InterfaceC1575j s() {
        return this.f39307q;
    }

    public String toString() {
        return o(this.f39307q);
    }

    @Override // p173m3.r
    public Object y0(InterfaceC1574i interfaceC1574i, e eVar) {
        return u(this.f39307q, interfaceC1574i, eVar);
    }

    public static InterfaceC1575j e(InterfaceC1575j interfaceC1575j) {
        return interfaceC1575j;
    }
}
