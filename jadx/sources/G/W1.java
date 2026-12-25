package G;

/* JADX INFO: loaded from: classes.dex */
abstract /* synthetic */ class W1 {
    public static final Q.F a() {
        return new Q.F();
    }

    public static final Q.H b() {
        return new Q.H();
    }

    public static final InterfaceC0877z0 c(Object obj, P1 p10) {
        return X1.a(obj, p10);
    }

    public static /* synthetic */ InterfaceC0877z0 d(Object obj, P1 p10, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            p10 = Q1.k();
        }
        return Q1.e(obj, p10);
    }

    public static final c2 e(Object obj, InterfaceC0838m interfaceC0838m, int i10) {
        if (AbstractC0867w.L()) {
            AbstractC0867w.U(-1058319986, i10, -1, "androidx.compose.runtime.rememberUpdatedState (SnapshotState.kt:335)");
        }
        Object objC = interfaceC0838m.C();
        if (objC == InterfaceC0838m.f5942a.a()) {
            objC = d(obj, null, 2, null);
            interfaceC0838m.u(objC);
        }
        InterfaceC0877z0 interfaceC0877z0 = (InterfaceC0877z0) objC;
        interfaceC0877z0.setValue(obj);
        if (AbstractC0867w.L()) {
            AbstractC0867w.T();
        }
        return interfaceC0877z0;
    }
}
