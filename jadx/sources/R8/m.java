package R8;

import L9.y;
import Ma.D;
import Na.AbstractC1199u;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.AbstractC1810s;
import com.facebook.react.A;
import com.facebook.react.AbstractActivityC2084q;
import com.facebook.react.C2087u;
import com.facebook.react.C2146y;
import com.facebook.react.I;
import com.facebook.react.InterfaceC2147z;
import com.facebook.react.O;
import com.facebook.react.Z;
import com.facebook.react.bridge.ReactContext;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.E;
import p225q.C2856a;
import p336xc.AbstractC3149k;
import p336xc.AbstractC3176y;
import p336xc.C3134c0;
import p336xc.InterfaceC3172w;
import p336xc.N;
import p336xc.P;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends C2087u {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f15498r = new a(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f15499s = E.b(C2087u.class).A();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AbstractActivityC2084q f15500f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f15501g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private C2087u f15502h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f15503i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f15504j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final C2856a f15505k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Lazy f15506l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Lazy f15507m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Lazy f15508n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final InterfaceC3172w f15509o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Gc.a f15510p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Lazy f15511q;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static final class b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Qa.e f15512q;

        b(Qa.e eVar) {
            this.f15512q = eVar;
        }

        @Override // java.lang.Runnable
        public final void run() throws T9.g {
            y yVar = y.f8652a;
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                Qa.e eVar = this.f15512q;
                Ma.q.a aVar = Ma.q.f10928r;
                eVar.H(Ma.q.b(D.f10906a));
            } else {
                String name = Thread.currentThread().getName();
                p026bb.n.f(name, "getName(...)");
                String name2 = Looper.getMainLooper().getThread().getName();
                p026bb.n.f(name2, "getName(...)");
                throw new T9.g(name, name2);
            }
        }
    }

    static final class c extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f15513u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f15514v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f15515w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private /* synthetic */ Object f15516x;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ Function2 f15518z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Function2 function2, Qa.e eVar) {
            super(2, eVar);
            this.f15518z = function2;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            c cVar = m.this.new c(this.f15518z, eVar);
            cVar.f15516x = obj;
            return cVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws Throwable {
            N n10;
            Gc.a aVar;
            Function2 function2;
            Gc.a aVar2;
            Throwable th;
            Object objE = Ra.b.e();
            int i10 = this.f15515w;
            try {
                if (i10 == 0) {
                    Ma.r.b(obj);
                    n10 = (N) this.f15516x;
                    aVar = m.this.f15510p;
                    function2 = this.f15518z;
                    this.f15516x = n10;
                    this.f15513u = aVar;
                    this.f15514v = function2;
                    this.f15515w = 1;
                    if (aVar.c(null, this) != objE) {
                    }
                    return objE;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar2 = (Gc.a) this.f15516x;
                    try {
                        Ma.r.b(obj);
                        D d10 = D.f10906a;
                        aVar2.e(null);
                        return D.f10906a;
                    } catch (Throwable th2) {
                        th = th2;
                        aVar2.e(null);
                        throw th;
                    }
                }
                function2 = (Function2) this.f15514v;
                Gc.a aVar3 = (Gc.a) this.f15513u;
                n10 = (N) this.f15516x;
                Ma.r.b(obj);
                aVar = aVar3;
                this.f15516x = aVar;
                this.f15513u = null;
                this.f15514v = null;
                this.f15515w = 2;
                if (function2.w(n10, this) != objE) {
                    aVar2 = aVar;
                    D d11 = D.f10906a;
                    aVar2.e(null);
                    return D.f10906a;
                }
                return objE;
            } catch (Throwable th3) {
                aVar2 = aVar;
                th = th3;
                aVar2.e(null);
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((c) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class d extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f15519u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ String f15521w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, Qa.e eVar) {
            super(2, eVar);
            this.f15521w = str;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return m.this.new d(this.f15521w, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f15519u;
            if (i10 == 0) {
                Ma.r.b(obj);
                m mVar = m.this;
                String str = this.f15521w;
                this.f15519u = 1;
                if (mVar.H(str, true, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
            }
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((d) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class e extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f15522t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f15523u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f15525w;

        e(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f15523u = obj;
            this.f15525w |= Integer.MIN_VALUE;
            return m.this.H(null, false, this);
        }
    }

    static final class f extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f15526u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ int f15528w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ int f15529x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ Intent f15530y;

        public static final class a implements A {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ m f15531a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f15532b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f15533c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Intent f15534d;

            a(m mVar, int i10, int i11, Intent intent) {
                this.f15531a = mVar;
                this.f15532b = i10;
                this.f15533c = i11;
                this.f15534d = intent;
            }

            @Override // com.facebook.react.A
            public void a(ReactContext reactContext) {
                p026bb.n.g(reactContext, "context");
                this.f15531a.A().getReactInstanceManager().p0(this);
                this.f15531a.A().onActivityResult(this.f15532b, this.f15533c, this.f15534d);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(int i10, int i11, Intent intent, Qa.e eVar) {
            super(2, eVar);
            this.f15528w = i10;
            this.f15529x = i11;
            this.f15530y = intent;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return m.this.new f(this.f15528w, this.f15529x, this.f15530y, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f15526u;
            if (i10 == 0) {
                Ma.r.b(obj);
                InterfaceC3172w interfaceC3172w = m.this.f15509o;
                this.f15526u = 1;
                if (interfaceC3172w.v0(this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
            }
            if (Fa.a.f5552a.a() || m.this.A().getReactInstanceManager().D() != null) {
                m.this.A().onActivityResult(this.f15528w, this.f15529x, this.f15530y);
                return D.f10906a;
            }
            m.this.A().getReactInstanceManager().s(new a(m.this, this.f15528w, this.f15529x, this.f15530y));
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((f) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class g extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f15535u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Configuration f15537w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Configuration configuration, Qa.e eVar) {
            super(2, eVar);
            this.f15537w = configuration;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return m.this.new g(this.f15537w, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f15535u;
            if (i10 == 0) {
                Ma.r.b(obj);
                InterfaceC3172w interfaceC3172w = m.this.f15509o;
                this.f15535u = 1;
                if (interfaceC3172w.v0(this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
            }
            m.this.A().onConfigurationChanged(this.f15537w);
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((g) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class h extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f15538u;

        public static final class a extends C2146y {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ m f15540j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Bundle bundle, m mVar, Activity activity, O o10, String str, boolean z10) {
                super(activity, o10, str, bundle, z10);
                this.f15540j = mVar;
            }

            @Override // com.facebook.react.C2146y
            protected Z b() {
                Z zCreateRootView = this.f15540j.createRootView();
                return zCreateRootView == null ? super.b() : zCreateRootView;
            }
        }

        h(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return m.this.new h(eVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x00c7, code lost:
        
            if (r12.H(r1, false, r11) == r0) goto L26;
         */
        @Override // Sa.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object t(java.lang.Object r12) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException {
            /*
                Method dump skipped, instruction units count: 205
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: R8.m.h.t(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((h) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class i extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f15541u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f15542v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f15543w;

        i(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return m.this.new i(eVar);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x006c A[Catch: all -> 0x001b, LOOP:0: B:22:0x0066->B:24:0x006c, LOOP_END, TryCatch #0 {all -> 0x001b, blocks: (B:7:0x0017, B:21:0x005e, B:22:0x0066, B:24:0x006c, B:25:0x007a), top: B:32:0x0017 }] */
        @Override // Sa.a
        public final Object t(Object obj) throws Throwable {
            Gc.a aVar;
            m mVar;
            Gc.a aVar2;
            Throwable th;
            m mVar2;
            Iterator it;
            Object objE = Ra.b.e();
            int i10 = this.f15543w;
            try {
                if (i10 == 0) {
                    Ma.r.b(obj);
                    aVar = m.this.f15510p;
                    mVar = m.this;
                    this.f15541u = aVar;
                    this.f15542v = mVar;
                    this.f15543w = 1;
                    if (aVar.c(null, this) != objE) {
                    }
                    return objE;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mVar2 = (m) this.f15542v;
                    aVar2 = (Gc.a) this.f15541u;
                    try {
                        Ma.r.b(obj);
                        it = mVar2.f15503i.iterator();
                        while (it.hasNext()) {
                            ((p067e9.i) it.next()).b(mVar2.f15500f);
                        }
                        m.p(mVar2);
                        mVar2.A().onDestroy();
                        D d10 = D.f10906a;
                        aVar2.e(null);
                        return D.f10906a;
                    } catch (Throwable th2) {
                        th = th2;
                        aVar2.e(null);
                        throw th;
                    }
                }
                mVar = (m) this.f15542v;
                Gc.a aVar3 = (Gc.a) this.f15541u;
                Ma.r.b(obj);
                aVar = aVar3;
                InterfaceC3172w interfaceC3172w = mVar.f15509o;
                this.f15541u = aVar;
                this.f15542v = mVar;
                this.f15543w = 2;
                if (interfaceC3172w.v0(this) != objE) {
                    mVar2 = mVar;
                    aVar2 = aVar;
                    it = mVar2.f15503i.iterator();
                    while (it.hasNext()) {
                        ((p067e9.i) it.next()).b(mVar2.f15500f);
                    }
                    m.p(mVar2);
                    mVar2.A().onDestroy();
                    D d11 = D.f10906a;
                    aVar2.e(null);
                    return D.f10906a;
                }
                return objE;
            } catch (Throwable th3) {
                aVar2 = aVar;
                th = th3;
                aVar2.e(null);
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((i) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class j extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f15545u;

        j(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return m.this.new j(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f15545u;
            if (i10 == 0) {
                Ma.r.b(obj);
                InterfaceC3172w interfaceC3172w = m.this.f15509o;
                this.f15545u = 1;
                if (interfaceC3172w.v0(this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
            }
            List list = m.this.f15503i;
            m mVar = m.this;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((p067e9.i) it.next()).f(mVar.f15500f);
            }
            m.p(m.this);
            m.this.A().onPause();
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((j) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class k extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f15547u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ int f15549w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ String[] f15550x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ int[] f15551y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(int i10, String[] strArr, int[] iArr, Qa.e eVar) {
            super(2, eVar);
            this.f15549w = i10;
            this.f15550x = strArr;
            this.f15551y = iArr;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return m.this.new k(this.f15549w, this.f15550x, this.f15551y, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f15547u;
            if (i10 == 0) {
                Ma.r.b(obj);
                InterfaceC3172w interfaceC3172w = m.this.f15509o;
                this.f15547u = 1;
                if (interfaceC3172w.v0(this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
            }
            m.this.A().onRequestPermissionsResult(this.f15549w, this.f15550x, this.f15551y);
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((k) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class l extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f15552u;

        l(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return m.this.new l(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f15552u;
            if (i10 == 0) {
                Ma.r.b(obj);
                InterfaceC3172w interfaceC3172w = m.this.f15509o;
                this.f15552u = 1;
                if (interfaceC3172w.v0(this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
            }
            m.this.A().onResume();
            List list = m.this.f15503i;
            m mVar = m.this;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((p067e9.i) it.next()).c(mVar.f15500f);
            }
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((l) m(n10, eVar)).t(D.f10906a);
        }
    }

    /* JADX INFO: renamed from: R8.m$m, reason: collision with other inner class name */
    static final class C0215m extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f15554u;

        C0215m(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return m.this.new C0215m(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f15554u;
            if (i10 == 0) {
                Ma.r.b(obj);
                InterfaceC3172w interfaceC3172w = m.this.f15509o;
                this.f15554u = 1;
                if (interfaceC3172w.v0(this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
            }
            List list = m.this.f15503i;
            m mVar = m.this;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((p067e9.i) it.next()).onUserLeaveHint(mVar.f15500f);
            }
            m.this.A().onUserLeaveHint();
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((C0215m) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class n extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f15556u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ boolean f15558w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(boolean z10, Qa.e eVar) {
            super(2, eVar);
            this.f15558w = z10;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return m.this.new n(this.f15558w, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f15556u;
            if (i10 == 0) {
                Ma.r.b(obj);
                InterfaceC3172w interfaceC3172w = m.this.f15509o;
                this.f15556u = 1;
                if (interfaceC3172w.v0(this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
            }
            m.this.A().onWindowFocusChanged(this.f15558w);
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((n) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class o extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f15559u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ String[] f15561w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ int f15562x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ Z5.g f15563y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(String[] strArr, int i10, Z5.g gVar, Qa.e eVar) {
            super(2, eVar);
            this.f15561w = strArr;
            this.f15562x = i10;
            this.f15563y = gVar;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return m.this.new o(this.f15561w, this.f15562x, this.f15563y, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f15559u;
            if (i10 == 0) {
                Ma.r.b(obj);
                InterfaceC3172w interfaceC3172w = m.this.f15509o;
                this.f15559u = 1;
                if (interfaceC3172w.v0(this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
            }
            m.this.A().requestPermissions(this.f15561w, this.f15562x, this.f15563y);
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((o) m(n10, eVar)).t(D.f10906a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(AbstractActivityC2084q abstractActivityC2084q, boolean z10, C2087u c2087u) {
        super(abstractActivityC2084q, (String) null);
        p026bb.n.g(abstractActivityC2084q, "activity");
        p026bb.n.g(c2087u, "delegate");
        this.f15500f = abstractActivityC2084q;
        this.f15501g = z10;
        this.f15502h = c2087u;
        List listA = R8.c.f15478b.a();
        ArrayList arrayList = new ArrayList();
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            List listB = ((p067e9.g) it.next()).b(this.f15500f);
            p026bb.n.f(listB, "createReactActivityLifecycleListeners(...)");
            AbstractC1199u.B(arrayList, listB);
        }
        this.f15503i = arrayList;
        List listA2 = R8.c.f15478b.a();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = listA2.iterator();
        while (it2.hasNext()) {
            List listD = ((p067e9.g) it2.next()).d(this.f15500f);
            p026bb.n.f(listD, "createReactActivityHandlers(...)");
            AbstractC1199u.B(arrayList2, listD);
        }
        this.f15504j = arrayList2;
        this.f15505k = new C2856a();
        this.f15506l = Ma.j.b(new p012ab.a() { // from class: R8.h
            @Override // p012ab.a
            public final Object invoke() {
                return m.m(this.f15494q);
            }
        });
        this.f15507m = Ma.j.b(new p012ab.a() { // from class: R8.i
            @Override // p012ab.a
            public final Object invoke() {
                return m.l(this.f15495q);
            }
        });
        this.f15508n = Ma.j.b(new p012ab.a() { // from class: R8.j
            @Override // p012ab.a
            public final Object invoke() {
                m.i(this.f15496q);
                return null;
            }
        });
        this.f15509o = AbstractC3176y.b(null, 1, null);
        this.f15510p = Gc.g.b(false, 1, null);
        this.f15511q = Ma.j.b(new p012ab.a() { // from class: R8.k
            @Override // p012ab.a
            public final Object invoke() {
                return m.u();
            }
        });
    }

    private final InterfaceC2147z B() {
        return (InterfaceC2147z) this.f15507m.getValue();
    }

    private final O C() {
        return (O) this.f15506l.getValue();
    }

    private final Object D(String str) throws NoSuchMethodException {
        Method declaredMethod = (Method) this.f15505k.get(str);
        if (declaredMethod == null) {
            declaredMethod = C2087u.class.getDeclaredMethod(str, null);
            declaredMethod.setAccessible(true);
            this.f15505k.put(str, declaredMethod);
        }
        p026bb.n.d(declaredMethod);
        return declaredMethod.invoke(this.f15502h, null);
    }

    private final void F(P p10, Function2 function2) {
        AbstractC3149k.d(AbstractC1810s.a(this.f15500f), null, p10, new c(function2, null), 1, null);
    }

    static /* synthetic */ void G(m mVar, P p10, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            p10 = P.DEFAULT;
        }
        mVar.F(p10, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object H(String str, boolean z10, Qa.e eVar) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException {
        e eVar2;
        if (eVar instanceof e) {
            eVar2 = (e) eVar;
            int i10 = eVar2.f15525w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar2.f15525w = i10 - Integer.MIN_VALUE;
            } else {
                eVar2 = new e(eVar);
            }
        } else {
            eVar2 = new e(eVar);
        }
        Object obj = eVar2.f15523u;
        Object objE = Ra.b.e();
        int i11 = eVar2.f15525w;
        if (i11 == 0) {
            Ma.r.b(obj);
            ViewGroup viewGroup = (ViewGroup) p294uc.l.C(p294uc.l.K(AbstractC1199u.Z(this.f15504j), new Function1() { // from class: R8.g
                @Override // kotlin.jvm.functions.Function1
                public final Object c(Object obj2) {
                    m mVar = this.f15493q;
                    android.support.v4.media.session.b.a(obj2);
                    return m.I(mVar, null);
                }
            }));
            if (viewGroup != null) {
                Field declaredField = C2087u.class.getDeclaredField("e");
                declaredField.setAccessible(true);
                Object obj2 = declaredField.get(this.f15502h);
                p026bb.n.e(obj2, "null cannot be cast to non-null type com.facebook.react.ReactDelegate");
                C2146y c2146y = (C2146y) obj2;
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                c2146y.g(str);
                Z zF = c2146y.f();
                ViewParent parent = zF != null ? zF.getParent() : null;
                ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup2 != null) {
                    viewGroup2.removeView(zF);
                }
                viewGroup.addView(zF, -1);
                this.f15500f.setContentView(viewGroup);
                Iterator it = this.f15503i.iterator();
                while (it.hasNext()) {
                    ((p067e9.i) it.next()).d(this.f15500f);
                }
                return D.f10906a;
            }
            if (!z10) {
                E("loadApp", new Class[]{String.class}, new String[]{str});
                Iterator it2 = this.f15503i.iterator();
                while (it2.hasNext()) {
                    ((p067e9.i) it2.next()).d(this.f15500f);
                }
                return D.f10906a;
            }
            z();
            eVar2.f15522t = str;
            eVar2.f15525w = 1;
            if (v(null, eVar2) == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) eVar2.f15522t;
            Ma.r.b(obj);
        }
        E("loadApp", new Class[]{String.class}, new String[]{str});
        Iterator it3 = this.f15503i.iterator();
        while (it3.hasNext()) {
            ((p067e9.i) it3.next()).d(this.f15500f);
        }
        return D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ViewGroup I(m mVar, p067e9.h hVar) {
        return hVar.b(mVar.f15500f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C2087u J(m mVar, p067e9.h hVar) {
        return hVar.a(mVar.f15500f, mVar);
    }

    public static /* synthetic */ e9.h.a g(m mVar, p067e9.h hVar) {
        x(mVar, hVar);
        return null;
    }

    public static /* synthetic */ e9.h.a i(m mVar) {
        w(mVar);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2147z l(m mVar) {
        return mVar.f15502h.getReactHost();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final O m(m mVar) {
        return (O) mVar.D("getReactNativeHost");
    }

    public static final /* synthetic */ e9.h.a p(m mVar) {
        mVar.z();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final N u() {
        return p336xc.O.a(C3134c0.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object v(e9.h.a aVar, Qa.e eVar) throws Throwable {
        if (aVar == null) {
            return D.f10906a;
        }
        Qa.k kVar = new Qa.k(Ra.b.c(eVar));
        aVar.a(new b(kVar));
        Object objC = kVar.c();
        if (objC == Ra.b.e()) {
            Sa.h.c(eVar);
        }
        return objC == Ra.b.e() ? objC : D.f10906a;
    }

    private static final e9.h.a w(final m mVar) {
        android.support.v4.media.session.b.a(p294uc.l.C(p294uc.l.K(AbstractC1199u.Z(mVar.f15504j), new Function1() { // from class: R8.l
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                m mVar2 = this.f15497q;
                android.support.v4.media.session.b.a(obj);
                m.g(mVar2, null);
                return null;
            }
        })));
        return null;
    }

    private static final e9.h.a x(m mVar, p067e9.h hVar) {
        hVar.c(mVar.f15500f, mVar.getReactNativeHost());
        return null;
    }

    private final N y() {
        return (N) this.f15511q.getValue();
    }

    private final e9.h.a z() {
        android.support.v4.media.session.b.a(this.f15508n.getValue());
        return null;
    }

    public final C2087u A() {
        return this.f15502h;
    }

    public final Object E(String str, Class[] clsArr, Object[] objArr) throws NoSuchMethodException {
        p026bb.n.g(str, "name");
        p026bb.n.g(clsArr, "argTypes");
        p026bb.n.g(objArr, "args");
        Method declaredMethod = (Method) this.f15505k.get(str);
        if (declaredMethod == null) {
            declaredMethod = C2087u.class.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            declaredMethod.setAccessible(true);
            this.f15505k.put(str, declaredMethod);
        }
        p026bb.n.d(declaredMethod);
        return declaredMethod.invoke(this.f15502h, Arrays.copyOf(objArr, objArr.length));
    }

    @Override // com.facebook.react.C2087u
    protected Bundle composeLaunchOptions() {
        return (Bundle) D("composeLaunchOptions");
    }

    @Override // com.facebook.react.C2087u
    protected Z createRootView() {
        return (Z) D("createRootView");
    }

    @Override // com.facebook.react.C2087u
    protected Context getContext() {
        return (Context) D("getContext");
    }

    @Override // com.facebook.react.C2087u
    protected Bundle getLaunchOptions() {
        return (Bundle) D("getLaunchOptions");
    }

    @Override // com.facebook.react.C2087u
    public String getMainComponentName() {
        return this.f15502h.getMainComponentName();
    }

    @Override // com.facebook.react.C2087u
    protected Activity getPlainActivity() {
        return (Activity) D("getPlainActivity");
    }

    @Override // com.facebook.react.C2087u
    protected C2146y getReactDelegate() {
        return (C2146y) D("getReactDelegate");
    }

    @Override // com.facebook.react.C2087u
    public InterfaceC2147z getReactHost() {
        return B();
    }

    @Override // com.facebook.react.C2087u
    public I getReactInstanceManager() {
        I reactInstanceManager = this.f15502h.getReactInstanceManager();
        p026bb.n.f(reactInstanceManager, "getReactInstanceManager(...)");
        return reactInstanceManager;
    }

    @Override // com.facebook.react.C2087u
    protected O getReactNativeHost() {
        return C();
    }

    @Override // com.facebook.react.C2087u
    protected boolean isFabricEnabled() {
        return ((Boolean) D("isFabricEnabled")).booleanValue();
    }

    @Override // com.facebook.react.C2087u
    protected boolean isWideColorGamutEnabled() {
        return ((Boolean) D("isWideColorGamutEnabled")).booleanValue();
    }

    @Override // com.facebook.react.C2087u
    protected void loadApp(String str) {
        F(P.UNDISPATCHED, new d(str, null));
    }

    @Override // com.facebook.react.C2087u
    public void onActivityResult(int i10, int i11, Intent intent) {
        G(this, null, new f(i10, i11, intent, null), 1, null);
    }

    @Override // com.facebook.react.C2087u
    public boolean onBackPressed() {
        boolean z10;
        if (!this.f15509o.o()) {
            return false;
        }
        List list = this.f15503i;
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Boolean.valueOf(((p067e9.i) it.next()).e()));
        }
        Iterator it2 = arrayList.iterator();
        loop1: while (true) {
            z10 = false;
            while (true) {
                if (!it2.hasNext()) {
                    break loop1;
                }
                boolean zBooleanValue = ((Boolean) it2.next()).booleanValue();
                if (z10 || zBooleanValue) {
                    z10 = true;
                }
            }
        }
        return z10 || this.f15502h.onBackPressed();
    }

    @Override // com.facebook.react.C2087u
    public void onConfigurationChanged(Configuration configuration) {
        p026bb.n.g(configuration, "newConfig");
        G(this, null, new g(configuration, null), 1, null);
    }

    @Override // com.facebook.react.C2087u
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException {
        C2087u c2087u = (C2087u) p294uc.l.C(p294uc.l.K(AbstractC1199u.Z(this.f15504j), new Function1() { // from class: R8.f
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                m mVar = this.f15492q;
                android.support.v4.media.session.b.a(obj);
                return m.J(mVar, null);
            }
        }));
        if (c2087u == null || p026bb.n.c(c2087u, this)) {
            F(P.UNDISPATCHED, new h(null));
        } else {
            Field declaredField = AbstractActivityC2084q.class.getDeclaredField("T");
            declaredField.setAccessible(true);
            Field declaredField2 = Field.class.getDeclaredField("accessFlags");
            declaredField2.setAccessible(true);
            declaredField2.setInt(declaredField, declaredField.getModifiers() & (-17));
            declaredField.set(this.f15500f, c2087u);
            this.f15502h = c2087u;
            c2087u.onCreate(bundle);
        }
        Iterator it = this.f15503i.iterator();
        while (it.hasNext()) {
            ((p067e9.i) it.next()).a(this.f15500f, bundle);
        }
    }

    @Override // com.facebook.react.C2087u
    public void onDestroy() {
        AbstractC3149k.d(y(), null, null, new i(null), 3, null);
    }

    @Override // com.facebook.react.C2087u
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        boolean z10;
        p026bb.n.g(keyEvent, "event");
        if (!this.f15509o.o()) {
            return false;
        }
        List list = this.f15504j;
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(list, 10));
        Iterator it = list.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
        Iterator it2 = arrayList.iterator();
        loop0: while (true) {
            z10 = false;
            while (true) {
                if (!it2.hasNext()) {
                    break loop0;
                }
                boolean zBooleanValue = ((Boolean) it2.next()).booleanValue();
                if (z10 || zBooleanValue) {
                    z10 = true;
                }
            }
        }
        return z10 || this.f15502h.onKeyDown(i10, keyEvent);
    }

    @Override // com.facebook.react.C2087u
    public boolean onKeyLongPress(int i10, KeyEvent keyEvent) {
        boolean z10;
        p026bb.n.g(keyEvent, "event");
        if (!this.f15509o.o()) {
            return false;
        }
        List list = this.f15504j;
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(list, 10));
        Iterator it = list.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
        Iterator it2 = arrayList.iterator();
        loop0: while (true) {
            z10 = false;
            while (true) {
                if (!it2.hasNext()) {
                    break loop0;
                }
                boolean zBooleanValue = ((Boolean) it2.next()).booleanValue();
                if (z10 || zBooleanValue) {
                    z10 = true;
                }
            }
        }
        return z10 || this.f15502h.onKeyLongPress(i10, keyEvent);
    }

    @Override // com.facebook.react.C2087u
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        boolean z10;
        p026bb.n.g(keyEvent, "event");
        if (!this.f15509o.o()) {
            return false;
        }
        List list = this.f15504j;
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(list, 10));
        Iterator it = list.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
        Iterator it2 = arrayList.iterator();
        loop0: while (true) {
            z10 = false;
            while (true) {
                if (!it2.hasNext()) {
                    break loop0;
                }
                boolean zBooleanValue = ((Boolean) it2.next()).booleanValue();
                if (z10 || zBooleanValue) {
                    z10 = true;
                }
            }
        }
        return z10 || this.f15502h.onKeyUp(i10, keyEvent);
    }

    @Override // com.facebook.react.C2087u
    public boolean onNewIntent(Intent intent) {
        boolean z10;
        if (!this.f15509o.o()) {
            return false;
        }
        List list = this.f15503i;
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Boolean.valueOf(((p067e9.i) it.next()).onNewIntent(intent)));
        }
        Iterator it2 = arrayList.iterator();
        loop1: while (true) {
            z10 = false;
            while (true) {
                if (!it2.hasNext()) {
                    break loop1;
                }
                boolean zBooleanValue = ((Boolean) it2.next()).booleanValue();
                if (z10 || zBooleanValue) {
                    z10 = true;
                }
            }
        }
        return z10 || this.f15502h.onNewIntent(intent);
    }

    @Override // com.facebook.react.C2087u
    public void onPause() {
        G(this, null, new j(null), 1, null);
    }

    @Override // com.facebook.react.C2087u
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        p026bb.n.g(strArr, "permissions");
        p026bb.n.g(iArr, "grantResults");
        G(this, null, new k(i10, strArr, iArr, null), 1, null);
    }

    @Override // com.facebook.react.C2087u
    public void onResume() {
        G(this, null, new l(null), 1, null);
    }

    @Override // com.facebook.react.C2087u
    public void onUserLeaveHint() {
        G(this, null, new C0215m(null), 1, null);
    }

    @Override // com.facebook.react.C2087u
    public void onWindowFocusChanged(boolean z10) {
        G(this, null, new n(z10, null), 1, null);
    }

    @Override // com.facebook.react.C2087u
    public void requestPermissions(String[] strArr, int i10, Z5.g gVar) {
        p026bb.n.g(strArr, "permissions");
        G(this, null, new o(strArr, i10, gVar, null), 1, null);
    }
}
