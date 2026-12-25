package M8;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p336xc.AbstractC3139f;
import p336xc.AbstractC3149k;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O0 {

    static final class a extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f9843t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f9844u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f9845v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f9846w;

        a(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f9845v = obj;
            this.f9846w |= Integer.MIN_VALUE;
            return O0.c(null, null, this);
        }
    }

    static final class b extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f9847u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f9848v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Function1 f9849w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ Function1 f9850x;

        static final class a extends Sa.m implements Function2 {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f9851u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ Function1 f9852v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Function1 function1, Qa.e eVar) {
                super(2, eVar);
                this.f9852v = function1;
            }

            @Override // Sa.a
            public final Qa.e m(Object obj, Qa.e eVar) {
                return new a(this.f9852v, eVar);
            }

            @Override // Sa.a
            public final Object t(Object obj) {
                Object objD;
                Object objE = Ra.b.e();
                int i10 = this.f9851u;
                if (i10 == 0) {
                    Ma.r.b(obj);
                    Function1 function1 = this.f9852v;
                    this.f9851u = 1;
                    objD = O0.d(function1, this);
                    if (objD == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Ma.r.b(obj);
                    objD = ((Ma.q) obj).i();
                }
                return Ma.q.a(objD);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
            public final Object w(p336xc.N n10, Qa.e eVar) {
                return ((a) m(n10, eVar)).t(Ma.D.f10906a);
            }
        }

        /* JADX INFO: renamed from: M8.O0$b$b, reason: collision with other inner class name */
        static final class C0150b extends Sa.m implements Function2 {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f9853u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ Function1 f9854v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0150b(Function1 function1, Qa.e eVar) {
                super(2, eVar);
                this.f9854v = function1;
            }

            @Override // Sa.a
            public final Qa.e m(Object obj, Qa.e eVar) {
                return new C0150b(this.f9854v, eVar);
            }

            @Override // Sa.a
            public final Object t(Object obj) {
                Object objD;
                Object objE = Ra.b.e();
                int i10 = this.f9853u;
                if (i10 == 0) {
                    Ma.r.b(obj);
                    Function1 function1 = this.f9854v;
                    this.f9853u = 1;
                    objD = O0.d(function1, this);
                    if (objD == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Ma.r.b(obj);
                    objD = ((Ma.q) obj).i();
                }
                return Ma.q.a(objD);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
            public final Object w(p336xc.N n10, Qa.e eVar) {
                return ((C0150b) m(n10, eVar)).t(Ma.D.f10906a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Function1 function1, Function1 function2, Qa.e eVar) {
            super(2, eVar);
            this.f9849w = function1;
            this.f9850x = function2;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            b bVar = new b(this.f9849w, this.f9850x, eVar);
            bVar.f9848v = obj;
            return bVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            p336xc.N n10 = (p336xc.N) this.f9848v;
            Object objE = Ra.b.e();
            int i10 = this.f9847u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                return obj;
            }
            Ma.r.b(obj);
            p336xc.V[] vArr = {AbstractC3149k.b(n10, null, null, new a(this.f9849w, null), 3, null), AbstractC3149k.b(n10, null, null, new C0150b(this.f9850x, null), 3, null)};
            this.f9848v = Sa.l.a(n10);
            this.f9847u = 1;
            Object objB = AbstractC3139f.b(vArr, this);
            return objB == objE ? objE : objB;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(p336xc.N n10, Qa.e eVar) {
            return ((b) m(n10, eVar)).t(Ma.D.f10906a);
        }
    }

    static final class c extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f9855t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f9856u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f9857v;

        c(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f9856u = obj;
            this.f9857v |= Integer.MIN_VALUE;
            Object objD = O0.d(null, this);
            return objD == Ra.b.e() ? objD : Ma.q.a(objD);
        }
    }

    public static final Object b(Object obj, p012ab.a aVar, Function1 function1, p012ab.a aVar2) {
        Object obj2;
        p026bb.n.g(obj, "lock");
        p026bb.n.g(aVar, "current");
        p026bb.n.g(function1, "owns");
        p026bb.n.g(aVar2, "clear");
        synchronized (obj) {
            Object objInvoke = aVar.invoke();
            obj2 = null;
            if (objInvoke != null) {
                if (!((Boolean) function1.c(objInvoke)).booleanValue()) {
                    objInvoke = null;
                }
                if (objInvoke != null) {
                    aVar2.invoke();
                    obj2 = objInvoke;
                }
            }
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(Function1 function1, Function1 function2, Qa.e eVar) throws Throwable {
        a aVar;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i10 = aVar.f9846w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f9846w = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(eVar);
            }
        } else {
            aVar = new a(eVar);
        }
        Object objE = aVar.f9845v;
        Object objE2 = Ra.b.e();
        int i11 = aVar.f9846w;
        if (i11 == 0) {
            Ma.r.b(objE);
            b bVar = new b(function1, function2, null);
            aVar.f9843t = Sa.l.a(function1);
            aVar.f9844u = Sa.l.a(function2);
            aVar.f9846w = 1;
            objE = p336xc.O.e(bVar, aVar);
            if (objE == objE2) {
                return objE2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ma.r.b(objE);
        }
        List list = (List) objE;
        Object objI = ((Ma.q) list.get(0)).i();
        Object objI2 = ((Ma.q) list.get(1)).i();
        Throwable thD = Ma.q.d(objI);
        if (thD == null) {
            thD = Ma.q.d(objI2);
        }
        if (Ma.q.f(objI) && Ma.q.f(objI2)) {
            if (thD == null) {
                throw new IllegalStateException("Required value was null.");
            }
            throw thD;
        }
        if (Ma.q.f(objI)) {
            objI = null;
        }
        return new C1053b(objI, Ma.q.f(objI2) ? null : objI2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(Function1 function1, Qa.e eVar) {
        c cVar;
        if (eVar instanceof c) {
            cVar = (c) eVar;
            int i10 = cVar.f9857v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f9857v = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(eVar);
            }
        } else {
            cVar = new c(eVar);
        }
        Object objC = cVar.f9856u;
        Object objE = Ra.b.e();
        int i11 = cVar.f9857v;
        try {
            if (i11 == 0) {
                Ma.r.b(objC);
                Ma.q.a aVar = Ma.q.f10928r;
                cVar.f9855t = Sa.l.a(function1);
                cVar.f9857v = 1;
                objC = function1.c(cVar);
                if (objC == objE) {
                    return objE;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(objC);
            }
            return Ma.q.b(objC);
        } catch (Throwable th) {
            Ma.q.a aVar2 = Ma.q.f10928r;
            return Ma.q.b(Ma.r.a(f(null, th)));
        }
    }

    public static final EnumC1056c e(boolean z10, Set set, Set set2, EnumC1056c enumC1056c) {
        p026bb.n.g(set, "pendingPrograms");
        p026bb.n.g(set2, "attemptedPendingPrograms");
        p026bb.n.g(enumC1056c, "requestedMode");
        if (!z10) {
            return EnumC1056c.NONE;
        }
        set.removeAll(set2);
        return enumC1056c;
    }

    public static final Throwable f(Throwable th, Throwable th2) throws Throwable {
        p026bb.n.g(th2, "error");
        if ((th2 instanceof CancellationException) || (th2 instanceof Error) || (th2 instanceof T.x)) {
            throw th2;
        }
        return th == null ? th2 : th;
    }
}
