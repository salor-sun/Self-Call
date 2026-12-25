.class final LE/q$c;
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
.field final synthetic r:J

.field final synthetic s:Lab/a;


# direct methods
.method constructor <init>(JLab/a;)V
    .locals 0

    .line 1
    iput-wide p1, p0, LE/q$c;->r:J

    .line 2
    .line 3
    iput-object p3, p0, LE/q$c;->s:Lab/a;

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
.method public final a(Lc0/f;)V
    .locals 14

    .line 1
    const-string v0, "$this$Canvas"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-wide v2, p0, LE/q$c;->r:J

    .line 7
    .line 8
    iget-object v0, p0, LE/q$c;->s:Lab/a;

    .line 9
    .line 10
    invoke-interface {v0}, Lab/a;->invoke()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Ljava/lang/Number;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 17
    .line 18
    .line 19
    move-result v8

    .line 20
    const/16 v12, 0x76

    .line 21
    .line 22
    const/4 v13, 0x0

    .line 23
    const-wide/16 v4, 0x0

    .line 24
    .line 25
    const-wide/16 v6, 0x0

    .line 26
    .line 27
    const/4 v9, 0x0

    .line 28
    const/4 v10, 0x0

    .line 29
    const/4 v11, 0x0

    .line 30
    move-object v1, p1

    .line 31
    invoke-static/range {v1 .. v13}, Lc0/f$b;->b(Lc0/f;JJJFLc0/g;La0/a0;IILjava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public bridge synthetic c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lc0/f;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE/q$c;->a(Lc0/f;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, LMa/D;->a:LMa/D;

    .line 7
    .line 8
    return-object p1
.end method
