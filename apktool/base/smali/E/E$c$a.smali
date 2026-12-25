.class final LE/E$c$a;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/E$c;->a(LG/m;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Lkotlin/jvm/functions/Function2;

.field final synthetic s:I


# direct methods
.method constructor <init>(Lkotlin/jvm/functions/Function2;I)V
    .locals 0

    .line 1
    iput-object p1, p0, LE/E$c$a;->r:Lkotlin/jvm/functions/Function2;

    .line 2
    .line 3
    iput p2, p0, LE/E$c$a;->s:I

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    .line 7
    .line 8
    .line 9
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
    sget-object p2, LE/G;->a:LE/G;

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-virtual {p2, p1, v0}, LE/G;->c(LG/m;I)LE/b0;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {p2}, LE/b0;->b()Ly0/R0;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    new-instance v0, LE/E$c$a$a;

    .line 30
    .line 31
    iget-object v1, p0, LE/E$c$a;->r:Lkotlin/jvm/functions/Function2;

    .line 32
    .line 33
    iget v2, p0, LE/E$c$a;->s:I

    .line 34
    .line 35
    invoke-direct {v0, v1, v2}, LE/E$c$a$a;-><init>(Lkotlin/jvm/functions/Function2;I)V

    .line 36
    .line 37
    .line 38
    const v1, -0x30de8b1a

    .line 39
    .line 40
    .line 41
    const/4 v2, 0x1

    .line 42
    invoke-static {p1, v1, v2, v0}, LO/g;->b(LG/m;IZLjava/lang/Object;)LO/b;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    const/16 v1, 0x30

    .line 47
    .line 48
    invoke-static {p2, v0, p1, v1}, LE/Z;->a(Ly0/R0;Lkotlin/jvm/functions/Function2;LG/m;I)V

    .line 49
    .line 50
    .line 51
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
    invoke-virtual {p0, p1, p2}, LE/E$c$a;->a(LG/m;I)V

    .line 10
    .line 11
    .line 12
    sget-object p1, LMa/D;->a:LMa/D;

    .line 13
    .line 14
    return-object p1
.end method
