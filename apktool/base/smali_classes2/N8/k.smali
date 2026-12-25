.class public final synthetic LN8/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:LN8/m;

.field public final synthetic r:Lab/a;


# direct methods
.method public synthetic constructor <init>(LN8/m;Lab/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LN8/k;->q:LN8/m;

    iput-object p2, p0, LN8/k;->r:Lab/a;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LN8/k;->q:LN8/m;

    iget-object v1, p0, LN8/k;->r:Lab/a;

    check-cast p1, Ljava/lang/Throwable;

    invoke-static {v0, v1, p1}, LN8/m;->b(LN8/m;Lab/a;Ljava/lang/Throwable;)LMa/D;

    move-result-object p1

    return-object p1
.end method
