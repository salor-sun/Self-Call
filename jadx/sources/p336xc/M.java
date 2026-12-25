package p336xc;

import Qa.i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class M extends Qa.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final a f45306s = new a(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final String f45307r;

    public static final class a implements i.c {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public M(String str) {
        super(f45306s);
        this.f45307r = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof M) && n.c(this.f45307r, ((M) obj).f45307r);
    }

    public int hashCode() {
        return this.f45307r.hashCode();
    }

    public String toString() {
        return "CoroutineName(" + this.f45307r + ')';
    }
}
