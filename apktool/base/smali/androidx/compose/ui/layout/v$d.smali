.class final Landroidx/compose/ui/layout/v$d;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/layout/v;->b(Landroidx/compose/ui/layout/w;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;LG/m;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Landroidx/compose/ui/layout/w;

.field final synthetic s:Landroidx/compose/ui/e;

.field final synthetic t:Lkotlin/jvm/functions/Function2;

.field final synthetic u:I

.field final synthetic v:I


# direct methods
.method constructor <init>(Landroidx/compose/ui/layout/w;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;II)V
    .locals 0

    iput-object p1, p0, Landroidx/compose/ui/layout/v$d;->r:Landroidx/compose/ui/layout/w;

    iput-object p2, p0, Landroidx/compose/ui/layout/v$d;->s:Landroidx/compose/ui/e;

    iput-object p3, p0, Landroidx/compose/ui/layout/v$d;->t:Lkotlin/jvm/functions/Function2;

    iput p4, p0, Landroidx/compose/ui/layout/v$d;->u:I

    iput p5, p0, Landroidx/compose/ui/layout/v$d;->v:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(LG/m;I)V
    .locals 6

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/v$d;->r:Landroidx/compose/ui/layout/w;

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/compose/ui/layout/v$d;->s:Landroidx/compose/ui/e;

    .line 4
    .line 5
    iget-object v2, p0, Landroidx/compose/ui/layout/v$d;->t:Lkotlin/jvm/functions/Function2;

    .line 6
    .line 7
    iget p2, p0, Landroidx/compose/ui/layout/v$d;->u:I

    .line 8
    .line 9
    or-int/lit8 p2, p2, 0x1

    .line 10
    .line 11
    invoke-static {p2}, LG/b1;->a(I)I

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    iget v5, p0, Landroidx/compose/ui/layout/v$d;->v:I

    .line 16
    .line 17
    move-object v3, p1

    .line 18
    invoke-static/range {v0 .. v5}, Landroidx/compose/ui/layout/v;->b(Landroidx/compose/ui/layout/w;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;LG/m;II)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LG/m;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/layout/v$d;->a(LG/m;I)V

    sget-object p1, LMa/D;->a:LMa/D;

    return-object p1
.end method
