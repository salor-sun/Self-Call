package G;

/* JADX INFO: renamed from: G.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0823h {
    public static final int a(InterfaceC0838m interfaceC0838m, int i10) {
        if (AbstractC0867w.L()) {
            AbstractC0867w.U(524444915, i10, -1, "androidx.compose.runtime.<get-currentCompositeKeyHash> (Composables.kt:241)");
        }
        int iS = interfaceC0838m.S();
        if (AbstractC0867w.L()) {
            AbstractC0867w.T();
        }
        return iS;
    }

    public static final long b(InterfaceC0838m interfaceC0838m, int i10) {
        if (AbstractC0867w.L()) {
            AbstractC0867w.U(-168259424, i10, -1, "androidx.compose.runtime.<get-currentCompositeKeyHashCode> (Composables.kt:257)");
        }
        long jO = interfaceC0838m.o();
        if (AbstractC0867w.L()) {
            AbstractC0867w.T();
        }
        return jO;
    }

    public static final Y0 c(InterfaceC0838m interfaceC0838m, int i10) {
        if (AbstractC0867w.L()) {
            AbstractC0867w.U(394957799, i10, -1, "androidx.compose.runtime.<get-currentRecomposeScope> (Composables.kt:205)");
        }
        Y0 y0Z = interfaceC0838m.z();
        if (y0Z == null) {
            throw new IllegalStateException("no recompose scope found");
        }
        interfaceC0838m.F(y0Z);
        if (AbstractC0867w.L()) {
            AbstractC0867w.T();
        }
        return y0Z;
    }

    public static final void d() {
        throw new IllegalStateException("Invalid applier");
    }

    public static final AbstractC0873y e(InterfaceC0838m interfaceC0838m, int i10) {
        if (AbstractC0867w.L()) {
            AbstractC0867w.U(-1165786124, i10, -1, "androidx.compose.runtime.rememberCompositionContext (Composables.kt:505)");
        }
        AbstractC0873y abstractC0873yT = interfaceC0838m.T();
        if (AbstractC0867w.L()) {
            AbstractC0867w.T();
        }
        return abstractC0873yT;
    }
}
