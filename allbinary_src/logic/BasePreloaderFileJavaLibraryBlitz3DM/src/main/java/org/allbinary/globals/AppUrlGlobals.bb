; jpackage org.allbinary.globals
; jclass AppUrlGlobals extends UrlGlobalsInterface
; jfield AppUrlGlobals path
Global AppUrlGlobals__sinit% = 0
Global AppUrlGlobals__sv_NULL_APP_URL_GLOBALS% = 0
Function AppUrlGlobals__sget_NULL_APP_URL_GLOBALS%()
    AppUrlGlobals__clinit()
    Return AppUrlGlobals__sv_NULL_APP_URL_GLOBALS
    Return 0
End Function
Function AppUrlGlobals__sset_NULL_APP_URL_GLOBALS%(v%)
    AppUrlGlobals__clinit()
    AppUrlGlobals__sv_NULL_APP_URL_GLOBALS = v
    Return v
    Return 0
End Function
Function AppUrlGlobals__clinit%()
    If (AppUrlGlobals__sinit <> 0) Then
        Return 0
    EndIf
    AppUrlGlobals__sinit = 1
    UrlGlobalsInterface__clinit()
    AppUrlGlobals__sv_NULL_APP_URL_GLOBALS = AppUrlGlobals__new_0()
    Return 0
    Return 0
End Function
Function AppUrlGlobals__initFields%(this%)
    AppUrlGlobals__uset_path(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AppUrlGlobals__init_0%(this%)
    UrlGlobalsInterface__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AppUrlGlobals__initFields(this)
    Return 0
End Function
Function AppUrlGlobals__new_0%()
    Local this%
    AppUrlGlobals__clinit()
    this = jnew(jcid_AppUrlGlobals, jsize_AppUrlGlobals)
    AppUrlGlobals__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AppUrlGlobals__m_isTestingMode_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function AppUrlGlobals__m_getWebappPath_0%(this%)
    Return AppUrlGlobals__uget_path(this)
    Return 0
    Return 0
End Function
Function AppUrlGlobals__m_setWebappPath_1__pS%(this%, p_path%)
    Local l_path%, jt_0%
    l_path = p_path
    AppUrlGlobals__uset_path(this, l_path)
    jt_0 = (jm_endsWith_1__hS(AppUrlGlobals__uget_path(this), jr_str(jls_28d397e87306b863)) <> 0)
    If Not jt_0 Then
        jt_0 = (jm_endsWith_1__hS(AppUrlGlobals__uget_path(this), jr_str(jls_6666cd76f9695646)) <> 0)
    EndIf
    If ((jt_0) = 0) Then
        AppUrlGlobals__uset_path(this, jr_concat(AppUrlGlobals__uget_path(this), jr_str(jls_28d397e87306b863)))
    EndIf
    Return 0
    Return 0
End Function
Function AppUrlGlobals__m_getTestHtmlPath_0%(this%)
    Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function AppUrlGlobals__m_getMainPath_0%(this%)
    Return AppUrlGlobals__uget_path(this)
    Return 0
    Return 0
End Function
; jstr jls_28d397e87306b863 "\"
; jstr jls_6666cd76f9695646 "/"

