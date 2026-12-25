package L5;

import Hc.B;
import Hc.D;
import Hc.E;
import Hc.InterfaceC0921e;
import Hc.InterfaceC0922f;
import Hc.t;
import Hc.z;
import Xa.c;
import com.facebook.react.devsupport.inspector.InspectorNetworkRequestListener;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import p026bb.n;
import p308vc.C3086d;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f8574a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static z f8575b;

    /* JADX INFO: renamed from: L5.a$a, reason: collision with other inner class name */
    public static final class C0138a implements InterfaceC0922f {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ InspectorNetworkRequestListener f8576q;

        C0138a(InspectorNetworkRequestListener inspectorNetworkRequestListener) {
            this.f8576q = inspectorNetworkRequestListener;
        }

        @Override // Hc.InterfaceC0922f
        public void e(InterfaceC0921e interfaceC0921e, IOException iOException) {
            n.g(interfaceC0921e, "call");
            n.g(iOException, "e");
            if (interfaceC0921e.J()) {
                return;
            }
            this.f8576q.onError(iOException.getMessage());
        }

        @Override // Hc.InterfaceC0922f
        public void m(InterfaceC0921e interfaceC0921e, D d10) {
            n.g(interfaceC0921e, "call");
            n.g(d10, "response");
            t tVarE = d10.e();
            HashMap map = new HashMap();
            for (String str : tVarE.o()) {
                map.put(str, tVarE.b(str));
            }
            this.f8576q.onHeaders(d10.b(), map);
            try {
                E eA = d10.a();
                InspectorNetworkRequestListener inspectorNetworkRequestListener = this.f8576q;
                if (eA != null) {
                    try {
                        InputStream inputStreamA = eA.a();
                        byte[] bArr = new byte[IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET];
                        while (true) {
                            try {
                                int i10 = inputStreamA.read(bArr);
                                if (i10 == -1) {
                                    break;
                                } else {
                                    inspectorNetworkRequestListener.onData(new String(bArr, 0, i10, C3086d.f44783b));
                                }
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    c.a(inputStreamA, th);
                                    throw th2;
                                }
                            }
                            try {
                                throw th;
                            } catch (Throwable th3) {
                                c.a(eA, th);
                                throw th3;
                            }
                        }
                        Ma.D d11 = Ma.D.f10906a;
                        c.a(inputStreamA, null);
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                inspectorNetworkRequestListener.onCompletion();
                Ma.D d12 = Ma.D.f10906a;
                c.a(eA, null);
            } catch (IOException e10) {
                this.f8576q.onError(e10.getMessage());
            }
        }
    }

    private a() {
    }

    public static final void a(String str, InspectorNetworkRequestListener inspectorNetworkRequestListener) {
        n.g(str, "url");
        n.g(inspectorNetworkRequestListener, "listener");
        if (f8575b == null) {
            z.a aVar = new z.a();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            f8575b = aVar.f(10L, timeUnit).Q(10L, timeUnit).P(0L, TimeUnit.MINUTES).c();
        }
        try {
            B b10 = new B.a().m(str).b();
            z zVar = f8575b;
            if (zVar == null) {
                n.t("client");
                zVar = null;
            }
            zVar.c(b10).P(new C0138a(inspectorNetworkRequestListener));
        } catch (IllegalArgumentException unused) {
            inspectorNetworkRequestListener.onError("Not a valid URL: " + str);
        }
    }
}
