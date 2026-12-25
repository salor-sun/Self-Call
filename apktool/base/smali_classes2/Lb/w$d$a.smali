.class final LLb/w$d$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LSb/j$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LLb/w$d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic a(I)LSb/j$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LLb/w$d$a;->b(I)LLb/w$d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b(I)LLb/w$d;
    .locals 0

    .line 1
    invoke-static {p1}, LLb/w$d;->a(I)LLb/w$d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
