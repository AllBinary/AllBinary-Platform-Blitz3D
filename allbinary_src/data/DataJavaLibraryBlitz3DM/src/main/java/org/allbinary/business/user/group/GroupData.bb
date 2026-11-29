; jpackage org.allbinary.business.user.group
; jclass GroupData extends Object
Global GroupData__sinit% = 0
Global GroupData__sv_NAME% = 0
Function GroupData__sget_NAME%()
    GroupData__clinit()
    Return GroupData__sv_NAME
    Return 0
End Function
Function GroupData__sset_NAME%(v%)
    GroupData__clinit()
    GroupData__sv_NAME = v
    Return v
    Return 0
End Function
Function GroupData__clinit%()
    If (GroupData__sinit <> 0) Then
        Return 0
    EndIf
    GroupData__sinit = 1
    Object__clinit()
    GroupData__sv_NAME = jr_str(jls_039916376a9bd6bf)
    Return 0
    Return 0
End Function
Function GroupData__initFields%(this%)
    Return 0
    Return 0
End Function
Function GroupData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GroupData__initFields(this)
    Return 0
    Return 0
End Function
Function GroupData__new_0%()
    Local this%
    GroupData__clinit()
    this = jnew(jcid_GroupData, jsize_GroupData)
    GroupData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_039916376a9bd6bf "GROUP_NAME"

