.class final LG1/A$e;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LG1/A;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "e"
.end annotation


# instance fields
.field final synthetic a:LG1/A;


# direct methods
.method private constructor <init>(LG1/A;)V
    .locals 0

    .line 1
    iput-object p1, p0, LG1/A$e;->a:LG1/A;

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(LG1/A;LG1/A$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, LG1/A$e;-><init>(LG1/A;)V

    return-void
.end method

.method public static synthetic a(LG1/A$e;Landroid/content/Context;)V
    .locals 0

    .line 1
    iget-object p0, p0, LG1/A$e;->a:LG1/A;

    .line 2
    .line 3
    invoke-static {p0, p1}, LG1/A;->c(LG1/A;Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 1

    .line 1
    iget-object p2, p0, LG1/A$e;->a:LG1/A;

    .line 2
    .line 3
    invoke-static {p2}, LG1/A;->b(LG1/A;)Ljava/util/concurrent/Executor;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    new-instance v0, LG1/F;

    .line 8
    .line 9
    invoke-direct {v0, p0, p1}, LG1/F;-><init>(LG1/A$e;Landroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {p2, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
