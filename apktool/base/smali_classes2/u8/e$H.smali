.class public final Lu8/e$H;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lu8/e;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic q:Lu8/e;


# direct methods
.method public constructor <init>(Lu8/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu8/e$H;->q:Lu8/e;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 1
    sget-object v0, Lu8/j;->a:Lu8/j;

    .line 2
    .line 3
    new-instance v1, Lu8/e$b;

    .line 4
    .line 5
    iget-object v2, p0, Lu8/e$H;->q:Lu8/e;

    .line 6
    .line 7
    invoke-direct {v1, v2}, Lu8/e$b;-><init>(Lu8/e;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lu8/j;->b(Lkotlin/jvm/functions/Function1;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lu8/e$H;->q:Lu8/e;

    .line 14
    .line 15
    invoke-virtual {v0}, LW9/c;->a()LL9/c;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, LL9/c;->y()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    new-instance v1, Ljava/lang/Thread;

    .line 26
    .line 27
    new-instance v2, Lu8/e$c;

    .line 28
    .line 29
    invoke-direct {v2, v0}, Lu8/e$c;-><init>(Landroid/content/Context;)V

    .line 30
    .line 31
    .line 32
    const-string v0, "CallEngine-startup"

    .line 33
    .line 34
    invoke-direct {v1, v2, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    .line 38
    .line 39
    .line 40
    :cond_0
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lu8/e$H;->a()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LMa/D;->a:LMa/D;

    .line 5
    .line 6
    return-object v0
.end method
