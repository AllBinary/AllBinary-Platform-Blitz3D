; jpackage org.allbinary.data.generator
; jclass OrderItemIdGenerator extends UniqueIdGenerator
; jfield OrderItemIdGenerator IDFILE
Global OrderItemIdGenerator__sinit% = 0
Function OrderItemIdGenerator__clinit%()
    If (OrderItemIdGenerator__sinit <> 0) Then
        Return 0
    EndIf
    OrderItemIdGenerator__sinit = 1
    UniqueIdGenerator__clinit()
    Return 0
    Return 0
End Function
Function OrderItemIdGenerator__initFields%(this%)
    OrderItemIdGenerator__uset_IDFILE(this, jr_str(jls_7b262c0b36f3b101))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderItemIdGenerator__init_0%(this%)
    Local l_stringBuffer%
    UniqueIdGenerator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderItemIdGenerator__initFields(this)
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
    jm_append_1__hS(l_stringBuffer, OrderItemIdGenerator__uget_IDFILE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, UniqueIdGenerator__sget_EXT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UniqueIdGenerator__m_setFile_2__hSS(this, jm_toString_0(l_stringBuffer), OrderItemIdGenerator__uget_IDFILE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderItemIdGenerator__new_0%()
    Local this%
    OrderItemIdGenerator__clinit()
    this = jnew(jcid_OrderItemIdGenerator, jsize_OrderItemIdGenerator)
    OrderItemIdGenerator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_7b262c0b36f3b101 "orderitemId.unq"

