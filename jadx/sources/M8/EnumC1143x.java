package M8;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: M8.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC1143x {
    Unknown("unknown"),
    UserCancelled("user-cancelled"),
    UserError("user-error"),
    ItemUnavailable("item-unavailable"),
    RemoteError("remote-error"),
    NetworkError("network-error"),
    ServiceError("service-error"),
    ReceiptFailed("receipt-failed"),
    ReceiptFinished("receipt-finished"),
    ReceiptFinishedFailed("receipt-finished-failed"),
    PurchaseVerificationFailed("purchase-verification-failed"),
    PurchaseVerificationFinished("purchase-verification-finished"),
    PurchaseVerificationFinishFailed("purchase-verification-finish-failed"),
    NotPrepared("not-prepared"),
    NotEnded("not-ended"),
    AlreadyOwned("already-owned"),
    DeveloperError("developer-error"),
    BillingResponseJsonParseError("billing-response-json-parse-error"),
    DeferredPayment("deferred-payment"),
    Interrupted("interrupted"),
    IapNotAvailable("iap-not-available"),
    PurchaseError("purchase-error"),
    SyncError("sync-error"),
    TransactionValidationFailed("transaction-validation-failed"),
    ActivityUnavailable("activity-unavailable"),
    AlreadyPrepared("already-prepared"),
    Pending("pending"),
    ConnectionClosed("connection-closed"),
    InitConnection("init-connection"),
    ServiceDisconnected("service-disconnected"),
    ServiceTimeout("service-timeout"),
    QueryProduct("query-product"),
    SkuNotFound("sku-not-found"),
    SkuOfferMismatch("sku-offer-mismatch"),
    ItemNotOwned("item-not-owned"),
    BillingUnavailable("billing-unavailable"),
    FeatureNotSupported("feature-not-supported"),
    EmptySkuList("empty-sku-list"),
    DuplicatePurchase("duplicate-purchase");


    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f10853g0 = Ta.a.a(a());

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f10854r = new a(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f10863q;

    /* JADX INFO: renamed from: M8.x$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final EnumC1143x a(String str) {
            p026bb.n.g(str, "value");
            switch (str.hashCode()) {
                case -2125705996:
                    if (str.equals("TransactionValidationFailed")) {
                        return EnumC1143x.TransactionValidationFailed;
                    }
                    break;
                case -2070993780:
                    if (str.equals("SkuNotFound")) {
                        return EnumC1143x.SkuNotFound;
                    }
                    break;
                case -2069606034:
                    if (str.equals("EmptySkuList")) {
                        return EnumC1143x.EmptySkuList;
                    }
                    break;
                case -2048694871:
                    if (str.equals("network-error")) {
                        return EnumC1143x.NetworkError;
                    }
                    break;
                case -2004214414:
                    if (str.equals("receipt-failed")) {
                        return EnumC1143x.ReceiptFailed;
                    }
                    break;
                case -1975534371:
                    if (str.equals("UserError")) {
                        return EnumC1143x.UserError;
                    }
                    break;
                case -1947652542:
                    if (str.equals("interrupted")) {
                        return EnumC1143x.Interrupted;
                    }
                    break;
                case -1940352027:
                    if (str.equals("ItemNotOwned")) {
                        return EnumC1143x.ItemNotOwned;
                    }
                    break;
                case -1875591534:
                    if (str.equals("activity-unavailable")) {
                        return EnumC1143x.ActivityUnavailable;
                    }
                    break;
                case -1820504051:
                    if (str.equals("SyncError")) {
                        return EnumC1143x.SyncError;
                    }
                    break;
                case -1809505507:
                    if (str.equals("ItemUnavailable")) {
                        return EnumC1143x.ItemUnavailable;
                    }
                    break;
                case -1760074802:
                    if (str.equals("empty-sku-list")) {
                        return EnumC1143x.EmptySkuList;
                    }
                    break;
                case -1754234646:
                    if (str.equals("query-product")) {
                        return EnumC1143x.QueryProduct;
                    }
                    break;
                case -1725642728:
                    if (str.equals("purchase-verification-finished")) {
                        return EnumC1143x.PurchaseVerificationFinished;
                    }
                    break;
                case -1646973954:
                    if (str.equals("billing-unavailable")) {
                        return EnumC1143x.BillingUnavailable;
                    }
                    break;
                case -1593116262:
                    if (str.equals("iap-not-available")) {
                        return EnumC1143x.IapNotAvailable;
                    }
                    break;
                case -1495183803:
                    if (str.equals("developer-error")) {
                        return EnumC1143x.DeveloperError;
                    }
                    break;
                case -1491273661:
                    if (str.equals("billing-response-json-parse-error")) {
                        return EnumC1143x.BillingResponseJsonParseError;
                    }
                    break;
                case -1436117703:
                    if (str.equals("PurchaseVerificationFailed")) {
                        return EnumC1143x.PurchaseVerificationFailed;
                    }
                    break;
                case -1145826879:
                    if (str.equals("remote-error")) {
                        return EnumC1143x.RemoteError;
                    }
                    break;
                case -1055415898:
                    if (str.equals("UserCancelled")) {
                        return EnumC1143x.UserCancelled;
                    }
                    break;
                case -1024143848:
                    if (str.equals("deferred-payment")) {
                        return EnumC1143x.DeferredPayment;
                    }
                    break;
                case -1015548465:
                    if (str.equals("user-cancelled")) {
                        return EnumC1143x.UserCancelled;
                    }
                    break;
                case -861964242:
                    if (str.equals("InitConnection")) {
                        return EnumC1143x.InitConnection;
                    }
                    break;
                case -750578562:
                    if (str.equals("DeveloperError")) {
                        return EnumC1143x.DeveloperError;
                    }
                    break;
                case -682587753:
                    if (str.equals("pending")) {
                        return EnumC1143x.Pending;
                    }
                    break;
                case -548928153:
                    if (str.equals("PurchaseError")) {
                        return EnumC1143x.PurchaseError;
                    }
                    break;
                case -451978669:
                    if (str.equals("service-disconnected")) {
                        return EnumC1143x.ServiceDisconnected;
                    }
                    break;
                case -443081395:
                    if (str.equals("AlreadyOwned")) {
                        return EnumC1143x.AlreadyOwned;
                    }
                    break;
                case -439062006:
                    if (str.equals("ConnectionClosed")) {
                        return EnumC1143x.ConnectionClosed;
                    }
                    break;
                case -424751806:
                    if (str.equals("RemoteError")) {
                        return EnumC1143x.RemoteError;
                    }
                    break;
                case -284840886:
                    if (str.equals("unknown")) {
                        return EnumC1143x.Unknown;
                    }
                    break;
                case -279783902:
                    if (str.equals("Interrupted")) {
                        return EnumC1143x.Interrupted;
                    }
                    break;
                case -226772212:
                    if (str.equals("DuplicatePurchase")) {
                        return EnumC1143x.DuplicatePurchase;
                    }
                    break;
                case -59448052:
                    if (str.equals("ServiceTimeout")) {
                        return EnumC1143x.ServiceTimeout;
                    }
                    break;
                case -50558827:
                    if (str.equals("AlreadyPrepared")) {
                        return EnumC1143x.AlreadyPrepared;
                    }
                    break;
                case 120785050:
                    if (str.equals("NetworkError")) {
                        return EnumC1143x.NetworkError;
                    }
                    break;
                case 183099200:
                    if (str.equals("not-ended")) {
                        return EnumC1143x.NotEnded;
                    }
                    break;
                case 213557837:
                    if (str.equals("SkuOfferMismatch")) {
                        return EnumC1143x.SkuOfferMismatch;
                    }
                    break;
                case 289730439:
                    if (str.equals("ReceiptFinishedFailed")) {
                        return EnumC1143x.ReceiptFinishedFailed;
                    }
                    break;
                case 325864803:
                    if (str.equals("purchase-verification-failed")) {
                        return EnumC1143x.PurchaseVerificationFailed;
                    }
                    break;
                case 421159062:
                    if (str.equals("item-unavailable")) {
                        return EnumC1143x.ItemUnavailable;
                    }
                    break;
                case 424197021:
                    if (str.equals("feature-not-supported")) {
                        return EnumC1143x.FeatureNotSupported;
                    }
                    break;
                case 465987132:
                    if (str.equals("purchase-error")) {
                        return EnumC1143x.PurchaseError;
                    }
                    break;
                case 475830389:
                    if (str.equals("ReceiptFailed")) {
                        return EnumC1143x.ReceiptFailed;
                    }
                    break;
                case 490376582:
                    if (str.equals("user-error")) {
                        return EnumC1143x.UserError;
                    }
                    break;
                case 500324467:
                    if (str.equals("ServiceError")) {
                        return EnumC1143x.ServiceError;
                    }
                    break;
                case 573630705:
                    if (str.equals("item-not-owned")) {
                        return EnumC1143x.ItemNotOwned;
                    }
                    break;
                case 630663536:
                    if (str.equals("ServiceDisconnected")) {
                        return EnumC1143x.ServiceDisconnected;
                    }
                    break;
                case 657364650:
                    if (str.equals("ReceiptFinished")) {
                        return EnumC1143x.ReceiptFinished;
                    }
                    break;
                case 807323664:
                    if (str.equals("NotPrepared")) {
                        return EnumC1143x.NotPrepared;
                    }
                    break;
                case 911162467:
                    if (str.equals("receipt-finished-failed")) {
                        return EnumC1143x.ReceiptFinishedFailed;
                    }
                    break;
                case 914340795:
                    if (str.equals("init-connection")) {
                        return EnumC1143x.InitConnection;
                    }
                    break;
                case 969175625:
                    if (str.equals("service-timeout")) {
                        return EnumC1143x.ServiceTimeout;
                    }
                    break;
                case 982065527:
                    if (str.equals("Pending")) {
                        return EnumC1143x.Pending;
                    }
                    break;
                case 1001349206:
                    if (str.equals("sync-error")) {
                        return EnumC1143x.SyncError;
                    }
                    break;
                case 1012033196:
                    if (str.equals("PurchaseVerificationFinishFailed")) {
                        return EnumC1143x.PurchaseVerificationFinishFailed;
                    }
                    break;
                case 1041158247:
                    if (str.equals("receipt-finished")) {
                        return EnumC1143x.ReceiptFinished;
                    }
                    break;
                case 1050367183:
                    if (str.equals("sku-offer-mismatch")) {
                        return EnumC1143x.SkuOfferMismatch;
                    }
                    break;
                case 1127092464:
                    if (str.equals("service-error")) {
                        return EnumC1143x.ServiceError;
                    }
                    break;
                case 1239437045:
                    if (str.equals("BillingUnavailable")) {
                        return EnumC1143x.BillingUnavailable;
                    }
                    break;
                case 1298312999:
                    if (str.equals("QueryProduct")) {
                        return EnumC1143x.QueryProduct;
                    }
                    break;
                case 1319434043:
                    if (str.equals("connection-closed")) {
                        return EnumC1143x.ConnectionClosed;
                    }
                    break;
                case 1336550817:
                    if (str.equals("ActivityUnavailable")) {
                        return EnumC1143x.ActivityUnavailable;
                    }
                    break;
                case 1379812394:
                    if (str.equals("Unknown")) {
                        return EnumC1143x.Unknown;
                    }
                    break;
                case 1384704503:
                    if (str.equals("not-prepared")) {
                        return EnumC1143x.NotPrepared;
                    }
                    break;
                case 1518253955:
                    if (str.equals("duplicate-purchase")) {
                        return EnumC1143x.DuplicatePurchase;
                    }
                    break;
                case 1521250926:
                    if (str.equals("PurchaseVerificationFinished")) {
                        return EnumC1143x.PurchaseVerificationFinished;
                    }
                    break;
                case 1567246866:
                    if (str.equals("already-prepared")) {
                        return EnumC1143x.AlreadyPrepared;
                    }
                    break;
                case 1596759313:
                    if (str.equals("FeatureNotSupported")) {
                        return EnumC1143x.FeatureNotSupported;
                    }
                    break;
                case 1616994247:
                    if (str.equals("NotEnded")) {
                        return EnumC1143x.NotEnded;
                    }
                    break;
                case 1644872418:
                    if (str.equals("transaction-validation-failed")) {
                        return EnumC1143x.TransactionValidationFailed;
                    }
                    break;
                case 1664881904:
                    if (str.equals("already-owned")) {
                        return EnumC1143x.AlreadyOwned;
                    }
                    break;
                case 1686326104:
                    if (str.equals("sku-not-found")) {
                        return EnumC1143x.SkuNotFound;
                    }
                    break;
                case 1713473233:
                    if (str.equals("purchase-verification-finish-failed")) {
                        return EnumC1143x.PurchaseVerificationFinishFailed;
                    }
                    break;
                case 1776922887:
                    if (str.equals("DeferredPayment")) {
                        return EnumC1143x.DeferredPayment;
                    }
                    break;
                case 1915902862:
                    if (str.equals("IapNotAvailable")) {
                        return EnumC1143x.IapNotAvailable;
                    }
                    break;
                case 2057076985:
                    if (str.equals("BillingResponseJsonParseError")) {
                        return EnumC1143x.BillingResponseJsonParseError;
                    }
                    break;
            }
            throw new IllegalArgumentException("Unknown ErrorCode value: " + str);
        }

        private a() {
        }
    }

    EnumC1143x(String str) {
        this.f10863q = str;
    }

    public final String f() {
        return this.f10863q;
    }
}
