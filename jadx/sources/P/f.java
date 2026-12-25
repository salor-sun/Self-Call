package P;

import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import p225q.O;
import p225q.a0;

/* JADX INFO: loaded from: classes.dex */
final class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Function1 f12537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final O f12538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private O f12539c;

    public static final class a implements e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ O f12540a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f12541b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p012ab.a f12542c;

        a(O o10, String str, p012ab.a aVar) {
            this.f12540a = o10;
            this.f12541b = str;
            this.f12542c = aVar;
        }

        @Override // P.e.a
        public void a() {
            List list = (List) this.f12540a.u(this.f12541b);
            if (list != null) {
                list.remove(this.f12542c);
            }
            if (list == null || list.isEmpty()) {
                return;
            }
            this.f12540a.x(this.f12541b, list);
        }
    }

    public f(Map map, Function1 function1) {
        this.f12537a = function1;
        this.f12538b = (map == null || map.isEmpty()) ? null : h.h(map);
    }

    @Override // P.e
    public boolean a(Object obj) {
        return ((Boolean) this.f12537a.c(obj)).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0096  */
    @Override // P.e
    public Map b() {
        char c10;
        long j10;
        long j11;
        long j12;
        long[] jArr;
        int i10;
        long[] jArr2;
        int i11;
        O o10 = this.f12538b;
        if (o10 == null && this.f12539c == null) {
            return Na.O.i();
        }
        int i12 = 0;
        int iG = o10 != null ? o10.g() : 0;
        O o11 = this.f12539c;
        HashMap map = new HashMap(iG + (o11 != null ? o11.g() : 0));
        O o12 = this.f12538b;
        char c11 = 7;
        long j13 = -9187201950435737472L;
        int i13 = 8;
        if (o12 != null) {
            Object[] objArr = o12.f41701b;
            Object[] objArr2 = o12.f41702c;
            long[] jArr3 = o12.f41700a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i14 = 0;
                j11 = 128;
                while (true) {
                    long j14 = jArr3[i14];
                    j12 = 255;
                    if ((((~j14) << c11) & j14 & j13) != j13) {
                        int i15 = 8 - ((~(i14 - length)) >>> 31);
                        int i16 = 0;
                        while (i16 < i15) {
                            if ((j14 & 255) < 128) {
                                int i17 = (i14 << 3) + i16;
                                map.put((String) objArr[i17], (List) objArr2[i17]);
                            }
                            j14 >>= 8;
                            i16++;
                            c11 = c11;
                            j13 = j13;
                        }
                        c10 = c11;
                        j10 = j13;
                        if (i15 != 8) {
                            break;
                        }
                    } else {
                        c10 = c11;
                        j10 = j13;
                    }
                    if (i14 == length) {
                        break;
                    }
                    i14++;
                    c11 = c10;
                    j13 = j10;
                }
            } else {
                c10 = 7;
                j10 = -9187201950435737472L;
                j11 = 128;
                j12 = 255;
            }
        } else {
            c10 = 7;
            j10 = -9187201950435737472L;
            j11 = 128;
            j12 = 255;
        }
        O o13 = this.f12539c;
        if (o13 != null) {
            Object[] objArr3 = o13.f41701b;
            Object[] objArr4 = o13.f41702c;
            long[] jArr4 = o13.f41700a;
            int length2 = jArr4.length - 2;
            if (length2 >= 0) {
                int i18 = 0;
                while (true) {
                    long j15 = jArr4[i18];
                    if ((((~j15) << c10) & j15 & j10) != j10) {
                        int i19 = 8 - ((~(i18 - length2)) >>> 31);
                        int i20 = i12;
                        while (i20 < i19) {
                            if ((j15 & j12) < j11) {
                                int i21 = (i18 << 3) + i20;
                                Object obj = objArr3[i21];
                                List list = (List) objArr4[i21];
                                String str = (String) obj;
                                i11 = i13;
                                if (list.size() == 1) {
                                    Object objInvoke = ((p012ab.a) list.get(i12)).invoke();
                                    if (objInvoke != null) {
                                        if (!a(objInvoke)) {
                                            throw new IllegalStateException(b.c(objInvoke).toString());
                                        }
                                        map.put(str, AbstractC1199u.g(objInvoke));
                                    }
                                    jArr2 = jArr4;
                                } else {
                                    int size = list.size();
                                    ArrayList arrayList = new ArrayList(size);
                                    while (i12 < size) {
                                        long[] jArr5 = jArr4;
                                        Object objInvoke2 = ((p012ab.a) list.get(i12)).invoke();
                                        if (objInvoke2 != null && !a(objInvoke2)) {
                                            throw new IllegalStateException(b.c(objInvoke2).toString());
                                        }
                                        arrayList.add(objInvoke2);
                                        i12++;
                                        jArr4 = jArr5;
                                    }
                                    jArr2 = jArr4;
                                    map.put(str, arrayList);
                                }
                            } else {
                                jArr2 = jArr4;
                                i11 = i13;
                            }
                            j15 >>= i11;
                            i20++;
                            i13 = i11;
                            jArr4 = jArr2;
                            i12 = 0;
                        }
                        jArr = jArr4;
                        i10 = i13;
                        if (i19 != i10) {
                            break;
                        }
                    } else {
                        jArr = jArr4;
                        i10 = i13;
                    }
                    if (i18 == length2) {
                        break;
                    }
                    i18++;
                    i13 = i10;
                    jArr4 = jArr;
                    i12 = 0;
                }
            }
        }
        return map;
    }

    @Override // P.e
    public Object c(String str) {
        O o10;
        O o11 = this.f12538b;
        List list = o11 != null ? (List) o11.u(str) : null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (list.size() > 1 && (o10 = this.f12538b) != null) {
        }
        return list.get(0);
    }

    @Override // P.e
    public e.a d(String str, p012ab.a aVar) {
        if (h.f(str)) {
            throw new IllegalArgumentException("Registered key is empty or blank");
        }
        O oB = this.f12539c;
        if (oB == null) {
            oB = a0.b();
            this.f12539c = oB;
        }
        Object objE = oB.e(str);
        if (objE == null) {
            objE = new ArrayList();
            oB.x(str, objE);
        }
        ((List) objE).add(aVar);
        return new a(oB, str, aVar);
    }
}
