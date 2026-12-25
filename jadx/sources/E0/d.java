package E0;

import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f4424b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Locale f4425a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public d(Locale locale) {
        this.f4425a = locale;
    }

    public final Locale a() {
        return this.f4425a;
    }

    public final String b() {
        return h.a(this.f4425a);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof d)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return n.c(b(), ((d) obj).b());
    }

    public int hashCode() {
        return b().hashCode();
    }

    public String toString() {
        return b();
    }

    public d(String str) {
        this(g.a().b(str));
    }
}
