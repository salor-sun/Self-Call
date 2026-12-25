.class public Lcom/reactcommunity/rndatetimepicker/n;
.super Lcom/facebook/react/a0;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/facebook/react/a0;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e()Ljava/util/Map;
    .locals 16

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/facebook/react/module/model/ReactModuleInfo;

    .line 7
    .line 8
    const/4 v6, 0x0

    .line 9
    const/4 v7, 0x0

    .line 10
    const-string v2, "RNCDatePicker"

    .line 11
    .line 12
    const-string v3, "RNCDatePicker"

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    const/4 v5, 0x0

    .line 16
    const/4 v15, 0x1

    .line 17
    move v8, v15

    .line 18
    invoke-direct/range {v1 .. v8}, Lcom/facebook/react/module/model/ReactModuleInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZZZ)V

    .line 19
    .line 20
    .line 21
    const-string v2, "RNCDatePicker"

    .line 22
    .line 23
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    new-instance v8, Lcom/facebook/react/module/model/ReactModuleInfo;

    .line 27
    .line 28
    const/4 v13, 0x0

    .line 29
    const/4 v14, 0x0

    .line 30
    const-string v9, "RNCTimePicker"

    .line 31
    .line 32
    const-string v10, "RNCTimePicker"

    .line 33
    .line 34
    const/4 v11, 0x0

    .line 35
    const/4 v12, 0x0

    .line 36
    invoke-direct/range {v8 .. v15}, Lcom/facebook/react/module/model/ReactModuleInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZZZ)V

    .line 37
    .line 38
    .line 39
    const-string v1, "RNCTimePicker"

    .line 40
    .line 41
    invoke-interface {v0, v1, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    new-instance v8, Lcom/facebook/react/module/model/ReactModuleInfo;

    .line 45
    .line 46
    const-string v9, "RNCMaterialDatePicker"

    .line 47
    .line 48
    const-string v10, "RNCMaterialDatePicker"

    .line 49
    .line 50
    invoke-direct/range {v8 .. v15}, Lcom/facebook/react/module/model/ReactModuleInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZZZ)V

    .line 51
    .line 52
    .line 53
    const-string v1, "RNCMaterialDatePicker"

    .line 54
    .line 55
    invoke-interface {v0, v1, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    new-instance v8, Lcom/facebook/react/module/model/ReactModuleInfo;

    .line 59
    .line 60
    const-string v9, "RNCMaterialTimePicker"

    .line 61
    .line 62
    const-string v10, "RNCMaterialTimePicker"

    .line 63
    .line 64
    invoke-direct/range {v8 .. v15}, Lcom/facebook/react/module/model/ReactModuleInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZZZ)V

    .line 65
    .line 66
    .line 67
    const-string v1, "RNCMaterialTimePicker"

    .line 68
    .line 69
    invoke-interface {v0, v1, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    return-object v0
.end method


# virtual methods
.method public getModule(Ljava/lang/String;Lcom/facebook/react/bridge/ReactApplicationContext;)Lcom/facebook/react/bridge/NativeModule;
    .locals 1

    .line 1
    const-string v0, "RNCDatePicker"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    new-instance p1, Lcom/reactcommunity/rndatetimepicker/DatePickerModule;

    .line 10
    .line 11
    invoke-direct {p1, p2}, Lcom/reactcommunity/rndatetimepicker/DatePickerModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    .line 12
    .line 13
    .line 14
    return-object p1

    .line 15
    :cond_0
    const-string v0, "RNCTimePicker"

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    new-instance p1, Lcom/reactcommunity/rndatetimepicker/TimePickerModule;

    .line 24
    .line 25
    invoke-direct {p1, p2}, Lcom/reactcommunity/rndatetimepicker/TimePickerModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    .line 26
    .line 27
    .line 28
    return-object p1

    .line 29
    :cond_1
    const-string v0, "RNCMaterialDatePicker"

    .line 30
    .line 31
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    new-instance p1, Lcom/reactcommunity/rndatetimepicker/MaterialDatePickerModule;

    .line 38
    .line 39
    invoke-direct {p1, p2}, Lcom/reactcommunity/rndatetimepicker/MaterialDatePickerModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    .line 40
    .line 41
    .line 42
    return-object p1

    .line 43
    :cond_2
    const-string v0, "RNCMaterialTimePicker"

    .line 44
    .line 45
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-eqz p1, :cond_3

    .line 50
    .line 51
    new-instance p1, Lcom/reactcommunity/rndatetimepicker/MaterialTimePickerModule;

    .line 52
    .line 53
    invoke-direct {p1, p2}, Lcom/reactcommunity/rndatetimepicker/MaterialTimePickerModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    .line 54
    .line 55
    .line 56
    return-object p1

    .line 57
    :cond_3
    const/4 p1, 0x0

    .line 58
    return-object p1
.end method

.method public getReactModuleInfoProvider()LU5/a;
    .locals 1

    .line 1
    new-instance v0, Lcom/reactcommunity/rndatetimepicker/m;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/reactcommunity/rndatetimepicker/m;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
