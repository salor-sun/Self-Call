package Pc;

import Wc.InterfaceC1575j;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f13115a = a.f13117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f13116b = new a.C0191a();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f13117a = new a();

        /* JADX INFO: renamed from: Pc.l$a$a, reason: collision with other inner class name */
        private static final class C0191a implements l {
            @Override // Pc.l
            public boolean a(int i10, InterfaceC1575j interfaceC1575j, int i11, boolean z10) {
                p026bb.n.g(interfaceC1575j, "source");
                interfaceC1575j.skip(i11);
                return true;
            }

            @Override // Pc.l
            public void b(int i10, b bVar) {
                p026bb.n.g(bVar, "errorCode");
            }

            @Override // Pc.l
            public boolean c(int i10, List list) {
                p026bb.n.g(list, "requestHeaders");
                return true;
            }

            @Override // Pc.l
            public boolean d(int i10, List list, boolean z10) {
                p026bb.n.g(list, "responseHeaders");
                return true;
            }
        }

        private a() {
        }
    }

    boolean a(int i10, InterfaceC1575j interfaceC1575j, int i11, boolean z10);

    void b(int i10, b bVar);

    boolean c(int i10, List list);

    boolean d(int i10, List list, boolean z10);
}
