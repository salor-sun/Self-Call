package androidx.profileinstaller;

/* JADX INFO: loaded from: classes.dex */
enum e {
    DEX_FILES(0),
    EXTRA_DESCRIPTORS(1),
    CLASSES(2),
    METHODS(3),
    AGGREGATION_COUNT(4);


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final long f25442q;

    e(long j10) {
        this.f25442q = j10;
    }

    public long f() {
        return this.f25442q;
    }
}
