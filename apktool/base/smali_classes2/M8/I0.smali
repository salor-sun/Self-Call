.class public final synthetic LM8/I0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:Ljava/lang/reflect/Method;

.field public final synthetic r:Lcom/android/billingclient/api/a;

.field public final synthetic s:Landroid/app/Activity;

.field public final synthetic t:LM8/i0;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/reflect/Method;Lcom/android/billingclient/api/a;Landroid/app/Activity;LM8/i0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM8/I0;->q:Ljava/lang/reflect/Method;

    iput-object p2, p0, LM8/I0;->r:Lcom/android/billingclient/api/a;

    iput-object p3, p0, LM8/I0;->s:Landroid/app/Activity;

    iput-object p4, p0, LM8/I0;->t:LM8/i0;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, LM8/I0;->q:Ljava/lang/reflect/Method;

    iget-object v1, p0, LM8/I0;->r:Lcom/android/billingclient/api/a;

    iget-object v2, p0, LM8/I0;->s:Landroid/app/Activity;

    iget-object v3, p0, LM8/I0;->t:LM8/i0;

    check-cast p1, LN8/f;

    invoke-static {v0, v1, v2, v3, p1}, LM8/i0$R;->A(Ljava/lang/reflect/Method;Lcom/android/billingclient/api/a;Landroid/app/Activity;LM8/i0;LN8/f;)LMa/D;

    move-result-object p1

    return-object p1
.end method
