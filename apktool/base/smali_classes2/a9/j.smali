.class public final La9/j;
.super La9/a;
.source "SourceFile"


# instance fields
.field private final g:Ljava/lang/String;

.field private final h:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, La9/a;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "vnd.android.cursor.item/website"

    .line 5
    .line 6
    iput-object v0, p0, La9/j;->g:Ljava/lang/String;

    .line 7
    .line 8
    const-string v0, "url"

    .line 9
    .line 10
    iput-object v0, p0, La9/j;->h:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public c()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, La9/j;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public f()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, La9/j;->h:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method protected m(Landroid/database/Cursor;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "cursor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, La9/a;->m(Landroid/database/Cursor;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string v0, "data2"

    .line 13
    .line 14
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    packed-switch p1, :pswitch_data_0

    .line 23
    .line 24
    .line 25
    const-string p1, "unknown"

    .line 26
    .line 27
    return-object p1

    .line 28
    :pswitch_0
    const-string p1, "other"

    .line 29
    .line 30
    return-object p1

    .line 31
    :pswitch_1
    const-string p1, "ftp"

    .line 32
    .line 33
    return-object p1

    .line 34
    :pswitch_2
    const-string p1, "work"

    .line 35
    .line 36
    return-object p1

    .line 37
    :pswitch_3
    const-string p1, "home"

    .line 38
    .line 39
    return-object p1

    .line 40
    :pswitch_4
    const-string p1, "profile"

    .line 41
    .line 42
    return-object p1

    .line 43
    :pswitch_5
    const-string p1, "blog"

    .line 44
    .line 45
    return-object p1

    .line 46
    :pswitch_6
    const-string p1, "homepage"

    .line 47
    .line 48
    return-object p1

    .line 49
    :cond_0
    return-object v0

    .line 50
    nop

    .line 51
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
