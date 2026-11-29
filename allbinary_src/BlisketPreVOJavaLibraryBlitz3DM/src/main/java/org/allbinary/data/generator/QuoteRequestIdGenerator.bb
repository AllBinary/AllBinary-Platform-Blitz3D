; jpackage org.allbinary.data.generator
; jclass QuoteRequestIdGenerator extends UniqueIdGenerator
; jfield QuoteRequestIdGenerator IDFILE
Global QuoteRequestIdGenerator__sinit% = 0
Function QuoteRequestIdGenerator__clinit%()
    If (QuoteRequestIdGenerator__sinit <> 0) Then
        Return 0
    EndIf
    QuoteRequestIdGenerator__sinit = 1
    UniqueIdGenerator__clinit()
    Return 0
    Return 0
End Function
Function QuoteRequestIdGenerator__initFields%(this%)
    QuoteRequestIdGenerator__uset_IDFILE(this, jr_str(jls_419c4aff571dbce3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function QuoteRequestIdGenerator__init_0%(this%)
    Local l_stringBuffer%
    UniqueIdGenerator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    QuoteRequestIdGenerator__initFields(this)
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
    jm_append_1__hS(l_stringBuffer, QuoteRequestIdGenerator__uget_IDFILE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, UniqueIdGenerator__sget_EXT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UniqueIdGenerator__m_setFile_2__hSS(this, jm_toString_0(l_stringBuffer), QuoteRequestIdGenerator__uget_IDFILE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function QuoteRequestIdGenerator__new_0%()
    Local this%
    QuoteRequestIdGenerator__clinit()
    this = jnew(jcid_QuoteRequestIdGenerator, jsize_QuoteRequestIdGenerator)
    QuoteRequestIdGenerator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_419c4aff571dbce3 "quoterequestId"

