.class final LG/e$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG/e;->z(Lkotlin/jvm/functions/Function1;LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic q:LG/e$b;

.field final synthetic r:LG/e;

.field final synthetic s:Lbb/B;


# direct methods
.method constructor <init>(LG/e$b;LG/e;Lbb/B;)V
    .locals 0

    .line 1
    iput-object p1, p0, LG/e$c;->q:LG/e$b;

    .line 2
    .line 3
    iput-object p2, p0, LG/e$c;->r:LG/e;

    .line 4
    .line 5
    iput-object p3, p0, LG/e$c;->s:Lbb/B;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    iget-object p1, p0, LG/e$c;->q:LG/e$b;

    .line 2
    .line 3
    invoke-virtual {p1}, LG/e$b;->a()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LG/e$c;->r:LG/e;

    .line 7
    .line 8
    invoke-static {p1}, LG/e;->h(LG/e;)LO/a;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object v0, p0, LG/e$c;->s:Lbb/B;

    .line 13
    .line 14
    iget v0, v0, Lbb/B;->q:I

    .line 15
    .line 16
    :cond_0
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    ushr-int/lit8 v2, v1, 0x1b

    .line 21
    .line 22
    and-int/lit8 v2, v2, 0xf

    .line 23
    .line 24
    if-ne v2, v0, :cond_1

    .line 25
    .line 26
    add-int/lit8 v2, v1, -0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    move v2, v1

    .line 30
    :goto_0
    invoke-virtual {p1, v1, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    return-void
.end method

.method public bridge synthetic c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LG/e$c;->a(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, LMa/D;->a:LMa/D;

    .line 7
    .line 8
    return-object p1
.end method
