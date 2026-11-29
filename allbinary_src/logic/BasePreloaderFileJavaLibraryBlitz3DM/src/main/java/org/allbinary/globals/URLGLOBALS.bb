; jpackage org.allbinary.globals
; jclass URLGLOBALS extends Object
Global URLGLOBALS__sinit% = 0
Global URLGLOBALS__sv_urlGlobalsInterface% = 0
Function URLGLOBALS__sget_urlGlobalsInterface%()
    URLGLOBALS__clinit()
    Return URLGLOBALS__sv_urlGlobalsInterface
    Return 0
End Function
Function URLGLOBALS__sset_urlGlobalsInterface%(v%)
    URLGLOBALS__clinit()
    URLGLOBALS__sv_urlGlobalsInterface = v
    Return v
    Return 0
End Function
Function URLGLOBALS__clinit%()
    If (URLGLOBALS__sinit <> 0) Then
        Return 0
    EndIf
    URLGLOBALS__sinit = 1
    Object__clinit()
    URLGLOBALS__sv_urlGlobalsInterface = AppUrlGlobals__sget_NULL_APP_URL_GLOBALS()
    Return 0
    Return 0
End Function
Function URLGLOBALS__initFields%(this%)
    Return 0
    Return 0
End Function
Function URLGLOBALS__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return URLGLOBALS__initFields(this)
    Return 0
End Function
Function URLGLOBALS__new_0%()
    Local this%
    URLGLOBALS__clinit()
    this = jnew(jcid_URLGLOBALS, jsize_URLGLOBALS)
    URLGLOBALS__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function URLGLOBALS__s_init_1__pO%(p_urlGlobalsInterface%)
    Local l_urlGlobalsInterface%
    URLGLOBALS__clinit()
    l_urlGlobalsInterface = p_urlGlobalsInterface
    URLGLOBALS__sset_urlGlobalsInterface(l_urlGlobalsInterface)
    Return 0
    Return 0
End Function
Function URLGLOBALS__s_isTestingMode_0%()
    URLGLOBALS__clinit()
    Return jm_isTestingMode_0(URLGLOBALS__sget_urlGlobalsInterface())
    Return 0
    Return 0
End Function
Function URLGLOBALS__s_getWebappPath_0%()
    URLGLOBALS__clinit()
    Return jm_getWebappPath_0(URLGLOBALS__sget_urlGlobalsInterface())
    Return 0
    Return 0
End Function
Function URLGLOBALS__s_getTestHtmlPath_0%()
    URLGLOBALS__clinit()
    Return jm_getTestHtmlPath_0(URLGLOBALS__sget_urlGlobalsInterface())
    Return 0
    Return 0
End Function
Function URLGLOBALS__s_getMainPath_0%()
    URLGLOBALS__clinit()
    Return jm_getMainPath_0(URLGLOBALS__sget_urlGlobalsInterface())
    Return 0
    Return 0
End Function

