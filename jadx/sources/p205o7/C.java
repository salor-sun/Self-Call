package p205o7;

import android.util.Log;
import java.util.Set;
import p177m7.C2661a;
import p191n7.a;
import p219p7.AbstractC2796c;
import p219p7.InterfaceC2802i;

/* JADX INFO: loaded from: classes2.dex */
final class C implements AbstractC2796c.InterfaceC0547c, M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a.f f40537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C2719b f40538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC2802i f40539c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Set f40540d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f40541e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ C2722e f40542f;

    public C(C2722e c2722e, a.f fVar, C2719b c2719b) {
        this.f40542f = c2722e;
        this.f40537a = fVar;
        this.f40538b = c2719b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        InterfaceC2802i interfaceC2802i;
        if (!this.f40541e || (interfaceC2802i = this.f40539c) == null) {
            return;
        }
        this.f40537a.e(interfaceC2802i, this.f40540d);
    }

    @Override // p205o7.M
    public final void a(InterfaceC2802i interfaceC2802i, Set set) {
        if (interfaceC2802i == null || set == null) {
            Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
            b(new C2661a(4));
        } else {
            this.f40539c = interfaceC2802i;
            this.f40540d = set;
            i();
        }
    }

    @Override // p205o7.M
    public final void b(C2661a c2661a) {
        C2741y c2741y = (C2741y) this.f40542f.f40622z.get(this.f40538b);
        if (c2741y != null) {
            c2741y.I(c2661a);
        }
    }

    @Override // p219p7.AbstractC2796c.InterfaceC0547c
    public final void c(C2661a c2661a) {
        this.f40542f.f40611D.post(new B(this, c2661a));
    }

    @Override // p205o7.M
    public final void d(int i10) {
        C2741y c2741y = (C2741y) this.f40542f.f40622z.get(this.f40538b);
        if (c2741y != null) {
            if (c2741y.f40654j) {
                c2741y.I(new C2661a(17));
            } else {
                c2741y.x(i10);
            }
        }
    }
}
