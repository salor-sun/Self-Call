package dev.hyo.openiap.listener;

import M8.C1128s;
import Na.AbstractC1199u;
import com.swmansion.reanimated.BuildConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010JD\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001e\u0010\fR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010\u0010¨\u0006!"}, d2 = {"Ldev/hyo/openiap/listener/DeveloperProvidedBillingDetails;", "", "", "externalTransactionToken", "linkUri", "originalExternalTransactionId", "", "LM8/s;", "products", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Ldev/hyo/openiap/listener/DeveloperProvidedBillingDetails;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getExternalTransactionToken", "getLinkUri", "getOriginalExternalTransactionId", "Ljava/util/List;", "getProducts", "openiap_playRelease"}, k = 1, mv = {2, 2, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final /* data */ class DeveloperProvidedBillingDetails {
    public static final int $stable = 8;
    private final String externalTransactionToken;
    private final String linkUri;
    private final String originalExternalTransactionId;
    private final List<C1128s> products;

    public DeveloperProvidedBillingDetails(String str, String str2, String str3, List<C1128s> list) {
        n.g(list, "products");
        this.externalTransactionToken = str;
        this.linkUri = str2;
        this.originalExternalTransactionId = str3;
        this.products = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DeveloperProvidedBillingDetails copy$default(DeveloperProvidedBillingDetails developerProvidedBillingDetails, String str, String str2, String str3, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = developerProvidedBillingDetails.externalTransactionToken;
        }
        if ((i10 & 2) != 0) {
            str2 = developerProvidedBillingDetails.linkUri;
        }
        if ((i10 & 4) != 0) {
            str3 = developerProvidedBillingDetails.originalExternalTransactionId;
        }
        if ((i10 & 8) != 0) {
            list = developerProvidedBillingDetails.products;
        }
        return developerProvidedBillingDetails.copy(str, str2, str3, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getExternalTransactionToken() {
        return this.externalTransactionToken;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLinkUri() {
        return this.linkUri;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOriginalExternalTransactionId() {
        return this.originalExternalTransactionId;
    }

    public final List<C1128s> component4() {
        return this.products;
    }

    public final DeveloperProvidedBillingDetails copy(String externalTransactionToken, String linkUri, String originalExternalTransactionId, List<C1128s> products) {
        n.g(products, "products");
        return new DeveloperProvidedBillingDetails(externalTransactionToken, linkUri, originalExternalTransactionId, products);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeveloperProvidedBillingDetails)) {
            return false;
        }
        DeveloperProvidedBillingDetails developerProvidedBillingDetails = (DeveloperProvidedBillingDetails) other;
        return n.c(this.externalTransactionToken, developerProvidedBillingDetails.externalTransactionToken) && n.c(this.linkUri, developerProvidedBillingDetails.linkUri) && n.c(this.originalExternalTransactionId, developerProvidedBillingDetails.originalExternalTransactionId) && n.c(this.products, developerProvidedBillingDetails.products);
    }

    public final String getExternalTransactionToken() {
        return this.externalTransactionToken;
    }

    public final String getLinkUri() {
        return this.linkUri;
    }

    public final String getOriginalExternalTransactionId() {
        return this.originalExternalTransactionId;
    }

    public final List<C1128s> getProducts() {
        return this.products;
    }

    public int hashCode() {
        String str = this.externalTransactionToken;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.linkUri;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.originalExternalTransactionId;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.products.hashCode();
    }

    public String toString() {
        return "DeveloperProvidedBillingDetails(externalTransactionToken=" + this.externalTransactionToken + ", linkUri=" + this.linkUri + ", originalExternalTransactionId=" + this.originalExternalTransactionId + ", products=" + this.products + ")";
    }

    public /* synthetic */ DeveloperProvidedBillingDetails(String str, String str2, String str3, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? AbstractC1199u.l() : list);
    }
}
