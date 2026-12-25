.class public final synthetic LM8/v0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:Lcom/android/billingclient/api/a;

.field public final synthetic r:Lx3/b;


# direct methods
.method public synthetic constructor <init>(Lcom/android/billingclient/api/a;Lx3/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM8/v0;->q:Lcom/android/billingclient/api/a;

    iput-object p2, p0, LM8/v0;->r:Lx3/b;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LM8/v0;->q:Lcom/android/billingclient/api/a;

    iget-object v1, p0, LM8/v0;->r:Lx3/b;

    check-cast p1, LN8/f;

    invoke-static {v0, v1, p1}, LM8/i0$t$a;->C(Lcom/android/billingclient/api/a;Lx3/b;LN8/f;)LMa/D;

    move-result-object p1

    return-object p1
.end method
