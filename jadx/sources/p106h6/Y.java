package p106h6;

import android.app.Activity;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.common.LifecycleState;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2482c f37225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LifecycleState f37226b;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f37227a;

        static {
            int[] iArr = new int[LifecycleState.values().length];
            try {
                iArr[LifecycleState.BEFORE_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LifecycleState.RESUMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LifecycleState.BEFORE_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f37227a = iArr;
        }
    }

    public Y(C2482c c2482c) {
        n.g(c2482c, "bridgelessReactStateTracker");
        this.f37225a = c2482c;
        this.f37226b = LifecycleState.BEFORE_CREATE;
    }

    public final LifecycleState a() {
        return this.f37226b;
    }

    public final void b(ReactContext reactContext) {
        if (reactContext != null) {
            int i10 = a.f37227a[this.f37226b.ordinal()];
            if (i10 == 2) {
                this.f37225a.a("ReactContext.onHostPause()");
                reactContext.onHostPause();
                this.f37225a.a("ReactContext.onHostDestroy()");
                reactContext.onHostDestroy();
            } else if (i10 == 3) {
                this.f37225a.a("ReactContext.onHostDestroy()");
                reactContext.onHostDestroy();
            }
        }
        this.f37226b = LifecycleState.BEFORE_CREATE;
    }

    public final void c(ReactContext reactContext, Activity activity) {
        if (reactContext != null) {
            int i10 = a.f37227a[this.f37226b.ordinal()];
            if (i10 == 1) {
                this.f37225a.a("ReactContext.onHostResume()");
                reactContext.onHostResume(activity);
                this.f37225a.a("ReactContext.onHostPause()");
                reactContext.onHostPause();
            } else if (i10 == 2) {
                this.f37225a.a("ReactContext.onHostPause()");
                reactContext.onHostPause();
            }
        }
        this.f37226b = LifecycleState.BEFORE_RESUME;
    }

    public final void d(ReactContext reactContext, Activity activity) {
        LifecycleState lifecycleState = this.f37226b;
        LifecycleState lifecycleState2 = LifecycleState.RESUMED;
        if (lifecycleState == lifecycleState2) {
            return;
        }
        if (reactContext != null) {
            this.f37225a.a("ReactContext.onHostResume()");
            reactContext.onHostResume(activity);
        }
        this.f37226b = lifecycleState2;
    }

    public final void e(ReactContext reactContext, Activity activity) {
        n.g(reactContext, "currentContext");
        if (this.f37226b == LifecycleState.RESUMED) {
            this.f37225a.a("ReactContext.onHostResume()");
            reactContext.onHostResume(activity);
        }
    }
}
