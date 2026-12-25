package p165l9;

import L9.s;
import Ma.D;
import U9.h;
import U9.i;
import U9.j;
import U9.l;
import android.app.Activity;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.swmansion.reanimated.BuildConfig;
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
import p039ca.a0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\n\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Ll9/a;", "LW9/c;", "<init>", "()V", "LW9/e;", "d", "()LW9/e;", "Landroid/app/Activity;", "n", "()Landroid/app/Activity;", "currentActivity", "expo-dev-menu_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class a extends W9.c {

    /* JADX INFO: renamed from: l9.a$a, reason: collision with other inner class name */
    public static final class C0508a implements Function1 {
        public C0508a() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            Q8.a.C0199a.a(p151k9.b.f38548a, a.this.n(), null, 2, null);
            return D.f10906a;
        }
    }

    public static final class b implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            p151k9.b.f38548a.b();
            return D.f10906a;
        }
    }

    public static final class c implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            p151k9.b.f38548a.d();
            return D.f10906a;
        }
    }

    public static final class d implements Function2 {
        public final void a(Object[] objArr, s sVar) {
            String string;
            n.g(objArr, "<unused var>");
            n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            ReadableArray readableArray = (ReadableArray) sVar;
            p151k9.b.f38548a.c().clear();
            int size = readableArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                ReadableMap map = readableArray.getMap(i10);
                if (map != null && (string = map.getString("name")) != null) {
                    p151k9.b.f38548a.c().add(new k9.b.a(string, map.hasKey("shouldCollapse") ? map.getBoolean("shouldCollapse") : true));
                }
            }
            p151k9.b.f38548a.e();
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((Object[]) obj, (s) obj2);
            return D.f10906a;
        }
    }

    public static final class e implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final e f38773q = new e();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return E.m(ReadableArray.class);
        }
    }

    public static final class f implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            String string;
            n.g(objArr, "<destruct>");
            ReadableArray readableArray = (ReadableArray) objArr[0];
            p151k9.b.f38548a.c().clear();
            int size = readableArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                ReadableMap map = readableArray.getMap(i10);
                if (map != null && (string = map.getString("name")) != null) {
                    p151k9.b.f38548a.c().add(new k9.b.a(string, map.hasKey("shouldCollapse") ? map.getBoolean("shouldCollapse") : true));
                }
            }
            p151k9.b.f38548a.e();
            return D.f10906a;
        }
    }

    public static final class g implements p012ab.a {
        public final void a() {
            p151k9.b.f38548a.c().clear();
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
        U9.a nVar3;
        U9.a nVar4;
        U9.a fVar;
        p018b3.a.c("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            W9.d dVar = new W9.d(this);
            dVar.u("ExpoDevMenu");
            C1967b[] c1967bArr = new C1967b[0];
            C0508a c0508a = new C0508a();
            Class cls = Integer.TYPE;
            boolean zC = n.c(D.class, cls);
            Class cls2 = Float.TYPE;
            Class cls3 = Double.TYPE;
            Class cls4 = Boolean.TYPE;
            if (zC) {
                nVar = new l("openMenu", c1967bArr, c0508a);
            } else if (n.c(D.class, cls4)) {
                nVar = new h("openMenu", c1967bArr, c0508a);
            } else if (n.c(D.class, cls3)) {
                nVar = new i("openMenu", c1967bArr, c0508a);
            } else if (n.c(D.class, cls2)) {
                nVar = new j("openMenu", c1967bArr, c0508a);
            } else {
                nVar = n.c(D.class, String.class) ? new U9.n("openMenu", c1967bArr, c0508a) : new U9.s("openMenu", c1967bArr, c0508a);
            }
            dVar.n().put("openMenu", nVar);
            C1967b[] c1967bArr2 = new C1967b[0];
            b bVar = new b();
            if (n.c(D.class, cls)) {
                nVar2 = new l("closeMenu", c1967bArr2, bVar);
            } else if (n.c(D.class, cls4)) {
                nVar2 = new h("closeMenu", c1967bArr2, bVar);
            } else if (n.c(D.class, cls3)) {
                nVar2 = new i("closeMenu", c1967bArr2, bVar);
            } else if (n.c(D.class, cls2)) {
                nVar2 = new j("closeMenu", c1967bArr2, bVar);
            } else {
                nVar2 = n.c(D.class, String.class) ? new U9.n("closeMenu", c1967bArr2, bVar) : new U9.s("closeMenu", c1967bArr2, bVar);
            }
            dVar.n().put("closeMenu", nVar2);
            C1967b[] c1967bArr3 = new C1967b[0];
            c cVar = new c();
            if (n.c(D.class, cls)) {
                nVar3 = new l("hideMenu", c1967bArr3, cVar);
            } else if (n.c(D.class, cls4)) {
                nVar3 = new h("hideMenu", c1967bArr3, cVar);
            } else if (n.c(D.class, cls3)) {
                nVar3 = new i("hideMenu", c1967bArr3, cVar);
            } else if (n.c(D.class, cls2)) {
                nVar3 = new j("hideMenu", c1967bArr3, cVar);
            } else {
                nVar3 = n.c(D.class, String.class) ? new U9.n("hideMenu", c1967bArr3, cVar) : new U9.s("hideMenu", c1967bArr3, cVar);
            }
            dVar.n().put("hideMenu", nVar3);
            if (n.c(ReadableArray.class, s.class)) {
                fVar = new U9.f("addDevMenuCallbacks", new C1967b[0], new d());
            } else {
                a0 a0VarP = dVar.p();
                C1967b c1967b = (C1967b) C1969d.f27873a.a().get(new Pair(E.b(ReadableArray.class), Boolean.FALSE));
                if (c1967b == null) {
                    c1967b = new C1967b(new P(E.b(ReadableArray.class), false, e.f38773q), a0VarP);
                }
                C1967b[] c1967bArr4 = {c1967b};
                f fVar2 = new f();
                if (n.c(D.class, cls)) {
                    nVar4 = new l("addDevMenuCallbacks", c1967bArr4, fVar2);
                } else if (n.c(D.class, cls4)) {
                    nVar4 = new h("addDevMenuCallbacks", c1967bArr4, fVar2);
                } else if (n.c(D.class, cls3)) {
                    nVar4 = new i("addDevMenuCallbacks", c1967bArr4, fVar2);
                } else if (n.c(D.class, cls2)) {
                    nVar4 = new j("addDevMenuCallbacks", c1967bArr4, fVar2);
                } else {
                    nVar4 = n.c(D.class, String.class) ? new U9.n("addDevMenuCallbacks", c1967bArr4, fVar2) : new U9.s("addDevMenuCallbacks", c1967bArr4, fVar2);
                }
                fVar = nVar4;
            }
            dVar.n().put("addDevMenuCallbacks", fVar);
            Map mapY = dVar.y();
            S9.f fVar3 = S9.f.MODULE_DESTROY;
            mapY.put(fVar3, new S9.a(fVar3, new g()));
            return dVar.w();
        } finally {
            p018b3.a.f();
        }
    }

    public final Activity n() throws T9.h {
        Activity activityA = a().a();
        if (activityA != null) {
            return activityA;
        }
        throw new T9.h();
    }
}
