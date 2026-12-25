package G;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
final class B0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p225q.O f5625a = I.b.e(null, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p225q.O f5626b = I.b.e(null, 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(C0865v0 c0865v0, C0 c10) {
        return p026bb.n.c(c10.a(), c0865v0);
    }

    public final void b() {
        I.b.c(this.f5625a);
        I.b.c(this.f5626b);
    }

    public final boolean c(AbstractC0859t0 abstractC0859t0) {
        return I.b.f(this.f5625a, abstractC0859t0);
    }

    public final C0 d(AbstractC0859t0 abstractC0859t0) {
        C0 c10 = (C0) I.b.l(this.f5625a, abstractC0859t0);
        if (I.b.i(this.f5625a)) {
            I.b.c(this.f5626b);
        }
        return c10;
    }

    public final void e(final C0865v0 c0865v0) {
        Object objE = this.f5626b.e(c0865v0);
        if (objE != null) {
            if (!(objE instanceof p225q.L)) {
                p026bb.n.e(objE, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
                android.support.v4.media.session.b.a(objE);
                I.b.m(this.f5625a, null, new Function1() { // from class: G.A0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object c(Object obj) {
                        return Boolean.valueOf(B0.f(c0865v0, (C0) obj));
                    }
                });
                return;
            }
            p225q.U u10 = (p225q.U) objE;
            Object[] objArr = u10.f41685a;
            int i10 = u10.f41686b;
            for (int i11 = 0; i11 < i10; i11++) {
                Object obj = objArr[i11];
                p026bb.n.e(obj, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
                android.support.v4.media.session.b.a(obj);
                I.b.m(this.f5625a, null, new Function1() { // from class: G.A0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object c(Object obj2) {
                        return Boolean.valueOf(B0.f(c0865v0, (C0) obj2));
                    }
                });
            }
        }
    }
}
