; jpackage admin.taghelpers
; jclass ModifyTable extends Object implements ModifyTableInterface
; jfield ModifyTable commonStrings tagStrings
Global ModifyTable__sinit% = 0
Function ModifyTable__clinit%()
    If (ModifyTable__sinit <> 0) Then
        Return 0
    EndIf
    ModifyTable__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ModifyTable__initFields%(this%)
    ModifyTable__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ModifyTable__uset_tagStrings(this, TagStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ModifyTable__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ModifyTable__initFields(this)
    Return 0
End Function
Function ModifyTable__new_0%()
    Local this%
    ModifyTable__clinit()
    this = jnew(jcid_ModifyTable, jsize_ModifyTable)
    ModifyTable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ModifyTable__m_insert_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ModifyTable__m_delete_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ModifyTable__m_update_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

