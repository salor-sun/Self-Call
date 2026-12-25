package T8;

import android.app.Activity;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactContext;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import p067e9.d;
import p067e9.e;
import p067e9.f;
import p081f9.c;

/* JADX INFO: loaded from: classes2.dex */
public class b implements p067e9.a, d, e, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ReactContext f16830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map f16831b = new WeakHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map f16832c = new WeakHashMap();

    class a implements LifecycleEventListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ WeakReference f16833q;

        a(WeakReference weakReference) {
            this.f16833q = weakReference;
        }

        @Override // com.facebook.react.bridge.LifecycleEventListener
        public void onHostDestroy() {
            f fVar = (f) this.f16833q.get();
            if (fVar != null) {
                fVar.onHostDestroy();
            }
        }

        @Override // com.facebook.react.bridge.LifecycleEventListener
        public void onHostPause() {
            f fVar = (f) this.f16833q.get();
            if (fVar != null) {
                fVar.onHostPause();
            }
        }

        @Override // com.facebook.react.bridge.LifecycleEventListener
        public void onHostResume() {
            f fVar = (f) this.f16833q.get();
            if (fVar != null) {
                fVar.onHostResume();
            }
        }
    }

    public b(ReactContext reactContext) {
        this.f16830a = reactContext;
    }

    @Override // p067e9.a
    public Activity a() {
        return f().getCurrentActivity();
    }

    @Override // p081f9.c
    public void b(f fVar) {
        this.f16831b.put(fVar, new a(new WeakReference(fVar)));
        this.f16830a.addLifecycleEventListener((LifecycleEventListener) this.f16831b.get(fVar));
    }

    @Override // p067e9.k
    public void d() {
        Iterator it = new ArrayList(this.f16831b.values()).iterator();
        while (it.hasNext()) {
            ((LifecycleEventListener) it.next()).onHostDestroy();
        }
        Iterator it2 = this.f16831b.values().iterator();
        while (it2.hasNext()) {
            this.f16830a.removeLifecycleEventListener((LifecycleEventListener) it2.next());
        }
        this.f16831b.clear();
    }

    @Override // p067e9.d
    public List e() {
        return Arrays.asList(p067e9.a.class, e.class, c.class);
    }

    protected ReactContext f() {
        return this.f16830a;
    }
}
