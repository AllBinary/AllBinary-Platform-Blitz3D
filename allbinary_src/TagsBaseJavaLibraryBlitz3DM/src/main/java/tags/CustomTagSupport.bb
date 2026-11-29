; jpackage tags
; jclass CustomTagSupport extends TagSupport
; jfield CustomTagSupport commonStrings tagStrings
Global CustomTagSupport__sinit% = 0
Function CustomTagSupport__clinit%()
    If (CustomTagSupport__sinit <> 0) Then
        Return 0
    EndIf
    CustomTagSupport__sinit = 1
    TagSupport__clinit()
    Return 0
    Return 0
End Function
Function CustomTagSupport__initFields%(this%)
    CustomTagSupport__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomTagSupport__uset_tagStrings(this, TagStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomTagSupport__init_0%(this%)
    TagSupport__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CustomTagSupport__initFields(this)
    Return 0
End Function
Function CustomTagSupport__new_0%()
    Local this%
    CustomTagSupport__clinit()
    this = jnew(jcid_CustomTagSupport, jsize_CustomTagSupport)
    CustomTagSupport__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

