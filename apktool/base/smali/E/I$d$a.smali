.class final LE/I$d$a;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/I$d;->a(Landroidx/compose/ui/e;LG/m;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic A:LE/K;

.field final synthetic r:Z

.field final synthetic s:I

.field final synthetic t:Lkotlin/jvm/functions/Function2;

.field final synthetic u:Lab/o;

.field final synthetic v:Lkotlin/jvm/functions/Function2;

.field final synthetic w:Lkotlin/jvm/functions/Function2;

.field final synthetic x:I

.field final synthetic y:I

.field final synthetic z:Lab/o;


# direct methods
.method constructor <init>(ZILkotlin/jvm/functions/Function2;Lab/o;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IILab/o;LE/K;)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LE/I$d$a;->r:Z

    .line 2
    .line 3
    iput p2, p0, LE/I$d$a;->s:I

    .line 4
    .line 5
    iput-object p3, p0, LE/I$d$a;->t:Lkotlin/jvm/functions/Function2;

    .line 6
    .line 7
    iput-object p4, p0, LE/I$d$a;->u:Lab/o;

    .line 8
    .line 9
    iput-object p5, p0, LE/I$d$a;->v:Lkotlin/jvm/functions/Function2;

    .line 10
    .line 11
    iput-object p6, p0, LE/I$d$a;->w:Lkotlin/jvm/functions/Function2;

    .line 12
    .line 13
    iput p7, p0, LE/I$d$a;->x:I

    .line 14
    .line 15
    iput p8, p0, LE/I$d$a;->y:I

    .line 16
    .line 17
    iput-object p9, p0, LE/I$d$a;->z:Lab/o;

    .line 18
    .line 19
    iput-object p10, p0, LE/I$d$a;->A:LE/K;

    .line 20
    .line 21
    const/4 p1, 0x2

    .line 22
    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    .line 23
    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final a(LG/m;I)V
    .locals 9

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
    iget-boolean v0, p0, LE/I$d$a;->r:Z

    .line 19
    .line 20
    iget v1, p0, LE/I$d$a;->s:I

    .line 21
    .line 22
    iget-object v2, p0, LE/I$d$a;->t:Lkotlin/jvm/functions/Function2;

    .line 23
    .line 24
    iget-object v3, p0, LE/I$d$a;->u:Lab/o;

    .line 25
    .line 26
    new-instance p2, LE/I$d$a$a;

    .line 27
    .line 28
    iget-object v4, p0, LE/I$d$a;->z:Lab/o;

    .line 29
    .line 30
    iget-object v5, p0, LE/I$d$a;->A:LE/K;

    .line 31
    .line 32
    iget v6, p0, LE/I$d$a;->x:I

    .line 33
    .line 34
    invoke-direct {p2, v4, v5, v6}, LE/I$d$a$a;-><init>(Lab/o;LE/K;I)V

    .line 35
    .line 36
    .line 37
    const v4, -0x30deb9a3

    .line 38
    .line 39
    .line 40
    const/4 v5, 0x1

    .line 41
    invoke-static {p1, v4, v5, p2}, LO/g;->b(LG/m;IZLjava/lang/Object;)LO/b;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    iget-object v5, p0, LE/I$d$a;->v:Lkotlin/jvm/functions/Function2;

    .line 46
    .line 47
    iget-object v6, p0, LE/I$d$a;->w:Lkotlin/jvm/functions/Function2;

    .line 48
    .line 49
    iget p2, p0, LE/I$d$a;->x:I

    .line 50
    .line 51
    shr-int/lit8 v7, p2, 0x15

    .line 52
    .line 53
    and-int/lit8 v7, v7, 0xe

    .line 54
    .line 55
    or-int/lit16 v7, v7, 0x6000

    .line 56
    .line 57
    shr-int/lit8 v8, p2, 0xf

    .line 58
    .line 59
    and-int/lit8 v8, v8, 0x70

    .line 60
    .line 61
    or-int/2addr v7, v8

    .line 62
    and-int/lit16 v8, p2, 0x380

    .line 63
    .line 64
    or-int/2addr v7, v8

    .line 65
    iget v8, p0, LE/I$d$a;->y:I

    .line 66
    .line 67
    shr-int/lit8 v8, v8, 0xc

    .line 68
    .line 69
    and-int/lit16 v8, v8, 0x1c00

    .line 70
    .line 71
    or-int/2addr v7, v8

    .line 72
    const/high16 v8, 0x70000

    .line 73
    .line 74
    and-int/2addr v8, p2

    .line 75
    or-int/2addr v7, v8

    .line 76
    shl-int/lit8 p2, p2, 0x9

    .line 77
    .line 78
    const/high16 v8, 0x380000

    .line 79
    .line 80
    and-int/2addr p2, v8

    .line 81
    or-int v8, v7, p2

    .line 82
    .line 83
    move-object v7, p1

    .line 84
    invoke-static/range {v0 .. v8}, LE/I;->c(ZILkotlin/jvm/functions/Function2;Lab/o;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LG/m;I)V

    .line 85
    .line 86
    .line 87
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
    invoke-virtual {p0, p1, p2}, LE/I$d$a;->a(LG/m;I)V

    .line 10
    .line 11
    .line 12
    sget-object p1, LMa/D;->a:LMa/D;

    .line 13
    .line 14
    return-object p1
.end method
