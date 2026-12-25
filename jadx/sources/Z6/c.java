package Z6;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
final class c extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f19552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p121i7.a f19553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p121i7.a f19554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f19555d;

    c(Context context, p121i7.a aVar, p121i7.a aVar2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f19552a = context;
        if (aVar == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f19553b = aVar;
        if (aVar2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f19554c = aVar2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f19555d = str;
    }

    @Override // Z6.h
    public Context b() {
        return this.f19552a;
    }

    @Override // Z6.h
    public String c() {
        return this.f19555d;
    }

    @Override // Z6.h
    public p121i7.a d() {
        return this.f19554c;
    }

    @Override // Z6.h
    public p121i7.a e() {
        return this.f19553b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f19552a.equals(hVar.b()) && this.f19553b.equals(hVar.e()) && this.f19554c.equals(hVar.d()) && this.f19555d.equals(hVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f19552a.hashCode() ^ 1000003) * 1000003) ^ this.f19553b.hashCode()) * 1000003) ^ this.f19554c.hashCode()) * 1000003) ^ this.f19555d.hashCode();
    }

    public String toString() {
        return "CreationContext{applicationContext=" + this.f19552a + ", wallClock=" + this.f19553b + ", monotonicClock=" + this.f19554c + ", backendName=" + this.f19555d + "}";
    }
}
