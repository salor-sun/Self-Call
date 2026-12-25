.class public final synthetic Lg7/v;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lg7/M$b;


# instance fields
.field public final synthetic a:Lg7/M;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:LY6/o;


# direct methods
.method public synthetic constructor <init>(Lg7/M;Ljava/util/List;LY6/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lg7/v;->a:Lg7/M;

    iput-object p2, p0, Lg7/v;->b:Ljava/util/List;

    iput-object p3, p0, Lg7/v;->c:LY6/o;

    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lg7/v;->a:Lg7/M;

    iget-object v1, p0, Lg7/v;->b:Ljava/util/List;

    iget-object v2, p0, Lg7/v;->c:LY6/o;

    check-cast p1, Landroid/database/Cursor;

    invoke-static {v0, v1, v2, p1}, Lg7/M;->v0(Lg7/M;Ljava/util/List;LY6/o;Landroid/database/Cursor;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
