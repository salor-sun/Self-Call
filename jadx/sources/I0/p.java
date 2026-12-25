package I0;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f7336c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final p f7337d = new p(1.0f, 0.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f7338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f7339b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final p a() {
            return p.f7337d;
        }

        private a() {
        }
    }

    public p(float f10, float f11) {
        this.f7338a = f10;
        this.f7339b = f11;
    }

    public final float b() {
        return this.f7338a;
    }

    public final float c() {
        return this.f7339b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f7338a == pVar.f7338a && this.f7339b == pVar.f7339b;
    }

    public int hashCode() {
        return (Float.hashCode(this.f7338a) * 31) + Float.hashCode(this.f7339b);
    }

    public String toString() {
        return "TextGeometricTransform(scaleX=" + this.f7338a + ", skewX=" + this.f7339b + ')';
    }
}
