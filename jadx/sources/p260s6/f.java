package p260s6;

import java.util.Locale;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public enum f {
    SOLID,
    DASHED,
    DOTTED;


    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f42889v = Ta.a.a(a());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f42884q = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final f a(String str) {
            n.g(str, "borderStyle");
            String lowerCase = str.toLowerCase(Locale.ROOT);
            n.f(lowerCase, "toLowerCase(...)");
            int iHashCode = lowerCase.hashCode();
            if (iHashCode == -1338941519) {
                if (lowerCase.equals("dashed")) {
                    return f.DASHED;
                }
                return null;
            }
            if (iHashCode == -1325970902) {
                if (lowerCase.equals("dotted")) {
                    return f.DOTTED;
                }
                return null;
            }
            if (iHashCode == 109618859 && lowerCase.equals("solid")) {
                return f.SOLID;
            }
            return null;
        }

        private a() {
        }
    }

    public static final f f(String str) {
        return f42884q.a(str);
    }
}
