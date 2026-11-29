; jpackage org.allbinary.business.context
; jclass AbContext extends Object
; jfield AbContext logUtil commonStrings propertiesHashMap pageContext
Global AbContext__sinit% = 0
Function AbContext__clinit%()
    If (AbContext__sinit <> 0) Then
        Return 0
    EndIf
    AbContext__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AbContext__initFields%(this%)
    AbContext__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbContext__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbContext__init_2%(this%, p_propertiesHashMap%, p_pageContext%)
    Local l_propertiesHashMap%, l_pageContext%
    l_propertiesHashMap = p_propertiesHashMap
    l_pageContext = p_pageContext
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbContext__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(AbContext__uget_logUtil(this), jr_concat(jr_str(jls_f858193c9373afac), jm_toString_0(l_propertiesHashMap)), this, jgetf_CONSTRUCTOR(AbContext__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    AbContext__uset_propertiesHashMap(this, l_propertiesHashMap)
    AbContext__uset_pageContext(this, l_pageContext)
    Return 0
    Return 0
End Function
Function AbContext__new_2%(p_propertiesHashMap%, p_pageContext%)
    Local this%
    AbContext__clinit()
    this = jnew(jcid_AbContext, jsize_AbContext)
    AbContext__init_2(this, p_propertiesHashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbContext__m_getWeblisketSession_0%(this%)
    Return WeblisketSession__new_2(AbContext__uget_propertiesHashMap(this), AbContext__uget_pageContext(this))
    Return 0
    Return 0
End Function
Function AbContext__m_getPageContext_0%(this%)
    Return AbContext__uget_pageContext(this)
    Return 0
    Return 0
End Function
Function AbContext__m_getPropertiesHashMap_0%(this%)
    Return AbContext__uget_propertiesHashMap(this)
    Return 0
    Return 0
End Function
; jstr jls_f858193c9373afac "Properties HashMap: "

