package androidx.media3.exoplayer;

import D1.C0739v;
import G1.AbstractC0879a;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: renamed from: androidx.media3.exoplayer.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1851s extends D1.L {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final String f25211A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final int f25212B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final C0739v f25213C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final int f25214D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final Z1.D.b f25215E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    final boolean f25216F;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f25217z;

    private C1851s(int i10, Throwable th, int i11) {
        this(i10, th, null, i11, null, -1, null, 4, null, false);
    }

    public static C1851s i(Throwable th, String str, int i10, C0739v c0739v, int i11, Z1.D.b bVar, boolean z10, int i12) {
        if (c0739v == null) {
            i11 = 4;
        }
        return new C1851s(1, th, null, i12, str, i10, c0739v, i11, bVar, z10);
    }

    public static C1851s j(IOException iOException, int i10) {
        return new C1851s(0, iOException, i10);
    }

    public static C1851s k(RuntimeException runtimeException, int i10) {
        return new C1851s(2, runtimeException, i10);
    }

    private static String l(int i10, String str, String str2, int i11, C0739v c0739v, int i12) {
        String str3;
        if (i10 == 0) {
            str3 = "Source error";
        } else if (i10 != 1) {
            str3 = i10 != 3 ? "Unexpected runtime error" : "Remote error";
        } else {
            str3 = str2 + " error, index=" + i11 + ", format=" + c0739v + ", format_supported=" + G1.Y.g0(i12);
        }
        if (TextUtils.isEmpty(str)) {
            return str3;
        }
        return str3 + ": " + str;
    }

    @Override // D1.L
    public boolean c(D1.L l10) {
        if (!super.c(l10)) {
            return false;
        }
        C1851s c1851s = (C1851s) G1.Y.l(l10);
        return this.f25217z == c1851s.f25217z && Objects.equals(this.f25211A, c1851s.f25211A) && this.f25212B == c1851s.f25212B && Objects.equals(this.f25213C, c1851s.f25213C) && this.f25214D == c1851s.f25214D && Objects.equals(this.f25215E, c1851s.f25215E) && this.f25216F == c1851s.f25216F;
    }

    C1851s h(Z1.D.b bVar) {
        return new C1851s((String) G1.Y.l(getMessage()), getCause(), this.f2936q, this.f25217z, this.f25211A, this.f25212B, this.f25213C, this.f25214D, bVar, this.f2937r, this.f25216F);
    }

    private C1851s(int i10, Throwable th, String str, int i11, String str2, int i12, C0739v c0739v, int i13, Z1.D.b bVar, boolean z10) {
        this(l(i10, str, str2, i12, c0739v, i13), th, i11, i10, str2, i12, c0739v, i13, bVar, SystemClock.elapsedRealtime(), z10);
    }

    private C1851s(String str, Throwable th, int i10, int i11, String str2, int i12, C0739v c0739v, int i13, Z1.D.b bVar, long j10, boolean z10) {
        super(str, th, i10, Bundle.EMPTY, j10);
        AbstractC0879a.a(!z10 || i11 == 1);
        AbstractC0879a.a(th != null || i11 == 3);
        this.f25217z = i11;
        this.f25211A = str2;
        this.f25212B = i12;
        this.f25213C = c0739v;
        this.f25214D = i13;
        this.f25215E = bVar;
        this.f25216F = z10;
    }
}
