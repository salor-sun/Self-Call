package L9;

import android.app.Activity;
import android.content.Intent;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.LifecycleEventListener;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class v implements LifecycleEventListener, ActivityEventListener {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final WeakReference f8642q;

    public v(c cVar) {
        p026bb.n.g(cVar, "appContext");
        this.f8642q = new WeakReference(cVar);
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onActivityResult(Activity activity, int i10, int i11, Intent intent) {
        p026bb.n.g(activity, "activity");
        c cVar = (c) this.f8642q.get();
        if (cVar != null) {
            cVar.D(activity, i10, i11, intent);
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        c cVar = (c) this.f8642q.get();
        if (cVar != null) {
            cVar.G();
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
        c cVar = (c) this.f8642q.get();
        if (cVar != null) {
            cVar.H();
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        c cVar = (c) this.f8642q.get();
        if (cVar != null) {
            cVar.I();
        }
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onNewIntent(Intent intent) {
        p026bb.n.g(intent, "intent");
        c cVar = (c) this.f8642q.get();
        if (cVar != null) {
            cVar.J(intent);
        }
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onUserLeaveHint(Activity activity) {
        p026bb.n.g(activity, "activity");
        c cVar = (c) this.f8642q.get();
        if (cVar != null) {
            cVar.K();
        }
    }
}
