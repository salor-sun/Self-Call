package T7;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f16702a;

    public a(float f10) {
        this.f16702a = f10;
    }

    @Override // T7.c
    public float a(RectF rectF) {
        return this.f16702a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f16702a == ((a) obj).f16702a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f16702a)});
    }
}
