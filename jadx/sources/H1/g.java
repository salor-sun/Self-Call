package H1;

import D1.H;

/* JADX INFO: loaded from: classes.dex */
public final class g implements H.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f6545c;

    public g(long j10, long j11, long j12) {
        this.f6543a = j10;
        this.f6544b = j11;
        this.f6545c = j12;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f6543a == gVar.f6543a && this.f6544b == gVar.f6544b && this.f6545c == gVar.f6545c;
    }

    public int hashCode() {
        return ((((527 + p066e8.h.c(this.f6543a)) * 31) + p066e8.h.c(this.f6544b)) * 31) + p066e8.h.c(this.f6545c);
    }

    public String toString() {
        return "Mp4Timestamp: creation time=" + this.f6543a + ", modification time=" + this.f6544b + ", timescale=" + this.f6545c;
    }
}
