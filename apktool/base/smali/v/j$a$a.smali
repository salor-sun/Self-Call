.class final Lv/j$a$a;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv/j$a;->invoke(Li0/J;LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic A:Lab/a;

.field final synthetic B:Lab/a;

.field final synthetic C:Lkotlin/jvm/functions/Function2;

.field u:I

.field private synthetic v:Ljava/lang/Object;

.field final synthetic w:Li0/J;

.field final synthetic x:Lv/j;

.field final synthetic y:Lab/o;

.field final synthetic z:Lkotlin/jvm/functions/Function1;


# direct methods
.method constructor <init>(Li0/J;Lv/j;Lab/o;Lkotlin/jvm/functions/Function1;Lab/a;Lab/a;Lkotlin/jvm/functions/Function2;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv/j$a$a;->w:Li0/J;

    .line 2
    .line 3
    iput-object p2, p0, Lv/j$a$a;->x:Lv/j;

    .line 4
    .line 5
    iput-object p3, p0, Lv/j$a$a;->y:Lab/o;

    .line 6
    .line 7
    iput-object p4, p0, Lv/j$a$a;->z:Lkotlin/jvm/functions/Function1;

    .line 8
    .line 9
    iput-object p5, p0, Lv/j$a$a;->A:Lab/a;

    .line 10
    .line 11
    iput-object p6, p0, Lv/j$a$a;->B:Lab/a;

    .line 12
    .line 13
    iput-object p7, p0, Lv/j$a$a;->C:Lkotlin/jvm/functions/Function2;

    .line 14
    .line 15
    const/4 p1, 0x2

    .line 16
    invoke-direct {p0, p1, p8}, LSa/m;-><init>(ILQa/e;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 9

    .line 1
    new-instance v0, Lv/j$a$a;

    .line 2
    .line 3
    iget-object v1, p0, Lv/j$a$a;->w:Li0/J;

    .line 4
    .line 5
    iget-object v2, p0, Lv/j$a$a;->x:Lv/j;

    .line 6
    .line 7
    iget-object v3, p0, Lv/j$a$a;->y:Lab/o;

    .line 8
    .line 9
    iget-object v4, p0, Lv/j$a$a;->z:Lkotlin/jvm/functions/Function1;

    .line 10
    .line 11
    iget-object v5, p0, Lv/j$a$a;->A:Lab/a;

    .line 12
    .line 13
    iget-object v6, p0, Lv/j$a$a;->B:Lab/a;

    .line 14
    .line 15
    iget-object v7, p0, Lv/j$a$a;->C:Lkotlin/jvm/functions/Function2;

    .line 16
    .line 17
    move-object v8, p2

    .line 18
    invoke-direct/range {v0 .. v8}, Lv/j$a$a;-><init>(Li0/J;Lv/j;Lab/o;Lkotlin/jvm/functions/Function1;Lab/a;Lab/a;Lkotlin/jvm/functions/Function2;LQa/e;)V

    .line 19
    .line 20
    .line 21
    iput-object p1, v0, Lv/j$a$a;->v:Ljava/lang/Object;

    .line 22
    .line 23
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
    iget v1, p0, Lv/j$a$a;->u:I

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
    iget-object v0, p0, Lv/j$a$a;->v:Ljava/lang/Object;

    .line 13
    .line 14
    move-object v1, v0

    .line 15
    check-cast v1, Lxc/N;

    .line 16
    .line 17
    :try_start_0
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    .line 20
    move-object v10, p0

    .line 21
    goto :goto_2

    .line 22
    :catch_0
    move-exception v0

    .line 23
    move-object p1, v0

    .line 24
    move-object v10, p0

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 27
    .line 28
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 29
    .line 30
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p1

    .line 34
    :cond_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lv/j$a$a;->v:Ljava/lang/Object;

    .line 38
    .line 39
    move-object v1, p1

    .line 40
    check-cast v1, Lxc/N;

    .line 41
    .line 42
    :try_start_1
    iget-object v3, p0, Lv/j$a$a;->w:Li0/J;

    .line 43
    .line 44
    iget-object p1, p0, Lv/j$a$a;->x:Lv/j;

    .line 45
    .line 46
    invoke-static {p1}, Lv/j;->W1(Lv/j;)Lv/s;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    iget-object v5, p0, Lv/j$a$a;->y:Lab/o;

    .line 51
    .line 52
    iget-object v6, p0, Lv/j$a$a;->z:Lkotlin/jvm/functions/Function1;

    .line 53
    .line 54
    iget-object v7, p0, Lv/j$a$a;->A:Lab/a;

    .line 55
    .line 56
    iget-object v8, p0, Lv/j$a$a;->B:Lab/a;

    .line 57
    .line 58
    iget-object v9, p0, Lv/j$a$a;->C:Lkotlin/jvm/functions/Function2;

    .line 59
    .line 60
    iput-object v1, p0, Lv/j$a$a;->v:Ljava/lang/Object;

    .line 61
    .line 62
    iput v2, p0, Lv/j$a$a;->u:I
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_2

    .line 63
    .line 64
    move-object v10, p0

    .line 65
    :try_start_2
    invoke-static/range {v3 .. v10}, Lv/c;->b(Li0/J;Lv/s;Lab/o;Lkotlin/jvm/functions/Function1;Lab/a;Lab/a;Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p1
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1

    .line 69
    if-ne p1, v0, :cond_3

    .line 70
    .line 71
    return-object v0

    .line 72
    :catch_1
    move-exception v0

    .line 73
    :goto_0
    move-object p1, v0

    .line 74
    goto :goto_1

    .line 75
    :catch_2
    move-exception v0

    .line 76
    move-object v10, p0

    .line 77
    goto :goto_0

    .line 78
    :goto_1
    iget-object v0, v10, Lv/j$a$a;->x:Lv/j;

    .line 79
    .line 80
    invoke-static {v0}, Lv/j;->U1(Lv/j;)Lzc/g;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    if-eqz v0, :cond_2

    .line 85
    .line 86
    sget-object v2, Lv/b$a;->a:Lv/b$a;

    .line 87
    .line 88
    invoke-interface {v0, v2}, Lzc/w;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-static {v0}, Lzc/k;->b(Ljava/lang/Object;)Lzc/k;

    .line 93
    .line 94
    .line 95
    :cond_2
    invoke-static {v1}, Lxc/O;->g(Lxc/N;)Z

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    if-eqz v0, :cond_4

    .line 100
    .line 101
    :cond_3
    :goto_2
    sget-object p1, LMa/D;->a:LMa/D;

    .line 102
    .line 103
    return-object p1

    .line 104
    :cond_4
    throw p1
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
    invoke-virtual {p0, p1, p2}, Lv/j$a$a;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lv/j$a$a;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lv/j$a$a;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lv/j$a$a;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
