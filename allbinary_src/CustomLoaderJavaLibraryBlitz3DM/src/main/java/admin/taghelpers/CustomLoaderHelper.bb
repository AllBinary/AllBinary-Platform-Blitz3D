; jpackage admin.taghelpers
; jclass CustomLoaderHelper extends Object
; jfield CustomLoaderHelper logUtil commonStrings
Global CustomLoaderHelper__sinit% = 0
Function CustomLoaderHelper__clinit%()
    If (CustomLoaderHelper__sinit <> 0) Then
        Return 0
    EndIf
    CustomLoaderHelper__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CustomLoaderHelper__initFields%(this%)
    CustomLoaderHelper__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomLoaderHelper__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomLoaderHelper__init_2%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomLoaderHelper__initFields(this)
    Return 0
    Return 0
End Function
Function CustomLoaderHelper__new_2%(p_hashMap%, p_pageContext%)
    Local this%
    CustomLoaderHelper__clinit()
    this = jnew(jcid_CustomLoaderHelper, jsize_CustomLoaderHelper)
    CustomLoaderHelper__init_2(this, p_hashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CustomLoaderHelper__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomLoaderHelper__initFields(this)
    Return 0
    Return 0
End Function
Function CustomLoaderHelper__new_0%()
    Local this%
    CustomLoaderHelper__clinit()
    this = jnew(jcid_CustomLoaderHelper, jsize_CustomLoaderHelper)
    CustomLoaderHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CustomLoaderHelper__m_getWebappPath_0%(this%)
    Local jt_0%, l_e%
    Repeat
        Return URLGLOBALS__s_getWebappPath_0()
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomLoaderHelper__m_setWebappPath_1__pS%(this%, p_path%)
    Local l_path%, l_urlGlobals%, jt_0%, l_e%
    l_path = p_path
    Repeat
        l_urlGlobals = AppUrlGlobals__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setWebappPath_1__hS(l_urlGlobals, l_path)
        If (jexc <> 0) Then
            Exit
        EndIf
        URLGLOBALS__s_init_1__hO(l_urlGlobals)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(CustomLoaderHelper__uget_logUtil(this), jgetf_EXCEPTION(CustomLoaderHelper__uget_commonStrings(this)), this, jr_str(jls_e74af1add019711a), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_e74af1add019711a "setWebappPath()"

