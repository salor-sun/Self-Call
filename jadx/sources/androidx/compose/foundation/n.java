package androidx.compose.foundation;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {
    public static final androidx.compose.ui.e a(androidx.compose.ui.e eVar, p309w.k kVar, boolean z10) {
        return eVar.c(z10 ? new HoverableElement(kVar) : androidx.compose.ui.e.f21722a);
    }

    public static /* synthetic */ androidx.compose.ui.e b(androidx.compose.ui.e eVar, p309w.k kVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return a(eVar, kVar, z10);
    }
}
