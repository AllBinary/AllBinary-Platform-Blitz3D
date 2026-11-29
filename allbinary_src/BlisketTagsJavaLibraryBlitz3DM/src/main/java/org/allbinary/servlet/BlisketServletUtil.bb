; jpackage org.allbinary.servlet
; jclass BlisketServletUtil extends Object
Global BlisketServletUtil__sinit% = 0
Global BlisketServletUtil__sv_instance% = 0
Function BlisketServletUtil__sget_instance%()
    BlisketServletUtil__clinit()
    Return BlisketServletUtil__sv_instance
    Return 0
End Function
Function BlisketServletUtil__sset_instance%(v%)
    BlisketServletUtil__clinit()
    BlisketServletUtil__sv_instance = v
    Return v
    Return 0
End Function
Function BlisketServletUtil__clinit%()
    If (BlisketServletUtil__sinit <> 0) Then
        Return 0
    EndIf
    BlisketServletUtil__sinit = 1
    Object__clinit()
    BlisketServletUtil__sv_instance = BlisketServletUtil__new_0()
    Return 0
    Return 0
End Function
Function BlisketServletUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function BlisketServletUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BlisketServletUtil__initFields(this)
    Return 0
End Function
Function BlisketServletUtil__new_0%()
    Local this%
    BlisketServletUtil__clinit()
    this = jnew(jcid_BlisketServletUtil, jsize_BlisketServletUtil)
    BlisketServletUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BlisketServletUtil__s_getInstance_0%()
    BlisketServletUtil__clinit()
    Return BlisketServletUtil__sget_instance()
    Return 0
    Return 0
End Function
Function BlisketServletUtil__m_init_1__pO%(this%, p_request%)
    Local l_request%, l_urlGlobals%
    l_request = p_request
    l_urlGlobals = AppUrlGlobals__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setWebappPath_1__hU(l_urlGlobals, jm_getRealPath_1__hS(jm_getServletContext_0(l_request), jgetf_SEPARATOR(AbPathData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    URLGLOBALS__s_init_1__hO(l_urlGlobals)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WebappClassLoaderInfo__s_setLoader_1__hU(jm_getClassLoader_0(BlisketServletUtil__u_getClass_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

