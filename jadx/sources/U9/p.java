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
import p336xc.O;

/* JADX INFO: loaded from: classes2.dex */
public final class p extends g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p012ab.o f17459h;

    static final class a extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        final /* synthetic */ p f17460A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        final /* synthetic */ String f17461B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        final /* synthetic */ Object[] f17462C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        final /* synthetic */ L9.c f17463D;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f17464u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f17465v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Object f17466w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f17467x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private /* synthetic */ Object f17468y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ PromiseImpl f17469z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(PromiseImpl promiseImpl, p pVar, String str, Object[] objArr, L9.c cVar, Qa.e eVar) {
            super(2, eVar);
            this.f17469z = promiseImpl;
            this.f17460A = pVar;
            this.f17461B = str;
            this.f17462C = objArr;
            this.f17463D = cVar;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            a aVar = new a(this.f17469z, this.f17460A, this.f17461B, this.f17462C, this.f17463D, eVar);
            aVar.f17468y = obj;
            return aVar;
        }

        /* JADX WARN: Code duplicated, block: B:27:0x0071 A[Catch: all -> 0x0092, TryCatch #1 {all -> 0x0092, blocks: (B:25:0x006d, B:27:0x0071, B:29:0x0075, B:34:0x009e, B:35:0x00a7, B:32:0x0095, B:33:0x009b, B:13:0x0034), top: B:52:0x0034 }] */
        /* JADX WARN: Code duplicated, block: B:29:0x0075 A[Catch: all -> 0x0092, TryCatch #1 {all -> 0x0092, blocks: (B:25:0x006d, B:27:0x0071, B:29:0x0075, B:34:0x009e, B:35:0x00a7, B:32:0x0095, B:33:0x009b, B:13:0x0034), top: B:52:0x0034 }] */
        /* JADX WARN: Code duplicated, block: B:32:0x0095 A[Catch: all -> 0x0092, TryCatch #1 {all -> 0x0092, blocks: (B:25:0x006d, B:27:0x0071, B:29:0x0075, B:34:0x009e, B:35:0x00a7, B:32:0x0095, B:33:0x009b, B:13:0x0034), top: B:52:0x0034 }] */
        /* JADX WARN: Code duplicated, block: B:33:0x009b A[Catch: all -> 0x0092, TryCatch #1 {all -> 0x0092, blocks: (B:25:0x006d, B:27:0x0071, B:29:0x0075, B:34:0x009e, B:35:0x00a7, B:32:0x0095, B:33:0x009b, B:13:0x0034), top: B:52:0x0034 }] */
        @Override // Sa.a
        public final Object t(Object obj) {
            N n10;
            String str;
            p053d9.a aVar;
            p pVar;
            PromiseImpl promiseImpl;
            CodedException unexpectedException;
            CodedException codedException;
            CodedException unexpectedException2;
            Object objE = Ra.b.e();
            int i10 = this.f17467x;
            if (i10 == 0) {
                Ma.r.b(obj);
                n10 = (N) this.f17468y;
                try {
                    p pVar2 = this.f17460A;
                    str = this.f17461B;
                    Object[] objArr = this.f17462C;
                    L9.c cVar = this.f17463D;
                    PromiseImpl promiseImpl2 = this.f17469z;
                    try {
                        p012ab.o oVar = pVar2.f17459h;
                        Object[] objArrC = U9.a.c(pVar2, objArr, cVar, false, 4, null);
                        this.f17468y = n10;
                        this.f17464u = pVar2;
                        this.f17465v = str;
                        this.f17466w = promiseImpl2;
                        this.f17467x = 1;
                        Object objR = oVar.r(n10, objArrC, this);
                        if (objR == objE) {
                            return objE;
                        }
                        promiseImpl = promiseImpl2;
                        obj = objR;
                        pVar = pVar2;
                    } catch (Throwable th) {
                        aVar = th;
                        pVar = pVar2;
                        if (!(aVar instanceof CodedException)) {
                            unexpectedException2 = (CodedException) aVar;
                        } else if (aVar instanceof p053d9.a) {
                            String strA = aVar.a();
                            p026bb.n.f(strA, "getCode(...)");
                            unexpectedException2 = new CodedException(strA, aVar.getMessage(), aVar.getCause());
                        } else {
                            unexpectedException2 = new UnexpectedException(aVar);
                        }
                        throw new T9.o(pVar.g(), str, unexpectedException2);
                    }
                } catch (Throwable th2) {
                    if (this.f17469z.getWasSettled()) {
                        throw th2;
                    }
                    PromiseImpl promiseImpl3 = this.f17469z;
                    if (th2 instanceof CodedException) {
                        codedException = (CodedException) th2;
                    } else {
                        if (th2 instanceof p053d9.a) {
                            p053d9.a aVar2 = (p053d9.a) th2;
                            String strA2 = aVar2.a();
                            p026bb.n.f(strA2, "getCode(...)");
                            unexpectedException = new CodedException(strA2, aVar2.getMessage(), aVar2.getCause());
                        } else {
                            unexpectedException = new UnexpectedException(th2);
                        }
                        codedException = unexpectedException;
                    }
                    promiseImpl3.h(codedException);
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                promiseImpl = (PromiseImpl) this.f17466w;
                str = (String) this.f17465v;
                pVar = (p) this.f17464u;
                n10 = (N) this.f17468y;
                try {
                    Ma.r.b(obj);
                } catch (Throwable th3) {
                    aVar = th3;
                    if (!(aVar instanceof CodedException)) {
                        unexpectedException2 = (CodedException) aVar;
                    } else if (aVar instanceof p053d9.a) {
                        String strA3 = aVar.a();
                        p026bb.n.f(strA3, "getCode(...)");
                        unexpectedException2 = new CodedException(strA3, aVar.getMessage(), aVar.getCause());
                    } else {
                        unexpectedException2 = new UnexpectedException(aVar);
                    }
                    throw new T9.o(pVar.g(), str, unexpectedException2);
                }
            }
            if (O.g(n10)) {
                promiseImpl.resolve(obj);
            }
            D d10 = D.f10906a;
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((a) m(n10, eVar)).t(D.f10906a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(String str, C1967b[] c1967bArr, p012ab.o oVar) {
        super(str, c1967bArr);
        p026bb.n.g(str, "name");
        p026bb.n.g(c1967bArr, "desiredArgsTypes");
        p026bb.n.g(oVar, "body");
        this.f17459h = oVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(WeakReference weakReference, String str, p pVar, L9.c cVar, Object[] objArr, PromiseImpl promiseImpl) {
        N nV;
        p026bb.n.g(objArr, "args");
        p026bb.n.g(promiseImpl, "promiseImpl");
        k kVarM = pVar.m();
        if (kVarM == m.MAIN) {
            nV = cVar.u();
        } else {
            if (kVarM != m.DEFAULT) {
                throw new Ma.n();
            }
            nV = cVar.v();
        }
        AbstractC3149k.d(nV, null, null, new a(promiseImpl, pVar, str, objArr, cVar, null), 3, null);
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
        jSDecoratorsBridgingObject.registerAsyncFunction(strG, zI, zJ, (ExpectedType[]) arrayList.toArray(new ExpectedType[0]), new JNIAsyncFunctionBody() { // from class: U9.o
            @Override // expo.modules.kotlin.jni.JNIAsyncFunctionBody
            public final void invoke(Object[] objArr, PromiseImpl promiseImpl) {
                p.q(weakReferenceA, str, this, cVar, objArr, promiseImpl);
            }
        });
    }
}
