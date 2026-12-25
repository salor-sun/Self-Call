package U9;

import L9.z;
import Ma.D;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.JNIAsyncFunctionBody;
import expo.modules.kotlin.jni.PromiseImpl;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.jvm.functions.Function2;
import p039ca.C1967b;
import p336xc.AbstractC3149k;
import p336xc.N;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e extends g {

    static final class a extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f17445u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ p012ab.a f17446v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(p012ab.a aVar, Qa.e eVar) {
            super(2, eVar);
            this.f17446v = aVar;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return new a(this.f17446v, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Ra.b.e();
            if (this.f17445u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ma.r.b(obj);
            this.f17446v.invoke();
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((a) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class b extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f17447u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ p012ab.a f17448v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(p012ab.a aVar, Qa.e eVar) {
            super(2, eVar);
            this.f17448v = aVar;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return new b(this.f17448v, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Ra.b.e();
            if (this.f17447u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ma.r.b(obj);
            this.f17448v.invoke();
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((b) m(n10, eVar)).t(D.f10906a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String str, C1967b[] c1967bArr) {
        super(str, c1967bArr);
        p026bb.n.g(str, "name");
        p026bb.n.g(c1967bArr, "desiredArgsTypes");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(WeakReference weakReference, final String str, final e eVar, final L9.c cVar, final Object[] objArr, final PromiseImpl promiseImpl) {
        p026bb.n.g(objArr, "args");
        p026bb.n.g(promiseImpl, "promiseImpl");
        eVar.t(cVar, new p012ab.a() { // from class: U9.d
            @Override // p012ab.a
            public final Object invoke() {
                return e.r(promiseImpl, eVar, str, objArr, cVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D r(PromiseImpl promiseImpl, e eVar, String str, Object[] objArr, L9.c cVar) {
        CodedException unexpectedException;
        CodedException codedException;
        CodedException unexpectedException2;
        try {
            eVar.s(objArr, promiseImpl, cVar);
            D d10 = D.f10906a;
            return D.f10906a;
        } catch (Throwable th) {
            try {
                if (th instanceof CodedException) {
                    unexpectedException2 = (CodedException) th;
                } else if (th instanceof p053d9.a) {
                    String strA = ((p053d9.a) th).a();
                    p026bb.n.f(strA, "getCode(...)");
                    unexpectedException2 = new CodedException(strA, ((p053d9.a) th).getMessage(), ((p053d9.a) th).getCause());
                } else {
                    unexpectedException2 = new UnexpectedException(th);
                }
                throw new T9.o(eVar.g(), str, unexpectedException2);
            } catch (Throwable th2) {
                if (promiseImpl.getWasSettled()) {
                    throw th2;
                }
                if (th2 instanceof CodedException) {
                    codedException = (CodedException) th2;
                } else {
                    if (th2 instanceof p053d9.a) {
                        p053d9.a aVar = (p053d9.a) th2;
                        String strA2 = aVar.a();
                        p026bb.n.f(strA2, "getCode(...)");
                        unexpectedException = new CodedException(strA2, aVar.getMessage(), aVar.getCause());
                    } else {
                        unexpectedException = new UnexpectedException(th2);
                    }
                    codedException = unexpectedException;
                }
                promiseImpl.h(codedException);
            }
        }
    }

    private final void t(L9.c cVar, p012ab.a aVar) {
        k kVarM = m();
        if (kVarM == m.DEFAULT) {
            AbstractC3149k.d(cVar.v(), null, null, new a(aVar, null), 3, null);
        } else {
            if (kVarM != m.MAIN) {
                throw new Ma.n();
            }
            AbstractC3149k.d(cVar.u(), null, null, new b(aVar, null), 3, null);
        }
    }

    @Override // U9.a
    public void a(final L9.c cVar, JSDecoratorsBridgingObject jSDecoratorsBridgingObject, final String str) {
        p026bb.n.g(cVar, "appContext");
        p026bb.n.g(jSDecoratorsBridgingObject, "jsObject");
        p026bb.n.g(str, "moduleName");
        final WeakReference weakReferenceA = z.a(cVar);
        String strG = g();
        boolean zI = i();
        boolean zJ = j();
        C1967b[] c1967bArrF = f();
        ArrayList arrayList = new ArrayList(c1967bArrF.length);
        for (C1967b c1967b : c1967bArrF) {
            arrayList.add(c1967b.f());
        }
        jSDecoratorsBridgingObject.registerAsyncFunction(strG, zI, zJ, (ExpectedType[]) arrayList.toArray(new ExpectedType[0]), new JNIAsyncFunctionBody() { // from class: U9.c
            @Override // expo.modules.kotlin.jni.JNIAsyncFunctionBody
            public final void invoke(Object[] objArr, PromiseImpl promiseImpl) {
                e.q(weakReferenceA, str, this, cVar, objArr, promiseImpl);
            }
        });
    }

    public abstract void s(Object[] objArr, L9.s sVar, L9.c cVar);
}
