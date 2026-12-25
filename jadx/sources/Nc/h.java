package Nc;

import Hc.E;
import Hc.x;
import Wc.InterfaceC1575j;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends E {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final String f11764r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final long f11765s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final InterfaceC1575j f11766t;

    public h(String str, long j10, InterfaceC1575j interfaceC1575j) {
        n.g(interfaceC1575j, "source");
        this.f11764r = str;
        this.f11765s = j10;
        this.f11766t = interfaceC1575j;
    }

    @Override // Hc.E
    public InterfaceC1575j P0() {
        return this.f11766t;
    }

    @Override // Hc.E
    public long j() {
        return this.f11765s;
    }

    @Override // Hc.E
    public x m() {
        String str = this.f11764r;
        if (str != null) {
            return x.f7138e.c(str);
        }
        return null;
    }
}
