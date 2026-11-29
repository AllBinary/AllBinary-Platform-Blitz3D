; jpackage org.allbinary.data.generator
; jclass ProductIdGenerator extends UniqueIdGenerator
; jfield ProductIdGenerator IDFILE
Global ProductIdGenerator__sinit% = 0
Function ProductIdGenerator__clinit%()
    If (ProductIdGenerator__sinit <> 0) Then
        Return 0
    EndIf
    ProductIdGenerator__sinit = 1
    UniqueIdGenerator__clinit()
    Return 0
    Return 0
End Function
Function ProductIdGenerator__initFields%(this%)
    ProductIdGenerator__uset_IDFILE(this, jr_str(jls_cfe72f938f573f93))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ProductIdGenerator__init_0%(this%)
    Local l_stringBuffer%
    UniqueIdGenerator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ProductIdGenerator__initFields(this)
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
    jm_append_1__hS(l_stringBuffer, ProductIdGenerator__uget_IDFILE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, UniqueIdGenerator__sget_EXT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UniqueIdGenerator__m_setFile_2__hSS(this, jm_toString_0(l_stringBuffer), ProductIdGenerator__uget_IDFILE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ProductIdGenerator__new_0%()
    Local this%
    ProductIdGenerator__clinit()
    this = jnew(jcid_ProductIdGenerator, jsize_ProductIdGenerator)
    ProductIdGenerator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_cfe72f938f573f93 "productId"

