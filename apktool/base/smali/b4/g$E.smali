.class Lb4/g$E;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Cloneable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb4/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "E"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb4/g$E$e;,
        Lb4/g$E$i;,
        Lb4/g$E$h;,
        Lb4/g$E$g;,
        Lb4/g$E$f;,
        Lb4/g$E$b;,
        Lb4/g$E$d;,
        Lb4/g$E$c;,
        Lb4/g$E$a;
    }
.end annotation


# instance fields
.field A:[Lb4/g$p;

.field B:Lb4/g$p;

.field C:Ljava/lang/Float;

.field D:Lb4/g$f;

.field E:Ljava/util/List;

.field F:Lb4/g$p;

.field G:Ljava/lang/Integer;

.field H:Lb4/g$E$b;

.field I:Lb4/g$E$g;

.field J:Lb4/g$E$h;

.field K:Lb4/g$E$f;

.field L:Ljava/lang/Boolean;

.field M:Lb4/g$c;

.field N:Ljava/lang/String;

.field O:Ljava/lang/String;

.field P:Ljava/lang/String;

.field Q:Ljava/lang/Boolean;

.field R:Ljava/lang/Boolean;

.field S:Lb4/g$O;

.field T:Ljava/lang/Float;

.field U:Ljava/lang/String;

.field V:Lb4/g$E$a;

.field W:Ljava/lang/String;

.field X:Lb4/g$O;

.field Y:Ljava/lang/Float;

.field Z:Lb4/g$O;

.field a0:Ljava/lang/Float;

.field b0:Lb4/g$E$i;

.field c0:Lb4/g$E$e;

.field q:J

.field r:Lb4/g$O;

.field s:Lb4/g$E$a;

.field t:Ljava/lang/Float;

.field u:Lb4/g$O;

.field v:Ljava/lang/Float;

.field w:Lb4/g$p;

.field x:Lb4/g$E$c;

.field y:Lb4/g$E$d;

.field z:Ljava/lang/Float;


# direct methods
.method constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, 0x0

    .line 5
    .line 6
    iput-wide v0, p0, Lb4/g$E;->q:J

    .line 7
    .line 8
    return-void
.end method

.method static c()Lb4/g$E;
    .locals 8

    .line 1
    new-instance v0, Lb4/g$E;

    .line 2
    .line 3
    invoke-direct {v0}, Lb4/g$E;-><init>()V

    .line 4
    .line 5
    .line 6
    const-wide/16 v1, -0x1

    .line 7
    .line 8
    iput-wide v1, v0, Lb4/g$E;->q:J

    .line 9
    .line 10
    sget-object v1, Lb4/g$f;->r:Lb4/g$f;

    .line 11
    .line 12
    iput-object v1, v0, Lb4/g$E;->r:Lb4/g$O;

    .line 13
    .line 14
    sget-object v2, Lb4/g$E$a;->q:Lb4/g$E$a;

    .line 15
    .line 16
    iput-object v2, v0, Lb4/g$E;->s:Lb4/g$E$a;

    .line 17
    .line 18
    const/high16 v3, 0x3f800000    # 1.0f

    .line 19
    .line 20
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    iput-object v4, v0, Lb4/g$E;->t:Ljava/lang/Float;

    .line 25
    .line 26
    const/4 v5, 0x0

    .line 27
    iput-object v5, v0, Lb4/g$E;->u:Lb4/g$O;

    .line 28
    .line 29
    iput-object v4, v0, Lb4/g$E;->v:Ljava/lang/Float;

    .line 30
    .line 31
    new-instance v6, Lb4/g$p;

    .line 32
    .line 33
    invoke-direct {v6, v3}, Lb4/g$p;-><init>(F)V

    .line 34
    .line 35
    .line 36
    iput-object v6, v0, Lb4/g$E;->w:Lb4/g$p;

    .line 37
    .line 38
    sget-object v3, Lb4/g$E$c;->q:Lb4/g$E$c;

    .line 39
    .line 40
    iput-object v3, v0, Lb4/g$E;->x:Lb4/g$E$c;

    .line 41
    .line 42
    sget-object v3, Lb4/g$E$d;->q:Lb4/g$E$d;

    .line 43
    .line 44
    iput-object v3, v0, Lb4/g$E;->y:Lb4/g$E$d;

    .line 45
    .line 46
    const/high16 v3, 0x40800000    # 4.0f

    .line 47
    .line 48
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    iput-object v3, v0, Lb4/g$E;->z:Ljava/lang/Float;

    .line 53
    .line 54
    iput-object v5, v0, Lb4/g$E;->A:[Lb4/g$p;

    .line 55
    .line 56
    new-instance v3, Lb4/g$p;

    .line 57
    .line 58
    const/4 v6, 0x0

    .line 59
    invoke-direct {v3, v6}, Lb4/g$p;-><init>(F)V

    .line 60
    .line 61
    .line 62
    iput-object v3, v0, Lb4/g$E;->B:Lb4/g$p;

    .line 63
    .line 64
    iput-object v4, v0, Lb4/g$E;->C:Ljava/lang/Float;

    .line 65
    .line 66
    iput-object v1, v0, Lb4/g$E;->D:Lb4/g$f;

    .line 67
    .line 68
    iput-object v5, v0, Lb4/g$E;->E:Ljava/util/List;

    .line 69
    .line 70
    new-instance v3, Lb4/g$p;

    .line 71
    .line 72
    const/high16 v6, 0x41400000    # 12.0f

    .line 73
    .line 74
    sget-object v7, Lb4/g$d0;->w:Lb4/g$d0;

    .line 75
    .line 76
    invoke-direct {v3, v6, v7}, Lb4/g$p;-><init>(FLb4/g$d0;)V

    .line 77
    .line 78
    .line 79
    iput-object v3, v0, Lb4/g$E;->F:Lb4/g$p;

    .line 80
    .line 81
    const/16 v3, 0x190

    .line 82
    .line 83
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    iput-object v3, v0, Lb4/g$E;->G:Ljava/lang/Integer;

    .line 88
    .line 89
    sget-object v3, Lb4/g$E$b;->q:Lb4/g$E$b;

    .line 90
    .line 91
    iput-object v3, v0, Lb4/g$E;->H:Lb4/g$E$b;

    .line 92
    .line 93
    sget-object v3, Lb4/g$E$g;->q:Lb4/g$E$g;

    .line 94
    .line 95
    iput-object v3, v0, Lb4/g$E;->I:Lb4/g$E$g;

    .line 96
    .line 97
    sget-object v3, Lb4/g$E$h;->q:Lb4/g$E$h;

    .line 98
    .line 99
    iput-object v3, v0, Lb4/g$E;->J:Lb4/g$E$h;

    .line 100
    .line 101
    sget-object v3, Lb4/g$E$f;->q:Lb4/g$E$f;

    .line 102
    .line 103
    iput-object v3, v0, Lb4/g$E;->K:Lb4/g$E$f;

    .line 104
    .line 105
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 106
    .line 107
    iput-object v3, v0, Lb4/g$E;->L:Ljava/lang/Boolean;

    .line 108
    .line 109
    iput-object v5, v0, Lb4/g$E;->M:Lb4/g$c;

    .line 110
    .line 111
    iput-object v5, v0, Lb4/g$E;->N:Ljava/lang/String;

    .line 112
    .line 113
    iput-object v5, v0, Lb4/g$E;->O:Ljava/lang/String;

    .line 114
    .line 115
    iput-object v5, v0, Lb4/g$E;->P:Ljava/lang/String;

    .line 116
    .line 117
    iput-object v3, v0, Lb4/g$E;->Q:Ljava/lang/Boolean;

    .line 118
    .line 119
    iput-object v3, v0, Lb4/g$E;->R:Ljava/lang/Boolean;

    .line 120
    .line 121
    iput-object v1, v0, Lb4/g$E;->S:Lb4/g$O;

    .line 122
    .line 123
    iput-object v4, v0, Lb4/g$E;->T:Ljava/lang/Float;

    .line 124
    .line 125
    iput-object v5, v0, Lb4/g$E;->U:Ljava/lang/String;

    .line 126
    .line 127
    iput-object v2, v0, Lb4/g$E;->V:Lb4/g$E$a;

    .line 128
    .line 129
    iput-object v5, v0, Lb4/g$E;->W:Ljava/lang/String;

    .line 130
    .line 131
    iput-object v5, v0, Lb4/g$E;->X:Lb4/g$O;

    .line 132
    .line 133
    iput-object v4, v0, Lb4/g$E;->Y:Ljava/lang/Float;

    .line 134
    .line 135
    iput-object v5, v0, Lb4/g$E;->Z:Lb4/g$O;

    .line 136
    .line 137
    iput-object v4, v0, Lb4/g$E;->a0:Ljava/lang/Float;

    .line 138
    .line 139
    sget-object v1, Lb4/g$E$i;->q:Lb4/g$E$i;

    .line 140
    .line 141
    iput-object v1, v0, Lb4/g$E;->b0:Lb4/g$E$i;

    .line 142
    .line 143
    sget-object v1, Lb4/g$E$e;->q:Lb4/g$E$e;

    .line 144
    .line 145
    iput-object v1, v0, Lb4/g$E;->c0:Lb4/g$E$e;

    .line 146
    .line 147
    return-object v0
.end method


# virtual methods
.method protected clone()Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lb4/g$E;

    .line 6
    .line 7
    iget-object v1, p0, Lb4/g$E;->A:[Lb4/g$p;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v1}, [Lb4/g$p;->clone()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, [Lb4/g$p;

    .line 16
    .line 17
    iput-object v1, v0, Lb4/g$E;->A:[Lb4/g$p;

    .line 18
    .line 19
    :cond_0
    return-object v0
.end method

.method d(Z)V
    .locals 2

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 8
    .line 9
    iput-object v1, p0, Lb4/g$E;->Q:Ljava/lang/Boolean;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 15
    .line 16
    :goto_0
    iput-object v1, p0, Lb4/g$E;->L:Ljava/lang/Boolean;

    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    iput-object p1, p0, Lb4/g$E;->M:Lb4/g$c;

    .line 20
    .line 21
    iput-object p1, p0, Lb4/g$E;->U:Ljava/lang/String;

    .line 22
    .line 23
    iput-object v0, p0, Lb4/g$E;->C:Ljava/lang/Float;

    .line 24
    .line 25
    sget-object v1, Lb4/g$f;->r:Lb4/g$f;

    .line 26
    .line 27
    iput-object v1, p0, Lb4/g$E;->S:Lb4/g$O;

    .line 28
    .line 29
    iput-object v0, p0, Lb4/g$E;->T:Ljava/lang/Float;

    .line 30
    .line 31
    iput-object p1, p0, Lb4/g$E;->W:Ljava/lang/String;

    .line 32
    .line 33
    iput-object p1, p0, Lb4/g$E;->X:Lb4/g$O;

    .line 34
    .line 35
    iput-object v0, p0, Lb4/g$E;->Y:Ljava/lang/Float;

    .line 36
    .line 37
    iput-object p1, p0, Lb4/g$E;->Z:Lb4/g$O;

    .line 38
    .line 39
    iput-object v0, p0, Lb4/g$E;->a0:Ljava/lang/Float;

    .line 40
    .line 41
    sget-object p1, Lb4/g$E$i;->q:Lb4/g$E$i;

    .line 42
    .line 43
    iput-object p1, p0, Lb4/g$E;->b0:Lb4/g$E$i;

    .line 44
    .line 45
    return-void
.end method
