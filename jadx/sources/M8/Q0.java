package M8;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public enum Q0 {
    FreeTrial("free-trial"),
    PayAsYouGo("pay-as-you-go"),
    PayUpFront("pay-up-front"),
    Unknown("unknown");


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f9905q;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f9904x = Ta.a.a(a());

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f9898r = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    Q0(String str) {
        this.f9905q = str;
    }

    public final String f() {
        return this.f9905q;
    }
}
