.class final LE/X$b;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lab/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/X;->f(Landroidx/compose/ui/e;LE/Y;Ljava/util/Map;Lv/s;ZZLw/k;Lkotlin/jvm/functions/Function2;LE/H;F)Landroidx/compose/ui/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Ljava/util/Map;

.field final synthetic s:LE/Y;

.field final synthetic t:Lv/s;

.field final synthetic u:Z

.field final synthetic v:Lw/k;

.field final synthetic w:Z

.field final synthetic x:LE/H;

.field final synthetic y:Lkotlin/jvm/functions/Function2;

.field final synthetic z:F


# direct methods
.method constructor <init>(Ljava/util/Map;LE/Y;Lv/s;ZLw/k;ZLE/H;Lkotlin/jvm/functions/Function2;F)V
    .locals 0

    .line 1
    iput-object p1, p0, LE/X$b;->r:Ljava/util/Map;

    .line 2
    .line 3
    iput-object p2, p0, LE/X$b;->s:LE/Y;

    .line 4
    .line 5
    iput-object p3, p0, LE/X$b;->t:Lv/s;

    .line 6
    .line 7
    iput-boolean p4, p0, LE/X$b;->u:Z

    .line 8
    .line 9
    iput-object p5, p0, LE/X$b;->v:Lw/k;

    .line 10
    .line 11
    iput-boolean p6, p0, LE/X$b;->w:Z

    .line 12
    .line 13
    iput-object p7, p0, LE/X$b;->x:LE/H;

    .line 14
    .line 15
    iput-object p8, p0, LE/X$b;->y:Lkotlin/jvm/functions/Function2;

    .line 16
    .line 17
    iput p9, p0, LE/X$b;->z:F

    .line 18
    .line 19
    const/4 p1, 0x3

    .line 20
    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    .line 21
    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final a(Landroidx/compose/ui/e;LG/m;I)Landroidx/compose/ui/e;
    .locals 11

    .line 1
    const-string p3, "$this$composed"

    .line 2
    .line 3
    invoke-static {p1, p3}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const p1, 0x677119fd

    .line 7
    .line 8
    .line 9
    invoke-interface {p2, p1}, LG/m;->B(I)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, LE/X$b;->r:Ljava/util/Map;

    .line 13
    .line 14
    invoke-interface {p1}, Ljava/util/Map;->isEmpty()Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-nez p1, :cond_2

    .line 19
    .line 20
    iget-object p1, p0, LE/X$b;->r:Ljava/util/Map;

    .line 21
    .line 22
    invoke-interface {p1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Ljava/lang/Iterable;

    .line 27
    .line 28
    invoke-static {p1}, LNa/u;->c0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    iget-object p3, p0, LE/X$b;->r:Ljava/util/Map;

    .line 37
    .line 38
    invoke-interface {p3}, Ljava/util/Map;->size()I

    .line 39
    .line 40
    .line 41
    move-result p3

    .line 42
    if-ne p1, p3, :cond_0

    .line 43
    .line 44
    const/4 p1, 0x1

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    const/4 p1, 0x0

    .line 47
    :goto_0
    if-eqz p1, :cond_1

    .line 48
    .line 49
    invoke-static {}, Landroidx/compose/ui/platform/q0;->d()LG/W0;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-interface {p2, p1}, LG/m;->R(LG/D;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    move-object v4, p1

    .line 58
    check-cast v4, LK0/d;

    .line 59
    .line 60
    iget-object p1, p0, LE/X$b;->s:LE/Y;

    .line 61
    .line 62
    iget-object p3, p0, LE/X$b;->r:Ljava/util/Map;

    .line 63
    .line 64
    invoke-virtual {p1, p3}, LE/Y;->k(Ljava/util/Map;)V

    .line 65
    .line 66
    .line 67
    iget-object v2, p0, LE/X$b;->r:Ljava/util/Map;

    .line 68
    .line 69
    new-instance v0, LE/X$b$a;

    .line 70
    .line 71
    iget-object v1, p0, LE/X$b;->s:LE/Y;

    .line 72
    .line 73
    iget-object v3, p0, LE/X$b;->x:LE/H;

    .line 74
    .line 75
    iget-object v5, p0, LE/X$b;->y:Lkotlin/jvm/functions/Function2;

    .line 76
    .line 77
    iget v6, p0, LE/X$b;->z:F

    .line 78
    .line 79
    const/4 v7, 0x0

    .line 80
    invoke-direct/range {v0 .. v7}, LE/X$b$a;-><init>(LE/Y;Ljava/util/Map;LE/H;LK0/d;Lkotlin/jvm/functions/Function2;FLQa/e;)V

    .line 81
    .line 82
    .line 83
    const/16 p1, 0x8

    .line 84
    .line 85
    invoke-static {v2, v0, p2, p1}, LG/b0;->d(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;LG/m;I)V

    .line 86
    .line 87
    .line 88
    iget-object p1, p0, LE/X$b;->s:LE/Y;

    .line 89
    .line 90
    invoke-virtual {p1}, LE/Y;->w()Z

    .line 91
    .line 92
    .line 93
    move-result v5

    .line 94
    iget-object p1, p0, LE/X$b;->s:LE/Y;

    .line 95
    .line 96
    invoke-virtual {p1}, LE/Y;->p()Lv/p;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    sget-object v0, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 101
    .line 102
    iget-object v2, p0, LE/X$b;->t:Lv/s;

    .line 103
    .line 104
    iget-boolean v3, p0, LE/X$b;->u:Z

    .line 105
    .line 106
    iget-object v4, p0, LE/X$b;->v:Lw/k;

    .line 107
    .line 108
    new-instance v7, LE/X$b$b;

    .line 109
    .line 110
    iget-object p1, p0, LE/X$b;->s:LE/Y;

    .line 111
    .line 112
    const/4 p3, 0x0

    .line 113
    invoke-direct {v7, p1, p3}, LE/X$b$b;-><init>(LE/Y;LQa/e;)V

    .line 114
    .line 115
    .line 116
    iget-boolean v8, p0, LE/X$b;->w:Z

    .line 117
    .line 118
    const/16 v9, 0x20

    .line 119
    .line 120
    const/4 v10, 0x0

    .line 121
    const/4 v6, 0x0

    .line 122
    invoke-static/range {v0 .. v10}, Lv/m;->h(Landroidx/compose/ui/e;Lv/p;Lv/s;ZLw/k;ZLab/o;Lab/o;ZILjava/lang/Object;)Landroidx/compose/ui/e;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    invoke-interface {p2}, LG/m;->V()V

    .line 127
    .line 128
    .line 129
    return-object p1

    .line 130
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 131
    .line 132
    const-string p2, "You cannot have two anchors mapped to the same state."

    .line 133
    .line 134
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    throw p1

    .line 138
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 139
    .line 140
    const-string p2, "You must have at least one anchor."

    .line 141
    .line 142
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    throw p1
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroidx/compose/ui/e;

    .line 2
    .line 3
    check-cast p2, LG/m;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    invoke-virtual {p0, p1, p2, p3}, LE/X$b;->a(Landroidx/compose/ui/e;LG/m;I)Landroidx/compose/ui/e;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
