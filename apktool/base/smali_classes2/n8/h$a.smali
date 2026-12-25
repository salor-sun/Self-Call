.class Ln8/h$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lk8/r;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ln8/h;->f(Lk8/p;)Lk8/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic q:Ln8/h;


# direct methods
.method constructor <init>(Ln8/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ln8/h$a;->q:Ln8/h;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public c(Lk8/d;Lr8/a;)Lk8/q;
    .locals 0

    .line 1
    invoke-virtual {p2}, Lr8/a;->c()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-class p2, Ljava/lang/Number;

    .line 6
    .line 7
    if-ne p1, p2, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Ln8/h$a;->q:Ln8/h;

    .line 10
    .line 11
    return-object p1

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    return-object p1
.end method
