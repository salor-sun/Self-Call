package G;

/* JADX INFO: loaded from: classes.dex */
public abstract class J {
    public static final boolean a(R0 r10, D d10) {
        p026bb.n.e(d10, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        return r10.containsKey(d10);
    }

    public static final Object b(R0 r10, D d10) {
        p026bb.n.e(d10, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        Object objA = r10.get(d10);
        if (objA == null) {
            objA = d10.a();
        }
        return ((h2) objA).a(r10);
    }

    public static final R0 c(X0[] x0Arr, R0 r10, R0 r11) {
        O.k.a aVarA = O.l.a().builder();
        for (X0 x10 : x0Arr) {
            D dB = x10.b();
            p026bb.n.e(dB, "null cannot be cast to non-null type androidx.compose.runtime.ProvidableCompositionLocal<kotlin.Any?>");
            W0 w10 = (W0) dB;
            if (x10.a() || !a(r10, w10)) {
                h2 h2Var = (h2) r11.get(w10);
                p026bb.n.e(x10, "null cannot be cast to non-null type androidx.compose.runtime.ProvidedValue<kotlin.Any?>");
                aVarA.put(w10, w10.b(x10, h2Var));
            }
        }
        return aVarA.build();
    }

    public static /* synthetic */ R0 d(X0[] x0Arr, R0 r10, R0 r11, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            r11 = O.l.a();
        }
        return c(x0Arr, r10, r11);
    }
}
