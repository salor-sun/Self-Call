package com.android.billingclient.api;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.android.billingclient.api.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1994d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f28120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f28121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f28122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f28123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.gms.internal.play_billing.S f28124e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList f28125f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f28126g;

    /* JADX INFO: renamed from: com.android.billingclient.api.d$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f28127a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f28128b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List f28129c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f28130d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private c.a f28131e;

        /* synthetic */ a(p327x3.L l10) {
            c.a aVarA = c.a();
            c.a.e(aVarA);
            this.f28131e = aVarA;
        }

        public C1994d a() {
            List list = this.f28129c;
            if (list == null || list.isEmpty()) {
                throw new IllegalArgumentException("Details of the products must be provided.");
            }
            List list2 = this.f28129c;
            if (list2 != null) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if (((b) it.next()) == null) {
                        throw new IllegalArgumentException("ProductDetailsParams cannot be null.");
                    }
                }
            }
            C1994d c1994d = new C1994d(null);
            c1994d.f28120a = !((b) this.f28129c.get(0)).c().i().isEmpty();
            c1994d.f28121b = this.f28127a;
            c1994d.f28122c = this.f28128b;
            c1994d.f28123d = this.f28131e.a();
            c1994d.f28125f = new ArrayList();
            c1994d.f28126g = this.f28130d;
            List list3 = this.f28129c;
            c1994d.f28124e = list3 != null ? com.google.android.gms.internal.play_billing.S.r(list3) : com.google.android.gms.internal.play_billing.S.s();
            c1994d.getClass();
            return c1994d;
        }

        public a b(boolean z10) {
            this.f28130d = z10;
            return this;
        }

        public a c(String str) {
            this.f28127a = str;
            return this;
        }

        public a d(String str) {
            this.f28128b = str;
            return this;
        }

        public a e(List list) {
            this.f28129c = new ArrayList(list);
            return this;
        }

        public a f(c cVar) {
            this.f28131e = c.c(cVar);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.d$b */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C1999i f28132a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f28133b;

        /* JADX INFO: renamed from: com.android.billingclient.api.d$b$a */
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private C1999i f28134a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f28135b;

            /* synthetic */ a(p327x3.L l10) {
            }

            static /* bridge */ /* synthetic */ C0381b d(a aVar) {
                aVar.getClass();
                return null;
            }

            public b a() {
                com.google.android.gms.internal.play_billing.B.c(this.f28134a, "ProductDetails is required for constructing ProductDetailsParams.");
                return new b(this, null);
            }

            public a b(String str) {
                if (TextUtils.isEmpty(str)) {
                    throw new IllegalArgumentException("offerToken can not be empty");
                }
                this.f28135b = str;
                return this;
            }

            public a c(C1999i c1999i) {
                this.f28134a = c1999i;
                if (c1999i.c() != null) {
                    c1999i.c().getClass();
                    C1999i.b bVarC = c1999i.c();
                    if (bVarC.g() != null) {
                        this.f28135b = bVarC.g();
                    }
                }
                return this;
            }
        }

        /* JADX INFO: renamed from: com.android.billingclient.api.d$b$b, reason: collision with other inner class name */
        public static class C0381b {

            /* JADX INFO: renamed from: com.android.billingclient.api.d$b$b$a */
            public static class a {
            }
        }

        /* synthetic */ b(a aVar, p327x3.L l10) {
            this.f28132a = aVar.f28134a;
            this.f28133b = aVar.f28135b;
            a.d(aVar);
        }

        public static a b() {
            return new a(null);
        }

        public C0381b a() {
            return null;
        }

        public final C1999i c() {
            return this.f28132a;
        }

        public final String d() {
            return this.f28133b;
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.d$c */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f28136a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f28137b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f28138c = 0;

        /* JADX INFO: renamed from: com.android.billingclient.api.d$c$a */
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private String f28139a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f28140b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private boolean f28141c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f28142d = 0;

            /* synthetic */ a(p327x3.L l10) {
            }

            static /* synthetic */ a e(a aVar) {
                aVar.f28141c = true;
                return aVar;
            }

            public c a() {
                boolean z10 = true;
                p327x3.L l10 = null;
                if (TextUtils.isEmpty(this.f28139a) && TextUtils.isEmpty(null)) {
                    z10 = false;
                }
                boolean zIsEmpty = TextUtils.isEmpty(this.f28140b);
                if (z10 && !zIsEmpty) {
                    throw new IllegalArgumentException("Please provide Old SKU purchase information(token/id) or original external transaction id, not both.");
                }
                if (!this.f28141c && !z10 && zIsEmpty) {
                    throw new IllegalArgumentException("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                }
                c cVar = new c(l10);
                cVar.f28136a = this.f28139a;
                cVar.f28138c = this.f28142d;
                cVar.f28137b = this.f28140b;
                return cVar;
            }

            public a b(String str) {
                this.f28139a = str;
                return this;
            }

            public a c(String str) {
                this.f28140b = str;
                return this;
            }

            public a d(int i10) {
                this.f28142d = i10;
                return this;
            }
        }

        /* synthetic */ c(p327x3.L l10) {
        }

        public static a a() {
            return new a(null);
        }

        static /* bridge */ /* synthetic */ a c(c cVar) {
            a aVarA = a();
            aVarA.b(cVar.f28136a);
            aVarA.d(cVar.f28138c);
            aVarA.c(cVar.f28137b);
            return aVarA;
        }

        final int b() {
            return this.f28138c;
        }

        final String d() {
            return this.f28136a;
        }

        final String e() {
            return this.f28137b;
        }
    }

    /* synthetic */ C1994d(p327x3.L l10) {
    }

    public static a b() {
        return new a(null);
    }

    public p327x3.r a() {
        return null;
    }

    public int c() {
        return 0;
    }

    public final int d() {
        return this.f28123d.b();
    }

    public long e() {
        return 0L;
    }

    final C1995e f() {
        C1999i.b bVar;
        if (this.f28124e.isEmpty()) {
            return a0.f28054i;
        }
        b bVar2 = (b) this.f28124e.get(0);
        for (int i10 = 1; i10 < this.f28124e.size(); i10++) {
            b bVar3 = (b) this.f28124e.get(i10);
            if (!bVar3.c().f().equals(bVar2.c().f()) && !bVar3.c().f().equals("play_pass_subs")) {
                return a0.a(5, "All products should have same ProductType.");
            }
        }
        String strI = bVar2.c().i();
        HashMap map = new HashMap();
        HashSet<String> hashSet = new HashSet();
        com.google.android.gms.internal.play_billing.S s10 = this.f28124e;
        int size = s10.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar4 = (b) s10.get(i11);
            bVar4.a();
            if (bVar4.c().g() != null && bVar4.d() == null) {
                return a0.a(5, String.format("offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: %s", bVar4.c().e()));
            }
            if (map.containsKey(bVar4.c().e())) {
                return a0.a(5, String.format("ProductId can not be duplicated. Invalid product id: %s.", bVar4.c().e()));
            }
            map.put(bVar4.c().e(), bVar4);
            if (!bVar2.c().f().equals("play_pass_subs") && !bVar4.c().f().equals("play_pass_subs") && !strI.equals(bVar4.c().i())) {
                return a0.a(5, "All products must have the same package name.");
            }
        }
        for (String str : hashSet) {
            if (map.containsKey(str)) {
                ((b) map.get(str)).a();
                return a0.a(5, String.format("OldProductId must not be one of the products to be purchased. Invalid old product id: %s.", str));
            }
        }
        List listD = bVar2.c().d();
        String strD = bVar2.d();
        if (strD != null && listD != null) {
            Iterator it = listD.iterator();
            do {
                if (!it.hasNext()) {
                    bVar = null;
                    break;
                }
                bVar = (C1999i.b) it.next();
            } while (!strD.equals(bVar.g()));
            if (bVar != null && bVar.n() != null) {
                return a0.a(5, "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay.");
            }
        }
        return a0.f28054i;
    }

    public final String g() {
        return this.f28121b;
    }

    public final String h() {
        return this.f28122c;
    }

    public String i() {
        return null;
    }

    public final String j() {
        return this.f28123d.d();
    }

    public final String k() {
        return this.f28123d.e();
    }

    public final ArrayList l() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f28125f);
        return arrayList;
    }

    public final List m() {
        return this.f28124e;
    }

    public final boolean v() {
        return this.f28126g;
    }

    final boolean w() {
        if (this.f28121b != null || this.f28122c != null || this.f28123d.e() != null || this.f28123d.b() != 0 || this.f28120a || this.f28126g) {
            return true;
        }
        com.google.android.gms.internal.play_billing.S s10 = this.f28124e;
        if (s10 != null) {
            int size = s10.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((b) s10.get(i10)).a();
            }
        }
        return false;
    }
}
