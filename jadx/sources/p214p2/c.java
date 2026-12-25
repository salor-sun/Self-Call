package p214p2;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f41038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f41039b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f41040a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f41041b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f41042c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f41043d;

        public a(String str, String str2, long j10, long j11) {
            this.f41040a = str;
            this.f41041b = str2;
            this.f41042c = j10;
            this.f41043d = j11;
        }
    }

    public c(long j10, List list) {
        this.f41038a = j10;
        this.f41039b = list;
    }

    public p312w2.a a(long j10) {
        long j11;
        if (this.f41039b.size() < 2) {
            return null;
        }
        long j12 = j10;
        long j13 = -1;
        long j14 = -1;
        long j15 = -1;
        long j16 = -1;
        boolean z10 = false;
        for (int size = this.f41039b.size() - 1; size >= 0; size--) {
            a aVar = (a) this.f41039b.get(size);
            boolean zEquals = "video/mp4".equals(aVar.f41040a) | z10;
            if (size == 0) {
                j12 -= aVar.f41043d;
                j11 = 0;
            } else {
                j11 = j12 - aVar.f41042c;
            }
            long j17 = j11;
            long j18 = j12;
            j12 = j17;
            if (!zEquals || j12 == j18) {
                z10 = zEquals;
            } else {
                j16 = j18 - j12;
                j15 = j12;
                z10 = false;
            }
            if (size == 0) {
                j13 = j12;
                j14 = j18;
            }
        }
        if (j15 == -1 || j16 == -1 || j13 == -1 || j14 == -1) {
            return null;
        }
        return new p312w2.a(j13, j14, this.f41038a, j15, j16);
    }
}
