; jpackage admin.taghelpers
; jclass BasicTable extends Object implements BasicTableInterface
; jfield BasicTable commonStrings
Global BasicTable__sinit% = 0
Function BasicTable__clinit%()
    If (BasicTable__sinit <> 0) Then
        Return 0
    EndIf
    BasicTable__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicTable__initFields%(this%)
    BasicTable__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicTable__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BasicTable__initFields(this)
    Return 0
End Function
Function BasicTable__new_0%()
    Local this%
    BasicTable__clinit()
    this = jnew(jcid_BasicTable, jsize_BasicTable)
    BasicTable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicTable__m_drop_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicTable__m_create_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicTable__m_restore_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicTable__m_backup_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

