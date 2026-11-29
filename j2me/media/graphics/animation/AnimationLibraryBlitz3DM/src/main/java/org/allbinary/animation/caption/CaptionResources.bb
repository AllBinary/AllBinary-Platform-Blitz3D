; jpackage org.allbinary.animation.caption
; jclass CaptionResources extends Object
Global CaptionResources__sinit% = 0
Global CaptionResources__sv_RESOURCE% = 0
Function CaptionResources__sget_RESOURCE%()
    CaptionResources__clinit()
    Return CaptionResources__sv_RESOURCE
    Return 0
End Function
Function CaptionResources__sset_RESOURCE%(v%)
    CaptionResources__clinit()
    CaptionResources__sv_RESOURCE = v
    Return v
    Return 0
End Function
Function CaptionResources__clinit%()
    If (CaptionResources__sinit <> 0) Then
        Return 0
    EndIf
    CaptionResources__sinit = 1
    Object__clinit()
    CaptionResources__sv_RESOURCE = jr_str(jls_2508eea324133a93)
    Return 0
    Return 0
End Function
Function CaptionResources__initFields%(this%)
    Return 0
    Return 0
End Function
Function CaptionResources__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CaptionResources__initFields(this)
    Return 0
End Function
Function CaptionResources__new_0%()
    Local this%
    CaptionResources__clinit()
    this = jnew(jcid_CaptionResources, jsize_CaptionResources)
    CaptionResources__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_2508eea324133a93 "/character_message_bubbled_box.png"

