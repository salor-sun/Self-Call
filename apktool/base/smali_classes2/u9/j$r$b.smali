.class final Lu9/j$r$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lu9/j$r;->t(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic q:Lu9/j;


# direct methods
.method constructor <init>(Lu9/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu9/j$r$b;->q:Lu9/j;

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
    sget-object v0, Lu9/f;->a:Lu9/f;

    .line 2
    .line 3
    iget-object v1, p0, Lu9/j$r$b;->q:Lu9/j;

    .line 4
    .line 5
    invoke-static {v1}, Lu9/j;->u(Lu9/j;)LM8/i0;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Lu9/j$r$b;->q:Lu9/j;

    .line 10
    .line 11
    invoke-static {v2}, Lu9/j;->t(Lu9/j;)Lu9/f$a;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v0, v1, v2}, Lu9/f;->g(LM8/i0;Lu9/f$a;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lu9/j$r$b;->q:Lu9/j;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-static {v0, v1}, Lu9/j;->E(Lu9/j;Lu9/f$a;)V

    .line 22
    .line 23
    .line 24
    sget-object v0, Lu9/n;->a:Lu9/n;

    .line 25
    .line 26
    invoke-virtual {v0}, Lu9/n;->f()V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lu9/j$r$b;->q:Lu9/j;

    .line 30
    .line 31
    invoke-static {v0}, Lu9/j;->q(Lu9/j;)Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    const/4 v1, 0x0

    .line 36
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lu9/j$r$b;->q:Lu9/j;

    .line 40
    .line 41
    invoke-static {v0}, Lu9/j;->w(Lu9/j;)Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->clear()V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lu9/j$r$b;->a()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LMa/D;->a:LMa/D;

    .line 5
    .line 6
    return-object v0
.end method
