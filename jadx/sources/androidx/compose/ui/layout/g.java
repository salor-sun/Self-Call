package androidx.compose.ui.layout;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static final Object a(p170m0.r rVar) {
        Object objB = rVar.b();
        p170m0.l lVar = objB instanceof p170m0.l ? (p170m0.l) objB : null;
        if (lVar != null) {
            return lVar.x0();
        }
        return null;
    }

    public static final androidx.compose.ui.e b(androidx.compose.ui.e eVar, Object obj) {
        return eVar.c(new LayoutIdElement(obj));
    }
}
