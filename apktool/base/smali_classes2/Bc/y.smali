.class final LBc/y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LAc/d;


# instance fields
.field private final q:LQa/i;

.field private final r:Ljava/lang/Object;

.field private final s:Lkotlin/jvm/functions/Function2;


# direct methods
.method public constructor <init>(LAc/d;LQa/i;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LBc/y;->q:LQa/i;

    .line 5
    .line 6
    invoke-static {p2}, LCc/K;->g(LQa/i;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    iput-object p2, p0, LBc/y;->r:Ljava/lang/Object;

    .line 11
    .line 12
    new-instance p2, LBc/y$a;

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-direct {p2, p1, v0}, LBc/y$a;-><init>(LAc/d;LQa/e;)V

    .line 16
    .line 17
    .line 18
    iput-object p2, p0, LBc/y;->s:Lkotlin/jvm/functions/Function2;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public d(Ljava/lang/Object;LQa/e;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LBc/y;->q:LQa/i;

    .line 2
    .line 3
    iget-object v1, p0, LBc/y;->r:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, p0, LBc/y;->s:Lkotlin/jvm/functions/Function2;

    .line 6
    .line 7
    invoke-static {v0, p1, v1, v2, p2}, LBc/f;->b(LQa/i;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    if-ne p1, p2, :cond_0

    .line 16
    .line 17
    return-object p1

    .line 18
    :cond_0
    sget-object p1, LMa/D;->a:LMa/D;

    .line 19
    .line 20
    return-object p1
.end method
