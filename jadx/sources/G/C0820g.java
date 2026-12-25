package G;

import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: G.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0820g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0820g f5824a = new C0820g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Function2 f5825b = O.g.c(954879418, false, b.f5828q);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Function2 f5826c = O.g.c(1918065384, false, a.f5827q);

    /* JADX INFO: renamed from: G.g$a */
    static final class a implements Function2 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f5827q = new a();

        a() {
        }

        public final void a(InterfaceC0838m interfaceC0838m, int i10) {
            if (!interfaceC0838m.p((i10 & 3) != 2, i10 & 1)) {
                interfaceC0838m.M();
                return;
            }
            if (AbstractC0867w.L()) {
                AbstractC0867w.U(1918065384, i10, -1, "androidx.compose.runtime.ComposableSingletons$CompositionKt.lambda$1918065384.<anonymous> (Composition.kt:854)");
            }
            if (AbstractC0867w.L()) {
                AbstractC0867w.T();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((InterfaceC0838m) obj, ((Number) obj2).intValue());
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: renamed from: G.g$b */
    static final class b implements Function2 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f5828q = new b();

        b() {
        }

        public final void a(InterfaceC0838m interfaceC0838m, int i10) {
            if (!interfaceC0838m.p((i10 & 3) != 2, i10 & 1)) {
                interfaceC0838m.M();
                return;
            }
            if (AbstractC0867w.L()) {
                AbstractC0867w.U(954879418, i10, -1, "androidx.compose.runtime.ComposableSingletons$CompositionKt.lambda$954879418.<anonymous> (Composition.kt:620)");
            }
            if (AbstractC0867w.L()) {
                AbstractC0867w.T();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((InterfaceC0838m) obj, ((Number) obj2).intValue());
            return Ma.D.f10906a;
        }
    }

    public final Function2 a() {
        return f5826c;
    }

    public final Function2 b() {
        return f5825b;
    }
}
