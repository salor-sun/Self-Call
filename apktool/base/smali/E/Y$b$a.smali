.class final LE/Y$b$a;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/Y$b;->t(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Lv/k;

.field final synthetic s:Lbb/A;


# direct methods
.method constructor <init>(Lv/k;Lbb/A;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE/Y$b$a;->r:Lv/k;

    .line 2
    .line 3
    iput-object p2, p0, LE/Y$b$a;->s:Lbb/A;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(Ls/b;)V
    .locals 3

    .line 1
    const-string v0, "$this$animateTo"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LE/Y$b$a;->r:Lv/k;

    .line 7
    .line 8
    invoke-virtual {p1}, Ls/b;->m()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Ljava/lang/Number;

    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    iget-object v2, p0, LE/Y$b$a;->s:Lbb/A;

    .line 19
    .line 20
    iget v2, v2, Lbb/A;->q:F

    .line 21
    .line 22
    sub-float/2addr v1, v2

    .line 23
    invoke-interface {v0, v1}, Lv/k;->a(F)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, LE/Y$b$a;->s:Lbb/A;

    .line 27
    .line 28
    invoke-virtual {p1}, Ls/b;->m()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Ljava/lang/Number;

    .line 33
    .line 34
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    iput p1, v0, Lbb/A;->q:F

    .line 39
    .line 40
    return-void
.end method

.method public bridge synthetic c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ls/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE/Y$b$a;->a(Ls/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, LMa/D;->a:LMa/D;

    .line 7
    .line 8
    return-object p1
.end method
