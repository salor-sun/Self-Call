package com.android.billingclient.api;

/* JADX INFO: renamed from: com.android.billingclient.api.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1995e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f28143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f28144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f28145c;

    /* JADX INFO: renamed from: com.android.billingclient.api.e$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f28146a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f28147b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f28148c = "";

        /* synthetic */ a(p327x3.M m10) {
        }

        public C1995e a() {
            C1995e c1995e = new C1995e();
            c1995e.f28143a = this.f28146a;
            c1995e.f28144b = this.f28147b;
            c1995e.f28145c = this.f28148c;
            return c1995e;
        }

        public a b(String str) {
            this.f28148c = str;
            return this;
        }

        public a c(int i10) {
            this.f28147b = i10;
            return this;
        }

        public a d(int i10) {
            this.f28146a = i10;
            return this;
        }
    }

    public static a d() {
        return new a(null);
    }

    public String a() {
        return this.f28145c;
    }

    public int b() {
        return this.f28144b;
    }

    public int c() {
        return this.f28143a;
    }

    public String toString() {
        return "Response Code: " + com.google.android.gms.internal.play_billing.Q.j(this.f28143a) + ", Debug Message: " + this.f28145c;
    }
}
