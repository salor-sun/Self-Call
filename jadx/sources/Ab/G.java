package Ab;

import Na.AbstractC1199u;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final O f498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final O f499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f501d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f502e;

    public G(O o10, O o11, Map map) {
        p026bb.n.g(o10, "globalLevel");
        p026bb.n.g(map, "userDefinedLevelForSpecificAnnotation");
        this.f498a = o10;
        this.f499b = o11;
        this.f500c = map;
        this.f501d = Ma.j.b(new F(this));
        O o12 = O.IGNORE;
        this.f502e = o10 == o12 && o11 == o12 && map.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String[] b(G g10) {
        List listC = AbstractC1199u.c();
        listC.add(g10.f498a.f());
        O o10 = g10.f499b;
        if (o10 != null) {
            listC.add("under-migration:" + o10.f());
        }
        for (Map.Entry entry : g10.f500c.entrySet()) {
            listC.add('@' + entry.getKey() + ':' + ((O) entry.getValue()).f());
        }
        return (String[]) AbstractC1199u.a(listC).toArray(new String[0]);
    }

    public final O c() {
        return this.f498a;
    }

    public final O d() {
        return this.f499b;
    }

    public final Map e() {
        return this.f500c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G)) {
            return false;
        }
        G g10 = (G) obj;
        return this.f498a == g10.f498a && this.f499b == g10.f499b && p026bb.n.c(this.f500c, g10.f500c);
    }

    public final boolean f() {
        return this.f502e;
    }

    public int hashCode() {
        int iHashCode = this.f498a.hashCode() * 31;
        O o10 = this.f499b;
        return ((iHashCode + (o10 == null ? 0 : o10.hashCode())) * 31) + this.f500c.hashCode();
    }

    public String toString() {
        return "Jsr305Settings(globalLevel=" + this.f498a + ", migrationLevel=" + this.f499b + ", userDefinedLevelForSpecificAnnotation=" + this.f500c + ')';
    }

    public /* synthetic */ G(O o10, O o11, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(o10, (i10 & 2) != 0 ? null : o11, (i10 & 4) != 0 ? Na.O.i() : map);
    }
}
