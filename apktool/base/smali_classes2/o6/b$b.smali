.class public final Lo6/b$b;
.super Leb/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo6/b;->m(Ljava/lang/Object;)Leb/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic b:Lo6/b;


# direct methods
.method constructor <init>(Ljava/lang/Object;Lo6/b;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lo6/b$b;->b:Lo6/b;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Leb/b;-><init>(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method protected c(Lib/k;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    .line 1
    const-string v0, "property"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p2, p3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    iget-object p1, p0, Lo6/b$b;->b:Lo6/b;

    .line 13
    .line 14
    const/4 p2, 0x1

    .line 15
    invoke-static {p1, p2}, Lo6/b;->a(Lo6/b;Z)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lo6/b$b;->b:Lo6/b;

    .line 19
    .line 20
    invoke-virtual {p1}, Lo6/b;->invalidateSelf()V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method
