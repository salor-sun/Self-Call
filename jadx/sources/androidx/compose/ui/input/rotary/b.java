package androidx.compose.ui.input.rotary;

import androidx.compose.ui.e;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
final class b extends e.c implements p142k0.a {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private Function1 f21935E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private Function1 f21936F;

    public b(Function1 function1, Function1 function2) {
        this.f21935E = function1;
        this.f21936F = function2;
    }

    @Override // p142k0.a
    public boolean H(p142k0.b bVar) {
        Function1 function1 = this.f21935E;
        if (function1 != null) {
            return ((Boolean) function1.c(bVar)).booleanValue();
        }
        return false;
    }

    public final void M1(Function1 function1) {
        this.f21935E = function1;
    }

    public final void N1(Function1 function1) {
        this.f21936F = function1;
    }

    @Override // p142k0.a
    public boolean e1(p142k0.b bVar) {
        Function1 function1 = this.f21936F;
        if (function1 != null) {
            return ((Boolean) function1.c(bVar)).booleanValue();
        }
        return false;
    }
}
