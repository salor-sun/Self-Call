package F8;

import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.C2121q0;
import com.facebook.react.uimanager.events.EventDispatcher;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0074a f5548d = new C0074a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReactContext f5549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final EventDispatcher f5551c;

    /* JADX INFO: renamed from: F8.a$a, reason: collision with other inner class name */
    public static final class C0074a {
        public /* synthetic */ C0074a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0074a() {
        }
    }

    public a(ReactContext reactContext, int i10) {
        n.g(reactContext, "reactContext");
        this.f5549a = reactContext;
        this.f5550b = i10;
        EventDispatcher eventDispatcherC = C2121q0.c(reactContext, i10);
        if (eventDispatcherC != null) {
            this.f5551c = eventDispatcherC;
            return;
        }
        throw new IllegalStateException(("[RNScreens] Nullish event dispatcher for view with tag: " + i10).toString());
    }

    protected final EventDispatcher a() {
        return this.f5551c;
    }

    protected final int b() {
        return C2121q0.e(this.f5549a);
    }

    public final int c() {
        return this.f5550b;
    }
}
