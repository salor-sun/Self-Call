.class final Ln8/j$d;
.super Ln8/j$b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ln8/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "d"
.end annotation


# instance fields
.field private final b:Lm8/i;


# direct methods
.method constructor <init>(Lm8/i;Ljava/util/Map;)V
    .locals 0

    .line 1
    invoke-direct {p0, p2}, Ln8/j$b;-><init>(Ljava/util/Map;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ln8/j$d;->b:Lm8/i;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method e()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Ln8/j$d;->b:Lm8/i;

    .line 2
    .line 3
    invoke-interface {v0}, Lm8/i;->a()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method f(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    return-object p1
.end method

.method g(Ljava/lang/Object;Ls8/a;Ln8/j$c;)V
    .locals 0

    .line 1
    invoke-virtual {p3, p2, p1}, Ln8/j$c;->b(Ls8/a;Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
