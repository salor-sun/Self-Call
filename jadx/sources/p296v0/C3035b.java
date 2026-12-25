package p296v0;

import androidx.compose.ui.e;
import kotlin.jvm.functions.Function1;
import p198o0.x0;

/* JADX INFO: renamed from: v0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3035b extends e.c implements x0 {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f44387E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f44388F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private Function1 f44389G;

    public C3035b(boolean z10, boolean z11, Function1 function1) {
        this.f44387E = z10;
        this.f44388F = z11;
        this.f44389G = function1;
    }

    public final void M1(boolean z10) {
        this.f44387E = z10;
    }

    public final void N1(Function1 function1) {
        this.f44389G = function1;
    }

    @Override // p198o0.x0
    public void P(C c10) {
        this.f44389G.c(c10);
    }

    @Override // p198o0.x0
    public boolean S() {
        return this.f44388F;
    }

    @Override // p198o0.x0
    public boolean d1() {
        return this.f44387E;
    }
}
