package p251rb;

import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2935i f42511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f42512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final X f42513c;

    public X(InterfaceC2935i interfaceC2935i, List list, X x10) {
        n.g(interfaceC2935i, "classifierDescriptor");
        n.g(list, "arguments");
        this.f42511a = interfaceC2935i;
        this.f42512b = list;
        this.f42513c = x10;
    }

    public final List a() {
        return this.f42512b;
    }

    public final InterfaceC2935i b() {
        return this.f42511a;
    }

    public final X c() {
        return this.f42513c;
    }
}
