package F3;

import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
final class x implements D3.f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Z3.h f5381j = new Z3.h(50);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final G3.b f5382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final D3.f f5383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final D3.f f5384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f5385e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f5386f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Class f5387g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final D3.h f5388h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final D3.l f5389i;

    x(G3.b bVar, D3.f fVar, D3.f fVar2, int i10, int i11, D3.l lVar, Class cls, D3.h hVar) {
        this.f5382b = bVar;
        this.f5383c = fVar;
        this.f5384d = fVar2;
        this.f5385e = i10;
        this.f5386f = i11;
        this.f5389i = lVar;
        this.f5387g = cls;
        this.f5388h = hVar;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private byte[] c() {
        Z3.h hVar = f5381j;
        byte[] bArr = (byte[]) hVar.g(this.f5387g);
        if (bArr != null) {
            return bArr;
        }
        byte[] bytes = this.f5387g.getName().getBytes(D3.f.f3440a);
        hVar.k(this.f5387g, bytes);
        return bytes;
    }

    @Override // D3.f
    public void b(MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f5382b.d(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f5385e).putInt(this.f5386f).array();
        this.f5384d.b(messageDigest);
        this.f5383c.b(messageDigest);
        messageDigest.update(bArr);
        D3.l lVar = this.f5389i;
        if (lVar != null) {
            lVar.b(messageDigest);
        }
        this.f5388h.b(messageDigest);
        messageDigest.update(c());
        this.f5382b.put(bArr);
    }

    @Override // D3.f
    public boolean equals(Object obj) {
        if (obj instanceof x) {
            x xVar = (x) obj;
            if (this.f5386f == xVar.f5386f && this.f5385e == xVar.f5385e && Z3.l.e(this.f5389i, xVar.f5389i) && this.f5387g.equals(xVar.f5387g) && this.f5383c.equals(xVar.f5383c) && this.f5384d.equals(xVar.f5384d) && this.f5388h.equals(xVar.f5388h)) {
                return true;
            }
        }
        return false;
    }

    @Override // D3.f
    public int hashCode() {
        int iHashCode = (((((this.f5383c.hashCode() * 31) + this.f5384d.hashCode()) * 31) + this.f5385e) * 31) + this.f5386f;
        D3.l lVar = this.f5389i;
        if (lVar != null) {
            iHashCode = (iHashCode * 31) + lVar.hashCode();
        }
        return (((iHashCode * 31) + this.f5387g.hashCode()) * 31) + this.f5388h.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f5383c + ", signature=" + this.f5384d + ", width=" + this.f5385e + ", height=" + this.f5386f + ", decodedResourceClass=" + this.f5387g + ", transformation='" + this.f5389i + "', options=" + this.f5388h + '}';
    }
}
