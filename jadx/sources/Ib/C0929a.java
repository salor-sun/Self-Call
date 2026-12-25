package Ib;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: Ib.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0929a implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AbstractC0932d f7648q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final AbstractC0932d.a f7649r;

    public C0929a(AbstractC0932d abstractC0932d, AbstractC0932d.a aVar) {
        this.f7648q = abstractC0932d;
        this.f7649r = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return Boolean.valueOf(AbstractC0932d.i(this.f7648q, this.f7649r, obj));
    }
}
