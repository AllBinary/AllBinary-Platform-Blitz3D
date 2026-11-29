; jpackage tags
; jclass TagStrings extends Object
; jfield TagStrings DO_START_TAG
Global TagStrings__sinit% = 0
Global TagStrings__sv_instance% = 0
Function TagStrings__sget_instance%()
    TagStrings__clinit()
    Return TagStrings__sv_instance
    Return 0
End Function
Function TagStrings__sset_instance%(v%)
    TagStrings__clinit()
    TagStrings__sv_instance = v
    Return v
    Return 0
End Function
Function TagStrings__clinit%()
    If (TagStrings__sinit <> 0) Then
        Return 0
    EndIf
    TagStrings__sinit = 1
    Object__clinit()
    TagStrings__sv_instance = TagStrings__new_0()
    Return 0
    Return 0
End Function
Function TagStrings__initFields%(this%)
    TagStrings__uset_DO_START_TAG(this, jr_str(jls_d192b52fb05b271d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TagStrings__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TagStrings__initFields(this)
    Return 0
End Function
Function TagStrings__new_0%()
    Local this%
    TagStrings__clinit()
    this = jnew(jcid_TagStrings, jsize_TagStrings)
    TagStrings__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TagStrings__s_getInstance_0%()
    TagStrings__clinit()
    Return TagStrings__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_d192b52fb05b271d "doStartTag"

