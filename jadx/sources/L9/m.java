package L9;

import com.facebook.react.bridge.Promise;
import expo.modules.kotlin.exception.CodedException;
import java.util.Collection;
import java.util.Map;
import p039ca.M;

/* JADX INFO: loaded from: classes2.dex */
public final class m implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Promise f8615a;

    public m(Promise promise) {
        p026bb.n.g(promise, "bridgePromise");
        this.f8615a = promise;
    }

    @Override // L9.s
    public void a(boolean z10) {
        s.a.i(this, z10);
    }

    @Override // L9.s
    public void b() {
        s.a.b(this);
    }

    @Override // L9.s
    public void c(int i10) {
        s.a.e(this, i10);
    }

    @Override // L9.s
    public void d(double d10) {
        s.a.c(this, d10);
    }

    @Override // L9.s
    public void e(float f10) {
        s.a.d(this, f10);
    }

    @Override // L9.s
    public void f(Map map) {
        s.a.h(this, map);
    }

    @Override // L9.s
    public void g(Collection collection) {
        s.a.g(this, collection);
    }

    @Override // L9.s
    public void h(CodedException codedException) {
        s.a.a(this, codedException);
    }

    @Override // L9.s
    public void reject(String str, String str2, Throwable th) {
        p026bb.n.g(str, "code");
        this.f8615a.reject(str, str2, th);
    }

    @Override // L9.s
    public void resolve(String str) {
        s.a.f(this, str);
    }

    @Override // L9.s
    public void resolve(Object obj) {
        this.f8615a.resolve(M.b(M.f27847a, obj, null, false, 6, null));
    }
}
