package B1;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0017a f1018b = new C0017a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f1019a = new LinkedHashMap();

    /* JADX INFO: renamed from: B1.a$a, reason: collision with other inner class name */
    public static final class C0017a {
        public /* synthetic */ C0017a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0017a() {
        }
    }

    public static final class b extends a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f1020c = new b();

        private b() {
        }

        @Override // B1.a
        public Object a(c cVar) {
            n.g(cVar, "key");
            return null;
        }
    }

    public interface c {
    }

    public abstract Object a(c cVar);

    public final Map b() {
        return this.f1019a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof a) && n.c(this.f1019a, ((a) obj).f1019a);
    }

    public int hashCode() {
        return this.f1019a.hashCode();
    }

    public String toString() {
        return "CreationExtras(extras=" + this.f1019a + ')';
    }
}
