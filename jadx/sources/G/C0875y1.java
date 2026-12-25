package G;

/* JADX INFO: renamed from: G.y1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0875y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0838m f6070a;

    private /* synthetic */ C0875y1(InterfaceC0838m interfaceC0838m) {
        this.f6070a = interfaceC0838m;
    }

    public static final /* synthetic */ C0875y1 a(InterfaceC0838m interfaceC0838m) {
        return new C0875y1(interfaceC0838m);
    }

    public static boolean c(InterfaceC0838m interfaceC0838m, Object obj) {
        return (obj instanceof C0875y1) && p026bb.n.c(interfaceC0838m, ((C0875y1) obj).f());
    }

    public static int d(InterfaceC0838m interfaceC0838m) {
        return interfaceC0838m.hashCode();
    }

    public static String e(InterfaceC0838m interfaceC0838m) {
        return "SkippableUpdater(composer=" + interfaceC0838m + ')';
    }

    public boolean equals(Object obj) {
        return c(this.f6070a, obj);
    }

    public final /* synthetic */ InterfaceC0838m f() {
        return this.f6070a;
    }

    public int hashCode() {
        return d(this.f6070a);
    }

    public String toString() {
        return e(this.f6070a);
    }

    public static InterfaceC0838m b(InterfaceC0838m interfaceC0838m) {
        return interfaceC0838m;
    }
}
