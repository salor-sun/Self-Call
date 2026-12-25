package Z1;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: Z1.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1614y {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final AtomicLong f19487h = new AtomicLong();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f19488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I1.n f19489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uri f19490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f19491d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f19492e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f19493f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f19494g;

    public C1614y(long j10, I1.n nVar, long j11) {
        this(j10, nVar, nVar.f7408a, Collections.EMPTY_MAP, j11, 0L, 0L);
    }

    public static long a() {
        return f19487h.getAndIncrement();
    }

    public C1614y(long j10, I1.n nVar, Uri uri, Map map, long j11, long j12, long j13) {
        this.f19488a = j10;
        this.f19489b = nVar;
        this.f19490c = uri;
        this.f19491d = map;
        this.f19492e = j11;
        this.f19493f = j12;
        this.f19494g = j13;
    }
}
