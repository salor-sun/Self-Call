package p257s3;

import Wc.C1576k;
import Wc.InterfaceC1575j;
import p075f3.C2405l;
import p271t3.e;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final C1576k f42815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final C1576k f42816b;

    static {
        C1576k.a aVar = C1576k.f18363t;
        f42815a = aVar.g("<svg");
        f42816b = aVar.g("<");
    }

    public static final boolean a(C2405l c2405l, InterfaceC1575j interfaceC1575j) {
        return interfaceC1575j.l0(0L, f42816b) && e.a(interfaceC1575j, f42815a, 0L, 1024L) != -1;
    }
}
