package E2;

import java.util.List;
import p023b8.AbstractC1937u;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC1937u f4509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f4512d;

    public d(List list, long j10, long j11) {
        this.f4509a = AbstractC1937u.z(list);
        this.f4510b = j10;
        this.f4511c = j11;
        long j12 = -9223372036854775807L;
        if (j10 != -9223372036854775807L && j11 != -9223372036854775807L) {
            j12 = j10 + j11;
        }
        this.f4512d = j12;
    }
}
