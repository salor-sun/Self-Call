package G1;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: G1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0880b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Executor f6157a;

    public static synchronized Executor a() {
        try {
            if (f6157a == null) {
                f6157a = Y.V0("ExoPlayer:BackgroundExecutor");
            }
        } catch (Throwable th) {
            throw th;
        }
        return f6157a;
    }
}
