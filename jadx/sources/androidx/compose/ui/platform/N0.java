package androidx.compose.ui.platform;

import G.InterfaceC0877z0;
import G.W1;

/* JADX INFO: loaded from: classes.dex */
public final class N0 implements h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private p012ab.a f22306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private InterfaceC0877z0 f22307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC0877z0 f22308c = W1.d(Boolean.FALSE, null, 2, null);

    public void b(int i10) {
        i1.f22422a.a().setValue(p114i0.K.a(i10));
    }

    public final void c(p012ab.a aVar) {
        if (this.f22307b == null) {
            this.f22306a = aVar;
        }
    }

    public void d(boolean z10) {
        this.f22308c.setValue(Boolean.valueOf(z10));
    }
}
