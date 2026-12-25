package p166la;

import Na.O;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p111hb.g;

/* JADX INFO: loaded from: classes2.dex */
public enum r {
    AUDIO("audio", 2),
    PHOTO("photo", 1),
    VIDEO("video", 3),
    UNKNOWN("unknown", 0),
    ALL("all", null);


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f38897q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Integer f38898r;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f38896z = Ta.a.a(a());

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final a f38889s = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final r a(String str) {
            n.g(str, "constantName");
            for (r rVar : r.values()) {
                if (n.c(rVar.f(), str)) {
                    return rVar;
                }
            }
            return null;
        }

        public final Map b() {
            r[] rVarArrValues = r.values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(g.e(O.e(rVarArrValues.length), 16));
            for (r rVar : rVarArrValues) {
                Pair pair = new Pair(rVar.f(), rVar.f());
                linkedHashMap.put(pair.c(), pair.d());
            }
            return linkedHashMap;
        }

        private a() {
        }
    }

    r(String str, Integer num) {
        this.f38897q = str;
        this.f38898r = num;
    }

    public final String f() {
        return this.f38897q;
    }

    public final Integer g() {
        return this.f38898r;
    }
}
