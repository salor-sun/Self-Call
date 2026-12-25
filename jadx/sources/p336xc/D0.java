package p336xc;

import Cc.D;

/* JADX INFO: loaded from: classes2.dex */
public abstract class D0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final D f45290a = new D("COMPLETING_ALREADY");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final D f45291b = new D("COMPLETING_WAITING_CHILDREN");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final D f45292c = new D("COMPLETING_RETRY");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final D f45293d = new D("TOO_LATE_TO_CANCEL");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final D f45294e = new D("SEALED");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final C3142g0 f45295f = new C3142g0(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final C3142g0 f45296g = new C3142g0(true);

    public static final Object g(Object obj) {
        return obj instanceof InterfaceC3163r0 ? new C3165s0((InterfaceC3163r0) obj) : obj;
    }

    public static final Object h(Object obj) {
        InterfaceC3163r0 interfaceC3163r0;
        C3165s0 c3165s0 = obj instanceof C3165s0 ? (C3165s0) obj : null;
        return (c3165s0 == null || (interfaceC3163r0 = c3165s0.f45386a) == null) ? obj : interfaceC3163r0;
    }
}
