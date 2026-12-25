package Ib;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
class E implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f7622q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final String f7623r;

    public E(String str, String str2) {
        this.f7622q = str;
        this.f7623r = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return f0.x(this.f7622q, this.f7623r, (n0.a.C0112a) obj);
    }
}
