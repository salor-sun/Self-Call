.class final LM8/i0$P$a$b$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM8/i0$P$a$b;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic q:Lcom/android/billingclient/api/a;

.field final synthetic r:Landroid/app/Activity;

.field final synthetic s:Lcom/android/billingclient/api/d;


# direct methods
.method constructor <init>(Lcom/android/billingclient/api/a;Landroid/app/Activity;Lcom/android/billingclient/api/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM8/i0$P$a$b$b;->q:Lcom/android/billingclient/api/a;

    .line 2
    .line 3
    iput-object p2, p0, LM8/i0$P$a$b$b;->r:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p3, p0, LM8/i0$P$a$b$b;->s:Lcom/android/billingclient/api/d;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a()Lcom/android/billingclient/api/e;
    .locals 3

    .line 1
    iget-object v0, p0, LM8/i0$P$a$b$b;->q:Lcom/android/billingclient/api/a;

    .line 2
    .line 3
    iget-object v1, p0, LM8/i0$P$a$b$b;->r:Landroid/app/Activity;

    .line 4
    .line 5
    iget-object v2, p0, LM8/i0$P$a$b$b;->s:Lcom/android/billingclient/api/d;

    .line 6
    .line 7
    invoke-virtual {v0, v1, v2}, Lcom/android/billingclient/api/a;->f(Landroid/app/Activity;Lcom/android/billingclient/api/d;)Lcom/android/billingclient/api/e;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "launchBillingFlow(...)"

    .line 12
    .line 13
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LM8/i0$P$a$b$b;->a()Lcom/android/billingclient/api/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
