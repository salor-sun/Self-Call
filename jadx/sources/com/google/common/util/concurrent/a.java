package com.google.common.util.concurrent;

import com.google.android.gms.internal.play_billing.AbstractC2288z0;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a extends p080f8.a implements o {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final boolean f33143t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final n f33144u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final b f33145v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final Object f33146w;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private volatile Object f33147q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private volatile e f33148r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private volatile l f33149s;

    private static abstract class b {
        private b() {
        }

        abstract boolean a(a aVar, e eVar, e eVar2);

        abstract boolean b(a aVar, Object obj, Object obj2);

        abstract boolean c(a aVar, l lVar, l lVar2);

        abstract e d(a aVar, e eVar);

        abstract l e(a aVar, l lVar);

        abstract void f(l lVar, l lVar2);

        abstract void g(l lVar, Thread thread);
    }

    private static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final c f33150c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final c f33151d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f33152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Throwable f33153b;

        static {
            if (a.f33143t) {
                f33151d = null;
                f33150c = null;
            } else {
                f33151d = new c(false, null);
                f33150c = new c(true, null);
            }
        }

        c(boolean z10, Throwable th) {
            this.f33152a = z10;
            this.f33153b = th;
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final d f33154b = new d(new C0431a("Failure occurred while trying to finish a future."));

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Throwable f33155a;

        /* JADX INFO: renamed from: com.google.common.util.concurrent.a$d$a, reason: collision with other inner class name */
        class C0431a extends Throwable {
            C0431a(String str) {
                super(str);
            }

            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        d(Throwable th) {
            this.f33155a = (Throwable) p009a8.l.j(th);
        }
    }

    private static final class f extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f33160a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f33161b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f33162c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f33163d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f33164e;

        f(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
            super();
            this.f33160a = atomicReferenceFieldUpdater;
            this.f33161b = atomicReferenceFieldUpdater2;
            this.f33162c = atomicReferenceFieldUpdater3;
            this.f33163d = atomicReferenceFieldUpdater4;
            this.f33164e = atomicReferenceFieldUpdater5;
        }

        @Override // com.google.common.util.concurrent.a.b
        boolean a(a aVar, e eVar, e eVar2) {
            return androidx.concurrent.futures.b.a(this.f33163d, aVar, eVar, eVar2);
        }

        @Override // com.google.common.util.concurrent.a.b
        boolean b(a aVar, Object obj, Object obj2) {
            return androidx.concurrent.futures.b.a(this.f33164e, aVar, obj, obj2);
        }

        @Override // com.google.common.util.concurrent.a.b
        boolean c(a aVar, l lVar, l lVar2) {
            return androidx.concurrent.futures.b.a(this.f33162c, aVar, lVar, lVar2);
        }

        @Override // com.google.common.util.concurrent.a.b
        e d(a aVar, e eVar) {
            return (e) this.f33163d.getAndSet(aVar, eVar);
        }

        @Override // com.google.common.util.concurrent.a.b
        l e(a aVar, l lVar) {
            return (l) this.f33162c.getAndSet(aVar, lVar);
        }

        @Override // com.google.common.util.concurrent.a.b
        void f(l lVar, l lVar2) {
            this.f33161b.lazySet(lVar, lVar2);
        }

        @Override // com.google.common.util.concurrent.a.b
        void g(l lVar, Thread thread) {
            this.f33160a.lazySet(lVar, thread);
        }
    }

    private static final class g implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final a f33165q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final o f33166r;

        g(a aVar, o oVar) {
            this.f33165q = aVar;
            this.f33166r = oVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f33165q.f33147q != this) {
                return;
            }
            if (a.f33145v.b(this.f33165q, this, a.y(this.f33166r))) {
                a.v(this.f33165q, false);
            }
        }
    }

    private static final class h extends b {
        private h() {
            super();
        }

        @Override // com.google.common.util.concurrent.a.b
        boolean a(a aVar, e eVar, e eVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f33148r != eVar) {
                        return false;
                    }
                    aVar.f33148r = eVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.a.b
        boolean b(a aVar, Object obj, Object obj2) {
            synchronized (aVar) {
                try {
                    if (aVar.f33147q != obj) {
                        return false;
                    }
                    aVar.f33147q = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.a.b
        boolean c(a aVar, l lVar, l lVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f33149s != lVar) {
                        return false;
                    }
                    aVar.f33149s = lVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.a.b
        e d(a aVar, e eVar) {
            e eVar2;
            synchronized (aVar) {
                try {
                    eVar2 = aVar.f33148r;
                    if (eVar2 != eVar) {
                        aVar.f33148r = eVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return eVar2;
        }

        @Override // com.google.common.util.concurrent.a.b
        l e(a aVar, l lVar) {
            l lVar2;
            synchronized (aVar) {
                try {
                    lVar2 = aVar.f33149s;
                    if (lVar2 != lVar) {
                        aVar.f33149s = lVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return lVar2;
        }

        @Override // com.google.common.util.concurrent.a.b
        void f(l lVar, l lVar2) {
            lVar.f33175b = lVar2;
        }

        @Override // com.google.common.util.concurrent.a.b
        void g(l lVar, Thread thread) {
            lVar.f33174a = thread;
        }
    }

    interface i extends o {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static abstract class j extends a implements i {
        j() {
        }

        @Override // com.google.common.util.concurrent.a, java.util.concurrent.Future
        public boolean cancel(boolean z10) {
            return super.cancel(z10);
        }

        @Override // com.google.common.util.concurrent.a, java.util.concurrent.Future
        public Object get() {
            return super.get();
        }

        @Override // com.google.common.util.concurrent.a, java.util.concurrent.Future
        public boolean isCancelled() {
            return super.isCancelled();
        }

        @Override // com.google.common.util.concurrent.a, java.util.concurrent.Future
        public final boolean isDone() {
            return super.isDone();
        }

        @Override // com.google.common.util.concurrent.a, com.google.common.util.concurrent.o
        public void l(Runnable runnable, Executor executor) {
            super.l(runnable, executor);
        }

        @Override // com.google.common.util.concurrent.a, java.util.concurrent.Future
        public final Object get(long j10, TimeUnit timeUnit) {
            return super.get(j10, timeUnit);
        }
    }

    private static final class k extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Unsafe f33167a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final long f33168b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final long f33169c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final long f33170d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final long f33171e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final long f33172f;

        /* JADX INFO: renamed from: com.google.common.util.concurrent.a$k$a, reason: collision with other inner class name */
        class C0432a implements PrivilegedExceptionAction {
            C0432a() {
            }

            @Override // java.security.PrivilegedExceptionAction
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Unsafe run() throws IllegalAccessException {
                for (Field field : Unsafe.class.getDeclaredFields()) {
                    field.setAccessible(true);
                    Object obj = field.get(null);
                    if (Unsafe.class.isInstance(obj)) {
                        return (Unsafe) Unsafe.class.cast(obj);
                    }
                }
                throw new NoSuchFieldError("the Unsafe");
            }
        }

        static {
            Unsafe unsafe;
            try {
                try {
                    unsafe = Unsafe.getUnsafe();
                } catch (PrivilegedActionException e10) {
                    throw new RuntimeException("Could not initialize intrinsics", e10.getCause());
                }
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new C0432a());
            }
            try {
                f33169c = unsafe.objectFieldOffset(a.class.getDeclaredField("s"));
                f33168b = unsafe.objectFieldOffset(a.class.getDeclaredField("r"));
                f33170d = unsafe.objectFieldOffset(a.class.getDeclaredField("q"));
                f33171e = unsafe.objectFieldOffset(l.class.getDeclaredField("a"));
                f33172f = unsafe.objectFieldOffset(l.class.getDeclaredField("b"));
                f33167a = unsafe;
            } catch (NoSuchFieldException e11) {
                throw new RuntimeException(e11);
            }
        }

        private k() {
            super();
        }

        @Override // com.google.common.util.concurrent.a.b
        boolean a(a aVar, e eVar, e eVar2) {
            return AbstractC2288z0.a(f33167a, aVar, f33168b, eVar, eVar2);
        }

        @Override // com.google.common.util.concurrent.a.b
        boolean b(a aVar, Object obj, Object obj2) {
            return AbstractC2288z0.a(f33167a, aVar, f33170d, obj, obj2);
        }

        @Override // com.google.common.util.concurrent.a.b
        boolean c(a aVar, l lVar, l lVar2) {
            return AbstractC2288z0.a(f33167a, aVar, f33169c, lVar, lVar2);
        }

        @Override // com.google.common.util.concurrent.a.b
        e d(a aVar, e eVar) {
            e eVar2;
            do {
                eVar2 = aVar.f33148r;
                if (eVar == eVar2) {
                    break;
                }
            } while (!a(aVar, eVar2, eVar));
            return eVar2;
        }

        @Override // com.google.common.util.concurrent.a.b
        l e(a aVar, l lVar) {
            l lVar2;
            do {
                lVar2 = aVar.f33149s;
                if (lVar == lVar2) {
                    break;
                }
            } while (!c(aVar, lVar2, lVar));
            return lVar2;
        }

        @Override // com.google.common.util.concurrent.a.b
        void f(l lVar, l lVar2) {
            f33167a.putObject(lVar, f33172f, lVar2);
        }

        @Override // com.google.common.util.concurrent.a.b
        void g(l lVar, Thread thread) {
            f33167a.putObject(lVar, f33171e, thread);
        }
    }

    private static final class l {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final l f33173c = new l(false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile Thread f33174a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile l f33175b;

        l(boolean z10) {
        }

        void a(l lVar) {
            a.f33145v.f(this, lVar);
        }

        void b() {
            Thread thread = this.f33174a;
            if (thread != null) {
                this.f33174a = null;
                LockSupport.unpark(thread);
            }
        }

        l() {
            a.f33145v.g(this, Thread.currentThread());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.util.logging.Logger] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.google.common.util.concurrent.a$a] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v3 */
    static {
        boolean z10;
        Throwable th;
        b fVar;
        try {
            z10 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z10 = false;
        }
        f33143t = z10;
        f33144u = new n(a.class);
        ?? r10 = 0;
        r10 = 0;
        try {
            fVar = new k();
            th = null;
        } catch (Error | Exception e10) {
            th = e10;
            try {
                fVar = new f(AtomicReferenceFieldUpdater.newUpdater(l.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(l.class, l.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a.class, l.class, "s"), AtomicReferenceFieldUpdater.newUpdater(a.class, e.class, "r"), AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "q"));
            } catch (Error | Exception e11) {
                h hVar = new h();
                r10 = e11;
                fVar = hVar;
            }
        }
        f33145v = fVar;
        if (r10 != 0) {
            n nVar = f33144u;
            Logger loggerA = nVar.a();
            Level level = Level.SEVERE;
            loggerA.log(level, "UnsafeAtomicHelper is broken!", th);
            nVar.a().log(level, "SafeAtomicHelper is broken!", r10);
        }
        f33146w = new Object();
    }

    protected a() {
    }

    private void C() {
        for (l lVarE = f33145v.e(this, l.f33173c); lVarE != null; lVarE = lVarE.f33175b) {
            lVarE.b();
        }
    }

    private void D(l lVar) {
        lVar.f33174a = null;
        while (true) {
            l lVar2 = this.f33149s;
            if (lVar2 == l.f33173c) {
                return;
            }
            l lVar3 = null;
            while (lVar2 != null) {
                l lVar4 = lVar2.f33175b;
                if (lVar2.f33174a != null) {
                    lVar3 = lVar2;
                } else if (lVar3 != null) {
                    lVar3.f33175b = lVar4;
                    if (lVar3.f33174a == null) {
                    }
                } else if (!f33145v.c(this, lVar2, lVar4)) {
                }
                lVar2 = lVar4;
            }
            return;
        }
    }

    private void n(StringBuilder sb2) {
        try {
            Object objZ = z(this);
            sb2.append("SUCCESS, result=[");
            r(sb2, objZ);
            sb2.append("]");
        } catch (CancellationException unused) {
            sb2.append("CANCELLED");
        } catch (ExecutionException e10) {
            sb2.append("FAILURE, cause=[");
            sb2.append(e10.getCause());
            sb2.append("]");
        } catch (Exception e11) {
            sb2.append("UNKNOWN, cause=[");
            sb2.append(e11.getClass());
            sb2.append(" thrown from get()]");
        }
    }

    private void p(StringBuilder sb2) {
        String strA;
        int length = sb2.length();
        sb2.append("PENDING");
        Object obj = this.f33147q;
        if (obj instanceof g) {
            sb2.append(", setFuture=[");
            s(sb2, ((g) obj).f33166r);
            sb2.append("]");
        } else {
            try {
                strA = p009a8.p.a(B());
            } catch (Exception | StackOverflowError e10) {
                strA = "Exception thrown from implementation: " + e10.getClass();
            }
            if (strA != null) {
                sb2.append(", info=[");
                sb2.append(strA);
                sb2.append("]");
            }
        }
        if (isDone()) {
            sb2.delete(length, sb2.length());
            n(sb2);
        }
    }

    private void r(StringBuilder sb2, Object obj) {
        if (obj == null) {
            sb2.append("null");
        } else {
            if (obj == this) {
                sb2.append("this future");
                return;
            }
            sb2.append(obj.getClass().getName());
            sb2.append("@");
            sb2.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    private void s(StringBuilder sb2, Object obj) {
        try {
            if (obj == this) {
                sb2.append("this future");
            } else {
                sb2.append(obj);
            }
        } catch (Exception e10) {
            e = e10;
            sb2.append("Exception thrown from implementation: ");
            sb2.append(e.getClass());
        } catch (StackOverflowError e11) {
            e = e11;
            sb2.append("Exception thrown from implementation: ");
            sb2.append(e.getClass());
        }
    }

    private static CancellationException t(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    private e u(e eVar) {
        e eVar2 = eVar;
        e eVarD = f33145v.d(this, e.f33156d);
        while (eVarD != null) {
            e eVar3 = eVarD.f33159c;
            eVarD.f33159c = eVar2;
            eVar2 = eVarD;
            eVarD = eVar3;
        }
        return eVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void v(a aVar, boolean z10) {
        e eVar = null;
        while (true) {
            aVar.C();
            if (z10) {
                aVar.A();
                z10 = false;
            }
            aVar.q();
            e eVarU = aVar.u(eVar);
            while (eVarU != null) {
                eVar = eVarU.f33159c;
                Runnable runnable = eVarU.f33157a;
                Objects.requireNonNull(runnable);
                Runnable runnable2 = runnable;
                if (runnable2 instanceof g) {
                    g gVar = (g) runnable2;
                    aVar = gVar.f33165q;
                    if (aVar.f33147q == gVar) {
                        if (f33145v.b(aVar, gVar, y(gVar.f33166r))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = eVarU.f33158b;
                    Objects.requireNonNull(executor);
                    w(runnable2, executor);
                }
                eVarU = eVar;
            }
            return;
        }
    }

    private static void w(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e10) {
            f33144u.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    private Object x(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw t("Task was cancelled.", ((c) obj).f33153b);
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f33155a);
        }
        return obj == f33146w ? s.b() : obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static Object y(o oVar) {
        Throwable thA;
        if (oVar instanceof i) {
            Object cVar = ((a) oVar).f33147q;
            if (cVar instanceof c) {
                c cVar2 = (c) cVar;
                if (cVar2.f33152a) {
                    cVar = cVar2.f33153b != null ? new c(false, cVar2.f33153b) : c.f33151d;
                }
            }
            Objects.requireNonNull(cVar);
            return cVar;
        }
        if ((oVar instanceof p080f8.a) && (thA = p080f8.b.a((p080f8.a) oVar)) != null) {
            return new d(thA);
        }
        boolean zIsCancelled = oVar.isCancelled();
        if ((!f33143t) && zIsCancelled) {
            c cVar3 = c.f33151d;
            Objects.requireNonNull(cVar3);
            return cVar3;
        }
        try {
            Object objZ = z(oVar);
            if (!zIsCancelled) {
                return objZ == null ? f33146w : objZ;
            }
            return new c(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + oVar));
        } catch (Error | Exception e10) {
            return new d(e10);
        } catch (CancellationException e11) {
            if (zIsCancelled) {
                return new c(false, e11);
            }
            return new d(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + oVar, e11));
        } catch (ExecutionException e12) {
            if (!zIsCancelled) {
                return new d(e12.getCause());
            }
            return new c(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + oVar, e12));
        }
    }

    private static Object z(Future future) {
        Object obj;
        boolean z10 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    protected void A() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected String B() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    protected boolean E(Object obj) {
        if (obj == null) {
            obj = f33146w;
        }
        if (!f33145v.b(this, null, obj)) {
            return false;
        }
        v(this, false);
        return true;
    }

    protected boolean F(Throwable th) {
        if (!f33145v.b(this, null, new d((Throwable) p009a8.l.j(th)))) {
            return false;
        }
        v(this, false);
        return true;
    }

    protected boolean G(o oVar) {
        d dVar;
        p009a8.l.j(oVar);
        Object obj = this.f33147q;
        if (obj == null) {
            if (oVar.isDone()) {
                if (!f33145v.b(this, null, y(oVar))) {
                    return false;
                }
                v(this, false);
                return true;
            }
            g gVar = new g(this, oVar);
            if (f33145v.b(this, null, gVar)) {
                try {
                    oVar.l(gVar, com.google.common.util.concurrent.d.INSTANCE);
                } catch (Throwable th) {
                    try {
                        dVar = new d(th);
                    } catch (Error | Exception unused) {
                        dVar = d.f33154b;
                    }
                    f33145v.b(this, gVar, dVar);
                }
                return true;
            }
            obj = this.f33147q;
        }
        if (obj instanceof c) {
            oVar.cancel(((c) obj).f33152a);
        }
        return false;
    }

    protected final boolean H() {
        Object obj = this.f33147q;
        return (obj instanceof c) && ((c) obj).f33152a;
    }

    @Override // p080f8.a
    protected final Throwable c() {
        if (!(this instanceof i)) {
            return null;
        }
        Object obj = this.f33147q;
        if (obj instanceof d) {
            return ((d) obj).f33155a;
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        c cVar;
        Object obj = this.f33147q;
        if (!(obj == null) && !(obj instanceof g)) {
            return false;
        }
        if (f33143t) {
            cVar = new c(z10, new CancellationException("Future.cancel() was called."));
        } else {
            cVar = z10 ? c.f33150c : c.f33151d;
            Objects.requireNonNull(cVar);
        }
        a aVar = this;
        boolean z11 = false;
        while (true) {
            if (f33145v.b(aVar, obj, cVar)) {
                v(aVar, z10);
                if (obj instanceof g) {
                    o oVar = ((g) obj).f33166r;
                    if (oVar instanceof i) {
                        aVar = (a) oVar;
                        obj = aVar.f33147q;
                        if ((obj == null) | (obj instanceof g)) {
                            z11 = true;
                        }
                    } else {
                        oVar.cancel(z10);
                    }
                }
                return true;
            }
            obj = aVar.f33147q;
            if (!(obj instanceof g)) {
                return z11;
            }
        }
    }

    @Override // java.util.concurrent.Future
    public Object get(long j10, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j10);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f33147q;
        if ((obj != null) && (!(obj instanceof g))) {
            return x(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            l lVar = this.f33149s;
            if (lVar != l.f33173c) {
                l lVar2 = new l();
                while (true) {
                    lVar2.a(lVar);
                    if (f33145v.c(this, lVar, lVar2)) {
                        do {
                            t.a(this, nanos);
                            if (Thread.interrupted()) {
                                D(lVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f33147q;
                            if ((obj2 != null) && (!(obj2 instanceof g))) {
                                return x(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        D(lVar2);
                        break;
                    }
                    lVar = this.f33149s;
                    if (lVar == l.f33173c) {
                    }
                }
            }
            Object obj3 = this.f33147q;
            Objects.requireNonNull(obj3);
            return x(obj3);
        }
        while (nanos > 0) {
            Object obj4 = this.f33147q;
            if ((obj4 != null) && (!(obj4 instanceof g))) {
                return x(obj4);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String str = "Waited " + j10 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String str2 = str + " (plus ";
            long j11 = -nanos;
            long jConvert = timeUnit.convert(j11, TimeUnit.NANOSECONDS);
            long nanos2 = j11 - timeUnit.toNanos(jConvert);
            boolean z10 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String str3 = str2 + jConvert + " " + lowerCase;
                if (z10) {
                    str3 = str3 + ",";
                }
                str2 = str3 + " ";
            }
            if (z10) {
                str2 = str2 + nanos2 + " nanoseconds ";
            }
            str = str2 + "delay)";
        }
        if (isDone()) {
            throw new TimeoutException(str + " but future completed as timeout expired");
        }
        throw new TimeoutException(str + " for " + string);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f33147q instanceof c;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        Object obj = this.f33147q;
        return (!(obj instanceof g)) & (obj != null);
    }

    @Override // com.google.common.util.concurrent.o
    public void l(Runnable runnable, Executor executor) {
        e eVar;
        p009a8.l.k(runnable, "Runnable was null.");
        p009a8.l.k(executor, "Executor was null.");
        if (!isDone() && (eVar = this.f33148r) != e.f33156d) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.f33159c = eVar;
                if (f33145v.a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.f33148r;
                }
            } while (eVar != e.f33156d);
        }
        w(runnable, executor);
    }

    protected void q() {
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb2.append(getClass().getSimpleName());
        } else {
            sb2.append(getClass().getName());
        }
        sb2.append('@');
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("[status=");
        if (isCancelled()) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            n(sb2);
        } else {
            p(sb2);
        }
        sb2.append("]");
        return sb2.toString();
    }

    private static final class e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final e f33156d = new e();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f33157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f33158b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        e f33159c;

        e(Runnable runnable, Executor executor) {
            this.f33157a = runnable;
            this.f33158b = executor;
        }

        e() {
            this.f33157a = null;
            this.f33158b = null;
        }
    }

    @Override // java.util.concurrent.Future
    public Object get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f33147q;
            if ((obj2 != null) & (!(obj2 instanceof g))) {
                return x(obj2);
            }
            l lVar = this.f33149s;
            if (lVar != l.f33173c) {
                l lVar2 = new l();
                do {
                    lVar2.a(lVar);
                    if (f33145v.c(this, lVar, lVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f33147q;
                            } else {
                                D(lVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof g))));
                        return x(obj);
                    }
                    lVar = this.f33149s;
                } while (lVar != l.f33173c);
            }
            Object obj3 = this.f33147q;
            Objects.requireNonNull(obj3);
            return x(obj3);
        }
        throw new InterruptedException();
    }
}
