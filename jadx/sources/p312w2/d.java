package p312w2;

import D1.H;
import p066e8.c;

/* JADX INFO: loaded from: classes.dex */
public final class d implements H.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f44890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f44891b;

    public d(float f10, int i10) {
        this.f44890a = f10;
        this.f44891b = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d.class == obj.getClass()) {
            d dVar = (d) obj;
            if (this.f44890a == dVar.f44890a && this.f44891b == dVar.f44891b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + c.a(this.f44890a)) * 31) + this.f44891b;
    }

    public String toString() {
        return "smta: captureFrameRate=" + this.f44890a + ", svcTemporalLayerCount=" + this.f44891b;
    }
}
