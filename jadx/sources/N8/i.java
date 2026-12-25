package N8;

import M8.C1120p;
import M8.EnumC1052a1;
import M8.L1;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f11508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Boolean f11509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f11510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f11511d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f11512e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f11513f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f11514g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Integer f11515h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f11516i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final L1 f11517j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final C1120p f11518k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final EnumC1052a1 f11519l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Boolean f11520m;

    public i(List list, Boolean bool, String str, String str2, String str3, String str4, String str5, Integer num, List list2, L1 l10, C1120p c1120p, EnumC1052a1 enumC1052a1, Boolean bool2) {
        p026bb.n.g(list, "skus");
        p026bb.n.g(enumC1052a1, "type");
        this.f11508a = list;
        this.f11509b = bool;
        this.f11510c = str;
        this.f11511d = str2;
        this.f11512e = str3;
        this.f11513f = str4;
        this.f11514g = str5;
        this.f11515h = num;
        this.f11516i = list2;
        this.f11517j = l10;
        this.f11518k = c1120p;
        this.f11519l = enumC1052a1;
        this.f11520m = bool2;
    }

    public final C1120p a() {
        return this.f11518k;
    }

    public final String b() {
        return this.f11510c;
    }

    public final String c() {
        return this.f11511d;
    }

    public final String d() {
        return this.f11512e;
    }

    public final String e() {
        return this.f11514g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return p026bb.n.c(this.f11508a, iVar.f11508a) && p026bb.n.c(this.f11509b, iVar.f11509b) && p026bb.n.c(this.f11510c, iVar.f11510c) && p026bb.n.c(this.f11511d, iVar.f11511d) && p026bb.n.c(this.f11512e, iVar.f11512e) && p026bb.n.c(this.f11513f, iVar.f11513f) && p026bb.n.c(this.f11514g, iVar.f11514g) && p026bb.n.c(this.f11515h, iVar.f11515h) && p026bb.n.c(this.f11516i, iVar.f11516i) && p026bb.n.c(this.f11517j, iVar.f11517j) && p026bb.n.c(this.f11518k, iVar.f11518k) && this.f11519l == iVar.f11519l && p026bb.n.c(this.f11520m, iVar.f11520m);
    }

    public final String f() {
        return this.f11513f;
    }

    public final Integer g() {
        return this.f11515h;
    }

    public final List h() {
        return this.f11508a;
    }

    public int hashCode() {
        int iHashCode = this.f11508a.hashCode() * 31;
        Boolean bool = this.f11509b;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.f11510c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f11511d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f11512e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f11513f;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f11514g;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.f11515h;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        List list = this.f11516i;
        int iHashCode9 = (iHashCode8 + (list == null ? 0 : list.hashCode())) * 31;
        L1 l10 = this.f11517j;
        int iHashCode10 = (iHashCode9 + (l10 == null ? 0 : l10.hashCode())) * 31;
        C1120p c1120p = this.f11518k;
        int iHashCode11 = (((iHashCode10 + (c1120p == null ? 0 : c1120p.hashCode())) * 31) + this.f11519l.hashCode()) * 31;
        Boolean bool2 = this.f11520m;
        return iHashCode11 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final List i() {
        return this.f11516i;
    }

    public final L1 j() {
        return this.f11517j;
    }

    public final EnumC1052a1 k() {
        return this.f11519l;
    }

    public final Boolean l() {
        return this.f11520m;
    }

    public final Boolean m() {
        return this.f11509b;
    }

    public String toString() {
        return "AndroidPurchaseArgs(skus=" + this.f11508a + ", isOfferPersonalized=" + this.f11509b + ", obfuscatedAccountId=" + this.f11510c + ", obfuscatedProfileId=" + this.f11511d + ", offerToken=" + this.f11512e + ", purchaseToken=" + this.f11513f + ", originalExternalTransactionId=" + this.f11514g + ", replacementMode=" + this.f11515h + ", subscriptionOffers=" + this.f11516i + ", subscriptionProductReplacementParams=" + this.f11517j + ", developerBillingOption=" + this.f11518k + ", type=" + this.f11519l + ", useAlternativeBilling=" + this.f11520m + ")";
    }
}
