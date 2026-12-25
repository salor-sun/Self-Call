package Eb;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: Eb.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0789t implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C0795z f4771q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Db.k f4772r;

    public C0789t(C0795z c0795z, Db.k kVar) {
        this.f4771q = c0795z;
        this.f4772r = kVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return C0795z.i1(this.f4771q, this.f4772r, (Qb.f) obj);
    }
}
