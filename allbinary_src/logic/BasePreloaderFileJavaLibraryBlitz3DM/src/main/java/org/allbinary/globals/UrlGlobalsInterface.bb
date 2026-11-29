; jpackage org.allbinary.globals
; jclass UrlGlobalsInterface extends Object
Global UrlGlobalsInterface__sinit% = 0
Function UrlGlobalsInterface__clinit%()
    If (UrlGlobalsInterface__sinit <> 0) Then
        Return 0
    EndIf
    UrlGlobalsInterface__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function UrlGlobalsInterface__initFields%(this%)
    Return 0
    Return 0
End Function
Function UrlGlobalsInterface__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return UrlGlobalsInterface__initFields(this)
    Return 0
End Function
Function UrlGlobalsInterface__new_0%()
    Local this%
    UrlGlobalsInterface__clinit()
    this = jnew(jcid_UrlGlobalsInterface, jsize_UrlGlobalsInterface)
    UrlGlobalsInterface__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UrlGlobalsInterface__m_getMainPath_0%(this%)
    Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function UrlGlobalsInterface__m_getTestHtmlPath_0%(this%)
    Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function UrlGlobalsInterface__m_getWebappPath_0%(this%)
    Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function UrlGlobalsInterface__m_isTestingMode_0%(this%)
    Return 0
    Return 0
    Return 0
End Function

