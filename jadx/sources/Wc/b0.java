package Wc;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public class b0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f18323d = new b(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b0 f18324e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f18325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f18326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f18327c;

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public b0 a() {
        this.f18325a = false;
        return this;
    }

    public b0 b() {
        this.f18327c = 0L;
        return this;
    }

    public long c() {
        if (this.f18325a) {
            return this.f18326b;
        }
        throw new IllegalStateException("No deadline");
    }

    public b0 d(long j10) {
        this.f18325a = true;
        this.f18326b = j10;
        return this;
    }

    public boolean e() {
        return this.f18325a;
    }

    public void f() throws InterruptedIOException {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        if (this.f18325a && this.f18326b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public b0 g(long j10, TimeUnit timeUnit) {
        p026bb.n.g(timeUnit, "unit");
        if (j10 >= 0) {
            this.f18327c = timeUnit.toNanos(j10);
            return this;
        }
        throw new IllegalArgumentException(("timeout < 0: " + j10).toString());
    }

    public long h() {
        return this.f18327c;
    }

    public static final class a extends b0 {
        a() {
        }

        @Override // Wc.b0
        public b0 g(long j10, TimeUnit timeUnit) {
            p026bb.n.g(timeUnit, "unit");
            return this;
        }

        @Override // Wc.b0
        public void f() {
        }

        @Override // Wc.b0
        public b0 d(long j10) {
            return this;
        }
    }
}
