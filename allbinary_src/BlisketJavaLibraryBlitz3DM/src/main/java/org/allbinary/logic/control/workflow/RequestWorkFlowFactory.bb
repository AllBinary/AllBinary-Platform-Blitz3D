; jpackage org.allbinary.logic.control.workflow
; jclass RequestWorkFlowFactory extends Object
Global RequestWorkFlowFactory__sinit% = 0
Function RequestWorkFlowFactory__clinit%()
    If (RequestWorkFlowFactory__sinit <> 0) Then
        Return 0
    EndIf
    RequestWorkFlowFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function RequestWorkFlowFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function RequestWorkFlowFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RequestWorkFlowFactory__initFields(this)
    Return 0
    Return 0
End Function
Function RequestWorkFlowFactory__new_0%()
    Local this%
    RequestWorkFlowFactory__clinit()
    this = jnew(jcid_RequestWorkFlowFactory, jsize_RequestWorkFlowFactory)
    RequestWorkFlowFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RequestWorkFlowFactory__s_getInstance_4__pOOOO%(p_request%, p_response%, p_servletConfig%, p_servletContext%)
    Local l_request%, l_response%, l_servletConfig%, l_servletContext%, l_httpRequest%, l_requestCommand%
    Local l_index%, l_storeName%, l_requestName%
    RequestWorkFlowFactory__clinit()
    l_request = p_request
    l_response = p_response
    l_servletConfig = p_servletConfig
    l_servletContext = p_servletContext
    l_httpRequest = l_request
    l_requestCommand = jm_getPathInfo_0(l_httpRequest)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = jm_indexOf_1__hS(l_requestCommand, jgetf_SEPARATOR(AbPathData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_storeName = jm_substring_2__hII(l_requestCommand, 0, l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_requestName = jm_substring_2__hII(l_requestCommand, l_index, jm_length_0(l_requestCommand))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_get_2__hSS(jm_create2_0(WorkFlowEntityFactory__s_getInstance_0()), l_requestName, l_storeName)
    Return 0
    Return 0
End Function
Function RequestWorkFlowFactory__s_getInstance_2__pOO%(p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%, l_workFlowName%, l_weblisketSession%, l_storeName%
    RequestWorkFlowFactory__clinit()
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    l_workFlowName = jm_getParameter_1__hS(jm_getRequest_0(l_pageContext), jgetf_NAME(WorkFlowData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_weblisketSession = WeblisketSession__new_2(l_hashMap, l_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_storeName = jm_getStoreName_0(l_weblisketSession)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_get_2__hSS(jm_create2_0(WorkFlowEntityFactory__s_getInstance_0()), l_workFlowName, l_storeName)
    Return 0
    Return 0
End Function

