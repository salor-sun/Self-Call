package p229q3;

import p026bb.n;
import p336xc.InterfaceC3173w0;

/* JADX INFO: loaded from: classes.dex */
public final class b implements p {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InterfaceC3173w0 f41900q;

    private /* synthetic */ b(InterfaceC3173w0 interfaceC3173w0) {
        this.f41900q = interfaceC3173w0;
    }

    public static final /* synthetic */ b e(InterfaceC3173w0 interfaceC3173w0) {
        return new b(interfaceC3173w0);
    }

    public static boolean g(InterfaceC3173w0 interfaceC3173w0, Object obj) {
        return (obj instanceof b) && n.c(interfaceC3173w0, ((b) obj).j());
    }

    public static int h(InterfaceC3173w0 interfaceC3173w0) {
        return interfaceC3173w0.hashCode();
    }

    public static String i(InterfaceC3173w0 interfaceC3173w0) {
        return "BaseRequestDelegate(job=" + interfaceC3173w0 + ')';
    }

    public boolean equals(Object obj) {
        return g(this.f41900q, obj);
    }

    public int hashCode() {
        return h(this.f41900q);
    }

    public final /* synthetic */ InterfaceC3173w0 j() {
        return this.f41900q;
    }

    public String toString() {
        return i(this.f41900q);
    }

    public static InterfaceC3173w0 f(InterfaceC3173w0 interfaceC3173w0) {
        return interfaceC3173w0;
    }
}
