.class final Lv/w$c;
.super LSa/k;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv/w;->g(Li0/b;Li0/C;LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field s:J

.field t:I

.field private synthetic u:Ljava/lang/Object;

.field final synthetic v:Li0/C;


# direct methods
.method constructor <init>(Li0/C;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv/w$c;->v:Li0/C;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, LSa/k;-><init>(ILQa/e;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 2

    .line 1
    new-instance v0, Lv/w$c;

    .line 2
    .line 3
    iget-object v1, p0, Lv/w$c;->v:Li0/C;

    .line 4
    .line 5
    invoke-direct {v0, v1, p2}, Lv/w$c;-><init>(Li0/C;LQa/e;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lv/w$c;->u:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lv/w$c;->t:I

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    iget-wide v3, p0, Lv/w$c;->s:J

    .line 13
    .line 14
    iget-object v1, p0, Lv/w$c;->u:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v1, Li0/b;

    .line 17
    .line 18
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    move-object v5, v1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 24
    .line 25
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 26
    .line 27
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw p1

    .line 31
    :cond_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lv/w$c;->u:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast p1, Li0/b;

    .line 37
    .line 38
    iget-object v1, p0, Lv/w$c;->v:Li0/C;

    .line 39
    .line 40
    invoke-virtual {v1}, Li0/C;->n()J

    .line 41
    .line 42
    .line 43
    move-result-wide v3

    .line 44
    invoke-interface {p1}, Li0/b;->getViewConfiguration()Landroidx/compose/ui/platform/d1;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-interface {v1}, Landroidx/compose/ui/platform/d1;->b()J

    .line 49
    .line 50
    .line 51
    move-result-wide v5

    .line 52
    add-long/2addr v3, v5

    .line 53
    move-object v5, p1

    .line 54
    :cond_2
    iput-object v5, p0, Lv/w$c;->u:Ljava/lang/Object;

    .line 55
    .line 56
    iput-wide v3, p0, Lv/w$c;->s:J

    .line 57
    .line 58
    iput v2, p0, Lv/w$c;->t:I

    .line 59
    .line 60
    const/4 v6, 0x0

    .line 61
    const/4 v7, 0x0

    .line 62
    const/4 v9, 0x3

    .line 63
    const/4 v10, 0x0

    .line 64
    move-object v8, p0

    .line 65
    invoke-static/range {v5 .. v10}, Lv/w;->f(Li0/b;ZLi0/s;LQa/e;ILjava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    if-ne p1, v0, :cond_3

    .line 70
    .line 71
    return-object v0

    .line 72
    :cond_3
    :goto_0
    check-cast p1, Li0/C;

    .line 73
    .line 74
    invoke-virtual {p1}, Li0/C;->n()J

    .line 75
    .line 76
    .line 77
    move-result-wide v6

    .line 78
    cmp-long v1, v6, v3

    .line 79
    .line 80
    if-ltz v1, :cond_2

    .line 81
    .line 82
    return-object p1
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Li0/b;

    .line 2
    .line 3
    check-cast p2, LQa/e;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lv/w$c;->x(Li0/b;LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final x(Li0/b;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lv/w$c;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lv/w$c;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lv/w$c;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
