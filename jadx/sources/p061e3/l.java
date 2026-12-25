package p061e3;

import Na.O;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p313w3.AbstractC3092c;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f34443b = new b(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f34444c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f34445a;

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f34447b = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f34448a;

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        public c(Object obj) {
            this.f34448a = obj;
        }

        public final Object a() {
            return this.f34448a;
        }
    }

    public /* synthetic */ l(Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(map);
    }

    public final Map b() {
        return this.f34445a;
    }

    public final Object c(c cVar) {
        return this.f34445a.get(cVar);
    }

    public final a d() {
        return new a(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && n.c(this.f34445a, ((l) obj).f34445a);
    }

    public int hashCode() {
        return this.f34445a.hashCode();
    }

    public String toString() {
        return "Extras(data=" + this.f34445a + ')';
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f34446a;

        public a() {
            this.f34446a = new LinkedHashMap();
        }

        public final l a() {
            return new l(AbstractC3092c.d(this.f34446a), null);
        }

        public final a b(c cVar, Object obj) {
            if (obj != null) {
                this.f34446a.put(cVar, obj);
                return this;
            }
            this.f34446a.remove(cVar);
            return this;
        }

        public a(Map map) {
            this.f34446a = O.w(map);
        }

        public a(l lVar) {
            this.f34446a = O.w(lVar.f34445a);
        }
    }

    private l(Map map) {
        this.f34445a = map;
    }
}
