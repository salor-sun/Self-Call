.class final LE/q$f;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/q;->b(ZLab/a;Lab/a;JLG/m;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Ljava/lang/String;

.field final synthetic s:Lab/a;


# direct methods
.method constructor <init>(Ljava/lang/String;Lab/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE/q$f;->r:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, LE/q$f;->s:Lab/a;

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
.method public final a(Lv0/C;)V
    .locals 3

    .line 1
    const-string v0, "$this$semantics"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LE/q$f;->r:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {p1, v0}, Lv0/A;->m(Lv0/C;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, LE/q$f$a;

    .line 12
    .line 13
    iget-object v1, p0, LE/q$f;->s:Lab/a;

    .line 14
    .line 15
    invoke-direct {v0, v1}, LE/q$f$a;-><init>(Lab/a;)V

    .line 16
    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-static {p1, v2, v0, v1, v2}, Lv0/A;->i(Lv0/C;Ljava/lang/String;Lab/a;ILjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public bridge synthetic c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lv0/C;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE/q$f;->a(Lv0/C;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, LMa/D;->a:LMa/D;

    .line 7
    .line 8
    return-object p1
.end method
