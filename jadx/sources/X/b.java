package X;

import androidx.compose.ui.e;
import kotlin.jvm.functions.Function1;
import p198o0.InterfaceC2711t;

/* JADX INFO: loaded from: classes.dex */
public final class b extends e.c implements InterfaceC2711t {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private Function1 f18406E;

    public b(Function1 function1) {
        this.f18406E = function1;
    }

    public final void M1(Function1 function1) {
        this.f18406E = function1;
    }

    @Override // p198o0.InterfaceC2711t
    public void o(p029c0.c cVar) {
        this.f18406E.c(cVar);
        cVar.g1();
    }
}
