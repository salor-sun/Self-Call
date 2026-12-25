package Mb;

import Na.AbstractC1199u;
import Na.N;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p111hb.f;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends Nb.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0159a f10948g = new C0159a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f10949h = new a(1, 0, 7);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f10950i = new a(new int[0]);

    /* JADX INFO: renamed from: Mb.a$a, reason: collision with other inner class name */
    public static final class C0159a {
        public /* synthetic */ C0159a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a a(InputStream inputStream) {
            n.g(inputStream, "stream");
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            f fVar = new f(1, dataInputStream.readInt());
            ArrayList arrayList = new ArrayList(AbstractC1199u.w(fVar, 10));
            Iterator it = fVar.iterator();
            while (it.hasNext()) {
                ((N) it).nextInt();
                arrayList.add(Integer.valueOf(dataInputStream.readInt()));
            }
            int[] iArrT0 = AbstractC1199u.T0(arrayList);
            return new a(Arrays.copyOf(iArrT0, iArrT0.length));
        }

        private C0159a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(int... iArr) {
        super(Arrays.copyOf(iArr, iArr.length));
        n.g(iArr, "numbers");
    }

    public boolean h() {
        return f(f10949h);
    }
}
