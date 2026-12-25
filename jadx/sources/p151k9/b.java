package p151k9;

import Ma.j;
import android.app.Activity;
import java.util.ArrayList;
import kotlin.Lazy;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Q8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f38548a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ArrayList f38549b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Lazy f38550c = j.b(C0507b.f38554q);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f38551d = 8;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f38552a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f38553b;

        public a(String str, boolean z10) {
            n.g(str, "name");
            this.f38552a = str;
            this.f38553b = z10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return n.c(this.f38552a, aVar.f38552a) && this.f38553b == aVar.f38553b;
        }

        public int hashCode() {
            return (this.f38552a.hashCode() * 31) + Boolean.hashCode(this.f38553b);
        }

        public String toString() {
            return "Callback(name=" + this.f38552a + ", shouldCollapse=" + this.f38553b + ")";
        }
    }

    /* JADX INFO: renamed from: k9.b$b, reason: collision with other inner class name */
    static final class C0507b implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C0507b f38554q = new C0507b();

        C0507b() {
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke() {
            throw new IllegalStateException("DevMenu isn't available in release builds");
        }
    }

    private b() {
    }

    @Override // Q8.a
    public void a(Activity activity, String str) {
        n.g(activity, "activity");
        throw new IllegalStateException("DevMenu isn't available in release builds");
    }

    public void b() {
        throw new IllegalStateException("DevMenu isn't available in release builds");
    }

    public final ArrayList c() {
        return f38549b;
    }

    public void d() {
        throw new IllegalStateException("DevMenu isn't available in release builds");
    }

    public final void e() {
        throw new IllegalStateException("DevMenu isn't available in release builds");
    }
}
