package com.android.billingclient.api;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.android.billingclient.api.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2000j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.internal.play_billing.S f28227a;

    /* JADX INFO: renamed from: com.android.billingclient.api.j$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.google.android.gms.internal.play_billing.S f28228a;

        /* synthetic */ a(p327x3.W w10) {
        }

        public C2000j a() {
            if (this.f28228a != null) {
                return new C2000j(this, null);
            }
            throw new IllegalArgumentException("Product list must be set to a non empty list.");
        }

        public a b(List list) {
            if (list == null || list.isEmpty()) {
                throw new IllegalArgumentException("Product list cannot be empty.");
            }
            HashSet hashSet = new HashSet();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                b bVar = (b) it.next();
                if (!"play_pass_subs".equals(bVar.d())) {
                    hashSet.add(bVar.d());
                }
            }
            if (hashSet.size() > 1) {
                throw new IllegalArgumentException("All products should be of the same product type.");
            }
            this.f28228a = com.google.android.gms.internal.play_billing.S.r(list);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.j$b */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f28229a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f28230b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f28231c;

        /* JADX INFO: renamed from: com.android.billingclient.api.j$b$a */
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private String f28232a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f28233b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private String f28234c;

            /* synthetic */ a(p327x3.W w10) {
            }

            public b a() {
                String str = this.f28234c;
                if ("first_party".equals(str)) {
                    throw new IllegalArgumentException("Serialized doc id must be provided for first party products.");
                }
                if (this.f28233b == null) {
                    throw new IllegalArgumentException("Product id must be provided.");
                }
                if (str != null) {
                    return new b(this, null);
                }
                throw new IllegalArgumentException("Product type must be provided.");
            }

            public a b(String str) {
                this.f28233b = str;
                return this;
            }

            public a c(String str) {
                this.f28234c = str;
                return this;
            }
        }

        /* synthetic */ b(a aVar, p327x3.W w10) {
            this.f28230b = aVar.f28233b;
            this.f28231c = aVar.f28234c;
            this.f28229a = aVar.f28232a;
        }

        public static a b() {
            return new a(null);
        }

        public String a() {
            return this.f28229a;
        }

        public final String c() {
            return this.f28230b;
        }

        public final String d() {
            return this.f28231c;
        }
    }

    /* synthetic */ C2000j(a aVar, p327x3.W w10) {
        this.f28227a = aVar.f28228a;
    }

    public static a a() {
        return new a(null);
    }

    public final com.google.android.gms.internal.play_billing.S b() {
        return this.f28227a;
    }

    public final String c() {
        return ((b) this.f28227a.get(0)).d();
    }
}
