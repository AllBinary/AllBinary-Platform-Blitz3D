; jpackage org.allbinary.game.displayable.canvas
; jclass TitleResource extends Object
Global TitleResource__sinit% = 0
Global TitleResource__sv_RESOURCE_TITLE% = 0
Function TitleResource__sget_RESOURCE_TITLE%()
    TitleResource__clinit()
    Return TitleResource__sv_RESOURCE_TITLE
    Return 0
End Function
Function TitleResource__sset_RESOURCE_TITLE%(v%)
    TitleResource__clinit()
    TitleResource__sv_RESOURCE_TITLE = v
    Return v
    Return 0
End Function
Function TitleResource__clinit%()
    If (TitleResource__sinit <> 0) Then
        Return 0
    EndIf
    TitleResource__sinit = 1
    Object__clinit()
    TitleResource__sv_RESOURCE_TITLE = jr_str(jls_437c5d733b3354d7)
    Return 0
    Return 0
End Function
Function TitleResource__initFields%(this%)
    Return 0
    Return 0
End Function
Function TitleResource__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TitleResource__initFields(this)
    Return 0
End Function
Function TitleResource__new_0%()
    Local this%
    TitleResource__clinit()
    this = jnew(jcid_TitleResource, jsize_TitleResource)
    TitleResource__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_437c5d733b3354d7 "/title_sprite_100_by_100.png"

