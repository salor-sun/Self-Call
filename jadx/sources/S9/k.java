package S9;

import android.content.Intent;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f16250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f16251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Intent f16252c;

    public k(int i10, int i11, Intent intent) {
        this.f16250a = i10;
        this.f16251b = i11;
        this.f16252c = intent;
    }

    public final int a() {
        return this.f16250a;
    }

    public final int b() {
        return this.f16251b;
    }

    public final Intent c() {
        return this.f16252c;
    }

    public final Intent d() {
        return this.f16252c;
    }

    public final int e() {
        return this.f16250a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f16250a == kVar.f16250a && this.f16251b == kVar.f16251b && n.c(this.f16252c, kVar.f16252c);
    }

    public final int f() {
        return this.f16251b;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.f16250a) * 31) + Integer.hashCode(this.f16251b)) * 31;
        Intent intent = this.f16252c;
        return iHashCode + (intent == null ? 0 : intent.hashCode());
    }

    public String toString() {
        return "OnActivityResultPayload(requestCode=" + this.f16250a + ", resultCode=" + this.f16251b + ", data=" + this.f16252c + ")";
    }
}
