.class public final LE/Y$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LAc/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/Y;->x(FLQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic q:LE/Y;

.field final synthetic r:F


# direct methods
.method public constructor <init>(LE/Y;F)V
    .locals 0

    .line 1
    iput-object p1, p0, LE/Y$f;->q:LE/Y;

    .line 2
    .line 3
    iput p2, p0, LE/Y$f;->r:F

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public d(Ljava/lang/Object;LQa/e;)Ljava/lang/Object;
    .locals 9

    .line 1
    check-cast p1, Ljava/util/Map;

    .line 2
    .line 3
    iget-object v0, p0, LE/Y$f;->q:LE/Y;

    .line 4
    .line 5
    invoke-virtual {v0}, LE/Y;->o()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {p1, v0}, LE/X;->b(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Float;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    iget-object v0, p0, LE/Y$f;->q:LE/Y;

    .line 21
    .line 22
    invoke-virtual {v0}, LE/Y;->s()LG/c2;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-interface {v0}, LG/c2;->getValue()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Ljava/lang/Number;

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    iget-object v0, p0, LE/Y$f;->q:LE/Y;

    .line 41
    .line 42
    invoke-virtual {v0}, LE/Y;->u()Lkotlin/jvm/functions/Function2;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    iget v5, p0, LE/Y$f;->r:F

    .line 47
    .line 48
    iget-object v0, p0, LE/Y$f;->q:LE/Y;

    .line 49
    .line 50
    invoke-virtual {v0}, LE/Y;->v()F

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    invoke-static/range {v1 .. v6}, LE/X;->a(FFLjava/util/Set;Lkotlin/jvm/functions/Function2;FF)F

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    invoke-static {v0}, LSa/b;->b(F)Ljava/lang/Float;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    if-eqz v4, :cond_0

    .line 67
    .line 68
    iget-object p1, p0, LE/Y$f;->q:LE/Y;

    .line 69
    .line 70
    invoke-virtual {p1}, LE/Y;->n()Lkotlin/jvm/functions/Function1;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-interface {p1, v4}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    check-cast p1, Ljava/lang/Boolean;

    .line 79
    .line 80
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    if-eqz p1, :cond_0

    .line 85
    .line 86
    iget-object v3, p0, LE/Y$f;->q:LE/Y;

    .line 87
    .line 88
    const/4 v7, 0x2

    .line 89
    const/4 v8, 0x0

    .line 90
    const/4 v5, 0x0

    .line 91
    move-object v6, p2

    .line 92
    invoke-static/range {v3 .. v8}, LE/Y;->j(LE/Y;Ljava/lang/Object;Ls/i;LQa/e;ILjava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    if-ne p1, p2, :cond_1

    .line 101
    .line 102
    return-object p1

    .line 103
    :cond_0
    move-object v6, p2

    .line 104
    iget-object p1, p0, LE/Y$f;->q:LE/Y;

    .line 105
    .line 106
    invoke-virtual {p1}, LE/Y;->m()Ls/i;

    .line 107
    .line 108
    .line 109
    move-result-object p2

    .line 110
    invoke-static {p1, v2, p2, v6}, LE/Y;->a(LE/Y;FLs/i;LQa/e;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object p2

    .line 118
    if-ne p1, p2, :cond_1

    .line 119
    .line 120
    return-object p1

    .line 121
    :cond_1
    sget-object p1, LMa/D;->a:LMa/D;

    .line 122
    .line 123
    return-object p1
.end method
