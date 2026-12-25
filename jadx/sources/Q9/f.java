package Q9;

import L9.s;
import L9.t;
import Ma.D;
import Na.O;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReadableArray;
import com.swmansion.reanimated.BuildConfig;
import expo.modules.adapters.react.NativeModulesProxy;
import expo.modules.kotlin.exception.UnexpectedException;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import p026bb.E;
import p039ca.C1967b;
import p039ca.C1969d;
import p039ca.P;
import p039ca.a0;
import p125ib.n;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LQ9/f;", "LW9/c;", "<init>", "()V", "LW9/e;", "d", "()LW9/e;", "expo-modules-core_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class f extends W9.c {

    static final class a implements p012ab.a {
        a() {
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map invoke() {
            NativeModulesProxy nativeModulesProxy;
            Map<String, Object> constants;
            WeakReference weakReferenceT = f.this.a().t();
            return (weakReferenceT == null || (nativeModulesProxy = (NativeModulesProxy) weakReferenceT.get()) == null || (constants = nativeModulesProxy.getConstants()) == null) ? O.i() : constants;
        }
    }

    public static final class b implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f13799q = new b();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return E.m(String.class);
        }
    }

    public static final class c implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final c f13800q = new c();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return E.m(String.class);
        }
    }

    public static final class d implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final d f13801q = new d();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return E.m(ReadableArray.class);
        }
    }

    public static final class e implements Function2 {
        public e() {
        }

        public final void a(Object[] objArr, s sVar) throws UnexpectedException {
            NativeModulesProxy nativeModulesProxy;
            p026bb.n.g(objArr, "<destruct>");
            p026bb.n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            ReadableArray readableArray = (ReadableArray) objArr[2];
            String str = (String) obj2;
            String str2 = (String) obj;
            Promise promiseA = t.a(sVar);
            WeakReference weakReferenceT = f.this.a().t();
            if (weakReferenceT == null || (nativeModulesProxy = (NativeModulesProxy) weakReferenceT.get()) == null) {
                throw new UnexpectedException("The legacy modules proxy holder has been lost");
            }
            nativeModulesProxy.callMethod(str2, str, readableArray, promiseA);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) throws UnexpectedException {
            a((Object[]) obj, (s) obj2);
            return D.f10906a;
        }
    }

    @Override // W9.c
    public W9.e d() {
        p018b3.a.c("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            W9.d dVar = new W9.d(this);
            dVar.u("NativeModulesProxy");
            dVar.d(new a());
            a0 a0VarP = dVar.p();
            C1969d c1969d = C1969d.f27873a;
            p125ib.d dVarB = E.b(String.class);
            Boolean bool = Boolean.FALSE;
            C1967b c1967b = (C1967b) c1969d.a().get(new Pair(dVarB, bool));
            if (c1967b == null) {
                c1967b = new C1967b(new P(E.b(String.class), false, b.f13799q), a0VarP);
            }
            C1967b c1967b2 = (C1967b) c1969d.a().get(new Pair(E.b(String.class), bool));
            if (c1967b2 == null) {
                c1967b2 = new C1967b(new P(E.b(String.class), false, c.f13800q), a0VarP);
            }
            C1967b c1967b3 = (C1967b) c1969d.a().get(new Pair(E.b(ReadableArray.class), bool));
            if (c1967b3 == null) {
                c1967b3 = new C1967b(new P(E.b(ReadableArray.class), false, d.f13801q), a0VarP);
            }
            dVar.n().put("callMethod", new U9.f("callMethod", new C1967b[]{c1967b, c1967b2, c1967b3}, new e()));
            return dVar.w();
        } finally {
            p018b3.a.f();
        }
    }
}
