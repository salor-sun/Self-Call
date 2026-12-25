package p120i6;

import com.facebook.react.bridge.UiThreadUtil;
import java.util.concurrent.Executor;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f37677a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Executor f37678b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Executor f37679c = new a();

    private static final class a implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            n.g(runnable, "command");
            runnable.run();
        }
    }

    private static final class b implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            n.g(runnable, "command");
            UiThreadUtil.runOnUiThread(runnable);
        }
    }

    private c() {
    }
}
