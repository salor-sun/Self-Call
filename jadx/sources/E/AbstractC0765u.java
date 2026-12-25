package E;

import p253s.AbstractC2975y;
import p253s.C2953b;
import p253s.C2972v;
import p253s.InterfaceC2960i;

/* JADX INFO: renamed from: E.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0765u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p253s.U f4403a = new p253s.U(120, 0, AbstractC2975y.c(), 2, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p253s.U f4404b = new p253s.U(150, 0, new C2972v(0.4f, 0.0f, 0.6f, 1.0f), 2, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final p253s.U f4405c = new p253s.U(120, 0, new C2972v(0.4f, 0.0f, 0.6f, 1.0f), 2, null);

    public static final Object c(C2953b c2953b, float f10, p309w.h hVar, p309w.h hVar2, Qa.e eVar) {
        InterfaceC2960i interfaceC2960iB;
        if (hVar2 != null) {
            interfaceC2960iB = C0764t.f4402a.a(hVar2);
        } else {
            interfaceC2960iB = hVar != null ? C0764t.f4402a.b(hVar) : null;
        }
        InterfaceC2960i interfaceC2960i = interfaceC2960iB;
        if (interfaceC2960i != null) {
            Object objF = C2953b.f(c2953b, K0.h.f(f10), interfaceC2960i, null, null, eVar, 12, null);
            return objF == Ra.b.e() ? objF : Ma.D.f10906a;
        }
        Object objS = c2953b.s(K0.h.f(f10), eVar);
        return objS == Ra.b.e() ? objS : Ma.D.f10906a;
    }
}
