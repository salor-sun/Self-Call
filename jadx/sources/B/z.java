package B;

import kotlin.jvm.functions.Function1;
import p338y0.C3206d;
import p338y0.H0;

/* JADX INFO: loaded from: classes.dex */
final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3206d f935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C3206d f936b;

    public z(C3206d c3206d) {
        this.f935a = c3206d;
        this.f936b = c3206d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3206d.C0618d d(p026bb.z zVar, C3206d.C0618d c0618d, H0 h10, C3206d.C0618d c0618d2) {
        C3206d.C0618d c0618d3;
        C3206d.C0618d c0618d4;
        if (zVar.f27359q && (c0618d2.g() instanceof H0) && c0618d2.h() == c0618d.h() && c0618d2.f() == c0618d.f()) {
            c0618d3 = new C3206d.C0618d(h10 == null ? new H0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65535, null) : h10, c0618d2.h(), c0618d2.f());
            c0618d4 = c0618d2;
        } else {
            c0618d3 = c0618d2;
            c0618d4 = c0618d3;
        }
        zVar.f27359q = p026bb.n.c(c0618d, c0618d4);
        return c0618d3;
    }

    public final C3206d b() {
        return this.f936b;
    }

    public final void c(final C3206d.C0618d c0618d, final H0 h10) {
        final p026bb.z zVar = new p026bb.z();
        this.f936b = this.f935a.o(new Function1() { // from class: B.y
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return z.d(zVar, c0618d, h10, (C3206d.C0618d) obj);
            }
        });
    }
}
