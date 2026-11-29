; jpackage org.allbinary.globals
; jclass WebAppUrlGlobals extends UrlGlobalsInterface
; jfield WebAppUrlGlobals path isWebappPathSet
Global WebAppUrlGlobals__sinit% = 0
Function WebAppUrlGlobals__clinit%()
    If (WebAppUrlGlobals__sinit <> 0) Then
        Return 0
    EndIf
    WebAppUrlGlobals__sinit = 1
    UrlGlobalsInterface__clinit()
    Return 0
    Return 0
End Function
Function WebAppUrlGlobals__initFields%(this%)
    WebAppUrlGlobals__uset_isWebappPathSet(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WebAppUrlGlobals__init_0%(this%)
    UrlGlobalsInterface__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return WebAppUrlGlobals__initFields(this)
    Return 0
End Function
Function WebAppUrlGlobals__new_0%()
    Local this%
    WebAppUrlGlobals__clinit()
    this = jnew(jcid_WebAppUrlGlobals, jsize_WebAppUrlGlobals)
    WebAppUrlGlobals__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WebAppUrlGlobals__m_isTestingMode_0%(this%)
    Return jm_isTesting_0(InitInfo__s_getInstance_0())
    Return 0
    Return 0
End Function
Function WebAppUrlGlobals__m_getWebappPath_0%(this%)
    Return WebAppUrlGlobals__uget_path(this)
    Return 0
    Return 0
End Function
Function WebAppUrlGlobals__m_setWebappPath_1__pS%(this%, p_path%)
    Local l_path%
    l_path = p_path
    l_path = l_path
    WebAppUrlGlobals__uset_isWebappPathSet(this, 1)
    Return 0
    Return 0
End Function
Function WebAppUrlGlobals__m_getTestHtmlPath_0%(this%)
    Return jm_getTestHtmlPath_0(InitInfo__s_getInstance_0())
    Return 0
    Return 0
End Function
Function WebAppUrlGlobals__m_getMainPath_0%(this%)
    Local l_mainPath%
    l_mainPath = jm_getMainPath_0(InitInfo__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), l_mainPath) = 0) Then
        Return l_mainPath
    ElseIf (WebAppUrlGlobals__uget_isWebappPathSet(this) <> 0) Then
        Return jm_getWebappPath_0(this)
    Else
        jthrow(Exception__new_1(jr_str(jls_61a3e797ff493e41)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_61a3e797ff493e41 "Webapp Path is not set"

