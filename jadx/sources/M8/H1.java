package M8;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class H1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Function1 f9737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f9738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Function1 f9739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Function2 f9740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Function1 f9741e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Function1 f9742f;

    public H1(Function1 function1, Function1 function2, Function1 function3, Function2 function4, Function1 function5, Function1 function6) {
        this.f9737a = function1;
        this.f9738b = function2;
        this.f9739c = function3;
        this.f9740d = function4;
        this.f9741e = function5;
        this.f9742f = function6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H1)) {
            return false;
        }
        H1 h10 = (H1) obj;
        return p026bb.n.c(this.f9737a, h10.f9737a) && p026bb.n.c(this.f9738b, h10.f9738b) && p026bb.n.c(this.f9739c, h10.f9739c) && p026bb.n.c(this.f9740d, h10.f9740d) && p026bb.n.c(this.f9741e, h10.f9741e) && p026bb.n.c(this.f9742f, h10.f9742f);
    }

    public int hashCode() {
        Function1 function1 = this.f9737a;
        int iHashCode = (function1 == null ? 0 : function1.hashCode()) * 31;
        Function1 function2 = this.f9738b;
        int iHashCode2 = (iHashCode + (function2 == null ? 0 : function2.hashCode())) * 31;
        Function1 function3 = this.f9739c;
        int iHashCode3 = (iHashCode2 + (function3 == null ? 0 : function3.hashCode())) * 31;
        Function2 function4 = this.f9740d;
        int iHashCode4 = (iHashCode3 + (function4 == null ? 0 : function4.hashCode())) * 31;
        Function1 function5 = this.f9741e;
        int iHashCode5 = (iHashCode4 + (function5 == null ? 0 : function5.hashCode())) * 31;
        Function1 function6 = this.f9742f;
        return iHashCode5 + (function6 != null ? function6.hashCode() : 0);
    }

    public String toString() {
        return "SubscriptionHandlers(developerProvidedBillingAndroid=" + this.f9737a + ", promotedProductIOS=" + this.f9738b + ", purchaseError=" + this.f9739c + ", purchaseUpdated=" + this.f9740d + ", subscriptionBillingIssue=" + this.f9741e + ", userChoiceBillingAndroid=" + this.f9742f + ")";
    }

    public /* synthetic */ H1(Function1 function1, Function1 function2, Function1 function3, Function2 function4, Function1 function5, Function1 function6, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : function1, (i10 & 2) != 0 ? null : function2, (i10 & 4) != 0 ? null : function3, (i10 & 8) != 0 ? null : function4, (i10 & 16) != 0 ? null : function5, (i10 & 32) != 0 ? null : function6);
    }
}
