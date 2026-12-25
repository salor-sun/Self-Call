package p142k0;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f38447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f38448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f38449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f38450d;

    public b(float f10, float f11, long j10, int i10) {
        this.f38447a = f10;
        this.f38448b = f11;
        this.f38449c = j10;
        this.f38450d = i10;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return bVar.f38447a == this.f38447a && bVar.f38448b == this.f38448b && bVar.f38449c == this.f38449c && bVar.f38450d == this.f38450d;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.f38447a) * 31) + Float.hashCode(this.f38448b)) * 31) + Long.hashCode(this.f38449c)) * 31) + Integer.hashCode(this.f38450d);
    }

    public String toString() {
        return "RotaryScrollEvent(verticalScrollPixels=" + this.f38447a + ",horizontalScrollPixels=" + this.f38448b + ",uptimeMillis=" + this.f38449c + ",deviceId=" + this.f38450d + ')';
    }
}
