package p290u8;

import Na.O;
import S9.f;
import W9.c;
import W9.d;
import android.content.Context;
import android.util.Log;
import com.swmansion.reanimated.BuildConfig;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;
import p012ab.a;
import p039ca.C1967b;
import p039ca.C1969d;
import p039ca.P;
import p039ca.X;
import p039ca.Y;
import p039ca.a0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00052\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lu8/e;", "LW9/c;", "<init>", "()V", "LW9/e;", "d", "()LW9/e;", "Landroid/content/Context;", "o", "()Landroid/content/Context;", "context", "a", "call-engine_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class e extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final C2977a f43508d = new C2977a(null);

    public static final class A implements Function1 {
        public A() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "it");
            return i.f43545a.d(e.this.o());
        }
    }

    public static final class B implements Function1 {
        public B() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "it");
            return Boolean.valueOf(h.f43543a.c(e.this.o()));
        }
    }

    public static final class C implements Function1 {
        public C() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "it");
            return Boolean.valueOf(i.f43545a.e(e.this.o()));
        }
    }

    public static final class D implements Function1 {
        public D() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "it");
            return i.f43545a.h(e.this.o());
        }
    }

    public static final class E implements Function1 {
        public E() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "it");
            return Boolean.valueOf(p290u8.n.f43559a.f(e.this.o()));
        }
    }

    public static final class F implements Function1 {
        public F() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "it");
            return p290u8.n.f43559a.j(e.this.o());
        }
    }

    public static final class G implements Function1 {
        public G() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "it");
            return p290u8.n.f43559a.e(e.this.o());
        }
    }

    public static final class H implements a {
        public H() {
        }

        public final void a() {
            p290u8.j.f43547a.b(e.this.new C2978b());
            Context contextY = e.this.a().y();
            if (contextY != null) {
                new Thread(new RunnableC2979c(contextY), "CallEngine-startup").start();
            }
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Ma.D.f10906a;
        }
    }

    public static final class I implements a {
        public final void a() {
            p290u8.j.f43547a.b(null);
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: renamed from: u8.e$a, reason: case insensitive filesystem */
    private static final class C2977a {
        public /* synthetic */ C2977a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C2977a() {
        }
    }

    /* JADX INFO: renamed from: u8.e$b, reason: case insensitive filesystem */
    static final class C2978b implements Function1 {
        C2978b() {
        }

        public final void a(String str) {
            p026bb.n.g(str, "reason");
            e.this.j("onScheduledCallsChanged", O.f(Ma.v.a("reason", str)));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((String) obj);
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: renamed from: u8.e$c, reason: case insensitive filesystem */
    static final class RunnableC2979c implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Context f43518q;

        RunnableC2979c(Context context) {
            this.f43518q = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                p290u8.n.f43559a.f(this.f43518q);
                h.f43543a.h(this.f43518q);
            } catch (Throwable th) {
                Log.e("CallEngine", "startup registration failed", th);
            }
        }
    }

    /* JADX INFO: renamed from: u8.e$d, reason: case insensitive filesystem */
    public static final class C2980d implements Function1 {
        public C2980d() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "it");
            return Boolean.valueOf(p290u8.n.f43559a.h(e.this.o()));
        }
    }

    /* JADX INFO: renamed from: u8.e$e, reason: collision with other inner class name */
    public static final class C0590e implements Function1 {
        public C0590e() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "it");
            return p290u8.n.f43559a.p(e.this.o());
        }
    }

    /* JADX INFO: renamed from: u8.e$f, reason: case insensitive filesystem */
    public static final class C2981f implements Function1 {
        public C2981f() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "it");
            return Double.valueOf(p290u8.n.f43559a.m(e.this.o()));
        }
    }

    /* JADX INFO: renamed from: u8.e$g, reason: case insensitive filesystem */
    public static final class C2982g implements Function1 {
        public C2982g() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "it");
            return Double.valueOf(com.lalstef.p042selfcall.callengine.a.f33203a.b(e.this.o()));
        }
    }

    /* JADX INFO: renamed from: u8.e$h, reason: case insensitive filesystem */
    public static final class C2983h implements Function1 {
        public C2983h() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "it");
            return Boolean.valueOf(com.lalstef.p042selfcall.callengine.a.f33203a.c(e.this.o()));
        }
    }

    /* JADX INFO: renamed from: u8.e$i, reason: case insensitive filesystem */
    public static final class C2984i implements Function1 {
        public C2984i() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "<destruct>");
            return Boolean.valueOf(i.f43545a.n(e.this.o(), (String) objArr[0]));
        }
    }

    public static final class j implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final j f43525q = new j();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(String.class);
        }
    }

    public static final class k implements Function1 {
        public k() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "<destruct>");
            return Boolean.valueOf(p290u8.n.f43559a.o(e.this.o(), (String) objArr[0]));
        }
    }

    public static final class l implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final l f43527q = new l();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(String.class);
        }
    }

    public static final class m implements Function1 {
        public m() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "<destruct>");
            h.f43543a.i(e.this.o(), new JSONObject((String) objArr[0]));
            return Ma.D.f10906a;
        }
    }

    public static final class n implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final n f43529q = new n();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(String.class);
        }
    }

    public static final class o implements Function1 {
        public o() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "<destruct>");
            h.f43543a.d(e.this.o(), (String) objArr[0]);
            return Ma.D.f10906a;
        }
    }

    public static final class p implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final p f43531q = new p();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(String.class);
        }
    }

    public static final class q implements Function1 {
        public q() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "<destruct>");
            return Boolean.valueOf(d.f43507a.b(e.this.o(), p290u8.q.f43565f.a((String) objArr[0])));
        }
    }

    public static final class r implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final r f43533q = new r();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(Boolean.TYPE);
        }
    }

    public static final class s implements Function1 {
        public s() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "<destruct>");
            i.f43545a.m(e.this.o(), ((Boolean) objArr[0]).booleanValue());
            return Ma.D.f10906a;
        }
    }

    public static final class t implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final t f43535q = new t();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.e(String.class);
        }
    }

    public static final class u implements Function1 {
        public u() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "it");
            return p290u8.n.f43559a.q(e.this.o());
        }
    }

    public static final class v implements Function1 {
        public v() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "it");
            p290u8.n.f43559a.i(e.this.o());
            return Ma.D.f10906a;
        }
    }

    public static final class w implements Function1 {
        public w() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "it");
            p290u8.n.f43559a.c(e.this.o());
            return Ma.D.f10906a;
        }
    }

    public static final class x implements Function1 {
        public x() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "it");
            com.lalstef.p042selfcall.callengine.a.f33203a.a(e.this.o());
            return Ma.D.f10906a;
        }
    }

    public static final class y implements Function1 {
        public y() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "it");
            h.f43543a.e(e.this.o());
            return Ma.D.f10906a;
        }
    }

    public static final class z implements Function1 {
        public z() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "it");
            return i.f43545a.l(e.this.o());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Context o() throws T9.k {
        Context contextY = a().y();
        if (contextY != null) {
            return contextY;
        }
        throw new T9.k();
    }

    @Override // W9.c
    public W9.e d() {
        p018b3.a.c("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            d dVar = new d(this);
            dVar.u("CallEngine");
            dVar.g("onScheduledCallsChanged");
            Map mapY = dVar.y();
            f fVar = f.MODULE_CREATE;
            mapY.put(fVar, new S9.a(fVar, new H()));
            Map mapY2 = dVar.y();
            f fVar2 = f.MODULE_DESTROY;
            mapY2.put(fVar2, new S9.a(fVar2, new I()));
            a0 a0VarP = dVar.p();
            C1969d c1969d = C1969d.f27873a;
            p125ib.d dVarB = p026bb.E.b(String.class);
            Boolean bool = Boolean.FALSE;
            C1967b c1967b = (C1967b) c1969d.a().get(new Pair(dVarB, bool));
            if (c1967b == null) {
                c1967b = new C1967b(new P(p026bb.E.b(String.class), false, l.f43527q), a0VarP);
            }
            C1967b[] c1967bArr = {c1967b};
            Y y10 = Y.f27864a;
            X x10 = (X) y10.a().get(p026bb.E.b(Ma.D.class));
            if (x10 == null) {
                x10 = new X(p026bb.E.b(Ma.D.class));
                y10.a().put(p026bb.E.b(Ma.D.class), x10);
            }
            dVar.s().put("scheduleCall", new U9.r("scheduleCall", c1967bArr, x10, new m()));
            a0 a0VarP2 = dVar.p();
            C1967b c1967b2 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(String.class), bool));
            if (c1967b2 == null) {
                c1967b2 = new C1967b(new P(p026bb.E.b(String.class), false, n.f43529q), a0VarP2);
            }
            C1967b[] c1967bArr2 = {c1967b2};
            X x11 = (X) y10.a().get(p026bb.E.b(r0));
            if (x11 == null) {
                x11 = new X(p026bb.E.b(r0));
                y10.a().put(p026bb.E.b(Ma.D.class), x11);
            }
            dVar.s().put("cancelCall", new U9.r("cancelCall", c1967bArr2, x11, new o()));
            C1967b[] c1967bArr3 = new C1967b[0];
            X x12 = (X) y10.a().get(p026bb.E.b(Object.class));
            if (x12 == null) {
                x12 = new X(p026bb.E.b(Object.class));
                y10.a().put(p026bb.E.b(Object.class), x12);
            }
            dVar.s().put("cancelAllCalls", new U9.r("cancelAllCalls", c1967bArr3, x12, new y()));
            C1967b[] c1967bArr4 = new C1967b[0];
            X x13 = (X) y10.a().get(p026bb.E.b(Object.class));
            if (x13 == null) {
                x13 = new X(p026bb.E.b(Object.class));
                y10.a().put(p026bb.E.b(Object.class), x13);
            }
            dVar.s().put("getScheduledCalls", new U9.r("getScheduledCalls", c1967bArr4, x13, new z()));
            C1967b[] c1967bArr5 = new C1967b[0];
            X x14 = (X) y10.a().get(p026bb.E.b(Object.class));
            if (x14 == null) {
                x14 = new X(p026bb.E.b(Object.class));
                y10.a().put(p026bb.E.b(Object.class), x14);
            }
            dVar.s().put("drainFiredCalls", new U9.r("drainFiredCalls", c1967bArr5, x14, new A()));
            C1967b[] c1967bArr6 = new C1967b[0];
            X x15 = (X) y10.a().get(p026bb.E.b(Object.class));
            if (x15 == null) {
                x15 = new X(p026bb.E.b(Object.class));
                y10.a().put(p026bb.E.b(Object.class), x15);
            }
            dVar.s().put("canScheduleExactAlarms", new U9.r("canScheduleExactAlarms", c1967bArr6, x15, new B()));
            a0 a0VarP3 = dVar.p();
            C1967b c1967b3 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(String.class), bool));
            if (c1967b3 == null) {
                c1967b3 = new C1967b(new P(p026bb.E.b(String.class), false, p.f43531q), a0VarP3);
            }
            C1967b[] c1967bArr7 = {c1967b3};
            X x16 = (X) y10.a().get(p026bb.E.b(Boolean.class));
            if (x16 == null) {
                x16 = new X(p026bb.E.b(Boolean.class));
                y10.a().put(p026bb.E.b(Boolean.class), x16);
            }
            dVar.s().put("ringNow", new U9.r("ringNow", c1967bArr7, x16, new q()));
            C1967b[] c1967bArr8 = new C1967b[0];
            X x17 = (X) y10.a().get(p026bb.E.b(Object.class));
            if (x17 == null) {
                x17 = new X(p026bb.E.b(Object.class));
                y10.a().put(p026bb.E.b(Object.class), x17);
            }
            dVar.s().put("isPaused", new U9.r("isPaused", c1967bArr8, x17, new C()));
            a0 a0VarP4 = dVar.p();
            C1967b c1967b4 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(Boolean.class), bool));
            if (c1967b4 == null) {
                c1967b4 = new C1967b(new P(p026bb.E.b(Boolean.class), false, r.f43533q), a0VarP4);
            }
            C1967b[] c1967bArr9 = {c1967b4};
            X x18 = (X) y10.a().get(p026bb.E.b(r0));
            if (x18 == null) {
                x18 = new X(p026bb.E.b(r0));
                y10.a().put(p026bb.E.b(r0), x18);
            }
            dVar.s().put("setPaused", new U9.r("setPaused", c1967bArr9, x18, new s()));
            C1967b[] c1967bArr10 = new C1967b[0];
            X x19 = (X) y10.a().get(p026bb.E.b(Object.class));
            if (x19 == null) {
                x19 = new X(p026bb.E.b(Object.class));
                y10.a().put(p026bb.E.b(Object.class), x19);
            }
            dVar.s().put("getPreparedCall", new U9.r("getPreparedCall", c1967bArr10, x19, new D()));
            a0 a0VarP5 = dVar.p();
            C1967b c1967b5 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(String.class), Boolean.TRUE));
            if (c1967b5 == null) {
                c1967b5 = new C1967b(new P(p026bb.E.b(String.class), true, t.f43535q), a0VarP5);
            }
            C1967b[] c1967bArr11 = {c1967b5};
            X x20 = (X) y10.a().get(p026bb.E.b(Boolean.class));
            if (x20 == null) {
                x20 = new X(p026bb.E.b(Boolean.class));
                y10.a().put(p026bb.E.b(Boolean.class), x20);
            }
            dVar.s().put("setPreparedCall", new U9.r("setPreparedCall", c1967bArr11, x20, new C2984i()));
            C1967b[] c1967bArr12 = new C1967b[0];
            X x21 = (X) y10.a().get(p026bb.E.b(Object.class));
            if (x21 == null) {
                x21 = new X(p026bb.E.b(Object.class));
                y10.a().put(p026bb.E.b(Object.class), x21);
            }
            dVar.s().put("ensurePhoneAccountRegistered", new U9.r("ensurePhoneAccountRegistered", c1967bArr12, x21, new E()));
            C1967b[] c1967bArr13 = new C1967b[0];
            X x22 = (X) y10.a().get(p026bb.E.b(Object.class));
            if (x22 == null) {
                x22 = new X(p026bb.E.b(Object.class));
                y10.a().put(p026bb.E.b(Object.class), x22);
            }
            dVar.s().put("getPhoneAccountLabel", new U9.r("getPhoneAccountLabel", c1967bArr13, x22, new F()));
            C1967b[] c1967bArr14 = new C1967b[0];
            X x23 = (X) y10.a().get(p026bb.E.b(Object.class));
            if (x23 == null) {
                x23 = new X(p026bb.E.b(Object.class));
                y10.a().put(p026bb.E.b(Object.class), x23);
            }
            dVar.s().put("getDefaultPhoneAccountLabel", new U9.r("getDefaultPhoneAccountLabel", c1967bArr14, x23, new G()));
            C1967b[] c1967bArr15 = new C1967b[0];
            X x24 = (X) y10.a().get(p026bb.E.b(Object.class));
            if (x24 == null) {
                x24 = new X(p026bb.E.b(Object.class));
                y10.a().put(p026bb.E.b(Object.class), x24);
            }
            dVar.s().put("getSuggestedPhoneAccountLabel", new U9.r("getSuggestedPhoneAccountLabel", c1967bArr15, x24, new u()));
            a0 a0VarP6 = dVar.p();
            C1967b c1967b6 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(String.class), bool));
            if (c1967b6 == null) {
                c1967b6 = new C1967b(new P(p026bb.E.b(String.class), false, j.f43525q), a0VarP6);
            }
            C1967b[] c1967bArr16 = {c1967b6};
            X x25 = (X) y10.a().get(p026bb.E.b(Boolean.class));
            if (x25 == null) {
                x25 = new X(p026bb.E.b(Boolean.class));
                y10.a().put(p026bb.E.b(Boolean.class), x25);
            }
            dVar.s().put("setPhoneAccountLabel", new U9.r("setPhoneAccountLabel", c1967bArr16, x25, new k()));
            dVar.n().put("hasPhoneAccount", new U9.s("hasPhoneAccount", new C1967b[0], new C2980d()));
            dVar.n().put("getPhoneAccountStatus", new U9.s("getPhoneAccountStatus", new C1967b[0], new C0590e()));
            C1967b[] c1967bArr17 = new C1967b[0];
            X x26 = (X) y10.a().get(p026bb.E.b(Object.class));
            if (x26 == null) {
                x26 = new X(p026bb.E.b(Object.class));
                y10.a().put(p026bb.E.b(Object.class), x26);
            }
            dVar.s().put("invalidatePhoneAccountVerification", new U9.r("invalidatePhoneAccountVerification", c1967bArr17, x26, new v()));
            dVar.n().put("getRejectedCallTimestamp", new U9.s("getRejectedCallTimestamp", new C1967b[0], new C2981f()));
            C1967b[] c1967bArr18 = new C1967b[0];
            X x27 = (X) y10.a().get(p026bb.E.b(Object.class));
            if (x27 == null) {
                x27 = new X(p026bb.E.b(Object.class));
                y10.a().put(p026bb.E.b(Object.class), x27);
            }
            dVar.s().put("clearRejectedCallMarker", new U9.r("clearRejectedCallMarker", c1967bArr18, x27, new w()));
            dVar.n().put("getDanglingCallTimestamp", new U9.s("getDanglingCallTimestamp", new C1967b[0], new C2982g()));
            C1967b[] c1967bArr19 = new C1967b[0];
            X x28 = (X) y10.a().get(p026bb.E.b(Object.class));
            if (x28 == null) {
                x28 = new X(p026bb.E.b(Object.class));
                y10.a().put(p026bb.E.b(Object.class), x28);
            }
            dVar.s().put("clearDanglingCallMarker", new U9.r("clearDanglingCallMarker", c1967bArr19, x28, new x()));
            dVar.n().put("isDndAccessGranted", new U9.s("isDndAccessGranted", new C1967b[0], new C2983h()));
            return dVar.w();
        } finally {
            p018b3.a.f();
        }
    }
}
