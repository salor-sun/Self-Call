package p322wc;

import Ta.a;
import java.util.concurrent.TimeUnit;
import kotlin.enums.EnumEntries;

/* JADX INFO: loaded from: classes2.dex */
public enum d {
    NANOSECONDS(TimeUnit.NANOSECONDS),
    MICROSECONDS(TimeUnit.MICROSECONDS),
    MILLISECONDS(TimeUnit.MILLISECONDS),
    SECONDS(TimeUnit.SECONDS),
    MINUTES(TimeUnit.MINUTES),
    HOURS(TimeUnit.HOURS),
    DAYS(TimeUnit.DAYS);


    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f45105z = a.a(a());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final TimeUnit f45106q;

    d(TimeUnit timeUnit) {
        this.f45106q = timeUnit;
    }

    public final TimeUnit f() {
        return this.f45106q;
    }
}
