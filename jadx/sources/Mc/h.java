package Mc;

import Hc.F;
import java.util.LinkedHashSet;
import java.util.Set;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f11050a = new LinkedHashSet();

    public final synchronized void a(F f10) {
        n.g(f10, "route");
        this.f11050a.remove(f10);
    }

    public final synchronized void b(F f10) {
        n.g(f10, "failedRoute");
        this.f11050a.add(f10);
    }

    public final synchronized boolean c(F f10) {
        n.g(f10, "route");
        return this.f11050a.contains(f10);
    }
}
