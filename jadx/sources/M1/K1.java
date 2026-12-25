package M1;

import G1.AbstractC0879a;
import android.media.metrics.LogSessionId;
import android.os.Build;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class K1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final K1 f9336d = new K1("");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f9338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f9339c;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public LogSessionId f9340a = LogSessionId.LOG_SESSION_ID_NONE;

        public void a(LogSessionId logSessionId) {
            AbstractC0879a.g(this.f9340a.equals(LogSessionId.LOG_SESSION_ID_NONE));
            this.f9340a = logSessionId;
        }
    }

    public K1(String str) {
        this.f9337a = str;
        this.f9338b = Build.VERSION.SDK_INT >= 31 ? new a() : null;
        this.f9339c = new Object();
    }

    public synchronized LogSessionId a() {
        return ((a) AbstractC0879a.e(this.f9338b)).f9340a;
    }

    public synchronized void b(LogSessionId logSessionId) {
        ((a) AbstractC0879a.e(this.f9338b)).a(logSessionId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K1)) {
            return false;
        }
        K1 k10 = (K1) obj;
        return Objects.equals(this.f9337a, k10.f9337a) && Objects.equals(this.f9338b, k10.f9338b) && Objects.equals(this.f9339c, k10.f9339c);
    }

    public int hashCode() {
        return Objects.hash(this.f9337a, this.f9338b, this.f9339c);
    }
}
