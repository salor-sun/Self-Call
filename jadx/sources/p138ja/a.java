package p138ja;

import Ma.D;
import Ma.v;
import U9.r;
import W9.e;
import android.net.Uri;
import com.swmansion.reanimated.BuildConfig;
import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.E;
import p026bb.J;
import p026bb.n;
import p039ca.C1967b;
import p039ca.X;
import p039ca.Y;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \f2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R&\u0010\u000b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\n¨\u0006\u000e"}, d2 = {"Lja/a;", "LW9/c;", "<init>", "()V", "LW9/e;", "d", "()LW9/e;", "Lkotlin/Function1;", "Landroid/net/Uri;", "LMa/D;", "Lkotlin/jvm/functions/Function1;", "onURLReceivedObserver", "e", "a", "expo-linking_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class a extends W9.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Uri f38398f;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Function1 onURLReceivedObserver;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Set f38399g = new LinkedHashSet();

    /* JADX INFO: renamed from: ja.a$a, reason: collision with other inner class name and from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Set a() {
            return a.f38399g;
        }

        public final void b(Uri uri) {
            a.f38398f = uri;
        }

        private Companion() {
        }
    }

    static final class b implements p012ab.a {

        /* JADX INFO: renamed from: ja.a$b$a, reason: collision with other inner class name */
        static final class C0498a implements Function1 {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ WeakReference f38402q;

            C0498a(WeakReference weakReference) {
                this.f38402q = weakReference;
            }

            public final void a(Uri uri) {
                a aVar = (a) this.f38402q.get();
                if (aVar != null) {
                    aVar.i("onURLReceived", p016b1.c.a(v.a("url", uri != null ? uri.toString() : null)));
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object c(Object obj) {
                a((Uri) obj);
                return D.f10906a;
            }
        }

        b() {
        }

        public final void a() {
            C0498a c0498a = new C0498a(new WeakReference(a.this));
            a.INSTANCE.a().add(c0498a);
            a.this.onURLReceivedObserver = c0498a;
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    static final class c implements p012ab.a {
        c() {
        }

        public final void a() {
            Set setA = a.INSTANCE.a();
            J.a(setA).remove(a.this.onURLReceivedObserver);
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    public static final class d implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            Uri uri = a.f38398f;
            if (uri != null) {
                return uri.toString();
            }
            return null;
        }
    }

    @Override // W9.c
    public e d() {
        p018b3.a.c("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            W9.d dVar = new W9.d(this);
            dVar.u("ExpoLinking");
            dVar.g("onURLReceived");
            C1967b[] c1967bArr = new C1967b[0];
            Y y10 = Y.f27864a;
            X x10 = (X) y10.a().get(E.b(Object.class));
            if (x10 == null) {
                x10 = new X(E.b(Object.class));
                y10.a().put(E.b(Object.class), x10);
            }
            dVar.s().put("getLinkingURL", new r("getLinkingURL", c1967bArr, x10, new d()));
            dVar.i("onURLReceived", new b());
            dVar.k("onURLReceived", new c());
            return dVar.w();
        } finally {
            p018b3.a.f();
        }
    }
}
