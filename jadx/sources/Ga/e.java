package Ga;

import Ma.D;
import Ma.r;
import Sa.m;
import U9.j;
import U9.l;
import U9.s;
import com.swmansion.reanimated.BuildConfig;
import expo.modules.splashscreen.SplashScreenOptions;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p026bb.E;
import p026bb.n;
import p039ca.C1967b;
import p039ca.C1969d;
import p039ca.P;
import p039ca.X;
import p039ca.Y;
import p039ca.a0;
import p336xc.AbstractC3149k;
import p336xc.InterfaceC3173w0;
import p336xc.N;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\t\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\b¨\u0006\n"}, d2 = {"LGa/e;", "LW9/c;", "<init>", "()V", "LW9/e;", "d", "()LW9/e;", "", "Z", "userControlledAutoHideEnabled", "expo-splash-screen_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class e extends W9.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean userControlledAutoHideEnabled;

    static final class a extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f6415u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ SplashScreenOptions f6416v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(SplashScreenOptions splashScreenOptions, Qa.e eVar) {
            super(2, eVar);
            this.f6416v = splashScreenOptions;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return new a(this.f6416v, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Ra.b.e();
            if (this.f6415u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            Ga.d.f6408a.m(this.f6416v);
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((a) m(n10, eVar)).t(D.f10906a);
        }
    }

    public static final class b implements Function1 {
        public b() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            e.this.userControlledAutoHideEnabled = true;
            Ga.d.f6408a.l(true);
            return Boolean.TRUE;
        }
    }

    public static final class c implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            Ga.d.f6408a.l(true);
            return D.f10906a;
        }
    }

    public static final class d implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            Ga.d.f6408a.j();
            return D.f10906a;
        }
    }

    /* JADX INFO: renamed from: Ga.e$e, reason: collision with other inner class name */
    public static final class C0081e implements Function1 {
        public C0081e() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            if (!e.this.userControlledAutoHideEnabled) {
                Ga.d.f6408a.j();
            }
            return D.f10906a;
        }
    }

    public static final class f implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final f f6419q = new f();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return E.m(SplashScreenOptions.class);
        }
    }

    public static final class g implements Function1 {
        public g() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "<destruct>");
            return AbstractC3149k.d(e.this.a().u(), null, null, new a((SplashScreenOptions) objArr[0], null), 3, null);
        }
    }

    public static final class h implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            Ga.d.f6408a.j();
            return D.f10906a;
        }
    }

    public static final class i implements p012ab.a {
        public final void a() {
            Ga.d.f6408a.n();
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    @Override // W9.c
    public W9.e d() {
        U9.a nVar;
        U9.a nVar2;
        p018b3.a.c("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            W9.d dVar = new W9.d(this);
            dVar.u("ExpoSplashScreen");
            C1967b[] c1967bArr = new C1967b[0];
            b bVar = new b();
            Class cls = Integer.TYPE;
            boolean zC = n.c(Boolean.class, cls);
            Class cls2 = Float.TYPE;
            Class cls3 = Double.TYPE;
            Class cls4 = Boolean.TYPE;
            if (zC) {
                nVar = new l("preventAutoHideAsync", c1967bArr, bVar);
            } else if (n.c(Boolean.class, cls4)) {
                nVar = new U9.h("preventAutoHideAsync", c1967bArr, bVar);
            } else if (n.c(Boolean.class, cls3)) {
                nVar = new U9.i("preventAutoHideAsync", c1967bArr, bVar);
            } else if (n.c(Boolean.class, cls2)) {
                nVar = new j("preventAutoHideAsync", c1967bArr, bVar);
            } else {
                nVar = n.c(Boolean.class, String.class) ? new U9.n("preventAutoHideAsync", c1967bArr, bVar) : new s("preventAutoHideAsync", c1967bArr, bVar);
            }
            dVar.n().put("preventAutoHideAsync", nVar);
            C1967b[] c1967bArr2 = new C1967b[0];
            c cVar = new c();
            if (n.c(D.class, cls)) {
                nVar2 = new l("internalPreventAutoHideAsync", c1967bArr2, cVar);
            } else if (n.c(D.class, cls4)) {
                nVar2 = new U9.h("internalPreventAutoHideAsync", c1967bArr2, cVar);
            } else if (n.c(D.class, cls3)) {
                nVar2 = new U9.i("internalPreventAutoHideAsync", c1967bArr2, cVar);
            } else if (n.c(D.class, cls2)) {
                nVar2 = new j("internalPreventAutoHideAsync", c1967bArr2, cVar);
            } else {
                nVar2 = n.c(D.class, String.class) ? new U9.n("internalPreventAutoHideAsync", c1967bArr2, cVar) : new s("internalPreventAutoHideAsync", c1967bArr2, cVar);
            }
            dVar.n().put("internalPreventAutoHideAsync", nVar2);
            a0 a0VarP = dVar.p();
            C1967b c1967b = (C1967b) C1969d.f27873a.a().get(new Pair(E.b(SplashScreenOptions.class), Boolean.FALSE));
            if (c1967b == null) {
                c1967b = new C1967b(new P(E.b(SplashScreenOptions.class), false, f.f6419q), a0VarP);
            }
            C1967b[] c1967bArr3 = {c1967b};
            Y y10 = Y.f27864a;
            X x10 = (X) y10.a().get(E.b(InterfaceC3173w0.class));
            if (x10 == null) {
                x10 = new X(E.b(InterfaceC3173w0.class));
                y10.a().put(E.b(InterfaceC3173w0.class), x10);
            }
            dVar.s().put("setOptions", new U9.r("setOptions", c1967bArr3, x10, new g()));
            C1967b[] c1967bArr4 = new C1967b[0];
            X x11 = (X) y10.a().get(E.b(Object.class));
            if (x11 == null) {
                x11 = new X(E.b(Object.class));
                y10.a().put(E.b(Object.class), x11);
            }
            dVar.s().put("hide", new U9.r("hide", c1967bArr4, x11, new h()));
            dVar.n().put("hideAsync", new s("hideAsync", new C1967b[0], new d()));
            dVar.n().put("internalMaybeHideAsync", new s("internalMaybeHideAsync", new C1967b[0], new C0081e()));
            Map mapY = dVar.y();
            S9.f fVar = S9.f.MODULE_DESTROY;
            mapY.put(fVar, new S9.a(fVar, new i()));
            return dVar.w();
        } finally {
            p018b3.a.f();
        }
    }
}
