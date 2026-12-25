.class public final synthetic LM8/K0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:I

.field public final synthetic r:LM8/k;

.field public final synthetic s:Lcom/android/billingclient/api/a;

.field public final synthetic t:Landroid/app/Activity;

.field public final synthetic u:LM8/i0;


# direct methods
.method public synthetic constructor <init>(ILM8/k;Lcom/android/billingclient/api/a;Landroid/app/Activity;LM8/i0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LM8/K0;->q:I

    iput-object p2, p0, LM8/K0;->r:LM8/k;

    iput-object p3, p0, LM8/K0;->s:Lcom/android/billingclient/api/a;

    iput-object p4, p0, LM8/K0;->t:Landroid/app/Activity;

    iput-object p5, p0, LM8/K0;->u:LM8/i0;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget v0, p0, LM8/K0;->q:I

    iget-object v1, p0, LM8/K0;->r:LM8/k;

    iget-object v2, p0, LM8/K0;->s:Lcom/android/billingclient/api/a;

    iget-object v3, p0, LM8/K0;->t:Landroid/app/Activity;

    iget-object v4, p0, LM8/K0;->u:LM8/i0;

    move-object v5, p1

    check-cast v5, LN8/f;

    invoke-static/range {v0 .. v5}, LM8/i0$S;->z(ILM8/k;Lcom/android/billingclient/api/a;Landroid/app/Activity;LM8/i0;LN8/f;)LMa/D;

    move-result-object p1

    return-object p1
.end method
