.class public final Lx3/U;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Ljava/util/List;

.field private final b:Lcom/android/billingclient/api/e;


# direct methods
.method public constructor <init>(Lcom/android/billingclient/api/e;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lx3/U;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p1, p0, Lx3/U;->b:Lcom/android/billingclient/api/e;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()Lcom/android/billingclient/api/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lx3/U;->b:Lcom/android/billingclient/api/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Ljava/util/List;
    .locals 1

    .line 1
    iget-object v0, p0, Lx3/U;->a:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method
