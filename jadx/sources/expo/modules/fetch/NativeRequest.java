package expo.modules.fetch;

import Hc.B;
import Hc.C;
import Hc.InterfaceC0921e;
import Hc.t;
import Hc.x;
import Hc.z;
import Na.AbstractC1193n;
import com.swmansion.reanimated.BuildConfig;
import expo.modules.kotlin.sharedobjects.SharedObject;
import java.net.URL;
import kotlin.Metadata;
import p026bb.n;
import p193n9.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lexpo/modules/fetch/NativeRequest;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "LL9/c;", "appContext", "Lexpo/modules/fetch/NativeResponse;", "response", "<init>", "(LL9/c;Lexpo/modules/fetch/NativeResponse;)V", "LHc/z;", "client", "Ljava/net/URL;", "url", "Lexpo/modules/fetch/NativeRequestInit;", "requestInit", "", "requestBody", "LMa/D;", "W", "(LHc/z;Ljava/net/URL;Lexpo/modules/fetch/NativeRequestInit;[B)V", "T", "()V", "s", "Lexpo/modules/fetch/NativeResponse;", "U", "()Lexpo/modules/fetch/NativeResponse;", "Lexpo/modules/fetch/c;", "t", "Lexpo/modules/fetch/c;", "requestHolder", "LHc/e;", "u", "LHc/e;", "task", "expo_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class NativeRequest extends SharedObject {

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final NativeResponse response;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final c requestHolder;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private InterfaceC0921e task;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeRequest(L9.c cVar, NativeResponse nativeResponse) {
        super(cVar);
        n.g(cVar, "appContext");
        n.g(nativeResponse, "response");
        this.response = nativeResponse;
        this.requestHolder = new c(null);
    }

    public final void T() {
        InterfaceC0921e interfaceC0921e = this.task;
        if (interfaceC0921e == null) {
            return;
        }
        interfaceC0921e.cancel();
        this.response.r0();
    }

    /* JADX INFO: renamed from: U, reason: from getter */
    public final NativeResponse getResponse() {
        return this.response;
    }

    public final void W(z client, URL url, NativeRequestInit requestInit, byte[] requestBody) {
        C cL;
        n.g(client, "client");
        n.g(url, "url");
        n.g(requestInit, "requestInit");
        z.a aVarE = client.E();
        if (requestInit.getCredentials() != NativeRequestCredentials.INCLUDE) {
            aVarE.g(Hc.n.f7090b);
        }
        if (requestInit.getRedirect() != NativeRequestRedirect.FOLLOW) {
            aVarE.i(false);
            aVarE.j(false);
        }
        z zVarC = aVarE.c();
        this.response.W0(requestInit.getRedirect());
        t tVarA = p193n9.n.a(requestInit.getHeaders());
        String strB = tVarA.b("Content-Type");
        x xVarC = strB != null ? x.f7138e.c(strB) : null;
        if (requestBody == null || (cL = C.a.l(C.f6795a, requestBody, xVarC, 0, 0, 6, null)) == null) {
            cL = AbstractC1193n.M(j.a(), requestInit.getMethod()) ? C.a.l(C.f6795a, new byte[]{0}, xVarC, 0, 0, 6, null) : null;
        }
        B b10 = new B.a().f(tVarA).g(requestInit.getMethod(), cL).n(b.f34951b.a(url)).b();
        this.requestHolder.a(b10);
        InterfaceC0921e interfaceC0921eC = zVarC.c(b10);
        this.task = interfaceC0921eC;
        if (interfaceC0921eC != null) {
            interfaceC0921eC.P(this.response);
        }
        this.response.R0();
    }
}
