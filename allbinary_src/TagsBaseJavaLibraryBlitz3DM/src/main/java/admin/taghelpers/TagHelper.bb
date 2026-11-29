; jpackage admin.taghelpers
; jclass TagHelper extends Object implements TagHelperInterface
; jfield TagHelper commonStrings
Global TagHelper__sinit% = 0
Function TagHelper__clinit%()
    If (TagHelper__sinit <> 0) Then
        Return 0
    EndIf
    TagHelper__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TagHelper__initFields%(this%)
    TagHelper__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TagHelper__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TagHelper__initFields(this)
    Return 0
End Function
Function TagHelper__new_0%()
    Local this%
    TagHelper__clinit()
    this = jnew(jcid_TagHelper, jsize_TagHelper)
    TagHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

