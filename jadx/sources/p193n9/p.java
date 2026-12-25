package p193n9;

import Ta.a;
import kotlin.enums.EnumEntries;

/* JADX INFO: loaded from: classes2.dex */
public enum p {
    INITIALIZED(0),
    STARTED(1),
    RESPONSE_RECEIVED(2),
    BODY_COMPLETED(3),
    BODY_STREAMING_STARTED(4),
    BODY_STREAMING_CANCELED(5),
    ERROR_RECEIVED(6);


    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f39901z = a.a(a());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f39902q;

    p(int i10) {
        this.f39902q = i10;
    }

    public final int f() {
        return this.f39902q;
    }
}
