package p344y6;

import android.content.Context;
import android.net.Uri;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0619a f45730f = new C0619a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f45731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p050d6.a f45732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Uri f45733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final double f45734d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f45735e;

    /* JADX INFO: renamed from: y6.a$a, reason: collision with other inner class name */
    public static final class C0619a {
        public /* synthetic */ C0619a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a a(Context context) {
            n.g(context, "context");
            return new a(context, "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mNkYAAAAAYAAjCB0C8AAAAASUVORK5CYII=", 0.0d, 0.0d, p050d6.a.DEFAULT, 12, null);
        }

        private C0619a() {
        }
    }

    public a(Context context, String str, double d10, double d11, p050d6.a aVar) {
        n.g(context, "context");
        n.g(aVar, "cacheControl");
        this.f45731a = str;
        this.f45732b = aVar;
        this.f45733c = b(context);
        this.f45734d = d10 * d11;
    }

    private final Uri a(Context context) {
        this.f45735e = true;
        return c.e(context, this.f45731a);
    }

    private final Uri b(Context context) {
        try {
            Uri uriA = Uri.parse(this.f45731a);
            if (uriA.getScheme() == null) {
                uriA = a(context);
            }
            n.d(uriA);
            return uriA;
        } catch (NullPointerException unused) {
            return a(context);
        }
    }

    public final p050d6.a c() {
        return this.f45732b;
    }

    public final double d() {
        return this.f45734d;
    }

    public final String e() {
        return this.f45731a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n.c(getClass(), obj.getClass())) {
            a aVar = (a) obj;
            if (Double.compare(aVar.f45734d, this.f45734d) == 0 && g() == aVar.g() && n.c(f(), aVar.f()) && n.c(this.f45731a, aVar.f45731a) && this.f45732b == aVar.f45732b) {
                return true;
            }
        }
        return false;
    }

    public Uri f() {
        return this.f45733c;
    }

    public boolean g() {
        return this.f45735e;
    }

    public int hashCode() {
        return Objects.hash(f(), this.f45731a, Double.valueOf(this.f45734d), Boolean.valueOf(g()), this.f45732b);
    }

    public /* synthetic */ a(Context context, String str, double d10, double d11, p050d6.a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, (i10 & 4) != 0 ? 0.0d : d10, (i10 & 8) != 0 ? 0.0d : d11, (i10 & 16) != 0 ? p050d6.a.DEFAULT : aVar);
    }
}
