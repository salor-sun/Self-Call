package p260s6;

import java.util.Locale;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public enum q {
    VISIBLE,
    HIDDEN,
    SCROLL;


    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f42952v = Ta.a.a(a());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f42947q = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final q a(String str) {
            n.g(str, "overflow");
            String lowerCase = str.toLowerCase(Locale.ROOT);
            n.f(lowerCase, "toLowerCase(...)");
            int iHashCode = lowerCase.hashCode();
            if (iHashCode == -1217487446) {
                if (lowerCase.equals("hidden")) {
                    return q.HIDDEN;
                }
                return null;
            }
            if (iHashCode == -907680051) {
                if (lowerCase.equals("scroll")) {
                    return q.SCROLL;
                }
                return null;
            }
            if (iHashCode == 466743410 && lowerCase.equals("visible")) {
                return q.VISIBLE;
            }
            return null;
        }

        private a() {
        }
    }

    public static final q f(String str) {
        return f42947q.a(str);
    }
}
