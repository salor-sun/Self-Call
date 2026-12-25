.class final LAc/q$a;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LAc/q;->c(Lxc/N;LQa/i;LAc/c;LAc/s;LAc/C;Ljava/lang/Object;)Lxc/w0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:I

.field final synthetic v:LAc/C;

.field final synthetic w:LAc/c;

.field final synthetic x:LAc/s;

.field final synthetic y:Ljava/lang/Object;


# direct methods
.method constructor <init>(LAc/C;LAc/c;LAc/s;Ljava/lang/Object;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LAc/q$a;->v:LAc/C;

    .line 2
    .line 3
    iput-object p2, p0, LAc/q$a;->w:LAc/c;

    .line 4
    .line 5
    iput-object p3, p0, LAc/q$a;->x:LAc/s;

    .line 6
    .line 7
    iput-object p4, p0, LAc/q$a;->y:Ljava/lang/Object;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, LSa/m;-><init>(ILQa/e;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 6

    .line 1
    new-instance v0, LAc/q$a;

    .line 2
    .line 3
    iget-object v1, p0, LAc/q$a;->v:LAc/C;

    .line 4
    .line 5
    iget-object v2, p0, LAc/q$a;->w:LAc/c;

    .line 6
    .line 7
    iget-object v3, p0, LAc/q$a;->x:LAc/s;

    .line 8
    .line 9
    iget-object v4, p0, LAc/q$a;->y:Ljava/lang/Object;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, LAc/q$a;-><init>(LAc/C;LAc/c;LAc/s;Ljava/lang/Object;LQa/e;)V

    .line 13
    .line 14
    .line 15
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
    iget v1, p0, LAc/q$a;->u:I

    .line 6
    .line 7
    const/4 v2, 0x4

    .line 8
    const/4 v3, 0x3

    .line 9
    const/4 v4, 0x2

    .line 10
    const/4 v5, 0x1

    .line 11
    if-eqz v1, :cond_3

    .line 12
    .line 13
    if-eq v1, v5, :cond_2

    .line 14
    .line 15
    if-eq v1, v4, :cond_1

    .line 16
    .line 17
    if-eq v1, v3, :cond_2

    .line 18
    .line 19
    if-ne v1, v2, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    .line 26
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p1

    .line 30
    :cond_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_2
    :goto_0
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    goto :goto_3

    .line 38
    :cond_3
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, LAc/q$a;->v:LAc/C;

    .line 42
    .line 43
    sget-object v1, LAc/C;->a:LAc/C$a;

    .line 44
    .line 45
    invoke-virtual {v1}, LAc/C$a;->c()LAc/C;

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    if-ne p1, v6, :cond_4

    .line 50
    .line 51
    iget-object p1, p0, LAc/q$a;->w:LAc/c;

    .line 52
    .line 53
    iget-object v1, p0, LAc/q$a;->x:LAc/s;

    .line 54
    .line 55
    iput v5, p0, LAc/q$a;->u:I

    .line 56
    .line 57
    invoke-interface {p1, v1, p0}, LAc/c;->a(LAc/d;LQa/e;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    if-ne p1, v0, :cond_7

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_4
    iget-object p1, p0, LAc/q$a;->v:LAc/C;

    .line 65
    .line 66
    invoke-virtual {v1}, LAc/C$a;->d()LAc/C;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    const/4 v5, 0x0

    .line 71
    if-ne p1, v1, :cond_6

    .line 72
    .line 73
    iget-object p1, p0, LAc/q$a;->x:LAc/s;

    .line 74
    .line 75
    invoke-interface {p1}, LAc/s;->i()LAc/G;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    new-instance v1, LAc/q$a$a;

    .line 80
    .line 81
    invoke-direct {v1, v5}, LAc/q$a$a;-><init>(LQa/e;)V

    .line 82
    .line 83
    .line 84
    iput v4, p0, LAc/q$a;->u:I

    .line 85
    .line 86
    invoke-static {p1, v1, p0}, LAc/e;->j(LAc/c;Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    if-ne p1, v0, :cond_5

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_5
    :goto_1
    iget-object p1, p0, LAc/q$a;->w:LAc/c;

    .line 94
    .line 95
    iget-object v1, p0, LAc/q$a;->x:LAc/s;

    .line 96
    .line 97
    iput v3, p0, LAc/q$a;->u:I

    .line 98
    .line 99
    invoke-interface {p1, v1, p0}, LAc/c;->a(LAc/d;LQa/e;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    if-ne p1, v0, :cond_7

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_6
    iget-object p1, p0, LAc/q$a;->v:LAc/C;

    .line 107
    .line 108
    iget-object v1, p0, LAc/q$a;->x:LAc/s;

    .line 109
    .line 110
    invoke-interface {v1}, LAc/s;->i()LAc/G;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    invoke-interface {p1, v1}, LAc/C;->a(LAc/G;)LAc/c;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    invoke-static {p1}, LAc/e;->f(LAc/c;)LAc/c;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    new-instance v1, LAc/q$a$b;

    .line 123
    .line 124
    iget-object v3, p0, LAc/q$a;->w:LAc/c;

    .line 125
    .line 126
    iget-object v4, p0, LAc/q$a;->x:LAc/s;

    .line 127
    .line 128
    iget-object v6, p0, LAc/q$a;->y:Ljava/lang/Object;

    .line 129
    .line 130
    invoke-direct {v1, v3, v4, v6, v5}, LAc/q$a$b;-><init>(LAc/c;LAc/s;Ljava/lang/Object;LQa/e;)V

    .line 131
    .line 132
    .line 133
    iput v2, p0, LAc/q$a;->u:I

    .line 134
    .line 135
    invoke-static {p1, v1, p0}, LAc/e;->e(LAc/c;Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    if-ne p1, v0, :cond_7

    .line 140
    .line 141
    :goto_2
    return-object v0

    .line 142
    :cond_7
    :goto_3
    sget-object p1, LMa/D;->a:LMa/D;

    .line 143
    .line 144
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
    invoke-virtual {p0, p1, p2}, LAc/q$a;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, LAc/q$a;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LAc/q$a;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LAc/q$a;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
