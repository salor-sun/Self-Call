package androidx.lifecycle;

import android.os.Bundle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f24190c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f24191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p353z1.b f24192b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final H a(Bundle bundle, Bundle bundle2) {
            if (bundle == null) {
                bundle = bundle2;
            }
            if (bundle == null) {
                return new H();
            }
            ClassLoader classLoader = H.class.getClassLoader();
            p026bb.n.d(classLoader);
            bundle.setClassLoader(classLoader);
            return new H(W2.c.g(W2.c.a(bundle)));
        }

        private a() {
        }
    }

    public H(Map map) {
        p026bb.n.g(map, "initialState");
        this.f24191a = new LinkedHashMap();
        this.f24192b = new p353z1.b(map);
    }

    public final W2.f.b a() {
        return this.f24192b.b();
    }

    public H() {
        this.f24191a = new LinkedHashMap();
        this.f24192b = new p353z1.b(null, 1, null);
    }
}
