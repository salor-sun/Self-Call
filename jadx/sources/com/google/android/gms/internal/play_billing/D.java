package com.google.android.gms.internal.play_billing;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final G f31476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f31477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f31478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f31479d;

    D(G g10) {
        B.c(g10, "ticker");
        this.f31476a = g10;
    }

    public static D b(G g10) {
        D d10 = new D(g10);
        d10.e();
        return d10;
    }

    public static D c(G g10) {
        return new D(g10);
    }

    private final long h() {
        return this.f31477b ? (this.f31476a.a() - this.f31479d) + this.f31478c : this.f31478c;
    }

    public final long a(TimeUnit timeUnit) {
        return timeUnit.convert(h(), TimeUnit.NANOSECONDS);
    }

    public final D d() {
        this.f31478c = 0L;
        this.f31477b = false;
        return this;
    }

    public final D e() {
        B.e(!this.f31477b, "This stopwatch is already running.");
        this.f31477b = true;
        this.f31479d = this.f31476a.a();
        return this;
    }

    public final D f() {
        long jA = this.f31476a.a();
        B.e(this.f31477b, "This stopwatch is already stopped.");
        this.f31477b = false;
        this.f31478c += jA - this.f31479d;
        return this;
    }

    public final boolean g() {
        return this.f31477b;
    }

    public final String toString() {
        String str;
        long jH = h();
        TimeUnit timeUnit = TimeUnit.DAYS;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        if (timeUnit.convert(jH, timeUnit2) <= 0) {
            timeUnit = TimeUnit.HOURS;
            if (timeUnit.convert(jH, timeUnit2) <= 0) {
                timeUnit = TimeUnit.MINUTES;
                if (timeUnit.convert(jH, timeUnit2) <= 0) {
                    timeUnit = TimeUnit.SECONDS;
                    if (timeUnit.convert(jH, timeUnit2) <= 0) {
                        timeUnit = TimeUnit.MILLISECONDS;
                        if (timeUnit.convert(jH, timeUnit2) <= 0) {
                            timeUnit = TimeUnit.MICROSECONDS;
                            if (timeUnit.convert(jH, timeUnit2) <= 0) {
                                timeUnit = timeUnit2;
                            }
                        }
                    }
                }
            }
        }
        String str2 = String.format(Locale.ROOT, "%.4g", Double.valueOf(jH / timeUnit2.convert(1L, timeUnit)));
        switch (C.f31474a[timeUnit.ordinal()]) {
            case 1:
                str = "ns";
                break;
            case 2:
                str = "μs";
                break;
            case 3:
                str = "ms";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                str = "s";
                break;
            case 5:
                str = "min";
                break;
            case 6:
                str = "h";
                break;
            case 7:
                str = "d";
                break;
            default:
                throw new AssertionError();
        }
        return str2 + " " + str;
    }
}
