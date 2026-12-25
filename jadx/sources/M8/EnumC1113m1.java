package M8;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: M8.m1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC1113m1 {
    Pending("pending"),
    Purchased("purchased"),
    Unknown("unknown");


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f10692q;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f10691w = Ta.a.a(a());

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f10686r = new a(null);

    /* JADX INFO: renamed from: M8.m1$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    EnumC1113m1(String str) {
        this.f10692q = str;
    }

    public final String f() {
        return this.f10692q;
    }
}
