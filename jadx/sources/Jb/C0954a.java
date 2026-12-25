package Jb;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: Jb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0954a implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AbstractC0957d f7941q;

    public C0954a(AbstractC0957d abstractC0957d) {
        this.f7941q = abstractC0957d;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return AbstractC0957d.L(this.f7941q, (x) obj);
    }
}
