package p327x3;

import com.android.billingclient.api.AbstractC2004n;

/* JADX INFO: renamed from: x3.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3097b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f45181a;

    /* JADX INFO: renamed from: x3.b$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f45182a;

        /* synthetic */ a(AbstractC2004n abstractC2004n) {
        }

        public C3097b a() {
            String str = this.f45182a;
            if (str == null) {
                throw new IllegalArgumentException("Purchase token must be set");
            }
            C3097b c3097b = new C3097b(null);
            c3097b.f45181a = str;
            return c3097b;
        }

        public a b(String str) {
            this.f45182a = str;
            return this;
        }
    }

    /* synthetic */ C3097b(AbstractC2004n abstractC2004n) {
    }

    public static a b() {
        return new a(null);
    }

    public String a() {
        return this.f45181a;
    }
}
