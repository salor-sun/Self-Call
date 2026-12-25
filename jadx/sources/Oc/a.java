package Oc;

import Hc.t;
import Wc.InterfaceC1575j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0184a f12494c = new C0184a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC1575j f12495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f12496b;

    /* JADX INFO: renamed from: Oc.a$a, reason: collision with other inner class name */
    public static final class C0184a {
        public /* synthetic */ C0184a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0184a() {
        }
    }

    public a(InterfaceC1575j interfaceC1575j) {
        n.g(interfaceC1575j, "source");
        this.f12495a = interfaceC1575j;
        this.f12496b = 262144L;
    }

    public final t a() {
        t.a aVar = new t.a();
        while (true) {
            String strB = b();
            if (strB.length() == 0) {
                return aVar.e();
            }
            aVar.b(strB);
        }
    }

    public final String b() {
        String strH = this.f12495a.H(this.f12496b);
        this.f12496b -= (long) strH.length();
        return strH;
    }
}
