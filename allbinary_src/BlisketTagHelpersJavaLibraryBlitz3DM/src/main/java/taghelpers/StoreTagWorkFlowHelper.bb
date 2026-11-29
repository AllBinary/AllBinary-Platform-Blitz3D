; jpackage taghelpers
; jclass StoreTagWorkFlowHelper extends TagHelper
; jfield StoreTagWorkFlowHelper logUtil abeClientInformation storeWorkFlowInterface
Global StoreTagWorkFlowHelper__sinit% = 0
Function StoreTagWorkFlowHelper__clinit%()
    If (StoreTagWorkFlowHelper__sinit <> 0) Then
        Return 0
    EndIf
    StoreTagWorkFlowHelper__sinit = 1
    TagHelper__clinit()
    Return 0
    Return 0
End Function
Function StoreTagWorkFlowHelper__initFields%(this%)
    StoreTagWorkFlowHelper__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreTagWorkFlowHelper__uset_abeClientInformation(this, ServiceClientInformationInterfaceFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreTagWorkFlowHelper__init_2%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    TagHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreTagWorkFlowHelper__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPER(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(StoreTagWorkFlowHelper__uget_logUtil(this), jr_concat(jr_str(jls_fabd0f0f90aae466), jm_toString_0(l_hashMap)), this, jr_str(jls_43a22b9b1cede4d0))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    StoreTagWorkFlowHelper__uset_storeWorkFlowInterface(this, jm_getInstance_3__hOOO(StoreTagWorkFlowFactory__s_getInstance_0(), StoreTagWorkFlowHelper__uget_abeClientInformation(this), l_hashMap, l_pageContext))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreTagWorkFlowHelper__new_2%(p_hashMap%, p_pageContext%)
    Local this%
    StoreTagWorkFlowHelper__clinit()
    this = jnew(jcid_StoreTagWorkFlowHelper, jsize_StoreTagWorkFlowHelper)
    StoreTagWorkFlowHelper__init_2(this, p_hashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreTagWorkFlowHelper__m_process_0%(this%)
    Local jt_0%, l_e%, l_error%
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPER(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(StoreTagWorkFlowHelper__uget_logUtil(this), jr_str(jls_b6ec7abeb6ae29cc), this, jgetf_PROCESS(StoreTagWorkFlowHelper__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return jm_process_0(StoreTagWorkFlowHelper__uget_storeWorkFlowInterface(this))
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_fceb88570ba5e08e)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(StoreTagWorkFlowHelper__uget_logUtil(this), jgetf_EXCEPTION(StoreTagWorkFlowHelper__uget_commonStrings(this)), this, jr_str(jls_e7d89f033c027be4), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_43a22b9b1cede4d0 "StoreTagWorkFlowHelper()"
; jstr jls_b6ec7abeb6ae29cc "Process"
; jstr jls_e7d89f033c027be4 "view()"
; jstr jls_fabd0f0f90aae466 "Properties: "
; jstr jls_fceb88570ba5e08e "Failed to process workflow: "

