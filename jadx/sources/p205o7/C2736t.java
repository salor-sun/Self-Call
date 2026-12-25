package p205o7;

/* JADX INFO: renamed from: o7.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C2736t implements ComponentCallbacks2C2720c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ C2722e f40640a;

    C2736t(C2722e c2722e) {
        this.f40640a = c2722e;
    }

    @Override // p205o7.ComponentCallbacks2C2720c.a
    public final void a(boolean z10) {
        C2722e c2722e = this.f40640a;
        c2722e.f40611D.sendMessage(c2722e.f40611D.obtainMessage(1, Boolean.valueOf(z10)));
    }
}
