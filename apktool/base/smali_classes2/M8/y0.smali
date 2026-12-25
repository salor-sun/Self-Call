.class public final synthetic LM8/y0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:I

.field public final synthetic r:LM8/i0;

.field public final synthetic s:LM8/E;

.field public final synthetic t:Lcom/android/billingclient/api/a;


# direct methods
.method public synthetic constructor <init>(ILM8/i0;LM8/E;Lcom/android/billingclient/api/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LM8/y0;->q:I

    iput-object p2, p0, LM8/y0;->r:LM8/i0;

    iput-object p3, p0, LM8/y0;->s:LM8/E;

    iput-object p4, p0, LM8/y0;->t:Lcom/android/billingclient/api/a;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, LM8/y0;->q:I

    iget-object v1, p0, LM8/y0;->r:LM8/i0;

    iget-object v2, p0, LM8/y0;->s:LM8/E;

    iget-object v3, p0, LM8/y0;->t:Lcom/android/billingclient/api/a;

    check-cast p1, LN8/f;

    invoke-static {v0, v1, v2, v3, p1}, LM8/i0$w;->z(ILM8/i0;LM8/E;Lcom/android/billingclient/api/a;LN8/f;)LMa/D;

    move-result-object p1

    return-object p1
.end method
