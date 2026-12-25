package com.facebook.react.views.scroll;

import android.os.SystemClock;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final a f30479f = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f30482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f30483d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f30480a = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f30481b = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f30484e = -11;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public final float a() {
        return this.f30482c;
    }

    public final float b() {
        return this.f30483d;
    }

    public final boolean c(int i10, int i11) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j10 = this.f30484e;
        boolean z10 = (jUptimeMillis - j10 <= 10 && this.f30480a == i10 && this.f30481b == i11) ? false : true;
        if (jUptimeMillis - j10 != 0) {
            this.f30482c = (i10 - this.f30480a) / (jUptimeMillis - j10);
            this.f30483d = (i11 - this.f30481b) / (jUptimeMillis - j10);
        }
        this.f30484e = jUptimeMillis;
        this.f30480a = i10;
        this.f30481b = i11;
        return z10;
    }
}
