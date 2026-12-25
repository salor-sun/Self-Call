package p336xc;

import Qa.i;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
final class Z0 implements i.b, i.c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Z0 f45336q = new Z0();

    private Z0() {
    }

    @Override // Qa.i
    public Object M0(Object obj, Function2 function2) {
        return i.b.a.a(this, obj, function2);
    }

    @Override // Qa.i
    public i R0(i iVar) {
        return i.b.a.d(this, iVar);
    }

    @Override // Qa.i.b, Qa.i
    public i.b m(i.c cVar) {
        return i.b.a.b(this, cVar);
    }

    @Override // Qa.i
    public i p0(i.c cVar) {
        return i.b.a.c(this, cVar);
    }

    @Override // Qa.i.b
    public i.c getKey() {
        return this;
    }
}
