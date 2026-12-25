.class final LE/X$b$a;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/X$b;->a(Landroidx/compose/ui/e;LG/m;I)Landroidx/compose/ui/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic A:F

.field u:I

.field final synthetic v:LE/Y;

.field final synthetic w:Ljava/util/Map;

.field final synthetic x:LE/H;

.field final synthetic y:LK0/d;

.field final synthetic z:Lkotlin/jvm/functions/Function2;


# direct methods
.method constructor <init>(LE/Y;Ljava/util/Map;LE/H;LK0/d;Lkotlin/jvm/functions/Function2;FLQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE/X$b$a;->v:LE/Y;

    .line 2
    .line 3
    iput-object p2, p0, LE/X$b$a;->w:Ljava/util/Map;

    .line 4
    .line 5
    iput-object p3, p0, LE/X$b$a;->x:LE/H;

    .line 6
    .line 7
    iput-object p4, p0, LE/X$b$a;->y:LK0/d;

    .line 8
    .line 9
    iput-object p5, p0, LE/X$b$a;->z:Lkotlin/jvm/functions/Function2;

    .line 10
    .line 11
    iput p6, p0, LE/X$b$a;->A:F

    .line 12
    .line 13
    const/4 p1, 0x2

    .line 14
    invoke-direct {p0, p1, p7}, LSa/m;-><init>(ILQa/e;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 8

    .line 1
    new-instance v0, LE/X$b$a;

    .line 2
    .line 3
    iget-object v1, p0, LE/X$b$a;->v:LE/Y;

    .line 4
    .line 5
    iget-object v2, p0, LE/X$b$a;->w:Ljava/util/Map;

    .line 6
    .line 7
    iget-object v3, p0, LE/X$b$a;->x:LE/H;

    .line 8
    .line 9
    iget-object v4, p0, LE/X$b$a;->y:LK0/d;

    .line 10
    .line 11
    iget-object v5, p0, LE/X$b$a;->z:Lkotlin/jvm/functions/Function2;

    .line 12
    .line 13
    iget v6, p0, LE/X$b$a;->A:F

    .line 14
    .line 15
    move-object v7, p2

    .line 16
    invoke-direct/range {v0 .. v7}, LE/X$b$a;-><init>(LE/Y;Ljava/util/Map;LE/H;LK0/d;Lkotlin/jvm/functions/Function2;FLQa/e;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, LE/X$b$a;->u:I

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
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p1

    .line 24
    :cond_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, LE/X$b$a;->v:LE/Y;

    .line 28
    .line 29
    invoke-virtual {p1}, LE/Y;->l()Ljava/util/Map;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iget-object v1, p0, LE/X$b$a;->v:LE/Y;

    .line 34
    .line 35
    iget-object v3, p0, LE/X$b$a;->w:Ljava/util/Map;

    .line 36
    .line 37
    invoke-virtual {v1, v3}, LE/Y;->z(Ljava/util/Map;)V

    .line 38
    .line 39
    .line 40
    iget-object v1, p0, LE/X$b$a;->v:LE/Y;

    .line 41
    .line 42
    iget-object v3, p0, LE/X$b$a;->x:LE/H;

    .line 43
    .line 44
    invoke-virtual {v1, v3}, LE/Y;->E(LE/H;)V

    .line 45
    .line 46
    .line 47
    iget-object v1, p0, LE/X$b$a;->v:LE/Y;

    .line 48
    .line 49
    new-instance v3, LE/X$b$a$a;

    .line 50
    .line 51
    iget-object v4, p0, LE/X$b$a;->w:Ljava/util/Map;

    .line 52
    .line 53
    iget-object v5, p0, LE/X$b$a;->z:Lkotlin/jvm/functions/Function2;

    .line 54
    .line 55
    iget-object v6, p0, LE/X$b$a;->y:LK0/d;

    .line 56
    .line 57
    invoke-direct {v3, v4, v5, v6}, LE/X$b$a$a;-><init>(Ljava/util/Map;Lkotlin/jvm/functions/Function2;LK0/d;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1, v3}, LE/Y;->F(Lkotlin/jvm/functions/Function2;)V

    .line 61
    .line 62
    .line 63
    iget-object v1, p0, LE/X$b$a;->y:LK0/d;

    .line 64
    .line 65
    iget-object v3, p0, LE/X$b$a;->v:LE/Y;

    .line 66
    .line 67
    iget v4, p0, LE/X$b$a;->A:F

    .line 68
    .line 69
    invoke-interface {v1, v4}, LK0/d;->S0(F)F

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    invoke-virtual {v3, v1}, LE/Y;->G(F)V

    .line 74
    .line 75
    .line 76
    iget-object v1, p0, LE/X$b$a;->v:LE/Y;

    .line 77
    .line 78
    iget-object v3, p0, LE/X$b$a;->w:Ljava/util/Map;

    .line 79
    .line 80
    iput v2, p0, LE/X$b$a;->u:I

    .line 81
    .line 82
    invoke-virtual {v1, p1, v3, p0}, LE/Y;->y(Ljava/util/Map;Ljava/util/Map;LQa/e;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    if-ne p1, v0, :cond_2

    .line 87
    .line 88
    return-object v0

    .line 89
    :cond_2
    :goto_0
    sget-object p1, LMa/D;->a:LMa/D;

    .line 90
    .line 91
    return-object p1
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lxc/N;

    .line 2
    .line 3
    check-cast p2, LQa/e;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LE/X$b$a;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final z(Lxc/N;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LE/X$b$a;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LE/X$b$a;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LE/X$b$a;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
