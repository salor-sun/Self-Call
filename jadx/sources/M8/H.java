package M8;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public enum H {
    Entitled("entitled"),
    PendingAcknowledgment("pending-acknowledgment"),
    Pending("pending"),
    Canceled("canceled"),
    Expired("expired"),
    ReadyToConsume("ready-to-consume"),
    Consumed("consumed"),
    Unknown("unknown"),
    Inauthentic("inauthentic");


    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f9724C = Ta.a.a(a());

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f9725r = new a(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f9734q;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final H a(String str) {
            p026bb.n.g(str, "value");
            switch (str.hashCode()) {
                case -2102111499:
                    if (str.equals("entitled")) {
                        return H.Entitled;
                    }
                    break;
                case -2037467371:
                    if (str.equals("Entitled")) {
                        return H.Entitled;
                    }
                    break;
                case -1510374114:
                    if (str.equals("PendingAcknowledgment")) {
                        return H.PendingAcknowledgment;
                    }
                    break;
                case -1309235419:
                    if (str.equals("expired")) {
                        return H.Expired;
                    }
                    break;
                case -1003813128:
                    if (str.equals("Inauthentic")) {
                        return H.Inauthentic;
                    }
                    break;
                case -1002383683:
                    if (str.equals("pending-acknowledgment")) {
                        return H.PendingAcknowledgment;
                    }
                    break;
                case -682587753:
                    if (str.equals("pending")) {
                        return H.Pending;
                    }
                    break;
                case -567770136:
                    if (str.equals("consumed")) {
                        return H.Consumed;
                    }
                    break;
                case -503126008:
                    if (str.equals("Consumed")) {
                        return H.Consumed;
                    }
                    break;
                case -332955372:
                    if (str.equals("ready-to-consume")) {
                        return H.ReadyToConsume;
                    }
                    break;
                case -284840886:
                    if (str.equals("unknown")) {
                        return H.Unknown;
                    }
                    break;
                case -123173735:
                    if (str.equals("canceled")) {
                        return H.Canceled;
                    }
                    break;
                case -58529607:
                    if (str.equals("Canceled")) {
                        return H.Canceled;
                    }
                    break;
                case 355417861:
                    if (str.equals("Expired")) {
                        return H.Expired;
                    }
                    break;
                case 982065527:
                    if (str.equals("Pending")) {
                        return H.Pending;
                    }
                    break;
                case 1243516606:
                    if (str.equals("ReadyToConsume")) {
                        return H.ReadyToConsume;
                    }
                    break;
                case 1379812394:
                    if (str.equals("Unknown")) {
                        return H.Unknown;
                    }
                    break;
                case 1623285528:
                    if (str.equals("inauthentic")) {
                        return H.Inauthentic;
                    }
                    break;
            }
            throw new IllegalArgumentException("Unknown IapkitPurchaseState value: " + str);
        }

        private a() {
        }
    }

    H(String str) {
        this.f9734q = str;
    }

    public final String f() {
        return this.f9734q;
    }
}
