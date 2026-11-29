; jpackage workflows.template.data
; jclass BasicStoreWorkFlow extends BasicWorkFlow implements StoreWorkFlowInterface
Global BasicStoreWorkFlow__sinit% = 0
Function BasicStoreWorkFlow__clinit%()
    If (BasicStoreWorkFlow__sinit <> 0) Then
        Return 0
    EndIf
    BasicStoreWorkFlow__sinit = 1
    BasicWorkFlow__clinit()
    Return 0
    Return 0
End Function
Function BasicStoreWorkFlow__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicStoreWorkFlow__init_2%(this%, p_propertiesHashMap%, p_pageContext%)
    Local l_propertiesHashMap%, l_pageContext%
    l_propertiesHashMap = p_propertiesHashMap
    l_pageContext = p_pageContext
    BasicWorkFlow__init_2(this, l_propertiesHashMap, l_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicStoreWorkFlow__initFields(this)
    Return 0
    Return 0
End Function
Function BasicStoreWorkFlow__new_2%(p_propertiesHashMap%, p_pageContext%)
    Local this%
    BasicStoreWorkFlow__clinit()
    this = jnew(jcid_BasicStoreWorkFlow, jsize_BasicStoreWorkFlow)
    BasicStoreWorkFlow__init_2(this, p_propertiesHashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicStoreWorkFlow__m_getStoreName_0%(this%)
    Return jm_get_1__hS(jm_getPropertiesHashMap_0(this), jgetf_NAME(StoreFrontData__s_getInstance_0()))
    Return 0
    Return 0
End Function

