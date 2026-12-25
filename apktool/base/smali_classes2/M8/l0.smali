.class public final synthetic LM8/l0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:Ljava/lang/reflect/Method;

.field public final synthetic r:Lcom/android/billingclient/api/a;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/reflect/Method;Lcom/android/billingclient/api/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM8/l0;->q:Ljava/lang/reflect/Method;

    iput-object p2, p0, LM8/l0;->r:Lcom/android/billingclient/api/a;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LM8/l0;->q:Ljava/lang/reflect/Method;

    iget-object v1, p0, LM8/l0;->r:Lcom/android/billingclient/api/a;

    check-cast p1, LN8/f;

    invoke-static {v0, v1, p1}, LM8/i0$k;->A(Ljava/lang/reflect/Method;Lcom/android/billingclient/api/a;LN8/f;)LMa/D;

    move-result-object p1

    return-object p1
.end method
