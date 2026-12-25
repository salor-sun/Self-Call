package p070ec;

import Qb.c;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: ec.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C2360b implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AbstractC2361c f34714q;

    public C2360b(AbstractC2361c abstractC2361c) {
        this.f34714q = abstractC2361c;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return AbstractC2361c.f(this.f34714q, (c) obj);
    }
}
