package M8;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: M8.c1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC1058c1 {
    Ok("ok"),
    NotFound("not-found"),
    NoOffersAvailable("no-offers-available"),
    Unknown("unknown");


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f10211q;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f10210x = Ta.a.a(a());

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f10204r = new a(null);

    /* JADX INFO: renamed from: M8.c1$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    EnumC1058c1(String str) {
        this.f10211q = str;
    }

    public final String f() {
        return this.f10211q;
    }
}
