package p253s;

import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {
    public static final C2964m a(float f10) {
        return new C2964m(f10);
    }

    public static final C2965n b(float f10, float f11) {
        return new C2965n(f10, f11);
    }

    public static final C2966o c(float f10, float f11, float f12) {
        return new C2966o(f10, f11, f12);
    }

    public static final C2967p d(float f10, float f11, float f12, float f13) {
        return new C2967p(f10, f11, f12, f13);
    }

    public static final AbstractC2968q e(AbstractC2968q abstractC2968q) {
        AbstractC2968q abstractC2968qG = g(abstractC2968q);
        int iB = abstractC2968qG.b();
        for (int i10 = 0; i10 < iB; i10++) {
            abstractC2968qG.e(i10, abstractC2968q.a(i10));
        }
        return abstractC2968qG;
    }

    public static final void f(AbstractC2968q abstractC2968q, AbstractC2968q abstractC2968q2) {
        int iB = abstractC2968q.b();
        for (int i10 = 0; i10 < iB; i10++) {
            abstractC2968q.e(i10, abstractC2968q2.a(i10));
        }
    }

    public static final AbstractC2968q g(AbstractC2968q abstractC2968q) {
        AbstractC2968q abstractC2968qC = abstractC2968q.c();
        n.e(abstractC2968qC, "null cannot be cast to non-null type T of androidx.compose.animation.core.AnimationVectorsKt.newInstance");
        return abstractC2968qC;
    }
}
