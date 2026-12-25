package Xc;

import Wc.Q;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Q f18737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f18738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f18739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f18740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f18741e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f18742f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f18743g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f18744h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f18745i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f18746j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Long f18747k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Long f18748l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Long f18749m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Integer f18750n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Integer f18751o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Integer f18752p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List f18753q;

    public i(Q q10, boolean z10, String str, long j10, long j11, long j12, int i10, long j13, int i11, int i12, Long l10, Long l11, Long l12, Integer num, Integer num2, Integer num3) {
        n.g(q10, "canonicalPath");
        n.g(str, "comment");
        this.f18737a = q10;
        this.f18738b = z10;
        this.f18739c = str;
        this.f18740d = j10;
        this.f18741e = j11;
        this.f18742f = j12;
        this.f18743g = i10;
        this.f18744h = j13;
        this.f18745i = i11;
        this.f18746j = i12;
        this.f18747k = l10;
        this.f18748l = l11;
        this.f18749m = l12;
        this.f18750n = num;
        this.f18751o = num2;
        this.f18752p = num3;
        this.f18753q = new ArrayList();
    }

    public final i a(Integer num, Integer num2, Integer num3) {
        return new i(this.f18737a, this.f18738b, this.f18739c, this.f18740d, this.f18741e, this.f18742f, this.f18743g, this.f18744h, this.f18745i, this.f18746j, this.f18747k, this.f18748l, this.f18749m, num, num2, num3);
    }

    public final Q b() {
        return this.f18737a;
    }

    public final List c() {
        return this.f18753q;
    }

    public final long d() {
        return this.f18741e;
    }

    public final int e() {
        return this.f18743g;
    }

    public final Long f() {
        Long l10 = this.f18749m;
        if (l10 != null) {
            return Long.valueOf(j.d(l10.longValue()));
        }
        Integer num = this.f18752p;
        if (num != null) {
            return Long.valueOf(((long) num.intValue()) * 1000);
        }
        return null;
    }

    public final Long g() {
        Long l10 = this.f18748l;
        if (l10 != null) {
            return Long.valueOf(j.d(l10.longValue()));
        }
        Integer num = this.f18751o;
        if (num != null) {
            return Long.valueOf(((long) num.intValue()) * 1000);
        }
        return null;
    }

    public final Long h() {
        Long l10 = this.f18747k;
        if (l10 != null) {
            return Long.valueOf(j.d(l10.longValue()));
        }
        Integer num = this.f18750n;
        if (num != null) {
            return Long.valueOf(((long) num.intValue()) * 1000);
        }
        int i10 = this.f18746j;
        if (i10 != -1) {
            return j.c(this.f18745i, i10);
        }
        return null;
    }

    public final long i() {
        return this.f18744h;
    }

    public final long j() {
        return this.f18742f;
    }

    public final boolean k() {
        return this.f18738b;
    }

    public /* synthetic */ i(Q q10, boolean z10, String str, long j10, long j11, long j12, int i10, long j13, int i11, int i12, Long l10, Long l11, Long l12, Integer num, Integer num2, Integer num3, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(q10, (i13 & 2) != 0 ? false : z10, (i13 & 4) != 0 ? "" : str, (i13 & 8) != 0 ? -1L : j10, (i13 & 16) != 0 ? -1L : j11, (i13 & 32) != 0 ? -1L : j12, (i13 & 64) != 0 ? -1 : i10, (i13 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 0 ? j13 : -1L, (i13 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0 ? -1 : i11, (i13 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) == 0 ? i12 : -1, (i13 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0 ? null : l10, (i13 & 2048) != 0 ? null : l11, (i13 & 4096) != 0 ? null : l12, (i13 & 8192) != 0 ? null : num, (i13 & 16384) != 0 ? null : num2, (i13 & 32768) != 0 ? null : num3);
    }
}
