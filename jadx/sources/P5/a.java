package P5;

import android.view.Choreographer;
import com.facebook.react.bridge.UiThreadUtil;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f12830a = new a();

    /* JADX INFO: renamed from: P5.a$a, reason: collision with other inner class name */
    private static final class C0187a implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Choreographer f12831a;

        public C0187a() {
            Choreographer choreographer = Choreographer.getInstance();
            n.f(choreographer, "getInstance(...)");
            this.f12831a = choreographer;
        }

        @Override // P5.b.a
        public void a(Choreographer.FrameCallback frameCallback) {
            n.g(frameCallback, "callback");
            this.f12831a.postFrameCallback(frameCallback);
        }

        @Override // P5.b.a
        public void b(Choreographer.FrameCallback frameCallback) {
            n.g(frameCallback, "callback");
            this.f12831a.removeFrameCallback(frameCallback);
        }
    }

    private a() {
    }

    public static final a b() {
        return f12830a;
    }

    @Override // P5.b
    public b.a a() {
        UiThreadUtil.assertOnUiThread();
        return new C0187a();
    }
}
