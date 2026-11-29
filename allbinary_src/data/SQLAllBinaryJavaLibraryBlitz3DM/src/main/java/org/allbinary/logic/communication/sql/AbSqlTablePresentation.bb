; jpackage org.allbinary.logic.communication.sql
; jclass AbSqlTablePresentation extends AbSqlBasic
Global AbSqlTablePresentation__sinit% = 0
Function AbSqlTablePresentation__clinit%()
    If (AbSqlTablePresentation__sinit <> 0) Then
        Return 0
    EndIf
    AbSqlTablePresentation__sinit = 1
    AbSqlBasic__clinit()
    Return 0
    Return 0
End Function
Function AbSqlTablePresentation__initFields%(this%)
    Return 0
    Return 0
End Function
Function AbSqlTablePresentation__init_1%(this%, p_databaseConnectionInfoInterface%)
    Local l_databaseConnectionInfoInterface%
    l_databaseConnectionInfoInterface = p_databaseConnectionInfoInterface
    AbSqlBasic__init_1(this, l_databaseConnectionInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlTablePresentation__initFields(this)
    Return 0
    Return 0
End Function
Function AbSqlTablePresentation__new_1%(p_databaseConnectionInfoInterface%)
    Local this%
    AbSqlTablePresentation__clinit()
    this = jnew(jcid_AbSqlTablePresentation, jsize_AbSqlTablePresentation)
    AbSqlTablePresentation__init_1(this, p_databaseConnectionInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

