.class public final synthetic LG/t;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic q:LG/p1;

.field public final synthetic r:LG/D1;


# direct methods
.method public synthetic constructor <init>(LG/p1;LG/D1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LG/t;->q:LG/p1;

    iput-object p2, p0, LG/t;->r:LG/D1;

    return-void
.end method


# virtual methods
.method public final w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LG/t;->q:LG/p1;

    iget-object v1, p0, LG/t;->r:LG/D1;

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-static {v0, v1, p1, p2}, LG/w;->b(LG/p1;LG/D1;ILjava/lang/Object;)LMa/D;

    move-result-object p1

    return-object p1
.end method
