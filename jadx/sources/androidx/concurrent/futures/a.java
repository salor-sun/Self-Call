package androidx.concurrent.futures;

import com.google.common.util.concurrent.o;
import java.util.Locale;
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

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements o {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final boolean f22673t = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final Logger f22674u = Logger.getLogger(a.class.getName());

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final b f22675v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final Object f22676w;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    volatile Object f22677q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    volatile e f22678r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    volatile h f22679s;

    private static abstract class b {
        private b() {
        }

        abstract boolean a(a aVar, e eVar, e eVar2);

        abstract boolean b(a aVar, Object obj, Object obj2);

        abstract boolean c(a aVar, h hVar, h hVar2);

        abstract void d(h hVar, h hVar2);

        abstract void e(h hVar, Thread thread);
    }

    private static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final c f22680c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final c f22681d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f22682a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Throwable f22683b;

        static {
            if (a.f22673t) {
                f22681d = null;
                f22680c = null;
            } else {
                f22681d = new c(false, null);
                f22680c = new c(true, null);
            }
        }

        c(boolean z10, Throwable th) {
            this.f22682a = z10;
            this.f22683b = th;
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Throwable f22684a;
    }

    private static final class e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final e f22685d = new e(null, null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f22686a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f22687b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        e f22688c;

        e(Runnable runnable, Executor executor) {
            this.f22686a = runnable;
            this.f22687b = executor;
        }
    }

    private static final class f extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f22689a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f22690b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f22691c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f22692d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f22693e;

        f(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
            super();
            this.f22689a = atomicReferenceFieldUpdater;
            this.f22690b = atomicReferenceFieldUpdater2;
            this.f22691c = atomicReferenceFieldUpdater3;
            this.f22692d = atomicReferenceFieldUpdater4;
            this.f22693e = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.concurrent.futures.a.b
        boolean a(a aVar, e eVar, e eVar2) {
            return androidx.concurrent.futures.b.a(this.f22692d, aVar, eVar, eVar2);
        }

        @Override // androidx.concurrent.futures.a.b
        boolean b(a aVar, Object obj, Object obj2) {
            return androidx.concurrent.futures.b.a(this.f22693e, aVar, obj, obj2);
        }

        @Override // androidx.concurrent.futures.a.b
        boolean c(a aVar, h hVar, h hVar2) {
            return androidx.concurrent.futures.b.a(this.f22691c, aVar, hVar, hVar2);
        }

        @Override // androidx.concurrent.futures.a.b
        void d(h hVar, h hVar2) {
            this.f22690b.lazySet(hVar, hVar2);
        }

        @Override // androidx.concurrent.futures.a.b
        void e(h hVar, Thread thread) {
            this.f22689a.lazySet(hVar, thread);
        }
    }

    private static final class g extends b {
        g() {
            super();
        }

        @Override // androidx.concurrent.futures.a.b
        boolean a(a aVar, e eVar, e eVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f22678r != eVar) {
                        return false;
                    }
                    aVar.f22678r = eVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.a.b
        boolean b(a aVar, Object obj, Object obj2) {
            synchronized (aVar) {
                try {
                    if (aVar.f22677q != obj) {
                        return false;
                    }
                    aVar.f22677q = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.a.b
        boolean c(a aVar, h hVar, h hVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f22679s != hVar) {
                        return false;
                    }
                    aVar.f22679s = hVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.a.b
        void d(h hVar, h hVar2) {
            hVar.f22696b = hVar2;
        }

        @Override // androidx.concurrent.futures.a.b
        void e(h hVar, Thread thread) {
            hVar.f22695a = thread;
        }
    }

    private static final class h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final h f22694c = new h(false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile Thread f22695a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile h f22696b;

        h(boolean z10) {
        }

        void a(h hVar) {
            a.f22675v.d(this, hVar);
        }

        void b() {
            Thread thread = this.f22695a;
            if (thread != null) {
                this.f22695a = null;
                LockSupport.unpark(thread);
            }
        }

        h() {
            a.f22675v.e(this, Thread.currentThread());
        }
    }

    static {
        b gVar;
        try {
            gVar = new f(AtomicReferenceFieldUpdater.newUpdater(h.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(h.class, h.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a.class, h.class, "s"), AtomicReferenceFieldUpdater.newUpdater(a.class, e.class, "r"), AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "q"));
            th = null;
        } catch (Throwable th) {
            th = th;
            gVar = new g();
        }
        f22675v = gVar;
        if (th != null) {
            f22674u.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f22676w = new Object();
    }

    protected a() {
    }

    private void a(StringBuilder sb2) {
        try {
            Object objI = i(this);
            sb2.append("SUCCESS, result=[");
            sb2.append(q(objI));
            sb2.append("]");
        } catch (CancellationException unused) {
            sb2.append("CANCELLED");
        } catch (RuntimeException e10) {
            sb2.append("UNKNOWN, cause=[");
            sb2.append(e10.getClass());
            sb2.append(" thrown from get()]");
        } catch (ExecutionException e11) {
            sb2.append("FAILURE, cause=[");
            sb2.append(e11.getCause());
            sb2.append("]");
        }
    }

    private static CancellationException c(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    static Object d(Object obj) {
        obj.getClass();
        return obj;
    }

    private e e(e eVar) {
        e eVar2;
        do {
            eVar2 = this.f22678r;
        } while (!f22675v.a(this, eVar2, e.f22685d));
        e eVar3 = eVar;
        e eVar4 = eVar2;
        while (eVar4 != null) {
            e eVar5 = eVar4.f22688c;
            eVar4.f22688c = eVar3;
            eVar3 = eVar4;
            eVar4 = eVar5;
        }
        return eVar3;
    }

    static void f(a aVar) {
        aVar.m();
        aVar.b();
        e eVarE = aVar.e(null);
        while (eVarE != null) {
            e eVar = eVarE.f22688c;
            g(eVarE.f22686a, eVarE.f22687b);
            eVarE = eVar;
        }
    }

    private static void g(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            f22674u.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    private Object h(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw c("Task was cancelled.", ((c) obj).f22683b);
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f22684a);
        }
        if (obj == f22676w) {
            return null;
        }
        return obj;
    }

    static Object i(Future future) {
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

    private void m() {
        h hVar;
        do {
            hVar = this.f22679s;
        } while (!f22675v.c(this, hVar, h.f22694c));
        while (hVar != null) {
            hVar.b();
            hVar = hVar.f22696b;
        }
    }

    private void n(h hVar) {
        hVar.f22695a = null;
        while (true) {
            h hVar2 = this.f22679s;
            if (hVar2 == h.f22694c) {
                return;
            }
            h hVar3 = null;
            while (hVar2 != null) {
                h hVar4 = hVar2.f22696b;
                if (hVar2.f22695a != null) {
                    hVar3 = hVar2;
                } else if (hVar3 != null) {
                    hVar3.f22696b = hVar4;
                    if (hVar3.f22695a == null) {
                    }
                } else if (!f22675v.c(this, hVar2, hVar4)) {
                }
                hVar2 = hVar4;
            }
            return;
        }
    }

    private String q(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    protected void b() {
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        c cVar;
        Object obj = this.f22677q;
        if (obj == null) {
            if (f22673t) {
                cVar = new c(z10, new CancellationException("Future.cancel() was called."));
            } else {
                cVar = z10 ? c.f22680c : c.f22681d;
            }
            if (f22675v.b(this, obj, cVar)) {
                if (z10) {
                    j();
                }
                f(this);
                return true;
            }
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j10);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f22677q;
        if (obj != null) {
            return h(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            h hVar = this.f22679s;
            if (hVar != h.f22694c) {
                h hVar2 = new h();
                while (true) {
                    hVar2.a(hVar);
                    if (f22675v.c(this, hVar, hVar2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                n(hVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f22677q;
                            if (obj2 != null) {
                                return h(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        n(hVar2);
                        break;
                    }
                    hVar = this.f22679s;
                    if (hVar == h.f22694c) {
                    }
                }
            }
            return h(this.f22677q);
        }
        while (nanos > 0) {
            Object obj3 = this.f22677q;
            if (obj3 != null) {
                return h(obj3);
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
    public final boolean isCancelled() {
        return this.f22677q instanceof c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f22677q != null;
    }

    protected void j() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected String k() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // com.google.common.util.concurrent.o
    public final void l(Runnable runnable, Executor executor) {
        d(runnable);
        d(executor);
        e eVar = this.f22678r;
        if (eVar != e.f22685d) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.f22688c = eVar;
                if (f22675v.a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.f22678r;
                }
            } while (eVar != e.f22685d);
        }
        g(runnable, executor);
    }

    protected boolean p(Object obj) {
        if (obj == null) {
            obj = f22676w;
        }
        if (!f22675v.b(this, null, obj)) {
            return false;
        }
        f(this);
        return true;
    }

    public String toString() {
        String strK;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (isCancelled()) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            a(sb2);
        } else {
            try {
                strK = k();
            } catch (RuntimeException e10) {
                strK = "Exception thrown from implementation: " + e10.getClass();
            }
            if (strK != null && !strK.isEmpty()) {
                sb2.append("PENDING, info=[");
                sb2.append(strK);
                sb2.append("]");
            } else if (isDone()) {
                a(sb2);
            } else {
                sb2.append("PENDING");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f22677q;
            if (obj2 != null) {
                return h(obj2);
            }
            h hVar = this.f22679s;
            if (hVar != h.f22694c) {
                h hVar2 = new h();
                do {
                    hVar2.a(hVar);
                    if (f22675v.c(this, hVar, hVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f22677q;
                            } else {
                                n(hVar2);
                                throw new InterruptedException();
                            }
                        } while (!(obj != null));
                        return h(obj);
                    }
                    hVar = this.f22679s;
                } while (hVar != h.f22694c);
            }
            return h(this.f22677q);
        }
        throw new InterruptedException();
    }
}
