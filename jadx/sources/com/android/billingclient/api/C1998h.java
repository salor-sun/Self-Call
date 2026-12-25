package com.android.billingclient.api;

/* JADX INFO: renamed from: com.android.billingclient.api.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1998h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f28164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f28165b;

    /* JADX INFO: renamed from: com.android.billingclient.api.h$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f28166a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f28167b;

        private a() {
        }

        public C1998h a() {
            if (!this.f28166a) {
                throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
            }
            return new C1998h(true, this.f28167b);
        }

        public a b() {
            this.f28166a = true;
            return this;
        }
    }

    private C1998h(boolean z10, boolean z11) {
        this.f28164a = z10;
        this.f28165b = z11;
    }

    public static a c() {
        return new a();
    }

    boolean a() {
        return this.f28164a;
    }

    boolean b() {
        return this.f28165b;
    }
}
