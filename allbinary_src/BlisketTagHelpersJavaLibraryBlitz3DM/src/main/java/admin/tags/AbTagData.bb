; jpackage admin.tags
; jclass AbTagData extends Object
Global AbTagData__sinit% = 0
Global AbTagData__sv_PARENT% = 0
Function AbTagData__sget_PARENT%()
    AbTagData__clinit()
    Return AbTagData__sv_PARENT
    Return 0
End Function
Function AbTagData__sset_PARENT%(v%)
    AbTagData__clinit()
    AbTagData__sv_PARENT = v
    Return v
    Return 0
End Function
Function AbTagData__clinit%()
    If (AbTagData__sinit <> 0) Then
        Return 0
    EndIf
    AbTagData__sinit = 1
    Object__clinit()
    AbTagData__sv_PARENT = jr_str(jls_8b907777118fac8b)
    Return 0
    Return 0
End Function
Function AbTagData__initFields%(this%)
    Return 0
    Return 0
End Function
Function AbTagData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbTagData__initFields(this)
    Return 0
    Return 0
End Function
Function AbTagData__new_0%()
    Local this%
    AbTagData__clinit()
    this = jnew(jcid_AbTagData, jsize_AbTagData)
    AbTagData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_8b907777118fac8b "TAG_PARENT"

