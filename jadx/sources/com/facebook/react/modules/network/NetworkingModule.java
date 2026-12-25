package com.facebook.react.modules.network;

import Hc.B;
import Hc.C;
import Hc.D;
import Hc.E;
import Hc.InterfaceC0921e;
import Hc.InterfaceC0922f;
import Hc.t;
import Hc.v;
import Hc.w;
import Hc.x;
import Hc.y;
import Hc.z;
import Wc.AbstractC1568c;
import Wc.C1576k;
import Wc.C1584t;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import com.facebook.fbreact.specs.NativeNetworkingAndroidSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.swmansion.reanimated.BuildConfig;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p064e6.i;
import p064e6.k;
import p064e6.l;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
@T5.a(name = "Networking")
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\f\b\u0007\u0018\u0000 q2\u00020\u0001:\u0004rstuB1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fB#\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\u000eB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\u000fB!\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\u0010B\u001b\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\u0011J#\u0010\u0016\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001aH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\"\u0010\u001eJ)\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b'\u0010(J%\u0010-\u001a\u0004\u0018\u00010,2\b\u0010)\u001a\u0004\u0018\u00010#2\b\u0010+\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u001aH\u0016¢\u0006\u0004\b/\u0010!J\u000f\u00100\u001a\u00020\u001aH\u0016¢\u0006\u0004\b0\u0010!J\u0017\u00105\u001a\u00020\u001a2\u0006\u00102\u001a\u000201H\u0000¢\u0006\u0004\b3\u00104J\u0017\u00109\u001a\u00020\u001a2\u0006\u00102\u001a\u000206H\u0000¢\u0006\u0004\b7\u00108J\u0017\u0010=\u001a\u00020\u001a2\u0006\u00102\u001a\u00020:H\u0000¢\u0006\u0004\b;\u0010<J\u0017\u0010?\u001a\u00020\u001a2\u0006\u00102\u001a\u000201H\u0000¢\u0006\u0004\b>\u00104J\u0017\u0010A\u001a\u00020\u001a2\u0006\u00102\u001a\u000206H\u0000¢\u0006\u0004\b@\u00108J\u0017\u0010C\u001a\u00020\u001a2\u0006\u00102\u001a\u00020:H\u0000¢\u0006\u0004\bB\u0010<J[\u0010O\u001a\u00020\u001a2\u0006\u0010D\u001a\u00020\u00042\u0006\u0010E\u001a\u00020\u00042\u0006\u0010G\u001a\u00020F2\b\u0010H\u001a\u0004\u0018\u00010#2\b\u0010I\u001a\u0004\u0018\u00010*2\u0006\u0010J\u001a\u00020\u00042\u0006\u0010L\u001a\u00020K2\u0006\u0010M\u001a\u00020F2\u0006\u0010N\u001a\u00020KH\u0016¢\u0006\u0004\bO\u0010PJ[\u0010R\u001a\u00020\u001a2\u0006\u0010D\u001a\u00020\u00042\b\u0010E\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010H\u001a\u0004\u0018\u00010#2\b\u0010I\u001a\u0004\u0018\u00010*2\u0006\u0010J\u001a\u00020\u00042\u0006\u0010L\u001a\u00020K2\u0006\u0010Q\u001a\u00020\u00142\u0006\u0010N\u001a\u00020K¢\u0006\u0004\bR\u0010SJ\u0017\u0010T\u001a\u00020\u001a2\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bT\u0010UJ\u0017\u0010X\u001a\u00020\u001a2\u0006\u0010W\u001a\u00020VH\u0017¢\u0006\u0004\bX\u0010YJ\u0019\u0010[\u001a\u00020\u001a2\b\u0010Z\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b[\u0010\\J\u0017\u0010^\u001a\u00020\u001a2\u0006\u0010]\u001a\u00020FH\u0016¢\u0006\u0004\b^\u0010UR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010_R\u0014\u0010a\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010cR\u0018\u0010e\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u001a\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00140g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u001a\u0010k\u001a\b\u0012\u0004\u0012\u0002060j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u001a\u0010m\u001a\b\u0012\u0004\u0012\u0002010j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010lR\u001a\u0010n\u001a\b\u0012\u0004\u0012\u00020:0j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010lR\u0016\u0010o\u001a\u00020K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010p¨\u0006v"}, d2 = {"Lcom/facebook/react/modules/network/NetworkingModule;", "Lcom/facebook/fbreact/specs/NativeNetworkingAndroidSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "", "defaultUserAgent", "LHc/z;", "client", "", "", "networkInterceptorCreators", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/String;LHc/z;Ljava/util/List;)V", "context", "(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/String;LHc/z;)V", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/util/List;)V", "(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/String;)V", "LHc/C;", "requestBody", "", "requestId", "wrapRequestBodyWithProgressEmitter", "(LHc/C;I)LHc/C;", "LHc/E;", "responseBody", "LMa/D;", "readWithProgress", "(ILHc/E;)V", "addRequest", "(I)V", "removeRequest", "cancelAllRequests", "()V", "cancelRequest", "Lcom/facebook/react/bridge/ReadableArray;", "body", "contentType", "LHc/y$a;", "constructMultipartBody", "(Lcom/facebook/react/bridge/ReadableArray;Ljava/lang/String;I)LHc/y$a;", "headersArray", "Lcom/facebook/react/bridge/ReadableMap;", "requestData", "LHc/t;", "extractHeaders", "(Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableMap;)LHc/t;", "initialize", "invalidate", "Lcom/facebook/react/modules/network/NetworkingModule$d;", "handler", "addUriHandler$ReactAndroid_release", "(Lcom/facebook/react/modules/network/NetworkingModule$d;)V", "addUriHandler", "Lcom/facebook/react/modules/network/NetworkingModule$b;", "addRequestBodyHandler$ReactAndroid_release", "(Lcom/facebook/react/modules/network/NetworkingModule$b;)V", "addRequestBodyHandler", "Lcom/facebook/react/modules/network/NetworkingModule$c;", "addResponseHandler$ReactAndroid_release", "(Lcom/facebook/react/modules/network/NetworkingModule$c;)V", "addResponseHandler", "removeUriHandler$ReactAndroid_release", "removeUriHandler", "removeRequestBodyHandler$ReactAndroid_release", "removeRequestBodyHandler", "removeResponseHandler$ReactAndroid_release", "removeResponseHandler", "method", "url", "", "requestIdAsDouble", "headers", "data", "responseType", "", "useIncrementalUpdates", "timeoutAsDouble", "withCredentials", "sendRequest", "(Ljava/lang/String;Ljava/lang/String;DLcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;ZDZ)V", "timeout", "sendRequestInternal", "(Ljava/lang/String;Ljava/lang/String;ILcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;ZIZ)V", "abortRequest", "(D)V", "Lcom/facebook/react/bridge/Callback;", "callback", "clearCookies", "(Lcom/facebook/react/bridge/Callback;)V", "eventName", "addListener", "(Ljava/lang/String;)V", "count", "removeListeners", "LHc/z;", "Le6/d;", "cookieHandler", "Le6/d;", "Ljava/lang/String;", "Le6/a;", "cookieJarContainer", "Le6/a;", "", "requestIds", "Ljava/util/Set;", "", "requestBodyHandlers", "Ljava/util/List;", "uriHandlers", "responseHandlers", "shuttingDown", "Z", "Companion", "d", "b", "c", "a", "ReactAndroid_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class NetworkingModule extends NativeNetworkingAndroidSpec {
    private static final int CHUNK_TIMEOUT_NS = 100000000;
    private static final String CONTENT_ENCODING_HEADER_NAME = "content-encoding";
    private static final String CONTENT_TYPE_HEADER_NAME = "content-type";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int MAX_CHUNK_SIZE_BETWEEN_FLUSHES = 8192;
    public static final String NAME = "Networking";
    private static final String REQUEST_BODY_KEY_BASE64 = "base64";
    private static final String REQUEST_BODY_KEY_FORMDATA = "formData";
    private static final String REQUEST_BODY_KEY_STRING = "string";
    private static final String REQUEST_BODY_KEY_URI = "uri";
    private static final String TAG = "Networking";
    private static final String USER_AGENT_HEADER_NAME = "user-agent";
    private static p064e6.b customClientBuilder;
    private final z client;
    private final p064e6.d cookieHandler;
    private p064e6.a cookieJarContainer;
    private final String defaultUserAgent;
    private final List<b> requestBodyHandlers;
    private final Set<Integer> requestIds;
    private final List<c> responseHandlers;
    private boolean shuttingDown;
    private final List<d> uriHandlers;

    /* JADX INFO: renamed from: com.facebook.react.modules.network.NetworkingModule$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void d(z.a aVar) {
            NetworkingModule.access$getCustomClientBuilder$cp();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean f(long j10, long j11) {
            return j11 + ((long) NetworkingModule.CHUNK_TIMEOUT_NS) < j10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final WritableMap g(t tVar) {
            Bundle bundle = new Bundle();
            int iA = tVar.a();
            for (int i10 = 0; i10 < iA; i10++) {
                String strN = tVar.n(i10);
                if (bundle.containsKey(strN)) {
                    bundle.putString(strN, bundle.getString(strN) + ", " + tVar.r(i10));
                } else {
                    bundle.putString(strN, tVar.r(i10));
                }
            }
            WritableMap writableMapFromBundle = Arguments.fromBundle(bundle);
            n.f(writableMapFromBundle, "fromBundle(...)");
            return writableMapFromBundle;
        }

        public final void e(p064e6.b bVar) {
            NetworkingModule.access$setCustomClientBuilder$cp(bVar);
        }

        private Companion() {
        }
    }

    public interface b {
        boolean a(ReadableMap readableMap);

        C b(ReadableMap readableMap, String str);
    }

    public interface c {
        WritableMap a(E e10);

        boolean b(String str);
    }

    public interface d {
        WritableMap a(Uri uri);

        boolean b(Uri uri, String str);
    }

    public static final class e implements v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f29725a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ReactApplicationContext f29726b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f29727c;

        public e(String str, ReactApplicationContext reactApplicationContext, int i10) {
            this.f29725a = str;
            this.f29726b = reactApplicationContext;
            this.f29727c = i10;
        }

        @Override // Hc.v
        public final D a(v.a aVar) {
            n.g(aVar, "chain");
            D dA = aVar.a(aVar.b());
            E eA = dA.a();
            if (eA == null) {
                throw new IllegalStateException("Required value was null.");
            }
            return dA.a0().b(new p064e6.h(eA, new f(this.f29725a, this.f29726b, this.f29727c))).c();
        }
    }

    public static final class f implements p064e6.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f29728a = System.nanoTime();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f29729b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ReactApplicationContext f29730c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f29731d;

        f(String str, ReactApplicationContext reactApplicationContext, int i10) {
            this.f29729b = str;
            this.f29730c = reactApplicationContext;
            this.f29731d = i10;
        }

        @Override // p064e6.f
        public void a(long j10, long j11, boolean z10) {
            long jNanoTime = System.nanoTime();
            if ((z10 || NetworkingModule.INSTANCE.f(jNanoTime, this.f29728a)) && !n.c(this.f29729b, "text")) {
                l.c(this.f29730c, this.f29731d, j10, j11);
                this.f29728a = jNanoTime;
            }
        }
    }

    public static final class g implements InterfaceC0922f {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f29733r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ ReactApplicationContext f29734s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ String f29735t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ boolean f29736u;

        g(int i10, ReactApplicationContext reactApplicationContext, String str, boolean z10) {
            this.f29733r = i10;
            this.f29734s = reactApplicationContext;
            this.f29735t = str;
            this.f29736u = z10;
        }

        @Override // Hc.InterfaceC0922f
        public void e(InterfaceC0921e interfaceC0921e, IOException iOException) {
            n.g(interfaceC0921e, "call");
            n.g(iOException, "e");
            if (NetworkingModule.this.shuttingDown) {
                return;
            }
            NetworkingModule.this.removeRequest(this.f29733r);
            String message = iOException.getMessage();
            if (message == null) {
                message = "Error while executing request: " + iOException.getClass().getSimpleName();
            }
            l.f(this.f29734s, this.f29733r, message, iOException);
        }

        @Override // Hc.InterfaceC0922f
        public void m(InterfaceC0921e interfaceC0921e, D d10) {
            n.g(interfaceC0921e, "call");
            n.g(d10, "response");
            if (NetworkingModule.this.shuttingDown) {
                return;
            }
            NetworkingModule.this.removeRequest(this.f29733r);
            l.h(this.f29734s, this.f29733r, d10.b(), NetworkingModule.INSTANCE.g(d10.e()), d10.j().b().toString());
            try {
                E eA = d10.a();
                if (eA == null) {
                    l.f(this.f29734s, this.f29733r, "Response body is null", null);
                    return;
                }
                if (q.y("gzip", D.P(d10, "Content-Encoding", null, 2, null), true)) {
                    C1584t c1584t = new C1584t(eA.P0());
                    String strP = D.P(d10, "Content-Type", null, 2, null);
                    eA = E.f6831q.a(strP != null ? x.f7138e.a(strP) : null, -1L, AbstractC1568c.a().b(c1584t));
                }
                if (eA == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                for (c cVar : NetworkingModule.this.responseHandlers) {
                    if (cVar.b(this.f29735t)) {
                        l.a(this.f29734s, this.f29733r, cVar.a(eA));
                        l.g(this.f29734s, this.f29733r);
                        return;
                    }
                }
                if (this.f29736u && n.c(this.f29735t, "text")) {
                    NetworkingModule.this.readWithProgress(this.f29733r, eA);
                    l.g(this.f29734s, this.f29733r);
                    return;
                }
                String strO = "";
                if (n.c(this.f29735t, "text")) {
                    try {
                        strO = eA.o();
                    } catch (IOException e10) {
                        if (!q.y(d10.j().a(), "HEAD", true)) {
                            l.f(this.f29734s, this.f29733r, e10.getMessage(), e10);
                        }
                    }
                } else if (n.c(this.f29735t, NetworkingModule.REQUEST_BODY_KEY_BASE64)) {
                    strO = Base64.encodeToString(eA.b(), 2);
                }
                l.b(this.f29734s, this.f29733r, strO);
                l.g(this.f29734s, this.f29733r);
            } catch (IOException e11) {
                l.f(this.f29734s, this.f29733r, e11.getMessage(), e11);
            }
        }
    }

    public static final class h implements p064e6.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f29737a = System.nanoTime();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ReactApplicationContext f29738b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f29739c;

        h(ReactApplicationContext reactApplicationContext, int i10) {
            this.f29738b = reactApplicationContext;
            this.f29739c = i10;
        }

        @Override // p064e6.f
        public void a(long j10, long j11, boolean z10) {
            long jNanoTime = System.nanoTime();
            if (z10 || NetworkingModule.INSTANCE.f(jNanoTime, this.f29737a)) {
                l.d(this.f29738b, this.f29739c, j10, j11);
                this.f29737a = jNanoTime;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkingModule(ReactApplicationContext reactApplicationContext, String str, z zVar, List<Object> list) {
        super(reactApplicationContext);
        n.g(reactApplicationContext, "reactContext");
        n.g(zVar, "client");
        this.cookieHandler = new p064e6.d();
        this.requestIds = new HashSet();
        this.requestBodyHandlers = new ArrayList();
        this.uriHandlers = new ArrayList();
        this.responseHandlers = new ArrayList();
        if (list != null) {
            z.a aVarE = zVar.E();
            Iterator<Object> it = list.iterator();
            if (it.hasNext()) {
                android.support.v4.media.session.b.a(it.next());
                throw null;
            }
            zVar = aVarE.c();
        }
        this.client = zVar;
        Hc.n nVarE = zVar.e();
        this.cookieJarContainer = nVarE instanceof p064e6.a ? (p064e6.a) nVarE : null;
        this.defaultUserAgent = str;
    }

    public static final /* synthetic */ p064e6.b access$getCustomClientBuilder$cp() {
        return null;
    }

    private final synchronized void addRequest(int requestId) {
        this.requestIds.add(Integer.valueOf(requestId));
    }

    private final synchronized void cancelAllRequests() {
        try {
            Iterator<Integer> it = this.requestIds.iterator();
            while (it.hasNext()) {
                cancelRequest(it.next().intValue());
            }
            this.requestIds.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    private final void cancelRequest(int requestId) {
        K5.a.a(this.client, Integer.valueOf(requestId));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final y.a constructMultipartBody(ReadableArray body, String contentType, int requestId) {
        x xVarA;
        ReactApplicationContext reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
        y.a aVar = new y.a(null, 1, 0 == true ? 1 : 0);
        x xVarA2 = x.f7138e.a(contentType);
        if (xVarA2 == null) {
            l.f(reactApplicationContextIfActiveOrWarn, requestId, "Invalid media type.", null);
            return null;
        }
        aVar.f(xVarA2);
        int size = body.size();
        for (int i10 = 0; i10 < size; i10++) {
            ReadableMap map = body.getMap(i10);
            if (map == null) {
                l.f(reactApplicationContextIfActiveOrWarn, requestId, "Unrecognized FormData part.", null);
                return null;
            }
            t tVarExtractHeaders = extractHeaders(map.getArray("headers"), null);
            if (tVarExtractHeaders == null) {
                l.f(reactApplicationContextIfActiveOrWarn, requestId, "Missing or invalid header format for FormData part.", null);
                return null;
            }
            String strB = tVarExtractHeaders.b(CONTENT_TYPE_HEADER_NAME);
            if (strB != null) {
                xVarA = x.f7138e.a(strB);
                tVarExtractHeaders = tVarExtractHeaders.p().h(CONTENT_TYPE_HEADER_NAME).e();
            } else {
                xVarA = null;
            }
            if (map.hasKey(REQUEST_BODY_KEY_STRING) && map.getString(REQUEST_BODY_KEY_STRING) != null) {
                String string = map.getString(REQUEST_BODY_KEY_STRING);
                if (string == null) {
                    string = "";
                }
                aVar.c(tVarExtractHeaders, C.f6795a.b(xVarA, string));
            } else if (!map.hasKey(REQUEST_BODY_KEY_URI) || map.getString(REQUEST_BODY_KEY_URI) == null) {
                l.f(reactApplicationContextIfActiveOrWarn, requestId, "Unrecognized FormData part.", null);
                Ma.D d10 = Ma.D.f10906a;
            } else {
                if (xVarA == null) {
                    l.f(reactApplicationContextIfActiveOrWarn, requestId, "Binary FormData part needs a content-type header.", null);
                    return null;
                }
                String string2 = map.getString(REQUEST_BODY_KEY_URI);
                if (string2 == null) {
                    l.f(reactApplicationContextIfActiveOrWarn, requestId, "Body must have a valid file uri", null);
                    return null;
                }
                ReactApplicationContext reactApplicationContext = getReactApplicationContext();
                n.f(reactApplicationContext, "getReactApplicationContext(...)");
                InputStream inputStreamH = k.h(reactApplicationContext, string2);
                if (inputStreamH == null) {
                    l.f(reactApplicationContextIfActiveOrWarn, requestId, "Could not retrieve file for uri " + string2, null);
                    return null;
                }
                aVar.c(tVarExtractHeaders, k.c(xVarA, inputStreamH));
            }
        }
        return aVar;
    }

    private final t extractHeaders(ReadableArray headersArray, ReadableMap requestData) {
        String str;
        if (headersArray == null) {
            return null;
        }
        t.a aVar = new t.a();
        int size = headersArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            ReadableArray array = headersArray.getArray(i10);
            if (array != null && array.size() == 2) {
                String string = array.getString(0);
                if (string != null) {
                    string = a.f29740a.a(string);
                }
                String string2 = array.getString(1);
                if (string != null && string2 != null) {
                    aVar.d(string, string2);
                }
            }
            return null;
        }
        if (aVar.f(USER_AGENT_HEADER_NAME) == null && (str = this.defaultUserAgent) != null) {
            aVar.a(USER_AGENT_HEADER_NAME, str);
        }
        if (requestData == null || !requestData.hasKey(REQUEST_BODY_KEY_STRING)) {
            aVar.h(CONTENT_ENCODING_HEADER_NAME);
        }
        return aVar.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void readWithProgress(int requestId, E responseBody) throws IOException {
        long J10;
        Charset charsetC;
        long j10 = -1;
        try {
            n.e(responseBody, "null cannot be cast to non-null type com.facebook.react.modules.network.ProgressResponseBody");
            p064e6.h hVar = (p064e6.h) responseBody;
            J10 = hVar.J();
            try {
                j10 = hVar.j();
            } catch (ClassCastException unused) {
            }
        } catch (ClassCastException unused2) {
            J10 = -1;
        }
        long j11 = j10;
        long j12 = J10;
        if (responseBody.m() == null) {
            charsetC = StandardCharsets.UTF_8;
        } else {
            x xVarM = responseBody.m();
            charsetC = xVarM != null ? xVarM.c(StandardCharsets.UTF_8) : null;
            if (charsetC == null) {
                throw new IllegalStateException(("Null character set for Content-Type: " + responseBody.m()).toString());
            }
        }
        n.d(charsetC);
        i iVar = new i(charsetC);
        InputStream inputStreamA = responseBody.a();
        try {
            byte[] bArr = new byte[MAX_CHUNK_SIZE_BETWEEN_FLUSHES];
            ReactApplicationContext reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
            while (true) {
                int i10 = inputStreamA.read(bArr);
                if (i10 == -1) {
                    inputStreamA.close();
                    return;
                } else {
                    int i11 = requestId;
                    l.e(reactApplicationContextIfActiveOrWarn, i11, iVar.a(bArr, i10), j12, j11);
                    requestId = i11;
                }
            }
        } catch (Throwable th) {
            inputStreamA.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void removeRequest(int requestId) {
        this.requestIds.remove(Integer.valueOf(requestId));
    }

    public static final void setCustomClientBuilder(p064e6.b bVar) {
        INSTANCE.e(bVar);
    }

    private final C wrapRequestBodyWithProgressEmitter(C requestBody, int requestId) {
        if (requestBody == null) {
            return null;
        }
        return k.e(requestBody, new h(getReactApplicationContextIfActiveOrWarn(), requestId));
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void abortRequest(double requestIdAsDouble) {
        int i10 = (int) requestIdAsDouble;
        cancelRequest(i10);
        removeRequest(i10);
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void addListener(String eventName) {
    }

    public final void addRequestBodyHandler$ReactAndroid_release(b handler) {
        n.g(handler, "handler");
        this.requestBodyHandlers.add(handler);
    }

    public final void addResponseHandler$ReactAndroid_release(c handler) {
        n.g(handler, "handler");
        this.responseHandlers.add(handler);
    }

    public final void addUriHandler$ReactAndroid_release(d handler) {
        n.g(handler, "handler");
        this.uriHandlers.add(handler);
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    @ReactMethod
    public void clearCookies(Callback callback) {
        n.g(callback, "callback");
        this.cookieHandler.d(callback);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void initialize() {
        p064e6.a aVar = this.cookieJarContainer;
        if (aVar != null) {
            aVar.d(new w(this.cookieHandler));
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        this.shuttingDown = true;
        cancelAllRequests();
        this.cookieHandler.f();
        p064e6.a aVar = this.cookieJarContainer;
        if (aVar != null) {
            aVar.a();
        }
        this.requestBodyHandlers.clear();
        this.responseHandlers.clear();
        this.uriHandlers.clear();
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void removeListeners(double count) {
    }

    public final void removeRequestBodyHandler$ReactAndroid_release(b handler) {
        n.g(handler, "handler");
        this.requestBodyHandlers.remove(handler);
    }

    public final void removeResponseHandler$ReactAndroid_release(c handler) {
        n.g(handler, "handler");
        this.responseHandlers.remove(handler);
    }

    public final void removeUriHandler$ReactAndroid_release(d handler) {
        n.g(handler, "handler");
        this.uriHandlers.remove(handler);
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void sendRequest(String method, String url, double requestIdAsDouble, ReadableArray headers, ReadableMap data, String responseType, boolean useIncrementalUpdates, double timeoutAsDouble, boolean withCredentials) {
        n.g(method, "method");
        n.g(url, "url");
        n.g(responseType, "responseType");
        int i10 = (int) requestIdAsDouble;
        try {
            sendRequestInternal(method, url, i10, headers, data, responseType, useIncrementalUpdates, (int) timeoutAsDouble, withCredentials);
        } catch (Throwable th) {
            p146k4.a.n("Networking", "Failed to send url request: " + url, th);
            l.f(getReactApplicationContextIfActiveOrWarn(), i10, th.getMessage(), th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:119:0x0232  */
    public final void sendRequestInternal(String method, String url, int requestId, ReadableArray headers, ReadableMap data, String responseType, boolean useIncrementalUpdates, int timeout, boolean withCredentials) {
        b next;
        C cG;
        Charset charsetC;
        String str = url;
        n.g(method, "method");
        n.g(responseType, "responseType");
        ReactApplicationContext reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
        try {
            Uri uri = Uri.parse(str);
            for (d dVar : this.uriHandlers) {
                n.d(uri);
                if (dVar.b(uri, responseType)) {
                    WritableMap writableMapA = dVar.a(uri);
                    l.h(reactApplicationContextIfActiveOrWarn, requestId, 200, Arguments.createMap(), str);
                    l.a(reactApplicationContextIfActiveOrWarn, requestId, writableMapA);
                    l.g(reactApplicationContextIfActiveOrWarn, requestId);
                    return;
                }
            }
            try {
                B.a aVar = new B.a();
                if (str == null) {
                    str = "";
                }
                B.a aVarM = aVar.m(str);
                if (requestId != 0) {
                    aVarM.k(Integer.valueOf(requestId));
                }
                z.a aVarE = this.client.E();
                INSTANCE.d(aVarE);
                if (!withCredentials) {
                    aVarE.g(Hc.n.f7090b);
                }
                if (useIncrementalUpdates) {
                    aVarE.b(new e(responseType, reactApplicationContextIfActiveOrWarn, requestId));
                }
                if (timeout != this.client.d()) {
                    aVarE.e(timeout, TimeUnit.MILLISECONDS);
                }
                z zVarC = aVarE.c();
                t tVarExtractHeaders = extractHeaders(headers, data);
                if (tVarExtractHeaders == null) {
                    l.f(reactApplicationContextIfActiveOrWarn, requestId, "Unrecognized headers format", null);
                    return;
                }
                String strB = tVarExtractHeaders.b(CONTENT_TYPE_HEADER_NAME);
                String strB2 = tVarExtractHeaders.b(CONTENT_ENCODING_HEADER_NAME);
                aVarM.f(tVarExtractHeaders);
                if (data == null) {
                    next = null;
                    break;
                }
                Iterator<b> it = this.requestBodyHandlers.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!next.a(data));
                if (data != null) {
                    Locale locale = Locale.ROOT;
                    String lowerCase = method.toLowerCase(locale);
                    n.f(lowerCase, "toLowerCase(...)");
                    if (n.c(lowerCase, "get")) {
                        cG = k.g(method);
                    } else {
                        String lowerCase2 = method.toLowerCase(locale);
                        n.f(lowerCase2, "toLowerCase(...)");
                        if (n.c(lowerCase2, "head")) {
                            cG = k.g(method);
                        } else if (next != null) {
                            cG = next.b(data, strB);
                        } else if (data.hasKey(REQUEST_BODY_KEY_STRING)) {
                            if (strB == null) {
                                l.f(reactApplicationContextIfActiveOrWarn, requestId, "Payload is set but no content-type header specified", null);
                                return;
                            }
                            String string = data.getString(REQUEST_BODY_KEY_STRING);
                            x xVarA = x.f7138e.a(strB);
                            if (k.i(strB2)) {
                                cG = (xVarA == null || string == null) ? null : k.d(xVarA, string);
                                if (cG == null) {
                                    l.f(reactApplicationContextIfActiveOrWarn, requestId, "Failed to gzip request body", null);
                                    return;
                                }
                            } else {
                                if (xVarA == null) {
                                    charsetC = StandardCharsets.UTF_8;
                                } else {
                                    charsetC = xVarA.c(StandardCharsets.UTF_8);
                                    if (charsetC == null) {
                                        throw new IllegalStateException("Required value was null.");
                                    }
                                }
                                if (string == null) {
                                    l.f(reactApplicationContextIfActiveOrWarn, requestId, "Received request but body was empty", null);
                                    return;
                                }
                                C.a aVar2 = C.f6795a;
                                n.d(charsetC);
                                byte[] bytes = string.getBytes(charsetC);
                                n.f(bytes, "getBytes(...)");
                                cG = C.a.i(aVar2, xVarA, bytes, 0, 0, 12, null);
                            }
                        } else if (data.hasKey(REQUEST_BODY_KEY_BASE64)) {
                            if (strB == null) {
                                l.f(reactApplicationContextIfActiveOrWarn, requestId, "Payload is set but no content-type header specified", null);
                                return;
                            }
                            String string2 = data.getString(REQUEST_BODY_KEY_BASE64);
                            if (string2 == null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            x xVarA2 = x.f7138e.a(strB);
                            if (xVarA2 == null) {
                                l.f(reactApplicationContextIfActiveOrWarn, requestId, "Invalid content type specified: " + strB, null);
                                return;
                            }
                            C1576k c1576kA = C1576k.f18363t.a(string2);
                            if (c1576kA == null) {
                                l.f(reactApplicationContextIfActiveOrWarn, requestId, "Request body base64 string was invalid", null);
                                return;
                            }
                            cG = C.f6795a.a(xVarA2, c1576kA);
                        } else if (data.hasKey(REQUEST_BODY_KEY_URI)) {
                            if (strB == null) {
                                l.f(reactApplicationContextIfActiveOrWarn, requestId, "Payload is set but no content-type header specified", null);
                                return;
                            }
                            String string3 = data.getString(REQUEST_BODY_KEY_URI);
                            if (string3 == null) {
                                l.f(reactApplicationContextIfActiveOrWarn, requestId, "Request body URI field was set but null", null);
                                return;
                            }
                            ReactApplicationContext reactApplicationContext = getReactApplicationContext();
                            n.f(reactApplicationContext, "getReactApplicationContext(...)");
                            InputStream inputStreamH = k.h(reactApplicationContext, string3);
                            if (inputStreamH == null) {
                                l.f(reactApplicationContextIfActiveOrWarn, requestId, "Could not retrieve file for uri " + string3, null);
                                return;
                            }
                            cG = k.c(x.f7138e.a(strB), inputStreamH);
                        } else if (data.hasKey(REQUEST_BODY_KEY_FORMDATA)) {
                            if (strB == null) {
                                strB = "multipart/form-data";
                            }
                            ReadableArray array = data.getArray(REQUEST_BODY_KEY_FORMDATA);
                            if (array == null) {
                                l.f(reactApplicationContextIfActiveOrWarn, requestId, "Received request but form data was empty", null);
                                return;
                            }
                            y.a aVarConstructMultipartBody = constructMultipartBody(array, strB, requestId);
                            if (aVarConstructMultipartBody == null) {
                                return;
                            } else {
                                cG = aVarConstructMultipartBody.e();
                            }
                        } else {
                            cG = k.g(method);
                        }
                    }
                } else {
                    cG = k.g(method);
                }
                aVarM.g(method, wrapRequestBodyWithProgressEmitter(cG, requestId));
                addRequest(requestId);
                zVarC.c(aVarM.b()).P(new g(requestId, reactApplicationContextIfActiveOrWarn, responseType, useIncrementalUpdates));
            } catch (Exception e10) {
                l.f(reactApplicationContextIfActiveOrWarn, requestId, e10.getMessage(), null);
            }
        } catch (IOException e11) {
            l.f(reactApplicationContextIfActiveOrWarn, requestId, e11.getMessage(), e11);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NetworkingModule(ReactApplicationContext reactApplicationContext, String str, z zVar) {
        this(reactApplicationContext, str, zVar, null);
        n.g(reactApplicationContext, "context");
        n.g(zVar, "client");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NetworkingModule(ReactApplicationContext reactApplicationContext) {
        n.g(reactApplicationContext, "context");
        Context applicationContext = reactApplicationContext.getApplicationContext();
        n.f(applicationContext, "getApplicationContext(...)");
        this(reactApplicationContext, null, p064e6.e.b(applicationContext), null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NetworkingModule(ReactApplicationContext reactApplicationContext, List<Object> list) {
        n.g(reactApplicationContext, "context");
        Context applicationContext = reactApplicationContext.getApplicationContext();
        n.f(applicationContext, "getApplicationContext(...)");
        this(reactApplicationContext, null, p064e6.e.b(applicationContext), list);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NetworkingModule(ReactApplicationContext reactApplicationContext, String str) {
        n.g(reactApplicationContext, "context");
        Context applicationContext = reactApplicationContext.getApplicationContext();
        n.f(applicationContext, "getApplicationContext(...)");
        this(reactApplicationContext, str, p064e6.e.b(applicationContext), null);
    }

    public static final /* synthetic */ void access$setCustomClientBuilder$cp(p064e6.b bVar) {
    }
}
