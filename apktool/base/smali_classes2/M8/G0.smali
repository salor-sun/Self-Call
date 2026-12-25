.class public final synthetic LM8/G0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:I

.field public final synthetic r:I

.field public final synthetic s:I

.field public final synthetic t:LM8/O;

.field public final synthetic u:Lcom/android/billingclient/api/a;

.field public final synthetic v:Landroid/app/Activity;

.field public final synthetic w:LM8/i0;


# direct methods
.method public synthetic constructor <init>(IIILM8/O;Lcom/android/billingclient/api/a;Landroid/app/Activity;LM8/i0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LM8/G0;->q:I

    iput p2, p0, LM8/G0;->r:I

    iput p3, p0, LM8/G0;->s:I

    iput-object p4, p0, LM8/G0;->t:LM8/O;

    iput-object p5, p0, LM8/G0;->u:Lcom/android/billingclient/api/a;

    iput-object p6, p0, LM8/G0;->v:Landroid/app/Activity;

    iput-object p7, p0, LM8/G0;->w:LM8/i0;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    iget v0, p0, LM8/G0;->q:I

    iget v1, p0, LM8/G0;->r:I

    iget v2, p0, LM8/G0;->s:I

    iget-object v3, p0, LM8/G0;->t:LM8/O;

    iget-object v4, p0, LM8/G0;->u:Lcom/android/billingclient/api/a;

    iget-object v5, p0, LM8/G0;->v:Landroid/app/Activity;

    iget-object v6, p0, LM8/G0;->w:LM8/i0;

    move-object v7, p1

    check-cast v7, LN8/f;

    invoke-static/range {v0 .. v7}, LM8/i0$B;->A(IIILM8/O;Lcom/android/billingclient/api/a;Landroid/app/Activity;LM8/i0;LN8/f;)LMa/D;

    move-result-object p1

    return-object p1
.end method
