package Ib;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
class M implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f7634q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final String f7635r;

    public M(String str, String str2) {
        this.f7634q = str;
        this.f7635r = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return f0.E(this.f7634q, this.f7635r, (n0.a.C0112a) obj);
    }
}
