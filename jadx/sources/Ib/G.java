package Ib;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
class G implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f7626q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final String f7627r;

    public G(String str, String str2) {
        this.f7626q = str;
        this.f7627r = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return f0.z(this.f7626q, this.f7627r, (n0.a.C0112a) obj);
    }
}
