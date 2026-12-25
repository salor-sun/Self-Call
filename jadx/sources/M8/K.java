package M8;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public enum K {
    NoActionNeeded("no-action-needed"),
    SubscriptionStatusUpdated("subscription-status-updated");


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f9787q;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f9786v = Ta.a.a(a());

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f9782r = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    K(String str) {
        this.f9787q = str;
    }

    public final String f() {
        return this.f9787q;
    }
}
