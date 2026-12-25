package p173m3;

import Na.AbstractC1199u;
import Na.O;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f39294b = new b(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f39295c = new a().b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f39296a;

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public /* synthetic */ n(Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(map);
    }

    public final Map b() {
        return this.f39296a;
    }

    public final String c(String str) {
        Map map = this.f39296a;
        String lowerCase = str.toLowerCase(Locale.ROOT);
        p026bb.n.f(lowerCase, "toLowerCase(...)");
        List list = (List) map.get(lowerCase);
        if (list != null) {
            return (String) AbstractC1199u.x0(list);
        }
        return null;
    }

    public final a d() {
        return new a(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n) && p026bb.n.c(this.f39296a, ((n) obj).f39296a);
    }

    public int hashCode() {
        return this.f39296a.hashCode();
    }

    public String toString() {
        return "NetworkHeaders(data=" + this.f39296a + ')';
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f39297a;

        public a() {
            this.f39297a = new LinkedHashMap();
        }

        public final a a(String str, String str2) {
            Map map = this.f39297a;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            p026bb.n.f(lowerCase, "toLowerCase(...)");
            Object arrayList = map.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList();
                map.put(lowerCase, arrayList);
            }
            ((List) arrayList).add(str2);
            return this;
        }

        public final n b() {
            return new n(O.t(this.f39297a), null);
        }

        public final a c(String str, String str2) {
            Map map = this.f39297a;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            p026bb.n.f(lowerCase, "toLowerCase(...)");
            map.put(lowerCase, AbstractC1199u.r(str2));
            return this;
        }

        public final a d(String str, List list) {
            Map map = this.f39297a;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            p026bb.n.f(lowerCase, "toLowerCase(...)");
            map.put(lowerCase, AbstractC1199u.W0(list));
            return this;
        }

        public a(n nVar) {
            Map map = nVar.f39296a;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), AbstractC1199u.W0((Collection) entry.getValue()));
            }
            this.f39297a = linkedHashMap;
        }
    }

    private n(Map map) {
        this.f39296a = map;
    }
}
