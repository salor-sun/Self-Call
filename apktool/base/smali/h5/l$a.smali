.class Lh5/l$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh5/D;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lh5/l;->a(Lj4/n;Lm4/d;Lh5/x$a;ZZLh5/n$b;)Lh5/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lh5/l;


# direct methods
.method constructor <init>(Lh5/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lh5/l$a;->a:Lh5/l;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lo5/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lh5/l$a;->b(Lo5/e;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public b(Lo5/e;)I
    .locals 0

    .line 1
    invoke-interface {p1}, Lo5/e;->k()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method
