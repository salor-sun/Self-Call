package p093g7;

import Y6.i;
import Y6.o;

/* JADX INFO: renamed from: g7.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C2418b extends AbstractC2427k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f35906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f35907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i f35908c;

    C2418b(long j10, o oVar, i iVar) {
        this.f35906a = j10;
        if (oVar == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.f35907b = oVar;
        if (iVar == null) {
            throw new NullPointerException("Null event");
        }
        this.f35908c = iVar;
    }

    @Override // p093g7.AbstractC2427k
    public i b() {
        return this.f35908c;
    }

    @Override // p093g7.AbstractC2427k
    public long c() {
        return this.f35906a;
    }

    @Override // p093g7.AbstractC2427k
    public o d() {
        return this.f35907b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC2427k) {
            AbstractC2427k abstractC2427k = (AbstractC2427k) obj;
            if (this.f35906a == abstractC2427k.c() && this.f35907b.equals(abstractC2427k.d()) && this.f35908c.equals(abstractC2427k.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.f35906a;
        return ((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f35907b.hashCode()) * 1000003) ^ this.f35908c.hashCode();
    }

    public String toString() {
        return "PersistedEvent{id=" + this.f35906a + ", transportContext=" + this.f35907b + ", event=" + this.f35908c + "}";
    }
}
