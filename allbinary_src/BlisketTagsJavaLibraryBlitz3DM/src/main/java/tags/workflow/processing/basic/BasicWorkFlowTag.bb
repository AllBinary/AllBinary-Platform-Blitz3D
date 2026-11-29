; jpackage tags.workflow.processing.basic
; jclass BasicWorkFlowTag extends StoreWorkFlowTag
; jfield BasicWorkFlowTag logUtil
Global BasicWorkFlowTag__sinit% = 0
Function BasicWorkFlowTag__clinit%()
    If (BasicWorkFlowTag__sinit <> 0) Then
        Return 0
    EndIf
    BasicWorkFlowTag__sinit = 1
    StoreWorkFlowTag__clinit()
    Return 0
    Return 0
End Function
Function BasicWorkFlowTag__initFields%(this%)
    BasicWorkFlowTag__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicWorkFlowTag__init_0%(this%)
    StoreWorkFlowTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicWorkFlowTag__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(BasicWorkFlowTag__uget_logUtil(this), jgetf_START(BasicWorkFlowTag__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(BasicWorkFlowTag__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function BasicWorkFlowTag__new_0%()
    Local this%
    BasicWorkFlowTag__clinit()
    this = jnew(jcid_BasicWorkFlowTag, jsize_BasicWorkFlowTag)
    BasicWorkFlowTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicWorkFlowTag__m_doStartTag_0%(this%)
    Local jt_0%, l_e%
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(BasicWorkFlowTag__uget_logUtil(this), jgetf_START(BasicWorkFlowTag__uget_commonStrings(this)), this, jgetf_DO_START_TAG(BasicWorkFlowTag__uget_tagStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_put_2__hSS(jm_getPropertiesHashMap_0(this), DynamicObjectData__sget_NAME(), jr_str(jls_0f6e00d8cb8101c4))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return StoreWorkFlowTag__m_doStartTag_0(this)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        AbResponseHandler__s_sendJspTagRedirect_2__hUU(BasicWorkFlowTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return BasicWorkFlowTag__uget_SKIP_BODY(this)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0f6e00d8cb8101c4 "workflows.template.data.BasicStoreWorkFlow"

