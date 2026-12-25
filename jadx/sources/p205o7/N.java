package p205o7;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import java.util.Set;
import p177m7.C2661a;
import p191n7.a;
import p191n7.f;
import p219p7.AbstractC2807n;
import p219p7.C2797d;
import p219p7.H;
import p345y7.e;
import p359z7.d;
import p359z7.l;

/* JADX INFO: loaded from: classes2.dex */
public final class N extends d implements f.a, f.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final a.AbstractC0527a f40561i = p345y7.d.f45753c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f40562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f40563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a.AbstractC0527a f40564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f40565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C2797d f40566f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private e f40567g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private M f40568h;

    public N(Context context, Handler handler, C2797d c2797d) {
        a.AbstractC0527a abstractC0527a = f40561i;
        this.f40562b = context;
        this.f40563c = handler;
        this.f40566f = (C2797d) AbstractC2807n.g(c2797d, "ClientSettings must not be null");
        this.f40565e = c2797d.e();
        this.f40564d = abstractC0527a;
    }

    static /* bridge */ /* synthetic */ void q2(N n10, l lVar) {
        C2661a c2661aA = lVar.a();
        if (c2661aA.f()) {
            H h10 = (H) AbstractC2807n.f(lVar.b());
            C2661a c2661aA2 = h10.a();
            if (!c2661aA2.f()) {
                String strValueOf = String.valueOf(c2661aA2);
                Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(strValueOf), new Exception());
                n10.f40568h.b(c2661aA2);
                n10.f40567g.f();
                return;
            }
            n10.f40568h.a(h10.b(), n10.f40565e);
        } else {
            n10.f40568h.b(c2661aA);
        }
        n10.f40567g.f();
    }

    @Override // p359z7.f
    public final void W1(l lVar) {
        this.f40563c.post(new L(this, lVar));
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [n7.a$f, y7.e] */
    public final void r2(M m10) {
        e eVar = this.f40567g;
        if (eVar != null) {
            eVar.f();
        }
        this.f40566f.i(Integer.valueOf(System.identityHashCode(this)));
        a.AbstractC0527a abstractC0527a = this.f40564d;
        Context context = this.f40562b;
        Handler handler = this.f40563c;
        C2797d c2797d = this.f40566f;
        this.f40567g = abstractC0527a.a(context, handler.getLooper(), c2797d, c2797d.f(), this, this);
        this.f40568h = m10;
        Set set = this.f40565e;
        if (set == null || set.isEmpty()) {
            this.f40563c.post(new K(this));
        } else {
            this.f40567g.j();
        }
    }

    public final void s2() {
        e eVar = this.f40567g;
        if (eVar != null) {
            eVar.f();
        }
    }

    @Override // p205o7.InterfaceC2721d
    public final void t(Bundle bundle) {
        this.f40567g.b(this);
    }

    @Override // p205o7.InterfaceC2721d
    public final void x(int i10) {
        this.f40568h.d(i10);
    }

    @Override // p205o7.InterfaceC2728k
    public final void z(C2661a c2661a) {
        this.f40568h.b(c2661a);
    }
}
