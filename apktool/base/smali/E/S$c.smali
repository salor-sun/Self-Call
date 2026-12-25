.class final LE/S$c;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/S;->b(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LG/m;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Lkotlin/jvm/functions/Function2;

.field final synthetic s:Lkotlin/jvm/functions/Function2;

.field final synthetic t:I


# direct methods
.method constructor <init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;I)V
    .locals 0

    .line 1
    iput-object p1, p0, LE/S$c;->r:Lkotlin/jvm/functions/Function2;

    .line 2
    .line 3
    iput-object p2, p0, LE/S$c;->s:Lkotlin/jvm/functions/Function2;

    .line 4
    .line 5
    iput p3, p0, LE/S$c;->t:I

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
    .locals 2

    .line 1
    iget-object p2, p0, LE/S$c;->r:Lkotlin/jvm/functions/Function2;

    .line 2
    .line 3
    iget-object v0, p0, LE/S$c;->s:Lkotlin/jvm/functions/Function2;

    .line 4
    .line 5
    iget v1, p0, LE/S$c;->t:I

    .line 6
    .line 7
    or-int/lit8 v1, v1, 0x1

    .line 8
    .line 9
    invoke-static {p2, v0, p1, v1}, LE/S;->g(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LG/m;I)V

    .line 10
    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, LE/S$c;->a(LG/m;I)V

    .line 10
    .line 11
    .line 12
    sget-object p1, LMa/D;->a:LMa/D;

    .line 13
    .line 14
    return-object p1
.end method
