package com.swmansion.rnscreens;

import android.util.Log;
import android.view.View;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.D0;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: com.swmansion.rnscreens.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2313j implements androidx.core.view.H, LifecycleEventListener {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static boolean f33650t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static boolean f33651u;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final C2313j f33647q = new C2313j();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final HashSet f33648r = new HashSet();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static WeakReference f33649s = new WeakReference(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static boolean f33652v = true;

    private C2313j() {
    }

    private final boolean c() {
        return !f33650t || f33649s.get() == null;
    }

    private final View d() {
        return (View) f33649s.get();
    }

    @Override // androidx.core.view.H
    public D0 a(View view, D0 d10) {
        p026bb.n.g(view, "v");
        p026bb.n.g(d10, "insets");
        D0 d0Y = f33652v ? AbstractC1735a0.Y(view, d10) : d10;
        p026bb.n.d(d0Y);
        Iterator it = f33648r.iterator();
        while (it.hasNext()) {
            d0Y = ((androidx.core.view.H) it.next()).a(view, d10);
            p026bb.n.f(d0Y, "onApplyWindowInsets(...)");
        }
        return d0Y;
    }

    public final void b(androidx.core.view.H h10) {
        p026bb.n.g(h10, "listener");
        f33648r.add(h10);
    }

    public final boolean e(View view) {
        p026bb.n.g(view, "view");
        if (!c()) {
            return false;
        }
        AbstractC1735a0.A0(view, this);
        f33649s = new WeakReference(view);
        f33650t = true;
        return true;
    }

    public final void f(ReactApplicationContext reactApplicationContext) {
        p026bb.n.g(reactApplicationContext, "context");
        if (f33651u) {
            Log.w("[RNScreens]", "InsetObserverProxy registers on new context while it has not been invalidated on the old one. Please report this as issue at https://github.com/software-mansion/react-native-screens/issues");
        }
        f33651u = true;
        reactApplicationContext.addLifecycleEventListener(this);
    }

    public final void g(androidx.core.view.H h10) {
        p026bb.n.g(h10, "listener");
        f33648r.remove(h10);
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        View viewD = d();
        if (f33650t && viewD != null) {
            AbstractC1735a0.A0(viewD, null);
            f33650t = false;
            f33649s.clear();
        }
        f33651u = false;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
    }
}
