; jpackage workflows.template.data
; jclass BasicWorkFlow extends Object implements WorkFlowInterface
; jfield BasicWorkFlow logUtil commonStrings abeClientInformation validationDomNodeInterface propertiesHashMap pageContext
Global BasicWorkFlow__sinit% = 0
Function BasicWorkFlow__clinit%()
    If (BasicWorkFlow__sinit <> 0) Then
        Return 0
    EndIf
    BasicWorkFlow__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicWorkFlow__initFields%(this%)
    BasicWorkFlow__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicWorkFlow__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicWorkFlow__uset_abeClientInformation(this, ServiceClientInformationInterfaceFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicWorkFlow__init_2%(this%, p_propertiesHashMap%, p_pageContext%)
    Local l_propertiesHashMap%, l_pageContext%
    l_propertiesHashMap = p_propertiesHashMap
    l_pageContext = p_pageContext
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicWorkFlow__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_WORKFLOW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(BasicWorkFlow__uget_logUtil(this), jr_concat(jr_str(jls_fabd0f0f90aae466), jm_toString_0(l_propertiesHashMap)), this, jr_str(jls_f85ea34776ab5426))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    BasicWorkFlow__uset_propertiesHashMap(this, l_propertiesHashMap)
    BasicWorkFlow__uset_pageContext(this, l_pageContext)
    BasicWorkFlow__uset_validationDomNodeInterface(this, jm_getInstance_3__hOOO(TransformFactory__s_getInstance_0(), BasicWorkFlow__uget_abeClientInformation(this), l_propertiesHashMap, l_pageContext))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicWorkFlow__new_2%(p_propertiesHashMap%, p_pageContext%)
    Local this%
    BasicWorkFlow__clinit()
    this = jnew(jcid_BasicWorkFlow, jsize_BasicWorkFlow)
    BasicWorkFlow__init_2(this, p_propertiesHashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicWorkFlow__m_getName_0%(this%)
    Return jm_get_1__hS(jm_getPropertiesHashMap_0(this), jgetf_NAME(WorkFlowData__s_getInstance_0()))
    Return 0
    Return 0
End Function
Function BasicWorkFlow__m_getPropertiesHashMap_0%(this%)
    Return BasicWorkFlow__uget_propertiesHashMap(this)
    Return 0
    Return 0
End Function
Function BasicWorkFlow__m_getPageContext_0%(this%)
    Return BasicWorkFlow__uget_pageContext(this)
    Return 0
    Return 0
End Function
Function BasicWorkFlow__m_process_0%(this%)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_WORKFLOW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(BasicWorkFlow__uget_logUtil(this), jgetf_START(BasicWorkFlow__uget_commonStrings(this)), this, jgetf_PROCESS(BasicWorkFlow__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_booleanValue_0(jm_isValid_0(BasicWorkFlow__uget_validationDomNodeInterface(this))) <> 0) Then
        jm_print_1__hS(jm_getOut_0(BasicWorkFlow__uget_pageContext(this)), jm_view_0(BasicWorkFlow__uget_validationDomNodeInterface(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return Integer__s_valueOf_1__hU(TagSupport__sget_EVAL_BODY_INCLUDE())
    Else
        jm_print_1__hS(jm_getOut_0(BasicWorkFlow__uget_pageContext(this)), jm_validationInfo_0(BasicWorkFlow__uget_validationDomNodeInterface(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return Integer__s_valueOf_1__hU(TagSupport__sget_SKIP_BODY())
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_f85ea34776ab5426 "BasicWorkFlow()"
; jstr jls_fabd0f0f90aae466 "Properties: "

