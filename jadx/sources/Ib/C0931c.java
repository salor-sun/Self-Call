package Ib;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: Ib.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0931c implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AbstractC0932d f7654q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final p182mc.r f7655r;

    public C0931c(AbstractC0932d abstractC0932d, p182mc.r rVar) {
        this.f7654q = abstractC0932d;
        this.f7655r = rVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return AbstractC0932d.I(this.f7654q, this.f7655r, (AbstractC0932d.a) obj);
    }
}
