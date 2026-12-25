package p312w2;

import D1.H;
import p066e8.h;

/* JADX INFO: loaded from: classes.dex */
public final class a implements H.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f44880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f44881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f44882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f44883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f44884e;

    public a(long j10, long j11, long j12, long j13, long j14) {
        this.f44880a = j10;
        this.f44881b = j11;
        this.f44882c = j12;
        this.f44883d = j13;
        this.f44884e = j14;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f44880a == aVar.f44880a && this.f44881b == aVar.f44881b && this.f44882c == aVar.f44882c && this.f44883d == aVar.f44883d && this.f44884e == aVar.f44884e) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((527 + h.c(this.f44880a)) * 31) + h.c(this.f44881b)) * 31) + h.c(this.f44882c)) * 31) + h.c(this.f44883d)) * 31) + h.c(this.f44884e);
    }

    public String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.f44880a + ", photoSize=" + this.f44881b + ", photoPresentationTimestampUs=" + this.f44882c + ", videoStartPosition=" + this.f44883d + ", videoSize=" + this.f44884e;
    }
}
