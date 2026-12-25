package Ib;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
class D implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f7620q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final String f7621r;

    public D(String str, String str2) {
        this.f7620q = str;
        this.f7621r = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return f0.w(this.f7620q, this.f7621r, (n0.a.C0112a) obj);
    }
}
