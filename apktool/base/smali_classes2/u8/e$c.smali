.class final Lu8/e$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lu8/e;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic q:Landroid/content/Context;


# direct methods
.method constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu8/e$c;->q:Landroid/content/Context;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    :try_start_0
    sget-object v0, Lu8/n;->a:Lu8/n;

    .line 2
    .line 3
    iget-object v1, p0, Lu8/e$c;->q:Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lu8/n;->f(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    sget-object v0, Lu8/h;->a:Lu8/h;

    .line 9
    .line 10
    iget-object v1, p0, Lu8/e$c;->q:Landroid/content/Context;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lu8/h;->h(Landroid/content/Context;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    const-string v1, "CallEngine"

    .line 18
    .line 19
    const-string v2, "startup registration failed"

    .line 20
    .line 21
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 22
    .line 23
    .line 24
    return-void
.end method
