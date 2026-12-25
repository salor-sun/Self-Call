package R8;

import expo.modules.adapters.react.ReactAdapterPackage;
import expo.modules.battery.BatteryModule;
import expo.modules.constants.ConstantsPackage;
import expo.modules.core.BasePackage;
import expo.modules.devlauncher.DevLauncherPackage;
import expo.modules.devmenu.DevMenuPackage;
import expo.modules.filesystem.legacy.FileSystemPackage;
import expo.modules.keepawake.KeepAwakePackage;
import expo.modules.kotlin.edgeToEdge.EdgeToEdgePackage;
import expo.modules.linking.ExpoLinkingPackage;
import expo.modules.localization.LocalizationPackage;
import expo.modules.quickactions.AppIconPackage;
import expo.modules.quickactions.QuickActionsPackage;
import expo.modules.systemui.SystemUIPackage;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class d implements L9.r {

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final List f15481a = Arrays.asList(new ReactAdapterPackage(), new ConstantsPackage(), new BasePackage(), new DevLauncherPackage(), new DevMenuPackage(), new FileSystemPackage(), new KeepAwakePackage(), new EdgeToEdgePackage(), new ExpoLinkingPackage(), new LocalizationPackage(), new AppIconPackage(), new QuickActionsPackage(), new SystemUIPackage());

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final List f15482b = Arrays.asList(p290u8.e.class, p193n9.e.class, U8.b.class, V8.d.class, BatteryModule.class, Y8.a.class, Z8.m.class, expo.modules.crypto.a.class, p165l9.a.class, p179m9.c.class, p207o9.i.class, p221p9.m.class, p249r9.b.class, p249r9.c.class, p263s9.b.class, p291u9.j.class, p305v9.g.class, E9.f.class, K9.e.class, p138ja.a.class, p152ka.g.class, p166la.n.class, p236qa.e.class, expo.modules.quickactions.a.class, Ea.a.class, Ga.e.class, Ha.e.class, Ia.b.class, com.lalstef.p042selfcall.panicgesture.a.class);
    }

    public static List<p067e9.g> getPackageList() {
        return a.f15481a;
    }

    @Override // L9.r
    public List<Class<? extends W9.c>> getModulesList() {
        return a.f15482b;
    }
}
