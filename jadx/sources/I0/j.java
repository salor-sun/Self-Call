package I0;

import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f7318b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final j f7319c = new j(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final j f7320d = new j(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final j f7321e = new j(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7322a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final j a() {
            return j.f7321e;
        }

        public final j b() {
            return j.f7319c;
        }

        public final j c() {
            return j.f7320d;
        }

        private a() {
        }
    }

    public j(int i10) {
        this.f7322a = i10;
    }

    public final boolean d(j jVar) {
        int i10 = this.f7322a;
        return (jVar.f7322a | i10) == i10;
    }

    public final int e() {
        return this.f7322a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && this.f7322a == ((j) obj).f7322a;
    }

    public int hashCode() {
        return this.f7322a;
    }

    public String toString() {
        if (this.f7322a == 0) {
            return "TextDecoration.None";
        }
        ArrayList arrayList = new ArrayList();
        if ((this.f7322a & f7320d.f7322a) != 0) {
            arrayList.add("Underline");
        }
        if ((this.f7322a & f7321e.f7322a) != 0) {
            arrayList.add("LineThrough");
        }
        if (arrayList.size() == 1) {
            return "TextDecoration." + ((String) arrayList.get(0));
        }
        return "TextDecoration[" + M0.a.d(arrayList, ", ", null, null, 0, null, null, 62, null) + ']';
    }
}
