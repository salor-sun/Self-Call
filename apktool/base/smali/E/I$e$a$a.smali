.class final LE/I$e$a$a;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/I$e$a;->a(Landroidx/compose/ui/layout/m$a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Lm0/z;

.field final synthetic s:I

.field final synthetic t:Lab/o;

.field final synthetic u:I


# direct methods
.method constructor <init>(Lm0/z;ILab/o;I)V
    .locals 0

    .line 1
    iput-object p1, p0, LE/I$e$a$a;->r:Lm0/z;

    .line 2
    .line 3
    iput p2, p0, LE/I$e$a$a;->s:I

    .line 4
    .line 5
    iput-object p3, p0, LE/I$e$a$a;->t:Lab/o;

    .line 6
    .line 7
    iput p4, p0, LE/I$e$a$a;->u:I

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
    .locals 7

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
    iget-object p2, p0, LE/I$e$a$a;->r:Lm0/z;

    .line 19
    .line 20
    iget v0, p0, LE/I$e$a$a;->s:I

    .line 21
    .line 22
    invoke-interface {p2, v0}, LK0/d;->L0(I)F

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    const/4 v5, 0x7

    .line 27
    const/4 v6, 0x0

    .line 28
    const/4 v1, 0x0

    .line 29
    const/4 v2, 0x0

    .line 30
    const/4 v3, 0x0

    .line 31
    invoke-static/range {v1 .. v6}, Landroidx/compose/foundation/layout/h;->e(FFFFILjava/lang/Object;)Ly/D;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    iget-object v0, p0, LE/I$e$a$a;->t:Lab/o;

    .line 36
    .line 37
    iget v1, p0, LE/I$e$a$a;->u:I

    .line 38
    .line 39
    shr-int/lit8 v1, v1, 0x6

    .line 40
    .line 41
    and-int/lit8 v1, v1, 0x70

    .line 42
    .line 43
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-interface {v0, p2, p1, v1}, Lab/o;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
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
    invoke-virtual {p0, p1, p2}, LE/I$e$a$a;->a(LG/m;I)V

    .line 10
    .line 11
    .line 12
    sget-object p1, LMa/D;->a:LMa/D;

    .line 13
    .line 14
    return-object p1
.end method
