.class public final synthetic LG/f1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:LG/j1;


# direct methods
.method public synthetic constructor <init>(LG/j1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LG/f1;->q:LG/j1;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LG/f1;->q:LG/j1;

    check-cast p1, Ljava/lang/Throwable;

    invoke-static {v0, p1}, LG/j1;->B(LG/j1;Ljava/lang/Throwable;)LMa/D;

    move-result-object p1

    return-object p1
.end method
