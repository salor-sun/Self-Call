package p112hc;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.jvm.functions.Function1;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public class f implements p112hc.n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f37332d = q.c1(f.class.getCanonicalName(), ".", "");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p112hc.n f37333e = new a("NO_LOCKS", InterfaceC0485f.f37342a, p112hc.e.f37331b);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final p112hc.k f37334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0485f f37335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f37336c;

    static class a extends f {
        a(String str, InterfaceC0485f interfaceC0485f, p112hc.k kVar) {
            super(str, interfaceC0485f, kVar, null);
        }

        private static /* synthetic */ void j(int i10) {
            String str = i10 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i10 != 1 ? 3 : 2];
            if (i10 != 1) {
                objArr[0] = "source";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$1";
            }
            if (i10 != 1) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$1";
            } else {
                objArr[1] = "recursionDetectedDefault";
            }
            if (i10 != 1) {
                objArr[2] = "recursionDetectedDefault";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 1) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // p112hc.f
        protected o p(String str, Object obj) {
            if (str == null) {
                j(0);
            }
            o oVarA = o.a();
            if (oVarA == null) {
                j(1);
            }
            return oVarA;
        }
    }

    class b extends j {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ Object f37337t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(f fVar, p012ab.a aVar, Object obj) {
            super(fVar, aVar);
            this.f37337t = obj;
        }

        private static /* synthetic */ void a(int i10) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$4", "recursionDetected"));
        }

        @Override // hc.f.h
        protected o d(boolean z10) {
            o oVarD = o.d(this.f37337t);
            if (oVarD == null) {
                a(0);
            }
            return oVarD;
        }
    }

    class c extends k {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Function1 f37339u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Function1 f37340v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(f fVar, p012ab.a aVar, Function1 function1, Function1 function2) {
            super(fVar, aVar);
            this.f37339u = function1;
            this.f37340v = function2;
        }

        private static /* synthetic */ void a(int i10) {
            String str = i10 != 2 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[i10 != 2 ? 2 : 3];
            if (i10 != 2) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
            } else {
                objArr[0] = "value";
            }
            if (i10 != 2) {
                objArr[1] = "recursionDetected";
            } else {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
            }
            if (i10 == 2) {
                objArr[2] = "doPostCompute";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 2) {
                throw new IllegalArgumentException(str2);
            }
        }

        @Override // hc.f.h
        protected o d(boolean z10) {
            Function1 function1 = this.f37339u;
            if (function1 == null) {
                o oVarD = super.d(z10);
                if (oVarD == null) {
                    a(0);
                }
                return oVarD;
            }
            o oVarD2 = o.d(function1.c(Boolean.valueOf(z10)));
            if (oVarD2 == null) {
                a(1);
            }
            return oVarD2;
        }

        @Override // hc.f.i
        protected void e(Object obj) {
            if (obj == null) {
                a(2);
            }
            this.f37340v.c(obj);
        }
    }

    private static class d extends e implements p112hc.a {
        /* synthetic */ d(f fVar, ConcurrentMap concurrentMap, a aVar) {
            this(fVar, concurrentMap);
        }

        private static /* synthetic */ void b(int i10) {
            String str = i10 != 3 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i10 != 3 ? 3 : 2];
            if (i10 == 1) {
                objArr[0] = "map";
            } else if (i10 == 2) {
                objArr[0] = "computation";
            } else if (i10 != 3) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
            }
            if (i10 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
            } else {
                objArr[1] = "computeIfAbsent";
            }
            if (i10 == 2) {
                objArr[2] = "computeIfAbsent";
            } else if (i10 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 3) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // hc.f.e, p112hc.a
        public Object a(Object obj, p012ab.a aVar) {
            if (aVar == null) {
                b(2);
            }
            Object objA = super.a(obj, aVar);
            if (objA == null) {
                b(3);
            }
            return objA;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private d(f fVar, ConcurrentMap concurrentMap) {
            super(fVar, concurrentMap, null);
            if (fVar == null) {
                b(0);
            }
            if (concurrentMap == null) {
                b(1);
            }
        }
    }

    private static class e extends l implements p112hc.b {

        class a implements Function1 {
            a() {
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Object c(g gVar) {
                return gVar.f37344b.invoke();
            }
        }

        /* synthetic */ e(f fVar, ConcurrentMap concurrentMap, a aVar) {
            this(fVar, concurrentMap);
        }

        private static /* synthetic */ void b(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "map";
            } else if (i10 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "computation";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNullableValuesBasedOnMemoizedFunction";
            if (i10 != 2) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "computeIfAbsent";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        public Object a(Object obj, p012ab.a aVar) {
            if (aVar == null) {
                b(2);
            }
            return c(new g(obj, aVar));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private e(f fVar, ConcurrentMap concurrentMap) {
            super(fVar, concurrentMap, new a());
            if (fVar == null) {
                b(0);
            }
            if (concurrentMap == null) {
                b(1);
            }
        }
    }

    /* JADX INFO: renamed from: hc.f$f, reason: collision with other inner class name */
    public interface InterfaceC0485f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final InterfaceC0485f f37342a = new a();

        /* JADX INFO: renamed from: hc.f$f$a */
        static class a implements InterfaceC0485f {
            a() {
            }

            private static /* synthetic */ void b(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "throwable", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$ExceptionHandlingStrategy$1", "handleException"));
            }

            @Override // p112hc.f.InterfaceC0485f
            public RuntimeException a(Throwable th) {
                if (th == null) {
                    b(0);
                }
                throw p266sc.c.b(th);
            }
        }

        RuntimeException a(Throwable th);
    }

    private static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f37343a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p012ab.a f37344b;

        public g(Object obj, p012ab.a aVar) {
            this.f37343a = obj;
            this.f37344b = aVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && getClass() == obj.getClass() && this.f37343a.equals(((g) obj).f37343a);
        }

        public int hashCode() {
            return this.f37343a.hashCode();
        }
    }

    private static abstract class i extends h {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private volatile p112hc.l f37348t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(f fVar, p012ab.a aVar) {
            super(fVar, aVar);
            if (fVar == null) {
                a(0);
            }
            if (aVar == null) {
                a(1);
            }
            this.f37348t = null;
        }

        private static /* synthetic */ void a(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "computable";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValueWithPostCompute";
            objArr[2] = "<init>";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // hc.f.h
        protected final void b(Object obj) {
            this.f37348t = new p112hc.l(obj);
            try {
                e(obj);
            } finally {
                this.f37348t = null;
            }
        }

        protected abstract void e(Object obj);

        @Override // hc.f.h, p012ab.a
        public Object invoke() {
            p112hc.l lVar = this.f37348t;
            return (lVar == null || !lVar.b()) ? super.invoke() : lVar.a();
        }
    }

    private static class j extends h implements p112hc.i {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(f fVar, p012ab.a aVar) {
            super(fVar, aVar);
            if (fVar == null) {
                a(0);
            }
            if (aVar == null) {
                a(1);
            }
        }

        private static /* synthetic */ void a(int i10) {
            String str = i10 != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i10 != 2 ? 3 : 2];
            if (i10 == 1) {
                objArr[0] = "computable";
            } else if (i10 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
            }
            if (i10 != 2) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
            } else {
                objArr[1] = "invoke";
            }
            if (i10 != 2) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 2) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // hc.f.h, p012ab.a
        public Object invoke() {
            Object objInvoke = super.invoke();
            if (objInvoke == null) {
                a(2);
            }
            return objInvoke;
        }
    }

    private static abstract class k extends i implements p112hc.i {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(f fVar, p012ab.a aVar) {
            super(fVar, aVar);
            if (fVar == null) {
                a(0);
            }
            if (aVar == null) {
                a(1);
            }
        }

        private static /* synthetic */ void a(int i10) {
            String str = i10 != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i10 != 2 ? 3 : 2];
            if (i10 == 1) {
                objArr[0] = "computable";
            } else if (i10 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
            }
            if (i10 != 2) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
            } else {
                objArr[1] = "invoke";
            }
            if (i10 != 2) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 2) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // hc.f.i, hc.f.h, p012ab.a
        public Object invoke() {
            Object objInvoke = super.invoke();
            if (objInvoke == null) {
                a(2);
            }
            return objInvoke;
        }
    }

    private static class l implements p112hc.h {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final f f37349q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final ConcurrentMap f37350r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final Function1 f37351s;

        public l(f fVar, ConcurrentMap concurrentMap, Function1 function1) {
            if (fVar == null) {
                b(0);
            }
            if (concurrentMap == null) {
                b(1);
            }
            if (function1 == null) {
                b(2);
            }
            this.f37349q = fVar;
            this.f37350r = concurrentMap;
            this.f37351s = function1;
        }

        private static /* synthetic */ void b(int i10) {
            String str = (i10 == 3 || i10 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 3 || i10 == 4) ? 2 : 3];
            if (i10 == 1) {
                objArr[0] = "map";
            } else if (i10 == 2) {
                objArr[0] = "compute";
            } else if (i10 == 3 || i10 == 4) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
            } else {
                objArr[0] = "storageManager";
            }
            if (i10 == 3) {
                objArr[1] = "recursionDetected";
            } else if (i10 != 4) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
            } else {
                objArr[1] = "raceCondition";
            }
            if (i10 != 3 && i10 != 4) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 != 3 && i10 != 4) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        private AssertionError d(Object obj, Object obj2) {
            return (AssertionError) f.q(new AssertionError("Inconsistent key detected. " + n.COMPUTING + " is expected, was: " + obj2 + ", most probably race condition detected on input " + obj + " under " + this.f37349q));
        }

        private AssertionError e(Object obj, Object obj2) {
            AssertionError assertionError = (AssertionError) f.q(new AssertionError("Race condition detected on input " + obj + ". Old value is " + obj2 + " under " + this.f37349q));
            if (assertionError == null) {
                b(4);
            }
            return assertionError;
        }

        private AssertionError i(Object obj, Throwable th) {
            return (AssertionError) f.q(new AssertionError("Unable to remove " + obj + " under " + this.f37349q, th));
        }

        /* JADX WARN: Code duplicated, block: B:18:0x003e A[Catch: all -> 0x003b, PHI: r0
          0x003e: PHI (r0v8 java.lang.Object) = (r0v7 java.lang.Object), (r0v21 java.lang.Object) binds: [B:10:0x0020, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #1 {all -> 0x003b, blocks: (B:9:0x0018, B:11:0x0022, B:13:0x002f, B:18:0x003e, B:20:0x0042, B:22:0x004d, B:24:0x0054, B:34:0x007f, B:37:0x008b, B:39:0x008f, B:40:0x0093, B:41:0x0094, B:42:0x0096, B:47:0x009f, B:49:0x00ad, B:50:0x00b1, B:51:0x00b2, B:52:0x00bc, B:54:0x00c2, B:55:0x00cc, B:57:0x00ce, B:58:0x00d2, B:44:0x0098, B:45:0x009c, B:36:0x0085, B:53:0x00bd, B:27:0x005a, B:31:0x0079, B:32:0x007d), top: B:63:0x0018, inners: #0, #2, #3 }] */
        /* JADX WARN: Code duplicated, block: B:20:0x0042 A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:9:0x0018, B:11:0x0022, B:13:0x002f, B:18:0x003e, B:20:0x0042, B:22:0x004d, B:24:0x0054, B:34:0x007f, B:37:0x008b, B:39:0x008f, B:40:0x0093, B:41:0x0094, B:42:0x0096, B:47:0x009f, B:49:0x00ad, B:50:0x00b1, B:51:0x00b2, B:52:0x00bc, B:54:0x00c2, B:55:0x00cc, B:57:0x00ce, B:58:0x00d2, B:44:0x0098, B:45:0x009c, B:36:0x0085, B:53:0x00bd, B:27:0x005a, B:31:0x0079, B:32:0x007d), top: B:63:0x0018, inners: #0, #2, #3 }] */
        /* JADX WARN: Code duplicated, block: B:22:0x004d A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:9:0x0018, B:11:0x0022, B:13:0x002f, B:18:0x003e, B:20:0x0042, B:22:0x004d, B:24:0x0054, B:34:0x007f, B:37:0x008b, B:39:0x008f, B:40:0x0093, B:41:0x0094, B:42:0x0096, B:47:0x009f, B:49:0x00ad, B:50:0x00b1, B:51:0x00b2, B:52:0x00bc, B:54:0x00c2, B:55:0x00cc, B:57:0x00ce, B:58:0x00d2, B:44:0x0098, B:45:0x009c, B:36:0x0085, B:53:0x00bd, B:27:0x005a, B:31:0x0079, B:32:0x007d), top: B:63:0x0018, inners: #0, #2, #3 }] */
        /* JADX WARN: Code duplicated, block: B:23:0x0052 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:24:0x0054 A[Catch: all -> 0x003b, TRY_LEAVE, TryCatch #1 {all -> 0x003b, blocks: (B:9:0x0018, B:11:0x0022, B:13:0x002f, B:18:0x003e, B:20:0x0042, B:22:0x004d, B:24:0x0054, B:34:0x007f, B:37:0x008b, B:39:0x008f, B:40:0x0093, B:41:0x0094, B:42:0x0096, B:47:0x009f, B:49:0x00ad, B:50:0x00b1, B:51:0x00b2, B:52:0x00bc, B:54:0x00c2, B:55:0x00cc, B:57:0x00ce, B:58:0x00d2, B:44:0x0098, B:45:0x009c, B:36:0x0085, B:53:0x00bd, B:27:0x005a, B:31:0x0079, B:32:0x007d), top: B:63:0x0018, inners: #0, #2, #3 }] */
        /* JADX WARN: Code duplicated, block: B:26:0x0059  */
        /* JADX WARN: Code duplicated, block: B:29:0x0071  */
        /* JADX WARN: Code duplicated, block: B:31:0x0079 A[Catch: all -> 0x007e, TRY_ENTER, TryCatch #3 {all -> 0x007e, blocks: (B:27:0x005a, B:31:0x0079, B:32:0x007d), top: B:66:0x005a, outer: #1 }] */
        @Override // kotlin.jvm.functions.Function1
        public Object c(Object obj) {
            AssertionError assertionErrorE;
            Object objC;
            Object objPut;
            Object objD;
            o oVarF;
            Object obj2 = this.f37350r.get(obj);
            if (obj2 != null && obj2 != n.COMPUTING) {
                return p266sc.l.d(obj2);
            }
            this.f37349q.f37334a.lock();
            try {
                Object obj3 = this.f37350r.get(obj);
                n nVar = n.COMPUTING;
                if (obj3 == nVar) {
                    obj3 = n.RECURSION_WAS_DETECTED;
                    o oVarF2 = f(obj, true);
                    if (!oVarF2.c()) {
                        objD = oVarF2.b();
                    } else if (obj3 == n.RECURSION_WAS_DETECTED) {
                        oVarF = f(obj, false);
                        if (!oVarF.c()) {
                            objD = oVarF.b();
                        } else {
                            if (obj3 != null) {
                                assertionErrorE = null;
                                try {
                                    this.f37350r.put(obj, nVar);
                                    objC = this.f37351s.c(obj);
                                    objPut = this.f37350r.put(obj, p266sc.l.b(objC));
                                    if (objPut == nVar) {
                                        this.f37349q.f37334a.unlock();
                                        return objC;
                                    }
                                    assertionErrorE = e(obj, objPut);
                                    throw assertionErrorE;
                                } catch (Throwable th) {
                                    if (p266sc.c.a(th)) {
                                        try {
                                            Object objRemove = this.f37350r.remove(obj);
                                            if (objRemove != n.COMPUTING) {
                                                throw d(obj, objRemove);
                                            }
                                            throw th;
                                        } catch (Throwable th2) {
                                            throw i(obj, th2);
                                        }
                                    }
                                    if (th != assertionErrorE) {
                                        Object objPut2 = this.f37350r.put(obj, p266sc.l.c(th));
                                        if (objPut2 != n.COMPUTING) {
                                            throw e(obj, objPut2);
                                        }
                                        throw this.f37349q.f37335b.a(th);
                                    }
                                    try {
                                        this.f37350r.remove(obj);
                                        throw this.f37349q.f37335b.a(th);
                                    } catch (Throwable th3) {
                                        throw i(obj, th3);
                                    }
                                }
                                this.f37349q.f37334a.unlock();
                                throw th;
                            }
                            objD = p266sc.l.d(obj3);
                        }
                    } else {
                        if (obj3 != null) {
                            assertionErrorE = null;
                            this.f37350r.put(obj, nVar);
                            objC = this.f37351s.c(obj);
                            objPut = this.f37350r.put(obj, p266sc.l.b(objC));
                            if (objPut == nVar) {
                                this.f37349q.f37334a.unlock();
                                return objC;
                            }
                            assertionErrorE = e(obj, objPut);
                            throw assertionErrorE;
                            this.f37349q.f37334a.unlock();
                            throw th;
                        }
                        objD = p266sc.l.d(obj3);
                    }
                } else if (obj3 == n.RECURSION_WAS_DETECTED) {
                    oVarF = f(obj, false);
                    if (!oVarF.c()) {
                        objD = oVarF.b();
                    } else {
                        if (obj3 != null) {
                            assertionErrorE = null;
                            this.f37350r.put(obj, nVar);
                            objC = this.f37351s.c(obj);
                            objPut = this.f37350r.put(obj, p266sc.l.b(objC));
                            if (objPut == nVar) {
                                this.f37349q.f37334a.unlock();
                                return objC;
                            }
                            assertionErrorE = e(obj, objPut);
                            throw assertionErrorE;
                            this.f37349q.f37334a.unlock();
                            throw th;
                        }
                        objD = p266sc.l.d(obj3);
                    }
                } else {
                    if (obj3 != null) {
                        assertionErrorE = null;
                        this.f37350r.put(obj, nVar);
                        objC = this.f37351s.c(obj);
                        objPut = this.f37350r.put(obj, p266sc.l.b(objC));
                        if (objPut == nVar) {
                            this.f37349q.f37334a.unlock();
                            return objC;
                        }
                        assertionErrorE = e(obj, objPut);
                        throw assertionErrorE;
                        this.f37349q.f37334a.unlock();
                        throw th;
                    }
                    objD = p266sc.l.d(obj3);
                }
                this.f37349q.f37334a.unlock();
                return objD;
            } catch (Throwable th4) {
                this.f37349q.f37334a.unlock();
                throw th4;
            }
        }

        protected o f(Object obj, boolean z10) {
            o oVarP = this.f37349q.p("", obj);
            if (oVarP == null) {
                b(3);
            }
            return oVarP;
        }

        @Override // p112hc.h
        public boolean v(Object obj) {
            Object obj2 = this.f37350r.get(obj);
            return (obj2 == null || obj2 == n.COMPUTING) ? false : true;
        }
    }

    private static class m extends l implements p112hc.g {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(f fVar, ConcurrentMap concurrentMap, Function1 function1) {
            super(fVar, concurrentMap, function1);
            if (fVar == null) {
                b(0);
            }
            if (concurrentMap == null) {
                b(1);
            }
            if (function1 == null) {
                b(2);
            }
        }

        private static /* synthetic */ void b(int i10) {
            String str = i10 != 3 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i10 != 3 ? 3 : 2];
            if (i10 == 1) {
                objArr[0] = "map";
            } else if (i10 == 2) {
                objArr[0] = "compute";
            } else if (i10 != 3) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull";
            }
            if (i10 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull";
            } else {
                objArr[1] = "invoke";
            }
            if (i10 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 3) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // hc.f.l, kotlin.jvm.functions.Function1
        public Object c(Object obj) {
            Object objC = super.c(obj);
            if (objC == null) {
                b(3);
            }
            return objC;
        }
    }

    private enum n {
        NOT_COMPUTED,
        COMPUTING,
        RECURSION_WAS_DETECTED
    }

    private static class o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f37356a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f37357b;

        private o(Object obj, boolean z10) {
            this.f37356a = obj;
            this.f37357b = z10;
        }

        public static o a() {
            return new o(null, true);
        }

        public static o d(Object obj) {
            return new o(obj, false);
        }

        public Object b() {
            return this.f37356a;
        }

        public boolean c() {
            return this.f37357b;
        }

        public String toString() {
            return c() ? "FALL_THROUGH" : String.valueOf(this.f37356a);
        }
    }

    /* synthetic */ f(String str, InterfaceC0485f interfaceC0485f, p112hc.k kVar, a aVar) {
        this(str, interfaceC0485f, kVar);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0065  */
    private static /* synthetic */ void j(int i10) {
        String str = (i10 == 10 || i10 == 13 || i10 == 20 || i10 == 37) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 10 || i10 == 13 || i10 == 20 || i10 == 37) ? 2 : 3];
        if (i10 == 1 || i10 == 3 || i10 == 5) {
            objArr[0] = "exceptionHandlingStrategy";
        } else if (i10 != 6) {
            switch (i10) {
                case 8:
                    objArr[0] = "exceptionHandlingStrategy";
                    break;
                case 9:
                case 11:
                case 14:
                case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                case 19:
                case 21:
                    objArr[0] = "compute";
                    break;
                case 10:
                case 13:
                case 20:
                case 37:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager";
                    break;
                case 12:
                case 17:
                case 25:
                case 27:
                    objArr[0] = "onRecursiveCall";
                    break;
                case 15:
                case 18:
                case 22:
                    objArr[0] = "map";
                    break;
                case 23:
                case 24:
                case 26:
                case 28:
                case 30:
                case 31:
                case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                case 34:
                    objArr[0] = "computable";
                    break;
                case 29:
                case 33:
                    objArr[0] = "postCompute";
                    break;
                case 35:
                    objArr[0] = "source";
                    break;
                case 36:
                    objArr[0] = "throwable";
                    break;
                default:
                    objArr[0] = "debugText";
                    break;
            }
        } else {
            objArr[0] = "lock";
        }
        if (i10 == 10 || i10 == 13) {
            objArr[1] = "createMemoizedFunction";
        } else if (i10 == 20) {
            objArr[1] = "createMemoizedFunctionWithNullableValues";
        } else if (i10 != 37) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager";
        } else {
            objArr[1] = "sanitizeStackTrace";
        }
        switch (i10) {
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 5:
            case 6:
                objArr[2] = "<init>";
                break;
            case 7:
            case 8:
                objArr[2] = "replaceExceptionHandling";
                break;
            case 9:
            case 11:
            case 12:
            case 14:
            case 15:
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
            case 17:
            case 18:
                objArr[2] = "createMemoizedFunction";
                break;
            case 10:
            case 13:
            case 20:
            case 37:
                break;
            case 19:
            case 21:
            case 22:
                objArr[2] = "createMemoizedFunctionWithNullableValues";
                break;
            case 23:
            case 24:
            case 25:
                objArr[2] = "createLazyValue";
                break;
            case 26:
            case 27:
                objArr[2] = "createRecursionTolerantLazyValue";
                break;
            case 28:
            case 29:
                objArr[2] = "createLazyValueWithPostCompute";
                break;
            case 30:
                objArr[2] = "createNullableLazyValue";
                break;
            case 31:
                objArr[2] = "createRecursionTolerantNullableLazyValue";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
            case 33:
                objArr[2] = "createNullableLazyValueWithPostCompute";
                break;
            case 34:
                objArr[2] = "compute";
                break;
            case 35:
                objArr[2] = "recursionDetectedDefault";
                break;
            case 36:
                objArr[2] = "sanitizeStackTrace";
                break;
            default:
                objArr[2] = "createWithExceptionHandling";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 10 && i10 != 13 && i10 != 20 && i10 != 37) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    private static ConcurrentMap m() {
        return new ConcurrentHashMap(3, 1.0f, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Throwable q(Throwable th) {
        if (th == null) {
            j(36);
        }
        StackTraceElement[] stackTrace = th.getStackTrace();
        int length = stackTrace.length;
        int i10 = 0;
        while (i10 < length) {
            if (!stackTrace[i10].getClassName().startsWith(f37332d)) {
                List listSubList = Arrays.asList(stackTrace).subList(i10, length);
                th.setStackTrace((StackTraceElement[]) listSubList.toArray(new StackTraceElement[listSubList.size()]));
                return th;
            }
            i10++;
        }
        i10 = -1;
        List listSubList2 = Arrays.asList(stackTrace).subList(i10, length);
        th.setStackTrace((StackTraceElement[]) listSubList2.toArray(new StackTraceElement[listSubList2.size()]));
        return th;
    }

    @Override // p112hc.n
    public p112hc.a a() {
        return new d(this, m(), null);
    }

    @Override // p112hc.n
    public p112hc.i b(p012ab.a aVar, Function1 function1, Function1 function2) {
        if (aVar == null) {
            j(28);
        }
        if (function2 == null) {
            j(29);
        }
        return new c(this, aVar, function1, function2);
    }

    @Override // p112hc.n
    public p112hc.i c(p012ab.a aVar) {
        if (aVar == null) {
            j(23);
        }
        return new j(this, aVar);
    }

    @Override // p112hc.n
    public Object d(p012ab.a aVar) {
        if (aVar == null) {
            j(34);
        }
        this.f37334a.lock();
        try {
            Object objInvoke = aVar.invoke();
            this.f37334a.unlock();
            return objInvoke;
        } catch (Throwable th) {
            try {
                throw this.f37335b.a(th);
            } catch (Throwable th2) {
                this.f37334a.unlock();
                throw th2;
            }
        }
    }

    @Override // p112hc.n
    public p112hc.h e(Function1 function1) {
        if (function1 == null) {
            j(19);
        }
        p112hc.h hVarO = o(function1, m());
        if (hVarO == null) {
            j(20);
        }
        return hVarO;
    }

    @Override // p112hc.n
    public p112hc.i f(p012ab.a aVar, Object obj) {
        if (aVar == null) {
            j(26);
        }
        if (obj == null) {
            j(27);
        }
        return new b(this, aVar, obj);
    }

    @Override // p112hc.n
    public p112hc.b g() {
        return new e(this, m(), null);
    }

    @Override // p112hc.n
    public p112hc.j h(p012ab.a aVar) {
        if (aVar == null) {
            j(30);
        }
        return new h(this, aVar);
    }

    @Override // p112hc.n
    public p112hc.g i(Function1 function1) {
        if (function1 == null) {
            j(9);
        }
        p112hc.g gVarN = n(function1, m());
        if (gVarN == null) {
            j(10);
        }
        return gVarN;
    }

    public p112hc.g n(Function1 function1, ConcurrentMap concurrentMap) {
        if (function1 == null) {
            j(14);
        }
        if (concurrentMap == null) {
            j(15);
        }
        return new m(this, concurrentMap, function1);
    }

    public p112hc.h o(Function1 function1, ConcurrentMap concurrentMap) {
        if (function1 == null) {
            j(21);
        }
        if (concurrentMap == null) {
            j(22);
        }
        return new l(this, concurrentMap, function1);
    }

    protected o p(String str, Object obj) {
        String str2;
        if (str == null) {
            j(35);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Recursion detected ");
        sb2.append(str);
        if (obj == null) {
            str2 = "";
        } else {
            str2 = "on input: " + obj;
        }
        sb2.append(str2);
        sb2.append(" under ");
        sb2.append(this);
        throw ((AssertionError) q(new AssertionError(sb2.toString())));
    }

    public String toString() {
        return getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + " (" + this.f37336c + ")";
    }

    private f(String str, InterfaceC0485f interfaceC0485f, p112hc.k kVar) {
        if (str == null) {
            j(4);
        }
        if (interfaceC0485f == null) {
            j(5);
        }
        if (kVar == null) {
            j(6);
        }
        this.f37334a = kVar;
        this.f37335b = interfaceC0485f;
        this.f37336c = str;
    }

    public f(String str) {
        this(str, (Runnable) null, (Function1) null);
    }

    public f(String str, Runnable runnable, Function1 function1) {
        this(str, InterfaceC0485f.f37342a, p112hc.k.f37358a.a(runnable, function1));
    }

    private static class h implements p112hc.j {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final f f37345q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final p012ab.a f37346r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private volatile Object f37347s;

        public h(f fVar, p012ab.a aVar) {
            if (fVar == null) {
                a(0);
            }
            if (aVar == null) {
                a(1);
            }
            this.f37347s = n.NOT_COMPUTED;
            this.f37345q = fVar;
            this.f37346r = aVar;
        }

        private static /* synthetic */ void a(int i10) {
            String str = (i10 == 2 || i10 == 3) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 2 || i10 == 3) ? 2 : 3];
            if (i10 == 1) {
                objArr[0] = "computable";
            } else if (i10 == 2 || i10 == 3) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
            } else {
                objArr[0] = "storageManager";
            }
            if (i10 == 2) {
                objArr[1] = "recursionDetected";
            } else if (i10 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
            } else {
                objArr[1] = "renderDebugInformation";
            }
            if (i10 != 2 && i10 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 != 2 && i10 != 3) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        protected o d(boolean z10) {
            o oVarP = this.f37345q.p("in a lazy value", null);
            if (oVarP == null) {
                a(2);
            }
            return oVarP;
        }

        /* JADX WARN: Code duplicated, block: B:19:0x003e A[Catch: all -> 0x0024, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x0012, B:9:0x0018, B:14:0x0026, B:16:0x002a, B:18:0x0039, B:19:0x003e, B:21:0x0042, B:23:0x004d, B:24:0x0052, B:28:0x0061, B:30:0x0067, B:32:0x006d, B:33:0x0073, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0054), top: B:41:0x0012, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:21:0x0042 A[Catch: all -> 0x0024, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x0012, B:9:0x0018, B:14:0x0026, B:16:0x002a, B:18:0x0039, B:19:0x003e, B:21:0x0042, B:23:0x004d, B:24:0x0052, B:28:0x0061, B:30:0x0067, B:32:0x006d, B:33:0x0073, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0054), top: B:41:0x0012, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:23:0x004d A[Catch: all -> 0x0024, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x0012, B:9:0x0018, B:14:0x0026, B:16:0x002a, B:18:0x0039, B:19:0x003e, B:21:0x0042, B:23:0x004d, B:24:0x0052, B:28:0x0061, B:30:0x0067, B:32:0x006d, B:33:0x0073, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0054), top: B:41:0x0012, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:24:0x0052 A[Catch: all -> 0x0024, TRY_LEAVE, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x0012, B:9:0x0018, B:14:0x0026, B:16:0x002a, B:18:0x0039, B:19:0x003e, B:21:0x0042, B:23:0x004d, B:24:0x0052, B:28:0x0061, B:30:0x0067, B:32:0x006d, B:33:0x0073, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0054), top: B:41:0x0012, inners: #0 }] */
        @Override // p012ab.a
        public Object invoke() {
            Object objInvoke;
            o oVarD;
            Object obj = this.f37347s;
            if (!(obj instanceof n)) {
                return p266sc.l.f(obj);
            }
            this.f37345q.f37334a.lock();
            try {
                Object obj2 = this.f37347s;
                if (obj2 instanceof n) {
                    n nVar = n.COMPUTING;
                    if (obj2 == nVar) {
                        this.f37347s = n.RECURSION_WAS_DETECTED;
                        o oVarD2 = d(true);
                        if (!oVarD2.c()) {
                            objInvoke = oVarD2.b();
                        } else if (obj2 == n.RECURSION_WAS_DETECTED) {
                            oVarD = d(false);
                            if (oVarD.c()) {
                                this.f37347s = nVar;
                                try {
                                    objInvoke = this.f37346r.invoke();
                                    b(objInvoke);
                                    this.f37347s = objInvoke;
                                } catch (Throwable th) {
                                    if (p266sc.c.a(th)) {
                                        this.f37347s = n.NOT_COMPUTED;
                                        throw th;
                                    }
                                    if (this.f37347s == n.COMPUTING) {
                                        this.f37347s = p266sc.l.c(th);
                                    }
                                    throw this.f37345q.f37335b.a(th);
                                }
                            } else {
                                objInvoke = oVarD.b();
                            }
                        } else {
                            this.f37347s = nVar;
                            objInvoke = this.f37346r.invoke();
                            b(objInvoke);
                            this.f37347s = objInvoke;
                        }
                    } else if (obj2 == n.RECURSION_WAS_DETECTED) {
                        oVarD = d(false);
                        if (oVarD.c()) {
                            objInvoke = oVarD.b();
                        } else {
                            this.f37347s = nVar;
                            objInvoke = this.f37346r.invoke();
                            b(objInvoke);
                            this.f37347s = objInvoke;
                        }
                    } else {
                        this.f37347s = nVar;
                        objInvoke = this.f37346r.invoke();
                        b(objInvoke);
                        this.f37347s = objInvoke;
                    }
                } else {
                    objInvoke = p266sc.l.f(obj2);
                }
                this.f37345q.f37334a.unlock();
                return objInvoke;
            } catch (Throwable th2) {
                this.f37345q.f37334a.unlock();
                throw th2;
            }
        }

        public boolean q() {
            return (this.f37347s == n.NOT_COMPUTED || this.f37347s == n.COMPUTING) ? false : true;
        }

        protected void b(Object obj) {
        }
    }
}
