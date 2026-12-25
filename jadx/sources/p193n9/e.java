package p193n9;

import Na.AbstractC1199u;
import U9.h;
import U9.i;
import W9.c;
import android.content.Context;
import android.util.Log;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.ReactContext;
import com.swmansion.reanimated.BuildConfig;
import expo.modules.fetch.NativeRequest;
import expo.modules.fetch.NativeRequestInit;
import expo.modules.fetch.NativeResponse;
import expo.modules.fetch.b;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import java.net.URL;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p012ab.a;
import p039ca.C1967b;
import p039ca.C1969d;
import p039ca.P;
import p039ca.X;
import p039ca.Y;
import p039ca.a0;
import p053d9.f;
import p064e6.d;
import p308vc.C3086d;
import p336xc.M;
import p336xc.N;
import p336xc.O;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u001b\u0010\u000b\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\b\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Ln9/e;", "LW9/c;", "<init>", "()V", "LW9/e;", "d", "()LW9/e;", "LHc/z;", "Lkotlin/Lazy;", "z", "()LHc/z;", "client", "Le6/d;", "e", "A", "()Le6/d;", "cookieHandler", "Le6/a;", "f", "B", "()Le6/a;", "cookieJarContainer", "Lxc/N;", "g", "C", "()Lxc/N;", "moduleCoroutineScope", "Lcom/facebook/react/bridge/ReactContext;", "D", "()Lcom/facebook/react/bridge/ReactContext;", "reactContext", "h", "a", "expo_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class e extends c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f39853i = e.class.getSimpleName();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Lazy client = Ma.j.b(new a() { // from class: n9.a
        @Override // p012ab.a
        public final Object invoke() {
            return e.w(this.f39848q);
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Lazy cookieHandler = Ma.j.b(new a() { // from class: n9.b
        @Override // p012ab.a
        public final Object invoke() {
            return e.x(this.f39849q);
        }
    });

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Lazy cookieJarContainer = Ma.j.b(new a() { // from class: n9.c
        @Override // p012ab.a
        public final Object invoke() {
            return e.y(this.f39850q);
        }
    });

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Lazy moduleCoroutineScope = Ma.j.b(new a() { // from class: n9.d
        @Override // p012ab.a
        public final Object invoke() {
            return e.E(this.f39851q);
        }
    });

    public static final class A implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final A f39858q = new A();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(NativeRequest.class);
        }
    }

    public static final class B implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "<destruct>");
            ((NativeRequest) objArr[0]).T();
            return Ma.D.f10906a;
        }
    }

    public static final class C implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C f39859q = new C();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(NativeRequest.class);
        }
    }

    public static final class D implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final D f39860q = new D();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(URL.class);
        }
    }

    public static final class E implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final E f39861q = new E();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(NativeRequestInit.class);
        }
    }

    public static final class F implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final F f39862q = new F();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.e(byte[].class);
        }
    }

    public static final class G implements Function2 {
        public G() {
        }

        public final void a(Object[] objArr, L9.s sVar) {
            p026bb.n.g(objArr, "<destruct>");
            p026bb.n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            Object obj3 = objArr[2];
            byte[] bArr = (byte[]) objArr[3];
            NativeRequest nativeRequest = (NativeRequest) obj;
            Hc.z zVarZ = e.this.z();
            nativeRequest.W(zVarZ, (URL) obj2, (NativeRequestInit) obj3, bArr);
            nativeRequest.getResponse().Z0(AbstractC1199u.o(p193n9.p.RESPONSE_RECEIVED, p193n9.p.ERROR_RECEIVED), new C2679d(sVar, nativeRequest));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((Object[]) obj, (L9.s) obj2);
            return Ma.D.f10906a;
        }
    }

    public static final class H implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final H f39864q = new H();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(NativeResponse.class);
        }
    }

    public static final class I implements Function1 {
        public I() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "<destruct>");
            return new NativeRequest(e.this.a(), (NativeResponse) objArr[0]);
        }
    }

    /* JADX INFO: renamed from: n9.e$b, reason: case insensitive filesystem */
    static final class C2677b implements Function1 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ NativeResponse f39866q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ L9.s f39867r;

        C2677b(NativeResponse nativeResponse, L9.s sVar) {
            this.f39866q = nativeResponse;
            this.f39867r = sVar;
        }

        public final void a(p193n9.p pVar) {
            p026bb.n.g(pVar, "it");
            this.f39867r.resolve(this.f39866q.getSink().b());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((p193n9.p) obj);
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: renamed from: n9.e$c, reason: case insensitive filesystem */
    static final class C2678c implements Function1 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ NativeResponse f39868q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ L9.s f39869r;

        C2678c(NativeResponse nativeResponse, L9.s sVar) {
            this.f39868q = nativeResponse;
            this.f39869r = sVar;
        }

        public final void a(p193n9.p pVar) {
            p026bb.n.g(pVar, "it");
            this.f39869r.resolve(new String(this.f39868q.getSink().b(), C3086d.f44783b));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((p193n9.p) obj);
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: renamed from: n9.e$d, reason: case insensitive filesystem */
    static final class C2679d implements Function1 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ L9.s f39870q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ NativeRequest f39871r;

        C2679d(L9.s sVar, NativeRequest nativeRequest) {
            this.f39870q = sVar;
            this.f39871r = nativeRequest;
        }

        public final void a(p193n9.p pVar) {
            CodedException iVar;
            CodedException unexpectedException;
            p026bb.n.g(pVar, "state");
            if (pVar == p193n9.p.RESPONSE_RECEIVED) {
                this.f39870q.b();
                return;
            }
            if (pVar == p193n9.p.ERROR_RECEIVED) {
                L9.s sVar = this.f39870q;
                Exception excX0 = this.f39871r.getResponse().getError();
                if (excX0 == null) {
                    iVar = new i();
                } else if (excX0 instanceof CodedException) {
                    iVar = (CodedException) excX0;
                } else {
                    if (excX0 instanceof p053d9.a) {
                        p053d9.a aVar = (p053d9.a) excX0;
                        String strA = aVar.a();
                        p026bb.n.f(strA, "getCode(...)");
                        unexpectedException = new CodedException(strA, aVar.getMessage(), aVar.getCause());
                    } else {
                        unexpectedException = new UnexpectedException(excX0);
                    }
                    iVar = unexpectedException;
                }
                sVar.h(iVar);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((p193n9.p) obj);
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: renamed from: n9.e$e, reason: collision with other inner class name */
    public static final class C0531e implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C0531e f39872q = new C0531e();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(NativeResponse.class);
        }
    }

    /* JADX INFO: renamed from: n9.e$f, reason: case insensitive filesystem */
    public static final class C2680f implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2680f f39873q = new C2680f();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(NativeRequest.class);
        }
    }

    /* JADX INFO: renamed from: n9.e$g, reason: case insensitive filesystem */
    public static final class C2681g implements a {
        public C2681g() {
        }

        public final void a() {
            e.this.B().d(new Hc.w(e.this.A()));
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: renamed from: n9.e$h, reason: case insensitive filesystem */
    public static final class C2682h implements a {
        public C2682h() {
        }

        public final void a() {
            e.this.A().f();
            e.this.B().a();
            try {
                O.c(e.this.C(), new f(null, 1, null));
            } catch (IllegalStateException unused) {
                Log.e(e.f39853i, "The scope does not have a job in it");
            }
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: renamed from: n9.e$i, reason: case insensitive filesystem */
    public static final class C2683i implements Function2 {
        /* JADX WARN: Multi-variable type inference failed */
        public final void a(Object[] objArr, L9.s sVar) {
            p026bb.n.g(objArr, "<unused var>");
            p026bb.n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            ((NativeResponse) sVar).Y0();
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((Object[]) obj, (L9.s) obj2);
            return Ma.D.f10906a;
        }
    }

    public static final class j implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final j f39876q = new j();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(NativeResponse.class);
        }
    }

    public static final class k implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "<destruct>");
            return ((NativeResponse) objArr[0]).Y0();
        }
    }

    public static final class l implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final l f39877q = new l();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(NativeResponse.class);
        }
    }

    public static final class m implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final m f39878q = new m();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(String.class);
        }
    }

    public static final class n implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "<destruct>");
            Object obj = objArr[0];
            ((NativeResponse) obj).o0();
            return Ma.D.f10906a;
        }
    }

    public static final class o implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final o f39879q = new o();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(NativeResponse.class);
        }
    }

    public static final class p implements Function2 {
        public final void a(Object[] objArr, L9.s sVar) {
            p026bb.n.g(objArr, "<destruct>");
            p026bb.n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            NativeResponse nativeResponse = (NativeResponse) objArr[0];
            nativeResponse.Z0(AbstractC1199u.e(p193n9.p.BODY_COMPLETED), new C2677b(nativeResponse, sVar));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((Object[]) obj, (L9.s) obj2);
            return Ma.D.f10906a;
        }
    }

    public static final class q implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final q f39880q = new q();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(NativeResponse.class);
        }
    }

    public static final class r implements Function2 {
        public final void a(Object[] objArr, L9.s sVar) {
            p026bb.n.g(objArr, "<destruct>");
            p026bb.n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            NativeResponse nativeResponse = (NativeResponse) objArr[0];
            nativeResponse.Z0(AbstractC1199u.e(p193n9.p.BODY_COMPLETED), new C2678c(nativeResponse, sVar));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((Object[]) obj, (L9.s) obj2);
            return Ma.D.f10906a;
        }
    }

    public static final class s implements Function1 {
        public s() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "it");
            return new NativeResponse(e.this.a(), e.this.C());
        }
    }

    public static final class t implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "it");
            return Boolean.valueOf(((NativeResponse) objArr[0]).v0());
        }
    }

    public static final class u implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            List listA;
            p026bb.n.g(objArr, "it");
            p193n9.m mVarB0 = ((NativeResponse) objArr[0]).getResponseInit();
            return (mVarB0 == null || (listA = mVarB0.a()) == null) ? AbstractC1199u.l() : listA;
        }
    }

    public static final class v implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "it");
            p193n9.m mVarB0 = ((NativeResponse) objArr[0]).getResponseInit();
            return Integer.valueOf(mVarB0 != null ? mVarB0.c() : -1);
        }
    }

    public static final class w implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            String strD;
            p026bb.n.g(objArr, "it");
            p193n9.m mVarB0 = ((NativeResponse) objArr[0]).getResponseInit();
            return (mVarB0 == null || (strD = mVarB0.d()) == null) ? "" : strD;
        }
    }

    public static final class x implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            String strE;
            p026bb.n.g(objArr, "it");
            p193n9.m mVarB0 = ((NativeResponse) objArr[0]).getResponseInit();
            return (mVarB0 == null || (strE = mVarB0.e()) == null) ? "" : strE;
        }
    }

    public static final class y implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "it");
            p193n9.m mVarB0 = ((NativeResponse) objArr[0]).getResponseInit();
            return Boolean.valueOf(mVarB0 != null ? mVarB0.b() : false);
        }
    }

    public static final class z implements Function2 {
        /* JADX WARN: Multi-variable type inference failed */
        public final void a(Object[] objArr, L9.s sVar) {
            p026bb.n.g(objArr, "<unused var>");
            p026bb.n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            ((NativeRequest) sVar).T();
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((Object[]) obj, (L9.s) obj2);
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final d A() {
        return (d) this.cookieHandler.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p064e6.a B() {
        return (p064e6.a) this.cookieJarContainer.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final N C() {
        return (N) this.moduleCoroutineScope.getValue();
    }

    private final ReactContext D() throws T9.k {
        Context contextY = a().y();
        ReactContext reactContext = contextY instanceof ReactContext ? (ReactContext) contextY : null;
        if (reactContext != null) {
            return reactContext;
        }
        throw new T9.k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final N E(e eVar) {
        return O.a(eVar.a().v().getCoroutineContext().R0(new M("expo.modules.fetch.CoroutineScope")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Hc.z w(e eVar) {
        return p064e6.e.b(eVar.D()).E().a(new b(eVar.D())).c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d x(e eVar) {
        return new d(eVar.D());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p064e6.a y(e eVar) {
        Hc.n nVarR = eVar.z().r();
        p026bb.n.e(nVarR, "null cannot be cast to non-null type com.facebook.react.modules.network.CookieJarContainer");
        return (p064e6.a) nVarR;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Hc.z z() {
        return (Hc.z) this.client.getValue();
    }

    @Override // W9.c
    public W9.e d() {
        C1967b c1967b;
        U9.a sVar;
        U9.a nVar;
        C1967b c1967b2;
        U9.a nVar2;
        U9.a fVar;
        Class<NativeResponse> cls = NativeResponse.class;
        p018b3.a.c("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            W9.d dVar = new W9.d(this);
            dVar.u("ExpoFetchModule");
            Map mapY = dVar.y();
            S9.f fVar2 = S9.f.MODULE_CREATE;
            mapY.put(fVar2, new S9.a(fVar2, new C2681g()));
            Map mapY2 = dVar.y();
            S9.f fVar3 = S9.f.MODULE_DESTROY;
            mapY2.put(fVar3, new S9.a(fVar3, new C2682h()));
            p125ib.d dVarB = p026bb.E.b(cls);
            c cVarZ = dVar.z();
            if (cVarZ == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            L9.c cVarA = cVarZ.a();
            String simpleName = Za.a.b(dVarB).getSimpleName();
            p026bb.n.f(simpleName, "getSimpleName(...)");
            C1969d c1969d = C1969d.f27873a;
            p125ib.d dVarB2 = p026bb.E.b(cls);
            Boolean bool = Boolean.FALSE;
            C1967b c1967b3 = (C1967b) c1969d.a().get(new Pair(dVarB2, bool));
            if (c1967b3 == null) {
                c1967b = new C1967b(new P(p026bb.E.b(cls), false, C0531e.f39872q), null);
            } else {
                c1967b = c1967b3;
            }
            P9.c cVar = new P9.c(cVarA, simpleName, dVarB, c1967b, dVar.p());
            C1967b[] c1967bArr = new C1967b[0];
            Y y10 = Y.f27864a;
            X x10 = (X) y10.a().get(p026bb.E.b(r11));
            if (x10 == null) {
                x10 = new X(p026bb.E.b(r11));
                y10.a().put(p026bb.E.b(Object.class), x10);
            }
            cVar.A(new U9.r("constructor", c1967bArr, x10, new s()));
            if (p026bb.n.c(cls, L9.s.class)) {
                sVar = new U9.f("startStreaming", new C1967b[0], new C2683i());
                cVar = cVar;
                cls = cls;
            } else {
                a0 a0VarP = cVar.p();
                C1967b c1967b4 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(cls), bool));
                if (c1967b4 == null) {
                    c1967b4 = new C1967b(new P(p026bb.E.b(cls), false, j.f39876q), a0VarP);
                }
                sVar = new U9.s("startStreaming", new C1967b[]{c1967b4}, new k());
            }
            cVar.n().put("startStreaming", sVar);
            a0 a0VarP2 = cVar.p();
            C1967b c1967b5 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(cls), bool));
            if (c1967b5 == null) {
                c1967b5 = new C1967b(new P(p026bb.E.b(cls), false, l.f39877q), a0VarP2);
            }
            C1967b c1967b6 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(String.class), bool));
            if (c1967b6 == null) {
                c1967b6 = new C1967b(new P(p026bb.E.b(String.class), false, m.f39878q), a0VarP2);
            }
            C1967b[] c1967bArr2 = {c1967b5, c1967b6};
            n nVar3 = new n();
            Class cls2 = Integer.TYPE;
            boolean zC = p026bb.n.c(Ma.D.class, cls2);
            Class cls3 = Float.TYPE;
            Class cls4 = Double.TYPE;
            Class cls5 = Boolean.TYPE;
            if (zC) {
                nVar = new U9.l("cancelStreaming", c1967bArr2, nVar3);
            } else if (p026bb.n.c(Ma.D.class, cls5)) {
                nVar = new h("cancelStreaming", c1967bArr2, nVar3);
            } else if (p026bb.n.c(Ma.D.class, cls4)) {
                nVar = new i("cancelStreaming", c1967bArr2, nVar3);
            } else if (p026bb.n.c(Ma.D.class, cls3)) {
                nVar = new U9.j("cancelStreaming", c1967bArr2, nVar3);
            } else {
                nVar = p026bb.n.c(Ma.D.class, String.class) ? new U9.n("cancelStreaming", c1967bArr2, nVar3) : new U9.s("cancelStreaming", c1967bArr2, nVar3);
            }
            cVar.n().put("cancelStreaming", nVar);
            X9.n nVar4 = new X9.n(cVar.z().g(), "bodyUsed");
            C1967b[] c1967bArr3 = {new C1967b(nVar4.d(), null, 2, null)};
            X x11 = (X) y10.a().get(p026bb.E.b(r9));
            if (x11 == null) {
                x11 = new X(p026bb.E.b(r9));
                y10.a().put(p026bb.E.b(Boolean.class), x11);
            }
            U9.r rVar = new U9.r("get", c1967bArr3, x11, new t());
            rVar.l(nVar4.d());
            rVar.k(true);
            nVar4.b(rVar);
            cVar.r().put("bodyUsed", nVar4);
            X9.n nVar5 = new X9.n(cVar.z().g(), "_rawHeaders");
            C1967b[] c1967bArr4 = {new C1967b(nVar5.d(), null, 2, null)};
            X x12 = (X) y10.a().get(p026bb.E.b(List.class));
            if (x12 == null) {
                x12 = new X(p026bb.E.b(List.class));
                y10.a().put(p026bb.E.b(List.class), x12);
            }
            U9.r rVar2 = new U9.r("get", c1967bArr4, x12, new u());
            rVar2.l(nVar5.d());
            rVar2.k(true);
            nVar5.b(rVar2);
            cVar.r().put("_rawHeaders", nVar5);
            X9.n nVar6 = new X9.n(cVar.z().g(), "status");
            C1967b[] c1967bArr5 = {new C1967b(nVar6.d(), null, 2, null)};
            X x13 = (X) y10.a().get(p026bb.E.b(Integer.class));
            if (x13 == null) {
                x13 = new X(p026bb.E.b(Integer.class));
                y10.a().put(p026bb.E.b(Integer.class), x13);
            }
            U9.r rVar3 = new U9.r("get", c1967bArr5, x13, new v());
            rVar3.l(nVar6.d());
            rVar3.k(true);
            nVar6.b(rVar3);
            cVar.r().put("status", nVar6);
            X9.n nVar7 = new X9.n(cVar.z().g(), "statusText");
            C1967b[] c1967bArr6 = {new C1967b(nVar7.d(), null, 2, null)};
            X x14 = (X) y10.a().get(p026bb.E.b(String.class));
            if (x14 == null) {
                x14 = new X(p026bb.E.b(String.class));
                y10.a().put(p026bb.E.b(String.class), x14);
            }
            U9.r rVar4 = new U9.r("get", c1967bArr6, x14, new w());
            rVar4.l(nVar7.d());
            rVar4.k(true);
            nVar7.b(rVar4);
            cVar.r().put("statusText", nVar7);
            X9.n nVar8 = new X9.n(cVar.z().g(), "url");
            C1967b[] c1967bArr7 = {new C1967b(nVar8.d(), null, 2, null)};
            X x15 = (X) y10.a().get(p026bb.E.b(String.class));
            if (x15 == null) {
                x15 = new X(p026bb.E.b(String.class));
                y10.a().put(p026bb.E.b(String.class), x15);
            }
            U9.r rVar5 = new U9.r("get", c1967bArr7, x15, new x());
            rVar5.l(nVar8.d());
            rVar5.k(true);
            nVar8.b(rVar5);
            cVar.r().put("url", nVar8);
            X9.n nVar9 = new X9.n(cVar.z().g(), "redirected");
            C1967b[] c1967bArr8 = {new C1967b(nVar9.d(), null, 2, null)};
            X x16 = (X) y10.a().get(p026bb.E.b(r9));
            if (x16 == null) {
                x16 = new X(p026bb.E.b(r9));
                y10.a().put(p026bb.E.b(r9), x16);
            }
            U9.r rVar6 = new U9.r("get", c1967bArr8, x16, new y());
            rVar6.l(nVar9.d());
            rVar6.k(true);
            nVar9.b(rVar6);
            cVar.r().put("redirected", nVar9);
            a0 a0VarP3 = cVar.p();
            C1967b c1967b7 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(cls), bool));
            if (c1967b7 == null) {
                c1967b7 = new C1967b(new P(p026bb.E.b(cls), false, o.f39879q), a0VarP3);
            }
            cVar.n().put("arrayBuffer", new U9.f("arrayBuffer", new C1967b[]{c1967b7}, new p()));
            a0 a0VarP4 = cVar.p();
            C1967b c1967b8 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(cls), bool));
            if (c1967b8 == null) {
                c1967b8 = new C1967b(new P(p026bb.E.b(cls), false, q.f39880q), a0VarP4);
            }
            cVar.n().put("text", new U9.f("text", new C1967b[]{c1967b8}, new r()));
            dVar.x().add(cVar.w());
            p125ib.d dVarB3 = p026bb.E.b(r12);
            c cVarZ2 = dVar.z();
            if (cVarZ2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            L9.c cVarA2 = cVarZ2.a();
            String simpleName2 = Za.a.b(dVarB3).getSimpleName();
            p026bb.n.f(simpleName2, "getSimpleName(...)");
            C1967b c1967b9 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r12), bool));
            if (c1967b9 == null) {
                c1967b2 = new C1967b(new P(p026bb.E.b(r12), false, C2680f.f39873q), null);
            } else {
                c1967b2 = c1967b9;
            }
            P9.c cVar2 = new P9.c(cVarA2, simpleName2, dVarB3, c1967b2, dVar.p());
            a0 a0VarP5 = cVar2.p();
            C1967b c1967b10 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(cls), bool));
            if (c1967b10 == null) {
                c1967b10 = new C1967b(new P(p026bb.E.b(cls), false, H.f39864q), a0VarP5);
            }
            C1967b[] c1967bArr9 = {c1967b10};
            X x17 = (X) y10.a().get(p026bb.E.b(r11));
            if (x17 == null) {
                x17 = new X(p026bb.E.b(r11));
                y10.a().put(p026bb.E.b(r11), x17);
            }
            cVar2.A(new U9.r("constructor", c1967bArr9, x17, new I()));
            a0 a0VarP6 = cVar2.p();
            C1967b c1967b11 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r12), bool));
            if (c1967b11 == null) {
                c1967b11 = new C1967b(new P(p026bb.E.b(r12), false, C.f39859q), a0VarP6);
            }
            C1967b c1967b12 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(URL.class), bool));
            if (c1967b12 == null) {
                c1967b12 = new C1967b(new P(p026bb.E.b(URL.class), false, D.f39860q), a0VarP6);
            }
            C1967b c1967b13 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(NativeRequestInit.class), bool));
            if (c1967b13 == null) {
                c1967b13 = new C1967b(new P(p026bb.E.b(NativeRequestInit.class), false, E.f39861q), a0VarP6);
            }
            C1967b c1967b14 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(byte[].class), Boolean.TRUE));
            if (c1967b14 == null) {
                c1967b14 = new C1967b(new P(p026bb.E.b(byte[].class), true, F.f39862q), a0VarP6);
            }
            r2.n().put("start", new U9.f("start", new C1967b[]{c1967b11, c1967b12, c1967b13, c1967b14}, new G()));
            if (p026bb.n.c(NativeRequest.class, L9.s.class)) {
                fVar = new U9.f("cancel", new C1967b[0], new z());
            } else {
                a0 a0VarP7 = r2.p();
                C1967b c1967b15 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(NativeRequest.class), bool));
                if (c1967b15 == null) {
                    c1967b15 = new C1967b(new P(p026bb.E.b(NativeRequest.class), false, A.f39858q), a0VarP7);
                }
                C1967b[] c1967bArr10 = {c1967b15};
                B b10 = new B();
                if (p026bb.n.c(Ma.D.class, cls2)) {
                    nVar2 = new U9.l("cancel", c1967bArr10, b10);
                } else if (p026bb.n.c(Ma.D.class, cls5)) {
                    nVar2 = new h("cancel", c1967bArr10, b10);
                } else if (p026bb.n.c(Ma.D.class, cls4)) {
                    nVar2 = new i("cancel", c1967bArr10, b10);
                } else if (p026bb.n.c(Ma.D.class, cls3)) {
                    nVar2 = new U9.j("cancel", c1967bArr10, b10);
                } else {
                    nVar2 = p026bb.n.c(Ma.D.class, String.class) ? new U9.n("cancel", c1967bArr10, b10) : new U9.s("cancel", c1967bArr10, b10);
                }
                fVar = nVar2;
            }
            r2.n().put("cancel", fVar);
            dVar.x().add(cVar2.w());
            W9.e eVarW = dVar.w();
            p018b3.a.f();
            return eVarW;
        } catch (Throwable th) {
            p018b3.a.f();
            throw th;
        }
    }
}
