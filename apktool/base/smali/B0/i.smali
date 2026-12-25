.class public final synthetic LB0/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:LB0/k;


# direct methods
.method public synthetic constructor <init>(LB0/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LB0/i;->q:LB0/k;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LB0/i;->q:LB0/k;

    check-cast p1, LB0/E;

    invoke-static {v0, p1}, LB0/k;->d(LB0/k;LB0/E;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
