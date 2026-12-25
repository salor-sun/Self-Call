.class public final synthetic LG/S1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:Lq/P;


# direct methods
.method public synthetic constructor <init>(Lq/P;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LG/S1;->q:Lq/P;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LG/S1;->q:Lq/P;

    invoke-static {v0, p1}, LG/U1$a;->A(Lq/P;Ljava/lang/Object;)LMa/D;

    move-result-object p1

    return-object p1
.end method
