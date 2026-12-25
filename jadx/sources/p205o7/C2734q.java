package p205o7;

import android.app.Activity;
import p177m7.C2661a;
import p177m7.i;
import p219p7.AbstractC2807n;
import p225q.C2857b;

/* JADX INFO: renamed from: o7.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2734q extends Y {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final C2857b f40636v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final C2722e f40637w;

    C2734q(InterfaceC2725h interfaceC2725h, C2722e c2722e, i iVar) {
        super(interfaceC2725h, iVar);
        this.f40636v = new C2857b();
        this.f40637w = c2722e;
        this.f40624q.t("ConnectionlessLifecycleHelper", this);
    }

    public static void u(Activity activity, C2722e c2722e, C2719b c2719b) {
        InterfaceC2725h interfaceC2725hC = AbstractC2724g.c(activity);
        C2734q c2734q = (C2734q) interfaceC2725hC.d("ConnectionlessLifecycleHelper", C2734q.class);
        if (c2734q == null) {
            c2734q = new C2734q(interfaceC2725hC, c2722e, i.k());
        }
        AbstractC2807n.g(c2719b, "ApiKey cannot be null");
        c2734q.f40636v.add(c2719b);
        c2722e.a(c2734q);
    }

    private final void v() {
        if (this.f40636v.isEmpty()) {
            return;
        }
        this.f40637w.a(this);
    }

    @Override // p205o7.AbstractC2724g
    public final void h() {
        super.h();
        v();
    }

    @Override // p205o7.Y, p205o7.AbstractC2724g
    public final void j() {
        super.j();
        v();
    }

    @Override // p205o7.Y, p205o7.AbstractC2724g
    public final void k() {
        super.k();
        this.f40637w.b(this);
    }

    @Override // p205o7.Y
    protected final void m(C2661a c2661a, int i10) {
        this.f40637w.B(c2661a, i10);
    }

    @Override // p205o7.Y
    protected final void n() {
        this.f40637w.C();
    }

    final C2857b t() {
        return this.f40636v;
    }
}
