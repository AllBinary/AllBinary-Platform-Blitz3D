; jpackage org.allbinary.globals
; jclass Globals extends Object
; jfield Globals logUtil
Global Globals__sinit% = 0
Global Globals__sv_instance% = 0
Function Globals__sget_instance%()
    Globals__clinit()
    Return Globals__sv_instance
    Return 0
End Function
Function Globals__sset_instance%(v%)
    Globals__clinit()
    Globals__sv_instance = v
    Return v
    Return 0
End Function
Function Globals__clinit%()
    If (Globals__sinit <> 0) Then
        Return 0
    EndIf
    Globals__sinit = 1
    Object__clinit()
    Globals__sv_instance = Globals__new_0()
    Return 0
    Return 0
End Function
Function Globals__initFields%(this%)
    Globals__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Globals__s_getInstance_0%()
    Globals__clinit()
    Return Globals__sget_instance()
    Return 0
    Return 0
End Function
Function Globals__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Globals__initFields(this)
    Return 0
    Return 0
End Function
Function Globals__new_0%()
    Local this%
    Globals__clinit()
    this = jnew(jcid_Globals, jsize_Globals)
    Globals__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Globals__m_init_2__pOS__xClassLoader_String%(this%, p_classLoader%, p_pathString%)
    Local l_classLoader%, l_pathString%, l_commonStrings%, l_appUrlGlobals%, l_stringBuffer%
    Local l_stringValidationUtil%
    l_classLoader = p_classLoader
    l_pathString = p_pathString
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_appUrlGlobals = AppUrlGlobals__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setWebappPath_1__hS(l_appUrlGlobals, l_pathString)
    If (jexc <> 0) Then
        Return 0
    EndIf
    URLGLOBALS__s_init_1__hO__xAppUrlGlobals(l_appUrlGlobals)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WebappClassLoaderInfo__s_setLoader_1__hO__xClassLoader(l_classLoader)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_42316612f743f970))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_pathString)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_3dccf1cbca914250))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(jr_classOfObject(l_classLoader)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(Globals__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_INIT(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringValidationUtil = StringValidationUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hS(l_stringValidationUtil, l_pathString) <> 0) Then
        jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_1412fe0f85fd78fc))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, l_pathString)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_SPACE(CommonSeps__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_EQUALS(CommonSeps__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_SPACE(CommonSeps__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, URLGLOBALS__s_getWebappPath_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(Globals__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_INIT(l_commonStrings))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_1519bc37ea1f88aa))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, URLGLOBALS__s_getWebappPath_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(Globals__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_INIT(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_1412fe0f85fd78fc "No Path Provided. Using Process Path: "
; jstr jls_1519bc37ea1f88aa "Webapp Path Set To: "
; jstr jls_3dccf1cbca914250 " ClassLoader: "
; jstr jls_42316612f743f970 "Setting Up AllBinary System Configuration Args: "

