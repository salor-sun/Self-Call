package K9;

import L9.s;
import Ma.D;
import U9.h;
import U9.i;
import U9.j;
import U9.l;
import com.facebook.react.bridge.BaseJavaModule;
import com.swmansion.reanimated.BuildConfig;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p026bb.E;
import p026bb.n;
import p039ca.C1967b;
import p039ca.C1969d;
import p039ca.P;
import p039ca.a0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"LK9/e;", "LW9/c;", "<init>", "()V", "LW9/e;", "d", "()LW9/e;", "Lf9/b;", "o", "()Lf9/b;", "keepAwakeManager", "expo-keep-awake_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class e extends W9.c {

    static final class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ s f8280q;

        a(s sVar) {
            this.f8280q = sVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f8280q.b();
        }
    }

    static final class b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ s f8281q;

        b(s sVar) {
            this.f8281q = sVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f8281q.b();
        }
    }

    public static final class c implements Function1 {
        public c() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            return Boolean.valueOf(e.this.o().a());
        }
    }

    public static final class d implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final d f8283q = new d();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return E.m(String.class);
        }
    }

    /* JADX INFO: renamed from: K9.e$e, reason: collision with other inner class name */
    public static final class C0129e implements Function2 {
        public C0129e() {
        }

        public final void a(Object[] objArr, s sVar) {
            n.g(objArr, "<destruct>");
            n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            try {
                e.this.o().b((String) objArr[0], new a(sVar));
            } catch (p053d9.d unused) {
                sVar.h(new K9.a());
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((Object[]) obj, (s) obj2);
            return D.f10906a;
        }
    }

    public static final class f implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final f f8285q = new f();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return E.m(String.class);
        }
    }

    public static final class g implements Function2 {
        public g() {
        }

        public final void a(Object[] objArr, s sVar) {
            n.g(objArr, "<destruct>");
            n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            try {
                e.this.o().f((String) objArr[0], new b(sVar));
            } catch (Exception unused) {
                sVar.b();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((Object[]) obj, (s) obj2);
            return D.f10906a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p081f9.b o() throws K9.f {
        Object objB;
        try {
            objB = a().s().b(p081f9.b.class);
        } catch (Exception unused) {
            objB = null;
        }
        p081f9.b bVar = (p081f9.b) objB;
        if (bVar != null) {
            return bVar;
        }
        throw new K9.f("KeepAwakeManager");
    }

    @Override // W9.c
    public W9.e d() {
        U9.a nVar;
        p018b3.a.c("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            W9.d dVar = new W9.d(this);
            dVar.u("ExpoKeepAwake");
            a0 a0VarP = dVar.p();
            C1969d c1969d = C1969d.f27873a;
            p125ib.d dVarB = E.b(String.class);
            Boolean bool = Boolean.FALSE;
            C1967b c1967b = (C1967b) c1969d.a().get(new Pair(dVarB, bool));
            if (c1967b == null) {
                c1967b = new C1967b(new P(E.b(String.class), false, d.f8283q), a0VarP);
            }
            dVar.n().put("activate", new U9.f("activate", new C1967b[]{c1967b}, new C0129e()));
            a0 a0VarP2 = dVar.p();
            C1967b c1967b2 = (C1967b) c1969d.a().get(new Pair(E.b(String.class), bool));
            if (c1967b2 == null) {
                c1967b2 = new C1967b(new P(E.b(String.class), false, f.f8285q), a0VarP2);
            }
            dVar.n().put("deactivate", new U9.f("deactivate", new C1967b[]{c1967b2}, new g()));
            C1967b[] c1967bArr = new C1967b[0];
            c cVar = new c();
            if (n.c(Boolean.class, Integer.TYPE)) {
                nVar = new l("isActivated", c1967bArr, cVar);
            } else if (n.c(Boolean.class, Boolean.TYPE)) {
                nVar = new h("isActivated", c1967bArr, cVar);
            } else if (n.c(Boolean.class, Double.TYPE)) {
                nVar = new i("isActivated", c1967bArr, cVar);
            } else if (n.c(Boolean.class, Float.TYPE)) {
                nVar = new j("isActivated", c1967bArr, cVar);
            } else {
                nVar = n.c(Boolean.class, String.class) ? new U9.n("isActivated", c1967bArr, cVar) : new U9.s("isActivated", c1967bArr, cVar);
            }
            dVar.n().put("isActivated", nVar);
            return dVar.w();
        } finally {
            p018b3.a.f();
        }
    }
}
