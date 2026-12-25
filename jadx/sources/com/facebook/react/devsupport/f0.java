package com.facebook.react.devsupport;

import Hc.InterfaceC0921e;
import Hc.InterfaceC0922f;
import java.io.IOException;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a f29454b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Hc.z f29455a;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String b(String str) {
            p026bb.I i10 = p026bb.I.f27321a;
            String str2 = String.format(Locale.US, "http://%s/status", Arrays.copyOf(new Object[]{str}, 1));
            p026bb.n.f(str2, "format(...)");
            return str2;
        }

        private a() {
        }
    }

    public static final class b implements InterfaceC0922f {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ M5.g f29456q;

        b(M5.g gVar) {
            this.f29456q = gVar;
        }

        @Override // Hc.InterfaceC0922f
        public void e(InterfaceC0921e interfaceC0921e, IOException iOException) {
            p026bb.n.g(interfaceC0921e, "call");
            p026bb.n.g(iOException, "e");
            p146k4.a.I("ReactNative", "The packager does not seem to be running as we got an IOException requesting its status: " + iOException.getMessage());
            this.f29456q.a(false);
        }

        @Override // Hc.InterfaceC0922f
        public void m(InterfaceC0921e interfaceC0921e, Hc.D d10) throws IOException {
            p026bb.n.g(interfaceC0921e, "call");
            p026bb.n.g(d10, "response");
            if (!d10.U()) {
                p146k4.a.m("ReactNative", "Got non-success http code from packager when requesting status: " + d10.b());
                this.f29456q.a(false);
                return;
            }
            Hc.E eA = d10.a();
            if (eA == null) {
                p146k4.a.m("ReactNative", "Got null body response from packager when requesting status");
                this.f29456q.a(false);
                return;
            }
            String strO = eA.o();
            if (p026bb.n.c("packager-status:running", strO)) {
                this.f29456q.a(true);
                return;
            }
            p146k4.a.m("ReactNative", "Got unexpected response from packager when requesting status: " + strO);
            this.f29456q.a(false);
        }
    }

    public f0(Hc.z zVar) {
        p026bb.n.g(zVar, "client");
        this.f29455a = zVar;
    }

    public final void a(String str, M5.g gVar) {
        p026bb.n.g(str, "host");
        p026bb.n.g(gVar, "callback");
        this.f29455a.c(new Hc.B.a().m(f29454b.b(str)).b()).P(new b(gVar));
    }
}
