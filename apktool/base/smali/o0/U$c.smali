.class final Lo0/U$c;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lab/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo0/U;->N()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Lo0/U;

.field final synthetic s:Lo0/T;


# direct methods
.method constructor <init>(Lo0/U;Lo0/T;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo0/U$c;->r:Lo0/U;

    .line 2
    .line 3
    iput-object p2, p0, Lo0/U$c;->s:Lo0/T;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 6

    .line 1
    iget-object v0, p0, Lo0/U$c;->r:Lo0/U;

    .line 2
    .line 3
    invoke-static {v0}, Lo0/U;->Y0(Lo0/U;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lo0/U$c;->r:Lo0/U;

    .line 7
    .line 8
    sget-object v1, Lo0/U$c$a;->r:Lo0/U$c$a;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lo0/U;->a0(Lkotlin/jvm/functions/Function1;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lo0/U$c;->r:Lo0/U;

    .line 14
    .line 15
    invoke-virtual {v0}, Lo0/U;->S()Lo0/d0;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lo0/d0;->m2()Lo0/T;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const/4 v1, 0x0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-virtual {v0}, Lo0/S;->y1()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    iget-object v2, p0, Lo0/U$c;->r:Lo0/U;

    .line 31
    .line 32
    invoke-static {v2}, Lo0/U;->a1(Lo0/U;)Lo0/I;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {v2}, Lo0/I;->O()Ljava/util/List;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    move v4, v1

    .line 45
    :goto_0
    if-ge v4, v3, :cond_1

    .line 46
    .line 47
    invoke-interface {v2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    check-cast v5, Lo0/I;

    .line 52
    .line 53
    invoke-virtual {v5}, Lo0/I;->s0()Lo0/d0;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    invoke-virtual {v5}, Lo0/d0;->m2()Lo0/T;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    if-eqz v5, :cond_0

    .line 62
    .line 63
    invoke-virtual {v5, v0}, Lo0/S;->E1(Z)V

    .line 64
    .line 65
    .line 66
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_1
    iget-object v0, p0, Lo0/U$c;->s:Lo0/T;

    .line 70
    .line 71
    invoke-virtual {v0}, Lo0/T;->q1()Lm0/t;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-interface {v0}, Lm0/t;->z()V

    .line 76
    .line 77
    .line 78
    iget-object v0, p0, Lo0/U$c;->r:Lo0/U;

    .line 79
    .line 80
    invoke-virtual {v0}, Lo0/U;->S()Lo0/d0;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {v0}, Lo0/d0;->m2()Lo0/T;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    if-eqz v0, :cond_3

    .line 89
    .line 90
    invoke-virtual {v0}, Lo0/S;->y1()Z

    .line 91
    .line 92
    .line 93
    iget-object v0, p0, Lo0/U$c;->r:Lo0/U;

    .line 94
    .line 95
    invoke-static {v0}, Lo0/U;->a1(Lo0/U;)Lo0/I;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-virtual {v0}, Lo0/I;->O()Ljava/util/List;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 104
    .line 105
    .line 106
    move-result v2

    .line 107
    move v3, v1

    .line 108
    :goto_1
    if-ge v3, v2, :cond_3

    .line 109
    .line 110
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v4

    .line 114
    check-cast v4, Lo0/I;

    .line 115
    .line 116
    invoke-virtual {v4}, Lo0/I;->s0()Lo0/d0;

    .line 117
    .line 118
    .line 119
    move-result-object v4

    .line 120
    invoke-virtual {v4}, Lo0/d0;->m2()Lo0/T;

    .line 121
    .line 122
    .line 123
    move-result-object v4

    .line 124
    if-eqz v4, :cond_2

    .line 125
    .line 126
    invoke-virtual {v4, v1}, Lo0/S;->E1(Z)V

    .line 127
    .line 128
    .line 129
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_3
    iget-object v0, p0, Lo0/U$c;->r:Lo0/U;

    .line 133
    .line 134
    invoke-static {v0}, Lo0/U;->Q0(Lo0/U;)V

    .line 135
    .line 136
    .line 137
    iget-object v0, p0, Lo0/U$c;->r:Lo0/U;

    .line 138
    .line 139
    sget-object v1, Lo0/U$c$b;->r:Lo0/U$c$b;

    .line 140
    .line 141
    invoke-virtual {v0, v1}, Lo0/U;->a0(Lkotlin/jvm/functions/Function1;)V

    .line 142
    .line 143
    .line 144
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo0/U$c;->a()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LMa/D;->a:LMa/D;

    .line 5
    .line 6
    return-object v0
.end method
