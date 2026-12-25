package Ib;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: Ib.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0930b implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final r0 f7651q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final C0936h[] f7652r;

    public C0930b(r0 r0Var, C0936h[] c0936hArr) {
        this.f7651q = r0Var;
        this.f7652r = c0936hArr;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return AbstractC0932d.e(this.f7651q, this.f7652r, ((Number) obj).intValue());
    }
}
