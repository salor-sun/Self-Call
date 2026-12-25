package M4;

import android.net.Uri;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p308vc.q;

/* JADX INFO: loaded from: classes.dex */
public final class a implements p048d4.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0149a f9635c = new C0149a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f9636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9637b;

    /* JADX INFO: renamed from: M4.a$a, reason: collision with other inner class name */
    public static final class C0149a {
        public /* synthetic */ C0149a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0149a() {
        }
    }

    public a(int i10, boolean z10) {
        this.f9636a = z10;
        this.f9637b = "anim://" + i10;
    }

    @Override // p048d4.d
    public String a() {
        return this.f9637b;
    }

    @Override // p048d4.d
    public boolean b(Uri uri) {
        n.g(uri, "uri");
        String string = uri.toString();
        n.f(string, "toString(...)");
        return q.N(string, this.f9637b, false, 2, null);
    }

    @Override // p048d4.d
    public boolean c() {
        return false;
    }

    @Override // p048d4.d
    public boolean equals(Object obj) {
        if (!this.f9636a) {
            return super.equals(obj);
        }
        if (this == obj) {
            return true;
        }
        if (obj == null || !n.c(a.class, obj.getClass())) {
            return false;
        }
        return n.c(this.f9637b, ((a) obj).f9637b);
    }

    @Override // p048d4.d
    public int hashCode() {
        return !this.f9636a ? super.hashCode() : this.f9637b.hashCode();
    }
}
