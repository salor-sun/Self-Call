package p224pc;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
class y implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final z f41633q;

    public y(z zVar) {
        this.f41633q = zVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return Integer.valueOf(z.g(this.f41633q, (String) obj));
    }
}
