package J0;

import E.Z;
import G.AbstractC0867w;
import G.InterfaceC0838m;
import Ma.D;
import O.g;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f7755a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Function2 f7756b = g.c(-426398407, false, a.f7757q);

    static final class a implements Function2 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f7757q = new a();

        a() {
        }

        public final void a(InterfaceC0838m interfaceC0838m, int i10) {
            if (!interfaceC0838m.p((i10 & 3) != 2, i10 & 1)) {
                interfaceC0838m.M();
                return;
            }
            if (AbstractC0867w.L()) {
                AbstractC0867w.U(-426398407, i10, -1, "androidx.compose.ui.tooling.ComposableSingletons$PreviewActivity_androidKt.lambda$-426398407.<anonymous> (PreviewActivity.android.kt:118)");
            }
            Z.c("Next", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, interfaceC0838m, 6, 0, 65534);
            if (AbstractC0867w.L()) {
                AbstractC0867w.T();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((InterfaceC0838m) obj, ((Number) obj2).intValue());
            return D.f10906a;
        }
    }

    public final Function2 a() {
        return f7756b;
    }
}
