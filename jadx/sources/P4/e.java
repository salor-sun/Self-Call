package P4;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f12787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicInteger f12788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AtomicInteger f12789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AtomicInteger f12790d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ConcurrentHashMap f12791e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Lazy f12792f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Runnable f12793g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Runnable f12794h;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12795a;

        static {
            int[] iArr = new int[l.a.values().length];
            try {
                iArr[l.a.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[l.a.NEAREST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[l.a.MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f12795a = iArr;
        }
    }

    static {
        e eVar = new e();
        f12787a = eVar;
        f12788b = new AtomicInteger(0);
        f12789c = new AtomicInteger(0);
        f12790d = new AtomicInteger(0);
        f12791e = new ConcurrentHashMap();
        f12792f = Ma.j.b(new p012ab.a() { // from class: P4.b
            @Override // p012ab.a
            public final Object invoke() {
                return e.g();
            }
        });
        Runnable runnable = new Runnable() { // from class: P4.c
            @Override // java.lang.Runnable
            public final void run() {
                e.d();
            }
        };
        f12793g = runnable;
        Runnable runnable2 = new Runnable() { // from class: P4.d
            @Override // java.lang.Runnable
            public final void run() {
                e.e();
            }
        };
        f12794h = runnable2;
        eVar.f().post(runnable);
        eVar.f().post(runnable2);
    }

    private e() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d() {
        float andSet = f12788b.getAndSet(0);
        float andSet2 = f12789c.getAndSet(0);
        float andSet3 = f12790d.getAndSet(0);
        float f10 = andSet + andSet2 + andSet3;
        if (f10 > 0.0f) {
            float f11 = andSet / f10;
            float f12 = andSet3 / f10;
            if (andSet2 / f10 > 0.25f || f12 > 0.1f) {
                for (Map.Entry entry : f12791e.entrySet()) {
                    f12787a.k((i) entry.getKey(), -((Number) entry.getValue()).intValue());
                }
            } else if (f11 > 0.98f) {
                for (Map.Entry entry2 : f12791e.entrySet()) {
                    f12787a.k((i) entry2.getKey(), ((Number) entry2.getValue()).intValue());
                }
            }
            f12791e.clear();
        }
        f12787a.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e() {
        k.f12816d.a(new Date(System.currentTimeMillis() - 10000));
        f12787a.i();
    }

    private final Handler f() {
        return (Handler) f12792f.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Handler g() {
        HandlerThread handlerThread = new HandlerThread("FrescoAnimationWorker");
        handlerThread.start();
        return new Handler(handlerThread.getLooper());
    }

    private final boolean i() {
        return f().postDelayed(f12794h, 10000L);
    }

    private final boolean j() {
        return f().postDelayed(f12793g, 2000L);
    }

    private final void k(i iVar, int i10) {
        int iM = p111hb.g.m(iVar.a() + i10, (int) p111hb.g.d(iVar.c() * 0.5f, 1.0f), iVar.c());
        if (iM != iVar.a()) {
            iVar.b(iM);
        }
    }

    public final void h(i iVar, l lVar) {
        n.g(iVar, "animation");
        n.g(lVar, "frameResult");
        ConcurrentHashMap concurrentHashMap = f12791e;
        if (!concurrentHashMap.contains(iVar)) {
            concurrentHashMap.put(iVar, Integer.valueOf((int) (iVar.c() * 0.2f)));
        }
        int i10 = a.f12795a[lVar.b().ordinal()];
        if (i10 == 1) {
            f12788b.incrementAndGet();
        } else if (i10 == 2) {
            f12789c.incrementAndGet();
        } else {
            if (i10 != 3) {
                throw new Ma.n();
            }
            f12790d.incrementAndGet();
        }
    }
}
