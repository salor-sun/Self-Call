package M8;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public enum K1 {
    Day("day"),
    Week("week"),
    Month("month"),
    Year("year"),
    Unknown("unknown");


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f9801q;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f9800y = Ta.a.a(a());

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f9793r = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    K1(String str) {
        this.f9801q = str;
    }

    public final String f() {
        return this.f9801q;
    }
}
