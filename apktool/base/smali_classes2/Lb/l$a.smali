.class final LLb/l$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LSb/j$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LLb/l;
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
    invoke-virtual {p0, p1}, LLb/l$a;->b(I)LLb/l;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b(I)LLb/l;
    .locals 0

    .line 1
    invoke-static {p1}, LLb/l;->a(I)LLb/l;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
