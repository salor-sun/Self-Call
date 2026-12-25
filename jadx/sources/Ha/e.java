package Ha;

import A7.f;
import L9.s;
import Ma.D;
import T9.k;
import U9.h;
import U9.i;
import U9.j;
import U9.l;
import android.content.Context;
import android.content.pm.PackageManager;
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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"LHa/e;", "LW9/c;", "<init>", "()V", "LL9/s;", BaseJavaModule.METHOD_TYPE_PROMISE, "LMa/D;", "t", "(LL9/s;)V", "", "s", "()Z", "LW9/e;", "d", "()LW9/e;", "Landroid/content/Context;", "r", "()Landroid/content/Context;", "context", "expo-store-review_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class e extends W9.c {

    public static final class a implements Function1 {
        public a() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            return Boolean.valueOf(e.this.s());
        }
    }

    public static final class b implements Function2 {
        public b() {
        }

        public final void a(Object[] objArr, s sVar) {
            n.g(objArr, "<unused var>");
            n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            e.this.t(sVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((Object[]) obj, (s) obj2);
            return D.f10906a;
        }
    }

    public static final class c implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final c f6769q = new c();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return E.m(s.class);
        }
    }

    public static final class d implements Function1 {
        public d() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "<destruct>");
            e.this.t((s) objArr[0]);
            return D.f10906a;
        }
    }

    private final Context r() throws k {
        Context contextY = a().y();
        if (contextY != null) {
            return contextY;
        }
        throw new k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean s() {
        try {
            r().getPackageManager().getPackageInfo("com.android.vending", 0);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t(final s promise) {
        final X7.c cVarA = X7.d.a(r());
        n.f(cVarA, "create(...)");
        f fVarA = cVarA.a();
        n.f(fVarA, "requestReviewFlow(...)");
        fVarA.a(new A7.b() { // from class: Ha.c
            @Override // A7.b
            public final void a(f fVar) {
                e.u(promise, cVarA, this, fVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(final s sVar, X7.c cVar, e eVar, f fVar) {
        n.g(fVar, "task");
        if (!fVar.g()) {
            sVar.h(new Ha.b());
            D d10 = D.f10906a;
            return;
        }
        X7.b bVar = (X7.b) fVar.d();
        if (bVar != null) {
            f fVarB = cVar.b(eVar.a().A(), bVar);
            n.f(fVarB, "launchReviewFlow(...)");
            if (fVarB.a(new A7.b() { // from class: Ha.d
                @Override // A7.b
                public final void a(f fVar2) {
                    e.v(sVar, fVar2);
                }
            }) != null) {
                return;
            }
        }
        sVar.h(new Ha.a());
        D d11 = D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(s sVar, f fVar) {
        n.g(fVar, "result");
        if (fVar.g()) {
            sVar.resolve((Object) null);
        } else {
            sVar.h(new Ha.a());
        }
    }

    @Override // W9.c
    public W9.e d() {
        U9.a nVar;
        U9.a nVar2;
        U9.a fVar;
        p018b3.a.c("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            W9.d dVar = new W9.d(this);
            dVar.u("ExpoStoreReview");
            C1967b[] c1967bArr = new C1967b[0];
            a aVar = new a();
            Class cls = Integer.TYPE;
            boolean zC = n.c(Boolean.class, cls);
            Class cls2 = Float.TYPE;
            Class cls3 = Double.TYPE;
            Class cls4 = Boolean.TYPE;
            if (zC) {
                nVar = new l("isAvailableAsync", c1967bArr, aVar);
            } else if (n.c(Boolean.class, cls4)) {
                nVar = new h("isAvailableAsync", c1967bArr, aVar);
            } else if (n.c(Boolean.class, cls3)) {
                nVar = new i("isAvailableAsync", c1967bArr, aVar);
            } else if (n.c(Boolean.class, cls2)) {
                nVar = new j("isAvailableAsync", c1967bArr, aVar);
            } else {
                nVar = n.c(Boolean.class, String.class) ? new U9.n("isAvailableAsync", c1967bArr, aVar) : new U9.s("isAvailableAsync", c1967bArr, aVar);
            }
            dVar.n().put("isAvailableAsync", nVar);
            if (n.c(s.class, s.class)) {
                fVar = new U9.f("requestReview", new C1967b[0], new b());
            } else {
                a0 a0VarP = dVar.p();
                C1967b c1967b = (C1967b) C1969d.f27873a.a().get(new Pair(E.b(s.class), Boolean.FALSE));
                if (c1967b == null) {
                    c1967b = new C1967b(new P(E.b(s.class), false, c.f6769q), a0VarP);
                }
                C1967b[] c1967bArr2 = {c1967b};
                d dVar2 = new d();
                if (n.c(D.class, cls)) {
                    nVar2 = new l("requestReview", c1967bArr2, dVar2);
                } else if (n.c(D.class, cls4)) {
                    nVar2 = new h("requestReview", c1967bArr2, dVar2);
                } else if (n.c(D.class, cls3)) {
                    nVar2 = new i("requestReview", c1967bArr2, dVar2);
                } else if (n.c(D.class, cls2)) {
                    nVar2 = new j("requestReview", c1967bArr2, dVar2);
                } else {
                    nVar2 = n.c(D.class, String.class) ? new U9.n("requestReview", c1967bArr2, dVar2) : new U9.s("requestReview", c1967bArr2, dVar2);
                }
                fVar = nVar2;
            }
            dVar.n().put("requestReview", fVar);
            return dVar.w();
        } finally {
            p018b3.a.f();
        }
    }
}
