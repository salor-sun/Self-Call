package T7;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f16703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f16704b;

    public b(float f10, c cVar) {
        while (cVar instanceof b) {
            cVar = ((b) cVar).f16703a;
            f10 += ((b) cVar).f16704b;
        }
        this.f16703a = cVar;
        this.f16704b = f10;
    }

    @Override // T7.c
    public float a(RectF rectF) {
        return Math.max(0.0f, this.f16703a.a(rectF) + this.f16704b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f16703a.equals(bVar.f16703a) && this.f16704b == bVar.f16704b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f16703a, Float.valueOf(this.f16704b)});
    }
}
