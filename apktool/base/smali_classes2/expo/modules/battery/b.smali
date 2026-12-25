.class public abstract Lexpo/modules/battery/b;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(I)Lexpo/modules/battery/BatteryModule$BatteryState;
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    if-eq p0, v0, :cond_3

    .line 3
    .line 4
    const/4 v0, 0x3

    .line 5
    if-eq p0, v0, :cond_2

    .line 6
    .line 7
    const/4 v0, 0x4

    .line 8
    if-eq p0, v0, :cond_1

    .line 9
    .line 10
    const/4 v0, 0x5

    .line 11
    if-eq p0, v0, :cond_0

    .line 12
    .line 13
    sget-object p0, Lexpo/modules/battery/BatteryModule$BatteryState;->UNKNOWN:Lexpo/modules/battery/BatteryModule$BatteryState;

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    sget-object p0, Lexpo/modules/battery/BatteryModule$BatteryState;->FULL:Lexpo/modules/battery/BatteryModule$BatteryState;

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_1
    sget-object p0, Lexpo/modules/battery/BatteryModule$BatteryState;->UNPLUGGED:Lexpo/modules/battery/BatteryModule$BatteryState;

    .line 20
    .line 21
    return-object p0

    .line 22
    :cond_2
    sget-object p0, Lexpo/modules/battery/BatteryModule$BatteryState;->UNPLUGGED:Lexpo/modules/battery/BatteryModule$BatteryState;

    .line 23
    .line 24
    return-object p0

    .line 25
    :cond_3
    sget-object p0, Lexpo/modules/battery/BatteryModule$BatteryState;->CHARGING:Lexpo/modules/battery/BatteryModule$BatteryState;

    .line 26
    .line 27
    return-object p0
.end method
