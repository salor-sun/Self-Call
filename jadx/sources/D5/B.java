package D5;

import com.facebook.react.bridge.ReadableMap;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public class B extends AbstractC0745b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f3482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f3483g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private c f3484h;

    public B(ReadableMap readableMap) {
        this.f3482f = readableMap != null ? readableMap.getDouble("value") : Double.NaN;
        this.f3483g = readableMap != null ? readableMap.getDouble("offset") : 0.0d;
    }

    @Override // D5.AbstractC0745b
    public String e() {
        return "ValueAnimatedNode[" + this.f3491d + "]: value: " + this.f3482f + " offset: " + this.f3483g;
    }

    public final void i() {
        this.f3483g += this.f3482f;
        this.f3482f = 0.0d;
    }

    public final void j() {
        this.f3482f += this.f3483g;
        this.f3483g = 0.0d;
    }

    public Object k() {
        return null;
    }

    public final double l() {
        if (Double.isNaN(this.f3483g + this.f3482f)) {
            h();
        }
        return this.f3483g + this.f3482f;
    }

    public final void m() {
        c cVar = this.f3484h;
        if (cVar != null) {
            double dL = l();
            double d10 = this.f3483g;
            cVar.a(dL - d10, d10);
        }
    }

    public final void n(c cVar) {
        this.f3484h = cVar;
    }

    public /* synthetic */ B(ReadableMap readableMap, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : readableMap);
    }
}
