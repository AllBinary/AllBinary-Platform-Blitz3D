; jpackage org.allbinary.logic.control.workflow
; jclass StoreWorkFlowWrapper extends WorkFlowWrapper
; jfield StoreWorkFlowWrapper logUtil
Global StoreWorkFlowWrapper__sinit% = 0
Function StoreWorkFlowWrapper__clinit%()
    If (StoreWorkFlowWrapper__sinit <> 0) Then
        Return 0
    EndIf
    StoreWorkFlowWrapper__sinit = 1
    WorkFlowWrapper__clinit()
    Return 0
    Return 0
End Function
Function StoreWorkFlowWrapper__initFields%(this%)
    StoreWorkFlowWrapper__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreWorkFlowWrapper__init_1%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    WorkFlowWrapper__init_1(this, l_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreWorkFlowWrapper__initFields(this)
    Return 0
    Return 0
End Function
Function StoreWorkFlowWrapper__new_1%(p_anyType%)
    Local this%
    StoreWorkFlowWrapper__clinit()
    this = jnew(jcid_StoreWorkFlowWrapper, jsize_StoreWorkFlowWrapper)
    StoreWorkFlowWrapper__init_1(this, p_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreWorkFlowWrapper__m_getStoreName_0%(this%)
    Local l_helperClass%, l_method%, l_result%, jt_0%, l_e%, l_error%, l_commonStrings%
    Repeat
        l_helperClass = jr_classNameOf(jm_getWorkFlowObject_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_helperClass, jr_str(jls_9cc733130561756b), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_invoke_2__hUN(l_method, jm_getWorkFlowObject_0(this), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_result
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_79f26b40f048c6a9)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_commonStrings = CommonStrings__s_getInstance_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSOSU(StoreWorkFlowWrapper__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_75e857dde0f1ee60), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(Exception__new_1(l_error))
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
; jstr jls_75e857dde0f1ee60 "getStoreName()"
; jstr jls_79f26b40f048c6a9 "Reflection Exception"
; jstr jls_9cc733130561756b "getStoreName"

