package Ib;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
class F implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f7624q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final String f7625r;

    public F(String str, String str2) {
        this.f7624q = str;
        this.f7625r = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return f0.y(this.f7624q, this.f7625r, (n0.a.C0112a) obj);
    }
}
