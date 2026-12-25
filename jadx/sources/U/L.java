package U;

import Na.X;

/* JADX INFO: loaded from: classes.dex */
public abstract class L {
    public static final K a(String str) {
        return new C1481j(X.c(str));
    }

    public static final String[] b(K k10) {
        p026bb.n.e(k10, "null cannot be cast to non-null type androidx.compose.ui.autofill.AndroidContentType");
        return (String[]) ((C1481j) k10).a().toArray(new String[0]);
    }
}
