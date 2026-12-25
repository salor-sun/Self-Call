package androidx.compose.ui.platform;

import Ac.AbstractC0653e;
import Ac.InterfaceC0652d;
import G.AbstractC0873y;
import G.C0831j1;
import G.InterfaceC0853r0;
import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import androidx.lifecycle.AbstractC1803k;
import androidx.lifecycle.InterfaceC1807o;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import p336xc.AbstractC3149k;
import p336xc.InterfaceC3173w0;

/* JADX INFO: loaded from: classes.dex */
public abstract class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map f22443a = new LinkedHashMap();

    public static final class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ View f22444q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ C0831j1 f22445r;

        a(View view, C0831j1 c0831j1) {
            this.f22444q = view;
            this.f22445r = c0831j1;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            this.f22444q.removeOnAttachStateChangeListener(this);
            this.f22445r.g0();
        }
    }

    public static final class b implements InterfaceC1807o {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ p336xc.N f22446q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ G.M0 f22447r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ C0831j1 f22448s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ p026bb.D f22449t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ View f22450u;

        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f22451a;

            static {
                int[] iArr = new int[AbstractC1803k.a.values().length];
                try {
                    iArr[AbstractC1803k.a.ON_CREATE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AbstractC1803k.a.ON_START.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AbstractC1803k.a.ON_STOP.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[AbstractC1803k.a.ON_DESTROY.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[AbstractC1803k.a.ON_PAUSE.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[AbstractC1803k.a.ON_RESUME.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[AbstractC1803k.a.ON_ANY.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                f22451a = iArr;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.ui.platform.m1$b$b, reason: collision with other inner class name */
        static final class C0310b extends Sa.m implements Function2 {

            /* JADX INFO: renamed from: A, reason: collision with root package name */
            final /* synthetic */ View f22452A;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f22453u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            private /* synthetic */ Object f22454v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ p026bb.D f22455w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            final /* synthetic */ C0831j1 f22456x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            final /* synthetic */ androidx.lifecycle.r f22457y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            final /* synthetic */ b f22458z;

            /* JADX INFO: renamed from: androidx.compose.ui.platform.m1$b$b$a */
            static final class a extends Sa.m implements Function2 {

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                int f22459u;

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                final /* synthetic */ Ac.G f22460v;

                /* JADX INFO: renamed from: w, reason: collision with root package name */
                final /* synthetic */ O0 f22461w;

                /* JADX INFO: renamed from: androidx.compose.ui.platform.m1$b$b$a$a, reason: collision with other inner class name */
                static final class C0311a implements InterfaceC0652d {

                    /* JADX INFO: renamed from: q, reason: collision with root package name */
                    final /* synthetic */ O0 f22462q;

                    C0311a(O0 o10) {
                        this.f22462q = o10;
                    }

                    public final Object a(float f10, Qa.e eVar) {
                        this.f22462q.a(f10);
                        return Ma.D.f10906a;
                    }

                    @Override // Ac.InterfaceC0652d
                    public /* bridge */ /* synthetic */ Object d(Object obj, Qa.e eVar) {
                        return a(((Number) obj).floatValue(), eVar);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                a(Ac.G g10, O0 o10, Qa.e eVar) {
                    super(2, eVar);
                    this.f22460v = g10;
                    this.f22461w = o10;
                }

                @Override // Sa.a
                public final Qa.e m(Object obj, Qa.e eVar) {
                    return new a(this.f22460v, this.f22461w, eVar);
                }

                @Override // Sa.a
                public final Object t(Object obj) {
                    Object objE = Ra.b.e();
                    int i10 = this.f22459u;
                    if (i10 == 0) {
                        Ma.r.b(obj);
                        Ac.G g10 = this.f22460v;
                        C0311a c0311a = new C0311a(this.f22461w);
                        this.f22459u = 1;
                        if (g10.a(c0311a, this) == objE) {
                            return objE;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Ma.r.b(obj);
                    }
                    throw new Ma.g();
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
                public final Object w(p336xc.N n10, Qa.e eVar) {
                    return ((a) m(n10, eVar)).t(Ma.D.f10906a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0310b(p026bb.D d10, C0831j1 c0831j1, androidx.lifecycle.r rVar, b bVar, View view, Qa.e eVar) {
                super(2, eVar);
                this.f22455w = d10;
                this.f22456x = c0831j1;
                this.f22457y = rVar;
                this.f22458z = bVar;
                this.f22452A = view;
            }

            @Override // Sa.a
            public final Qa.e m(Object obj, Qa.e eVar) {
                C0310b c0310b = new C0310b(this.f22455w, this.f22456x, this.f22457y, this.f22458z, this.f22452A, eVar);
                c0310b.f22454v = obj;
                return c0310b;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v0, types: [int] */
            /* JADX WARN: Type inference failed for: r1v1 */
            /* JADX WARN: Type inference failed for: r1v12, types: [xc.w0] */
            /* JADX WARN: Type inference failed for: r1v15 */
            /* JADX WARN: Type inference failed for: r1v16 */
            /* JADX WARN: Type inference failed for: r1v17 */
            /* JADX WARN: Type inference failed for: r1v2, types: [xc.w0] */
            /* JADX WARN: Type inference failed for: r1v4 */
            @Override // Sa.a
            public final Object t(Object obj) throws Throwable {
                Throwable th;
                ?? r10;
                InterfaceC3173w0 interfaceC3173w0D;
                Object objE = Ra.b.e();
                ?? r11 = this.f22453u;
                try {
                    if (r11 == 0) {
                        Ma.r.b(obj);
                        p336xc.N n10 = (p336xc.N) this.f22454v;
                        try {
                            O0 o10 = (O0) this.f22455w.f27317q;
                            if (o10 != null) {
                                Ac.G gE = m1.e(this.f22452A.getContext().getApplicationContext());
                                o10.a(((Number) gE.getValue()).floatValue());
                                interfaceC3173w0D = AbstractC3149k.d(n10, null, null, new a(gE, o10, null), 3, null);
                            } else {
                                interfaceC3173w0D = null;
                            }
                            C0831j1 c0831j1 = this.f22456x;
                            this.f22454v = interfaceC3173w0D;
                            this.f22453u = 1;
                            r11 = interfaceC3173w0D;
                            if (c0831j1.N0(this) == objE) {
                                return objE;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            r10 = 0;
                            if (r10 != 0) {
                                InterfaceC3173w0.a.a(r10, null, 1, null);
                            }
                            this.f22457y.y().d(this.f22458z);
                            throw th;
                        }
                    } else {
                        if (r11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        InterfaceC3173w0 interfaceC3173w0 = (InterfaceC3173w0) this.f22454v;
                        Ma.r.b(obj);
                        r11 = interfaceC3173w0;
                    }
                    if (r11 != 0) {
                        InterfaceC3173w0.a.a(r11, null, 1, null);
                    }
                    this.f22457y.y().d(this.f22458z);
                    return Ma.D.f10906a;
                } catch (Throwable th3) {
                    th = th3;
                    r10 = r11;
                }
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
            public final Object w(p336xc.N n10, Qa.e eVar) {
                return ((C0310b) m(n10, eVar)).t(Ma.D.f10906a);
            }
        }

        b(p336xc.N n10, G.M0 m10, C0831j1 c0831j1, p026bb.D d10, View view) {
            this.f22446q = n10;
            this.f22447r = m10;
            this.f22448s = c0831j1;
            this.f22449t = d10;
            this.f22450u = view;
        }

        @Override // androidx.lifecycle.InterfaceC1807o
        public void j(androidx.lifecycle.r rVar, AbstractC1803k.a aVar) {
            switch (a.f22451a[aVar.ordinal()]) {
                case 1:
                    AbstractC3149k.d(this.f22446q, null, p336xc.P.UNDISPATCHED, new C0310b(this.f22449t, this.f22448s, rVar, this, this.f22450u, null), 1, null);
                    return;
                case 2:
                    G.M0 m10 = this.f22447r;
                    if (m10 != null) {
                        m10.c();
                    }
                    this.f22448s.M0();
                    return;
                case 3:
                    this.f22448s.w0();
                    return;
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    this.f22448s.g0();
                    return;
                case 5:
                case 6:
                case 7:
                    return;
                default:
                    throw new Ma.n();
            }
        }
    }

    static final class c extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        final /* synthetic */ p364zc.g f22463A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        final /* synthetic */ Context f22464B;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f22465u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f22466v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private /* synthetic */ Object f22467w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ ContentResolver f22468x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ Uri f22469y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ d f22470z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(ContentResolver contentResolver, Uri uri, d dVar, p364zc.g gVar, Context context, Qa.e eVar) {
            super(2, eVar);
            this.f22468x = contentResolver;
            this.f22469y = uri;
            this.f22470z = dVar;
            this.f22463A = gVar;
            this.f22464B = context;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            c cVar = new c(this.f22468x, this.f22469y, this.f22470z, this.f22463A, this.f22464B, eVar);
            cVar.f22467w = obj;
            return cVar;
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0054  */
        /* JADX WARN: Code duplicated, block: B:21:0x0055  */
        /* JADX WARN: Code duplicated, block: B:24:0x0060 A[Catch: all -> 0x001b, TRY_LEAVE, TryCatch #0 {all -> 0x001b, blocks: (B:7:0x0016, B:18:0x0048, B:22:0x0058, B:24:0x0060, B:14:0x002d, B:17:0x0042), top: B:31:0x0008 }] */
        /* JADX WARN: Code duplicated, block: B:27:0x0082  */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x007f, code lost:
        
            if (r4.d(r9, r8) == r0) goto L26;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007f -> B:8:0x0019). Please report as a decompilation issue!!! */
        @Override // Sa.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object t(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = Ra.b.e()
                int r1 = r8.f22466v
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L31
                if (r1 == r3) goto L25
                if (r1 != r2) goto L1d
                java.lang.Object r1 = r8.f22465u
                zc.i r1 = (p364zc.i) r1
                java.lang.Object r4 = r8.f22467w
                Ac.d r4 = (Ac.InterfaceC0652d) r4
                Ma.r.b(r9)     // Catch: java.lang.Throwable -> L1b
            L19:
                r9 = r4
                goto L48
            L1b:
                r9 = move-exception
                goto L8c
            L1d:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L25:
                java.lang.Object r1 = r8.f22465u
                zc.i r1 = (p364zc.i) r1
                java.lang.Object r4 = r8.f22467w
                Ac.d r4 = (Ac.InterfaceC0652d) r4
                Ma.r.b(r9)     // Catch: java.lang.Throwable -> L1b
                goto L58
            L31:
                Ma.r.b(r9)
                java.lang.Object r9 = r8.f22467w
                Ac.d r9 = (Ac.InterfaceC0652d) r9
                android.content.ContentResolver r1 = r8.f22468x
                android.net.Uri r4 = r8.f22469y
                r5 = 0
                androidx.compose.ui.platform.m1$d r6 = r8.f22470z
                r1.registerContentObserver(r4, r5, r6)
                zc.g r1 = r8.f22463A     // Catch: java.lang.Throwable -> L1b
                zc.i r1 = r1.iterator()     // Catch: java.lang.Throwable -> L1b
            L48:
                r8.f22467w = r9     // Catch: java.lang.Throwable -> L1b
                r8.f22465u = r1     // Catch: java.lang.Throwable -> L1b
                r8.f22466v = r3     // Catch: java.lang.Throwable -> L1b
                java.lang.Object r4 = r1.a(r8)     // Catch: java.lang.Throwable -> L1b
                if (r4 != r0) goto L55
                goto L81
            L55:
                r7 = r4
                r4 = r9
                r9 = r7
            L58:
                java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L1b
                boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L1b
                if (r9 == 0) goto L82
                r1.next()     // Catch: java.lang.Throwable -> L1b
                android.content.Context r9 = r8.f22464B     // Catch: java.lang.Throwable -> L1b
                android.content.ContentResolver r9 = r9.getContentResolver()     // Catch: java.lang.Throwable -> L1b
                java.lang.String r5 = "animator_duration_scale"
                r6 = 1065353216(0x3f800000, float:1.0)
                float r9 = android.provider.Settings.Global.getFloat(r9, r5, r6)     // Catch: java.lang.Throwable -> L1b
                java.lang.Float r9 = Sa.b.b(r9)     // Catch: java.lang.Throwable -> L1b
                r8.f22467w = r4     // Catch: java.lang.Throwable -> L1b
                r8.f22465u = r1     // Catch: java.lang.Throwable -> L1b
                r8.f22466v = r2     // Catch: java.lang.Throwable -> L1b
                java.lang.Object r9 = r4.d(r9, r8)     // Catch: java.lang.Throwable -> L1b
                if (r9 != r0) goto L19
            L81:
                return r0
            L82:
                android.content.ContentResolver r9 = r8.f22468x
                androidx.compose.ui.platform.m1$d r0 = r8.f22470z
                r9.unregisterContentObserver(r0)
                Ma.D r9 = Ma.D.f10906a
                return r9
            L8c:
                android.content.ContentResolver r0 = r8.f22468x
                androidx.compose.ui.platform.m1$d r1 = r8.f22470z
                r0.unregisterContentObserver(r1)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.m1.c.t(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(InterfaceC0652d interfaceC0652d, Qa.e eVar) {
            return ((c) m(interfaceC0652d, eVar)).t(Ma.D.f10906a);
        }
    }

    public static final class d extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p364zc.g f22471a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(p364zc.g gVar, Handler handler) {
            super(handler);
            this.f22471a = gVar;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z10, Uri uri) {
            this.f22471a.d(Ma.D.f10906a);
        }
    }

    public static final C0831j1 b(View view, Qa.i iVar, AbstractC1803k abstractC1803k) {
        G.M0 m10;
        if (iVar.m(Qa.f.f13808c) == null || iVar.m(InterfaceC0853r0.f5978b) == null) {
            iVar = Q.f22317C.a().R0(iVar);
        }
        InterfaceC0853r0 interfaceC0853r0 = (InterfaceC0853r0) iVar.m(InterfaceC0853r0.f5978b);
        if (interfaceC0853r0 != null) {
            G.M0 m11 = new G.M0(interfaceC0853r0);
            m11.a();
            m10 = m11;
        } else {
            m10 = null;
        }
        p026bb.D d10 = new p026bb.D();
        Qa.i o10 = (T.i) iVar.m(T.i.f16481d);
        if (o10 == null) {
            o10 = new O0();
            d10.f27317q = o10;
        }
        Qa.i iVarR0 = iVar.R0(m10 != null ? m10 : Qa.j.f13810q).R0(o10);
        C0831j1 c0831j1 = new C0831j1(iVarR0);
        c0831j1.w0();
        p336xc.N nA = p336xc.O.a(iVarR0);
        if (abstractC1803k == null) {
            androidx.lifecycle.r rVarA = androidx.lifecycle.W.a(view);
            abstractC1803k = rVarA != null ? rVarA.y() : null;
        }
        if (abstractC1803k != null) {
            view.addOnAttachStateChangeListener(new a(view, c0831j1));
            abstractC1803k.a(new b(nA, m10, c0831j1, d10, view));
            return c0831j1;
        }
        p156l0.a.c("ViewTreeLifecycleOwner not found from " + view);
        throw new Ma.g();
    }

    public static /* synthetic */ C0831j1 c(View view, Qa.i iVar, AbstractC1803k abstractC1803k, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            iVar = Qa.j.f13810q;
        }
        if ((i10 & 2) != 0) {
            abstractC1803k = null;
        }
        return b(view, iVar, abstractC1803k);
    }

    public static final AbstractC0873y d(View view) {
        AbstractC0873y abstractC0873yF = f(view);
        if (abstractC0873yF != null) {
            return abstractC0873yF;
        }
        Object parent = view.getParent();
        while (abstractC0873yF == null && (parent instanceof View)) {
            View view2 = (View) parent;
            abstractC0873yF = f(view2);
            parent = view2.getParent();
        }
        return abstractC0873yF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ac.G e(Context context) {
        Ac.G g10;
        Map map = f22443a;
        synchronized (map) {
            try {
                Object objQ = map.get(context);
                if (objQ == null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                    p364zc.g gVarB = p364zc.j.b(-1, null, null, 6, null);
                    objQ = AbstractC0653e.q(AbstractC0653e.k(new c(contentResolver, uriFor, new d(gVarB, p016b1.f.a(Looper.getMainLooper())), gVarB, context, null)), p336xc.O.b(), Ac.C.a.b(Ac.C.f665a, 0L, 0L, 3, null), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                    map.put(context, objQ);
                }
                g10 = (Ac.G) objQ;
            } catch (Throwable th) {
                throw th;
            }
        }
        return g10;
    }

    public static final AbstractC0873y f(View view) {
        Object tag = view.getTag(T.j.f16489G);
        if (tag instanceof AbstractC0873y) {
            return (AbstractC0873y) tag;
        }
        return null;
    }

    private static final View g(View view) {
        Object parent = view.getParent();
        while (parent instanceof View) {
            View view2 = (View) parent;
            if (view2.getId() == 16908290) {
                break;
            }
            parent = view2.getParent();
            view = view2;
        }
        return view;
    }

    public static final C0831j1 h(View view) {
        if (!view.isAttachedToWindow()) {
            p156l0.a.b("Cannot locate windowRecomposer; View " + view + " is not attached to a window");
        }
        View viewG = g(view);
        AbstractC0873y abstractC0873yF = f(viewG);
        if (abstractC0873yF == null) {
            return l1.f22436a.a(viewG);
        }
        if (abstractC0873yF instanceof C0831j1) {
            return (C0831j1) abstractC0873yF;
        }
        throw new IllegalStateException("root viewTreeParentCompositionContext is not a Recomposer");
    }

    public static final void i(View view, AbstractC0873y abstractC0873y) {
        view.setTag(T.j.f16489G, abstractC0873y);
    }
}
