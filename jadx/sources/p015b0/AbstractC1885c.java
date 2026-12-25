package p015b0;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: renamed from: b0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1885c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f26388d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f26389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f26390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f26391c;

    /* JADX INFO: renamed from: b0.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ AbstractC1885c(String str, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j10, i10);
    }

    public final int a() {
        return AbstractC1884b.f(this.f26390b);
    }

    public final int b() {
        return this.f26391c;
    }

    public abstract float c(int i10);

    public abstract float d(int i10);

    public final long e() {
        return this.f26390b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AbstractC1885c abstractC1885c = (AbstractC1885c) obj;
        if (this.f26391c == abstractC1885c.f26391c && n.c(this.f26389a, abstractC1885c.f26389a)) {
            return AbstractC1884b.e(this.f26390b, abstractC1885c.f26390b);
        }
        return false;
    }

    public final String f() {
        return this.f26389a;
    }

    public boolean g() {
        return false;
    }

    public abstract long h(float f10, float f11, float f12);

    public int hashCode() {
        return (((this.f26389a.hashCode() * 31) + AbstractC1884b.g(this.f26390b)) * 31) + this.f26391c;
    }

    public abstract float i(float f10, float f11, float f12);

    public abstract long j(float f10, float f11, float f12, float f13, AbstractC1885c abstractC1885c);

    public String toString() {
        return this.f26389a + " (id=" + this.f26391c + ", model=" + ((Object) AbstractC1884b.h(this.f26390b)) + ')';
    }

    private AbstractC1885c(String str, long j10, int i10) {
        this.f26389a = str;
        this.f26390b = j10;
        this.f26391c = i10;
        if (str.length() == 0) {
            throw new IllegalArgumentException("The name of a color space cannot be null and must contain at least 1 character");
        }
        if (i10 < -1 || i10 > 63) {
            throw new IllegalArgumentException("The id must be between -1 and 63");
        }
    }
}
