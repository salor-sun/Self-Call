package L9;

import Ma.D;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.WritableNativeMap;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.JNIDeallocator;
import expo.modules.kotlin.jni.JNIFunctionBody;
import expo.modules.kotlin.jni.JavaScriptModuleObject_;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import kotlin.Lazy;
import kotlin.jvm.functions.Function2;
import p336xc.AbstractC3149k;
import p336xc.N;

/* JADX INFO: loaded from: classes2.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final W9.c f8619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final W9.e f8620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f8621c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f8622d;

    static final class a implements JNIFunctionBody {
        a() {
        }

        @Override // expo.modules.kotlin.jni.JNIFunctionBody
        public final Object invoke(Object[] objArr) {
            p026bb.n.g(objArr, "it");
            return p.this.h();
        }
    }

    static final class b implements Function2 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ JNIDeallocator f8624q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ JSDecoratorsBridgingObject f8625r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ p f8626s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ L9.c f8627t;

        b(JNIDeallocator jNIDeallocator, JSDecoratorsBridgingObject jSDecoratorsBridgingObject, p pVar, L9.c cVar) {
            this.f8624q = jNIDeallocator;
            this.f8625r = jSDecoratorsBridgingObject;
            this.f8626s = pVar;
            this.f8627t = cVar;
        }

        public final void a(String str, expo.modules.kotlin.views.r rVar) {
            String strH;
            p026bb.n.g(str, "key");
            p026bb.n.g(rVar, "definition");
            List listB = rVar.b();
            if (listB.isEmpty()) {
                return;
            }
            JNIDeallocator jNIDeallocator = this.f8624q;
            JSDecoratorsBridgingObject jSDecoratorsBridgingObject = this.f8625r;
            p pVar = this.f8626s;
            L9.c cVar = this.f8627t;
            p018b3.a.c("[ExpoModulesCore] Attaching view prototype");
            try {
                JSDecoratorsBridgingObject jSDecoratorsBridgingObject2 = new JSDecoratorsBridgingObject(jNIDeallocator);
                Iterator it = listB.iterator();
                while (it.hasNext()) {
                    ((U9.g) it.next()).a(cVar, jSDecoratorsBridgingObject2, pVar.h());
                }
                if (str.hashCode() == 764185466 && str.equals("DEFAULT_MODULE_VIEW")) {
                    strH = pVar.h();
                } else {
                    strH = pVar.h() + "_" + rVar.d();
                }
                jSDecoratorsBridgingObject.registerObject(strH, jSDecoratorsBridgingObject2);
                D d10 = D.f10906a;
            } finally {
                p018b3.a.f();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((String) obj, (expo.modules.kotlin.views.r) obj2);
            return D.f10906a;
        }
    }

    static final class c extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f8628u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Function2 f8629v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ p f8630w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Function2 function2, p pVar, Qa.e eVar) {
            super(2, eVar);
            this.f8629v = function2;
            this.f8630w = pVar;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return new c(this.f8629v, this.f8630w, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f8628u;
            if (i10 == 0) {
                Ma.r.b(obj);
                Function2 function2 = this.f8629v;
                N9.p pVarJ = this.f8630w.g().a().j();
                this.f8628u = 1;
                if (function2.w(pVarJ, this) == objE) {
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
            return ((c) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class d implements BiConsumer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ Function2 f8631a;

        d(Function2 function2) {
            p026bb.n.g(function2, "function");
            this.f8631a = function2;
        }

        @Override // java.util.function.BiConsumer
        public final /* synthetic */ void accept(Object obj, Object obj2) {
            this.f8631a.w(obj, obj2);
        }
    }

    public p(W9.c cVar) {
        p026bb.n.g(cVar, "module");
        this.f8619a = cVar;
        this.f8620b = cVar.d();
        this.f8622d = Ma.j.b(new p012ab.a() { // from class: L9.o
            @Override // p012ab.a
            public final Object invoke() {
                return p.j(this.f8618q);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(L9.c cVar, X9.i iVar, JSDecoratorsBridgingObject jSDecoratorsBridgingObject, String str) {
        p018b3.a.c("[ExpoModulesCore] Exporting constants");
        try {
            WritableNativeMap writableNativeMapMakeNativeMap = Arguments.makeNativeMap((Map<String, Object>) iVar.f().invoke());
            p026bb.n.f(writableNativeMapMakeNativeMap, "makeNativeMap(...)");
            jSDecoratorsBridgingObject.registerConstants(writableNativeMapMakeNativeMap);
            Iterator it = iVar.c().entrySet().iterator();
            while (it.hasNext()) {
                ((X9.b) ((Map.Entry) it.next()).getValue()).b(jSDecoratorsBridgingObject);
            }
            D d10 = D.f10906a;
            p018b3.a.f();
            p018b3.a.c("[ExpoModulesCore] Attaching functions");
            try {
                L9.d dVarE = iVar.e();
                while (dVarE.hasNext()) {
                    ((U9.a) dVarE.next()).a(cVar, jSDecoratorsBridgingObject, str);
                }
                D d11 = D.f10906a;
                p018b3.a.f();
                p018b3.a.c("[ExpoModulesCore] Attaching properties");
                try {
                    Iterator it2 = iVar.g().entrySet().iterator();
                    while (it2.hasNext()) {
                        ((X9.l) ((Map.Entry) it2.next()).getValue()).c(cVar, jSDecoratorsBridgingObject);
                    }
                    D d12 = D.f10906a;
                } finally {
                    p018b3.a.f();
                }
            } catch (Throwable th) {
                p018b3.a.f();
                throw th;
            }
        } catch (Throwable th2) {
            p018b3.a.f();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JavaScriptModuleObject_ j(p pVar) {
        pVar.f8621c = true;
        p018b3.a.c("[ExpoModulesCore] " + (pVar.h() + ".jsObject"));
        try {
            L9.c cVarA = pVar.g().a();
            JNIDeallocator jNIDeallocatorE = pVar.g().f().e();
            JSDecoratorsBridgingObject jSDecoratorsBridgingObject = new JSDecoratorsBridgingObject(jNIDeallocatorE);
            pVar.c(cVarA, pVar.e().f(), jSDecoratorsBridgingObject, pVar.h());
            jSDecoratorsBridgingObject.registerProperty("__expo_module_name__", false, new ExpectedType[0], pVar.new a(), false, new ExpectedType[0], null);
            JSDecoratorsBridgingObject jSDecoratorsBridgingObject2 = new JSDecoratorsBridgingObject(jNIDeallocatorE);
            pVar.e().h().forEach(new d(new b(jNIDeallocatorE, jSDecoratorsBridgingObject2, pVar, cVarA)));
            jSDecoratorsBridgingObject.registerObject("ViewPrototypes", jSDecoratorsBridgingObject2);
            p018b3.a.c("[ExpoModulesCore] Attaching classes");
            try {
                for (P9.d dVar : pVar.e().b()) {
                    JSDecoratorsBridgingObject jSDecoratorsBridgingObject3 = new JSDecoratorsBridgingObject(jNIDeallocatorE);
                    pVar.c(cVarA, dVar.c(), jSDecoratorsBridgingObject3, dVar.b());
                    U9.r rVarA = dVar.a();
                    p125ib.n nVarH = rVarA.h();
                    Class<?> clsB = null;
                    p125ib.e eVarD = nVarH != null ? nVarH.d() : null;
                    p125ib.d dVar2 = eVarD instanceof p125ib.d ? (p125ib.d) eVarD : null;
                    if (dVar2 != null) {
                        clsB = Za.a.b(dVar2);
                    }
                    jSDecoratorsBridgingObject.registerClass(dVar.b(), jSDecoratorsBridgingObject3, rVarA.i(), clsB, dVar.d(), (ExpectedType[]) rVarA.e().toArray(new ExpectedType[0]), rVarA.o(dVar.b(), cVarA));
                }
                D d10 = D.f10906a;
                p018b3.a.f();
                JavaScriptModuleObject_ javaScriptModuleObject_ = new JavaScriptModuleObject_(jNIDeallocatorE, pVar.h());
                javaScriptModuleObject_.decorate(jSDecoratorsBridgingObject);
                return javaScriptModuleObject_;
            } finally {
                p018b3.a.f();
            }
        } catch (Throwable th) {
            p018b3.a.f();
            throw th;
        }
    }

    public final void d(String str, Object[] objArr, s sVar) throws T9.o {
        CodedException unexpectedException;
        p026bb.n.g(str, "methodName");
        p026bb.n.g(objArr, "args");
        p026bb.n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
        try {
            U9.g gVar = (U9.g) this.f8620b.a().get(str);
            if (gVar == null) {
                throw new T9.s();
            }
            if (gVar instanceof U9.e) {
                ((U9.e) gVar).s(objArr, sVar, this.f8619a.a());
                D d10 = D.f10906a;
            } else {
                throw new IllegalStateException("Cannot call a " + gVar + " method in test context");
            }
        } catch (Throwable th) {
            if (th instanceof CodedException) {
                unexpectedException = (CodedException) th;
            } else if (th instanceof p053d9.a) {
                p053d9.a aVar = (p053d9.a) th;
                String strA = aVar.a();
                p026bb.n.f(strA, "getCode(...)");
                unexpectedException = new CodedException(strA, aVar.getMessage(), aVar.getCause());
            } else {
                unexpectedException = new UnexpectedException(th);
            }
            throw new T9.o(str, this.f8620b.e(), unexpectedException);
        }
    }

    public final W9.e e() {
        return this.f8620b;
    }

    public final JavaScriptModuleObject_ f() {
        return (JavaScriptModuleObject_) this.f8622d.getValue();
    }

    public final W9.c g() {
        return this.f8619a;
    }

    public final String h() {
        return this.f8620b.e();
    }

    public final JavaScriptModuleObject_ i() {
        if (this.f8621c) {
            return f();
        }
        return null;
    }

    public final void k(S9.f fVar) {
        p026bb.n.g(fVar, "eventName");
        S9.c cVar = (S9.c) this.f8620b.c().get(fVar);
        if (cVar == null) {
            return;
        }
        S9.a aVar = cVar instanceof S9.a ? (S9.a) cVar : null;
        if (aVar != null) {
            aVar.a();
        }
    }

    public final void l(S9.f fVar, Object obj) {
        p026bb.n.g(fVar, "eventName");
        S9.c cVar = (S9.c) this.f8620b.c().get(fVar);
        if (cVar == null) {
            return;
        }
        S9.d dVar = cVar instanceof S9.d ? (S9.d) cVar : null;
        if (dVar != null) {
            dVar.a(obj);
        }
    }

    public final void m(S9.f fVar, Object obj, Object obj2) {
        p026bb.n.g(fVar, "eventName");
        S9.c cVar = (S9.c) this.f8620b.c().get(fVar);
        if (cVar == null) {
            return;
        }
        S9.e eVar = cVar instanceof S9.e ? (S9.e) cVar : null;
        if (eVar != null) {
            eVar.a(obj, obj2);
        }
    }

    public final void n() {
        Function2 function2G = this.f8620b.g();
        if (function2G != null) {
            AbstractC3149k.d(this.f8619a.a().u(), null, null, new c(function2G, this, null), 3, null);
        }
    }
}
