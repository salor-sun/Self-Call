.class final LE/E$c;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/E;->b(Lab/a;Landroidx/compose/ui/e;Lw/k;La0/x0;JJLE/D;Lkotlin/jvm/functions/Function2;LG/m;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:J

.field final synthetic s:Lkotlin/jvm/functions/Function2;

.field final synthetic t:I


# direct methods
.method constructor <init>(JLkotlin/jvm/functions/Function2;I)V
    .locals 0

    .line 1
    iput-wide p1, p0, LE/E$c;->r:J

    .line 2
    .line 3
    iput-object p3, p0, LE/E$c;->s:Lkotlin/jvm/functions/Function2;

    .line 4
    .line 5
    iput p4, p0, LE/E$c;->t:I

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    .line 9
    .line 10
    .line 11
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
    invoke-static {}, LE/j;->a()LG/W0;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    iget-wide v0, p0, LE/E$c;->r:J

    .line 23
    .line 24
    invoke-static {v0, v1}, La0/Z;->n(J)F

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {p2, v0}, LG/W0;->d(Ljava/lang/Object;)LG/X0;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    filled-new-array {p2}, [LG/X0;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    new-instance v0, LE/E$c$a;

    .line 41
    .line 42
    iget-object v1, p0, LE/E$c;->s:Lkotlin/jvm/functions/Function2;

    .line 43
    .line 44
    iget v2, p0, LE/E$c;->t:I

    .line 45
    .line 46
    invoke-direct {v0, v1, v2}, LE/E$c$a;-><init>(Lkotlin/jvm/functions/Function2;I)V

    .line 47
    .line 48
    .line 49
    const v1, -0x30de8b5a

    .line 50
    .line 51
    .line 52
    const/4 v2, 0x1

    .line 53
    invoke-static {p1, v1, v2, v0}, LO/g;->b(LG/m;IZLjava/lang/Object;)LO/b;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    const/16 v1, 0x38

    .line 58
    .line 59
    invoke-static {p2, v0, p1, v1}, LG/H;->d([LG/X0;Lkotlin/jvm/functions/Function2;LG/m;I)V

    .line 60
    .line 61
    .line 62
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
    invoke-virtual {p0, p1, p2}, LE/E$c;->a(LG/m;I)V

    .line 10
    .line 11
    .line 12
    sget-object p1, LMa/D;->a:LMa/D;

    .line 13
    .line 14
    return-object p1
.end method
