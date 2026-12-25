.class public final synthetic LM8/e0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:Lcom/android/billingclient/api/a;

.field public final synthetic r:Lkotlin/jvm/functions/Function1;

.field public final synthetic s:Z


# direct methods
.method public synthetic constructor <init>(Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM8/e0;->q:Lcom/android/billingclient/api/a;

    iput-object p2, p0, LM8/e0;->r:Lkotlin/jvm/functions/Function1;

    iput-boolean p3, p0, LM8/e0;->s:Z

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LM8/e0;->q:Lcom/android/billingclient/api/a;

    iget-object v1, p0, LM8/e0;->r:Lkotlin/jvm/functions/Function1;

    iget-boolean v2, p0, LM8/e0;->s:Z

    check-cast p1, LM8/i0$f;

    invoke-static {v0, v1, v2, p1}, LM8/i0;->t(Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;ZLM8/i0$f;)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method
