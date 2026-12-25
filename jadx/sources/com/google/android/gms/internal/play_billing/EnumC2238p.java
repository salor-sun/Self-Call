package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
enum EnumC2238p {
    RESPONSE_CODE_UNSPECIFIED(-999),
    SERVICE_TIMEOUT(-3),
    FEATURE_NOT_SUPPORTED(-2),
    SERVICE_DISCONNECTED(-1),
    OK(0),
    USER_CANCELED(1),
    SERVICE_UNAVAILABLE(2),
    BILLING_UNAVAILABLE(3),
    ITEM_UNAVAILABLE(4),
    DEVELOPER_ERROR(5),
    ERROR(6),
    ITEM_ALREADY_OWNED(7),
    ITEM_NOT_OWNED(8),
    EXPIRED_OFFER_TOKEN(11),
    NETWORK_ERROR(12);


    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final V f31741G;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f31752q;

    static {
        U u10 = new U();
        for (EnumC2238p enumC2238p : values()) {
            u10.a(Integer.valueOf(enumC2238p.f31752q), enumC2238p);
        }
        f31741G = u10.b();
    }

    EnumC2238p(int i10) {
        this.f31752q = i10;
    }

    static EnumC2238p a(int i10) {
        V v10 = f31741G;
        Integer numValueOf = Integer.valueOf(i10);
        return !v10.containsKey(numValueOf) ? RESPONSE_CODE_UNSPECIFIED : (EnumC2238p) v10.get(numValueOf);
    }
}
