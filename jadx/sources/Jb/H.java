package Jb;

import Na.AbstractC1199u;
import java.util.Collection;
import p126ic.S;
import p251rb.InterfaceC2931e;

/* JADX INFO: loaded from: classes2.dex */
public final class H implements G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H f7919a = new H();

    private H() {
    }

    @Override // Jb.G
    public void a(S s10, InterfaceC2931e interfaceC2931e) {
        p026bb.n.g(s10, "kotlinType");
        p026bb.n.g(interfaceC2931e, "descriptor");
    }

    @Override // Jb.G
    public S b(S s10) {
        p026bb.n.g(s10, "kotlinType");
        return null;
    }

    @Override // Jb.G
    public String c(InterfaceC2931e interfaceC2931e) {
        p026bb.n.g(interfaceC2931e, "classDescriptor");
        return null;
    }

    @Override // Jb.G
    public String e(InterfaceC2931e interfaceC2931e) {
        p026bb.n.g(interfaceC2931e, "classDescriptor");
        return null;
    }

    @Override // Jb.G
    public S f(Collection collection) {
        p026bb.n.g(collection, "types");
        throw new AssertionError("There should be no intersection type in existing descriptors, but found: " + AbstractC1199u.t0(collection, null, null, null, 0, null, null, 63, null));
    }

    @Override // Jb.G
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public s d(InterfaceC2931e interfaceC2931e) {
        p026bb.n.g(interfaceC2931e, "classDescriptor");
        return null;
    }
}
