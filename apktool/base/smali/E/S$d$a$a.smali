.class final LE/S$d$a$a;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/S$d$a;->a(LG/m;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Lkotlin/jvm/functions/Function2;

.field final synthetic s:Lkotlin/jvm/functions/Function2;

.field final synthetic t:I

.field final synthetic u:Z


# direct methods
.method constructor <init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IZ)V
    .locals 0

    .line 1
    iput-object p1, p0, LE/S$d$a$a;->r:Lkotlin/jvm/functions/Function2;

    .line 2
    .line 3
    iput-object p2, p0, LE/S$d$a$a;->s:Lkotlin/jvm/functions/Function2;

    .line 4
    .line 5
    iput p3, p0, LE/S$d$a$a;->t:I

    .line 6
    .line 7
    iput-boolean p4, p0, LE/S$d$a$a;->u:Z

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(LG/m;I)V
    .locals 3

    .line 1
    and-int/lit8 p2, p2, 0xb

    .line 2
    .line 3
    xor-int/lit8 p2, p2, 0x2

    .line 4
    .line 5
    if-nez p2, :cond_1

    .line 6
    .line 7
    invoke-interface {p1}, LG/m;->k()Z

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-interface {p1}, LG/m;->M()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_1
    :goto_0
    iget-object p2, p0, LE/S$d$a$a;->r:Lkotlin/jvm/functions/Function2;

    .line 19
    .line 20
    if-nez p2, :cond_2

    .line 21
    .line 22
    const p2, 0x38f13ba

    .line 23
    .line 24
    .line 25
    invoke-interface {p1, p2}, LG/m;->B(I)V

    .line 26
    .line 27
    .line 28
    iget-object p2, p0, LE/S$d$a$a;->s:Lkotlin/jvm/functions/Function2;

    .line 29
    .line 30
    iget v0, p0, LE/S$d$a$a;->t:I

    .line 31
    .line 32
    shr-int/lit8 v0, v0, 0x15

    .line 33
    .line 34
    and-int/lit8 v0, v0, 0xe

    .line 35
    .line 36
    invoke-static {p2, p1, v0}, LE/S;->h(Lkotlin/jvm/functions/Function2;LG/m;I)V

    .line 37
    .line 38
    .line 39
    invoke-interface {p1}, LG/m;->V()V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_2
    iget-boolean p2, p0, LE/S$d$a$a;->u:Z

    .line 44
    .line 45
    if-eqz p2, :cond_3

    .line 46
    .line 47
    const p2, 0x38f13fb

    .line 48
    .line 49
    .line 50
    invoke-interface {p1, p2}, LG/m;->B(I)V

    .line 51
    .line 52
    .line 53
    iget-object p2, p0, LE/S$d$a$a;->s:Lkotlin/jvm/functions/Function2;

    .line 54
    .line 55
    iget-object v0, p0, LE/S$d$a$a;->r:Lkotlin/jvm/functions/Function2;

    .line 56
    .line 57
    iget v1, p0, LE/S$d$a$a;->t:I

    .line 58
    .line 59
    shr-int/lit8 v2, v1, 0x15

    .line 60
    .line 61
    and-int/lit8 v2, v2, 0xe

    .line 62
    .line 63
    and-int/lit8 v1, v1, 0x70

    .line 64
    .line 65
    or-int/2addr v1, v2

    .line 66
    invoke-static {p2, v0, p1, v1}, LE/S;->f(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LG/m;I)V

    .line 67
    .line 68
    .line 69
    invoke-interface {p1}, LG/m;->V()V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :cond_3
    const p2, 0x38f143e

    .line 74
    .line 75
    .line 76
    invoke-interface {p1, p2}, LG/m;->B(I)V

    .line 77
    .line 78
    .line 79
    iget-object p2, p0, LE/S$d$a$a;->s:Lkotlin/jvm/functions/Function2;

    .line 80
    .line 81
    iget-object v0, p0, LE/S$d$a$a;->r:Lkotlin/jvm/functions/Function2;

    .line 82
    .line 83
    iget v1, p0, LE/S$d$a$a;->t:I

    .line 84
    .line 85
    shr-int/lit8 v2, v1, 0x15

    .line 86
    .line 87
    and-int/lit8 v2, v2, 0xe

    .line 88
    .line 89
    and-int/lit8 v1, v1, 0x70

    .line 90
    .line 91
    or-int/2addr v1, v2

    .line 92
    invoke-static {p2, v0, p1, v1}, LE/S;->g(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LG/m;I)V

    .line 93
    .line 94
    .line 95
    invoke-interface {p1}, LG/m;->V()V

    .line 96
    .line 97
    .line 98
    return-void
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LG/m;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    invoke-virtual {p0, p1, p2}, LE/S$d$a$a;->a(LG/m;I)V

    .line 10
    .line 11
    .line 12
    sget-object p1, LMa/D;->a:LMa/D;

    .line 13
    .line 14
    return-object p1
.end method
