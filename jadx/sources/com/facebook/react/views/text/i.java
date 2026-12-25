package com.facebook.react.views.text;

import android.text.Spannable;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f30719k = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Spannable f30720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f30721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f30722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f30723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f30724e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f30725f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f30726g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f30727h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f30728i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f30729j;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final i a(Spannable spannable, int i10, int i11, int i12, int i13) {
            p026bb.n.g(spannable, "text");
            return new i(spannable, i10, false, i11, i12, i13);
        }

        private a() {
        }
    }

    public i(Spannable spannable, int i10, boolean z10, float f10, float f11, float f12, float f13, int i11, int i12, int i13) {
        p026bb.n.g(spannable, "text");
        this.f30720a = spannable;
        this.f30721b = i10;
        this.f30722c = z10;
        this.f30723d = f10;
        this.f30724e = f11;
        this.f30725f = f12;
        this.f30726g = f13;
        this.f30727h = i11;
        this.f30728i = i12;
        this.f30729j = i13;
    }

    public final boolean a() {
        return this.f30722c;
    }

    public final int b() {
        return this.f30721b;
    }

    public final int c() {
        return this.f30729j;
    }

    public final float d() {
        return this.f30726g;
    }

    public final float e() {
        return this.f30723d;
    }

    public final float f() {
        return this.f30725f;
    }

    public final float g() {
        return this.f30724e;
    }

    public final Spannable h() {
        return this.f30720a;
    }

    public final int i() {
        return this.f30727h;
    }

    public final int j() {
        return this.f30728i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i(Spannable spannable, int i10, boolean z10, int i11, int i12, int i13) {
        this(spannable, i10, z10, -1.0f, -1.0f, -1.0f, -1.0f, i11, i12, i13);
        p026bb.n.g(spannable, "text");
    }
}
