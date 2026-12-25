package p119i5;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.I;
import p026bb.n;
import p244r4.b;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f37666e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f37667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f37668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f37669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f37670d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public g(int i10, int i11, float f10, float f11) {
        this.f37667a = i10;
        this.f37668b = i11;
        this.f37669c = f10;
        this.f37670d = f11;
        if (i10 <= 0) {
            throw new IllegalStateException("Check failed.");
        }
        if (i11 <= 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f37667a == gVar.f37667a && this.f37668b == gVar.f37668b;
    }

    public int hashCode() {
        return b.a(this.f37667a, this.f37668b);
    }

    public String toString() {
        I i10 = I.f27321a;
        String str = String.format(null, "%dx%d", Arrays.copyOf(new Object[]{Integer.valueOf(this.f37667a), Integer.valueOf(this.f37668b)}, 2));
        n.f(str, "format(...)");
        return str;
    }

    public /* synthetic */ g(int i10, int i11, float f10, float f11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, (i12 & 4) != 0 ? 2048.0f : f10, (i12 & 8) != 0 ? 0.6666667f : f11);
    }
}
