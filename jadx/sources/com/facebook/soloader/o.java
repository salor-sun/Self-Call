package com.facebook.soloader;

/* JADX INFO: loaded from: classes2.dex */
public class o implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x f31071a;

    public o(x xVar) {
        this.f31071a = xVar;
    }

    @Override // com.facebook.soloader.x
    public void a(String str, int i10) {
        C6.b.j(this.f31071a, "load", i10);
        try {
            this.f31071a.a(str, i10);
            C6.b.i(null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C6.b.i(th);
                throw th2;
            }
        }
    }
}
