.class final Lla/n$d;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lla/n;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:Ljava/lang/Object;

.field v:I

.field private synthetic w:Ljava/lang/Object;

.field final synthetic x:Lla/n;


# direct methods
.method constructor <init>(Lla/n;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lla/n$d;->x:Lla/n;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, LSa/m;-><init>(ILQa/e;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 2

    .line 1
    new-instance v0, Lla/n$d;

    .line 2
    .line 3
    iget-object v1, p0, Lla/n$d;->x:Lla/n;

    .line 4
    .line 5
    invoke-direct {v0, v1, p2}, Lla/n$d;-><init>(Lla/n;LQa/e;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lla/n$d;->w:Ljava/lang/Object;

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
    iget v1, p0, Lla/n$d;->v:I

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v3, 0x1

    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    if-eq v1, v3, :cond_1

    .line 12
    .line 13
    if-ne v1, v2, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lla/n$d;->w:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v0, Lla/n;

    .line 18
    .line 19
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    goto :goto_2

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
    iget-object v1, p0, Lla/n$d;->u:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v1, Lla/n;

    .line 34
    .line 35
    iget-object v3, p0, Lla/n$d;->w:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v3, LN9/c;

    .line 38
    .line 39
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    move-object v7, p0

    .line 43
    move-object v5, v3

    .line 44
    goto :goto_0

    .line 45
    :cond_2
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Lla/n$d;->w:Ljava/lang/Object;

    .line 49
    .line 50
    move-object v4, p1

    .line 51
    check-cast v4, LN9/c;

    .line 52
    .line 53
    iget-object v1, p0, Lla/n$d;->x:Lla/n;

    .line 54
    .line 55
    new-instance v5, Lpa/b;

    .line 56
    .line 57
    invoke-direct {v5, v1}, Lpa/b;-><init>(LY9/a;)V

    .line 58
    .line 59
    .line 60
    iput-object v4, p0, Lla/n$d;->w:Ljava/lang/Object;

    .line 61
    .line 62
    iput-object v1, p0, Lla/n$d;->u:Ljava/lang/Object;

    .line 63
    .line 64
    iput v3, p0, Lla/n$d;->v:I

    .line 65
    .line 66
    const/4 v6, 0x0

    .line 67
    const/4 v8, 0x2

    .line 68
    const/4 v9, 0x0

    .line 69
    move-object v7, p0

    .line 70
    invoke-static/range {v4 .. v9}, LN9/c$a;->b(LN9/c;LN9/d;LN9/e;LQa/e;ILjava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    if-ne p1, v0, :cond_3

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_3
    move-object v5, v4

    .line 78
    :goto_0
    check-cast p1, LN9/f;

    .line 79
    .line 80
    invoke-static {v1, p1}, Lla/n;->x(Lla/n;LN9/f;)V

    .line 81
    .line 82
    .line 83
    iget-object p1, v7, Lla/n$d;->x:Lla/n;

    .line 84
    .line 85
    new-instance v6, Lpa/e;

    .line 86
    .line 87
    invoke-direct {v6, p1}, Lpa/e;-><init>(LY9/a;)V

    .line 88
    .line 89
    .line 90
    iput-object p1, v7, Lla/n$d;->w:Ljava/lang/Object;

    .line 91
    .line 92
    const/4 v1, 0x0

    .line 93
    iput-object v1, v7, Lla/n$d;->u:Ljava/lang/Object;

    .line 94
    .line 95
    iput v2, v7, Lla/n$d;->v:I

    .line 96
    .line 97
    const/4 v7, 0x0

    .line 98
    const/4 v9, 0x2

    .line 99
    const/4 v10, 0x0

    .line 100
    move-object v8, p0

    .line 101
    invoke-static/range {v5 .. v10}, LN9/c$a;->b(LN9/c;LN9/d;LN9/e;LQa/e;ILjava/lang/Object;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    if-ne v1, v0, :cond_4

    .line 106
    .line 107
    :goto_1
    return-object v0

    .line 108
    :cond_4
    move-object v0, p1

    .line 109
    move-object p1, v1

    .line 110
    :goto_2
    check-cast p1, LN9/f;

    .line 111
    .line 112
    invoke-static {v0, p1}, Lla/n;->A(Lla/n;LN9/f;)V

    .line 113
    .line 114
    .line 115
    sget-object p1, LMa/D;->a:LMa/D;

    .line 116
    .line 117
    return-object p1
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN9/c;

    .line 2
    .line 3
    check-cast p2, LQa/e;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lla/n$d;->z(LN9/c;LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final z(LN9/c;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lla/n$d;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lla/n$d;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lla/n$d;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
