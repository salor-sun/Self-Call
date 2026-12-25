.class public final synthetic LM8/r0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:I

.field public final synthetic r:Ljava/lang/Integer;

.field public final synthetic s:Lcom/android/billingclient/api/a;

.field public final synthetic t:LM8/i;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Integer;Lcom/android/billingclient/api/a;LM8/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LM8/r0;->q:I

    iput-object p2, p0, LM8/r0;->r:Ljava/lang/Integer;

    iput-object p3, p0, LM8/r0;->s:Lcom/android/billingclient/api/a;

    iput-object p4, p0, LM8/r0;->t:LM8/i;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, LM8/r0;->q:I

    iget-object v1, p0, LM8/r0;->r:Ljava/lang/Integer;

    iget-object v2, p0, LM8/r0;->s:Lcom/android/billingclient/api/a;

    iget-object v3, p0, LM8/r0;->t:LM8/i;

    check-cast p1, LN8/f;

    invoke-static {v0, v1, v2, v3, p1}, LM8/i0$o;->z(ILjava/lang/Integer;Lcom/android/billingclient/api/a;LM8/i;LN8/f;)LMa/D;

    move-result-object p1

    return-object p1
.end method
