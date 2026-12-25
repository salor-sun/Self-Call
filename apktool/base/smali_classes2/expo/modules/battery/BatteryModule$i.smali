.class public final Lexpo/modules/battery/BatteryModule$i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lexpo/modules/battery/BatteryModule;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic q:Lexpo/modules/battery/BatteryModule;


# direct methods
.method public constructor <init>(Lexpo/modules/battery/BatteryModule;)V
    .locals 0

    iput-object p1, p0, Lexpo/modules/battery/BatteryModule$i;->q:Lexpo/modules/battery/BatteryModule;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, Lexpo/modules/battery/BatteryModule$i;->q:Lexpo/modules/battery/BatteryModule;

    .line 2
    .line 3
    invoke-static {v0}, Lexpo/modules/battery/BatteryModule;->o(Lexpo/modules/battery/BatteryModule;)Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0, v1}, Lexpo/modules/battery/BatteryModule;->r(Lexpo/modules/battery/BatteryModule;Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lexpo/modules/battery/BatteryModule$i;->a()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LMa/D;->a:LMa/D;

    .line 5
    .line 6
    return-object v0
.end method
