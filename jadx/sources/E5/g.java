package E5;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f4596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f4597b;

    static {
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        f4596a = timeUnit.convert(20L, TimeUnit.MILLISECONDS);
        f4597b = timeUnit.convert(3L, TimeUnit.SECONDS);
    }
}
