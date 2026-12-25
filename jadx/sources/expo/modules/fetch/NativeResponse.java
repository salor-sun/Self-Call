package expo.modules.fetch;

import Hc.D;
import Hc.E;
import Hc.InterfaceC0921e;
import Hc.InterfaceC0922f;
import Hc.t;
import Ma.r;
import Ma.v;
import Na.AbstractC1193n;
import Na.AbstractC1199u;
import Qa.e;
import Wc.InterfaceC1575j;
import android.util.Log;
import com.swmansion.reanimated.BuildConfig;
import expo.modules.fetch.NativeResponse;
import expo.modules.kotlin.sharedobjects.SharedObject;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p026bb.n;
import p193n9.g;
import p193n9.h;
import p193n9.m;
import p193n9.o;
import p193n9.p;
import p336xc.AbstractC3149k;
import p336xc.C3134c0;
import p336xc.N;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000 Z2\u00020\u00012\u00020\u0002:\u0001\u0019B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u00020\f2\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t\"\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0016¢\u0006\u0004\b\u001f\u0010\u001aJ\r\u0010 \u001a\u00020\u0016¢\u0006\u0004\b \u0010\u001aJ/\u0010%\u001a\u00020\u00162\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0!2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00160#¢\u0006\u0004\b%\u0010&J\u001f\u0010*\u001a\u00020\u00162\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\u00020\u00162\u0006\u0010(\u001a\u00020'2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0017\u00105\u001a\u0002008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R*\u0010=\u001a\u00020\n2\u0006\u00106\u001a\u00020\n8B@BX\u0082\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R*\u0010B\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0#j\u0002`?0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR(\u0010G\u001a\u0004\u0018\u00010\u00112\b\u00106\u001a\u0004\u0018\u00010\u00118\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR4\u0010N\u001a\n\u0018\u00010Hj\u0004\u0018\u0001`I2\u000e\u00106\u001a\n\u0018\u00010Hj\u0004\u0018\u0001`I8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR$\u0010V\u001a\u0004\u0018\u00010O8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u0011\u0010Y\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bW\u0010X¨\u0006["}, d2 = {"Lexpo/modules/fetch/NativeResponse;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "LHc/f;", "LL9/c;", "appContext", "Lxc/N;", "coroutineScope", "<init>", "(LL9/c;Lxc/N;)V", "", "Ln9/p;", "validStates", "", "N0", "([Ln9/p;)Z", "LHc/D;", "response", "Ln9/m;", "p0", "(LHc/D;)Ln9/m;", "LWc/j;", "stream", "LMa/D;", "V0", "(LWc/j;)V", "a", "()V", "R0", "", "Y0", "()[B", "o0", "r0", "", "states", "Lkotlin/Function1;", "callback", "Z0", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "LHc/e;", "call", "Ljava/io/IOException;", "e", "(LHc/e;Ljava/io/IOException;)V", "m", "(LHc/e;LHc/D;)V", "s", "Lxc/N;", "Ln9/o;", "t", "Ln9/o;", "G0", "()Ln9/o;", "sink", "value", "u", "Ln9/p;", "M0", "()Ln9/p;", "X0", "(Ln9/p;)V", "state", "", "Lexpo/modules/fetch/StateChangeListener;", "v", "Ljava/util/List;", "stateChangeOnceListeners", "w", "Ln9/m;", "B0", "()Ln9/m;", "responseInit", "Ljava/lang/Exception;", "Lkotlin/Exception;", "x", "Ljava/lang/Exception;", "x0", "()Ljava/lang/Exception;", "error", "Lexpo/modules/fetch/NativeRequestRedirect;", "y", "Lexpo/modules/fetch/NativeRequestRedirect;", "getRedirectMode", "()Lexpo/modules/fetch/NativeRequestRedirect;", "W0", "(Lexpo/modules/fetch/NativeRequestRedirect;)V", "redirectMode", "v0", "()Z", "bodyUsed", "z", "expo_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class NativeResponse extends SharedObject implements InterfaceC0922f {

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final N coroutineScope;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final o sink;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private p state;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final List stateChangeOnceListeners;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private m responseInit;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private Exception error;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private NativeRequestRedirect redirectMode;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final String f34935A = NativeResponse.class.getSimpleName();

    static final class b extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f34944u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ D f34945v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ NativeResponse f34946w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(D d10, NativeResponse nativeResponse, e eVar) {
            super(2, eVar);
            this.f34945v = d10;
            this.f34946w = nativeResponse;
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            return new b(this.f34945v, this.f34946w, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            InterfaceC1575j interfaceC1575jP0;
            Ra.b.e();
            if (this.f34944u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            E eM = this.f34945v.m();
            if (eM == null || (interfaceC1575jP0 = eM.P0()) == null) {
                return Ma.D.f10906a;
            }
            this.f34946w.V0(interfaceC1575jP0);
            this.f34945v.close();
            if (this.f34946w.M0() == p.BODY_STREAMING_STARTED) {
                this.f34946w.b("didComplete", new Object[0]);
            }
            this.f34946w.X0(p.BODY_COMPLETED);
            this.f34946w.b("readyForJSFinalization", new Object[0]);
            return Ma.D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, e eVar) {
            return ((b) m(n10, eVar)).t(Ma.D.f10906a);
        }
    }

    static final class c extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f34947u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ p f34949w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(p pVar, e eVar) {
            super(2, eVar);
            this.f34949w = pVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean C(p pVar, Function1 function1) {
            return ((Boolean) function1.c(pVar)).booleanValue();
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, e eVar) {
            return ((c) m(n10, eVar)).t(Ma.D.f10906a);
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            return NativeResponse.this.new c(this.f34949w, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Ra.b.e();
            if (this.f34947u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            List list = NativeResponse.this.stateChangeOnceListeners;
            final p pVar = this.f34949w;
            AbstractC1199u.I(list, new Function1() { // from class: expo.modules.fetch.a
                @Override // kotlin.jvm.functions.Function1
                public final Object c(Object obj2) {
                    return Boolean.valueOf(NativeResponse.c.C(pVar, (Function1) obj2));
                }
            });
            return Ma.D.f10906a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeResponse(L9.c cVar, N n10) {
        super(cVar);
        n.g(cVar, "appContext");
        n.g(n10, "coroutineScope");
        this.coroutineScope = n10;
        this.sink = new o();
        this.state = p.INITIALIZED;
        this.stateChangeOnceListeners = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p M0() {
        p pVar;
        synchronized (this) {
            pVar = this.state;
        }
        return pVar;
    }

    private final boolean N0(p... validStates) {
        if (AbstractC1193n.M(validStates, M0())) {
            return false;
        }
        String strN0 = AbstractC1193n.n0(validStates, ",", null, null, 0, null, new Function1() { // from class: n9.k
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return NativeResponse.Q0((p) obj);
            }
        }, 30, null);
        Log.w(f34935A, "Invalid state - currentState[" + M0().f() + "] validStates[" + strN0 + "]");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence Q0(p pVar) {
        n.g(pVar, "it");
        return String.valueOf(pVar.f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void V0(InterfaceC1575j stream) {
        while (!stream.t0()) {
            try {
                p pVar = p.RESPONSE_RECEIVED;
                p pVar2 = p.BODY_STREAMING_STARTED;
                if (N0(pVar, pVar2, p.BODY_STREAMING_CANCELED)) {
                    return;
                }
                if (M0() == pVar) {
                    this.sink.a(stream.f().s0());
                } else if (M0() != pVar2) {
                    return;
                } else {
                    b("didReceiveResponseData", stream.f().s0());
                }
            } catch (IOException e10) {
                this.error = e10;
                if (M0() == p.BODY_STREAMING_STARTED) {
                    b("didFailWithError", p095g9.e.a(e10));
                }
                X0(p.ERROR_RECEIVED);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void X0(p pVar) {
        synchronized (this) {
            this.state = pVar;
            Ma.D d10 = Ma.D.f10906a;
        }
        AbstractC3149k.d(this.coroutineScope, null, null, new c(pVar, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean a1(List list, Function1 function1, p pVar) {
        n.g(pVar, "newState");
        if (!list.contains(pVar)) {
            return false;
        }
        function1.c(pVar);
        return true;
    }

    private final m p0(D response) {
        int iZ = response.z();
        String strW = response.W();
        t<Pair> tVarS = response.S();
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(tVarS, 10));
        for (Pair pair : tVarS) {
            arrayList.add(v.a(pair.c(), pair.d()));
        }
        return new m(arrayList, iZ, strW, response.r0().n().toString(), response.T());
    }

    /* JADX INFO: renamed from: B0, reason: from getter */
    public final m getResponseInit() {
        return this.responseInit;
    }

    /* JADX INFO: renamed from: G0, reason: from getter */
    public final o getSink() {
        return this.sink;
    }

    public final void R0() {
        if (N0(p.INITIALIZED)) {
            return;
        }
        X0(p.STARTED);
    }

    public final void W0(NativeRequestRedirect nativeRequestRedirect) {
        this.redirectMode = nativeRequestRedirect;
    }

    public final byte[] Y0() {
        p pVar = p.RESPONSE_RECEIVED;
        p pVar2 = p.BODY_COMPLETED;
        if (N0(pVar, pVar2)) {
            return null;
        }
        if (M0() == pVar) {
            X0(p.BODY_STREAMING_STARTED);
            b("didReceiveResponseData", this.sink.b());
        } else if (M0() == pVar2) {
            return this.sink.b();
        }
        return null;
    }

    public final void Z0(final List states, final Function1 callback) {
        n.g(states, "states");
        n.g(callback, "callback");
        if (states.contains(M0())) {
            callback.c(M0());
        } else {
            this.stateChangeOnceListeners.add(new Function1() { // from class: n9.l
                @Override // kotlin.jvm.functions.Function1
                public final Object c(Object obj) {
                    return Boolean.valueOf(NativeResponse.a1(states, callback, (p) obj));
                }
            });
        }
    }

    @Override // expo.modules.kotlin.sharedobjects.SharedObject
    public void a() {
        this.sink.b();
        super.a();
    }

    @Override // Hc.InterfaceC0922f
    public void e(InterfaceC0921e call, IOException e10) {
        n.g(call, "call");
        n.g(e10, "e");
        if (n.c(e10.getMessage(), "Canceled")) {
            return;
        }
        p pVar = p.STARTED;
        p pVar2 = p.RESPONSE_RECEIVED;
        p pVar3 = p.BODY_STREAMING_STARTED;
        if (N0(pVar, pVar2, pVar3, p.BODY_STREAMING_CANCELED)) {
            return;
        }
        if (M0() == pVar3) {
            b("didFailWithError", p095g9.e.a(e10));
        }
        this.error = e10;
        X0(p.ERROR_RECEIVED);
        b("readyForJSFinalization", new Object[0]);
    }

    @Override // Hc.InterfaceC0922f
    public void m(InterfaceC0921e call, D response) {
        n.g(call, "call");
        n.g(response, "response");
        if (!response.T() || this.redirectMode != NativeRequestRedirect.ERROR) {
            this.responseInit = p0(response);
            X0(p.RESPONSE_RECEIVED);
            AbstractC3149k.d(this.coroutineScope, C3134c0.b(), null, new b(response, this, null), 2, null);
            return;
        }
        response.close();
        g gVar = new g();
        this.error = gVar;
        if (M0() == p.BODY_STREAMING_STARTED) {
            b("didFailWithError", p095g9.e.a(gVar));
        }
        X0(p.ERROR_RECEIVED);
        b("readyForJSFinalization", new Object[0]);
    }

    public final void o0() {
        if (N0(p.BODY_STREAMING_STARTED)) {
            return;
        }
        X0(p.BODY_STREAMING_CANCELED);
    }

    public final void r0() {
        h hVar = new h();
        this.error = hVar;
        if (M0() == p.BODY_STREAMING_STARTED) {
            b("didFailWithError", p095g9.e.a(hVar));
        }
        X0(p.ERROR_RECEIVED);
    }

    public final boolean v0() {
        return this.sink.c();
    }

    /* JADX INFO: renamed from: x0, reason: from getter */
    public final Exception getError() {
        return this.error;
    }
}
