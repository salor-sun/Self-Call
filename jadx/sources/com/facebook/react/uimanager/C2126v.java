package com.facebook.react.uimanager;

import android.graphics.Rect;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.reanimated.BuildConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.facebook.react.uimanager.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2126v {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int[] f30226l = {0, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map f30227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map f30228b;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final ViewGroup f30237k;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set f30230d = new HashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f30231e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f30232f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f30233g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f30234h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile long f30235i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f30236j = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map f30229c = new HashMap();

    /* JADX INFO: renamed from: com.facebook.react.uimanager.v$a */
    class a implements Choreographer.FrameCallback {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ MotionEvent f30238q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ EventDispatcher f30239r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ boolean f30240s;

        a(MotionEvent motionEvent, EventDispatcher eventDispatcher, boolean z10) {
            this.f30238q = motionEvent;
            this.f30239r = eventDispatcher;
            this.f30240s = z10;
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j10) {
            if (C2126v.this.f30235i != this.f30238q.getEventTime()) {
                C2126v.this.o(this.f30238q, this.f30239r, this.f30240s);
            }
            C2126v.this.f30236j = true;
        }
    }

    public C2126v(ViewGroup viewGroup) {
        this.f30237k = viewGroup;
    }

    private MotionEvent d(View view, MotionEvent motionEvent) {
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        int[] iArr = new int[2];
        this.f30237k.getLocationOnScreen(iArr);
        motionEventObtain.setLocation(motionEvent.getRawX() - iArr[0], motionEvent.getRawY() - iArr[1]);
        return motionEventObtain;
    }

    private p6.s.b e(int i10, MotionEvent motionEvent) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        for (int i11 = 0; i11 < motionEvent.getPointerCount(); i11++) {
            float[] fArr = new float[2];
            float[] fArr2 = {motionEvent.getX(i11), motionEvent.getY(i11)};
            List listB = C2115n0.b(fArr2[0], fArr2[1], this.f30237k, fArr);
            int pointerId = motionEvent.getPointerId(i11);
            map.put(Integer.valueOf(pointerId), fArr);
            map2.put(Integer.valueOf(pointerId), listB);
            map3.put(Integer.valueOf(pointerId), fArr2);
            map4.put(Integer.valueOf(pointerId), h(fArr2));
        }
        return new p6.s.b(this.f30232f, i10, this.f30234h, C2121q0.f(this.f30237k), map, map2, map3, map4, this.f30230d);
    }

    private void f(View view, p6.s.b bVar, MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        A5.a.b(this.f30231e == -1, "Expected to not have already sent a cancel for this gesture");
        List list = (List) bVar.c().get(Integer.valueOf(bVar.a()));
        if (list.isEmpty() || view == null) {
            return;
        }
        if (q(list, p6.t.a.CANCEL, p6.t.a.CANCEL_CAPTURE)) {
            int iB = ((C2115n0.b) list.get(0)).b();
            int[] iArrK = k(view);
            ((EventDispatcher) A5.a.c(eventDispatcher)).d(p218p6.s.K("topPointerCancel", iB, r(bVar, iArrK[0], iArrK[1]), motionEvent));
        }
        p();
        this.f30232f = -1;
    }

    private static void g(String str, p6.s.b bVar, MotionEvent motionEvent, List list, EventDispatcher eventDispatcher) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            eventDispatcher.d(p218p6.s.K(str, ((C2115n0.b) it.next()).b(), bVar, motionEvent));
        }
    }

    private float[] h(float[] fArr) {
        ViewGroup viewGroup = this.f30237k;
        int[] iArr = f30226l;
        viewGroup.getLocationOnScreen(iArr);
        return new float[]{fArr[0] + iArr[0], fArr[1] + iArr[1]};
    }

    private static List i(List list, p6.t.a aVar, p6.t.a aVar2, boolean z10) {
        ArrayList arrayList = new ArrayList(list);
        if (!z10) {
            boolean z11 = false;
            for (int size = list.size() - 1; size >= 0; size--) {
                View viewA = ((C2115n0.b) list.get(size)).a();
                if (!z11 && !p218p6.t.h(viewA, aVar2) && !p218p6.t.h(viewA, aVar)) {
                    arrayList.remove(size);
                } else if (!z11 && p218p6.t.h(viewA, aVar2)) {
                    z11 = true;
                }
            }
        }
        return arrayList;
    }

    private static List j(List list, List list2) {
        if (list.isEmpty()) {
            return new ArrayList();
        }
        if (list2.isEmpty()) {
            return new ArrayList();
        }
        HashSet hashSet = new HashSet(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            C2115n0.b bVar = (C2115n0.b) it.next();
            if (hashSet.contains(bVar)) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    private int[] k(View view) {
        Rect rect = new Rect(0, 0, 1, 1);
        this.f30237k.offsetDescendantRectToMyCoords(view, rect);
        return new int[]{rect.top, rect.left};
    }

    private short l() {
        return (short) (65535 & this.f30233g);
    }

    private void m(int i10, p6.s.b bVar, MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        int iA = bVar.a();
        List arrayList = i10 != -1 ? (List) bVar.c().get(Integer.valueOf(iA)) : new ArrayList();
        Map map = this.f30227a;
        List arrayList2 = (map == null || !map.containsKey(Integer.valueOf(iA))) ? new ArrayList() : (List) this.f30227a.get(Integer.valueOf(iA));
        int i11 = 0;
        boolean z10 = false;
        boolean z11 = false;
        while (i11 < Math.min(arrayList.size(), arrayList2.size()) && ((C2115n0.b) arrayList.get((arrayList.size() - 1) - i11)).equals(arrayList2.get((arrayList2.size() - 1) - i11))) {
            View viewA = ((C2115n0.b) arrayList.get((arrayList.size() - 1) - i11)).a();
            if (!z10 && p218p6.t.h(viewA, p6.t.a.ENTER_CAPTURE)) {
                z10 = true;
            }
            if (!z11 && p218p6.t.h(viewA, p6.t.a.LEAVE_CAPTURE)) {
                z11 = true;
            }
            i11++;
        }
        if (i11 < Math.max(arrayList.size(), arrayList2.size())) {
            p();
            if (arrayList2.size() > 0) {
                int iB = ((C2115n0.b) arrayList2.get(0)).b();
                if (q(arrayList2, p6.t.a.OUT, p6.t.a.OUT_CAPTURE)) {
                    eventDispatcher.d(p218p6.s.K("topPointerOut", iB, bVar, motionEvent));
                }
                List listI = i(arrayList2.subList(0, arrayList2.size() - i11), p6.t.a.LEAVE, p6.t.a.LEAVE_CAPTURE, z11);
                if (listI.size() > 0) {
                    g("topPointerLeave", bVar, motionEvent, listI, eventDispatcher);
                }
            }
            if (q(arrayList, p6.t.a.OVER, p6.t.a.OVER_CAPTURE)) {
                eventDispatcher.d(p218p6.s.K("topPointerOver", i10, bVar, motionEvent));
            }
            List listI2 = i(arrayList.subList(0, arrayList.size() - i11), p6.t.a.ENTER, p6.t.a.ENTER_CAPTURE, z10);
            if (listI2.size() > 0) {
                Collections.reverse(listI2);
                g("topPointerEnter", bVar, motionEvent, listI2, eventDispatcher);
            }
        }
        HashMap map2 = new HashMap(bVar.c());
        if (i10 == -1) {
            map2.remove(Integer.valueOf(iA));
        }
        this.f30227a = map2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(MotionEvent motionEvent, EventDispatcher eventDispatcher, boolean z10) {
        int iB;
        View viewA;
        int actionMasked = motionEvent.getActionMasked();
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        if (actionMasked == 0) {
            this.f30235i = motionEvent.getEventTime();
            this.f30232f = motionEvent.getPointerId(0);
        } else if (actionMasked == 7) {
            this.f30230d.add(Integer.valueOf(pointerId));
        }
        p6.s.b bVarE = e(pointerId, motionEvent);
        boolean z11 = z10 && actionMasked == 10;
        if (z11) {
            Map map = this.f30227a;
            List list = map != null ? (List) map.get(Integer.valueOf(bVarE.a())) : null;
            if (list == null || list.isEmpty()) {
                return;
            }
            C2115n0.b bVar = (C2115n0.b) list.get(list.size() - 1);
            iB = bVar.b();
            viewA = bVar.a();
            bVarE.c().put(Integer.valueOf(pointerId), new ArrayList());
        } else {
            List list2 = (List) bVarE.c().get(Integer.valueOf(pointerId));
            if (list2 == null || list2.isEmpty()) {
                return;
            }
            C2115n0.b bVar2 = (C2115n0.b) list2.get(0);
            iB = bVar2.b();
            viewA = bVar2.a();
        }
        m(iB, bVarE, motionEvent, eventDispatcher);
        switch (actionMasked) {
            case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
            case 5:
                u(iB, bVarE, motionEvent, eventDispatcher);
                break;
            case 1:
            case 6:
                p();
                w(iB, bVarE, motionEvent, eventDispatcher);
                break;
            case 2:
                v(iB, bVarE, motionEvent, eventDispatcher);
                break;
            case 3:
                f(viewA, bVarE, motionEvent, eventDispatcher);
                m(-1, bVarE, motionEvent, eventDispatcher);
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 8:
            default:
                p146k4.a.I("ReactNative", "Motion Event was ignored. Action=" + actionMasked + " Target=" + iB);
                return;
            case 7:
                float[] fArr = (float[]) bVarE.b().get(Integer.valueOf(pointerId));
                Map map2 = this.f30228b;
                if (!x(fArr, (map2 == null || !map2.containsKey(Integer.valueOf(pointerId))) ? new float[]{0.0f, 0.0f} : (float[]) this.f30228b.get(Integer.valueOf(pointerId)))) {
                    return;
                } else {
                    v(iB, bVarE, motionEvent, eventDispatcher);
                }
                break;
            case 9:
                return;
            case 10:
                if (z11) {
                    v(iB, bVarE, motionEvent, eventDispatcher);
                }
                break;
        }
        this.f30228b = new HashMap(bVarE.b());
        this.f30234h = motionEvent.getButtonState();
        this.f30230d.retainAll(this.f30228b.keySet());
    }

    private void p() {
        this.f30233g = (this.f30233g + 1) % Integer.MAX_VALUE;
    }

    private static boolean q(List list, p6.t.a aVar, p6.t.a aVar2) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2115n0.b bVar = (C2115n0.b) it.next();
            if (p218p6.t.h(bVar.a(), aVar) || p218p6.t.h(bVar.a(), aVar2)) {
                return true;
            }
        }
        return false;
    }

    private p6.s.b r(p6.s.b bVar, float f10, float f11) {
        HashMap map = new HashMap(bVar.g());
        HashMap map2 = new HashMap(bVar.b());
        HashMap map3 = new HashMap(bVar.i());
        float[] fArr = {f10, f11};
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            ((Map.Entry) it.next()).setValue(fArr);
        }
        float[] fArr2 = {0.0f, 0.0f};
        Iterator it2 = map2.entrySet().iterator();
        while (it2.hasNext()) {
            ((Map.Entry) it2.next()).setValue(fArr2);
        }
        float[] fArrH = h(fArr);
        Iterator it3 = map3.entrySet().iterator();
        while (it3.hasNext()) {
            ((Map.Entry) it3.next()).setValue(fArrH);
        }
        return new p6.s.b(bVar.h(), bVar.a(), bVar.f(), bVar.j(), map, new HashMap(bVar.c()), map2, map3, new HashSet(bVar.e()));
    }

    private void u(int i10, p6.s.b bVar, MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        List list = (List) bVar.c().get(Integer.valueOf(bVar.a()));
        p();
        if (!this.f30230d.contains(Integer.valueOf(bVar.a()))) {
            if (q(list, p6.t.a.OVER, p6.t.a.OVER_CAPTURE)) {
                eventDispatcher.d(p218p6.s.K("topPointerOver", i10, bVar, motionEvent));
            }
            List listI = i(list, p6.t.a.ENTER, p6.t.a.ENTER_CAPTURE, false);
            Collections.reverse(listI);
            g("topPointerEnter", bVar, motionEvent, listI, eventDispatcher);
        }
        if (q(list, p6.t.a.CLICK, p6.t.a.CLICK_CAPTURE)) {
            this.f30229c.put(Integer.valueOf(bVar.a()), new ArrayList(list));
        }
        if (q(list, p6.t.a.DOWN, p6.t.a.DOWN_CAPTURE)) {
            eventDispatcher.d(p218p6.s.K("topPointerDown", i10, bVar, motionEvent));
        }
    }

    private void v(int i10, p6.s.b bVar, MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        if (q((List) bVar.c().get(Integer.valueOf(bVar.a())), p6.t.a.MOVE, p6.t.a.MOVE_CAPTURE)) {
            eventDispatcher.d(p218p6.s.L("topPointerMove", i10, bVar, motionEvent, l()));
        }
    }

    private void w(int i10, p6.s.b bVar, MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        int iA = bVar.a();
        List list = (List) bVar.c().get(Integer.valueOf(iA));
        if (q(list, p6.t.a.UP, p6.t.a.UP_CAPTURE)) {
            eventDispatcher.d(p218p6.s.K("topPointerUp", i10, bVar, motionEvent));
        }
        if (!this.f30230d.contains(Integer.valueOf(iA))) {
            if (q(list, p6.t.a.OUT, p6.t.a.OUT_CAPTURE)) {
                eventDispatcher.d(p218p6.s.K("topPointerOut", i10, bVar, motionEvent));
            }
            g("topPointerLeave", bVar, motionEvent, i(list, p6.t.a.LEAVE, p6.t.a.LEAVE_CAPTURE, false), eventDispatcher);
        }
        List list2 = (List) this.f30229c.remove(Integer.valueOf(iA));
        if (list2 != null && q(list, p6.t.a.CLICK, p6.t.a.CLICK_CAPTURE)) {
            List listJ = j(list2, list);
            if (!listJ.isEmpty()) {
                eventDispatcher.d(p218p6.s.K("topClick", ((C2115n0.b) listJ.get(0)).b(), bVar, motionEvent));
            }
        }
        if (motionEvent.getActionMasked() == 1) {
            this.f30232f = -1;
        }
        this.f30230d.remove(Integer.valueOf(iA));
    }

    private static boolean x(float[] fArr, float[] fArr2) {
        return Math.abs(fArr2[0] - fArr[0]) > 0.1f || Math.abs(fArr2[1] - fArr[1]) > 0.1f;
    }

    public void n(MotionEvent motionEvent, EventDispatcher eventDispatcher, boolean z10) {
        if (this.f30231e != -1) {
            return;
        }
        if (!z10 || !this.f30236j || motionEvent.getActionMasked() != 10) {
            o(motionEvent, eventDispatcher, z10);
        } else {
            this.f30236j = false;
            Choreographer.getInstance().postFrameCallback(new a(motionEvent, eventDispatcher, z10));
        }
    }

    public void s() {
        this.f30231e = -1;
    }

    public void t(View view, MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        if (this.f30231e != -1 || view == null) {
            return;
        }
        MotionEvent motionEventD = d(view, motionEvent);
        motionEventD.setAction(3);
        n(motionEventD, eventDispatcher, false);
        this.f30231e = view.getId();
    }
}
