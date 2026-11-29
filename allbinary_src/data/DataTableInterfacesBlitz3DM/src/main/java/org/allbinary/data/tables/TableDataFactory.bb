; jpackage org.allbinary.data.tables
; jclass TableDataFactory extends Object
; jfield TableDataFactory INTEGER_MAX_VALUE_STRING ZERO_STRING
Global TableDataFactory__sinit% = 0
Global TableDataFactory__sv_instance% = 0
Function TableDataFactory__sget_instance%()
    TableDataFactory__clinit()
    Return TableDataFactory__sv_instance
    Return 0
End Function
Function TableDataFactory__sset_instance%(v%)
    TableDataFactory__clinit()
    TableDataFactory__sv_instance = v
    Return v
    Return 0
End Function
Function TableDataFactory__clinit%()
    If (TableDataFactory__sinit <> 0) Then
        Return 0
    EndIf
    TableDataFactory__sinit = 1
    Object__clinit()
    TableDataFactory__sv_instance = TableDataFactory__new_0()
    Return 0
    Return 0
End Function
Function TableDataFactory__initFields%(this%)
    TableDataFactory__uset_INTEGER_MAX_VALUE_STRING(this, jr_strOfLong(Integer__sget_MAX_VALUE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TableDataFactory__uset_ZERO_STRING(this, jgetf_ZERO(CommonPhoneStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TableDataFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TableDataFactory__initFields(this)
    Return 0
End Function
Function TableDataFactory__new_0%()
    Local this%
    TableDataFactory__clinit()
    this = jnew(jcid_TableDataFactory, jsize_TableDataFactory)
    TableDataFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TableDataFactory__s_getInstance_0%()
    TableDataFactory__clinit()
    Return TableDataFactory__sget_instance()
    Return 0
    Return 0
End Function

