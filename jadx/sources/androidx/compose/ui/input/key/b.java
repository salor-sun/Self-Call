package androidx.compose.ui.input.key;

import android.view.KeyEvent;
import androidx.compose.ui.e;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
final class b extends e.c implements p100h0.e {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private Function1 f21925E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private Function1 f21926F;

    public b(Function1 function1, Function1 function2) {
        this.f21925E = function1;
        this.f21926F = function2;
    }

    @Override // p100h0.e
    public boolean E0(KeyEvent keyEvent) {
        Function1 function1 = this.f21925E;
        if (function1 != null) {
            return ((Boolean) function1.c(p100h0.b.a(keyEvent))).booleanValue();
        }
        return false;
    }

    public final void M1(Function1 function1) {
        this.f21925E = function1;
    }

    public final void N1(Function1 function1) {
        this.f21926F = function1;
    }

    @Override // p100h0.e
    public boolean s0(KeyEvent keyEvent) {
        Function1 function1 = this.f21926F;
        if (function1 != null) {
            return ((Boolean) function1.c(p100h0.b.a(keyEvent))).booleanValue();
        }
        return false;
    }
}
