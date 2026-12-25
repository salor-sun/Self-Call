package p170m0;

import G.AbstractC0867w;
import G.InterfaceC0838m;
import Ma.D;
import O.g;
import kotlin.jvm.functions.Function2;
import p026bb.p;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f39207a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Function2 f39208b = g.c(641200809, false, a.f39209r);

    static final class a extends p implements Function2 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final a f39209r = new a();

        a() {
            super(2);
        }

        public final void a(InterfaceC0838m interfaceC0838m, int i10) {
            if (!interfaceC0838m.p((i10 & 3) != 2, i10 & 1)) {
                interfaceC0838m.M();
                return;
            }
            if (AbstractC0867w.L()) {
                AbstractC0867w.U(641200809, i10, -1, "androidx.compose.ui.layout.ComposableSingletons$SubcomposeLayoutKt.lambda$641200809.<anonymous> (SubcomposeLayout.kt:623)");
            }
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
        return f39208b;
    }
}
