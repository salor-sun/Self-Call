package p253s;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
final class W implements V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Function1 f42647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f42648b;

    public W(Function1 function1, Function1 function2) {
        this.f42647a = function1;
        this.f42648b = function2;
    }

    @Override // p253s.V
    public Function1 a() {
        return this.f42647a;
    }

    @Override // p253s.V
    public Function1 b() {
        return this.f42648b;
    }
}
