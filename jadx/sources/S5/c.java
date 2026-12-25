package S5;

import android.util.SparseArray;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f16194g = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final WeakHashMap f16195h = new WeakHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f16196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f16197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicInteger f16198c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set f16199d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f16200e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final SparseArray f16201f;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final c a(ReactContext reactContext) {
            n.g(reactContext, "context");
            WeakHashMap weakHashMap = c.f16195h;
            Object cVar = weakHashMap.get(reactContext);
            if (cVar == null) {
                cVar = new c(reactContext, null);
                weakHashMap.put(reactContext, cVar);
            }
            return (c) cVar;
        }

        private a() {
        }
    }

    public /* synthetic */ c(ReactContext reactContext, DefaultConstructorMarker defaultConstructorMarker) {
        this(reactContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(c cVar, int i10) {
        Iterator it = cVar.f16197b.iterator();
        while (it.hasNext()) {
            ((d) it.next()).b(i10);
        }
    }

    private final void i(int i10) {
        Runnable runnable = (Runnable) this.f16201f.get(i10);
        if (runnable != null) {
            UiThreadUtil.removeOnUiThread(runnable);
            this.f16201f.remove(i10);
        }
    }

    public final synchronized void c(d dVar) {
        n.g(dVar, "listener");
        this.f16197b.add(dVar);
        Iterator it = this.f16199d.iterator();
        while (it.hasNext()) {
            dVar.a(((Number) it.next()).intValue());
        }
    }

    public final synchronized void d(final int i10) {
        boolean zRemove = this.f16199d.remove(Integer.valueOf(i10));
        this.f16200e.remove(Integer.valueOf(i10));
        i(i10);
        if (zRemove) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: S5.b
                @Override // java.lang.Runnable
                public final void run() {
                    c.e(this.f16192q, i10);
                }
            });
        }
    }

    public final boolean f() {
        return !this.f16199d.isEmpty();
    }

    public final synchronized boolean g(int i10) {
        return this.f16199d.contains(Integer.valueOf(i10));
    }

    public final void h(d dVar) {
        n.g(dVar, "listener");
        this.f16197b.remove(dVar);
    }

    public final synchronized boolean j(int i10) {
        throw new IllegalStateException(("Tried to retrieve non-existent task config with id " + i10 + ".").toString());
    }

    private c(ReactContext reactContext) {
        this.f16196a = new WeakReference(reactContext);
        this.f16197b = new CopyOnWriteArraySet();
        this.f16198c = new AtomicInteger(0);
        this.f16199d = new CopyOnWriteArraySet();
        this.f16200e = new ConcurrentHashMap();
        this.f16201f = new SparseArray();
    }
}
