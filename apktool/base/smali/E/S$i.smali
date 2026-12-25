.class final LE/S$i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lm0/s;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/S;->e(Lkotlin/jvm/functions/Function2;LG/m;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# static fields
.field public static final a:LE/S$i;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LE/S$i;

    .line 2
    .line 3
    invoke-direct {v0}, LE/S$i;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LE/S$i;->a:LE/S$i;

    .line 7
    .line 8
    return-void
.end method

.method constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/layout/j;Ljava/util/List;J)Lm0/t;
    .locals 9

    .line 1
    const-string v0, "$this$Layout"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "measurables"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    const/4 v2, 0x1

    .line 17
    if-ne v0, v2, :cond_0

    .line 18
    .line 19
    move v0, v2

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v0, v1

    .line 22
    :goto_0
    if-eqz v0, :cond_6

    .line 23
    .line 24
    invoke-static {p2}, LNa/u;->j0(Ljava/util/List;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    check-cast p2, Lm0/r;

    .line 29
    .line 30
    invoke-interface {p2, p3, p4}, Lm0/r;->U(J)Landroidx/compose/ui/layout/m;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-static {}, Lm0/b;->a()Lm0/f;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-interface {p2, v0}, Lm0/u;->L(Lm0/a;)I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    invoke-static {}, Lm0/b;->b()Lm0/f;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-interface {p2, v3}, Lm0/u;->L(Lm0/a;)I

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    const/high16 v4, -0x80000000

    .line 51
    .line 52
    if-eq v0, v4, :cond_1

    .line 53
    .line 54
    move v5, v2

    .line 55
    goto :goto_1

    .line 56
    :cond_1
    move v5, v1

    .line 57
    :goto_1
    const-string v6, "No baselines for text"

    .line 58
    .line 59
    if-eqz v5, :cond_5

    .line 60
    .line 61
    if-eq v3, v4, :cond_2

    .line 62
    .line 63
    move v1, v2

    .line 64
    :cond_2
    if-eqz v1, :cond_4

    .line 65
    .line 66
    if-ne v0, v3, :cond_3

    .line 67
    .line 68
    invoke-static {}, LE/S;->j()F

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    goto :goto_2

    .line 73
    :cond_3
    invoke-static {}, LE/S;->k()F

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    :goto_2
    invoke-interface {p1, v0}, LK0/d;->i0(F)I

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    invoke-virtual {p2}, Landroidx/compose/ui/layout/m;->t0()I

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 86
    .line 87
    .line 88
    move-result v4

    .line 89
    invoke-static {p3, p4}, LK0/b;->l(J)I

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    new-instance v6, LE/S$i$a;

    .line 94
    .line 95
    invoke-direct {v6, v4, p2}, LE/S$i$a;-><init>(ILandroidx/compose/ui/layout/m;)V

    .line 96
    .line 97
    .line 98
    const/4 v7, 0x4

    .line 99
    const/4 v8, 0x0

    .line 100
    const/4 v5, 0x0

    .line 101
    move-object v2, p1

    .line 102
    invoke-static/range {v2 .. v8}, Landroidx/compose/ui/layout/j$a;->a(Landroidx/compose/ui/layout/j;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lm0/t;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    return-object p1

    .line 107
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 108
    .line 109
    invoke-direct {p1, v6}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    throw p1

    .line 113
    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 114
    .line 115
    invoke-direct {p1, v6}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    throw p1

    .line 119
    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 120
    .line 121
    const-string p2, "text for Snackbar expected to have exactly only one child"

    .line 122
    .line 123
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    throw p1
.end method
