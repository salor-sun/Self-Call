package com.facebook.react.uimanager;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t0 f30224a = new t0();

    private t0() {
    }

    public static final Map a() {
        return Na.O.l(Ma.v.a("bubblingEventTypes", s0.f30221b), Ma.v.a("directEventTypes", s0.f30222c));
    }

    public static final Map b(L0 l10) {
        p026bb.n.g(l10, "resolver");
        return Na.O.o(s0.f30223d, Na.O.l(Ma.v.a("ViewManagerNames", new ArrayList(l10.a())), Ma.v.a("LazyViewManagersEnabled", Boolean.TRUE)));
    }

    public static final Map c(List list, Map map, Map map2) {
        p026bb.n.g(list, "viewManagers");
        Map mapW = Na.O.w(s0.f30223d);
        Map map3 = s0.f30221b;
        Map map4 = s0.f30222c;
        if (map != null) {
            map.putAll(map3);
        }
        if (map2 != null) {
            map2.putAll(map4);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ViewManager viewManager = (ViewManager) it.next();
            String name = viewManager.getName();
            p026bb.n.f(name, "getName(...)");
            Map mapD = d(viewManager, null, null, map, map2);
            if (!mapD.isEmpty()) {
                mapW.put(name, mapD);
            }
        }
        mapW.put("genericBubblingEventTypes", map3);
        mapW.put("genericDirectEventTypes", map4);
        return mapW;
    }

    public static final Map d(ViewManager viewManager, Map map, Map map2, Map map3, Map map4) {
        p026bb.n.g(viewManager, "viewManager");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map exportedCustomBubblingEventTypeConstants = viewManager.getExportedCustomBubblingEventTypeConstants();
        if (exportedCustomBubblingEventTypeConstants != null) {
            if (Q5.i.b() && Q5.i.c()) {
                exportedCustomBubblingEventTypeConstants = f30224a.e(exportedCustomBubblingEventTypeConstants);
            }
            t0 t0Var = f30224a;
            t0Var.f(map3, exportedCustomBubblingEventTypeConstants);
            t0Var.f(exportedCustomBubblingEventTypeConstants, map);
            linkedHashMap.put("bubblingEventTypes", exportedCustomBubblingEventTypeConstants);
        } else if (map != null) {
            linkedHashMap.put("bubblingEventTypes", map);
        }
        Map exportedCustomDirectEventTypeConstants = viewManager.getExportedCustomDirectEventTypeConstants();
        t0 t0Var2 = f30224a;
        String name = viewManager.getName();
        p026bb.n.f(name, "getName(...)");
        t0Var2.g(name, exportedCustomDirectEventTypeConstants);
        if (exportedCustomDirectEventTypeConstants != null) {
            if (Q5.i.b() && Q5.i.c()) {
                exportedCustomDirectEventTypeConstants = t0Var2.e(exportedCustomDirectEventTypeConstants);
            }
            t0Var2.f(map4, exportedCustomDirectEventTypeConstants);
            t0Var2.f(exportedCustomDirectEventTypeConstants, map2);
            linkedHashMap.put("directEventTypes", exportedCustomDirectEventTypeConstants);
        } else if (map2 != null) {
            linkedHashMap.put("directEventTypes", map2);
        }
        Map<String, Object> exportedViewConstants = viewManager.getExportedViewConstants();
        if (exportedViewConstants != null) {
            linkedHashMap.put("Constants", exportedViewConstants);
        }
        Map<String, Integer> commandsMap = viewManager.getCommandsMap();
        if (commandsMap != null) {
            linkedHashMap.put("Commands", commandsMap);
        }
        Map<String, String> nativeProps = viewManager.getNativeProps();
        if (!nativeProps.isEmpty()) {
            p026bb.n.d(nativeProps);
            linkedHashMap.put("NativeProps", nativeProps);
        }
        return linkedHashMap;
    }

    private final void f(Map map, Map map2) {
        if (map == null || map2 == null || map2.isEmpty()) {
            return;
        }
        for (Map.Entry entry : map2.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            Object obj = map.get(str);
            if (obj != null && p026bb.J.m(value) && p026bb.J.m(obj)) {
                if (!(obj instanceof HashMap)) {
                    HashMap map3 = new HashMap((Map) obj);
                    map.replace(str, p026bb.J.c(map3));
                    obj = map3;
                }
                Map mapC = p026bb.J.c(obj);
                p026bb.n.e(value, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
                f(mapC, p026bb.J.c(value));
            } else {
                map.put(str, value);
            }
        }
    }

    private final void g(String str, Map map) {
        String str2;
        if (!I5.a.f7553b || map == null) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            String str3 = (String) entry.getKey();
            Object value = entry.getValue();
            if (p026bb.J.m(value) && (str2 = (String) ((Map) value).get("registrationName")) != null && p308vc.q.N(str3, "top", false, 2, null) && p308vc.q.N(str2, "on", false, 2, null)) {
                String strSubstring = str3.substring(3);
                p026bb.n.f(strSubstring, "substring(...)");
                String strSubstring2 = str2.substring(2);
                p026bb.n.f(strSubstring2, "substring(...)");
                if (!p026bb.n.c(strSubstring, strSubstring2)) {
                    p146k4.a.m("UIManagerModuleConstantsHelper", "Direct event name for '" + str + "' doesn't correspond to the naming convention, expected 'topEventName'->'onEventName', got '" + str3 + "'->'" + str2 + "'");
                }
            }
        }
    }

    public final Map e(Map map) {
        String strSubstring;
        p026bb.n.g(map, "eventsToNormalize");
        HashSet<String> hashSet = new HashSet();
        for (String str : map.keySet()) {
            if (!p308vc.q.N(str, "top", false, 2, null)) {
                hashSet.add(str);
            }
        }
        if (!(map instanceof HashMap)) {
            map = new HashMap(map);
        }
        for (String str2 : hashSet) {
            Object obj = map.get(str2);
            if (obj == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (p308vc.q.N(str2, "on", false, 2, null)) {
                strSubstring = str2.substring(2);
                p026bb.n.f(strSubstring, "substring(...)");
            } else {
                String strSubstring2 = str2.substring(0, 1);
                p026bb.n.f(strSubstring2, "substring(...)");
                Locale locale = Locale.getDefault();
                p026bb.n.f(locale, "getDefault(...)");
                String upperCase = strSubstring2.toUpperCase(locale);
                p026bb.n.f(upperCase, "toUpperCase(...)");
                String strSubstring3 = str2.substring(1);
                p026bb.n.f(strSubstring3, "substring(...)");
                strSubstring = upperCase + strSubstring3;
            }
            map.put("top" + strSubstring, obj);
        }
        return map;
    }
}
