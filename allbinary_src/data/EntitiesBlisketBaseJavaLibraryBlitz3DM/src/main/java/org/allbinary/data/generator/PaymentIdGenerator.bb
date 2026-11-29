; jpackage org.allbinary.data.generator
; jclass PaymentIdGenerator extends UniqueIdGenerator
; jfield PaymentIdGenerator IDFILE
Global PaymentIdGenerator__sinit% = 0
Function PaymentIdGenerator__clinit%()
    If (PaymentIdGenerator__sinit <> 0) Then
        Return 0
    EndIf
    PaymentIdGenerator__sinit = 1
    UniqueIdGenerator__clinit()
    Return 0
    Return 0
End Function
Function PaymentIdGenerator__initFields%(this%)
    PaymentIdGenerator__uset_IDFILE(this, jr_str(jls_7d159ae56109a25c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentIdGenerator__init_0%(this%)
    Local l_stringBuffer%
    UniqueIdGenerator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentIdGenerator__initFields(this)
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
    jm_append_1__hS(l_stringBuffer, PaymentIdGenerator__uget_IDFILE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, UniqueIdGenerator__sget_EXT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UniqueIdGenerator__m_setFile_2__hSS(this, jm_toString_0(l_stringBuffer), PaymentIdGenerator__uget_IDFILE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentIdGenerator__new_0%()
    Local this%
    PaymentIdGenerator__clinit()
    this = jnew(jcid_PaymentIdGenerator, jsize_PaymentIdGenerator)
    PaymentIdGenerator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_7d159ae56109a25c "paymentId"

