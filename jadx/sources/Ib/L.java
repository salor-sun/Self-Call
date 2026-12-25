package Ib;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
class L implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f7632q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final String f7633r;

    public L(String str, String str2) {
        this.f7632q = str;
        this.f7633r = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return f0.D(this.f7632q, this.f7633r, (n0.a.C0112a) obj);
    }
}
