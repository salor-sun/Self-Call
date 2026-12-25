.class public final synthetic LG/h1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:LG/j1;

.field public final synthetic r:Ljava/lang/Throwable;


# direct methods
.method public synthetic constructor <init>(LG/j1;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LG/h1;->q:LG/j1;

    iput-object p2, p0, LG/h1;->r:Ljava/lang/Throwable;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LG/h1;->q:LG/j1;

    iget-object v1, p0, LG/h1;->r:Ljava/lang/Throwable;

    check-cast p1, Ljava/lang/Throwable;

    invoke-static {v0, v1, p1}, LG/j1;->y(LG/j1;Ljava/lang/Throwable;Ljava/lang/Throwable;)LMa/D;

    move-result-object p1

    return-object p1
.end method
