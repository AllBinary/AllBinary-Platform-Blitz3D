; jpackage org.allbinary.data.generator
; jclass OrderHistoryIdGenerator extends UniqueIdGenerator
; jfield OrderHistoryIdGenerator IDFILE
Global OrderHistoryIdGenerator__sinit% = 0
Function OrderHistoryIdGenerator__clinit%()
    If (OrderHistoryIdGenerator__sinit <> 0) Then
        Return 0
    EndIf
    OrderHistoryIdGenerator__sinit = 1
    UniqueIdGenerator__clinit()
    Return 0
    Return 0
End Function
Function OrderHistoryIdGenerator__initFields%(this%)
    OrderHistoryIdGenerator__uset_IDFILE(this, jr_str(jls_3ef9dd704db109c2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderHistoryIdGenerator__init_0%(this%)
    Local l_stringBuffer%
    UniqueIdGenerator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistoryIdGenerator__initFields(this)
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, URLGLOBALS__s_getMainPath_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_INIT_PATH(PATH_GLOBALS__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, OrderHistoryIdGenerator__uget_IDFILE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, UniqueIdGenerator__sget_EXT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UniqueIdGenerator__m_setFile_2__hSS(this, jm_toString_0(l_stringBuffer), OrderHistoryIdGenerator__uget_IDFILE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderHistoryIdGenerator__new_0%()
    Local this%
    OrderHistoryIdGenerator__clinit()
    this = jnew(jcid_OrderHistoryIdGenerator, jsize_OrderHistoryIdGenerator)
    OrderHistoryIdGenerator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_3ef9dd704db109c2 "orderhistoryId"

