.class final LE/I$f;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/I;->b(ZILkotlin/jvm/functions/Function2;Lab/o;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LG/m;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Z

.field final synthetic s:I

.field final synthetic t:Lkotlin/jvm/functions/Function2;

.field final synthetic u:Lab/o;

.field final synthetic v:Lkotlin/jvm/functions/Function2;

.field final synthetic w:Lkotlin/jvm/functions/Function2;

.field final synthetic x:Lkotlin/jvm/functions/Function2;

.field final synthetic y:I


# direct methods
.method constructor <init>(ZILkotlin/jvm/functions/Function2;Lab/o;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;I)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LE/I$f;->r:Z

    .line 2
    .line 3
    iput p2, p0, LE/I$f;->s:I

    .line 4
    .line 5
    iput-object p3, p0, LE/I$f;->t:Lkotlin/jvm/functions/Function2;

    .line 6
    .line 7
    iput-object p4, p0, LE/I$f;->u:Lab/o;

    .line 8
    .line 9
    iput-object p5, p0, LE/I$f;->v:Lkotlin/jvm/functions/Function2;

    .line 10
    .line 11
    iput-object p6, p0, LE/I$f;->w:Lkotlin/jvm/functions/Function2;

    .line 12
    .line 13
    iput-object p7, p0, LE/I$f;->x:Lkotlin/jvm/functions/Function2;

    .line 14
    .line 15
    iput p8, p0, LE/I$f;->y:I

    .line 16
    .line 17
    const/4 p1, 0x2

    .line 18
    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final a(LG/m;I)V
    .locals 9

    .line 1
    iget-boolean v0, p0, LE/I$f;->r:Z

    .line 2
    .line 3
    iget v1, p0, LE/I$f;->s:I

    .line 4
    .line 5
    iget-object v2, p0, LE/I$f;->t:Lkotlin/jvm/functions/Function2;

    .line 6
    .line 7
    iget-object v3, p0, LE/I$f;->u:Lab/o;

    .line 8
    .line 9
    iget-object v4, p0, LE/I$f;->v:Lkotlin/jvm/functions/Function2;

    .line 10
    .line 11
    iget-object v5, p0, LE/I$f;->w:Lkotlin/jvm/functions/Function2;

    .line 12
    .line 13
    iget-object v6, p0, LE/I$f;->x:Lkotlin/jvm/functions/Function2;

    .line 14
    .line 15
    iget p2, p0, LE/I$f;->y:I

    .line 16
    .line 17
    or-int/lit8 v8, p2, 0x1

    .line 18
    .line 19
    move-object v7, p1

    .line 20
    invoke-static/range {v0 .. v8}, LE/I;->c(ZILkotlin/jvm/functions/Function2;Lab/o;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LG/m;I)V

    .line 21
    .line 22
    .line 23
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
    invoke-virtual {p0, p1, p2}, LE/I$f;->a(LG/m;I)V

    .line 10
    .line 11
    .line 12
    sget-object p1, LMa/D;->a:LMa/D;

    .line 13
    .line 14
    return-object p1
.end method
