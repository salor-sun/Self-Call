.class public final synthetic Lg7/L;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lg7/M$b;


# instance fields
.field public final synthetic a:Lg7/M;

.field public final synthetic b:LY6/i;

.field public final synthetic c:LY6/o;


# direct methods
.method public synthetic constructor <init>(Lg7/M;LY6/i;LY6/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lg7/L;->a:Lg7/M;

    iput-object p2, p0, Lg7/L;->b:LY6/i;

    iput-object p3, p0, Lg7/L;->c:LY6/o;

    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lg7/L;->a:Lg7/M;

    iget-object v1, p0, Lg7/L;->b:LY6/i;

    iget-object v2, p0, Lg7/L;->c:LY6/o;

    check-cast p1, Landroid/database/sqlite/SQLiteDatabase;

    invoke-static {v0, v1, v2, p1}, Lg7/M;->W(Lg7/M;LY6/i;LY6/o;Landroid/database/sqlite/SQLiteDatabase;)Ljava/lang/Long;

    move-result-object p1

    return-object p1
.end method
