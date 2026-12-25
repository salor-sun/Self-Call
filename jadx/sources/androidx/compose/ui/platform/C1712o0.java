package androidx.compose.ui.platform;

import G.AbstractC0867w;
import G.InterfaceC0838m;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.compose.ui.platform.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1712o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1712o0 f22489a = new C1712o0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Function2 f22490b = O.g.c(-1759434350, false, a.f22491r);

    /* JADX INFO: renamed from: androidx.compose.ui.platform.o0$a */
    static final class a extends p026bb.p implements Function2 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final a f22491r = new a();

        a() {
            super(2);
        }

        public final void a(InterfaceC0838m interfaceC0838m, int i10) {
            if (!interfaceC0838m.p((i10 & 3) != 2, i10 & 1)) {
                interfaceC0838m.M();
                return;
            }
            if (AbstractC0867w.L()) {
                AbstractC0867w.U(-1759434350, i10, -1, "androidx.compose.ui.platform.ComposableSingletons$Wrapper_androidKt.lambda$-1759434350.<anonymous> (Wrapper.android.kt:110)");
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
        return f22490b;
    }
}
