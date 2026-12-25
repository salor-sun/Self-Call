package p039ca;

import L9.c;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableType;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.SingleType;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import p026bb.E;
import p026bb.n;

/* JADX INFO: renamed from: ca.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1985u extends AbstractC1988x {

    /* JADX INFO: renamed from: ca.u$a */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f27910a;

        static {
            int[] iArr = new int[ReadableType.values().length];
            try {
                iArr[ReadableType.String.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ReadableType.Number.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f27910a = iArr;
        }
    }

    private final LocalDate i(long j10) {
        LocalDate localDate = Instant.ofEpochMilli(j10).atZone(ZoneId.systemDefault()).toLocalDate();
        n.f(localDate, "toLocalDate(...)");
        return localDate;
    }

    @Override // expo.modules.kotlin.types.a, expo.modules.kotlin.types.b
    public boolean b() {
        return false;
    }

    @Override // expo.modules.kotlin.types.b
    public ExpectedType c() {
        return new ExpectedType(new SingleType(V9.a.f17992u, null, 2, null), new SingleType(V9.a.f17996y, null, 2, null));
    }

    @Override // p039ca.AbstractC1988x
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public LocalDate e(Object obj, c cVar, boolean z10) throws UnexpectedException {
        n.g(obj, "value");
        if (obj instanceof String) {
            LocalDate localDate = LocalDate.parse((CharSequence) obj, DateTimeFormatter.ISO_DATE_TIME);
            n.f(localDate, "parse(...)");
            return localDate;
        }
        if (obj instanceof Long) {
            return i(((Number) obj).longValue());
        }
        throw new UnexpectedException("Unknown argument type: " + E.b(obj.getClass()));
    }

    @Override // p039ca.AbstractC1988x
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public LocalDate f(Dynamic dynamic, c cVar, boolean z10) throws UnexpectedException {
        n.g(dynamic, "value");
        int i10 = a.f27910a[dynamic.getType().ordinal()];
        if (i10 == 1) {
            LocalDate localDate = LocalDate.parse(dynamic.asString(), DateTimeFormatter.ISO_DATE_TIME);
            n.f(localDate, "parse(...)");
            return localDate;
        }
        if (i10 == 2) {
            return i((long) dynamic.asDouble());
        }
        throw new UnexpectedException("Unknown argument type: " + dynamic.getType());
    }
}
