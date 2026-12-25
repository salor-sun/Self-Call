package androidx.compose.ui.layout;

import androidx.core.view.D0;
import p225q.AbstractC2869n;
import p225q.F;

/* JADX INFO: loaded from: classes.dex */
public abstract class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC2869n f21940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final z[] f21941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final F f21942c;

    static {
        F f10 = new F(8);
        int iG = D0.n.g();
        z.a aVar = z.f22078a;
        f10.q(iG, aVar.f());
        f10.q(D0.n.f(), aVar.e());
        f10.q(D0.n.a(), aVar.a());
        f10.q(D0.n.c(), aVar.c());
        f10.q(D0.n.i(), aVar.g());
        f10.q(D0.n.e(), aVar.d());
        f10.q(D0.n.j(), aVar.h());
        f21940a = f10;
        f21941b = new z[]{aVar.f(), aVar.e(), aVar.a(), aVar.h(), aVar.g(), aVar.d(), aVar.c(), aVar.i(), aVar.b()};
        F f11 = new F(7);
        f11.q(D0.n.g(), aVar.f());
        f11.q(D0.n.f(), aVar.e());
        f11.q(D0.n.a(), aVar.a());
        f11.q(D0.n.i(), aVar.g());
        f11.q(D0.n.j(), aVar.h());
        f11.q(D0.n.e(), aVar.d());
        f11.q(D0.n.c(), aVar.c());
        f21942c = f11;
    }

    public static final androidx.compose.ui.e e(androidx.compose.ui.e eVar, f fVar) {
        return eVar.c(new RulerProviderModifierElement(fVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(p170m0.y yVar, o oVar, long j10, int i10, int i11) {
        if (p170m0.A.b(j10, p170m0.B.a())) {
            return;
        }
        yVar.o0(oVar.a(), (int) ((j10 >>> 48) & 65535));
        yVar.o0(oVar.b(), (int) ((j10 >>> 32) & 65535));
        yVar.o0(oVar.c(), i10 - ((int) ((j10 >>> 16) & 65535)));
        yVar.o0(oVar.d(), i11 - ((int) (j10 & 65535)));
    }
}
