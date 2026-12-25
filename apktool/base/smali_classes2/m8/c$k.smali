.class Lm8/c$k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lm8/i;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm8/c;->f(Ljava/lang/Class;)Lm8/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Ljava/lang/String;

.field final synthetic b:Lm8/c;


# direct methods
.method constructor <init>(Lm8/c;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm8/c$k;->b:Lm8/c;

    .line 2
    .line 3
    iput-object p2, p0, Lm8/c$k;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, Lk8/g;

    .line 2
    .line 3
    iget-object v1, p0, Lm8/c$k;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lk8/g;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method
