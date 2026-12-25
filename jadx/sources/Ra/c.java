package Ra;

import Ma.r;
import Qa.e;
import Qa.i;
import Sa.h;
import Sa.j;
import kotlin.jvm.functions.Function2;
import p026bb.J;
import p026bb.n;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    public static final class a extends j {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f15577r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Function2 f15578s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ Object f15579t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(e eVar, Function2 function2, Object obj) {
            super(eVar);
            this.f15578s = function2;
            this.f15579t = obj;
            n.e(eVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // Sa.a
        protected Object t(Object obj) {
            int i10 = this.f15577r;
            if (i10 == 0) {
                this.f15577r = 1;
                r.b(obj);
                n.e(this.f15578s, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
                return ((Function2) J.e(this.f15578s, 2)).w(this.f15579t, this);
            }
            if (i10 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f15577r = 2;
            r.b(obj);
            return obj;
        }
    }

    public static final class b extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f15580t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Function2 f15581u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Object f15582v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(e eVar, i iVar, Function2 function2, Object obj) {
            super(eVar, iVar);
            this.f15581u = function2;
            this.f15582v = obj;
            n.e(eVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // Sa.a
        protected Object t(Object obj) {
            int i10 = this.f15580t;
            if (i10 == 0) {
                this.f15580t = 1;
                r.b(obj);
                n.e(this.f15581u, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
                return ((Function2) J.e(this.f15581u, 2)).w(this.f15582v, this);
            }
            if (i10 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f15580t = 2;
            r.b(obj);
            return obj;
        }
    }

    /* JADX INFO: renamed from: Ra.c$c, reason: collision with other inner class name */
    public static final class C0216c extends j {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0216c(e eVar) {
            super(eVar);
            n.e(eVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // Sa.a
        protected Object t(Object obj) {
            r.b(obj);
            return obj;
        }
    }

    public static final class d extends Sa.d {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(e eVar, i iVar) {
            super(eVar, iVar);
            n.e(eVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // Sa.a
        protected Object t(Object obj) {
            r.b(obj);
            return obj;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static e a(Function2 function2, Object obj, e eVar) {
        n.g(function2, "<this>");
        n.g(eVar, "completion");
        e eVarA = h.a(eVar);
        if (function2 instanceof Sa.a) {
            return ((Sa.a) function2).m(obj, eVarA);
        }
        i iVarA = eVarA.a();
        return iVarA == Qa.j.f13810q ? new a(eVarA, function2, obj) : new b(eVarA, iVarA, function2, obj);
    }

    private static final e b(e eVar) {
        i iVarA = eVar.a();
        return iVarA == Qa.j.f13810q ? new C0216c(eVar) : new d(eVar, iVarA);
    }

    public static e c(e eVar) {
        e eVarX;
        n.g(eVar, "<this>");
        Sa.d dVar = eVar instanceof Sa.d ? (Sa.d) eVar : null;
        return (dVar == null || (eVarX = dVar.x()) == null) ? eVar : eVarX;
    }

    public static Object d(Function2 function2, Object obj, e eVar) {
        n.g(function2, "<this>");
        n.g(eVar, "completion");
        return ((Function2) J.e(function2, 2)).w(obj, b(h.a(eVar)));
    }
}
