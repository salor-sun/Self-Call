package Sb;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final g f16298b = new g(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f16299a;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f16300a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f16301b;

        a(Object obj, int i10) {
            this.f16300a = obj;
            this.f16301b = i10;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f16300a == aVar.f16300a && this.f16301b == aVar.f16301b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f16300a) * 65535) + this.f16301b;
        }
    }

    g() {
        this.f16299a = new HashMap();
    }

    public static g c() {
        return f16298b;
    }

    public static g d() {
        return new g();
    }

    public final void a(i.f fVar) {
        this.f16299a.put(new a(fVar.b(), fVar.d()), fVar);
    }

    public i.f b(p pVar, int i10) {
        return (i.f) this.f16299a.get(new a(pVar, i10));
    }

    private g(boolean z10) {
        this.f16299a = Collections.EMPTY_MAP;
    }
}
