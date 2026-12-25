package p336xc;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: xc.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C3171v0 extends B0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Function1 f45393u;

    public C3171v0(Function1 function1) {
        this.f45393u = function1;
    }

    @Override // p336xc.B0
    public boolean w() {
        return false;
    }

    @Override // p336xc.B0
    public void x(Throwable th) {
        this.f45393u.c(th);
    }
}
