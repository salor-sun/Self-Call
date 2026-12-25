package Q9;

import L9.p;
import L9.s;
import Ma.D;
import Ma.v;
import Na.AbstractC1199u;
import Na.O;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.facebook.react.AbstractActivityC2084q;
import com.facebook.react.C2146y;
import com.facebook.react.bridge.BaseJavaModule;
import com.swmansion.reanimated.BuildConfig;
import expo.modules.kotlin.views.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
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
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"LQ9/b;", "LW9/c;", "<init>", "()V", "LW9/e;", "d", "()LW9/e;", "Landroid/content/Context;", "o", "()Landroid/content/Context;", "context", "expo-modules-core_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class b extends W9.c {

    public static final class a implements Function2 {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(Object[] objArr, s sVar) throws T9.h {
            C2146y c2146yB0;
            n.g(objArr, "<unused var>");
            n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            Activity activityA = b.this.a().A();
            AbstractActivityC2084q abstractActivityC2084q = activityA instanceof AbstractActivityC2084q ? (AbstractActivityC2084q) activityA : null;
            if (abstractActivityC2084q == null || (c2146yB0 = abstractActivityC2084q.B0()) == null) {
                return;
            }
            c2146yB0.s();
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) throws T9.h {
            a((Object[]) obj, (s) obj2);
            return D.f10906a;
        }
    }

    /* JADX INFO: renamed from: Q9.b$b, reason: collision with other inner class name */
    public static final class C0200b implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C0200b f13785q = new C0200b();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return E.m(String.class);
        }
    }

    public static final class c implements Function1 {
        public c() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) throws T9.h {
            C2146y c2146yB0;
            n.g(objArr, "<destruct>");
            Activity activityA = b.this.a().A();
            AbstractActivityC2084q abstractActivityC2084q = activityA instanceof AbstractActivityC2084q ? (AbstractActivityC2084q) activityA : null;
            if (abstractActivityC2084q != null && (c2146yB0 = abstractActivityC2084q.B0()) != null) {
                c2146yB0.s();
            }
            return D.f10906a;
        }
    }

    public static final class d implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final d f13787q = new d();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return E.m(String.class);
        }
    }

    public static final class e implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final e f13788q = new e();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return E.m(String.class);
        }
    }

    public static final class f implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) throws p096ga.a {
            n.g(objArr, "<destruct>");
            Object obj = objArr[0];
            String str = (String) objArr[1];
            String str2 = (String) obj;
            try {
                UUID uuidFromString = UUID.fromString(str);
                n.d(uuidFromString);
                return p096ga.b.b(uuidFromString, str2).toString();
            } catch (IllegalArgumentException unused) {
                throw new p096ga.a(str);
            }
        }
    }

    public static final class g implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final g f13789q = new g();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return E.m(String.class);
        }
    }

    public static final class h implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final h f13790q = new h();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return E.e(String.class);
        }
    }

    public static final class i implements Function1 {
        public i() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            String[] strArrA;
            n.g(objArr, "<destruct>");
            Object obj = objArr[0];
            String str = (String) objArr[1];
            p pVarS = b.this.f().h().s((String) obj);
            LinkedHashMap linkedHashMap = null;
            if (pVarS == null) {
                return null;
            }
            Map mapH = pVarS.e().h();
            if (str == null) {
                str = "DEFAULT_MODULE_VIEW";
            }
            r rVar = (r) mapH.get(str);
            if (rVar == null) {
                return null;
            }
            Set setKeySet = rVar.g().keySet();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(p111hb.g.e(O.e(AbstractC1199u.w(setKeySet, 10)), 16));
            for (Object obj2 : setKeySet) {
                linkedHashMap2.put(obj2, Boolean.TRUE);
            }
            expo.modules.kotlin.views.b bVarC = rVar.c();
            if (bVarC != null && (strArrA = bVarC.a()) != null) {
                linkedHashMap = new LinkedHashMap(p111hb.g.e(O.e(strArrA.length), 16));
                for (String str2 : strArrA) {
                    Pair pairA = v.a(S9.j.a(str2), O.f(v.a("registrationName", str2)));
                    linkedHashMap.put(pairA.c(), pairA.d());
                }
            }
            return O.l(v.a("validAttributes", linkedHashMap2), v.a("directEventTypes", linkedHashMap));
        }
    }

    public static final class j implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            return UUID.randomUUID().toString();
        }
    }

    public static final class k implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            List listJ0 = q.J0((CharSequence) AbstractC1199u.j0(q.J0("3.0.30", new String[]{"-"}, false, 0, 6, null)), new String[]{"."}, false, 0, 6, null);
            ArrayList arrayList = new ArrayList(AbstractC1199u.w(listJ0, 10));
            Iterator it = listJ0.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
            }
            return O.l(v.a("version", "3.0.30"), v.a("major", Integer.valueOf(((Number) arrayList.get(0)).intValue())), v.a("minor", Integer.valueOf(((Number) arrayList.get(1)).intValue())), v.a("patch", Integer.valueOf(((Number) arrayList.get(2)).intValue())));
        }
    }

    public static final class l implements Function1 {
        public l() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            return Uri.fromFile(b.this.o().getCacheDir()) + "/";
        }
    }

    public static final class m implements Function1 {
        public m() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            return Uri.fromFile(b.this.o().getFilesDir()) + "/";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Context o() throws T9.e {
        Context contextY = a().y();
        if (contextY != null) {
            return contextY;
        }
        throw new T9.e();
    }

    @Override // W9.c
    public W9.e d() {
        U9.a nVar;
        U9.a fVar;
        p018b3.a.c("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            W9.d dVar = new W9.d(this);
            X9.m mVar = new X9.m("expoModulesCoreVersion");
            C1967b[] c1967bArr = new C1967b[0];
            Y y10 = Y.f27864a;
            X x10 = (X) y10.a().get(E.b(Map.class));
            if (x10 == null) {
                x10 = new X(E.b(Map.class));
                y10.a().put(E.b(Map.class), x10);
            }
            mVar.b(new U9.r("get", c1967bArr, x10, new k()));
            dVar.r().put("expoModulesCoreVersion", mVar);
            X9.m mVar2 = new X9.m("cacheDir");
            C1967b[] c1967bArr2 = new C1967b[0];
            X x11 = (X) y10.a().get(E.b(String.class));
            if (x11 == null) {
                x11 = new X(E.b(String.class));
                y10.a().put(E.b(String.class), x11);
            }
            mVar2.b(new U9.r("get", c1967bArr2, x11, new l()));
            dVar.r().put("cacheDir", mVar2);
            X9.m mVar3 = new X9.m("documentsDir");
            C1967b[] c1967bArr3 = new C1967b[0];
            X x12 = (X) y10.a().get(E.b(String.class));
            if (x12 == null) {
                x12 = new X(E.b(String.class));
                y10.a().put(E.b(String.class), x12);
            }
            mVar3.b(new U9.r("get", c1967bArr3, x12, new m()));
            dVar.r().put("documentsDir", mVar3);
            C1967b[] c1967bArr4 = new C1967b[0];
            X x13 = (X) y10.a().get(E.b(Object.class));
            if (x13 == null) {
                x13 = new X(E.b(Object.class));
                y10.a().put(E.b(Object.class), x13);
            }
            dVar.s().put("uuidv4", new U9.r("uuidv4", c1967bArr4, x13, new j()));
            a0 a0VarP = dVar.p();
            C1969d c1969d = C1969d.f27873a;
            p125ib.d dVarB = E.b(String.class);
            Boolean bool = Boolean.FALSE;
            C1967b c1967b = (C1967b) c1969d.a().get(new Pair(dVarB, bool));
            if (c1967b == null) {
                c1967b = new C1967b(new P(E.b(String.class), false, d.f13787q), a0VarP);
            }
            C1967b c1967b2 = (C1967b) c1969d.a().get(new Pair(E.b(String.class), bool));
            if (c1967b2 == null) {
                c1967b2 = new C1967b(new P(E.b(String.class), false, e.f13788q), a0VarP);
            }
            C1967b[] c1967bArr5 = {c1967b, c1967b2};
            X x14 = (X) y10.a().get(E.b(String.class));
            if (x14 == null) {
                x14 = new X(E.b(String.class));
                y10.a().put(E.b(String.class), x14);
            }
            dVar.s().put("uuidv5", new U9.r("uuidv5", c1967bArr5, x14, new f()));
            a0 a0VarP2 = dVar.p();
            C1967b c1967b3 = (C1967b) c1969d.a().get(new Pair(E.b(String.class), bool));
            if (c1967b3 == null) {
                c1967b3 = new C1967b(new P(E.b(String.class), false, g.f13789q), a0VarP2);
            }
            C1967b c1967b4 = (C1967b) c1969d.a().get(new Pair(E.b(String.class), Boolean.TRUE));
            if (c1967b4 == null) {
                c1967b4 = new C1967b(new P(E.b(String.class), true, h.f13790q), a0VarP2);
            }
            C1967b[] c1967bArr6 = {c1967b3, c1967b4};
            X x15 = (X) y10.a().get(E.b(Map.class));
            if (x15 == null) {
                x15 = new X(E.b(Map.class));
                y10.a().put(E.b(Map.class), x15);
            }
            dVar.s().put("getViewConfig", new U9.r("getViewConfig", c1967bArr6, x15, new i()));
            if (n.c(String.class, s.class)) {
                fVar = new U9.f("reloadAppAsync", new C1967b[0], new a());
            } else {
                a0 a0VarP3 = dVar.p();
                C1967b c1967b5 = (C1967b) c1969d.a().get(new Pair(E.b(String.class), bool));
                if (c1967b5 == null) {
                    c1967b5 = new C1967b(new P(E.b(String.class), false, C0200b.f13785q), a0VarP3);
                }
                C1967b[] c1967bArr7 = {c1967b5};
                c cVar = new c();
                if (n.c(D.class, Integer.TYPE)) {
                    nVar = new U9.l("reloadAppAsync", c1967bArr7, cVar);
                } else if (n.c(D.class, Boolean.TYPE)) {
                    nVar = new U9.h("reloadAppAsync", c1967bArr7, cVar);
                } else if (n.c(D.class, Double.TYPE)) {
                    nVar = new U9.i("reloadAppAsync", c1967bArr7, cVar);
                } else if (n.c(D.class, Float.TYPE)) {
                    nVar = new U9.j("reloadAppAsync", c1967bArr7, cVar);
                } else {
                    nVar = n.c(D.class, String.class) ? new U9.n("reloadAppAsync", c1967bArr7, cVar) : new U9.s("reloadAppAsync", c1967bArr7, cVar);
                }
                fVar = nVar;
            }
            dVar.n().put("reloadAppAsync", fVar);
            return dVar.w();
        } finally {
            p018b3.a.f();
        }
    }
}
