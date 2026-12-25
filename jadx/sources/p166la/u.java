package p166la;

import Na.O;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p111hb.g;

/* JADX INFO: loaded from: classes2.dex */
public enum u {
    DEFAULT("default", "_id"),
    CREATION_TIME("creationTime", "datetaken"),
    MODIFICATION_TIME("modificationTime", "date_modified"),
    MEDIA_TYPE("mediaType", "media_type"),
    WIDTH(Snapshot.WIDTH, Snapshot.WIDTH),
    HEIGHT(Snapshot.HEIGHT, Snapshot.HEIGHT),
    DURATION("duration", "duration");


    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f38901B = Ta.a.a(a());

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final a f38902s = new a(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f38910q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final String f38911r;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final u a(String str) {
            n.g(str, "keyName");
            for (u uVar : u.values()) {
                if (n.c(uVar.f(), str)) {
                    return uVar;
                }
            }
            return null;
        }

        public final Map b() {
            u[] uVarArrValues = u.values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(g.e(O.e(uVarArrValues.length), 16));
            for (u uVar : uVarArrValues) {
                Pair pair = new Pair(uVar.f(), uVar.f());
                linkedHashMap.put(pair.c(), pair.d());
            }
            return linkedHashMap;
        }

        private a() {
        }
    }

    u(String str, String str2) {
        this.f38910q = str;
        this.f38911r = str2;
    }

    public final String f() {
        return this.f38910q;
    }

    public final String g() {
        return this.f38911r;
    }
}
