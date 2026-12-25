package p133j5;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: renamed from: j5.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2564b implements InterfaceC2578p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f38125f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f38126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f38127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f38128c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f38129d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ScheduledExecutorService f38130e;

    /* JADX INFO: renamed from: j5.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C2564b(int i10) {
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(2, new B(10, "FrescoIoBoundExecutor", true));
        n.f(executorServiceNewFixedThreadPool, "newFixedThreadPool(...)");
        this.f38126a = executorServiceNewFixedThreadPool;
        ExecutorService executorServiceNewFixedThreadPool2 = Executors.newFixedThreadPool(i10, new B(10, "FrescoDecodeExecutor", true));
        n.f(executorServiceNewFixedThreadPool2, "newFixedThreadPool(...)");
        this.f38127b = executorServiceNewFixedThreadPool2;
        ExecutorService executorServiceNewFixedThreadPool3 = Executors.newFixedThreadPool(i10, new B(10, "FrescoBackgroundExecutor", true));
        n.f(executorServiceNewFixedThreadPool3, "newFixedThreadPool(...)");
        this.f38128c = executorServiceNewFixedThreadPool3;
        ExecutorService executorServiceNewFixedThreadPool4 = Executors.newFixedThreadPool(1, new B(10, "FrescoLightWeightBackgroundExecutor", true));
        n.f(executorServiceNewFixedThreadPool4, "newFixedThreadPool(...)");
        this.f38129d = executorServiceNewFixedThreadPool4;
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(i10, new B(10, "FrescoBackgroundExecutor", true));
        n.f(scheduledExecutorServiceNewScheduledThreadPool, "newScheduledThreadPool(...)");
        this.f38130e = scheduledExecutorServiceNewScheduledThreadPool;
    }

    @Override // p133j5.InterfaceC2578p
    public Executor a() {
        return this.f38129d;
    }

    @Override // p133j5.InterfaceC2578p
    public Executor b() {
        return this.f38126a;
    }

    @Override // p133j5.InterfaceC2578p
    public ScheduledExecutorService c() {
        return this.f38130e;
    }

    @Override // p133j5.InterfaceC2578p
    public Executor d() {
        return this.f38127b;
    }

    @Override // p133j5.InterfaceC2578p
    public Executor e() {
        return this.f38128c;
    }

    @Override // p133j5.InterfaceC2578p
    public Executor f() {
        return this.f38126a;
    }

    @Override // p133j5.InterfaceC2578p
    public Executor g() {
        return this.f38126a;
    }
}
