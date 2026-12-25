package M8;

import Na.AbstractC1193n;
import Na.AbstractC1199u;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.android.billingclient.api.AbstractC1991a;
import com.android.billingclient.api.AbstractC1997g;
import com.android.billingclient.api.C1993c;
import com.android.billingclient.api.C1994d;
import com.android.billingclient.api.C1995e;
import com.android.billingclient.api.C1998h;
import com.android.billingclient.api.C1999i;
import com.android.billingclient.api.C2000j;
import com.android.billingclient.api.C2001k;
import com.android.billingclient.api.C2002l;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import dev.hyo.openiap.listener.DeveloperProvidedBillingDetails;
import dev.hyo.openiap.listener.DeveloperProvidedBillingListener;
import dev.hyo.openiap.listener.OpenIapDeveloperProvidedBillingListener;
import dev.hyo.openiap.listener.OpenIapPurchaseErrorListener;
import dev.hyo.openiap.listener.OpenIapPurchaseUpdateListener;
import dev.hyo.openiap.listener.OpenIapSubscriptionBillingIssueListener;
import dev.hyo.openiap.listener.OpenIapUserChoiceBillingListener;
import dev.hyo.openiap.listener.UserChoiceBillingListener;
import dev.hyo.openiap.listener.UserChoiceDetails;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.AbstractC1954l;
import p327x3.AbstractC3108m;
import p327x3.AbstractC3110o;
import p327x3.AbstractC3114t;
import p327x3.AbstractC3116v;
import p327x3.AbstractC3118x;
import p327x3.C3097b;
import p327x3.C3111p;
import p327x3.C3115u;
import p327x3.InterfaceC3098c;
import p327x3.InterfaceC3099d;
import p327x3.InterfaceC3100e;
import p327x3.InterfaceC3101f;
import p327x3.InterfaceC3102g;
import p327x3.InterfaceC3104i;
import p327x3.InterfaceC3105j;
import p327x3.InterfaceC3106k;
import p327x3.InterfaceC3107l;
import p327x3.InterfaceC3109n;
import p327x3.InterfaceC3112q;
import p327x3.InterfaceC3113s;
import p327x3.InterfaceC3117w;
import p327x3.InterfaceC3119y;
import p327x3.InterfaceC3120z;
import p336xc.AbstractC3145i;
import p336xc.AbstractC3176y;
import p336xc.C3134c0;
import p336xc.C3157o;
import p336xc.InterfaceC3153m;
import p336xc.InterfaceC3172w;

/* JADX INFO: renamed from: M8.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1075i0 implements P0, p327x3.C {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final C1077b f10291T = new C1077b(null);

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final int f10292U = 8;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final Function2 f10293A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Function2 f10294B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final Function2 f10295C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final p012ab.o f10296D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final Function2 f10297E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final Function2 f10298F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final Function2 f10299G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final Function1 f10300H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final Function2 f10301I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final Function2 f10302J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final Function2 f10303K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final Function1 f10304L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private final Function2 f10305M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final Function1 f10306N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private final Function1 f10307O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final Function1 f10308P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final C1122p1 f10309Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private final M8.Q f10310R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private final H1 f10311S;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f10312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile UserChoiceBillingListener f10313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile DeveloperProvidedBillingListener f10314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile AbstractC1991a f10315d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f10316e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f10317f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final N8.h f10318g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private C1078c f10319h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final EnumC1056c f10320i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile EnumC1056c f10321j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private WeakReference f10322k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final N8.v f10323l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final p150k8.d f10324m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Activity f10325n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final CopyOnWriteArraySet f10326o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final CopyOnWriteArraySet f10327p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final CopyOnWriteArraySet f10328q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final CopyOnWriteArraySet f10329r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final CopyOnWriteArraySet f10330s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Set f10331t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private C1081f f10332u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Set f10333v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Function2 f10334w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Function1 f10335x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Function2 f10336y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Function2 f10337z;

    /* JADX INFO: renamed from: M8.i0$A */
    static final class A extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f10338u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f10339v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f10340w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private /* synthetic */ Object f10341x;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ EnumC1074i f10343z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        A(EnumC1074i enumC1074i, Qa.e eVar) {
            super(2, eVar);
            this.f10343z = enumC1074i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Ma.D D(AbstractC1991a abstractC1991a, int i10, final C1075i0 c1075i0, final EnumC1074i enumC1074i, final p336xc.N n10, final N8.f fVar) {
            try {
                abstractC1991a.getClass().getMethod("isBillingProgramAvailableAsync", Integer.TYPE, InterfaceC3106k.class).invoke(abstractC1991a, Integer.valueOf(i10), Proxy.newProxyInstance(InterfaceC3106k.class.getClassLoader(), new Class[]{InterfaceC3106k.class}, new InvocationHandler() { // from class: M8.F0
                    @Override // java.lang.reflect.InvocationHandler
                    public final Object invoke(Object obj, Method method, Object[] objArr) {
                        return C1075i0.A.E(c1075i0, fVar, enumC1074i, n10, obj, method, objArr);
                    }
                }));
            } catch (ClassNotFoundException unused) {
                N8.f.d(fVar, new M8.T.f(null, 1, null), null, 2, null);
            } catch (NoSuchMethodException e10) {
                M8.V.f10099a.d("isBillingProgramAvailableAsync not found. Requires Billing Library 8.2.0+", e10, "OpenIapModule");
                N8.f.d(fVar, new M8.T.f(null, 1, null), null, 2, null);
            } catch (Exception e11) {
                M8.V.f10099a.d("Failed to check billing program availability: " + e11.getMessage(), e11, "OpenIapModule");
                String message = e11.getMessage();
                if (message == null) {
                    message = e11.getClass().getSimpleName();
                }
                N8.f.d(fVar, new M8.T.t(message), null, 2, null);
            }
            return Ma.D.f10906a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:46:0x00a7  */
        /* JADX WARN: Code duplicated, block: B:72:0x00f9  */
        /* JADX WARN: Code duplicated, block: B:75:0x00fe A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:67:0x00e6, B:69:0x00f2, B:73:0x00fa, B:75:0x00fe, B:77:0x0102), top: B:85:0x00e6 }] */
        /* JADX WARN: Code duplicated, block: B:76:0x0101  */
        /* JADX WARN: Code duplicated, block: B:82:0x0117  */
        public static final Object E(C1075i0 c1075i0, N8.f fVar, EnumC1074i enumC1074i, p336xc.N n10, Object obj, Method method, Object[] objArr) {
            Object objB;
            Object objB2;
            Object objInvoke;
            Object objB3;
            Boolean bool;
            Method method2;
            Method method3;
            if (p026bb.n.c(method.getName(), "onBillingProgramAvailabilityResponse")) {
                boolean z10 = false;
                Object obj2 = objArr != null ? objArr[0] : null;
                C1995e c1995eF0 = obj2 instanceof C1995e ? (C1995e) obj2 : null;
                if (c1995eF0 == null) {
                    c1995eF0 = c1075i0.F0("Missing Billing Program availability result");
                }
                M8.V.f10099a.a("Billing program availability result: " + (c1995eF0 != null ? Integer.valueOf(c1995eF0.c()) : null) + " - " + (c1995eF0 != null ? c1995eF0.a() : null), "OpenIapModule");
                int iC = c1995eF0.c();
                if (iC != -2) {
                    if (iC != 0) {
                        N8.f.d(fVar, M8.U.c(c1995eF0), null, 2, null);
                        return null;
                    }
                    z10 = true;
                }
                Object objA0 = objArr != null ? AbstractC1193n.a0(objArr, 1) : null;
                if (enumC1074i == EnumC1074i.BillingChoice && z10) {
                    try {
                        Ma.q.a aVar = Ma.q.f10928r;
                        objB = Ma.q.b((objA0 == null || (method3 = objA0.getClass().getMethod("getBillingChoiceAvailabilityDetails", null)) == null) ? null : method3.invoke(objA0, null));
                    } catch (Throwable th) {
                        Ma.q.a aVar2 = Ma.q.f10928r;
                        objB = Ma.q.b(Ma.r.a(th));
                    }
                    if (Ma.q.f(objB)) {
                        objB = null;
                    }
                } else {
                    objB = null;
                }
                try {
                    Ma.q.a aVar3 = Ma.q.f10928r;
                    Object objInvoke2 = (objB == null || (method2 = objB.getClass().getMethod("getChoiceScreenType", null)) == null) ? null : method2.invoke(objB, null);
                    objB2 = Ma.q.b(c1075i0.D0(objInvoke2 instanceof Integer ? (Integer) objInvoke2 : null));
                } catch (Throwable th2) {
                    Ma.q.a aVar4 = Ma.q.f10928r;
                    objB2 = Ma.q.b(Ma.r.a(th2));
                }
                if (Ma.q.f(objB2)) {
                    objB2 = null;
                }
                EnumC1071h enumC1071h = (EnumC1071h) objB2;
                if (objB != null) {
                    try {
                        Method method4 = objB.getClass().getMethod("isExternalLinkAvailable", null);
                        if (method4 != null) {
                            objInvoke = method4.invoke(objB, null);
                        } else {
                            objInvoke = null;
                        }
                        if (objInvoke instanceof Boolean) {
                            bool = (Boolean) objInvoke;
                        } else {
                            bool = null;
                        }
                        objB3 = Ma.q.b(bool);
                    } catch (Throwable th3) {
                        Ma.q.a aVar5 = Ma.q.f10928r;
                        objB3 = Ma.q.b(Ma.r.a(th3));
                    }
                    if (Ma.q.f(objB3)) {
                        objB3 = null;
                    }
                    N8.f.g(fVar, new C1102j(enumC1074i, enumC1071h, z10, (Boolean) objB3), null, 2, null);
                } else {
                    objInvoke = null;
                    if (objInvoke instanceof Boolean) {
                        bool = (Boolean) objInvoke;
                    } else {
                        bool = null;
                    }
                    objB3 = Ma.q.b(bool);
                    if (Ma.q.f(objB3)) {
                        objB3 = null;
                    }
                    N8.f.g(fVar, new C1102j(enumC1074i, enumC1071h, z10, (Boolean) objB3), null, 2, null);
                }
            }
            return null;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public final Object w(p336xc.N n10, Qa.e eVar) {
            return ((A) m(n10, eVar)).t(Ma.D.f10906a);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            A a10 = C1075i0.this.new A(this.f10343z, eVar);
            a10.f10341x = obj;
            return a10;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws M8.T.C1048d, M8.T.o {
            final p336xc.N n10 = (p336xc.N) this.f10341x;
            Object objE = Ra.b.e();
            int i10 = this.f10340w;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                return obj;
            }
            Ma.r.b(obj);
            final AbstractC1991a abstractC1991a = C1075i0.this.f10315d;
            if (abstractC1991a == null) {
                throw M8.T.o.f10020w;
            }
            if (!abstractC1991a.e()) {
                throw M8.T.o.f10020w;
            }
            M8.V.f10099a.a("Checking billing program availability for: " + this.f10343z, "OpenIapModule");
            final int iE0 = C1075i0.this.E0(this.f10343z);
            N8.h hVar = C1075i0.this.f10318g;
            final C1075i0 c1075i0 = C1075i0.this;
            final EnumC1074i enumC1074i = this.f10343z;
            Function1 function1 = new Function1() { // from class: M8.E0
                @Override // kotlin.jvm.functions.Function1
                public final Object c(Object obj2) {
                    return C1075i0.A.D(abstractC1991a, iE0, c1075i0, enumC1074i, n10, (N8.f) obj2);
                }
            };
            this.f10341x = Sa.l.a(n10);
            this.f10338u = Sa.l.a(abstractC1991a);
            this.f10339v = iE0;
            this.f10340w = 1;
            Object objF = hVar.f(abstractC1991a, function1, this);
            return objF == objE ? objE : objF;
        }
    }

    /* JADX INFO: renamed from: M8.i0$B */
    static final class B extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        final /* synthetic */ M8.O f10344A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        final /* synthetic */ Activity f10345B;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f10346u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f10347v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f10348w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f10349x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f10350y;

        /* JADX INFO: renamed from: M8.i0$B$a */
        public static final /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f10352a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final /* synthetic */ int[] f10353b;

            static {
                int[] iArr = new int[EnumC1145y.values().length];
                try {
                    iArr[EnumC1145y.LaunchInExternalBrowserOrApp.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC1145y.CallerWillLaunchLink.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC1145y.Unspecified.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f10352a = iArr;
                int[] iArr2 = new int[EnumC1147z.values().length];
                try {
                    iArr2[EnumC1147z.LinkToDigitalContentOffer.ordinal()] = 1;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr2[EnumC1147z.LinkToAppDownload.ordinal()] = 2;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr2[EnumC1147z.Unspecified.ordinal()] = 3;
                } catch (NoSuchFieldError unused6) {
                }
                f10353b = iArr2;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        B(M8.O o10, Activity activity, Qa.e eVar) {
            super(2, eVar);
            this.f10344A = o10;
            this.f10345B = activity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Ma.D D(int i10, int i11, int i12, M8.O o10, AbstractC1991a abstractC1991a, Activity activity, final C1075i0 c1075i0, final N8.f fVar) {
            try {
                Object objInvoke = AbstractC3118x.class.getMethod("newBuilder", null).invoke(null, null);
                Class cls = Integer.TYPE;
                AbstractC3118x.a.class.getMethod("setBillingProgram", cls).invoke(objInvoke, Integer.valueOf(i10));
                AbstractC3118x.a.class.getMethod("setLaunchMode", cls).invoke(objInvoke, Integer.valueOf(i11));
                AbstractC3118x.a.class.getMethod("setLinkType", cls).invoke(objInvoke, Integer.valueOf(i12));
                AbstractC3118x.a.class.getMethod("setLinkUri", Uri.class).invoke(objInvoke, Uri.parse(o10.e()));
                String strB = o10.b();
                if (strB != null) {
                    if (p308vc.q.i0(strB)) {
                        strB = null;
                    }
                    if (strB != null) {
                        AbstractC3118x.a.class.getMethod("setExternalTransactionToken", String.class).invoke(objInvoke, strB);
                    }
                }
                abstractC1991a.getClass().getMethod("launchExternalLink", Activity.class, AbstractC3118x.class, InterfaceC3119y.class).invoke(abstractC1991a, activity, AbstractC3118x.a.class.getMethod("build", null).invoke(objInvoke, null), Proxy.newProxyInstance(InterfaceC3119y.class.getClassLoader(), new Class[]{InterfaceC3119y.class}, new InvocationHandler() { // from class: M8.H0
                    @Override // java.lang.reflect.InvocationHandler
                    public final Object invoke(Object obj, Method method, Object[] objArr) {
                        return C1075i0.B.E(c1075i0, fVar, obj, method, objArr);
                    }
                }));
            } catch (ClassNotFoundException unused) {
                N8.f.d(fVar, new M8.T.f(null, 1, null), null, 2, null);
            } catch (NoSuchMethodException e10) {
                M8.V.f10099a.d("launchExternalLink not found. Requires Billing Library 8.2.0+", e10, "OpenIapModule");
                N8.f.d(fVar, new M8.T.f(null, 1, null), null, 2, null);
            } catch (Exception e11) {
                M8.V.f10099a.d("Failed to launch external link: " + e11.getMessage(), e11, "OpenIapModule");
                String message = e11.getMessage();
                if (message == null) {
                    message = e11.getClass().getSimpleName();
                }
                N8.f.d(fVar, new M8.T.t(message), null, 2, null);
            }
            return Ma.D.f10906a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object E(C1075i0 c1075i0, N8.f fVar, Object obj, Method method, Object[] objArr) {
            if (p026bb.n.c(method.getName(), "onLaunchExternalLinkResponse")) {
                Object obj2 = objArr != null ? objArr[0] : null;
                C1995e c1995eF0 = obj2 instanceof C1995e ? (C1995e) obj2 : null;
                if (c1995eF0 == null) {
                    c1995eF0 = c1075i0.F0("Missing external link launch result");
                }
                M8.V.f10099a.a("External link launch result: " + (c1995eF0 != null ? Integer.valueOf(c1995eF0.c()) : null) + " - " + (c1995eF0 != null ? c1995eF0.a() : null), "OpenIapModule");
                if (c1995eF0.c() == 0) {
                    N8.f.g(fVar, Boolean.TRUE, null, 2, null);
                } else {
                    N8.f.d(fVar, M8.U.c(c1995eF0), null, 2, null);
                }
            }
            return null;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public final Object w(p336xc.N n10, Qa.e eVar) {
            return ((B) m(n10, eVar)).t(Ma.D.f10906a);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return C1075i0.this.new B(this.f10344A, this.f10345B, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) throws M8.T.C1048d, M8.T.o {
            final int i10;
            final int i11;
            Object objE = Ra.b.e();
            int i12 = this.f10350y;
            if (i12 != 0) {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                return obj;
            }
            Ma.r.b(obj);
            final AbstractC1991a abstractC1991a = C1075i0.this.f10315d;
            if (abstractC1991a == null) {
                throw M8.T.o.f10020w;
            }
            if (!abstractC1991a.e()) {
                throw M8.T.o.f10020w;
            }
            M8.V.f10099a.a("Launching external link: program=" + this.f10344A.a() + ", launchMode=" + this.f10344A.c() + ", linkType=" + this.f10344A.d(), "OpenIapModule");
            final int iE0 = C1075i0.this.E0(this.f10344A.a());
            int i13 = a.f10352a[this.f10344A.c().ordinal()];
            if (i13 == 1) {
                i10 = 1;
            } else {
                if (i13 != 2) {
                    if (i13 != 3) {
                        throw new Ma.n();
                    }
                    throw new M8.T.C1048d("Cannot launch with UNSPECIFIED launch mode");
                }
                i10 = 2;
            }
            int i14 = a.f10353b[this.f10344A.d().ordinal()];
            if (i14 == 1) {
                i11 = 1;
            } else {
                if (i14 != 2) {
                    if (i14 != 3) {
                        throw new Ma.n();
                    }
                    throw new M8.T.C1048d("Cannot launch with UNSPECIFIED link type");
                }
                i11 = 2;
            }
            N8.h hVar = C1075i0.this.f10318g;
            final M8.O o10 = this.f10344A;
            final Activity activity = this.f10345B;
            final C1075i0 c1075i0 = C1075i0.this;
            Function1 function1 = new Function1() { // from class: M8.G0
                @Override // kotlin.jvm.functions.Function1
                public final Object c(Object obj2) {
                    return C1075i0.B.D(iE0, i10, i11, o10, abstractC1991a, activity, c1075i0, (N8.f) obj2);
                }
            };
            this.f10346u = Sa.l.a(abstractC1991a);
            this.f10347v = iE0;
            this.f10348w = i10;
            this.f10349x = i11;
            this.f10350y = 1;
            Object objF = hVar.f(abstractC1991a, function1, this);
            return objF == objE ? objE : objF;
        }
    }

    /* JADX INFO: renamed from: M8.i0$C */
    static final /* synthetic */ class C extends AbstractC1954l implements p012ab.a {
        C(Object obj) {
            super(0, obj, C1075i0.class, "currentStoreConnection", "currentStoreConnection()Ldev/hyo/openiap/helpers/ActiveStoreConnection;", 0);
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public final N8.a invoke() {
            return ((C1075i0) this.f27342r).S0();
        }
    }

    /* JADX INFO: renamed from: M8.i0$D */
    static final class D extends Sa.m implements Function1 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f10354u;

        D(Qa.e eVar) {
            super(1, eVar);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public final Object c(Qa.e eVar) {
            return ((D) z(eVar)).t(Ma.D.f10906a);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f10354u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                return obj;
            }
            Ma.r.b(obj);
            C1075i0 c1075i0 = C1075i0.this;
            this.f10354u = 1;
            Object objK0 = c1075i0.K0(this);
            return objK0 == objE ? objE : objK0;
        }

        public final Qa.e z(Qa.e eVar) {
            return C1075i0.this.new D(eVar);
        }
    }

    /* JADX INFO: renamed from: M8.i0$E */
    static final class E extends Sa.m implements Function1 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f10356u;

        E(Qa.e eVar) {
            super(1, eVar);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public final Object c(Qa.e eVar) {
            return ((E) z(eVar)).t(Ma.D.f10906a);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f10356u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                return obj;
            }
            Ma.r.b(obj);
            C1075i0 c1075i0 = C1075i0.this;
            this.f10356u = 1;
            Object objR0 = c1075i0.R0(this);
            return objR0 == objE ? objE : objR0;
        }

        public final Qa.e z(Qa.e eVar) {
            return C1075i0.this.new E(eVar);
        }
    }

    /* JADX INFO: renamed from: M8.i0$F */
    static final class F extends Sa.m implements p012ab.o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f10358u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f10359v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        /* synthetic */ Object f10360w;

        F(Qa.e eVar) {
            super(3, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            EnumC1074i enumC1074i = (EnumC1074i) this.f10359v;
            EnumC1123q enumC1123q = (EnumC1123q) this.f10360w;
            Object objE = Ra.b.e();
            int i10 = this.f10358u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                return obj;
            }
            Ma.r.b(obj);
            C1075i0 c1075i0 = C1075i0.this;
            this.f10359v = Sa.l.a(enumC1074i);
            this.f10360w = Sa.l.a(enumC1123q);
            this.f10358u = 1;
            Object objL = c1075i0.l(enumC1074i, enumC1123q, this);
            return objL == objE ? objE : objL;
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(EnumC1074i enumC1074i, EnumC1123q enumC1123q, Qa.e eVar) {
            F f10 = C1075i0.this.new F(eVar);
            f10.f10359v = enumC1074i;
            f10.f10360w = enumC1123q;
            return f10.t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: renamed from: M8.i0$G */
    static final class G extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f10362u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f10363v;

        G(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            G g10 = C1075i0.this.new G(eVar);
            g10.f10363v = obj;
            return g10;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            EnumC1074i enumC1074i = (EnumC1074i) this.f10363v;
            Object objE = Ra.b.e();
            int i10 = this.f10362u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                return obj;
            }
            Ma.r.b(obj);
            C1075i0 c1075i0 = C1075i0.this;
            this.f10363v = Sa.l.a(enumC1074i);
            this.f10362u = 1;
            Object objO = c1075i0.o(enumC1074i, this);
            return objO == objE ? objE : objO;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(EnumC1074i enumC1074i, Qa.e eVar) {
            return ((G) m(enumC1074i, eVar)).t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: renamed from: M8.i0$H */
    static final class H extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f10365u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f10366v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        /* synthetic */ Object f10367w;

        H(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            H h10 = C1075i0.this.new H(eVar);
            h10.f10367w = obj;
            return h10;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws M8.T.l {
            Activity activity;
            M8.O o10 = (M8.O) this.f10367w;
            Object objE = Ra.b.e();
            int i10 = this.f10366v;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                return obj;
            }
            Ma.r.b(obj);
            WeakReference weakReference = C1075i0.this.f10322k;
            if ((weakReference == null || (activity = (Activity) weakReference.get()) == null) && (activity = C1075i0.this.f10325n) == null) {
                throw M8.T.l.f10008w;
            }
            C1075i0 c1075i0 = C1075i0.this;
            this.f10367w = Sa.l.a(o10);
            this.f10365u = Sa.l.a(activity);
            this.f10366v = 1;
            Object objG = c1075i0.g(activity, o10, this);
            return objG == objE ? objE : objG;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(M8.O o10, Qa.e eVar) {
            return ((H) m(o10, eVar)).t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: renamed from: M8.i0$I */
    static final class I extends Sa.m implements Function1 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f10369u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f10370v;

        I(Qa.e eVar) {
            super(1, eVar);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public final Object c(Qa.e eVar) {
            return ((I) z(eVar)).t(Ma.D.f10906a);
        }

        @Override // Sa.a
        public final Object t(Object obj) throws M8.T.l {
            Activity activity;
            Object objE = Ra.b.e();
            int i10 = this.f10370v;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                return obj;
            }
            Ma.r.b(obj);
            WeakReference weakReference = C1075i0.this.f10322k;
            if ((weakReference == null || (activity = (Activity) weakReference.get()) == null) && (activity = C1075i0.this.f10325n) == null) {
                throw M8.T.l.f10008w;
            }
            C1075i0 c1075i0 = C1075i0.this;
            this.f10369u = Sa.l.a(activity);
            this.f10370v = 1;
            Object objK1 = c1075i0.K1(activity, this);
            return objK1 == objE ? objE : objK1;
        }

        public final Qa.e z(Qa.e eVar) {
            return C1075i0.this.new I(eVar);
        }
    }

    /* JADX INFO: renamed from: M8.i0$J */
    static final class J extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f10372u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f10373v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        /* synthetic */ Object f10374w;

        J(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            J j10 = C1075i0.this.new J(eVar);
            j10.f10374w = obj;
            return j10;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws M8.T.l {
            Activity activity;
            C1105k c1105k = (C1105k) this.f10374w;
            Object objE = Ra.b.e();
            int i10 = this.f10373v;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                return obj;
            }
            Ma.r.b(obj);
            WeakReference weakReference = C1075i0.this.f10322k;
            if ((weakReference == null || (activity = (Activity) weakReference.get()) == null) && (activity = C1075i0.this.f10325n) == null) {
                throw M8.T.l.f10008w;
            }
            C1075i0 c1075i0 = C1075i0.this;
            this.f10374w = Sa.l.a(c1105k);
            this.f10372u = Sa.l.a(activity);
            this.f10373v = 1;
            Object objI = c1075i0.i(activity, c1105k, this);
            return objI == objE ? objE : objI;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(C1105k c1105k, Qa.e eVar) {
            return ((J) m(c1105k, eVar)).t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: renamed from: M8.i0$K */
    static final class K extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f10376u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f10377v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        /* synthetic */ Object f10378w;

        K(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            K k10 = C1075i0.this.new K(eVar);
            k10.f10378w = obj;
            return k10;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws M8.T.l {
            Activity activity;
            M8.J j10 = (M8.J) this.f10378w;
            Object objE = Ra.b.e();
            int i10 = this.f10377v;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                return obj;
            }
            Ma.r.b(obj);
            WeakReference weakReference = C1075i0.this.f10322k;
            if ((weakReference == null || (activity = (Activity) weakReference.get()) == null) && (activity = C1075i0.this.f10325n) == null) {
                throw M8.T.l.f10008w;
            }
            C1075i0 c1075i0 = C1075i0.this;
            this.f10378w = Sa.l.a(j10);
            this.f10376u = Sa.l.a(activity);
            this.f10377v = 1;
            Object objK = c1075i0.k(activity, j10, this);
            return objK == objE ? objE : objK;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(M8.J j10, Qa.e eVar) {
            return ((K) m(j10, eVar)).t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: renamed from: M8.i0$L */
    static final class L extends Sa.m implements Function1 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f10380u;

        /* JADX INFO: renamed from: M8.i0$L$a */
        static final /* synthetic */ class a extends AbstractC1954l implements Function1 {
            a(Object obj) {
                super(1, obj, C1075i0.class, "addPurchaseErrorListener", "addPurchaseErrorListener(Ldev/hyo/openiap/listener/OpenIapPurchaseErrorListener;)V", 0);
            }

            public final void J(OpenIapPurchaseErrorListener openIapPurchaseErrorListener) {
                p026bb.n.g(openIapPurchaseErrorListener, "p0");
                ((C1075i0) this.f27342r).c(openIapPurchaseErrorListener);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object c(Object obj) {
                J((OpenIapPurchaseErrorListener) obj);
                return Ma.D.f10906a;
            }
        }

        /* JADX INFO: renamed from: M8.i0$L$b */
        static final /* synthetic */ class b extends AbstractC1954l implements Function1 {
            b(Object obj) {
                super(1, obj, C1075i0.class, "removePurchaseErrorListener", "removePurchaseErrorListener(Ldev/hyo/openiap/listener/OpenIapPurchaseErrorListener;)V", 0);
            }

            public final void J(OpenIapPurchaseErrorListener openIapPurchaseErrorListener) {
                p026bb.n.g(openIapPurchaseErrorListener, "p0");
                ((C1075i0) this.f27342r).a(openIapPurchaseErrorListener);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object c(Object obj) {
                J((OpenIapPurchaseErrorListener) obj);
                return Ma.D.f10906a;
            }
        }

        L(Qa.e eVar) {
            super(1, eVar);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public final Object c(Qa.e eVar) {
            return ((L) z(eVar)).t(Ma.D.f10906a);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f10380u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                return obj;
            }
            Ma.r.b(obj);
            a aVar = new a(C1075i0.this);
            b bVar = new b(C1075i0.this);
            this.f10380u = 1;
            Object objH = N8.j.h(aVar, bVar, this);
            return objH == objE ? objE : objH;
        }

        public final Qa.e z(Qa.e eVar) {
            return C1075i0.this.new L(eVar);
        }
    }

    /* JADX INFO: renamed from: M8.i0$M */
    static final class M extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f10382u;

        /* JADX INFO: renamed from: M8.i0$M$a */
        static final /* synthetic */ class a extends AbstractC1954l implements Function1 {
            a(Object obj) {
                super(1, obj, C1075i0.class, "addPurchaseUpdateListener", "addPurchaseUpdateListener(Ldev/hyo/openiap/listener/OpenIapPurchaseUpdateListener;)V", 0);
            }

            public final void J(OpenIapPurchaseUpdateListener openIapPurchaseUpdateListener) {
                p026bb.n.g(openIapPurchaseUpdateListener, "p0");
                ((C1075i0) this.f27342r).e(openIapPurchaseUpdateListener);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object c(Object obj) {
                J((OpenIapPurchaseUpdateListener) obj);
                return Ma.D.f10906a;
            }
        }

        /* JADX INFO: renamed from: M8.i0$M$b */
        static final /* synthetic */ class b extends AbstractC1954l implements Function1 {
            b(Object obj) {
                super(1, obj, C1075i0.class, "removePurchaseUpdateListener", "removePurchaseUpdateListener(Ldev/hyo/openiap/listener/OpenIapPurchaseUpdateListener;)V", 0);
            }

            public final void J(OpenIapPurchaseUpdateListener openIapPurchaseUpdateListener) {
                p026bb.n.g(openIapPurchaseUpdateListener, "p0");
                ((C1075i0) this.f27342r).h(openIapPurchaseUpdateListener);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object c(Object obj) {
                J((OpenIapPurchaseUpdateListener) obj);
                return Ma.D.f10906a;
            }
        }

        M(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return C1075i0.this.new M(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f10382u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                return obj;
            }
            Ma.r.b(obj);
            a aVar = new a(C1075i0.this);
            b bVar = new b(C1075i0.this);
            this.f10382u = 1;
            Object objI = N8.j.i(aVar, bVar, this);
            return objI == objE ? objE : objI;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            android.support.v4.media.session.b.a(obj);
            return z(null, (Qa.e) obj2);
        }

        public final Object z(AbstractC1116n1 abstractC1116n1, Qa.e eVar) {
            return ((M) m(abstractC1116n1, eVar)).t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: renamed from: M8.i0$N */
    static final class N extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f10384u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f10385v;

        N(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            N n10 = C1075i0.this.new N(eVar);
            n10.f10385v = obj;
            return n10;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            M8.E e10 = (M8.E) this.f10385v;
            Object objE = Ra.b.e();
            int i10 = this.f10384u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                return obj;
            }
            Ma.r.b(obj);
            C1075i0 c1075i0 = C1075i0.this;
            this.f10385v = Sa.l.a(e10);
            this.f10384u = 1;
            Object objJ = c1075i0.j(e10, this);
            return objJ == objE ? objE : objJ;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(M8.E e10, Qa.e eVar) {
            return ((N) m(e10, eVar)).t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: renamed from: M8.i0$O */
    static final class O extends Sa.m implements Function1 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f10387u;

        O(Qa.e eVar) {
            super(1, eVar);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public final Object c(Qa.e eVar) {
            return ((O) z(eVar)).t(Ma.D.f10906a);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f10387u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                return obj;
            }
            Ma.r.b(obj);
            C1075i0 c1075i0 = C1075i0.this;
            this.f10387u = 1;
            Object objN1 = c1075i0.n1(this);
            return objN1 == objE ? objE : objN1;
        }

        public final Qa.e z(Qa.e eVar) {
            return C1075i0.this.new O(eVar);
        }
    }

    /* JADX INFO: renamed from: M8.i0$P */
    static final class P extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f10389u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f10390v;

        /* JADX INFO: renamed from: M8.i0$P$a */
        static final class a extends Sa.m implements Function2 {

            /* JADX INFO: renamed from: A, reason: collision with root package name */
            int f10392A;

            /* JADX INFO: renamed from: B, reason: collision with root package name */
            int f10393B;

            /* JADX INFO: renamed from: C, reason: collision with root package name */
            private /* synthetic */ Object f10394C;

            /* JADX INFO: renamed from: D, reason: collision with root package name */
            final /* synthetic */ C1075i0 f10395D;

            /* JADX INFO: renamed from: E, reason: collision with root package name */
            final /* synthetic */ C1136u1 f10396E;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            Object f10397u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            Object f10398v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            Object f10399w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            Object f10400x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            Object f10401y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            int f10402z;

            /* JADX INFO: renamed from: M8.i0$P$a$a, reason: collision with other inner class name */
            static final class C0153a implements InterfaceC3120z {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ AtomicBoolean f10403a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ C1075i0 f10404b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ InterfaceC3153m f10405c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ N8.i f10406d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ List f10407e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                final /* synthetic */ String f10408f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                final /* synthetic */ AbstractC1991a f10409g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                final /* synthetic */ Function1 f10410h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                final /* synthetic */ Activity f10411i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                final /* synthetic */ p336xc.N f10412j;

                C0153a(AtomicBoolean atomicBoolean, C1075i0 c1075i0, InterfaceC3153m interfaceC3153m, N8.i iVar, List list, String str, AbstractC1991a abstractC1991a, Function1 function1, Activity activity, p336xc.N n10) {
                    this.f10403a = atomicBoolean;
                    this.f10404b = c1075i0;
                    this.f10405c = interfaceC3153m;
                    this.f10406d = iVar;
                    this.f10407e = list;
                    this.f10408f = str;
                    this.f10409g = abstractC1991a;
                    this.f10410h = function1;
                    this.f10411i = activity;
                    this.f10412j = n10;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r3v2, types: [M8.T] */
                @Override // p327x3.InterfaceC3120z
                public final void a(C1995e c1995e, C2001k c2001k) {
                    C1081f c1081f;
                    p026bb.n.g(c1995e, "billingResult");
                    p026bb.n.g(c2001k, "result");
                    boolean z10 = false;
                    if (this.f10403a.compareAndSet(false, true)) {
                        List listA = c2001k.a();
                        p026bb.n.f(listA, "getProductDetailsList(...)");
                        Object obj = this.f10404b.f10316e;
                        C1075i0 c1075i0 = this.f10404b;
                        AbstractC1991a abstractC1991a = this.f10409g;
                        Function1 function1 = this.f10410h;
                        synchronized (obj) {
                            try {
                                if (c1075i0.f10315d == abstractC1991a && (c1081f = c1075i0.f10332u) != null && c1081f.d() == abstractC1991a && c1081f.c() == function1) {
                                    z10 = true;
                                }
                                if (z10 && c1995e.c() == 0 && !listA.isEmpty()) {
                                    c1075i0.f10323l.l(listA);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (this.f10405c.b() && z10) {
                            if (c1995e.c() != 0 || listA.isEmpty()) {
                                a.F(this.f10404b, this.f10409g, this.f10410h, M8.T.v.f10054D.q(Integer.valueOf(c1995e.c()), c1995e.a(), this.f10407e, this.f10408f, Boolean.valueOf(listA.isEmpty())), false, 16, null);
                                return;
                            }
                            LinkedHashMap linkedHashMap = new LinkedHashMap(p111hb.g.e(Na.O.e(AbstractC1199u.w(listA, 10)), 16));
                            for (Object obj2 : listA) {
                                linkedHashMap.put(((C1999i) obj2).e(), obj2);
                            }
                            List listH = this.f10406d.h();
                            ArrayList arrayList = new ArrayList();
                            Iterator it = listH.iterator();
                            while (it.hasNext()) {
                                C1999i c1999i = (C1999i) linkedHashMap.get((String) it.next());
                                if (c1999i != null) {
                                    arrayList.add(c1999i);
                                }
                            }
                            Object c1048d = null;
                            if (arrayList.size() != this.f10406d.h().size()) {
                                for (Object obj3 : this.f10406d.h()) {
                                    if (!linkedHashMap.containsKey((String) obj3)) {
                                        c1048d = obj3;
                                        break;
                                    }
                                }
                                String str = (String) c1048d;
                                if (str == null) {
                                    str = "";
                                }
                                a.F(this.f10404b, this.f10409g, this.f10410h, new M8.T.A(str), false, 16, null);
                                return;
                            }
                            try {
                                a.D(this.f10405c, this.f10404b, this.f10409g, this.f10410h, this.f10406d, this.f10411i, this.f10408f, this.f10412j, arrayList);
                            } catch (Throwable th2) {
                                c1048d = th2 instanceof M8.T ? (M8.T) th2 : null;
                                if (c1048d == null) {
                                    String message = th2.getMessage();
                                    if (message == null) {
                                        message = "Invalid billing flow parameters";
                                    }
                                    c1048d = new M8.T.C1048d(message);
                                }
                                M8.V.f10099a.d("Failed to build billing flow: " + th2.getMessage(), th2, "OpenIapModule");
                                a.F(this.f10404b, this.f10409g, this.f10410h, c1048d, false, 16, null);
                            }
                        }
                    }
                }
            }

            /* JADX INFO: renamed from: M8.i0$P$a$b */
            static final class b implements Runnable {

                /* JADX INFO: renamed from: A, reason: collision with root package name */
                final /* synthetic */ p336xc.N f10413A;

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                final /* synthetic */ InterfaceC3153m f10414q;

                /* JADX INFO: renamed from: r, reason: collision with root package name */
                final /* synthetic */ C1075i0 f10415r;

                /* JADX INFO: renamed from: s, reason: collision with root package name */
                final /* synthetic */ AbstractC1991a f10416s;

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                final /* synthetic */ Function1 f10417t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                final /* synthetic */ Map f10418u;

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                final /* synthetic */ N8.i f10419v;

                /* JADX INFO: renamed from: w, reason: collision with root package name */
                final /* synthetic */ String f10420w;

                /* JADX INFO: renamed from: x, reason: collision with root package name */
                final /* synthetic */ List f10421x;

                /* JADX INFO: renamed from: y, reason: collision with root package name */
                final /* synthetic */ Activity f10422y;

                /* JADX INFO: renamed from: z, reason: collision with root package name */
                final /* synthetic */ C1994d f10423z;

                /* JADX INFO: renamed from: M8.i0$P$a$b$a, reason: collision with other inner class name */
                static final class C0154a implements Function1 {

                    /* JADX INFO: renamed from: q, reason: collision with root package name */
                    final /* synthetic */ C1075i0 f10424q;

                    /* JADX INFO: renamed from: r, reason: collision with root package name */
                    final /* synthetic */ AbstractC1991a f10425r;

                    /* JADX INFO: renamed from: s, reason: collision with root package name */
                    final /* synthetic */ Function1 f10426s;

                    /* JADX INFO: renamed from: t, reason: collision with root package name */
                    final /* synthetic */ p336xc.N f10427t;

                    /* JADX INFO: renamed from: u, reason: collision with root package name */
                    final /* synthetic */ M8.T f10428u;

                    C0154a(C1075i0 c1075i0, AbstractC1991a abstractC1991a, Function1 function1, p336xc.N n10, M8.T t10) {
                        this.f10424q = c1075i0;
                        this.f10425r = abstractC1991a;
                        this.f10426s = function1;
                        this.f10427t = n10;
                        this.f10428u = t10;
                    }

                    public final void a(List list) {
                        p026bb.n.g(list, "recovered");
                        if (list.isEmpty()) {
                            M8.V.f10099a.k("ITEM_ALREADY_OWNED recovery found no matching owned purchases", "OpenIapModule");
                            a.E(this.f10424q, this.f10425r, this.f10426s, this.f10428u, true);
                            return;
                        }
                        C1081f c1081fL0 = this.f10424q.L0(this.f10425r, this.f10426s, true);
                        if (c1081fL0 == null) {
                            return;
                        }
                        M8.V.f10099a.a("Recovered " + list.size() + " already-owned purchase(s)", "OpenIapModule");
                        C1075i0 c1075i0 = this.f10424q;
                        c1075i0.z1(list, c1075i0.x1(c1081fL0.d(), c1081fL0.e()));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            InterfaceC1073h1 interfaceC1073h1 = (InterfaceC1073h1) it.next();
                            Iterator it2 = this.f10424q.f10326o.iterator();
                            p026bb.n.f(it2, "iterator(...)");
                            while (it2.hasNext()) {
                                OpenIapPurchaseUpdateListener openIapPurchaseUpdateListener = (OpenIapPurchaseUpdateListener) it2.next();
                                try {
                                    Ma.q.a aVar = Ma.q.f10928r;
                                    openIapPurchaseUpdateListener.onPurchaseUpdated(interfaceC1073h1);
                                    Ma.q.b(Ma.D.f10906a);
                                } catch (Throwable th) {
                                    Ma.q.a aVar2 = Ma.q.f10928r;
                                    Ma.q.b(Ma.r.a(th));
                                }
                            }
                        }
                        c1081fL0.c().c(Ma.q.a(Ma.q.b(list)));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object c(Object obj) {
                        a((List) obj);
                        return Ma.D.f10906a;
                    }
                }

                /* JADX INFO: renamed from: M8.i0$P$a$b$b, reason: collision with other inner class name */
                static final class C0155b implements p012ab.a {

                    /* JADX INFO: renamed from: q, reason: collision with root package name */
                    final /* synthetic */ AbstractC1991a f10429q;

                    /* JADX INFO: renamed from: r, reason: collision with root package name */
                    final /* synthetic */ Activity f10430r;

                    /* JADX INFO: renamed from: s, reason: collision with root package name */
                    final /* synthetic */ C1994d f10431s;

                    C0155b(AbstractC1991a abstractC1991a, Activity activity, C1994d c1994d) {
                        this.f10429q = abstractC1991a;
                        this.f10430r = activity;
                        this.f10431s = c1994d;
                    }

                    @Override // p012ab.a
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final C1995e invoke() {
                        C1995e c1995eF = this.f10429q.f(this.f10430r, this.f10431s);
                        p026bb.n.f(c1995eF, "launchBillingFlow(...)");
                        return c1995eF;
                    }
                }

                b(InterfaceC3153m interfaceC3153m, C1075i0 c1075i0, AbstractC1991a abstractC1991a, Function1 function1, Map map, N8.i iVar, String str, List list, Activity activity, C1994d c1994d, p336xc.N n10) {
                    this.f10414q = interfaceC3153m;
                    this.f10415r = c1075i0;
                    this.f10416s = abstractC1991a;
                    this.f10417t = function1;
                    this.f10418u = map;
                    this.f10419v = iVar;
                    this.f10420w = str;
                    this.f10421x = list;
                    this.f10422y = activity;
                    this.f10423z = c1994d;
                    this.f10413A = n10;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Map mapI;
                    Object next;
                    if (this.f10414q.b()) {
                        double dCurrentTimeMillis = System.currentTimeMillis();
                        C1075i0 c1075i0 = this.f10415r;
                        AbstractC1991a abstractC1991a = this.f10416s;
                        Ma.q qVarU1 = c1075i0.u1(abstractC1991a, this.f10417t, dCurrentTimeMillis, this.f10418u, new C0155b(abstractC1991a, this.f10422y, this.f10423z));
                        if (qVarU1 != null) {
                            Object objI = qVarU1.i();
                            Throwable thD = Ma.q.d(objI);
                            if (thD != null) {
                                C1075i0 c1075i1 = this.f10415r;
                                AbstractC1991a abstractC1991a2 = this.f10416s;
                                Function1 function1 = this.f10417t;
                                String message = thD.getMessage();
                                if (message == null) {
                                    message = "Failed to launch billing flow";
                                }
                                a.E(c1075i1, abstractC1991a2, function1, new M8.T.t(message), true);
                                return;
                            }
                            Ma.r.b(objI);
                            C1995e c1995e = (C1995e) objI;
                            M8.V v10 = M8.V.f10099a;
                            v10.a("launchBillingFlow result: " + c1995e.c() + " - " + c1995e.a(), "OpenIapModule");
                            if (c1995e.c() != 0) {
                                if (c1995e.c() != 7) {
                                    if (c1995e.c() == 5) {
                                        v10.k("DEVELOPER_ERROR: Invalid arguments. Check if subscriptions are in the same group.", "OpenIapModule");
                                    }
                                    a.E(this.f10415r, this.f10416s, this.f10417t, c1995e.c() == 6 ? new M8.T.t(c1995e.a()) : M8.U.a(M8.T.f9919t, c1995e.c(), c1995e.a()), true);
                                    return;
                                }
                                M8.T tA = M8.U.a(M8.T.f9919t, c1995e.c(), c1995e.a());
                                v10.a("ITEM_ALREADY_OWNED received; querying owned purchases for " + this.f10419v.h(), "OpenIapModule");
                                if (p026bb.n.c(this.f10420w, "subs")) {
                                    List<C1999i> list = this.f10421x;
                                    N8.i iVar = this.f10419v;
                                    mapI = new LinkedHashMap(p111hb.g.e(Na.O.e(AbstractC1199u.w(list, 10)), 16));
                                    for (C1999i c1999i : list) {
                                        List listI = iVar.i();
                                        String strA = null;
                                        if (listI != null) {
                                            Iterator it = listI.iterator();
                                            do {
                                                if (!it.hasNext()) {
                                                    next = null;
                                                    break;
                                                }
                                                next = it.next();
                                            } while (!p026bb.n.c(((C1062e) next).b(), c1999i.e()));
                                            C1062e c1062e = (C1062e) next;
                                            if (c1062e != null) {
                                                strA = c1062e.a();
                                            }
                                        }
                                        List<C1999i.e> listG = c1999i.g();
                                        if (listG == null) {
                                            listG = AbstractC1199u.l();
                                        }
                                        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listG, 10));
                                        for (C1999i.e eVar : listG) {
                                            arrayList.add(new N8.x(eVar.e(), eVar.a()));
                                        }
                                        Pair pairA = Ma.v.a(c1999i.e(), N8.r.l(arrayList, strA));
                                        mapI.put(pairA.c(), pairA.d());
                                    }
                                } else {
                                    mapI = Na.O.i();
                                }
                                N8.r.d(this.f10416s, this.f10420w, this.f10419v.h(), mapI, new C0154a(this.f10415r, this.f10416s, this.f10417t, this.f10413A, tA));
                            }
                        }
                    }
                }
            }

            /* JADX INFO: renamed from: M8.i0$P$a$c */
            static final class c implements Function1 {

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                final /* synthetic */ N8.m f10432q;

                c(N8.m mVar) {
                    this.f10432q = mVar;
                }

                public final void a(Object obj) {
                    N8.m mVar = this.f10432q;
                    Throwable thD = Ma.q.d(obj);
                    if (thD == null) {
                        mVar.d((List) obj);
                    } else {
                        mVar.e(thD);
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object c(Object obj) {
                    a(((Ma.q) obj).i());
                    return Ma.D.f10906a;
                }
            }

            /* JADX INFO: renamed from: M8.i0$P$a$d */
            static final class d implements p012ab.a {

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                final /* synthetic */ p026bb.D f10433q;

                /* JADX INFO: renamed from: r, reason: collision with root package name */
                final /* synthetic */ C1075i0 f10434r;

                /* JADX INFO: renamed from: s, reason: collision with root package name */
                final /* synthetic */ AbstractC1991a f10435s;

                d(p026bb.D d10, C1075i0 c1075i0, AbstractC1991a abstractC1991a) {
                    this.f10433q = d10;
                    this.f10434r = c1075i0;
                    this.f10435s = abstractC1991a;
                }

                public final void a() {
                    Function1 function1 = (Function1) this.f10433q.f27317q;
                    if (function1 != null) {
                        this.f10434r.P0(this.f10435s, function1);
                    }
                }

                @Override // p012ab.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    a();
                    return Ma.D.f10906a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C1075i0 c1075i0, C1136u1 c1136u1, Qa.e eVar) {
                super(2, eVar);
                this.f10395D = c1075i0;
                this.f10396E = c1136u1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Code duplicated, block: B:106:0x024c  */
            /* JADX WARN: Code duplicated, block: B:67:0x01b7  */
            public static final void D(InterfaceC3153m interfaceC3153m, C1075i0 c1075i0, AbstractC1991a abstractC1991a, Function1 function1, N8.i iVar, Activity activity, String str, p336xc.N n10, List list) throws Exception {
                String strE;
                List list2;
                String strD;
                List listL;
                Collection collectionL;
                List listL2;
                boolean z10;
                String strE2;
                String strA;
                String strA2;
                Object next;
                C1999i.e eVar;
                C1062e c1062e;
                String strD2;
                if (interfaceC3153m.b() && c1075i0.D1(abstractC1991a, function1)) {
                    ArrayList<C1994d.b> arrayList = new ArrayList();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    boolean z11 = true;
                    if (iVar.k() == EnumC1052a1.InApp && (strD2 = iVar.d()) != null && strD2.length() != 0 && iVar.h().size() > 1) {
                        M8.V.f10099a.k("offerToken requires a single SKU. Provided SKUs: " + iVar.h(), "OpenIapModule");
                        F(c1075i0, abstractC1991a, function1, new M8.T.B(), false, 16, null);
                        return;
                    }
                    C1075i0 c1075i1 = c1075i0;
                    if (iVar.k() == EnumC1052a1.Subs) {
                        List<C1062e> listI = iVar.i();
                        if (listI == null) {
                            listI = AbstractC1199u.l();
                        }
                        for (C1062e c1062e2 : listI) {
                            if (c1062e2.a().length() > 0) {
                                M8.V.f10099a.a("Adding offer token for SKU " + c1062e2.b(), "OpenIapModule");
                                String strB = c1062e2.b();
                                Object arrayList2 = linkedHashMap.get(strB);
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                    linkedHashMap.put(strB, arrayList2);
                                }
                                ((List) arrayList2).add(c1062e2.a());
                            }
                        }
                    }
                    Iterator it = list.iterator();
                    int i10 = 0;
                    while (it.hasNext()) {
                        int i11 = i10 + 1;
                        C1999i c1999i = (C1999i) it.next();
                        C1994d.b.a aVarC = C1994d.b.b().c(c1999i);
                        p026bb.n.f(aVarC, "setProductDetails(...)");
                        if (iVar.k() == EnumC1052a1.Subs) {
                            List listG = c1999i.g();
                            if (listG != null) {
                                collectionL = new ArrayList(AbstractC1199u.w(listG, 10));
                                Iterator it2 = listG.iterator();
                                while (it2.hasNext()) {
                                    collectionL.add(((C1999i.e) it2.next()).a());
                                }
                            } else {
                                collectionL = AbstractC1199u.l();
                            }
                            M8.V.f10099a.a("Available offer base plans for " + c1999i.e() + ": " + collectionL, "OpenIapModule");
                            List listG2 = c1999i.g();
                            if (listG2 != null) {
                                listL2 = new ArrayList(AbstractC1199u.w(listG2, 10));
                                Iterator it3 = listG2.iterator();
                                while (it3.hasNext()) {
                                    listL2.add(((C1999i.e) it3.next()).e());
                                }
                            } else {
                                listL2 = AbstractC1199u.l();
                            }
                            List list3 = (List) linkedHashMap.get(c1999i.e());
                            if (list3 == null || list3.isEmpty()) {
                                z10 = false;
                                strE2 = null;
                            } else {
                                z10 = false;
                                strE2 = (String) list3.remove(0);
                            }
                            List listI2 = iVar.i();
                            if (listI2 == null || (c1062e = (C1062e) AbstractC1199u.m0(listI2, i10)) == null) {
                                strA = null;
                            } else {
                                if (!p026bb.n.c(c1062e.b(), c1999i.e())) {
                                    c1062e = null;
                                }
                                if (c1062e != null) {
                                    strA = c1062e.a();
                                } else {
                                    strA = null;
                                }
                            }
                            if (strE2 == null) {
                                if (strA == null) {
                                    List listG3 = c1999i.g();
                                    strE2 = (listG3 == null || (eVar = (C1999i.e) AbstractC1199u.l0(listG3)) == null) ? null : eVar.e();
                                } else {
                                    strE2 = strA;
                                }
                            }
                            M8.V v10 = M8.V.f10099a;
                            String strE3 = c1999i.e();
                            boolean z12 = (strE2 == null || strE2.length() == 0) ? z11 : z10;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Resolved offer token for ");
                            sb2.append(strE3);
                            sb2.append(": present=");
                            sb2.append(!z12);
                            v10.a(sb2.toString(), "OpenIapModule");
                            if (strE2 == null || strE2.length() == 0 || !(listL2.isEmpty() || listL2.contains(strE2))) {
                                v10.k("Invalid offer token for " + c1999i.e(), "OpenIapModule");
                                F(c1075i1, abstractC1991a, function1, new M8.T.B(), false, 16, null);
                                return;
                            }
                            aVarC.b(strE2);
                            String strE4 = c1999i.e();
                            List listG4 = c1999i.g();
                            if (listG4 != null) {
                                Iterator it4 = listG4.iterator();
                                do {
                                    if (!it4.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it4.next();
                                } while (!p026bb.n.c(((C1999i.e) next).e(), strE2));
                                C1999i.e eVar2 = (C1999i.e) next;
                                if (eVar2 != null) {
                                    strA2 = eVar2.a();
                                } else {
                                    strA2 = null;
                                }
                            } else {
                                strA2 = null;
                            }
                            linkedHashMap2.put(strE4, strA2);
                            L1 l1J = iVar.j();
                            if (l1J != null) {
                                c1075i1.A0(aVarC, l1J);
                                Ma.D d10 = Ma.D.f10906a;
                            }
                        } else {
                            z11 = z11;
                            if (iVar.k() != EnumC1052a1.InApp || (strD = iVar.d()) == null || strD.length() == 0) {
                                c1075i1 = c1075i0;
                            } else {
                                M8.V.f10099a.a("Setting offer token for one-time product " + c1999i.e(), "OpenIapModule");
                                List listD = c1999i.d();
                                if (listD != null) {
                                    listL = new ArrayList(AbstractC1199u.w(listD, 10));
                                    Iterator it5 = listD.iterator();
                                    while (it5.hasNext()) {
                                        listL.add(((C1999i.b) it5.next()).g());
                                    }
                                } else {
                                    listL = AbstractC1199u.l();
                                }
                                if (listL.isEmpty()) {
                                    M8.V.f10099a.k("No one-time purchase offers available for " + c1999i.e() + ", but offerToken was provided", "OpenIapModule");
                                    F(c1075i0, abstractC1991a, function1, new M8.T.B(), false, 16, null);
                                    return;
                                }
                                if (!listL.contains(iVar.d())) {
                                    M8.V.f10099a.k("Invalid one-time offer token for " + c1999i.e(), "OpenIapModule");
                                    F(c1075i0, abstractC1991a, function1, new M8.T.B(), false, 16, null);
                                    return;
                                }
                                c1075i1 = c1075i0;
                                aVarC.b(iVar.d());
                            }
                        }
                        arrayList.add(aVarC.a());
                        i10 = i11;
                        z11 = z11;
                    }
                    boolean z13 = z11;
                    C1994d.a aVarE = C1994d.b().e(arrayList);
                    Boolean boolM = iVar.m();
                    Boolean bool = Boolean.TRUE;
                    C1994d.a aVarB = aVarE.b(p026bb.n.c(boolM, bool));
                    p026bb.n.f(aVarB, "setIsOfferPersonalized(...)");
                    String strB2 = iVar.b();
                    if (strB2 != null) {
                        aVarB.c(strB2);
                    }
                    if (p026bb.n.c(iVar.l(), bool)) {
                        M8.V v11 = M8.V.f10099a;
                        v11.a("=== PURCHASE WITH ALTERNATIVE BILLING ===", "OpenIapModule");
                        v11.a("useAlternativeBilling flag: true", "OpenIapModule");
                        v11.a("Products: " + iVar.h(), "OpenIapModule");
                        v11.a("Note: Alternative billing was configured during BillingClient initialization", "OpenIapModule");
                        v11.a("If alternative billing is not working, check:", "OpenIapModule");
                        v11.a("1. Google Play Console alternative billing setup", "OpenIapModule");
                        v11.a("2. App enrollment in alternative billing program", "OpenIapModule");
                        v11.a("3. Billing Library version (6.2+ required)", "OpenIapModule");
                        v11.a("==========================================", "OpenIapModule");
                    }
                    String strF = iVar.f();
                    boolean z14 = ((strF == null || p308vc.q.i0(strF)) && ((strE = iVar.e()) == null || p308vc.q.i0(strE))) ? false : z13;
                    if (iVar.k() == EnumC1052a1.Subs && z14) {
                        M8.V v12 = M8.V.f10099a;
                        v12.a("=== Subscription Upgrade Flow ===", "OpenIapModule");
                        v12.a("  - Target SKUs: " + iVar.h(), "OpenIapModule");
                        v12.a("  - Replacement mode: " + iVar.g(), "OpenIapModule");
                        v12.a("  - Product Details Count: " + arrayList.size(), "OpenIapModule");
                        int i12 = 0;
                        for (C1994d.b bVar : arrayList) {
                            M8.V.f10099a.a("  - Product[" + i12 + "]: SKU=" + ((C1999i) list.get(i12)).e() + ", offerToken=...", "OpenIapModule");
                            i12++;
                        }
                        list2 = list;
                        C1994d.c.a aVarA = C1994d.c.a();
                        p026bb.n.f(aVarA, "newBuilder(...)");
                        String strF2 = iVar.f();
                        if (strF2 != null) {
                            if (p308vc.q.i0(strF2)) {
                                strF2 = null;
                            }
                            if (strF2 != null) {
                                aVarA.b(strF2);
                            }
                        }
                        String strE5 = iVar.e();
                        if (strE5 != null) {
                            String str2 = !p308vc.q.i0(strE5) ? strE5 : null;
                            if (str2 != null) {
                                aVarA.c(str2);
                            }
                        }
                        Integer numN = N8.j.n(iVar.f(), iVar.e(), iVar.g(), iVar.j() != null ? z13 : false);
                        if (numN != null) {
                            int iIntValue = numN.intValue();
                            aVarA.d(iIntValue);
                            M8.V.f10099a.a("  - Final replacement mode: " + iIntValue, "OpenIapModule");
                            Ma.D d11 = Ma.D.f10906a;
                        }
                        C1994d.c cVarA = aVarA.a();
                        p026bb.n.f(cVarA, "build(...)");
                        aVarB.f(cVarA);
                        M8.V.f10099a.a("=== Subscription Update Params Set ===", "OpenIapModule");
                        Ma.D d12 = Ma.D.f10906a;
                    } else {
                        list2 = list;
                        String strC = iVar.c();
                        if (strC != null) {
                            M8.V.f10099a.a("Setting obfuscatedProfileId for new purchase", "OpenIapModule");
                            aVarB.d(strC);
                        }
                    }
                    C1120p c1120pA = iVar.a();
                    if (c1120pA != null) {
                        c1075i1.z0(aVarB, c1120pA);
                        Ma.D d13 = Ma.D.f10906a;
                    }
                    C1994d c1994dA = aVarB.a();
                    p026bb.n.f(c1994dA, "build(...)");
                    activity.runOnUiThread(new b(interfaceC3153m, c1075i1, abstractC1991a, function1, linkedHashMap2, iVar, str, list2, activity, c1994dA, n10));
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void E(C1075i0 c1075i0, AbstractC1991a abstractC1991a, Function1 function1, M8.T t10, boolean z10) {
                Ma.q.a aVar = Ma.q.f10928r;
                c1075i0.d1(abstractC1991a, function1, Ma.q.b(AbstractC1199u.l()), t10, z10);
            }

            static /* synthetic */ void F(C1075i0 c1075i0, AbstractC1991a abstractC1991a, Function1 function1, M8.T t10, boolean z10, int i10, Object obj) {
                if ((i10 & 16) != 0) {
                    z10 = false;
                }
                E(c1075i0, abstractC1991a, function1, t10, z10);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
            public final Object w(p336xc.N n10, Qa.e eVar) {
                return ((a) m(n10, eVar)).t(Ma.D.f10906a);
            }

            @Override // Sa.a
            public final Qa.e m(Object obj, Qa.e eVar) {
                a aVar = new a(this.f10395D, this.f10396E, eVar);
                aVar.f10394C = obj;
                return aVar;
            }

            @Override // Sa.a
            public final Object t(Object obj) throws M8.T.f {
                Activity activity;
                p336xc.N n10 = (p336xc.N) this.f10394C;
                Object objE = Ra.b.e();
                int i10 = this.f10393B;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Ma.r.b(obj);
                    return obj;
                }
                Ma.r.b(obj);
                if (this.f10395D.f10321j == EnumC1056c.ALTERNATIVE_ONLY) {
                    M8.T.f fVar = new M8.T.f("requestPurchase cannot run Alternative Billing Only automatically. Use the explicit deprecated sequence: check availability, show the information dialog, complete developer payment, create a reporting token, then report it from your backend.");
                    this.f10395D.U0(fVar);
                    throw fVar;
                }
                N8.i iVarP = N8.j.p(this.f10396E);
                WeakReference weakReference = this.f10395D.f10322k;
                if (weakReference == null || (activity = (Activity) weakReference.get()) == null) {
                    activity = this.f10395D.f10325n;
                }
                Activity activity2 = activity;
                if (activity2 == null) {
                    this.f10395D.U0(M8.T.l.f10008w);
                    return AbstractC1199u.l();
                }
                AbstractC1991a abstractC1991a = this.f10395D.f10315d;
                if (abstractC1991a == null || !abstractC1991a.e()) {
                    this.f10395D.U0(M8.T.o.f10020w);
                    return AbstractC1199u.l();
                }
                if (iVarP.h().isEmpty()) {
                    this.f10395D.U0(M8.T.C1049e.f9969w);
                    return AbstractC1199u.l();
                }
                if (!N8.j.f(iVarP.h().size(), iVarP.j() != null)) {
                    this.f10395D.U0(new M8.T.C1048d("subscriptionProductReplacementParams requires exactly one target SKU"));
                    return AbstractC1199u.l();
                }
                int iO = N8.j.o(iVarP.f(), iVarP.e());
                if (iO > 1) {
                    this.f10395D.U0(new M8.T.C1048d("purchaseToken and originalExternalTransactionId are mutually exclusive"));
                    return AbstractC1199u.l();
                }
                if (iVarP.j() != null && iO != 1) {
                    this.f10395D.U0(new M8.T.C1048d("subscriptionProductReplacementParams requires exactly one update source"));
                    return AbstractC1199u.l();
                }
                String str = iVarP.k() == EnumC1052a1.Subs ? "subs" : "inapp";
                C1075i0 c1075i0 = this.f10395D;
                this.f10394C = n10;
                this.f10397u = iVarP;
                this.f10398v = activity2;
                this.f10399w = abstractC1991a;
                this.f10400x = str;
                this.f10401y = c1075i0;
                this.f10402z = iO;
                this.f10392A = 0;
                this.f10393B = 1;
                C3157o c3157o = new C3157o(Ra.b.c(this), 1);
                c3157o.D();
                p026bb.D d10 = new p026bb.D();
                N8.m mVarA = N8.n.a(c3157o, new d(d10, c1075i0, abstractC1991a));
                c cVar = new c(mVarA);
                d10.f27317q = cVar;
                M8.T tT1 = c1075i0.t1(abstractC1991a, AbstractC1199u.Y0(iVarP.h()), str, cVar);
                if (tT1 != null) {
                    M8.V.f10099a.k("requestPurchase rejected: " + tT1.getMessage(), "OpenIapModule");
                    if (tT1 instanceof M8.T.x) {
                        c1075i0.U0(tT1);
                    }
                    mVarA.e(tT1);
                } else if (c3157o.b()) {
                    List listC0 = AbstractC1199u.c0(iVarP.h());
                    ArrayList arrayList = new ArrayList(AbstractC1199u.w(listC0, 10));
                    Iterator it = listC0.iterator();
                    while (it.hasNext()) {
                        arrayList.add(C2000j.b.b().b((String) it.next()).c(str).a());
                    }
                    C2000j c2000jA = C2000j.a().b(arrayList).a();
                    p026bb.n.f(c2000jA, "build(...)");
                    abstractC1991a.h(c2000jA, new C0153a(new AtomicBoolean(false), c1075i0, c3157o, iVarP, listC0, str, abstractC1991a, cVar, activity2, n10));
                } else {
                    c1075i0.P0(abstractC1991a, cVar);
                }
                Object objW = c3157o.w();
                if (objW == Ra.b.e()) {
                    Sa.h.c(this);
                }
                return objW == objE ? objE : objW;
            }
        }

        P(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            P p10 = C1075i0.this.new P(eVar);
            p10.f10390v = obj;
            return p10;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            C1136u1 c1136u1 = (C1136u1) this.f10390v;
            Object objE = Ra.b.e();
            int i10 = this.f10389u;
            if (i10 == 0) {
                Ma.r.b(obj);
                p336xc.J jB = C3134c0.b();
                a aVar = new a(C1075i0.this, c1136u1, null);
                this.f10390v = Sa.l.a(c1136u1);
                this.f10389u = 1;
                obj = AbstractC3145i.f(jB, aVar, this);
                if (obj == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
            }
            return new x1((List) obj);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(C1136u1 c1136u1, Qa.e eVar) {
            return ((P) m(c1136u1, eVar)).t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: renamed from: M8.i0$Q */
    static final class Q extends Sa.m implements Function1 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f10436u;

        /* JADX INFO: renamed from: M8.i0$Q$a */
        static final class a extends Sa.m implements Function2 {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            Object f10438u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            int f10439v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ C1075i0 f10440w;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C1075i0 c1075i0, Qa.e eVar) {
                super(2, eVar);
                this.f10440w = c1075i0;
            }

            @Override // Sa.a
            public final Qa.e m(Object obj, Qa.e eVar) {
                return new a(this.f10440w, eVar);
            }

            @Override // Sa.a
            public final Object t(Object obj) throws M8.T.o {
                Object objE = Ra.b.e();
                int i10 = this.f10439v;
                if (i10 == 0) {
                    Ma.r.b(obj);
                    AbstractC1991a abstractC1991a = this.f10440w.f10315d;
                    if (abstractC1991a == null) {
                        throw M8.T.o.f10020w;
                    }
                    N8.h hVar = this.f10440w.f10318g;
                    this.f10438u = Sa.l.a(abstractC1991a);
                    this.f10439v = 1;
                    if (N8.r.n(abstractC1991a, hVar, false, this, 4, null) == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Ma.r.b(obj);
                }
                return Ma.D.f10906a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
            public final Object w(p336xc.N n10, Qa.e eVar) {
                return ((a) m(n10, eVar)).t(Ma.D.f10906a);
            }
        }

        Q(Qa.e eVar) {
            super(1, eVar);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public final Object c(Qa.e eVar) {
            return ((Q) z(eVar)).t(Ma.D.f10906a);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f10436u;
            if (i10 == 0) {
                Ma.r.b(obj);
                p336xc.J jB = C3134c0.b();
                a aVar = new a(C1075i0.this, null);
                this.f10436u = 1;
                if (AbstractC3145i.f(jB, aVar, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
            }
            return Ma.D.f10906a;
        }

        public final Qa.e z(Qa.e eVar) {
            return C1075i0.this.new Q(eVar);
        }
    }

    /* JADX INFO: renamed from: M8.i0$R */
    static final class R extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f10441u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f10442v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f10443w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ Activity f10445y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        R(Activity activity, Qa.e eVar) {
            super(2, eVar);
            this.f10445y = activity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Ma.D D(Method method, AbstractC1991a abstractC1991a, Activity activity, final C1075i0 c1075i0, final N8.f fVar) throws IllegalAccessException, InvocationTargetException {
            method.invoke(abstractC1991a, activity, Proxy.newProxyInstance(InterfaceC3100e.class.getClassLoader(), new Class[]{InterfaceC3100e.class}, new InvocationHandler() { // from class: M8.J0
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method2, Object[] objArr) {
                    return C1075i0.R.E(fVar, c1075i0, obj, method2, objArr);
                }
            }));
            return Ma.D.f10906a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object E(N8.f fVar, C1075i0 c1075i0, Object obj, Method method, Object[] objArr) {
            if (p026bb.n.c(method.getName(), "onAlternativeBillingOnlyInformationDialogResponse")) {
                Object obj2 = objArr != null ? objArr[0] : null;
                C1995e c1995eF0 = obj2 instanceof C1995e ? (C1995e) obj2 : null;
                M8.V.f10099a.a("Dialog result: " + (c1995eF0 != null ? Integer.valueOf(c1995eF0.c()) : null) + " - " + (c1995eF0 != null ? c1995eF0.a() : null), "OpenIapModule");
                if (c1995eF0 == null) {
                    c1995eF0 = c1075i0.F0("Missing alternative billing dialog result");
                }
                N8.f.g(fVar, c1995eF0, null, 2, null);
            }
            return null;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public final Object w(p336xc.N n10, Qa.e eVar) {
            return ((R) m(n10, eVar)).t(Ma.D.f10906a);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return C1075i0.this.new R(this.f10445y, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) throws NoSuchMethodException, M8.T.o {
            Object objE = Ra.b.e();
            int i10 = this.f10443w;
            boolean z10 = true;
            if (i10 == 0) {
                Ma.r.b(obj);
                final AbstractC1991a abstractC1991a = C1075i0.this.f10315d;
                if (abstractC1991a == null) {
                    throw M8.T.o.f10020w;
                }
                if (!abstractC1991a.e()) {
                    throw M8.T.o.f10020w;
                }
                M8.V.f10099a.a("Showing alternative billing information dialog...", "OpenIapModule");
                final Method method = abstractC1991a.getClass().getMethod("showAlternativeBillingOnlyInformationDialog", Activity.class, InterfaceC3100e.class);
                N8.h hVar = C1075i0.this.f10318g;
                final Activity activity = this.f10445y;
                final C1075i0 c1075i0 = C1075i0.this;
                Function1 function1 = new Function1() { // from class: M8.I0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object c(Object obj2) {
                        return C1075i0.R.D(method, abstractC1991a, activity, c1075i0, (N8.f) obj2);
                    }
                };
                this.f10441u = Sa.l.a(abstractC1991a);
                this.f10442v = Sa.l.a(method);
                this.f10443w = 1;
                obj = hVar.f(abstractC1991a, function1, this);
                if (obj == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
            }
            C1995e c1995e = (C1995e) obj;
            int iC = c1995e.c();
            if (iC != 0) {
                if (iC != 1) {
                    M8.V.e(M8.V.f10099a, "Information dialog failed: " + c1995e.a(), null, "OpenIapModule", 2, null);
                } else {
                    M8.V.f10099a.a("User canceled information dialog", "OpenIapModule");
                }
                z10 = false;
            }
            return Sa.b.a(z10);
        }
    }

    /* JADX INFO: renamed from: M8.i0$S */
    static final class S extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        final /* synthetic */ Activity f10446A;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f10447u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f10448v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f10449w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f10450x;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ C1105k f10452z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        S(C1105k c1105k, Activity activity, Qa.e eVar) {
            super(2, eVar);
            this.f10452z = c1105k;
            this.f10446A = activity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Ma.D D(int i10, C1105k c1105k, AbstractC1991a abstractC1991a, Activity activity, final C1075i0 c1075i0, final N8.f fVar) {
            try {
                Object objInvoke = AbstractC3108m.class.getMethod("newBuilder", null).invoke(null, null);
                AbstractC3108m.a.class.getMethod("setBillingProgram", Integer.TYPE).invoke(objInvoke, Integer.valueOf(i10));
                AbstractC3108m.a.class.getMethod("setExternalTransactionToken", String.class).invoke(objInvoke, c1105k.b());
                abstractC1991a.getClass().getMethod("showBillingProgramInformationDialog", Activity.class, AbstractC3108m.class, InterfaceC3107l.class).invoke(abstractC1991a, activity, AbstractC3108m.a.class.getMethod("build", null).invoke(objInvoke, null), Proxy.newProxyInstance(InterfaceC3107l.class.getClassLoader(), new Class[]{InterfaceC3107l.class}, new InvocationHandler() { // from class: M8.L0
                    @Override // java.lang.reflect.InvocationHandler
                    public final Object invoke(Object obj, Method method, Object[] objArr) {
                        return C1075i0.S.E(c1075i0, fVar, obj, method, objArr);
                    }
                }));
            } catch (ClassNotFoundException e10) {
                M8.V.f10099a.d("BillingProgramInformationDialogParams not found. Requires Billing Library 9.1.0+", e10, "OpenIapModule");
                N8.f.d(fVar, new M8.T.f(null, 1, null), null, 2, null);
            } catch (NoSuchMethodException e11) {
                M8.V.f10099a.d("showBillingProgramInformationDialog not found. Requires Billing Library 9.1.0+", e11, "OpenIapModule");
                N8.f.d(fVar, new M8.T.f(null, 1, null), null, 2, null);
            } catch (Exception e12) {
                M8.V.f10099a.d("Failed to show Billing Program information dialog: " + e12.getMessage(), e12, "OpenIapModule");
                String message = e12.getMessage();
                if (message == null) {
                    message = e12.getClass().getSimpleName();
                }
                N8.f.d(fVar, new M8.T.t(message), null, 2, null);
            }
            return Ma.D.f10906a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object E(C1075i0 c1075i0, N8.f fVar, Object obj, Method method, Object[] objArr) {
            if (p026bb.n.c(method.getName(), "onBillingProgramInformationDialogResponse")) {
                Object obj2 = objArr != null ? objArr[0] : null;
                C1995e c1995eF0 = obj2 instanceof C1995e ? (C1995e) obj2 : null;
                if (c1995eF0 == null) {
                    c1995eF0 = c1075i0.F0("Missing Billing Program information dialog result");
                }
                N8.f.g(fVar, P8.c.a(c1995eF0), null, 2, null);
            }
            return null;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public final Object w(p336xc.N n10, Qa.e eVar) {
            return ((S) m(n10, eVar)).t(Ma.D.f10906a);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return C1075i0.this.new S(this.f10452z, this.f10446A, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) throws M8.T.C1048d, M8.T.o {
            Object objE = Ra.b.e();
            int i10 = this.f10450x;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                return obj;
            }
            Ma.r.b(obj);
            final AbstractC1991a abstractC1991a = C1075i0.this.f10315d;
            if (abstractC1991a == null) {
                throw M8.T.o.f10020w;
            }
            if (!abstractC1991a.e()) {
                throw M8.T.o.f10020w;
            }
            EnumC1074i enumC1074iC0 = C1075i0.this.C0(this.f10452z.a());
            final int iE0 = C1075i0.this.E0(enumC1074iC0);
            if (enumC1074iC0 != EnumC1074i.BillingChoice) {
                throw new M8.T.C1048d("showBillingProgramInformationDialog only supports BILLING_CHOICE");
            }
            N8.h hVar = C1075i0.this.f10318g;
            final C1105k c1105k = this.f10452z;
            final Activity activity = this.f10446A;
            final C1075i0 c1075i0 = C1075i0.this;
            Function1 function1 = new Function1() { // from class: M8.K0
                @Override // kotlin.jvm.functions.Function1
                public final Object c(Object obj2) {
                    return C1075i0.S.D(iE0, c1105k, abstractC1991a, activity, c1075i0, (N8.f) obj2);
                }
            };
            this.f10447u = Sa.l.a(abstractC1991a);
            this.f10448v = Sa.l.a(enumC1074iC0);
            this.f10449w = iE0;
            this.f10450x = 1;
            Object objF = hVar.f(abstractC1991a, function1, this);
            return objF == objE ? objE : objF;
        }
    }

    /* JADX INFO: renamed from: M8.i0$T */
    static final class T extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f10453u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f10454v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private /* synthetic */ Object f10455w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ M8.J f10457y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ Activity f10458z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        T(M8.J j10, Activity activity, Qa.e eVar) {
            super(2, eVar);
            this.f10457y = j10;
            this.f10458z = activity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Ma.D D(M8.J j10, final C1075i0 c1075i0, AbstractC1991a abstractC1991a, Activity activity, final p336xc.N n10, final N8.f fVar) {
            List listE;
            try {
                Object objInvoke = AbstractC3116v.class.getMethod("newBuilder", null).invoke(null, null);
                if (j10 != null && (listE = j10.a()) != null) {
                    if (listE.isEmpty()) {
                        listE = null;
                    }
                    if (listE == null) {
                        listE = AbstractC1199u.e(M8.I.Transactional);
                    }
                    return Ma.D.f10906a;
                }
                listE = AbstractC1199u.e(M8.I.Transactional);
                Iterator it = listE.iterator();
                while (it.hasNext()) {
                    AbstractC3116v.a.class.getMethod("addInAppMessageCategoryToShow", Integer.TYPE).invoke(objInvoke, Integer.valueOf(c1075i0.r1((M8.I) it.next())));
                }
                Object objInvoke2 = abstractC1991a.getClass().getMethod("showInAppMessages", Activity.class, AbstractC3116v.class, InterfaceC3117w.class).invoke(abstractC1991a, activity, AbstractC3116v.a.class.getMethod("build", null).invoke(objInvoke, null), Proxy.newProxyInstance(InterfaceC3117w.class.getClassLoader(), new Class[]{InterfaceC3117w.class}, new InvocationHandler() { // from class: M8.N0
                    @Override // java.lang.reflect.InvocationHandler
                    public final Object invoke(Object obj, Method method, Object[] objArr) {
                        return C1075i0.T.E(n10, fVar, c1075i0, obj, method, objArr);
                    }
                }));
                C1995e c1995e = objInvoke2 instanceof C1995e ? (C1995e) objInvoke2 : null;
                if (c1995e != null && c1995e.c() != 0) {
                    N8.f.d(fVar, new M8.T.t(c1995e.a()), null, 2, null);
                }
            } catch (ClassNotFoundException e10) {
                M8.V.f10099a.d("InAppMessageParams not found. Requires Billing Library 4.1.0+", e10, "OpenIapModule");
                N8.f.d(fVar, new M8.T.f(null, 1, null), null, 2, null);
            } catch (NoSuchMethodException e11) {
                M8.V.f10099a.d("showInAppMessages not found. Requires Billing Library 4.1.0+", e11, "OpenIapModule");
                N8.f.d(fVar, new M8.T.f(null, 1, null), null, 2, null);
            } catch (Exception e12) {
                M8.V.f10099a.d("Failed to show in-app messages: " + e12.getMessage(), e12, "OpenIapModule");
                String message = e12.getMessage();
                if (message == null) {
                    message = e12.getClass().getSimpleName();
                }
                N8.f.d(fVar, new M8.T.t(message), null, 2, null);
            }
            return Ma.D.f10906a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:32:0x0061  */
        /* JADX WARN: Code duplicated, block: B:35:0x0066 A[Catch: all -> 0x005f, TryCatch #1 {all -> 0x005f, blocks: (B:27:0x004e, B:29:0x005a, B:33:0x0062, B:35:0x0066, B:37:0x006a), top: B:47:0x004e }] */
        /* JADX WARN: Code duplicated, block: B:36:0x0069  */
        /* JADX WARN: Code duplicated, block: B:42:0x007f  */
        public static final Object E(p336xc.N n10, N8.f fVar, C1075i0 c1075i0, Object obj, Method method, Object[] objArr) {
            Object objB;
            Object objInvoke;
            Object objB2;
            String str;
            Method method2;
            if (p026bb.n.c(method.getName(), "onInAppMessageResponse")) {
                Object obj2 = objArr != null ? objArr[0] : null;
                try {
                    Ma.q.a aVar = Ma.q.f10928r;
                    Object objInvoke2 = (obj2 == null || (method2 = obj2.getClass().getMethod("getResponseCode", null)) == null) ? null : method2.invoke(obj2, null);
                    objB = Ma.q.b(objInvoke2 instanceof Integer ? (Integer) objInvoke2 : null);
                } catch (Throwable th) {
                    Ma.q.a aVar2 = Ma.q.f10928r;
                    objB = Ma.q.b(Ma.r.a(th));
                }
                if (Ma.q.f(objB)) {
                    objB = null;
                }
                Integer num = (Integer) objB;
                if (obj2 != null) {
                    try {
                        Method method3 = obj2.getClass().getMethod("getPurchaseToken", null);
                        if (method3 != null) {
                            objInvoke = method3.invoke(obj2, null);
                        } else {
                            objInvoke = null;
                        }
                        if (objInvoke instanceof String) {
                            str = (String) objInvoke;
                        } else {
                            str = null;
                        }
                        objB2 = Ma.q.b(str);
                    } catch (Throwable th2) {
                        Ma.q.a aVar3 = Ma.q.f10928r;
                        objB2 = Ma.q.b(Ma.r.a(th2));
                    }
                    if (Ma.q.f(objB2)) {
                        objB2 = null;
                    }
                    N8.f.g(fVar, new M8.L((String) objB2, c1075i0.s1(num)), null, 2, null);
                } else {
                    objInvoke = null;
                    if (objInvoke instanceof String) {
                        str = (String) objInvoke;
                    } else {
                        str = null;
                    }
                    objB2 = Ma.q.b(str);
                    if (Ma.q.f(objB2)) {
                        objB2 = null;
                    }
                    N8.f.g(fVar, new M8.L((String) objB2, c1075i0.s1(num)), null, 2, null);
                }
            }
            return null;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public final Object w(p336xc.N n10, Qa.e eVar) {
            return ((T) m(n10, eVar)).t(Ma.D.f10906a);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            T t10 = C1075i0.this.new T(this.f10457y, this.f10458z, eVar);
            t10.f10455w = obj;
            return t10;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws M8.T.o {
            final p336xc.N n10 = (p336xc.N) this.f10455w;
            Object objE = Ra.b.e();
            int i10 = this.f10454v;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                return obj;
            }
            Ma.r.b(obj);
            final AbstractC1991a abstractC1991a = C1075i0.this.f10315d;
            if (abstractC1991a == null) {
                throw M8.T.o.f10020w;
            }
            if (!abstractC1991a.e()) {
                throw M8.T.o.f10020w;
            }
            N8.h hVar = C1075i0.this.f10318g;
            final M8.J j10 = this.f10457y;
            final C1075i0 c1075i0 = C1075i0.this;
            final Activity activity = this.f10458z;
            Function1 function1 = new Function1() { // from class: M8.M0
                @Override // kotlin.jvm.functions.Function1
                public final Object c(Object obj2) {
                    return C1075i0.T.D(j10, c1075i0, abstractC1991a, activity, n10, (N8.f) obj2);
                }
            };
            this.f10455w = Sa.l.a(n10);
            this.f10453u = Sa.l.a(abstractC1991a);
            this.f10454v = 1;
            Object objF = hVar.f(abstractC1991a, function1, this);
            return objF == objE ? objE : objF;
        }
    }

    /* JADX INFO: renamed from: M8.i0$U */
    static final class U extends Sa.m implements Function1 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f10459u;

        /* JADX INFO: renamed from: M8.i0$U$a */
        static final /* synthetic */ class a extends AbstractC1954l implements Function1 {
            a(Object obj) {
                super(1, obj, C1075i0.class, "addSubscriptionBillingIssueListener", "addSubscriptionBillingIssueListener(Ldev/hyo/openiap/listener/OpenIapSubscriptionBillingIssueListener;)V", 0);
            }

            public final void J(OpenIapSubscriptionBillingIssueListener openIapSubscriptionBillingIssueListener) {
                p026bb.n.g(openIapSubscriptionBillingIssueListener, "p0");
                ((C1075i0) this.f27342r).x0(openIapSubscriptionBillingIssueListener);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object c(Object obj) {
                J((OpenIapSubscriptionBillingIssueListener) obj);
                return Ma.D.f10906a;
            }
        }

        /* JADX INFO: renamed from: M8.i0$U$b */
        static final /* synthetic */ class b extends AbstractC1954l implements Function1 {
            b(Object obj) {
                super(1, obj, C1075i0.class, "removeSubscriptionBillingIssueListener", "removeSubscriptionBillingIssueListener(Ldev/hyo/openiap/listener/OpenIapSubscriptionBillingIssueListener;)V", 0);
            }

            public final void J(OpenIapSubscriptionBillingIssueListener openIapSubscriptionBillingIssueListener) {
                p026bb.n.g(openIapSubscriptionBillingIssueListener, "p0");
                ((C1075i0) this.f27342r).F1(openIapSubscriptionBillingIssueListener);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object c(Object obj) {
                J((OpenIapSubscriptionBillingIssueListener) obj);
                return Ma.D.f10906a;
            }
        }

        U(Qa.e eVar) {
            super(1, eVar);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public final Object c(Qa.e eVar) {
            return ((U) z(eVar)).t(Ma.D.f10906a);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f10459u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                return obj;
            }
            Ma.r.b(obj);
            a aVar = new a(C1075i0.this);
            b bVar = new b(C1075i0.this);
            this.f10459u = 1;
            Object objJ = N8.j.j(aVar, bVar, this);
            return objJ == objE ? objE : objJ;
        }

        public final Qa.e z(Qa.e eVar) {
            return C1075i0.this.new U(eVar);
        }
    }

    /* JADX INFO: renamed from: M8.i0$V */
    static final class V extends Sa.m implements Function1 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f10461u;

        /* JADX INFO: renamed from: M8.i0$V$a */
        static final /* synthetic */ class a extends AbstractC1954l implements Function1 {
            a(Object obj) {
                super(1, obj, C1075i0.class, "addUserChoiceBillingListener", "addUserChoiceBillingListener(Ldev/hyo/openiap/listener/OpenIapUserChoiceBillingListener;)V", 0);
            }

            public final void J(OpenIapUserChoiceBillingListener openIapUserChoiceBillingListener) {
                p026bb.n.g(openIapUserChoiceBillingListener, "p0");
                ((C1075i0) this.f27342r).y0(openIapUserChoiceBillingListener);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object c(Object obj) {
                J((OpenIapUserChoiceBillingListener) obj);
                return Ma.D.f10906a;
            }
        }

        /* JADX INFO: renamed from: M8.i0$V$b */
        static final /* synthetic */ class b extends AbstractC1954l implements Function1 {
            b(Object obj) {
                super(1, obj, C1075i0.class, "removeUserChoiceBillingListener", "removeUserChoiceBillingListener(Ldev/hyo/openiap/listener/OpenIapUserChoiceBillingListener;)V", 0);
            }

            public final void J(OpenIapUserChoiceBillingListener openIapUserChoiceBillingListener) {
                p026bb.n.g(openIapUserChoiceBillingListener, "p0");
                ((C1075i0) this.f27342r).G1(openIapUserChoiceBillingListener);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object c(Object obj) {
                J((OpenIapUserChoiceBillingListener) obj);
                return Ma.D.f10906a;
            }
        }

        V(Qa.e eVar) {
            super(1, eVar);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public final Object c(Qa.e eVar) {
            return ((V) z(eVar)).t(Ma.D.f10906a);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f10461u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                return obj;
            }
            Ma.r.b(obj);
            a aVar = new a(C1075i0.this);
            b bVar = new b(C1075i0.this);
            this.f10461u = 1;
            Object objK = N8.j.k(aVar, bVar, this);
            return objK == objE ? objE : objK;
        }

        public final Qa.e z(Qa.e eVar) {
            return C1075i0.this.new V(eVar);
        }
    }

    /* JADX INFO: renamed from: M8.i0$W */
    static final class W extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f10463u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f10464v;

        W(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            W w10 = C1075i0.this.new W(eVar);
            w10.f10464v = obj;
            return w10;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            T1 t10 = (T1) this.f10464v;
            Object objE = Ra.b.e();
            int i10 = this.f10463u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                return obj;
            }
            Ma.r.b(obj);
            Function2 function2P1 = C1075i0.this.p1();
            this.f10464v = Sa.l.a(t10);
            this.f10463u = 1;
            Object objW = function2P1.w(t10, this);
            return objW == objE ? objE : objW;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(T1 t10, Qa.e eVar) {
            return ((W) m(t10, eVar)).t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: renamed from: M8.i0$X */
    static final class X extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f10466u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f10467v;

        X(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            X x10 = new X(eVar);
            x10.f10467v = obj;
            return x10;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            T1 t10 = (T1) this.f10467v;
            Object objE = Ra.b.e();
            int i10 = this.f10466u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                return obj;
            }
            Ma.r.b(obj);
            this.f10467v = Sa.l.a(t10);
            this.f10466u = 1;
            Object objI = P8.e.i(t10, "OpenIapModule", null, this, 4, null);
            return objI == objE ? objE : objI;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(T1 t10, Qa.e eVar) {
            return ((X) m(t10, eVar)).t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: renamed from: M8.i0$Y */
    static final class Y extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f10468u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f10469v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        /* synthetic */ Object f10470w;

        Y(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            Y y10 = new Y(eVar);
            y10.f10470w = obj;
            return y10;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws M8.T.C1048d, M8.T.f {
            V1 v10 = (V1) this.f10470w;
            Object objE = Ra.b.e();
            int i10 = this.f10469v;
            if (i10 == 0) {
                Ma.r.b(obj);
                if (v10.b() != EnumC1119o1.Iapkit) {
                    throw new M8.T.f(null, 1, null);
                }
                E1 e1A = v10.a();
                if (e1A == null) {
                    throw new M8.T.C1048d("Missing IAPKit verification parameters");
                }
                this.f10470w = v10;
                this.f10468u = Sa.l.a(e1A);
                this.f10469v = 1;
                obj = P8.e.k(e1A, "OpenIapModule", null, this, 4, null);
                if (obj == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
            }
            return new W1(null, (F1) obj, v10.b(), 1, null);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(V1 v10, Qa.e eVar) {
            return ((Y) m(v10, eVar)).t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: renamed from: M8.i0$a, reason: case insensitive filesystem */
    private static final class C1076a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final EnumC1056c f10471a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set f10472b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final EnumC1071h f10473c;

        public C1076a(EnumC1056c enumC1056c, Set set, EnumC1071h enumC1071h) {
            p026bb.n.g(enumC1056c, "alternativeBillingMode");
            p026bb.n.g(set, "billingPrograms");
            p026bb.n.g(enumC1071h, "billingChoiceScreenType");
            this.f10471a = enumC1056c;
            this.f10472b = set;
            this.f10473c = enumC1071h;
        }

        public final EnumC1056c a() {
            return this.f10471a;
        }

        public final EnumC1071h b() {
            return this.f10473c;
        }

        public final Set c() {
            return this.f10472b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1076a)) {
                return false;
            }
            C1076a c1076a = (C1076a) obj;
            return this.f10471a == c1076a.f10471a && p026bb.n.c(this.f10472b, c1076a.f10472b) && this.f10473c == c1076a.f10473c;
        }

        public int hashCode() {
            return (((this.f10471a.hashCode() * 31) + this.f10472b.hashCode()) * 31) + this.f10473c.hashCode();
        }

        public String toString() {
            return "BillingConnectionConfiguration(alternativeBillingMode=" + this.f10471a + ", billingPrograms=" + this.f10472b + ", billingChoiceScreenType=" + this.f10473c + ")";
        }
    }

    /* JADX INFO: renamed from: M8.i0$b, reason: case insensitive filesystem */
    public static final class C1077b {
        public /* synthetic */ C1077b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C1077b() {
        }
    }

    /* JADX INFO: renamed from: M8.i0$d, reason: case insensitive filesystem */
    private static final class C1079d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AbstractC1991a f10478a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C1078c f10479b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final C1081f f10480c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List f10481d;

        public C1079d(AbstractC1991a abstractC1991a, C1078c c1078c, C1081f c1081f, List list) {
            p026bb.n.g(list, "operationFailures");
            this.f10478a = abstractC1991a;
            this.f10479b = c1078c;
            this.f10480c = c1081f;
            this.f10481d = list;
        }

        public final AbstractC1991a a() {
            return this.f10478a;
        }

        public final C1078c b() {
            return this.f10479b;
        }

        public final List c() {
            return this.f10481d;
        }

        public final C1081f d() {
            return this.f10480c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1079d)) {
                return false;
            }
            C1079d c1079d = (C1079d) obj;
            return p026bb.n.c(this.f10478a, c1079d.f10478a) && p026bb.n.c(this.f10479b, c1079d.f10479b) && p026bb.n.c(this.f10480c, c1079d.f10480c) && p026bb.n.c(this.f10481d, c1079d.f10481d);
        }

        public int hashCode() {
            AbstractC1991a abstractC1991a = this.f10478a;
            int iHashCode = (abstractC1991a == null ? 0 : abstractC1991a.hashCode()) * 31;
            C1078c c1078c = this.f10479b;
            int iHashCode2 = (iHashCode + (c1078c == null ? 0 : c1078c.hashCode())) * 31;
            C1081f c1081f = this.f10480c;
            return ((iHashCode2 + (c1081f != null ? c1081f.hashCode() : 0)) * 31) + this.f10481d.hashCode();
        }

        public String toString() {
            return "ConnectionEnd(client=" + this.f10478a + ", initAttempt=" + this.f10479b + ", pendingPurchase=" + this.f10480c + ", operationFailures=" + this.f10481d + ")";
        }
    }

    /* JADX INFO: renamed from: M8.i0$e, reason: case insensitive filesystem */
    private static final class C1080e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C1078c f10482a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f10483b;

        public C1080e(C1078c c1078c, boolean z10) {
            p026bb.n.g(c1078c, "attempt");
            this.f10482a = c1078c;
            this.f10483b = z10;
        }

        public final C1078c a() {
            return this.f10482a;
        }

        public final boolean b() {
            return this.f10483b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1080e)) {
                return false;
            }
            C1080e c1080e = (C1080e) obj;
            return p026bb.n.c(this.f10482a, c1080e.f10482a) && this.f10483b == c1080e.f10483b;
        }

        public int hashCode() {
            return (this.f10482a.hashCode() * 31) + Boolean.hashCode(this.f10483b);
        }

        public String toString() {
            return "ConnectionStart(attempt=" + this.f10482a + ", isOwner=" + this.f10483b + ")";
        }
    }

    /* JADX INFO: renamed from: M8.i0$g, reason: case insensitive filesystem */
    private static final class C1082g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f10491a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final EnumC1058c1 f10492b;

        public C1082g(String str, EnumC1058c1 enumC1058c1) {
            p026bb.n.g(str, "productType");
            p026bb.n.g(enumC1058c1, "status");
            this.f10491a = str;
            this.f10492b = enumC1058c1;
        }

        public final String a() {
            return this.f10491a;
        }

        public final EnumC1058c1 b() {
            return this.f10492b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1082g)) {
                return false;
            }
            C1082g c1082g = (C1082g) obj;
            return p026bb.n.c(this.f10491a, c1082g.f10491a) && this.f10492b == c1082g.f10492b;
        }

        public int hashCode() {
            return (this.f10491a.hashCode() * 31) + this.f10492b.hashCode();
        }

        public String toString() {
            return "UnfetchedStatus(productType=" + this.f10491a + ", status=" + this.f10492b + ")";
        }
    }

    /* JADX INFO: renamed from: M8.i0$h, reason: case insensitive filesystem */
    public static final /* synthetic */ class C1083h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10493a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f10494b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f10495c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ int[] f10496d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final /* synthetic */ int[] f10497e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ int[] f10498f;

        static {
            int[] iArr = new int[EnumC1074i.values().length];
            try {
                iArr[EnumC1074i.ExternalContentLink.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1074i.ExternalOffer.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC1074i.ExternalPayments.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC1074i.BillingChoice.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC1074i.UserChoiceBilling.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC1074i.Unspecified.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f10493a = iArr;
            int[] iArr2 = new int[EnumC1065f.values().length];
            try {
                iArr2[EnumC1065f.RectangularFourByOne.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[EnumC1065f.RectangularThreeByOne.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[EnumC1065f.RectangularTwoByTwo.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            f10494b = iArr2;
            int[] iArr3 = new int[EnumC1123q.values().length];
            try {
                iArr3[EnumC1123q.InApp.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[EnumC1123q.ExternalLink.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[EnumC1123q.DeveloperBillingTypeUnspecified.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            f10495c = iArr3;
            int[] iArr4 = new int[M8.I.values().length];
            try {
                iArr4[M8.I.UnknownInAppMessageCategoryId.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr4[M8.I.Transactional.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            f10496d = iArr4;
            int[] iArr5 = new int[EnumC1056c.values().length];
            try {
                iArr5[EnumC1056c.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr5[EnumC1056c.USER_CHOICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr5[EnumC1056c.ALTERNATIVE_ONLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused17) {
            }
            f10497e = iArr5;
            int[] iArr6 = new int[EnumC1117o.values().length];
            try {
                iArr6[EnumC1117o.LaunchInExternalBrowserOrApp.ordinal()] = 1;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr6[EnumC1117o.CallerWillLaunchLink.ordinal()] = 2;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr6[EnumC1117o.Unspecified.ordinal()] = 3;
            } catch (NoSuchFieldError unused20) {
            }
            f10498f = iArr6;
        }
    }

    /* JADX INFO: renamed from: M8.i0$i, reason: case insensitive filesystem */
    static final class C1084i extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f10499u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f10500v;

        /* JADX INFO: renamed from: M8.i0$i$a */
        static final class a extends Sa.m implements Function2 {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            Object f10502u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            Object f10503v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            int f10504w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            final /* synthetic */ C1075i0 f10505x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            final /* synthetic */ String f10506y;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C1075i0 c1075i0, String str, Qa.e eVar) {
                super(2, eVar);
                this.f10505x = c1075i0;
                this.f10506y = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Ma.D D(AbstractC1991a abstractC1991a, C3097b c3097b, final N8.f fVar) {
                abstractC1991a.a(c3097b, new InterfaceC3098c() { // from class: M8.k0
                    @Override // p327x3.InterfaceC3098c
                    public final void a(C1995e c1995e) {
                        C1075i0.C1084i.a.E(fVar, c1995e);
                    }
                });
                return Ma.D.f10906a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void E(N8.f fVar, C1995e c1995e) {
                if (c1995e.c() == 0) {
                    N8.f.g(fVar, Boolean.TRUE, null, 2, null);
                    return;
                }
                M8.V.f10099a.k("Failed to acknowledge purchase: " + c1995e.a(), "OpenIapModule");
                N8.f.g(fVar, Boolean.FALSE, null, 2, null);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
            public final Object w(p336xc.N n10, Qa.e eVar) {
                return ((a) m(n10, eVar)).t(Ma.D.f10906a);
            }

            @Override // Sa.a
            public final Qa.e m(Object obj, Qa.e eVar) {
                return new a(this.f10505x, this.f10506y, eVar);
            }

            @Override // Sa.a
            public final Object t(Object obj) throws M8.T.o {
                Object objE = Ra.b.e();
                int i10 = this.f10504w;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Ma.r.b(obj);
                    return obj;
                }
                Ma.r.b(obj);
                final AbstractC1991a abstractC1991a = this.f10505x.f10315d;
                if (abstractC1991a == null) {
                    throw M8.T.o.f10020w;
                }
                final C3097b c3097bA = C3097b.b().b(this.f10506y).a();
                p026bb.n.f(c3097bA, "build(...)");
                N8.h hVar = this.f10505x.f10318g;
                Function1 function1 = new Function1() { // from class: M8.j0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object c(Object obj2) {
                        return C1075i0.C1084i.a.D(abstractC1991a, c3097bA, (N8.f) obj2);
                    }
                };
                this.f10502u = Sa.l.a(abstractC1991a);
                this.f10503v = Sa.l.a(c3097bA);
                this.f10504w = 1;
                Object objF = hVar.f(abstractC1991a, function1, this);
                return objF == objE ? objE : objF;
            }
        }

        C1084i(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            C1084i c1084i = C1075i0.this.new C1084i(eVar);
            c1084i.f10500v = obj;
            return c1084i;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            String str = (String) this.f10500v;
            Object objE = Ra.b.e();
            int i10 = this.f10499u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                return obj;
            }
            Ma.r.b(obj);
            p336xc.J jB = C3134c0.b();
            a aVar = new a(C1075i0.this, str, null);
            this.f10500v = Sa.l.a(str);
            this.f10499u = 1;
            Object objF = AbstractC3145i.f(jB, aVar, this);
            return objF == objE ? objE : objF;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(String str, Qa.e eVar) {
            return ((C1084i) m(str, eVar)).t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: renamed from: M8.i0$j, reason: case insensitive filesystem */
    static final /* synthetic */ class C1085j extends AbstractC1954l implements p012ab.a {
        C1085j(Object obj) {
            super(0, obj, AtomicReference.class, "get", "get()Ljava/lang/Object;", 0);
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public final AbstractC1991a invoke() {
            return (AbstractC1991a) ((AtomicReference) this.f27342r).get();
        }
    }

    /* JADX INFO: renamed from: M8.i0$k, reason: case insensitive filesystem */
    static final class C1086k extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f10507u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f10508v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f10509w;

        C1086k(Qa.e eVar) {
            super(2, eVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Ma.D D(Method method, AbstractC1991a abstractC1991a, final N8.f fVar) throws IllegalAccessException, InvocationTargetException {
            method.invoke(abstractC1991a, Proxy.newProxyInstance(InterfaceC3099d.class.getClassLoader(), new Class[]{InterfaceC3099d.class}, new InvocationHandler() { // from class: M8.m0
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method2, Object[] objArr) {
                    return C1075i0.C1086k.E(fVar, obj, method2, objArr);
                }
            }));
            return Ma.D.f10906a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object E(N8.f fVar, Object obj, Method method, Object[] objArr) {
            if (p026bb.n.c(method.getName(), "onAlternativeBillingOnlyAvailabilityResponse")) {
                Object obj2 = objArr != null ? objArr[0] : null;
                C1995e c1995e = obj2 instanceof C1995e ? (C1995e) obj2 : null;
                M8.V v10 = M8.V.f10099a;
                v10.a("Availability check result: " + (c1995e != null ? Integer.valueOf(c1995e.c()) : null) + " - " + (c1995e != null ? c1995e.a() : null), "OpenIapModule");
                if (c1995e == null || c1995e.c() != 0) {
                    M8.V.e(v10, "✗ Alternative billing not available: " + (c1995e != null ? c1995e.a() : null), null, "OpenIapModule", 2, null);
                    N8.f.g(fVar, Boolean.FALSE, null, 2, null);
                } else {
                    v10.a("✓ Alternative billing is available", "OpenIapModule");
                    N8.f.g(fVar, Boolean.TRUE, null, 2, null);
                }
            }
            return null;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public final Object w(p336xc.N n10, Qa.e eVar) {
            return ((C1086k) m(n10, eVar)).t(Ma.D.f10906a);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return C1075i0.this.new C1086k(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) throws NoSuchMethodException, M8.T.o {
            Object objE = Ra.b.e();
            int i10 = this.f10509w;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                return obj;
            }
            Ma.r.b(obj);
            final AbstractC1991a abstractC1991a = C1075i0.this.f10315d;
            if (abstractC1991a == null) {
                throw M8.T.o.f10020w;
            }
            if (!abstractC1991a.e()) {
                throw M8.T.o.f10020w;
            }
            M8.V.f10099a.a("Checking alternative billing availability...", "OpenIapModule");
            final Method method = abstractC1991a.getClass().getMethod("isAlternativeBillingOnlyAvailableAsync", InterfaceC3099d.class);
            N8.h hVar = C1075i0.this.f10318g;
            Function1 function1 = new Function1() { // from class: M8.l0
                @Override // kotlin.jvm.functions.Function1
                public final Object c(Object obj2) {
                    return C1075i0.C1086k.D(method, abstractC1991a, (N8.f) obj2);
                }
            };
            this.f10507u = Sa.l.a(abstractC1991a);
            this.f10508v = Sa.l.a(method);
            this.f10509w = 1;
            Object objF = hVar.f(abstractC1991a, function1, this);
            return objF == objE ? objE : objF;
        }
    }

    /* JADX INFO: renamed from: M8.i0$l, reason: case insensitive filesystem */
    static final /* synthetic */ class C1087l extends AbstractC1954l implements p012ab.a {
        C1087l(Object obj) {
            super(0, obj, C1075i0.class, "clearPurchaseStateLocked", "clearPurchaseStateLocked()V", 0);
        }

        public final void J() {
            ((C1075i0) this.f27342r).Q0();
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            J();
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: renamed from: M8.i0$m, reason: case insensitive filesystem */
    static final class C1088m extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f10511u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f10512v;

        /* JADX INFO: renamed from: M8.i0$m$a */
        static final class a extends Sa.m implements Function2 {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            Object f10514u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            Object f10515v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            int f10516w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            final /* synthetic */ C1075i0 f10517x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            final /* synthetic */ String f10518y;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C1075i0 c1075i0, String str, Qa.e eVar) {
                super(2, eVar);
                this.f10517x = c1075i0;
                this.f10518y = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Ma.D D(AbstractC1991a abstractC1991a, C3111p c3111p, final N8.f fVar) {
                abstractC1991a.b(c3111p, new InterfaceC3112q() { // from class: M8.o0
                    @Override // p327x3.InterfaceC3112q
                    public final void a(C1995e c1995e, String str) {
                        C1075i0.C1088m.a.E(fVar, c1995e, str);
                    }
                });
                return Ma.D.f10906a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void E(N8.f fVar, C1995e c1995e, String str) {
                if (c1995e.c() == 0) {
                    N8.f.g(fVar, Boolean.TRUE, null, 2, null);
                    return;
                }
                M8.V.f10099a.k("Failed to consume purchase: " + c1995e.a(), "OpenIapModule");
                N8.f.g(fVar, Boolean.FALSE, null, 2, null);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
            public final Object w(p336xc.N n10, Qa.e eVar) {
                return ((a) m(n10, eVar)).t(Ma.D.f10906a);
            }

            @Override // Sa.a
            public final Qa.e m(Object obj, Qa.e eVar) {
                return new a(this.f10517x, this.f10518y, eVar);
            }

            @Override // Sa.a
            public final Object t(Object obj) throws M8.T.o {
                Object objE = Ra.b.e();
                int i10 = this.f10516w;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Ma.r.b(obj);
                    return obj;
                }
                Ma.r.b(obj);
                final AbstractC1991a abstractC1991a = this.f10517x.f10315d;
                if (abstractC1991a == null) {
                    throw M8.T.o.f10020w;
                }
                final C3111p c3111pA = C3111p.b().b(this.f10518y).a();
                p026bb.n.f(c3111pA, "build(...)");
                N8.h hVar = this.f10517x.f10318g;
                Function1 function1 = new Function1() { // from class: M8.n0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object c(Object obj2) {
                        return C1075i0.C1088m.a.D(abstractC1991a, c3111pA, (N8.f) obj2);
                    }
                };
                this.f10514u = Sa.l.a(abstractC1991a);
                this.f10515v = Sa.l.a(c3111pA);
                this.f10516w = 1;
                Object objF = hVar.f(abstractC1991a, function1, this);
                return objF == objE ? objE : objF;
            }
        }

        C1088m(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            C1088m c1088m = C1075i0.this.new C1088m(eVar);
            c1088m.f10512v = obj;
            return c1088m;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            String str = (String) this.f10512v;
            Object objE = Ra.b.e();
            int i10 = this.f10511u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                return obj;
            }
            Ma.r.b(obj);
            p336xc.J jB = C3134c0.b();
            a aVar = new a(C1075i0.this, str, null);
            this.f10512v = Sa.l.a(str);
            this.f10511u = 1;
            Object objF = AbstractC3145i.f(jB, aVar, this);
            return objF == objE ? objE : objF;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(String str, Qa.e eVar) {
            return ((C1088m) m(str, eVar)).t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: renamed from: M8.i0$n, reason: case insensitive filesystem */
    static final class C1089n extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f10519u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f10520v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f10521w;

        C1089n(Qa.e eVar) {
            super(2, eVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Ma.D D(Method method, AbstractC1991a abstractC1991a, final N8.f fVar) throws IllegalAccessException, InvocationTargetException {
            method.invoke(abstractC1991a, Proxy.newProxyInstance(InterfaceC3101f.class.getClassLoader(), new Class[]{InterfaceC3101f.class}, new InvocationHandler() { // from class: M8.q0
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method2, Object[] objArr) {
                    return C1075i0.C1089n.E(fVar, obj, method2, objArr);
                }
            }));
            return Ma.D.f10906a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object E(N8.f fVar, Object obj, Method method, Object[] objArr) {
            if (p026bb.n.c(method.getName(), "onAlternativeBillingOnlyTokenResponse")) {
                Object obj2 = objArr != null ? objArr[0] : null;
                C1995e c1995e = obj2 instanceof C1995e ? (C1995e) obj2 : null;
                Object objA0 = objArr != null ? AbstractC1193n.a0(objArr, 1) : null;
                if (c1995e == null || c1995e.c() != 0 || objA0 == null) {
                    M8.V.e(M8.V.f10099a, "Token creation failed: " + (c1995e != null ? c1995e.a() : null), null, "OpenIapModule", 2, null);
                    N8.f.g(fVar, null, null, 2, null);
                } else {
                    try {
                        Object objInvoke = objA0.getClass().getMethod("getExternalTransactionToken", null).invoke(objA0, null);
                        String str = objInvoke instanceof String ? (String) objInvoke : null;
                        M8.V.f10099a.a("✓ External transaction token created", "OpenIapModule");
                        N8.f.g(fVar, str, null, 2, null);
                    } catch (Exception e10) {
                        M8.V.f10099a.d("Failed to extract token: " + e10.getMessage(), e10, "OpenIapModule");
                        N8.f.g(fVar, null, null, 2, null);
                    }
                }
            }
            return null;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public final Object w(p336xc.N n10, Qa.e eVar) {
            return ((C1089n) m(n10, eVar)).t(Ma.D.f10906a);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return C1075i0.this.new C1089n(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) throws NoSuchMethodException, M8.T.o {
            Object objE = Ra.b.e();
            int i10 = this.f10521w;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                return obj;
            }
            Ma.r.b(obj);
            final AbstractC1991a abstractC1991a = C1075i0.this.f10315d;
            if (abstractC1991a == null) {
                throw M8.T.o.f10020w;
            }
            if (!abstractC1991a.e()) {
                throw M8.T.o.f10020w;
            }
            M8.V.f10099a.a("Creating alternative billing reporting token...", "OpenIapModule");
            final Method method = abstractC1991a.getClass().getMethod("createAlternativeBillingOnlyReportingDetailsAsync", InterfaceC3101f.class);
            N8.h hVar = C1075i0.this.f10318g;
            Function1 function1 = new Function1() { // from class: M8.p0
                @Override // kotlin.jvm.functions.Function1
                public final Object c(Object obj2) {
                    return C1075i0.C1089n.D(method, abstractC1991a, (N8.f) obj2);
                }
            };
            this.f10519u = Sa.l.a(abstractC1991a);
            this.f10520v = Sa.l.a(method);
            this.f10521w = 1;
            Object objF = hVar.f(abstractC1991a, function1, this);
            return objF == objE ? objE : objF;
        }
    }

    /* JADX INFO: renamed from: M8.i0$o, reason: case insensitive filesystem */
    static final class C1090o extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        final /* synthetic */ EnumC1123q f10523A;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f10524u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f10525v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f10526w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f10527x;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ EnumC1074i f10529z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1090o(EnumC1074i enumC1074i, EnumC1123q enumC1123q, Qa.e eVar) {
            super(2, eVar);
            this.f10529z = enumC1074i;
            this.f10523A = enumC1123q;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Ma.D D(int i10, Integer num, AbstractC1991a abstractC1991a, final EnumC1074i enumC1074i, final N8.f fVar) throws M8.T {
            try {
                try {
                    Object objNewProxyInstance = Proxy.newProxyInstance(InterfaceC3109n.class.getClassLoader(), new Class[]{InterfaceC3109n.class}, new InvocationHandler() { // from class: M8.s0
                        @Override // java.lang.reflect.InvocationHandler
                        public final Object invoke(Object obj, Method method, Object[] objArr) {
                            return C1075i0.C1090o.E(fVar, enumC1074i, obj, method, objArr);
                        }
                    });
                    Object objInvoke = AbstractC3110o.class.getMethod("newBuilder", null).invoke(null, null);
                    Class cls = Integer.TYPE;
                    AbstractC3110o.a.class.getMethod("setBillingProgram", cls).invoke(objInvoke, Integer.valueOf(i10));
                    if (num != null) {
                        try {
                            AbstractC3110o.a.class.getMethod("setDeveloperBillingType", cls).invoke(objInvoke, Integer.valueOf(num.intValue()));
                        } catch (NoSuchMethodException e10) {
                            M8.V.f10099a.d("setDeveloperBillingType not found. Requires Billing Library 9.1.0+", e10, "OpenIapModule");
                            throw new M8.T.f(null, 1, null);
                        }
                    }
                    abstractC1991a.getClass().getMethod("createBillingProgramReportingDetailsAsync", AbstractC3110o.class, InterfaceC3109n.class).invoke(abstractC1991a, AbstractC3110o.a.class.getMethod("build", null).invoke(objInvoke, null), objNewProxyInstance);
                    return Ma.D.f10906a;
                } catch (NoSuchMethodException e11) {
                    M8.V.f10099a.d("createBillingProgramReportingDetailsAsync not found. Requires Billing Library 8.2.0+ (8.2.1+ for External Offer)", e11, "OpenIapModule");
                    throw new M8.T.f("Billing program reporting details require Play Billing 8.2.0+ (8.2.1+ for External Offer)");
                }
            } catch (M8.T e12) {
                throw e12;
            } catch (ClassNotFoundException e13) {
                M8.V.f10099a.d("BillingProgramReportingDetailsParams not found. Requires Billing Library 8.2.0+ (8.2.1+ for External Offer)", e13, "OpenIapModule");
                throw new M8.T.f("Billing program reporting details require Play Billing 8.2.0+ (8.2.1+ for External Offer)");
            } catch (Exception e14) {
                M8.V.f10099a.d("Failed to create billing program reporting details: " + e14.getMessage(), e14, "OpenIapModule");
                String message = e14.getMessage();
                if (message == null) {
                    message = e14.getClass().getSimpleName();
                }
                throw new M8.T.t(message);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object E(N8.f fVar, EnumC1074i enumC1074i, Object obj, Method method, Object[] objArr) {
            Throwable c10;
            if (p026bb.n.c(method.getName(), "onCreateBillingProgramReportingDetailsResponse")) {
                Object obj2 = objArr != null ? objArr[0] : null;
                C1995e c1995e = obj2 instanceof C1995e ? (C1995e) obj2 : null;
                Object objA0 = objArr != null ? AbstractC1193n.a0(objArr, 1) : null;
                if (c1995e == null || c1995e.c() != 0 || objA0 == null) {
                    M8.V.e(M8.V.f10099a, "Reporting details creation failed: " + (c1995e != null ? c1995e.a() : null), null, "OpenIapModule", 2, null);
                    if (c1995e == null || (c10 = M8.U.c(c1995e)) == null) {
                        c10 = new M8.T.C("Missing Billing Program reporting result");
                    }
                    N8.f.d(fVar, c10, null, 2, null);
                } else {
                    try {
                        Object objInvoke = objA0.getClass().getMethod("getExternalTransactionToken", null).invoke(objA0, null);
                        String str = objInvoke instanceof String ? (String) objInvoke : null;
                        M8.V.f10099a.a("Billing program reporting token created", "OpenIapModule");
                        if (str != null) {
                            N8.f.g(fVar, new C1108l(enumC1074i, str), null, 2, null);
                        } else {
                            N8.f.d(fVar, new M8.T.t("Missing external transaction token"), null, 2, null);
                        }
                    } catch (Exception e10) {
                        M8.V.f10099a.d("Failed to extract token: " + e10.getMessage(), e10, "OpenIapModule");
                        String message = e10.getMessage();
                        if (message == null) {
                            message = e10.getClass().getSimpleName();
                        }
                        N8.f.d(fVar, new M8.T.t(message), null, 2, null);
                    }
                }
            }
            return null;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public final Object w(p336xc.N n10, Qa.e eVar) {
            return ((C1090o) m(n10, eVar)).t(Ma.D.f10906a);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return C1075i0.this.new C1090o(this.f10529z, this.f10523A, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) throws M8.T.C1048d, M8.T.o {
            Object objE = Ra.b.e();
            int i10 = this.f10527x;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                return obj;
            }
            Ma.r.b(obj);
            final AbstractC1991a abstractC1991a = C1075i0.this.f10315d;
            if (abstractC1991a == null) {
                throw M8.T.o.f10020w;
            }
            if (!abstractC1991a.e()) {
                throw M8.T.o.f10020w;
            }
            M8.V.f10099a.a("Creating billing program reporting details for: " + this.f10529z, "OpenIapModule");
            final int iE0 = C1075i0.this.E0(this.f10529z);
            final Integer numT0 = C1075i0.this.T0(this.f10529z, this.f10523A);
            N8.h hVar = C1075i0.this.f10318g;
            final EnumC1074i enumC1074i = this.f10529z;
            Function1 function1 = new Function1() { // from class: M8.r0
                @Override // kotlin.jvm.functions.Function1
                public final Object c(Object obj2) {
                    return C1075i0.C1090o.D(iE0, numT0, abstractC1991a, enumC1074i, (N8.f) obj2);
                }
            };
            this.f10524u = Sa.l.a(abstractC1991a);
            this.f10525v = Sa.l.a(numT0);
            this.f10526w = iE0;
            this.f10527x = 1;
            Object objF = hVar.f(abstractC1991a, function1, this);
            return objF == objE ? objE : objF;
        }
    }

    /* JADX INFO: renamed from: M8.i0$p, reason: case insensitive filesystem */
    static final class C1091p extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f10530u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f10531v;

        C1091p(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            C1091p c1091p = C1075i0.this.new C1091p(eVar);
            c1091p.f10531v = obj;
            return c1091p;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            String packageName;
            Uri uri;
            C1114n c1114n = (C1114n) this.f10531v;
            Ra.b.e();
            if (this.f10530u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ma.r.b(obj);
            if (c1114n == null || (packageName = c1114n.a()) == null) {
                packageName = C1075i0.this.f10312a.getPackageName();
            }
            String strB = c1114n != null ? c1114n.b() : null;
            if (strB == null || p308vc.q.i0(strB)) {
                uri = Uri.parse("https://play.google.com/store/account/subscriptions?package=" + packageName);
            } else {
                p026bb.n.d(c1114n);
                uri = Uri.parse("https://play.google.com/store/account/subscriptions?sku=" + c1114n.b() + "&package=" + packageName);
            }
            Intent intent = new Intent("android.intent.action.VIEW", uri);
            intent.addFlags(268435456);
            C1075i0.this.f10312a.startActivity(intent);
            return Ma.D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(C1114n c1114n, Qa.e eVar) {
            return ((C1091p) m(c1114n, eVar)).t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: renamed from: M8.i0$q, reason: case insensitive filesystem */
    static final class C1092q extends Sa.m implements Function1 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f10533u;

        /* JADX INFO: renamed from: M8.i0$q$a */
        static final /* synthetic */ class a extends AbstractC1954l implements Function1 {
            a(Object obj) {
                super(1, obj, C1075i0.class, "addDeveloperProvidedBillingListener", "addDeveloperProvidedBillingListener(Ldev/hyo/openiap/listener/OpenIapDeveloperProvidedBillingListener;)V", 0);
            }

            public final void J(OpenIapDeveloperProvidedBillingListener openIapDeveloperProvidedBillingListener) {
                p026bb.n.g(openIapDeveloperProvidedBillingListener, "p0");
                ((C1075i0) this.f27342r).w0(openIapDeveloperProvidedBillingListener);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object c(Object obj) {
                J((OpenIapDeveloperProvidedBillingListener) obj);
                return Ma.D.f10906a;
            }
        }

        /* JADX INFO: renamed from: M8.i0$q$b */
        static final /* synthetic */ class b extends AbstractC1954l implements Function1 {
            b(Object obj) {
                super(1, obj, C1075i0.class, "removeDeveloperProvidedBillingListener", "removeDeveloperProvidedBillingListener(Ldev/hyo/openiap/listener/OpenIapDeveloperProvidedBillingListener;)V", 0);
            }

            public final void J(OpenIapDeveloperProvidedBillingListener openIapDeveloperProvidedBillingListener) {
                p026bb.n.g(openIapDeveloperProvidedBillingListener, "p0");
                ((C1075i0) this.f27342r).E1(openIapDeveloperProvidedBillingListener);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object c(Object obj) {
                J((OpenIapDeveloperProvidedBillingListener) obj);
                return Ma.D.f10906a;
            }
        }

        C1092q(Qa.e eVar) {
            super(1, eVar);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public final Object c(Qa.e eVar) {
            return ((C1092q) z(eVar)).t(Ma.D.f10906a);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f10533u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                return obj;
            }
            Ma.r.b(obj);
            a aVar = new a(C1075i0.this);
            b bVar = new b(C1075i0.this);
            this.f10533u = 1;
            Object objG = N8.j.g(aVar, bVar, this);
            return objG == objE ? objE : objG;
        }

        public final Qa.e z(Qa.e eVar) {
            return C1075i0.this.new C1092q(eVar);
        }
    }

    /* JADX INFO: renamed from: M8.i0$r, reason: case insensitive filesystem */
    static final class C1093r extends Sa.m implements Function1 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f10535u;

        /* JADX INFO: renamed from: M8.i0$r$a */
        static final class a extends Sa.m implements Function2 {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f10537u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            private /* synthetic */ Object f10538v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ C1075i0 f10539w;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C1075i0 c1075i0, Qa.e eVar) {
                super(2, eVar);
                this.f10539w = c1075i0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final M8.T C() {
                return new M8.T.x("Billing connection ended");
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
            public final Object w(p336xc.N n10, Qa.e eVar) {
                return ((a) m(n10, eVar)).t(Ma.D.f10906a);
            }

            @Override // Sa.a
            public final Qa.e m(Object obj, Qa.e eVar) {
                a aVar = new a(this.f10539w, eVar);
                aVar.f10538v = obj;
                return aVar;
            }

            @Override // Sa.a
            public final Object t(Object obj) {
                Object objB;
                Ma.D d10;
                C1079d c1079d;
                InterfaceC3172w interfaceC3172wA;
                Ra.b.e();
                if (this.f10537u != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                C1075i0 c1075i0 = this.f10539w;
                try {
                    Ma.q.a aVar = Ma.q.f10928r;
                    synchronized (c1075i0.f10316e) {
                        c1075i0.f10317f++;
                        d10 = null;
                        AbstractC1991a abstractC1991aH1 = c1075i0.H1(null);
                        C1078c c1078c = c1075i0.f10319h;
                        c1075i0.f10319h = null;
                        c1075i0.f10333v.clear();
                        C1081f c1081f = c1075i0.f10332u;
                        c1075i0.Q0();
                        c1079d = new C1079d(abstractC1991aH1, c1078c, c1081f, N8.h.j(c1075i0.f10318g, null, new p012ab.a() { // from class: M8.t0
                            @Override // p012ab.a
                            public final Object invoke() {
                                return C1075i0.C1093r.a.C();
                            }
                        }, 1, null));
                    }
                    Iterator it = c1079d.c().iterator();
                    while (it.hasNext()) {
                        ((p012ab.a) it.next()).invoke();
                    }
                    C1078c c1078cB = c1079d.b();
                    if (c1078cB != null && (interfaceC3172wA = c1078cB.a()) != null) {
                        Sa.b.a(interfaceC3172wA.Y(Sa.b.a(false)));
                    }
                    M8.T.x xVar = new M8.T.x("Billing connection ended while a purchase request was in progress");
                    if (c1079d.d() != null) {
                        xVar.i((String) AbstractC1199u.J0(c1079d.d().h()));
                        c1075i0.U0(xVar);
                        Function1 function1C = c1079d.d().c();
                        Ma.q.a aVar2 = Ma.q.f10928r;
                        function1C.c(Ma.q.a(Ma.q.b(Ma.r.a(xVar))));
                    }
                    AbstractC1991a abstractC1991aA = c1079d.a();
                    if (abstractC1991aA != null) {
                        abstractC1991aA.c();
                        d10 = Ma.D.f10906a;
                    }
                    objB = Ma.q.b(d10);
                } catch (Throwable th) {
                    Ma.q.a aVar3 = Ma.q.f10928r;
                    objB = Ma.q.b(Ma.r.a(th));
                }
                if (Ma.q.d(objB) != null) {
                    return Sa.b.a(false);
                }
                return Sa.b.a(true);
            }
        }

        C1093r(Qa.e eVar) {
            super(1, eVar);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public final Object c(Qa.e eVar) {
            return ((C1093r) z(eVar)).t(Ma.D.f10906a);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f10535u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                return obj;
            }
            Ma.r.b(obj);
            p336xc.J jB = C3134c0.b();
            a aVar = new a(C1075i0.this, null);
            this.f10535u = 1;
            Object objF = AbstractC3145i.f(jB, aVar, this);
            return objF == objE ? objE : objF;
        }

        public final Qa.e z(Qa.e eVar) {
            return C1075i0.this.new C1093r(eVar);
        }
    }

    /* JADX INFO: renamed from: M8.i0$s, reason: case insensitive filesystem */
    static final class C1094s extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f10540u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f10541v;

        /* JADX INFO: renamed from: M8.i0$s$a */
        static final class a extends Sa.m implements Function2 {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            Object f10543u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            Object f10544v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            int f10545w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            final /* synthetic */ C1075i0 f10546x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            final /* synthetic */ C1055b1 f10547y;

            /* JADX INFO: renamed from: M8.i0$s$a$a, reason: collision with other inner class name */
            public static final /* synthetic */ class C0156a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f10548a;

                static {
                    int[] iArr = new int[EnumC1052a1.values().length];
                    try {
                        iArr[EnumC1052a1.InApp.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[EnumC1052a1.Subs.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[EnumC1052a1.All.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f10548a = iArr;
                }
            }

            /* JADX INFO: renamed from: M8.i0$s$a$b */
            static final class b extends Sa.m implements Function1 {

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                int f10549u;

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                final /* synthetic */ AbstractC1991a f10550v;

                /* JADX INFO: renamed from: w, reason: collision with root package name */
                final /* synthetic */ C1075i0 f10551w;

                /* JADX INFO: renamed from: x, reason: collision with root package name */
                final /* synthetic */ C1055b1 f10552x;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(AbstractC1991a abstractC1991a, C1075i0 c1075i0, C1055b1 c1055b1, Qa.e eVar) {
                    super(1, eVar);
                    this.f10550v = abstractC1991a;
                    this.f10551w = c1075i0;
                    this.f10552x = c1055b1;
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
                public final Object c(Qa.e eVar) {
                    return ((b) z(eVar)).t(Ma.D.f10906a);
                }

                @Override // Sa.a
                public final Object t(Object obj) throws M8.T.o {
                    Object objE = Ra.b.e();
                    int i10 = this.f10549u;
                    if (i10 != 0) {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Ma.r.b(obj);
                        return obj;
                    }
                    Ma.r.b(obj);
                    AbstractC1991a abstractC1991a = this.f10550v;
                    N8.v vVar = this.f10551w.f10323l;
                    N8.h hVar = this.f10551w.f10318g;
                    List listA = this.f10552x.a();
                    this.f10549u = 1;
                    Object objG = N8.r.g(abstractC1991a, vVar, hVar, listA, "inapp", this);
                    return objG == objE ? objE : objG;
                }

                public final Qa.e z(Qa.e eVar) {
                    return new b(this.f10550v, this.f10551w, this.f10552x, eVar);
                }
            }

            /* JADX INFO: renamed from: M8.i0$s$a$c */
            static final class c extends Sa.m implements Function1 {

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                int f10553u;

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                final /* synthetic */ AbstractC1991a f10554v;

                /* JADX INFO: renamed from: w, reason: collision with root package name */
                final /* synthetic */ C1075i0 f10555w;

                /* JADX INFO: renamed from: x, reason: collision with root package name */
                final /* synthetic */ C1055b1 f10556x;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                c(AbstractC1991a abstractC1991a, C1075i0 c1075i0, C1055b1 c1055b1, Qa.e eVar) {
                    super(1, eVar);
                    this.f10554v = abstractC1991a;
                    this.f10555w = c1075i0;
                    this.f10556x = c1055b1;
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
                public final Object c(Qa.e eVar) {
                    return ((c) z(eVar)).t(Ma.D.f10906a);
                }

                @Override // Sa.a
                public final Object t(Object obj) throws M8.T.o {
                    Object objE = Ra.b.e();
                    int i10 = this.f10553u;
                    if (i10 != 0) {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Ma.r.b(obj);
                        return obj;
                    }
                    Ma.r.b(obj);
                    AbstractC1991a abstractC1991a = this.f10554v;
                    N8.v vVar = this.f10555w.f10323l;
                    N8.h hVar = this.f10555w.f10318g;
                    List listA = this.f10556x.a();
                    this.f10553u = 1;
                    Object objG = N8.r.g(abstractC1991a, vVar, hVar, listA, "subs", this);
                    return objG == objE ? objE : objG;
                }

                public final Qa.e z(Qa.e eVar) {
                    return new c(this.f10554v, this.f10555w, this.f10556x, eVar);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C1075i0 c1075i0, C1055b1 c1055b1, Qa.e eVar) {
                super(2, eVar);
                this.f10546x = c1075i0;
                this.f10547y = c1055b1;
            }

            @Override // Sa.a
            public final Qa.e m(Object obj, Qa.e eVar) {
                return new a(this.f10546x, this.f10547y, eVar);
            }

            /* JADX WARN: Code duplicated, block: B:30:0x00b1  */
            /* JADX WARN: Code duplicated, block: B:31:0x00b6  */
            /* JADX WARN: Code duplicated, block: B:33:0x00b9  */
            /* JADX WARN: Code duplicated, block: B:37:0x00dc A[LOOP:0: B:35:0x00d6->B:37:0x00dc, LOOP_END] */
            /* JADX WARN: Code duplicated, block: B:39:0x00ed  */
            /* JADX WARN: Code duplicated, block: B:41:0x00f3  */
            /* JADX WARN: Code duplicated, block: B:45:0x0112 A[LOOP:1: B:43:0x010c->B:45:0x0112, LOOP_END] */
            /* JADX WARN: Code duplicated, block: B:49:0x013c  */
            /* JADX WARN: Code duplicated, block: B:51:0x014a  */
            /* JADX WARN: Code duplicated, block: B:52:0x0156  */
            /* JADX WARN: Code duplicated, block: B:54:0x015e  */
            /* JADX WARN: Code duplicated, block: B:55:0x016a  */
            /* JADX WARN: Code restructure failed: missing block: B:62:0x01a5, code lost:
            
                if (r13 == r0) goto L68;
             */
            /* JADX WARN: Code restructure failed: missing block: B:67:0x01e3, code lost:
            
                if (r13 == r0) goto L68;
             */
            @Override // Sa.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object t(java.lang.Object r13) throws java.lang.Throwable {
                /*
                    Method dump skipped, instruction units count: 518
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: M8.C1075i0.C1094s.a.t(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
            public final Object w(p336xc.N n10, Qa.e eVar) {
                return ((a) m(n10, eVar)).t(Ma.D.f10906a);
            }
        }

        C1094s(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            C1094s c1094s = C1075i0.this.new C1094s(eVar);
            c1094s.f10541v = obj;
            return c1094s;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            C1055b1 c1055b1 = (C1055b1) this.f10541v;
            Object objE = Ra.b.e();
            int i10 = this.f10540u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                return obj;
            }
            Ma.r.b(obj);
            p336xc.J jB = C3134c0.b();
            a aVar = new a(C1075i0.this, c1055b1, null);
            this.f10541v = Sa.l.a(c1055b1);
            this.f10540u = 1;
            Object objF = AbstractC3145i.f(jB, aVar, this);
            return objF == objE ? objE : objF;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(C1055b1 c1055b1, Qa.e eVar) {
            return ((C1094s) m(c1055b1, eVar)).t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: renamed from: M8.i0$t, reason: case insensitive filesystem */
    static final class C1095t extends Sa.m implements p012ab.o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f10557u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f10558v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        /* synthetic */ Object f10559w;

        /* JADX INFO: renamed from: M8.i0$t$a */
        static final class a extends Sa.m implements Function2 {

            /* JADX INFO: renamed from: A, reason: collision with root package name */
            final /* synthetic */ Boolean f10561A;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            Object f10562u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            Object f10563v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            Object f10564w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            int f10565x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            final /* synthetic */ C1075i0 f10566y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            final /* synthetic */ InterfaceC1073h1 f10567z;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C1075i0 c1075i0, InterfaceC1073h1 interfaceC1073h1, Boolean bool, Qa.e eVar) {
                super(2, eVar);
                this.f10566y = c1075i0;
                this.f10567z = interfaceC1073h1;
                this.f10561A = bool;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Ma.D F(AbstractC1991a abstractC1991a, C3111p c3111p, final N8.f fVar) {
                abstractC1991a.b(c3111p, new InterfaceC3112q() { // from class: M8.x0
                    @Override // p327x3.InterfaceC3112q
                    public final void a(C1995e c1995e, String str) {
                        C1075i0.C1095t.a.G(fVar, c1995e, str);
                    }
                });
                return Ma.D.f10906a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void G(N8.f fVar, C1995e c1995e, String str) {
                p026bb.n.d(c1995e);
                N8.f.g(fVar, c1995e, null, 2, null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Ma.D J(AbstractC1991a abstractC1991a, C3097b c3097b, final N8.f fVar) {
                abstractC1991a.a(c3097b, new InterfaceC3098c() { // from class: M8.w0
                    @Override // p327x3.InterfaceC3098c
                    public final void a(C1995e c1995e) {
                        C1075i0.C1095t.a.M(fVar, c1995e);
                    }
                });
                return Ma.D.f10906a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void M(N8.f fVar, C1995e c1995e) {
                p026bb.n.d(c1995e);
                N8.f.g(fVar, c1995e, null, 2, null);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
            public final Object w(p336xc.N n10, Qa.e eVar) {
                return ((a) m(n10, eVar)).t(Ma.D.f10906a);
            }

            @Override // Sa.a
            public final Qa.e m(Object obj, Qa.e eVar) {
                return new a(this.f10566y, this.f10567z, this.f10561A, eVar);
            }

            /* JADX WARN: Code restructure failed: missing block: B:22:0x0098, code lost:
            
                if (r8 == r0) goto L27;
             */
            /* JADX WARN: Code restructure failed: missing block: B:26:0x00d0, code lost:
            
                if (r8 == r0) goto L27;
             */
            @Override // Sa.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object t(java.lang.Object r8) throws M8.T {
                /*
                    Method dump skipped, instruction units count: 254
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: M8.C1075i0.C1095t.a.t(java.lang.Object):java.lang.Object");
            }
        }

        C1095t(Qa.e eVar) {
            super(3, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            InterfaceC1073h1 interfaceC1073h1 = (InterfaceC1073h1) this.f10558v;
            Boolean bool = (Boolean) this.f10559w;
            Object objE = Ra.b.e();
            int i10 = this.f10557u;
            if (i10 == 0) {
                Ma.r.b(obj);
                p336xc.J jB = C3134c0.b();
                a aVar = new a(C1075i0.this, interfaceC1073h1, bool, null);
                this.f10558v = Sa.l.a(interfaceC1073h1);
                this.f10559w = Sa.l.a(bool);
                this.f10557u = 1;
                if (AbstractC3145i.f(jB, aVar, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
            }
            return Ma.D.f10906a;
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(InterfaceC1073h1 interfaceC1073h1, Boolean bool, Qa.e eVar) {
            C1095t c1095t = C1075i0.this.new C1095t(eVar);
            c1095t.f10558v = interfaceC1073h1;
            c1095t.f10559w = bool;
            return c1095t.t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: renamed from: M8.i0$u, reason: case insensitive filesystem */
    static final class C1096u extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f10568u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f10569v;

        /* JADX INFO: renamed from: M8.i0$u$a */
        static final class a extends Sa.m implements Function2 {

            /* JADX INFO: renamed from: A, reason: collision with root package name */
            final /* synthetic */ C1075i0 f10571A;

            /* JADX INFO: renamed from: B, reason: collision with root package name */
            final /* synthetic */ List f10572B;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            Object f10573u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            Object f10574v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            Object f10575w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            Object f10576x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            Object f10577y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            int f10578z;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C1075i0 c1075i0, List list, Qa.e eVar) {
                super(2, eVar);
                this.f10571A = c1075i0;
                this.f10572B = list;
            }

            @Override // Sa.a
            public final Qa.e m(Object obj, Qa.e eVar) {
                return new a(this.f10571A, this.f10572B, eVar);
            }

            /* JADX WARN: Code duplicated, block: B:104:0x025d  */
            /* JADX WARN: Code duplicated, block: B:89:0x01d0  */
            /* JADX WARN: Code duplicated, block: B:91:0x01e6  */
            /* JADX WARN: Code duplicated, block: B:92:0x01eb  */
            /* JADX WARN: Code duplicated, block: B:94:0x01ee  */
            /* JADX WARN: Code duplicated, block: B:98:0x0205 A[LOOP:1: B:96:0x01ff->B:98:0x0205, LOOP_END] */
            @Override // Sa.a
            public final Object t(Object obj) throws M8.T.x, M8.T.o {
                AbstractC1991a abstractC1991a;
                Object objI;
                List<C1101i1> list;
                List list2;
                C1075i0 c1075i0;
                ArrayList arrayList;
                C1999i c1999iF;
                List<C1999i.e> listL;
                ArrayList arrayList2;
                String strL;
                C1050a c1050aB;
                a aVar = this;
                Object objE = Ra.b.e();
                int i10 = aVar.f10578z;
                try {
                    if (i10 == 0) {
                        Ma.r.b(obj);
                        abstractC1991a = aVar.f10571A.f10315d;
                        if (abstractC1991a == null) {
                            throw M8.T.o.f10020w;
                        }
                        N8.h hVar = aVar.f10571A.f10318g;
                        aVar.f10573u = abstractC1991a;
                        aVar.f10578z = 1;
                        objI = N8.r.i(abstractC1991a, hVar, "subs", false, aVar, 8, null);
                        if (objI != objE) {
                        }
                        return objE;
                    }
                    if (i10 != 1) {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        list2 = (List) aVar.f10576x;
                        try {
                            Ma.r.b(obj);
                        } catch (Exception e10) {
                            e = e10;
                            M8.V.f10099a.k("Failed to query ProductDetails for missing products: " + e.getMessage(), "OpenIapModule");
                        }
                        list = list2;
                        c1075i0 = aVar.f10571A;
                        arrayList = new ArrayList(AbstractC1199u.w(list, 10));
                        for (C1101i1 c1101i1 : list) {
                            c1999iF = c1075i0.f10323l.f(c1101i1.b(), "subs");
                            if (c1999iF != null) {
                                listL = c1999iF.g();
                            } else {
                                listL = null;
                            }
                            if (listL == null) {
                                listL = AbstractC1199u.l();
                            }
                            arrayList2 = new ArrayList(AbstractC1199u.w(listL, 10));
                            for (C1999i.e eVar : listL) {
                                arrayList2.add(new N8.x(eVar.e(), eVar.a()));
                            }
                            strL = N8.r.l(arrayList2, null);
                            if (strL == null && c1101i1.g() == null) {
                                c1050aB = P8.b.b(C1101i1.e(c1101i1, null, strL, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, 0, null, null, 0.0d, null, 4194301, null));
                            } else {
                                c1050aB = P8.b.b(c1101i1);
                            }
                            arrayList.add(c1050aB);
                        }
                        return arrayList;
                    }
                    abstractC1991a = (AbstractC1991a) aVar.f10573u;
                    Ma.r.b(obj);
                    objI = obj;
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : (Iterable) objI) {
                        if (obj2 instanceof C1101i1) {
                            arrayList3.add(obj2);
                        }
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj3 : arrayList3) {
                        if (((C1101i1) obj3).j() == EnumC1113m1.Purchased) {
                            arrayList4.add(obj3);
                        }
                    }
                    List listL2 = aVar.f10572B;
                    if (listL2 == null) {
                        listL2 = AbstractC1199u.l();
                    }
                    if (listL2.isEmpty()) {
                        list = arrayList4;
                    } else {
                        ArrayList arrayList5 = new ArrayList();
                        for (Object obj4 : arrayList4) {
                            C1101i1 c1101i2 = (C1101i1) obj4;
                            List listE = AbstractC1199u.e(c1101i2.b());
                            List listH = c1101i2.h();
                            if (listH == null) {
                                listH = AbstractC1199u.l();
                            }
                            List listF0 = AbstractC1199u.F0(listE, listH);
                            if (listF0 == null || !listF0.isEmpty()) {
                                Iterator it = listF0.iterator();
                                while (it.hasNext()) {
                                    if (listL2.contains((String) it.next())) {
                                        arrayList5.add(obj4);
                                        break;
                                    }
                                }
                            }
                        }
                        list = arrayList5;
                    }
                    ArrayList arrayList6 = new ArrayList(AbstractC1199u.w(list, 10));
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        arrayList6.add(((C1101i1) it2.next()).b());
                    }
                    List listC0 = AbstractC1199u.c0(arrayList6);
                    C1075i0 c1075i1 = aVar.f10571A;
                    ArrayList arrayList7 = new ArrayList();
                    for (Object obj5 : listC0) {
                        if (c1075i1.f10323l.f((String) obj5, "subs") == null) {
                            arrayList7.add(obj5);
                        }
                    }
                    if (!arrayList7.isEmpty()) {
                        try {
                            N8.v vVar = aVar.f10571A.f10323l;
                            N8.h hVar2 = aVar.f10571A.f10318g;
                            aVar.f10573u = Sa.l.a(abstractC1991a);
                            aVar.f10574v = Sa.l.a(arrayList4);
                            aVar.f10575w = Sa.l.a(listL2);
                            aVar.f10576x = list;
                            aVar.f10577y = Sa.l.a(arrayList7);
                            aVar.f10578z = 2;
                            try {
                                Object objF = N8.r.f(abstractC1991a, vVar, hVar2, arrayList7, "subs", aVar);
                                aVar = aVar;
                                if (objF != objE) {
                                    list2 = list;
                                    list = list2;
                                }
                                return objE;
                            } catch (M8.T.x e11) {
                                throw e11;
                            } catch (Exception e12) {
                                e = e12;
                                aVar = aVar;
                                list2 = list;
                                M8.V.f10099a.k("Failed to query ProductDetails for missing products: " + e.getMessage(), "OpenIapModule");
                            }
                        } catch (Exception e13) {
                            e = e13;
                        }
                    }
                    c1075i0 = aVar.f10571A;
                    arrayList = new ArrayList(AbstractC1199u.w(list, 10));
                    while (r2.hasNext()) {
                        c1999iF = c1075i0.f10323l.f(c1101i1.b(), "subs");
                        if (c1999iF != null) {
                            listL = c1999iF.g();
                        } else {
                            listL = null;
                        }
                        if (listL == null) {
                            listL = AbstractC1199u.l();
                        }
                        arrayList2 = new ArrayList(AbstractC1199u.w(listL, 10));
                        while (r3.hasNext()) {
                            arrayList2.add(new N8.x(eVar.e(), eVar.a()));
                        }
                        strL = N8.r.l(arrayList2, null);
                        if (strL == null) {
                            c1050aB = P8.b.b(c1101i1);
                        } else {
                            c1050aB = P8.b.b(c1101i1);
                        }
                        arrayList.add(c1050aB);
                    }
                    return arrayList;
                } catch (M8.T.x e14) {
                    throw e14;
                }
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
            public final Object w(p336xc.N n10, Qa.e eVar) {
                return ((a) m(n10, eVar)).t(Ma.D.f10906a);
            }
        }

        C1096u(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            C1096u c1096u = C1075i0.this.new C1096u(eVar);
            c1096u.f10569v = obj;
            return c1096u;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            List list = (List) this.f10569v;
            Object objE = Ra.b.e();
            int i10 = this.f10568u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                return obj;
            }
            Ma.r.b(obj);
            p336xc.J jB = C3134c0.b();
            a aVar = new a(C1075i0.this, list, null);
            this.f10569v = Sa.l.a(list);
            this.f10568u = 1;
            Object objF = AbstractC3145i.f(jB, aVar, this);
            return objF == objE ? objE : objF;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(List list, Qa.e eVar) {
            return ((C1096u) m(list, eVar)).t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: renamed from: M8.i0$v, reason: case insensitive filesystem */
    static final class C1097v extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f10579u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f10580v;

        /* JADX INFO: renamed from: M8.i0$v$a */
        static final class a extends Sa.m implements Function2 {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f10582u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            Object f10583v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            Object f10584w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            int f10585x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            final /* synthetic */ C1110l1 f10586y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            final /* synthetic */ C1075i0 f10587z;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C1110l1 c1110l1, C1075i0 c1075i0, Qa.e eVar) {
                super(2, eVar);
                this.f10586y = c1110l1;
                this.f10587z = c1075i0;
            }

            @Override // Sa.a
            public final Qa.e m(Object obj, Qa.e eVar) {
                return new a(this.f10586y, this.f10587z, eVar);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v1 */
            /* JADX WARN: Type inference failed for: r0v2 */
            /* JADX WARN: Type inference failed for: r0v6 */
            /* JADX WARN: Type inference failed for: r8v12 */
            /* JADX WARN: Type inference failed for: r8v2 */
            /* JADX WARN: Type inference failed for: r8v3, types: [int] */
            @Override // Sa.a
            public final Object t(Object obj) throws M8.T.o {
                ?? r10;
                N8.c cVar;
                Object objE = Ra.b.e();
                int i10 = this.f10585x;
                if (i10 == 0) {
                    Ma.r.b(obj);
                    C1110l1 c1110l1 = this.f10586y;
                    ?? C10 = c1110l1 != null ? p026bb.n.c(c1110l1.a(), Sa.b.a(true)) : 0;
                    AbstractC1991a abstractC1991a = this.f10587z.f10315d;
                    if (abstractC1991a == null) {
                        throw M8.T.o.f10020w;
                    }
                    N8.c cVarW1 = this.f10587z.w1(abstractC1991a);
                    N8.h hVar = this.f10587z.f10318g;
                    this.f10583v = Sa.l.a(abstractC1991a);
                    this.f10584w = cVarW1;
                    this.f10582u = C10;
                    this.f10585x = 1;
                    Object objM = N8.r.m(abstractC1991a, hVar, true, this);
                    if (objM == objE) {
                        return objE;
                    }
                    r10 = C10;
                    obj = objM;
                    cVar = cVarW1;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i11 = this.f10582u;
                    cVar = (N8.c) this.f10584w;
                    Ma.r.b(obj);
                    r10 = i11;
                }
                List list = (List) obj;
                this.f10587z.z1(list, cVar);
                if (r10 != 0) {
                    return list;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    InterfaceC1073h1 interfaceC1073h1 = (InterfaceC1073h1) obj2;
                    C1101i1 c1101i1 = interfaceC1073h1 instanceof C1101i1 ? (C1101i1) interfaceC1073h1 : null;
                    if (!(c1101i1 != null ? p026bb.n.c(c1101i1.o(), Sa.b.a(true)) : false)) {
                        arrayList.add(obj2);
                    }
                }
                return arrayList;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
            public final Object w(p336xc.N n10, Qa.e eVar) {
                return ((a) m(n10, eVar)).t(Ma.D.f10906a);
            }
        }

        C1097v(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            C1097v c1097v = C1075i0.this.new C1097v(eVar);
            c1097v.f10580v = obj;
            return c1097v;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            C1110l1 c1110l1 = (C1110l1) this.f10580v;
            Object objE = Ra.b.e();
            int i10 = this.f10579u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                return obj;
            }
            Ma.r.b(obj);
            p336xc.J jB = C3134c0.b();
            a aVar = new a(c1110l1, C1075i0.this, null);
            this.f10580v = Sa.l.a(c1110l1);
            this.f10579u = 1;
            Object objF = AbstractC3145i.f(jB, aVar, this);
            return objF == objE ? objE : objF;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(C1110l1 c1110l1, Qa.e eVar) {
            return ((C1097v) m(c1110l1, eVar)).t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: renamed from: M8.i0$w, reason: case insensitive filesystem */
    static final class C1098w extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f10588u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f10589v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f10590w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f10591x;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ M8.E f10593z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1098w(M8.E e10, Qa.e eVar) {
            super(2, eVar);
            this.f10593z = e10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Ma.D D(int i10, C1075i0 c1075i0, M8.E e10, AbstractC1991a abstractC1991a, final N8.f fVar) {
            try {
                Object objInvoke = AbstractC3114t.class.getMethod("newBuilder", null).invoke(null, null);
                AbstractC3114t.a.class.getMethod("setBillingProgram", Integer.TYPE).invoke(objInvoke, Integer.valueOf(i10));
                AbstractC3114t.a.class.getMethod("setPlayBillingChoiceImageLayout", String.class).invoke(objInvoke, c1075i0.B0(e10.b()));
                String strC = e10.c();
                if (strC != null) {
                    if (p308vc.q.i0(strC)) {
                        strC = null;
                    }
                    if (strC != null) {
                        AbstractC3114t.a.class.getMethod("setUserLocale", Locale.class).invoke(objInvoke, Locale.forLanguageTag(strC));
                    }
                }
                abstractC1991a.getClass().getMethod("getBillingChoiceInfoAsync", AbstractC3114t.class, InterfaceC3102g.class).invoke(abstractC1991a, AbstractC3114t.a.class.getMethod("build", null).invoke(objInvoke, null), Proxy.newProxyInstance(InterfaceC3102g.class.getClassLoader(), new Class[]{InterfaceC3102g.class}, new InvocationHandler() { // from class: M8.z0
                    @Override // java.lang.reflect.InvocationHandler
                    public final Object invoke(Object obj, Method method, Object[] objArr) {
                        return C1075i0.C1098w.E(fVar, obj, method, objArr);
                    }
                }));
            } catch (ClassNotFoundException e11) {
                M8.V.f10099a.d("GetBillingChoiceInfoParams not found. Requires Billing Library 9.1.0+", e11, "OpenIapModule");
                N8.f.d(fVar, new M8.T.f(null, 1, null), null, 2, null);
            } catch (NoSuchMethodException e12) {
                M8.V.f10099a.d("getBillingChoiceInfoAsync not found. Requires Billing Library 9.1.0+", e12, "OpenIapModule");
                N8.f.d(fVar, new M8.T.f(null, 1, null), null, 2, null);
            } catch (Exception e13) {
                M8.V.f10099a.d("Failed to get Billing Choice info: " + e13.getMessage(), e13, "OpenIapModule");
                String message = e13.getMessage();
                if (message == null) {
                    message = e13.getClass().getSimpleName();
                }
                N8.f.d(fVar, new M8.T.t(message), null, 2, null);
            }
            return Ma.D.f10906a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object E(N8.f fVar, Object obj, Method method, Object[] objArr) throws IllegalAccessException, InvocationTargetException {
            Throwable c10;
            if (p026bb.n.c(method.getName(), "onBillingChoiceInfoResponse")) {
                Object obj2 = objArr != null ? objArr[0] : null;
                C1995e c1995e = obj2 instanceof C1995e ? (C1995e) obj2 : null;
                Object objA0 = objArr != null ? AbstractC1193n.a0(objArr, 1) : null;
                if (c1995e == null || c1995e.c() != 0 || objA0 == null) {
                    if (c1995e == null || (c10 = M8.U.c(c1995e)) == null) {
                        c10 = new M8.T.C("Missing Billing Choice info result");
                    }
                    N8.f.d(fVar, c10, null, 2, null);
                } else {
                    Object objInvoke = objA0.getClass().getMethod("getPlayBillingChoiceImageUrl", null).invoke(objA0, null);
                    String str = objInvoke instanceof String ? (String) objInvoke : null;
                    Object objInvoke2 = objA0.getClass().getMethod("getPlayBillingLoyaltyInfo", null).invoke(objA0, null);
                    String str2 = objInvoke2 instanceof String ? (String) objInvoke2 : null;
                    if (str == null || p308vc.q.i0(str)) {
                        N8.f.d(fVar, new M8.T.t("Missing Play Billing choice image URL"), null, 2, null);
                    } else {
                        N8.f.g(fVar, new C1068g(str, str2), null, 2, null);
                    }
                }
            }
            return null;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public final Object w(p336xc.N n10, Qa.e eVar) {
            return ((C1098w) m(n10, eVar)).t(Ma.D.f10906a);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return C1075i0.this.new C1098w(this.f10593z, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) throws M8.T.C1048d, M8.T.o {
            Object objE = Ra.b.e();
            int i10 = this.f10591x;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                return obj;
            }
            Ma.r.b(obj);
            final AbstractC1991a abstractC1991a = C1075i0.this.f10315d;
            if (abstractC1991a == null) {
                throw M8.T.o.f10020w;
            }
            if (!abstractC1991a.e()) {
                throw M8.T.o.f10020w;
            }
            EnumC1074i enumC1074iC0 = C1075i0.this.C0(this.f10593z.a());
            final int iE0 = C1075i0.this.E0(enumC1074iC0);
            if (enumC1074iC0 != EnumC1074i.BillingChoice) {
                throw new M8.T.C1048d("getBillingChoiceInfo only supports BILLING_CHOICE");
            }
            N8.h hVar = C1075i0.this.f10318g;
            final C1075i0 c1075i0 = C1075i0.this;
            final M8.E e10 = this.f10593z;
            Function1 function1 = new Function1() { // from class: M8.y0
                @Override // kotlin.jvm.functions.Function1
                public final Object c(Object obj2) {
                    return C1075i0.C1098w.D(iE0, c1075i0, e10, abstractC1991a, (N8.f) obj2);
                }
            };
            this.f10588u = Sa.l.a(abstractC1991a);
            this.f10589v = Sa.l.a(enumC1074iC0);
            this.f10590w = iE0;
            this.f10591x = 1;
            Object objF = hVar.f(abstractC1991a, function1, this);
            return objF == objE ? objE : objF;
        }
    }

    /* JADX INFO: renamed from: M8.i0$x, reason: case insensitive filesystem */
    static final class C1099x extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f10594u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f10595v;

        /* JADX INFO: renamed from: M8.i0$x$a */
        static final /* synthetic */ class a extends AbstractC1954l implements Function1 {
            a(Object obj) {
                super(1, obj, C1075i0.class, "emitPurchaseError", "emitPurchaseError(Ldev/hyo/openiap/OpenIapError;)V", 0);
            }

            public final void J(M8.T t10) {
                p026bb.n.g(t10, "p0");
                ((C1075i0) this.f27342r).U0(t10);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object c(Object obj) {
                J((M8.T) obj);
                return Ma.D.f10906a;
            }
        }

        /* JADX INFO: renamed from: M8.i0$x$b */
        static final /* synthetic */ class b extends AbstractC1954l implements Function1 {
            b(Object obj) {
                super(1, obj, C1075i0.class, "emitPurchaseError", "emitPurchaseError(Ldev/hyo/openiap/OpenIapError;)V", 0);
            }

            public final void J(M8.T t10) {
                p026bb.n.g(t10, "p0");
                ((C1075i0) this.f27342r).U0(t10);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object c(Object obj) {
                J((M8.T) obj);
                return Ma.D.f10906a;
            }
        }

        C1099x(Qa.e eVar) {
            super(2, eVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Ma.D D(AbstractC1991a abstractC1991a, final N8.f fVar) {
            abstractC1991a.d(C3115u.a().a(), new InterfaceC3105j() { // from class: M8.B0
                @Override // p327x3.InterfaceC3105j
                public final void a(C1995e c1995e, C1993c c1993c) {
                    C1075i0.C1099x.E(fVar, c1995e, c1993c);
                }
            });
            return Ma.D.f10906a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void E(N8.f fVar, C1995e c1995e, C1993c c1993c) {
            String strB;
            if (c1995e.c() != 0) {
                N8.f.d(fVar, M8.U.c(c1995e), null, 2, null);
                return;
            }
            if (c1993c != null) {
                try {
                    strB = c1993c.b();
                } catch (M8.T e10) {
                    N8.f.d(fVar, e10, null, 2, null);
                    return;
                }
            } else {
                strB = null;
            }
            N8.f.g(fVar, N8.j.l(strB), null, 2, null);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public final Object w(p336xc.N n10, Qa.e eVar) {
            return ((C1099x) m(n10, eVar)).t(Ma.D.f10906a);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return C1075i0.this.new C1099x(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) throws M8.T {
            Object objE = Ra.b.e();
            int i10 = this.f10595v;
            try {
                if (i10 == 0) {
                    Ma.r.b(obj);
                    final AbstractC1991a abstractC1991a = C1075i0.this.f10315d;
                    if (abstractC1991a == null) {
                        N8.j.b(M8.T.o.f10020w, new b(C1075i0.this));
                        throw new Ma.g();
                    }
                    if (!abstractC1991a.e()) {
                        N8.j.b(M8.T.o.f10020w, new a(C1075i0.this));
                        throw new Ma.g();
                    }
                    N8.h hVar = C1075i0.this.f10318g;
                    Function1 function1 = new Function1() { // from class: M8.A0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object c(Object obj2) {
                            return C1075i0.C1099x.D(abstractC1991a, (N8.f) obj2);
                        }
                    };
                    this.f10594u = Sa.l.a(abstractC1991a);
                    this.f10595v = 1;
                    obj = hVar.f(abstractC1991a, function1, this);
                    if (obj == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Ma.r.b(obj);
                }
                return (String) obj;
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception e11) {
                M8.T zVar = e11 instanceof M8.T ? (M8.T) e11 : null;
                if (zVar == null) {
                    zVar = new M8.T.z(e11.getMessage());
                }
                M8.V.f10099a.k("getStorefront failed: " + zVar.getMessage(), "OpenIapModule");
                C1075i0.this.U0(zVar);
                throw zVar;
            }
        }
    }

    /* JADX INFO: renamed from: M8.i0$y, reason: case insensitive filesystem */
    static final class C1100y extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f10597u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f10598v;

        C1100y(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            C1100y c1100y = C1075i0.this.new C1100y(eVar);
            c1100y.f10598v = obj;
            return c1100y;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            List list = (List) this.f10598v;
            Object objE = Ra.b.e();
            int i10 = this.f10597u;
            if (i10 == 0) {
                Ma.r.b(obj);
                Function2 function2J1 = C1075i0.this.j1();
                this.f10598v = Sa.l.a(list);
                this.f10597u = 1;
                obj = function2J1.w(list, this);
                if (obj == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
            }
            return Sa.b.a(!((Collection) obj).isEmpty());
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(List list, Qa.e eVar) {
            return ((C1100y) m(list, eVar)).t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: renamed from: M8.i0$z */
    static final class z extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f10600u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f10601v;

        /* JADX INFO: renamed from: M8.i0$z$a */
        static final class a extends Sa.m implements Function2 {

            /* JADX INFO: renamed from: A, reason: collision with root package name */
            Object f10603A;

            /* JADX INFO: renamed from: B, reason: collision with root package name */
            Object f10604B;

            /* JADX INFO: renamed from: C, reason: collision with root package name */
            Object f10605C;

            /* JADX INFO: renamed from: D, reason: collision with root package name */
            boolean f10606D;

            /* JADX INFO: renamed from: E, reason: collision with root package name */
            int f10607E;

            /* JADX INFO: renamed from: F, reason: collision with root package name */
            private /* synthetic */ Object f10608F;

            /* JADX INFO: renamed from: G, reason: collision with root package name */
            final /* synthetic */ C1075i0 f10609G;

            /* JADX INFO: renamed from: H, reason: collision with root package name */
            final /* synthetic */ M8.M f10610H;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            Object f10611u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            Object f10612v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            Object f10613w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            Object f10614x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            Object f10615y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            Object f10616z;

            /* JADX INFO: renamed from: M8.i0$z$a$a, reason: collision with other inner class name */
            static final class C0157a extends Sa.m implements Function2 {

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                int f10617u;

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                final /* synthetic */ C1078c f10618v;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0157a(C1078c c1078c, Qa.e eVar) {
                    super(2, eVar);
                    this.f10618v = c1078c;
                }

                @Override // Sa.a
                public final Qa.e m(Object obj, Qa.e eVar) {
                    return new C0157a(this.f10618v, eVar);
                }

                @Override // Sa.a
                public final Object t(Object obj) {
                    Object objE = Ra.b.e();
                    int i10 = this.f10617u;
                    if (i10 != 0) {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Ma.r.b(obj);
                        return obj;
                    }
                    Ma.r.b(obj);
                    InterfaceC3172w interfaceC3172wA = this.f10618v.a();
                    this.f10617u = 1;
                    Object objV0 = interfaceC3172wA.v0(this);
                    return objV0 == objE ? objE : objV0;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
                public final Object w(p336xc.N n10, Qa.e eVar) {
                    return ((C0157a) m(n10, eVar)).t(Ma.D.f10906a);
                }
            }

            /* JADX INFO: renamed from: M8.i0$z$a$b */
            public static final /* synthetic */ class b {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f10619a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public static final /* synthetic */ int[] f10620b;

                static {
                    int[] iArr = new int[EnumC1056c.values().length];
                    try {
                        iArr[EnumC1056c.NONE.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[EnumC1056c.USER_CHOICE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[EnumC1056c.ALTERNATIVE_ONLY.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f10619a = iArr;
                    int[] iArr2 = new int[EnumC1059d.values().length];
                    try {
                        iArr2[EnumC1059d.None.ordinal()] = 1;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr2[EnumC1059d.UserChoice.ordinal()] = 2;
                    } catch (NoSuchFieldError unused5) {
                    }
                    try {
                        iArr2[EnumC1059d.AlternativeOnly.ordinal()] = 3;
                    } catch (NoSuchFieldError unused6) {
                    }
                    f10620b = iArr2;
                }
            }

            /* JADX INFO: renamed from: M8.i0$z$a$c */
            static final class c extends Sa.m implements Function2 {

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                int f10621u;

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                final /* synthetic */ C1078c f10622v;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                c(C1078c c1078c, Qa.e eVar) {
                    super(2, eVar);
                    this.f10622v = c1078c;
                }

                @Override // Sa.a
                public final Qa.e m(Object obj, Qa.e eVar) {
                    return new c(this.f10622v, eVar);
                }

                @Override // Sa.a
                public final Object t(Object obj) {
                    Object objE = Ra.b.e();
                    int i10 = this.f10621u;
                    if (i10 != 0) {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Ma.r.b(obj);
                        return obj;
                    }
                    Ma.r.b(obj);
                    InterfaceC3172w interfaceC3172wA = this.f10622v.a();
                    this.f10621u = 1;
                    Object objV0 = interfaceC3172wA.v0(this);
                    return objV0 == objE ? objE : objV0;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
                public final Object w(p336xc.N n10, Qa.e eVar) {
                    return ((c) m(n10, eVar)).t(Ma.D.f10906a);
                }
            }

            /* JADX INFO: renamed from: M8.i0$z$a$d */
            public static final class d implements InterfaceC3104i {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ C1075i0 f10623a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ C1078c f10624b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ AbstractC1991a f10625c;

                d(C1075i0 c1075i0, C1078c c1078c, AbstractC1991a abstractC1991a) {
                    this.f10623a = c1075i0;
                    this.f10624b = c1078c;
                    this.f10625c = abstractC1991a;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final M8.T d() {
                    return new M8.T.x("Billing service disconnected");
                }

                @Override // p327x3.InterfaceC3104i
                public void a(C1995e c1995e) {
                    p026bb.n.g(c1995e, "result");
                    boolean z10 = c1995e.c() == 0;
                    if (!z10) {
                        M8.V v10 = M8.V.f10099a;
                        String strA = c1995e.a();
                        p026bb.n.d(strA);
                        if (p308vc.q.i0(strA)) {
                            strA = null;
                        }
                        if (strA == null) {
                            strA = "Billing setup failed";
                        }
                        v10.k(strA, "OpenIapModule");
                    }
                    this.f10623a.b1(this.f10624b, this.f10625c, z10);
                }

                @Override // p327x3.InterfaceC3104i
                public void b() {
                    Pair pairA;
                    M8.V.f10099a.g("Billing service disconnected", "OpenIapModule");
                    Object obj = this.f10623a.f10316e;
                    C1075i0 c1075i0 = this.f10623a;
                    C1078c c1078c = this.f10624b;
                    AbstractC1991a abstractC1991a = this.f10625c;
                    synchronized (obj) {
                        try {
                            boolean z10 = c1075i0.f10319h == c1078c && c1075i0.f10315d == abstractC1991a;
                            if (!z10 && c1075i0.f10315d == abstractC1991a) {
                                c1075i0.f10317f++;
                                c1075i0.H1(null);
                            }
                            pairA = Ma.v.a(Boolean.valueOf(z10), c1075i0.f10318g.i(abstractC1991a, new p012ab.a() { // from class: M8.D0
                                @Override // p012ab.a
                                public final Object invoke() {
                                    return C1075i0.z.a.d.d();
                                }
                            }));
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    boolean zBooleanValue = ((Boolean) pairA.getFirst()).booleanValue();
                    Iterator it = ((List) pairA.getSecond()).iterator();
                    while (it.hasNext()) {
                        ((p012ab.a) it.next()).invoke();
                    }
                    if (zBooleanValue) {
                        this.f10623a.b1(this.f10624b, this.f10625c, false);
                    }
                    this.f10623a.a1(this.f10625c, new M8.T.x("Billing service disconnected during purchase"));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C1075i0 c1075i0, M8.M m10, Qa.e eVar) {
                super(2, eVar);
                this.f10609G = c1075i0;
                this.f10610H = m10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final M8.T C() {
                return new M8.T.x("Billing client was replaced");
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
            public final Object w(p336xc.N n10, Qa.e eVar) {
                return ((a) m(n10, eVar)).t(Ma.D.f10906a);
            }

            @Override // Sa.a
            public final Qa.e m(Object obj, Qa.e eVar) {
                a aVar = new a(this.f10609G, this.f10610H, eVar);
                aVar.f10608F = obj;
                return aVar;
            }

            /* JADX WARN: Code duplicated, block: B:110:0x01fc  */
            /* JADX WARN: Code duplicated, block: B:129:0x0277  */
            /* JADX WARN: Code duplicated, block: B:166:0x0373  */
            /* JADX WARN: Code duplicated, block: B:167:0x037b  */
            /* JADX WARN: Code duplicated, block: B:68:0x0111 A[Catch: all -> 0x0079, TryCatch #3 {, blocks: (B:12:0x0067, B:14:0x006d, B:16:0x0073, B:21:0x007c, B:23:0x0083, B:27:0x008e, B:38:0x00b4, B:40:0x00c0, B:42:0x00c6, B:44:0x00d0, B:48:0x00de, B:59:0x00fb, B:61:0x0103, B:63:0x0109, B:69:0x0113, B:68:0x0111, B:49:0x00e1, B:50:0x00e6, B:51:0x00e7, B:53:0x00ec, B:55:0x00f2, B:57:0x00f6, B:58:0x00f9, B:177:0x03af, B:178:0x03b6, B:29:0x0094, B:33:0x00a6, B:34:0x00a9, B:35:0x00ae, B:36:0x00af, B:37:0x00b2), top: B:186:0x0067 }] */
            /* JADX WARN: Code restructure failed: missing block: B:75:0x015f, code lost:
            
                if (r0 == r3) goto L162;
             */
            @Override // Sa.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object t(java.lang.Object r29) {
                /*
                    Method dump skipped, instruction units count: 953
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: M8.C1075i0.z.a.t(java.lang.Object):java.lang.Object");
            }
        }

        z(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            z zVar = C1075i0.this.new z(eVar);
            zVar.f10601v = obj;
            return zVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            M8.M m10 = (M8.M) this.f10601v;
            Object objE = Ra.b.e();
            int i10 = this.f10600u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                return obj;
            }
            Ma.r.b(obj);
            p336xc.J jB = C3134c0.b();
            a aVar = new a(C1075i0.this, m10, null);
            this.f10601v = Sa.l.a(m10);
            this.f10600u = 1;
            Object objF = AbstractC3145i.f(jB, aVar, this);
            return objF == objE ? objE : objF;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(M8.M m10, Qa.e eVar) {
            return ((z) m(m10, eVar)).t(Ma.D.f10906a);
        }
    }

    public C1075i0(Context context, EnumC1056c enumC1056c, UserChoiceBillingListener userChoiceBillingListener, DeveloperProvidedBillingListener developerProvidedBillingListener) {
        p026bb.n.g(context, "context");
        p026bb.n.g(enumC1056c, "alternativeBillingMode");
        this.f10312a = context;
        this.f10313b = userChoiceBillingListener;
        this.f10314c = developerProvidedBillingListener;
        Object obj = new Object();
        this.f10316e = obj;
        this.f10318g = new N8.h(obj, new p012ab.a() { // from class: M8.W
            @Override // p012ab.a
            public final Object invoke() {
                return C1075i0.v0(this.f10114q);
            }
        });
        this.f10320i = enumC1056c;
        this.f10321j = EnumC1056c.NONE;
        this.f10323l = new N8.v();
        this.f10324m = new p150k8.d();
        this.f10325n = context instanceof Activity ? (Activity) context : null;
        this.f10326o = new CopyOnWriteArraySet();
        this.f10327p = new CopyOnWriteArraySet();
        this.f10328q = new CopyOnWriteArraySet();
        this.f10329r = new CopyOnWriteArraySet();
        this.f10330s = new CopyOnWriteArraySet();
        Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        p026bb.n.f(setNewSetFromMap, "newSetFromMap(...)");
        this.f10331t = setNewSetFromMap;
        this.f10333v = new LinkedHashSet();
        this.f10334w = new z(null);
        this.f10335x = new C1093r(null);
        this.f10336y = new C1094s(null);
        this.f10337z = new C1097v(null);
        this.f10293A = new C1096u(null);
        this.f10294B = new C1100y(null);
        this.f10295C = new P(null);
        this.f10296D = new C1095t(null);
        this.f10297E = new C1084i(null);
        this.f10298F = new C1088m(null);
        this.f10299G = new C1091p(null);
        this.f10300H = new Q(null);
        this.f10301I = new W(null);
        this.f10302J = new X(null);
        this.f10303K = new Y(null);
        L l10 = new L(null);
        this.f10304L = l10;
        M m10 = new M(null);
        this.f10305M = m10;
        U u10 = new U(null);
        this.f10306N = u10;
        V v10 = new V(null);
        this.f10307O = v10;
        C1092q c1092q = new C1092q(null);
        this.f10308P = c1092q;
        this.f10309Q = new C1122p1(null, null, f(), j1(), null, null, d(), new N(null), null, null, null, null, new O(null), null, null, k1(), null, null, null, null, null, null, 4157235, null);
        this.f10310R = new M8.Q(f1(), null, new D(null), null, g1(), new E(null), new F(null), h1(), p(), i1(), b(), new G(null), new H(null), null, null, null, l1(), null, m1(), new I(null), new J(null), null, new K(null), null, null, o1(), p1(), q1(), 27451402, null);
        this.f10311S = new H1(c1092q, null, l10, m10, u10, v10, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A0(C1994d.b.a aVar, L1 l10) throws M8.T {
        try {
            int iA = N1.a(l10.b());
            Object objInvoke = C1994d.b.C0381b.class.getMethod("newBuilder", null).invoke(null, null);
            C1994d.b.C0381b.a.class.getMethod("setOldProductId", String.class).invoke(objInvoke, l10.a());
            C1994d.b.C0381b.a.class.getMethod("setReplacementMode", Integer.TYPE).invoke(objInvoke, Integer.valueOf(iA));
            aVar.getClass().getMethod("setSubscriptionProductReplacementParams", C1994d.b.C0381b.class).invoke(aVar, C1994d.b.C0381b.a.class.getMethod("build", null).invoke(objInvoke, null));
            M8.V.f10099a.a("Applied SubscriptionProductReplacementParams: oldProductId=" + l10.a() + ", mode=" + l10.b() + " (constant=" + iA + ")", "OpenIapModule");
        } catch (M8.T e10) {
            throw e10;
        } catch (ClassNotFoundException unused) {
            M8.V.f10099a.k("SubscriptionProductReplacementParams class not found. Requires Billing Library 8.1.0+.", "OpenIapModule");
            throw new M8.T.f("Subscription product replacement requires Play Billing 8.1.0+");
        } catch (NoSuchMethodException unused2) {
            M8.V.f10099a.k("setSubscriptionProductReplacementParams not found. Requires Billing Library 8.1.0+.", "OpenIapModule");
            throw new M8.T.f("Subscription product replacement requires Play Billing 8.1.0+");
        } catch (Exception e11) {
            M8.V.f10099a.d("Failed to apply SubscriptionProductReplacementParams: " + e11.getMessage(), e11, "OpenIapModule");
            String message = e11.getMessage();
            if (message == null) {
                message = "Invalid subscription product replacement parameters";
            }
            throw new M8.T.C1048d(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List A1(List list, C1075i0 c1075i0) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            C1101i1 c1101i1 = (C1101i1) pair.getFirst();
            if (!c1075i0.f10331t.add((String) pair.getSecond())) {
                c1101i1 = null;
            }
            if (c1101i1 != null) {
                arrayList.add(c1101i1);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String B0(EnumC1065f enumC1065f) {
        int i10 = C1083h.f10494b[enumC1065f.ordinal()];
        if (i10 == 1) {
            return "RECTANGULAR_FOUR_BY_ONE";
        }
        if (i10 == 2) {
            return "RECTANGULAR_THREE_BY_ONE";
        }
        if (i10 == 3) {
            return "RECTANGULAR_TWO_BY_TWO";
        }
        throw new Ma.n();
    }

    /* JADX WARN: Code duplicated, block: B:38:0x013b A[EDGE_INSN: B:38:0x013b->B:39:0x013c BREAK  A[LOOP:2: B:33:0x0123->B:144:?]] */
    /* JADX WARN: Code duplicated, block: B:68:0x017f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x0181  */
    /* JADX WARN: Code duplicated, block: B:70:0x0186  */
    /* JADX WARN: Code duplicated, block: B:72:0x0189  */
    /* JADX WARN: Code duplicated, block: B:75:0x0195  */
    /* JADX WARN: Code duplicated, block: B:76:0x019a  */
    private final void B1(final AbstractC1991a abstractC1991a, N8.c cVar, C1995e c1995e, List list) {
        List listL;
        Double dF;
        boolean z10;
        String strG;
        String strA;
        List listL2;
        C1999i.e eVar;
        Map mapI;
        final p026bb.D d10 = new p026bb.D();
        if (p026bb.n.c(cVar.b(new p012ab.a() { // from class: M8.X
            @Override // p012ab.a
            public final Object invoke() {
                return Boolean.valueOf(C1075i0.C1(d10, this, abstractC1991a));
            }
        }), Boolean.TRUE)) {
            C1081f c1081f = (C1081f) d10.f27317q;
            M8.V.f10099a.a("onPurchasesUpdated: code=" + c1995e.c() + " msg=" + c1995e.a() + " count=" + (list != null ? list.size() : 0), "OpenIapModule");
            if (list != null) {
                int i10 = 0;
                for (Iterator it = list.iterator(); it.hasNext(); it = it) {
                    p327x3.A a10 = (p327x3.A) it.next();
                    M8.V.f10099a.a("[Purchase " + i10 + "] orderId=" + a10.c() + " state=" + a10.h() + " autoRenew=" + a10.n() + " acknowledged=" + a10.m() + " products=" + a10.g(), "OpenIapModule");
                    i10++;
                    c1081f = c1081f;
                }
            }
            C1081f c1081f2 = c1081f;
            if (c1995e.c() != 0) {
                G1 g1B = P8.c.b(c1995e.b());
                if (c1995e.c() == 1) {
                    M8.T tJ = new M8.T.D(c1995e.a()).j(g1B);
                    if (c1081f2 != null) {
                        Function1 function1C = c1081f2.c();
                        Ma.q.a aVar = Ma.q.f10928r;
                        d1(abstractC1991a, function1C, Ma.q.b(AbstractC1199u.l()), tJ, true);
                        return;
                    }
                    return;
                }
                M8.T tB = M8.U.b(M8.T.f9919t, c1995e.c(), c1995e.a(), g1B);
                M8.V.f10099a.k("Purchase failed: code=" + c1995e.c() + " msg=" + tB.getMessage(), "OpenIapModule");
                if (c1081f2 != null) {
                    Function1 function1C2 = c1081f2.c();
                    Ma.q.a aVar2 = Ma.q.f10928r;
                    d1(abstractC1991a, function1C2, Ma.q.b(AbstractC1199u.l()), tB, true);
                    return;
                }
                return;
            }
            c1081fL0 = null;
            C1081f c1081fL0 = null;
            if (list == null) {
                M8.V.f10099a.a("Purchase successful but purchases list is null (DEFERRED mode)", "OpenIapModule");
                if ((c1081f2 != null ? c1081f2.f() : null) != null) {
                    Function1 function1C3 = c1081f2.c();
                    Ma.q.a aVar3 = Ma.q.f10928r;
                    e1(this, abstractC1991a, function1C3, Ma.q.b(AbstractC1199u.l()), null, true, 8, null);
                    return;
                }
                return;
            }
            ArrayList<C1101i1> arrayList = new ArrayList(AbstractC1199u.w(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                p327x3.A a11 = (p327x3.A) it2.next();
                List listG = a11.g();
                p026bb.n.f(listG, "getProducts(...)");
                String str = (String) AbstractC1199u.l0(listG);
                C1999i c1999iE = str != null ? this.f10323l.e(str) : null;
                if (c1081f2 == null) {
                    z10 = false;
                    break;
                }
                List listG2 = a11.g();
                p026bb.n.f(listG2, "getProducts(...)");
                if (listG2 != null && listG2.isEmpty()) {
                    z10 = false;
                    break;
                }
                Iterator it3 = listG2.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        if (c1081f2.h().contains((String) it3.next())) {
                            z10 = true;
                            break;
                        }
                    } else {
                        z10 = false;
                        break;
                    }
                }
                if (c1999iE == null || (strG = c1999iE.f()) == null) {
                    if (c1081f2 == null || (strG = c1081f2.g()) == null || !z10) {
                        strG = null;
                    }
                    if (strG == null) {
                        strG = a11.n() ? "subs" : "inapp";
                    }
                }
                if (!p026bb.n.c(strG, "subs")) {
                    strA = null;
                } else if (str == null) {
                    if (c1999iE != null) {
                        listL2 = c1999iE.g();
                    } else {
                        listL2 = null;
                    }
                    if (listL2 == null) {
                        listL2 = AbstractC1199u.l();
                    }
                    eVar = (C1999i.e) AbstractC1199u.K0(listL2);
                    if (eVar != null) {
                        strA = eVar.a();
                    } else {
                        strA = null;
                    }
                } else {
                    strA = (c1081f2 == null || (mapI = c1081f2.i()) == null) ? null : (String) mapI.get(str);
                    if (strA == null) {
                        if (c1999iE != null) {
                            listL2 = c1999iE.g();
                        } else {
                            listL2 = null;
                        }
                        if (listL2 == null) {
                            listL2 = AbstractC1199u.l();
                        }
                        eVar = (C1999i.e) AbstractC1199u.K0(listL2);
                        if (eVar != null) {
                            strA = eVar.a();
                        } else {
                            strA = null;
                        }
                    } else {
                        if (!z10) {
                            strA = null;
                        }
                        if (strA == null) {
                            if (c1999iE != null) {
                                listL2 = c1999iE.g();
                            } else {
                                listL2 = null;
                            }
                            if (listL2 == null) {
                                listL2 = AbstractC1199u.l();
                            }
                            eVar = (C1999i.e) AbstractC1199u.K0(listL2);
                            if (eVar != null) {
                                strA = eVar.a();
                            } else {
                                strA = null;
                            }
                        }
                    }
                }
                M8.V.f10099a.a("Mapping purchase products=" + a11.g() + " to type=" + strG + " basePlanId=" + strA + " (cached=" + (c1999iE != null) + ")", "OpenIapModule");
                arrayList.add(P8.a.f12867a.h(a11, strG, strA));
            }
            if (c1081f2 == null || (dF = c1081f2.f()) == null) {
                listL = null;
            } else {
                double dDoubleValue = dF.doubleValue();
                listL = new ArrayList();
                for (Object obj : arrayList) {
                    C1101i1 c1101i1 = (C1101i1) obj;
                    double dM = c1101i1.m();
                    List listE = AbstractC1199u.e(c1101i1.b());
                    List listH = c1101i1.h();
                    if (listH == null) {
                        listH = AbstractC1199u.l();
                    }
                    if (N8.j.e(dM, AbstractC1199u.F0(listE, listH), c1081f2.h(), dDoubleValue)) {
                        listL.add(obj);
                    }
                }
            }
            if (listL == null) {
                listL = AbstractC1199u.l();
            }
            if (listL.isEmpty() || c1081f2 == null || (c1081fL0 = L0(abstractC1991a, c1081f2.c(), true)) != null) {
                M8.V.f10099a.a("Mapped purchases count=" + arrayList.size(), "OpenIapModule");
                z1(arrayList, cVar);
                for (C1101i1 c1101i2 : arrayList) {
                    Iterator it4 = this.f10326o.iterator();
                    p026bb.n.f(it4, "iterator(...)");
                    while (it4.hasNext()) {
                        OpenIapPurchaseUpdateListener openIapPurchaseUpdateListener = (OpenIapPurchaseUpdateListener) it4.next();
                        try {
                            Ma.q.a aVar4 = Ma.q.f10928r;
                            openIapPurchaseUpdateListener.onPurchaseUpdated(c1101i2);
                            Ma.q.b(Ma.D.f10906a);
                        } catch (Throwable th) {
                            Ma.q.a aVar5 = Ma.q.f10928r;
                            Ma.q.b(Ma.r.a(th));
                        }
                    }
                }
                if (c1081fL0 != null) {
                    c1081fL0.c().c(Ma.q.a(Ma.q.b(listL)));
                } else {
                    if (arrayList.isEmpty() || c1081f2 == null) {
                        return;
                    }
                    M8.V.f10099a.k("Ignoring unrelated purchase update while another purchase is pending", "OpenIapModule");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EnumC1074i C0(EnumC1074i enumC1074i) {
        return enumC1074i == EnumC1074i.Unspecified ? EnumC1074i.BillingChoice : enumC1074i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean C1(p026bb.D d10, C1075i0 c1075i0, AbstractC1991a abstractC1991a) {
        C1081f c1081f = c1075i0.f10332u;
        if (c1081f == null || c1081f.d() != abstractC1991a) {
            c1081f = null;
        }
        d10.f27317q = c1081f;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EnumC1071h D0(Integer num) {
        if (num != null && num.intValue() == 0) {
            return EnumC1071h.Unspecified;
        }
        if (num != null && num.intValue() == 1) {
            return EnumC1071h.DeveloperRendered;
        }
        if (num != null && num.intValue() == 2) {
            return EnumC1071h.GoogleRendered;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean D1(AbstractC1991a abstractC1991a, Function1 function1) {
        boolean z10;
        C1081f c1081f;
        synchronized (this.f10316e) {
            z10 = this.f10315d == abstractC1991a && (c1081f = this.f10332u) != null && c1081f.d() == abstractC1991a && c1081f.c() == function1;
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int E0(EnumC1074i enumC1074i) throws M8.T.C1048d {
        switch (C1083h.f10493a[enumC1074i.ordinal()]) {
            case 1:
                return 1;
            case 2:
                return 3;
            case 3:
                return 4;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                return 5;
            case 5:
                throw new M8.T.C1048d("USER_CHOICE_BILLING uses AlternativeBillingMode, not BillingProgram API");
            case 6:
                throw new M8.T.C1048d("Cannot use UNSPECIFIED billing program");
            default:
                throw new Ma.n();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C1995e F0(String str) {
        C1995e c1995eA = C1995e.d().d(6).b(str).a();
        p026bb.n.f(c1995eA, "build(...)");
        return c1995eA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AbstractC1991a G0(C1076a c1076a, long j10) throws Exception {
        EnumC1074i enumC1074i;
        M8.V v10 = M8.V.f10099a;
        v10.a("=== buildBillingClient START ===", "OpenIapModule");
        v10.a("alternativeBillingMode: " + c1076a.a(), "OpenIapModule");
        final AtomicReference atomicReference = new AtomicReference();
        final N8.c cVarV1 = v1(new C1085j(atomicReference), j10);
        AbstractC1991a.C0380a c0380aB = AbstractC1991a.g(this.f10312a).c(new p327x3.C() { // from class: M8.b0
            @Override // p327x3.C
            public final void n(C1995e c1995e, List list) {
                C1075i0.H0(atomicReference, this, cVarV1, c1995e, list);
            }
        }).b(C1998h.c().b().a());
        p026bb.n.f(c0380aB, "enablePendingPurchases(...)");
        V0(c0380aB);
        int i10 = C1083h.f10497e[c1076a.a().ordinal()];
        if (i10 == 1) {
            v10.a("Standard Google Play billing mode", "OpenIapModule");
        } else if (i10 == 2) {
            v10.a("=== USER CHOICE BILLING INITIALIZATION ===", "OpenIapModule");
            try {
                c0380aB.getClass().getMethod("enableUserChoiceBilling", p327x3.E.class).invoke(c0380aB, Proxy.newProxyInstance(p327x3.E.class.getClassLoader(), new Class[]{p327x3.E.class}, new InvocationHandler() { // from class: M8.c0
                    @Override // java.lang.reflect.InvocationHandler
                    public final Object invoke(Object obj, Method method, Object[] objArr) {
                        return C1075i0.I0(this.f10202a, cVarV1, obj, method, objArr);
                    }
                }));
                v10.a("✓ User choice billing enabled successfully", "OpenIapModule");
                if (this.f10313b != null) {
                    v10.a("✓ UserChoiceBillingListener registered", "OpenIapModule");
                } else {
                    v10.k("⚠ No UserChoiceBillingListener provided", "OpenIapModule");
                }
                v10.a("=== END USER CHOICE BILLING INITIALIZATION ===", "OpenIapModule");
            } catch (Exception e10) {
                M8.V v11 = M8.V.f10099a;
                v11.k("✗ Failed to enable user choice billing: " + e10.getClass().getSimpleName() + ": " + e10.getMessage(), "OpenIapModule");
                v11.k("User choice billing requires Billing Library 7.0+ and Google Play Console setup", "OpenIapModule");
                throw e10;
            }
        } else {
            if (i10 != 3) {
                throw new Ma.n();
            }
            v10.a("=== ALTERNATIVE BILLING ONLY INITIALIZATION ===", "OpenIapModule");
            try {
                Method[] methods = c0380aB.getClass().getMethods();
                p026bb.n.f(methods, "getMethods(...)");
                ArrayList arrayList = new ArrayList(methods.length);
                for (Method method : methods) {
                    arrayList.add(method.getName());
                }
                M8.V.f10099a.a("All BillingClient.Builder methods: " + AbstractC1199u.M0(arrayList), "OpenIapModule");
            } catch (Exception e11) {
                M8.V.f10099a.k("Could not list methods: " + e11.getMessage(), "OpenIapModule");
            }
            try {
                M8.V v12 = M8.V.f10099a;
                v12.a("Attempting to call enableAlternativeBillingOnly()...", "OpenIapModule");
                Method method2 = c0380aB.getClass().getMethod("enableAlternativeBillingOnly", null);
                v12.a("Method found: " + method2, "OpenIapModule");
                method2.invoke(c0380aB, null);
                v12.a("✓ Alternative billing only enabled successfully", "OpenIapModule");
                v12.a("=== END ALTERNATIVE BILLING ONLY INITIALIZATION ===", "OpenIapModule");
            } catch (NoSuchMethodException e12) {
                M8.V v13 = M8.V.f10099a;
                v13.d("✗ enableAlternativeBillingOnly() method not found", e12, "OpenIapModule");
                M8.V.e(v13, "This method requires Billing Library 6.2+", null, "OpenIapModule", 2, null);
                M8.V.e(v13, "Current library version: 9.1.0", null, "OpenIapModule", 2, null);
                M8.V.e(v13, "Alternative billing will NOT work - standard Google Play billing will be used", null, "OpenIapModule", 2, null);
                throw e12;
            } catch (Exception e13) {
                M8.V.f10099a.d("✗ Failed to enable alternative billing only: " + e13.getClass().getSimpleName() + ": " + e13.getMessage(), e13, "OpenIapModule");
                throw e13;
            }
        }
        if (!c1076a.c().isEmpty()) {
            M8.V.f10099a.a("=== BILLING PROGRAMS INITIALIZATION ===", "OpenIapModule");
            for (EnumC1074i enumC1074i2 : c1076a.c()) {
                if (enumC1074i2 == EnumC1074i.UserChoiceBilling) {
                    M8.V.f10099a.a("✓ User Choice Billing handled via AlternativeBillingMode", "OpenIapModule");
                } else {
                    int i11 = C1083h.f10493a[enumC1074i2.ordinal()];
                    if (i11 != 5 && i11 != 6) {
                        int iE0 = E0(enumC1074i2);
                        if (enumC1074i2 == EnumC1074i.ExternalPayments || (enumC1074i2 == (enumC1074i = EnumC1074i.BillingChoice) && c1076a.b() != EnumC1071h.DeveloperRendered)) {
                            try {
                                W0(c0380aB, enumC1074i2, iE0, cVarV1);
                                M8.V.f10099a.a("✓ Billing program enabled with developer listener: " + enumC1074i2, "OpenIapModule");
                            } catch (NoSuchMethodException e14) {
                                M8.V.f10099a.k("✗ EnableBillingProgramParams not found for " + enumC1074i2, "OpenIapModule");
                                throw e14;
                            } catch (Exception e15) {
                                M8.V.f10099a.k("✗ Failed to enable billing program " + enumC1074i2 + ": " + e15.getMessage(), "OpenIapModule");
                                throw e15;
                            }
                        } else if (enumC1074i2 == enumC1074i) {
                            try {
                                Z0(c0380aB, enumC1074i2, iE0);
                                M8.V.f10099a.a("✓ Developer-rendered Billing Choice enabled without developer listener", "OpenIapModule");
                            } catch (NoSuchMethodException e16) {
                                M8.V.f10099a.k("✗ EnableBillingProgramParams not found for " + enumC1074i2, "OpenIapModule");
                                throw e16;
                            } catch (Exception e17) {
                                M8.V.f10099a.k("✗ Failed to enable billing program " + enumC1074i2 + ": " + e17.getMessage(), "OpenIapModule");
                                throw e17;
                            }
                        } else {
                            try {
                                c0380aB.getClass().getMethod("enableBillingProgram", Integer.TYPE).invoke(c0380aB, Integer.valueOf(iE0));
                                M8.V.f10099a.a("✓ Billing program enabled: " + enumC1074i2 + " (constant=" + iE0 + ")", "OpenIapModule");
                            } catch (NoSuchMethodException e18) {
                                M8.V.f10099a.k("✗ enableBillingProgram not found. Requires Billing Library 8.2.0+", "OpenIapModule");
                                throw e18;
                            } catch (Exception e19) {
                                M8.V.f10099a.k("✗ Failed to enable billing program " + enumC1074i2 + ": " + e19.getMessage(), "OpenIapModule");
                                throw e19;
                            }
                        }
                    }
                }
            }
            M8.V.f10099a.a("=== END BILLING PROGRAMS INITIALIZATION ===", "OpenIapModule");
        }
        M8.V.f10099a.a("=== buildBillingClient END ===", "OpenIapModule");
        AbstractC1991a abstractC1991aA = c0380aB.a();
        p026bb.n.f(abstractC1991aA, "build(...)");
        atomicReference.set(abstractC1991aA);
        return abstractC1991aA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H0(AtomicReference atomicReference, C1075i0 c1075i0, N8.c cVar, C1995e c1995e, List list) {
        p026bb.n.g(c1995e, "result");
        AbstractC1991a abstractC1991a = (AbstractC1991a) atomicReference.get();
        if (abstractC1991a != null) {
            c1075i0.B1(abstractC1991a, cVar, c1995e, list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AbstractC1991a H1(AbstractC1991a abstractC1991a) {
        AbstractC1991a abstractC1991a2 = this.f10315d;
        if (abstractC1991a2 != abstractC1991a || abstractC1991a == null) {
            I1();
        }
        this.f10315d = abstractC1991a;
        return abstractC1991a2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:67:0x00c8  */
    public static final Object I0(final C1075i0 c1075i0, N8.c cVar, Object obj, Method method, Object[] objArr) {
        Class<?> cls;
        Object objB;
        C1128s c1128s;
        EnumC1070g1 enumC1070g1;
        if (p026bb.n.c(method.getName(), "userSelectedAlternativeBilling")) {
            M8.V v10 = M8.V.f10099a;
            v10.a("=== USER SELECTED ALTERNATIVE BILLING ===", "OpenIapModule");
            Object obj2 = objArr != null ? objArr[0] : null;
            v10.a("UserChoiceDetails received (sensitive fields redacted)", "OpenIapModule");
            if (obj2 != null) {
                try {
                    cls = obj2.getClass();
                } catch (Exception e10) {
                    M8.V.f10099a.d("Error processing user choice details", e10, "OpenIapModule");
                }
            } else {
                cls = null;
            }
            Method method2 = cls != null ? cls.getMethod("getExternalTransactionToken", null) : null;
            try {
                Ma.q.a aVar = Ma.q.f10928r;
                objB = Ma.q.b(cls != null ? cls.getMethod("getOriginalExternalTransactionId", null) : null);
            } catch (Throwable th) {
                Ma.q.a aVar2 = Ma.q.f10928r;
                objB = Ma.q.b(Ma.r.a(th));
            }
            if (Ma.q.f(objB)) {
                objB = null;
            }
            Method method3 = (Method) objB;
            Method method4 = cls != null ? cls.getMethod("getProducts", null) : null;
            Object objInvoke = method2 != null ? method2.invoke(obj2, null) : null;
            final String str = objInvoke instanceof String ? (String) objInvoke : null;
            Object objInvoke2 = method3 != null ? method3.invoke(obj2, null) : null;
            String str2 = objInvoke2 instanceof String ? (String) objInvoke2 : null;
            Object objInvoke3 = method4 != null ? method4.invoke(obj2, null) : null;
            List list = objInvoke3 instanceof List ? (List) objInvoke3 : null;
            if (str == null || list == null) {
                M8.V.f10099a.k("Failed to extract user choice details", "OpenIapModule");
            } else {
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : list) {
                    if (obj3 != null) {
                        Class<?> cls2 = obj3.getClass();
                        Object objInvoke4 = cls2.getMethod("getId", null).invoke(obj3, null);
                        String str3 = objInvoke4 instanceof String ? (String) objInvoke4 : null;
                        if (str3 == null) {
                            c1128s = null;
                        } else {
                            Object objInvoke5 = cls2.getMethod("getType", null).invoke(obj3, null);
                            String str4 = objInvoke5 instanceof String ? (String) objInvoke5 : null;
                            if (p026bb.n.c(str4, "inapp")) {
                                enumC1070g1 = EnumC1070g1.InApp;
                            } else if (p026bb.n.c(str4, "subs")) {
                                enumC1070g1 = EnumC1070g1.Subs;
                            } else {
                                c1128s = null;
                            }
                            Object objInvoke6 = cls2.getMethod("getOfferToken", null).invoke(obj3, null);
                            String str5 = objInvoke6 instanceof String ? (String) objInvoke6 : null;
                            if (str5 == null || p308vc.q.i0(str5)) {
                                str5 = null;
                            }
                            c1128s = new C1128s(str3, str5, enumC1070g1);
                        }
                    } else {
                        c1128s = null;
                    }
                    if (c1128s != null) {
                        arrayList.add(c1128s);
                    }
                }
                final ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((C1128s) it.next()).a());
                }
                M8.V v11 = M8.V.f10099a;
                v11.a("External transaction token received", "OpenIapModule");
                v11.a("Products: " + arrayList2, "OpenIapModule");
                final O1 o10 = new O1(str, arrayList2, arrayList, str2);
                cVar.c(new p012ab.a() { // from class: M8.h0
                    @Override // p012ab.a
                    public final Object invoke() {
                        return C1075i0.J0(this.f10277q, o10, str, arrayList2);
                    }
                });
            }
            M8.V.f10099a.a("==========================================", "OpenIapModule");
        }
        return null;
    }

    private final void I1() {
        this.f10323l.d();
        this.f10331t.clear();
        this.f10321j = EnumC1056c.NONE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D J0(C1075i0 c1075i0, O1 o10, String str, List list) {
        UserChoiceBillingListener userChoiceBillingListener = c1075i0.f10313b;
        if (userChoiceBillingListener != null) {
            try {
                userChoiceBillingListener.onUserSelectedAlternativeBilling(new UserChoiceDetails(str, list));
            } catch (Exception e10) {
                M8.V.f10099a.k("Legacy UserChoiceBilling listener error: " + e10.getMessage(), "OpenIapModule");
            }
        }
        Iterator it = c1075i0.f10328q.iterator();
        p026bb.n.f(it, "iterator(...)");
        while (it.hasNext()) {
            try {
                ((OpenIapUserChoiceBillingListener) it.next()).onUserChoiceBilling(o10);
            } catch (Exception e11) {
                M8.V.f10099a.k("UserChoiceBilling listener error: " + e11.getMessage(), "OpenIapModule");
            }
        }
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C1081f L0(final AbstractC1991a abstractC1991a, final Function1 function1, final boolean z10) {
        return (C1081f) O0.b(this.f10316e, new p012ab.a() { // from class: M8.d0
            @Override // p012ab.a
            public final Object invoke() {
                return C1075i0.N0(this.f10219q);
            }
        }, new Function1() { // from class: M8.e0
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return Boolean.valueOf(C1075i0.O0(abstractC1991a, function1, z10, (C1075i0.C1081f) obj));
            }
        }, new C1087l(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List L1(N8.w wVar, List list) {
        EnumC1058c1 enumC1058c1B;
        W0 w0K;
        List listA = wVar.a();
        LinkedHashMap linkedHashMap = new LinkedHashMap(p111hb.g.e(Na.O.e(AbstractC1199u.w(listA, 10)), 16));
        for (Object obj : listA) {
            linkedHashMap.put(((C1999i) obj).e(), obj);
        }
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            C1999i c1999i = (C1999i) linkedHashMap.get(str);
            if (c1999i == null || (w0K = P8.a.f12867a.f(c1999i)) == null) {
                P8.a aVar = P8.a.f12867a;
                C1082g c1082gO1 = O1(wVar, str);
                if (c1082gO1 == null || (enumC1058c1B = c1082gO1.b()) == null) {
                    enumC1058c1B = EnumC1058c1.Unknown;
                }
                w0K = aVar.k(str, enumC1058c1B);
            }
            arrayList.add(w0K);
        }
        return arrayList;
    }

    static /* synthetic */ C1081f M0(C1075i0 c1075i0, AbstractC1991a abstractC1991a, Function1 function1, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function1 = null;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return c1075i0.L0(abstractC1991a, function1, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List M1(N8.w wVar, List list) {
        EnumC1058c1 enumC1058c1B;
        C1064e1 c1064e1L;
        List listA = wVar.a();
        LinkedHashMap linkedHashMap = new LinkedHashMap(p111hb.g.e(Na.O.e(AbstractC1199u.w(listA, 10)), 16));
        for (Object obj : listA) {
            linkedHashMap.put(((C1999i) obj).e(), obj);
        }
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            C1999i c1999i = (C1999i) linkedHashMap.get(str);
            if (c1999i == null || (c1064e1L = P8.a.f12867a.j(c1999i)) == null) {
                P8.a aVar = P8.a.f12867a;
                C1082g c1082gO1 = O1(wVar, str);
                if (c1082gO1 == null || (enumC1058c1B = c1082gO1.b()) == null) {
                    enumC1058c1B = EnumC1058c1.Unknown;
                }
                c1064e1L = aVar.l(str, enumC1058c1B);
            }
            arrayList.add(c1064e1L);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C1081f N0(C1075i0 c1075i0) {
        return c1075i0.f10332u;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Z0 N1(String str, N8.w wVar, N8.w wVar2) {
        Object next;
        EnumC1058c1 enumC1058c1;
        List listQ = AbstractC1199u.q(wVar != null ? O1(wVar, str) : null, wVar2 != null ? O1(wVar2, str) : null);
        Iterator it = listQ.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((C1082g) next).b() != EnumC1058c1.NoOffersAvailable);
        C1082g c1082g = (C1082g) next;
        C1082g c1082g2 = c1082g == null ? (C1082g) AbstractC1199u.l0(listQ) : c1082g;
        if (c1082g != null) {
            enumC1058c1 = EnumC1058c1.NoOffersAvailable;
        } else if (wVar == null || wVar2 == null || listQ.size() != 2) {
            enumC1058c1 = EnumC1058c1.Unknown;
        } else {
            if (!listQ.isEmpty()) {
                Iterator it2 = listQ.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (((C1082g) it2.next()).b() != EnumC1058c1.NotFound) {
                            enumC1058c1 = EnumC1058c1.Unknown;
                        }
                    }
                }
            }
            enumC1058c1 = EnumC1058c1.NotFound;
        }
        return p026bb.n.c(c1082g2 != null ? c1082g2.a() : null, "subs") ? new Z0.b(P8.a.f12867a.l(str, enumC1058c1)) : new Z0.a(P8.a.f12867a.k(str, enumC1058c1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean O0(AbstractC1991a abstractC1991a, Function1 function1, boolean z10, C1081f c1081f) {
        p026bb.n.g(c1081f, "pending");
        if (c1081f.d() != abstractC1991a) {
            return false;
        }
        if (function1 == null || c1081f.c() == function1) {
            return (z10 && c1081f.f() == null) ? false : true;
        }
        return false;
    }

    private final C1082g O1(N8.w wVar, String str) {
        Object next;
        Iterator it = wVar.b().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!p026bb.n.c(((C2002l) next).a(), str));
        C2002l c2002l = (C2002l) next;
        if (c2002l == null) {
            return null;
        }
        String strB = c2002l.b();
        p026bb.n.f(strB, "getProductType(...)");
        return new C1082g(strB, P8.a.f12867a.d(c2002l.c()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P0(AbstractC1991a abstractC1991a, Function1 function1) {
        synchronized (this.f10316e) {
            try {
                C1081f c1081f = this.f10332u;
                if ((c1081f != null ? c1081f.d() : null) == abstractC1991a && c1081f.c() == function1 && c1081f.f() == null) {
                    Q0();
                }
                Ma.D d10 = Ma.D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q0() {
        this.f10332u = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final N8.a S0() {
        return new N8.a(this.f10315d, this.f10317f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Integer T0(EnumC1074i enumC1074i, EnumC1123q enumC1123q) {
        int i10 = enumC1123q == null ? -1 : C1083h.f10495c[enumC1123q.ordinal()];
        if (i10 != -1) {
            if (i10 == 1) {
                return 1;
            }
            if (i10 == 2) {
                return 2;
            }
            if (i10 != 3) {
                throw new Ma.n();
            }
        }
        return enumC1074i == EnumC1074i.BillingChoice ? 1 : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void U0(M8.T t10) {
        for (OpenIapPurchaseErrorListener openIapPurchaseErrorListener : this.f10327p) {
            try {
                Ma.q.a aVar = Ma.q.f10928r;
                openIapPurchaseErrorListener.onPurchaseError(t10);
                Ma.q.b(Ma.D.f10906a);
            } catch (Throwable th) {
                Ma.q.a aVar2 = Ma.q.f10928r;
                Ma.q.b(Ma.r.a(th));
            }
        }
    }

    private final void V0(AbstractC1991a.C0380a c0380a) {
        try {
            c0380a.getClass().getMethod("enableAutoServiceReconnection", null).invoke(c0380a, null);
            M8.V.f10099a.a("✓ Auto service reconnection enabled", "OpenIapModule");
        } catch (NoSuchMethodException unused) {
            M8.V.f10099a.k("Auto service reconnection unavailable. Requires Billing Library 8.0+.", "OpenIapModule");
        } catch (Throwable th) {
            M8.V.f10099a.k("Failed to enable auto service reconnection: " + th.getMessage(), "OpenIapModule");
        }
    }

    private final void W0(AbstractC1991a.C0380a c0380a, EnumC1074i enumC1074i, int i10, final N8.c cVar) throws IllegalAccessException, InvocationTargetException {
        M8.V v10 = M8.V.f10099a;
        v10.a("=== BILLING PROGRAM INITIALIZATION WITH DEVELOPER LISTENER: " + enumC1074i + " ===", "OpenIapModule");
        Object objNewProxyInstance = Proxy.newProxyInstance(InterfaceC3113s.class.getClassLoader(), new Class[]{InterfaceC3113s.class}, new InvocationHandler() { // from class: M8.g0
            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj, Method method, Object[] objArr) {
                return C1075i0.X0(cVar, this, obj, method, objArr);
            }
        });
        Object objInvoke = AbstractC1997g.class.getMethod("newBuilder", null).invoke(null, null);
        AbstractC1997g.a.class.getMethod("setBillingProgram", Integer.TYPE).invoke(objInvoke, Integer.valueOf(i10));
        AbstractC1997g.a.class.getMethod("setDeveloperProvidedBillingListener", InterfaceC3113s.class).invoke(objInvoke, objNewProxyInstance);
        c0380a.getClass().getMethod("enableBillingProgram", AbstractC1997g.class).invoke(c0380a, AbstractC1997g.a.class.getMethod("build", null).invoke(objInvoke, null));
        v10.a("✓ DeveloperProvidedBillingListener registered", "OpenIapModule");
        v10.a("=== END BILLING PROGRAM INITIALIZATION WITH DEVELOPER LISTENER ===", "OpenIapModule");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:77:0x00e2  */
    public static final Object X0(N8.c cVar, final C1075i0 c1075i0, Object obj, Method method, Object[] objArr) {
        Class<?> cls;
        C1128s c1128s;
        EnumC1070g1 enumC1070g1;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        if (p026bb.n.c(method.getName(), "onUserSelectedDeveloperBilling")) {
            M8.V v10 = M8.V.f10099a;
            v10.a("=== USER SELECTED DEVELOPER PROVIDED BILLING ===", "OpenIapModule");
            Object obj2 = objArr != null ? objArr[0] : null;
            v10.a("DeveloperProvidedBillingDetails received (sensitive fields redacted)", "OpenIapModule");
            if (obj2 != null) {
                try {
                    cls = obj2.getClass();
                } catch (Exception e10) {
                    M8.V.f10099a.d("Error processing developer billing details", e10, "OpenIapModule");
                }
            } else {
                cls = null;
            }
            Object objInvoke = (cls == null || (method5 = cls.getMethod("getExternalTransactionToken", null)) == null) ? null : method5.invoke(obj2, null);
            String str = objInvoke instanceof String ? (String) objInvoke : null;
            final String str2 = (str == null || p308vc.q.i0(str)) ? null : str;
            Object objInvoke2 = (cls == null || (method4 = cls.getMethod("getLinkUri", null)) == null) ? null : method4.invoke(obj2, null);
            String str3 = objInvoke2 instanceof String ? (String) objInvoke2 : null;
            final String str4 = (str3 == null || p308vc.q.i0(str3)) ? null : str3;
            Object objInvoke3 = (cls == null || (method3 = cls.getMethod("getOriginalExternalTransactionId", null)) == null) ? null : method3.invoke(obj2, null);
            String str5 = objInvoke3 instanceof String ? (String) objInvoke3 : null;
            final String str6 = (str5 == null || p308vc.q.i0(str5)) ? null : str5;
            Object objInvoke4 = (cls == null || (method2 = cls.getMethod("getProducts", null)) == null) ? null : method2.invoke(obj2, null);
            List listL = objInvoke4 instanceof List ? (List) objInvoke4 : null;
            if (listL == null) {
                listL = AbstractC1199u.l();
            }
            final ArrayList arrayList = new ArrayList();
            for (Object obj3 : listL) {
                if (obj3 != null) {
                    Class<?> cls2 = obj3.getClass();
                    Object objInvoke5 = cls2.getMethod("getId", null).invoke(obj3, null);
                    String str7 = objInvoke5 instanceof String ? (String) objInvoke5 : null;
                    if (str7 == null) {
                        c1128s = null;
                    } else {
                        Object objInvoke6 = cls2.getMethod("getType", null).invoke(obj3, null);
                        String str8 = objInvoke6 instanceof String ? (String) objInvoke6 : null;
                        if (p026bb.n.c(str8, "inapp")) {
                            enumC1070g1 = EnumC1070g1.InApp;
                        } else if (p026bb.n.c(str8, "subs")) {
                            enumC1070g1 = EnumC1070g1.Subs;
                        } else {
                            c1128s = null;
                        }
                        Object objInvoke7 = cls2.getMethod("getOfferToken", null).invoke(obj3, null);
                        String str9 = objInvoke7 instanceof String ? (String) objInvoke7 : null;
                        if (str9 == null || p308vc.q.i0(str9)) {
                            str9 = null;
                        }
                        c1128s = new C1128s(str7, str9, enumC1070g1);
                    }
                } else {
                    c1128s = null;
                }
                if (c1128s != null) {
                    arrayList.add(c1128s);
                }
            }
            final r rVar = new r(str2, str4, str6, arrayList);
            cVar.c(new p012ab.a() { // from class: M8.Y
                @Override // p012ab.a
                public final Object invoke() {
                    return C1075i0.Y0(this.f10156q, rVar, str2, str4, str6, arrayList);
                }
            });
            M8.V.f10099a.a("==========================================", "OpenIapModule");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D Y0(C1075i0 c1075i0, r rVar, String str, String str2, String str3, List list) {
        DeveloperProvidedBillingListener developerProvidedBillingListener = c1075i0.f10314c;
        if (developerProvidedBillingListener != null) {
            try {
                developerProvidedBillingListener.onUserSelectedDeveloperBilling(new DeveloperProvidedBillingDetails(str, str2, str3, list));
            } catch (Exception e10) {
                M8.V.f10099a.k("Legacy DeveloperProvidedBilling listener error: " + e10.getMessage(), "OpenIapModule");
            }
        }
        Iterator it = c1075i0.f10329r.iterator();
        p026bb.n.f(it, "iterator(...)");
        while (it.hasNext()) {
            try {
                ((OpenIapDeveloperProvidedBillingListener) it.next()).onDeveloperProvidedBilling(rVar);
            } catch (Exception e11) {
                M8.V.f10099a.k("DeveloperProvidedBilling listener error: " + e11.getMessage(), "OpenIapModule");
            }
        }
        return Ma.D.f10906a;
    }

    private final void Z0(AbstractC1991a.C0380a c0380a, EnumC1074i enumC1074i, int i10) throws IllegalAccessException, InvocationTargetException {
        Object objInvoke = AbstractC1997g.class.getMethod("newBuilder", null).invoke(null, null);
        AbstractC1997g.a.class.getMethod("setBillingProgram", Integer.TYPE).invoke(objInvoke, Integer.valueOf(i10));
        c0380a.getClass().getMethod("enableBillingProgram", AbstractC1997g.class).invoke(c0380a, AbstractC1997g.a.class.getMethod("build", null).invoke(objInvoke, null));
        M8.V.f10099a.a("Billing program enabled without developer listener: " + enumC1074i, "OpenIapModule");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a1(AbstractC1991a abstractC1991a, M8.T t10) {
        C1081f c1081fM0 = M0(this, abstractC1991a, null, false, 6, null);
        if (c1081fM0 == null) {
            return;
        }
        t10.i((String) AbstractC1199u.J0(c1081fM0.h()));
        U0(t10);
        Function1 function1C = c1081fM0.c();
        Ma.q.a aVar = Ma.q.f10928r;
        function1C.c(Ma.q.a(Ma.q.b(Ma.r.a(t10))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b1(C1078c c1078c, AbstractC1991a abstractC1991a, boolean z10) {
        Ma.u uVar;
        synchronized (this.f10316e) {
            try {
                AbstractC1991a abstractC1991a2 = this.f10315d;
                boolean z11 = false;
                boolean zD = N8.j.d(this.f10317f, c1078c.c(), this.f10319h == c1078c, abstractC1991a == null || this.f10315d == abstractC1991a);
                if (zD) {
                    this.f10319h = null;
                    if (!z10) {
                        H1(null);
                    }
                    this.f10321j = O0.e(z10, this.f10333v, c1078c.d(), c1078c.b().a());
                }
                if (abstractC1991a != null && (this.f10317f != c1078c.c() || this.f10315d != abstractC1991a)) {
                    z11 = true;
                }
                AbstractC1991a abstractC1991a3 = (AbstractC1991a) N8.j.a(zD, z10, abstractC1991a2, abstractC1991a, z11);
                if (!zD || z10) {
                    abstractC1991a2 = abstractC1991a3 == null ? null : abstractC1991a3;
                }
                List listI = abstractC1991a2 != null ? this.f10318g.i(abstractC1991a2, new p012ab.a() { // from class: M8.f0
                    @Override // p012ab.a
                    public final Object invoke() {
                        return C1075i0.c1();
                    }
                }) : null;
                if (listI == null) {
                    listI = AbstractC1199u.l();
                }
                uVar = new Ma.u(Boolean.valueOf(zD), abstractC1991a3, listI);
            } catch (Throwable th) {
                throw th;
            }
        }
        boolean zBooleanValue = ((Boolean) uVar.a()).booleanValue();
        AbstractC1991a abstractC1991a4 = (AbstractC1991a) uVar.b();
        Iterator it = ((List) uVar.c()).iterator();
        while (it.hasNext()) {
            ((p012ab.a) it.next()).invoke();
        }
        if (abstractC1991a4 != null) {
            a1(abstractC1991a4, new M8.T.x("Billing connection failed during purchase"));
            abstractC1991a4.c();
        }
        if (zBooleanValue) {
            c1078c.a().Y(Boolean.valueOf(z10));
        } else {
            c1078c.a().Y(Boolean.FALSE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final M8.T c1() {
        return new M8.T.x("Billing connection failed");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d1(AbstractC1991a abstractC1991a, Function1 function1, Object obj, M8.T t10, boolean z10) {
        M8.T tI;
        C1081f c1081fL0 = L0(abstractC1991a, function1, z10);
        if (c1081fL0 == null) {
            return;
        }
        if (t10 != null && (tI = t10.i((String) AbstractC1199u.J0(c1081fL0.h()))) != null) {
            U0(tI);
        }
        c1081fL0.c().c(Ma.q.a(obj));
    }

    static /* synthetic */ void e1(C1075i0 c1075i0, AbstractC1991a abstractC1991a, Function1 function1, Object obj, M8.T t10, boolean z10, int i10, Object obj2) {
        if ((i10 & 8) != 0) {
            t10 = null;
        }
        M8.T t11 = t10;
        if ((i10 & 16) != 0) {
            z10 = false;
        }
        c1075i0.d1(abstractC1991a, function1, obj, t11, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int r1(M8.I i10) {
        int i11 = C1083h.f10496d[i10.ordinal()];
        if (i11 == 1) {
            return 0;
        }
        if (i11 == 2) {
            return 2;
        }
        throw new Ma.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final M8.K s1(Integer num) {
        return (num != null && num.intValue() == 1) ? M8.K.SubscriptionStatusUpdated : M8.K.NoActionNeeded;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final M8.T t1(AbstractC1991a abstractC1991a, Set set, String str, Function1 function1) {
        M8.T xVar;
        synchronized (this.f10316e) {
            try {
                if (this.f10315d != abstractC1991a || !abstractC1991a.e()) {
                    xVar = new M8.T.x("Billing connection ended before the purchase request could start");
                } else if (this.f10332u != null) {
                    xVar = new M8.T.C1048d("Another purchase is already in progress");
                } else {
                    this.f10332u = new C1081f(abstractC1991a, this.f10317f, function1, AbstractC1199u.Y0(set), str, null, null, 96, null);
                    xVar = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return xVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Ma.q u1(AbstractC1991a abstractC1991a, Function1 function1, double d10, Map map, p012ab.a aVar) {
        Ma.q qVarA;
        Object objB;
        synchronized (this.f10316e) {
            try {
                C1081f c1081f = this.f10332u;
                qVarA = null;
                if (this.f10315d == abstractC1991a && abstractC1991a.e()) {
                    if ((c1081f != null ? c1081f.d() : null) == abstractC1991a && c1081f.c() == function1) {
                        this.f10332u = C1081f.b(c1081f, null, 0L, null, null, null, Na.O.t(map), Double.valueOf(d10), 31, null);
                        try {
                            Ma.q.a aVar2 = Ma.q.f10928r;
                            objB = Ma.q.b(aVar.invoke());
                        } catch (Throwable th) {
                            Ma.q.a aVar3 = Ma.q.f10928r;
                            objB = Ma.q.b(Ma.r.a(th));
                        }
                        qVarA = Ma.q.a(objB);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return qVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final N8.a v0(C1075i0 c1075i0) {
        return c1075i0.S0();
    }

    private final N8.c v1(p012ab.a aVar, long j10) {
        return new N8.c(this.f10316e, new C(this), aVar, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final N8.c w1(AbstractC1991a abstractC1991a) {
        N8.c cVarX1;
        synchronized (this.f10316e) {
            cVarX1 = x1(abstractC1991a, this.f10317f);
        }
        return cVarX1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final N8.c x1(final AbstractC1991a abstractC1991a, long j10) {
        return v1(new p012ab.a() { // from class: M8.a0
            @Override // p012ab.a
            public final Object invoke() {
                return C1075i0.y1(abstractC1991a);
            }
        }, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z0(C1994d.a aVar, C1120p c1120p) throws Exception {
        Integer num;
        try {
            M8.V v10 = M8.V.f10099a;
            EnumC1074i enumC1074iA = c1120p.a();
            EnumC1117o enumC1117oC = c1120p.c();
            String strD = c1120p.d();
            boolean z10 = strD == null || p308vc.q.i0(strD);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Applying DeveloperBillingOption: program=");
            sb2.append(enumC1074iA);
            sb2.append(", launchMode=");
            sb2.append(enumC1117oC);
            sb2.append(", uriPresent=");
            sb2.append(!z10);
            v10.a(sb2.toString(), "OpenIapModule");
            int iE0 = E0(c1120p.a());
            EnumC1117o enumC1117oC2 = c1120p.c();
            int i10 = enumC1117oC2 == null ? -1 : C1083h.f10498f[enumC1117oC2.ordinal()];
            if (i10 == -1) {
                num = null;
            } else if (i10 == 1) {
                num = 1;
            } else {
                if (i10 != 2) {
                    if (i10 == 3) {
                        throw new IllegalArgumentException("Cannot use UNSPECIFIED launch mode");
                    }
                    throw new Ma.n();
                }
                num = 2;
            }
            Object objInvoke = p327x3.r.class.getMethod("newBuilder", null).invoke(null, null);
            Class cls = Integer.TYPE;
            x3.r.a.class.getMethod("setBillingProgram", cls).invoke(objInvoke, Integer.valueOf(iE0));
            String strD2 = c1120p.d();
            if (strD2 != null) {
                if (p308vc.q.i0(strD2)) {
                    strD2 = null;
                }
                if (strD2 != null) {
                    x3.r.a.class.getMethod("setLinkUri", Uri.class).invoke(objInvoke, Uri.parse(strD2));
                }
            }
            if (num != null) {
                x3.r.a.class.getMethod("setLaunchMode", cls).invoke(objInvoke, Integer.valueOf(num.intValue()));
            }
            String strB = c1120p.b();
            if (strB != null) {
                if (p308vc.q.i0(strB)) {
                    strB = null;
                }
                if (strB != null) {
                    x3.r.a.class.getMethod("setExternalTransactionToken", String.class).invoke(objInvoke, strB);
                }
            }
            aVar.getClass().getMethod("enableDeveloperBillingOption", p327x3.r.class).invoke(aVar, x3.r.a.class.getMethod("build", null).invoke(objInvoke, null));
            v10.a("✓ DeveloperBillingOption applied successfully", "OpenIapModule");
        } catch (ClassNotFoundException unused) {
            M8.V.f10099a.k("DeveloperBillingOptionParams class not found. Requires Billing Library 8.3.0+", "OpenIapModule");
            throw new M8.T.f(null, 1, null);
        } catch (NoSuchMethodException unused2) {
            M8.V.f10099a.k("DeveloperBillingOption not found. Requires Billing Library 8.3.0+", "OpenIapModule");
            throw new M8.T.f(null, 1, null);
        } catch (Exception e10) {
            M8.V.f10099a.d("Failed to apply DeveloperBillingOption: " + e10.getMessage(), e10, "OpenIapModule");
            throw e10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z1(List list, N8.c cVar) {
        String strC;
        if (this.f10330s.isEmpty()) {
            return;
        }
        final ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC1073h1 interfaceC1073h1 = (InterfaceC1073h1) it.next();
            Pair pairA = null;
            C1101i1 c1101i1 = interfaceC1073h1 instanceof C1101i1 ? (C1101i1) interfaceC1073h1 : null;
            if (c1101i1 != null && p026bb.n.c(c1101i1.o(), Boolean.TRUE) && (strC = c1101i1.c()) != null) {
                pairA = Ma.v.a(c1101i1, strC);
            }
            if (pairA != null) {
                arrayList.add(pairA);
            }
        }
        List<C1101i1> listL = (List) cVar.b(new p012ab.a() { // from class: M8.Z
            @Override // p012ab.a
            public final Object invoke() {
                return C1075i0.A1(arrayList, this);
            }
        });
        if (listL == null) {
            listL = AbstractC1199u.l();
        }
        for (C1101i1 c1101i2 : listL) {
            Iterator it2 = this.f10330s.iterator();
            p026bb.n.f(it2, "iterator(...)");
            while (it2.hasNext()) {
                try {
                    ((OpenIapSubscriptionBillingIssueListener) it2.next()).onSubscriptionBillingIssue(c1101i2);
                } catch (Throwable th) {
                    M8.V.f10099a.d("subscriptionBillingIssue listener threw", th, "OpenIapModule");
                }
            }
        }
    }

    public void E1(OpenIapDeveloperProvidedBillingListener openIapDeveloperProvidedBillingListener) {
        p026bb.n.g(openIapDeveloperProvidedBillingListener, "listener");
        this.f10329r.remove(openIapDeveloperProvidedBillingListener);
    }

    public void F1(OpenIapSubscriptionBillingIssueListener openIapSubscriptionBillingIssueListener) {
        p026bb.n.g(openIapSubscriptionBillingIssueListener, "listener");
        this.f10330s.remove(openIapSubscriptionBillingIssueListener);
    }

    public void G1(OpenIapUserChoiceBillingListener openIapUserChoiceBillingListener) {
        p026bb.n.g(openIapUserChoiceBillingListener, "listener");
        this.f10328q.remove(openIapUserChoiceBillingListener);
    }

    public void J1(Activity activity) {
        this.f10322k = activity != null ? new WeakReference(activity) : null;
    }

    public Object K0(Qa.e eVar) {
        return AbstractC3145i.f(C3134c0.b(), new C1086k(null), eVar);
    }

    public Object K1(Activity activity, Qa.e eVar) {
        return AbstractC3145i.f(C3134c0.b(), new R(activity, null), eVar);
    }

    public Object R0(Qa.e eVar) {
        return AbstractC3145i.f(C3134c0.b(), new C1089n(null), eVar);
    }

    @Override // M8.P0
    public void a(OpenIapPurchaseErrorListener openIapPurchaseErrorListener) {
        p026bb.n.g(openIapPurchaseErrorListener, "listener");
        this.f10327p.remove(openIapPurchaseErrorListener);
    }

    @Override // M8.P0
    public Function2 b() {
        return this.f10334w;
    }

    @Override // M8.P0
    public void c(OpenIapPurchaseErrorListener openIapPurchaseErrorListener) {
        p026bb.n.g(openIapPurchaseErrorListener, "listener");
        this.f10327p.add(openIapPurchaseErrorListener);
    }

    @Override // M8.P0
    public Function2 d() {
        return this.f10337z;
    }

    @Override // M8.P0
    public void e(OpenIapPurchaseUpdateListener openIapPurchaseUpdateListener) {
        p026bb.n.g(openIapPurchaseUpdateListener, "listener");
        this.f10326o.add(openIapPurchaseUpdateListener);
    }

    @Override // M8.P0
    public Function2 f() {
        return this.f10336y;
    }

    public Function2 f1() {
        return this.f10297E;
    }

    @Override // M8.P0
    public Object g(Activity activity, M8.O o10, Qa.e eVar) {
        return AbstractC3145i.f(C3134c0.c(), new B(o10, activity, null), eVar);
    }

    public Function2 g1() {
        return this.f10298F;
    }

    @Override // M8.P0
    public void h(OpenIapPurchaseUpdateListener openIapPurchaseUpdateListener) {
        p026bb.n.g(openIapPurchaseUpdateListener, "listener");
        this.f10326o.remove(openIapPurchaseUpdateListener);
    }

    public Function2 h1() {
        return this.f10299G;
    }

    @Override // M8.P0
    public Object i(Activity activity, C1105k c1105k, Qa.e eVar) {
        return AbstractC3145i.f(C3134c0.c(), new S(c1105k, activity, null), eVar);
    }

    public p012ab.o i1() {
        return this.f10296D;
    }

    @Override // M8.P0
    public Object j(M8.E e10, Qa.e eVar) {
        return AbstractC3145i.f(C3134c0.b(), new C1098w(e10, null), eVar);
    }

    public Function2 j1() {
        return this.f10293A;
    }

    @Override // M8.P0
    public Object k(Activity activity, M8.J j10, Qa.e eVar) {
        return AbstractC3145i.f(C3134c0.c(), new T(j10, activity, null), eVar);
    }

    public Function2 k1() {
        return this.f10294B;
    }

    @Override // M8.P0
    public Object l(EnumC1074i enumC1074i, EnumC1123q enumC1123q, Qa.e eVar) {
        return AbstractC3145i.f(C3134c0.b(), new C1090o(enumC1074i, enumC1123q, null), eVar);
    }

    public Function2 l1() {
        return this.f10295C;
    }

    @Override // M8.P0
    public M8.Q m() {
        return this.f10310R;
    }

    public Function1 m1() {
        return this.f10300H;
    }

    @Override // p327x3.C
    public void n(C1995e c1995e, List list) {
        AbstractC1991a abstractC1991a;
        p026bb.n.g(c1995e, "billingResult");
        synchronized (this.f10316e) {
            abstractC1991a = this.f10315d;
        }
        if (abstractC1991a == null) {
            return;
        }
        B1(abstractC1991a, w1(abstractC1991a), c1995e, list);
    }

    public final Object n1(Qa.e eVar) {
        return AbstractC3145i.f(C3134c0.b(), new C1099x(null), eVar);
    }

    @Override // M8.P0
    public Object o(EnumC1074i enumC1074i, Qa.e eVar) {
        return AbstractC3145i.f(C3134c0.b(), new A(enumC1074i, null), eVar);
    }

    public Function2 o1() {
        return this.f10301I;
    }

    @Override // M8.P0
    public Function1 p() {
        return this.f10335x;
    }

    public Function2 p1() {
        return this.f10302J;
    }

    public Function2 q1() {
        return this.f10303K;
    }

    public void w0(OpenIapDeveloperProvidedBillingListener openIapDeveloperProvidedBillingListener) {
        p026bb.n.g(openIapDeveloperProvidedBillingListener, "listener");
        this.f10329r.add(openIapDeveloperProvidedBillingListener);
    }

    public void x0(OpenIapSubscriptionBillingIssueListener openIapSubscriptionBillingIssueListener) {
        p026bb.n.g(openIapSubscriptionBillingIssueListener, "listener");
        this.f10330s.add(openIapSubscriptionBillingIssueListener);
    }

    public void y0(OpenIapUserChoiceBillingListener openIapUserChoiceBillingListener) {
        p026bb.n.g(openIapUserChoiceBillingListener, "listener");
        this.f10328q.add(openIapUserChoiceBillingListener);
    }

    /* JADX INFO: renamed from: M8.i0$c, reason: case insensitive filesystem */
    private static final class C1078c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f10474a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C1076a f10475b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Set f10476c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final InterfaceC3172w f10477d;

        public C1078c(long j10, C1076a c1076a, Set set, InterfaceC3172w interfaceC3172w) {
            p026bb.n.g(c1076a, "configuration");
            p026bb.n.g(set, "pendingPrograms");
            p026bb.n.g(interfaceC3172w, "completion");
            this.f10474a = j10;
            this.f10475b = c1076a;
            this.f10476c = set;
            this.f10477d = interfaceC3172w;
        }

        public final InterfaceC3172w a() {
            return this.f10477d;
        }

        public final C1076a b() {
            return this.f10475b;
        }

        public final long c() {
            return this.f10474a;
        }

        public final Set d() {
            return this.f10476c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1078c)) {
                return false;
            }
            C1078c c1078c = (C1078c) obj;
            return this.f10474a == c1078c.f10474a && p026bb.n.c(this.f10475b, c1078c.f10475b) && p026bb.n.c(this.f10476c, c1078c.f10476c) && p026bb.n.c(this.f10477d, c1078c.f10477d);
        }

        public int hashCode() {
            return (((((Long.hashCode(this.f10474a) * 31) + this.f10475b.hashCode()) * 31) + this.f10476c.hashCode()) * 31) + this.f10477d.hashCode();
        }

        public String toString() {
            return "ConnectionAttempt(generation=" + this.f10474a + ", configuration=" + this.f10475b + ", pendingPrograms=" + this.f10476c + ", completion=" + this.f10477d + ")";
        }

        public /* synthetic */ C1078c(long j10, C1076a c1076a, Set set, InterfaceC3172w interfaceC3172w, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(j10, c1076a, set, (i10 & 8) != 0 ? AbstractC3176y.b(null, 1, null) : interfaceC3172w);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M8.i0$f, reason: case insensitive filesystem */
    static final class C1081f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AbstractC1991a f10484a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f10485b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Function1 f10486c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Set f10487d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f10488e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Map f10489f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Double f10490g;

        public C1081f(AbstractC1991a abstractC1991a, long j10, Function1 function1, Set set, String str, Map map, Double d10) {
            p026bb.n.g(abstractC1991a, "client");
            p026bb.n.g(function1, "callback");
            p026bb.n.g(set, "requestedSkus");
            p026bb.n.g(map, "selectedBasePlanIdsBySku");
            this.f10484a = abstractC1991a;
            this.f10485b = j10;
            this.f10486c = function1;
            this.f10487d = set;
            this.f10488e = str;
            this.f10489f = map;
            this.f10490g = d10;
        }

        public static /* synthetic */ C1081f b(C1081f c1081f, AbstractC1991a abstractC1991a, long j10, Function1 function1, Set set, String str, Map map, Double d10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                abstractC1991a = c1081f.f10484a;
            }
            if ((i10 & 2) != 0) {
                j10 = c1081f.f10485b;
            }
            if ((i10 & 4) != 0) {
                function1 = c1081f.f10486c;
            }
            if ((i10 & 8) != 0) {
                set = c1081f.f10487d;
            }
            if ((i10 & 16) != 0) {
                str = c1081f.f10488e;
            }
            if ((i10 & 32) != 0) {
                map = c1081f.f10489f;
            }
            if ((i10 & 64) != 0) {
                d10 = c1081f.f10490g;
            }
            Double d11 = d10;
            String str2 = str;
            Function1 function2 = function1;
            return c1081f.a(abstractC1991a, j10, function2, set, str2, map, d11);
        }

        public final C1081f a(AbstractC1991a abstractC1991a, long j10, Function1 function1, Set set, String str, Map map, Double d10) {
            p026bb.n.g(abstractC1991a, "client");
            p026bb.n.g(function1, "callback");
            p026bb.n.g(set, "requestedSkus");
            p026bb.n.g(map, "selectedBasePlanIdsBySku");
            return new C1081f(abstractC1991a, j10, function1, set, str, map, d10);
        }

        public final Function1 c() {
            return this.f10486c;
        }

        public final AbstractC1991a d() {
            return this.f10484a;
        }

        public final long e() {
            return this.f10485b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1081f)) {
                return false;
            }
            C1081f c1081f = (C1081f) obj;
            return p026bb.n.c(this.f10484a, c1081f.f10484a) && this.f10485b == c1081f.f10485b && p026bb.n.c(this.f10486c, c1081f.f10486c) && p026bb.n.c(this.f10487d, c1081f.f10487d) && p026bb.n.c(this.f10488e, c1081f.f10488e) && p026bb.n.c(this.f10489f, c1081f.f10489f) && p026bb.n.c(this.f10490g, c1081f.f10490g);
        }

        public final Double f() {
            return this.f10490g;
        }

        public final String g() {
            return this.f10488e;
        }

        public final Set h() {
            return this.f10487d;
        }

        public int hashCode() {
            int iHashCode = ((((((this.f10484a.hashCode() * 31) + Long.hashCode(this.f10485b)) * 31) + this.f10486c.hashCode()) * 31) + this.f10487d.hashCode()) * 31;
            String str = this.f10488e;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f10489f.hashCode()) * 31;
            Double d10 = this.f10490g;
            return iHashCode2 + (d10 != null ? d10.hashCode() : 0);
        }

        public final Map i() {
            return this.f10489f;
        }

        public String toString() {
            return "PendingPurchaseSnapshot(client=" + this.f10484a + ", generation=" + this.f10485b + ", callback=" + this.f10486c + ", requestedSkus=" + this.f10487d + ", requestedProductType=" + this.f10488e + ", selectedBasePlanIdsBySku=" + this.f10489f + ", launchStartedAtMillis=" + this.f10490g + ")";
        }

        public /* synthetic */ C1081f(AbstractC1991a abstractC1991a, long j10, Function1 function1, Set set, String str, Map map, Double d10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(abstractC1991a, j10, function1, set, str, (i10 & 32) != 0 ? Na.O.i() : map, (i10 & 64) != 0 ? null : d10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC1991a y1(AbstractC1991a abstractC1991a) {
        return abstractC1991a;
    }

    public /* synthetic */ C1075i0(Context context, EnumC1056c enumC1056c, UserChoiceBillingListener userChoiceBillingListener, DeveloperProvidedBillingListener developerProvidedBillingListener, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? EnumC1056c.NONE : enumC1056c, (i10 & 4) != 0 ? null : userChoiceBillingListener, (i10 & 8) != 0 ? null : developerProvidedBillingListener);
    }
}
