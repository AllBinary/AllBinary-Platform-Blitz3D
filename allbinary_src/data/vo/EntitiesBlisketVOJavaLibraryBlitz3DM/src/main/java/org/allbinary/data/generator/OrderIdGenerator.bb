; jpackage org.allbinary.data.generator
; jclass OrderIdGenerator extends UniqueIdGenerator
; jfield OrderIdGenerator IDFILE
Global OrderIdGenerator__sinit% = 0
Function OrderIdGenerator__clinit%()
    If (OrderIdGenerator__sinit <> 0) Then
        Return 0
    EndIf
    OrderIdGenerator__sinit = 1
    UniqueIdGenerator__clinit()
    Return 0
    Return 0
End Function
Function OrderIdGenerator__initFields%(this%)
    OrderIdGenerator__uset_IDFILE(this, jr_str(jls_61e9abeaa2ba0e12))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderIdGenerator__init_0%(this%)
    Local l_stringBuffer%
    UniqueIdGenerator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderIdGenerator__initFields(this)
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
    jm_append_1__hS(l_stringBuffer, OrderIdGenerator__uget_IDFILE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, UniqueIdGenerator__sget_EXT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UniqueIdGenerator__m_setFile_2__hSS(this, jm_toString_0(l_stringBuffer), OrderIdGenerator__uget_IDFILE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderIdGenerator__new_0%()
    Local this%
    OrderIdGenerator__clinit()
    this = jnew(jcid_OrderIdGenerator, jsize_OrderIdGenerator)
    OrderIdGenerator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_61e9abeaa2ba0e12 "orderId"

