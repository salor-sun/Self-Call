package M8;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public enum G1 {
    NoApplicableSubResponseCode("no-applicable-sub-response-code"),
    PaymentDeclinedDueToInsufficientFunds("payment-declined-due-to-insufficient-funds"),
    UserIneligible("user-ineligible");


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f9721q;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f9720w = Ta.a.a(a());

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f9715r = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    G1(String str) {
        this.f9721q = str;
    }

    public final String f() {
        return this.f9721q;
    }
}
