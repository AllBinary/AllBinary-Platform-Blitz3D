; jpackage org.allbinary.globals
; jclass FREEBLISKET_PATH_GLOBALS extends Object
; jfield FREEBLISKET_PATH_GLOBALS INSTALLPATH XSLPATH TEMPLATEPATH STYLEPATH THEMEPATH DBINITPATH LINEDATAPATH CONFIGURATIONPATH USERCONFIGURATIONPATH CONTEXTCONFIGURATIONPATH LICENSEERRORPAGE ERRORPAGE
Global FREEBLISKET_PATH_GLOBALS__sinit% = 0
Global FREEBLISKET_PATH_GLOBALS__sv_instance% = 0
Function FREEBLISKET_PATH_GLOBALS__sget_instance%()
    FREEBLISKET_PATH_GLOBALS__clinit()
    Return FREEBLISKET_PATH_GLOBALS__sv_instance
    Return 0
End Function
Function FREEBLISKET_PATH_GLOBALS__sset_instance%(v%)
    FREEBLISKET_PATH_GLOBALS__clinit()
    FREEBLISKET_PATH_GLOBALS__sv_instance = v
    Return v
    Return 0
End Function
Function FREEBLISKET_PATH_GLOBALS__clinit%()
    If (FREEBLISKET_PATH_GLOBALS__sinit <> 0) Then
        Return 0
    EndIf
    FREEBLISKET_PATH_GLOBALS__sinit = 1
    Object__clinit()
    FREEBLISKET_PATH_GLOBALS__sv_instance = FREEBLISKET_PATH_GLOBALS__new_0()
    Return 0
    Return 0
End Function
Function FREEBLISKET_PATH_GLOBALS__initFields%(this%)
    FREEBLISKET_PATH_GLOBALS__uset_TEMPLATEPATH(this, jr_concat(jr_str(jls_66f6181bcb4cff4c), jgetf_SEPARATOR(AbPathData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FREEBLISKET_PATH_GLOBALS__uset_STYLEPATH(this, jr_concat(jr_concat(FREEBLISKET_PATH_GLOBALS__uget_TEMPLATEPATH(this), jr_str(jls_a1b01e734b573fca)), jgetf_SEPARATOR(AbPathData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FREEBLISKET_PATH_GLOBALS__uset_THEMEPATH(this, jr_concat(jr_concat(FREEBLISKET_PATH_GLOBALS__uget_STYLEPATH(this), jr_str(jls_f484570d7cf55702)), jgetf_SEPARATOR(AbPathData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FREEBLISKET_PATH_GLOBALS__uset_DBINITPATH(this, jr_concat(jr_concat(jgetf_INIT_PATH(PATH_GLOBALS__s_getInstance_0()), jr_str(jls_d77d5e503ad1439f)), jgetf_SEPARATOR(AbPathData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FREEBLISKET_PATH_GLOBALS__uset_LINEDATAPATH(this, jr_concat(jr_concat(jgetf_INIT_PATH(PATH_GLOBALS__s_getInstance_0()), jr_str(jls_16ad03c7c46ad2b1)), jgetf_SEPARATOR(AbPathData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FREEBLISKET_PATH_GLOBALS__uset_LICENSEERRORPAGE(this, jr_str(jls_254e7552ee4832e9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FREEBLISKET_PATH_GLOBALS__uset_ERRORPAGE(this, jr_str(jls_f11b7bcb5d941f73))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FREEBLISKET_PATH_GLOBALS__s_getInstance_0%()
    FREEBLISKET_PATH_GLOBALS__clinit()
    Return FREEBLISKET_PATH_GLOBALS__sget_instance()
    Return 0
    Return 0
End Function
Function FREEBLISKET_PATH_GLOBALS__init_0%(this%)
    Local l_stringBuffer%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FREEBLISKET_PATH_GLOBALS__initFields(this)
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_19ad89bc3e3c9d7e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SEPARATOR(AbPathData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FREEBLISKET_PATH_GLOBALS__uset_INSTALLPATH(this, jm_toString_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_INIT_PATH(PATH_GLOBALS__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_59a14a5786fe7a10))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SEPARATOR(AbPathData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FREEBLISKET_PATH_GLOBALS__uset_XSLPATH(this, jm_toString_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, FREEBLISKET_PATH_GLOBALS__uget_XSLPATH(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_ccd1066343c95877))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SEPARATOR(AbPathData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FREEBLISKET_PATH_GLOBALS__uset_CONFIGURATIONPATH(this, jm_toString_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, FREEBLISKET_PATH_GLOBALS__uget_CONFIGURATIONPATH(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_ee11cbb19052e40b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SEPARATOR(AbPathData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FREEBLISKET_PATH_GLOBALS__uset_USERCONFIGURATIONPATH(this, jm_toString_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, FREEBLISKET_PATH_GLOBALS__uget_CONFIGURATIONPATH(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_5c18ef72771564b7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SEPARATOR(AbPathData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FREEBLISKET_PATH_GLOBALS__uset_CONTEXTCONFIGURATIONPATH(this, jm_toString_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FREEBLISKET_PATH_GLOBALS__new_0%()
    Local this%
    FREEBLISKET_PATH_GLOBALS__clinit()
    this = jnew(jcid_FREEBLISKET_PATH_GLOBALS, jsize_FREEBLISKET_PATH_GLOBALS)
    FREEBLISKET_PATH_GLOBALS__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_16ad03c7c46ad2b1 "lineData"
; jstr jls_19ad89bc3e3c9d7e "install"
; jstr jls_254e7552ee4832e9 "LicensingError.jsp"
; jstr jls_59a14a5786fe7a10 "views"
; jstr jls_5c18ef72771564b7 "context"
; jstr jls_66f6181bcb4cff4c "template"
; jstr jls_a1b01e734b573fca "style"
; jstr jls_ccd1066343c95877 "configuration"
; jstr jls_d77d5e503ad1439f "db"
; jstr jls_ee11cbb19052e40b "user"
; jstr jls_f11b7bcb5d941f73 "Error.jsp"
; jstr jls_f484570d7cf55702 "theme"

