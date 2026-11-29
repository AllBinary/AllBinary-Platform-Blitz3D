; jpackage org.allbinary.logic.control.workflow
; jclass WorkFlowWrapper extends Object implements WorkFlowInterface
; jfield WorkFlowWrapper logUtil commonStrings anyType
Global WorkFlowWrapper__sinit% = 0
Function WorkFlowWrapper__clinit%()
    If (WorkFlowWrapper__sinit <> 0) Then
        Return 0
    EndIf
    WorkFlowWrapper__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function WorkFlowWrapper__initFields%(this%)
    WorkFlowWrapper__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkFlowWrapper__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkFlowWrapper__init_1%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkFlowWrapper__initFields(this)
    WorkFlowWrapper__uset_anyType(this, l_anyType)
    Return 0
    Return 0
End Function
Function WorkFlowWrapper__new_1%(p_anyType%)
    Local this%
    WorkFlowWrapper__clinit()
    this = jnew(jcid_WorkFlowWrapper, jsize_WorkFlowWrapper)
    WorkFlowWrapper__init_1(this, p_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WorkFlowWrapper__m_getWorkFlowObject_0%(this%)
    Return WorkFlowWrapper__uget_anyType(this)
    Return 0
    Return 0
End Function
Function WorkFlowWrapper__m_getName_0%(this%)
    Local l_helperClass%, l_method%, l_result%, jt_0%, l_e%, l_error%
    Repeat
        l_helperClass = jr_classNameOf(WorkFlowWrapper__uget_anyType(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_helperClass, jr_str(jls_32132c89c9b17bc2), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_invoke_2__hON(l_method, WorkFlowWrapper__uget_anyType(this), 0)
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
            jm_put_4__hSOSU(WorkFlowWrapper__uget_logUtil(this), jgetf_EXCEPTION(WorkFlowWrapper__uget_commonStrings(this)), this, jr_str(jls_24af3616f1a4bfa7), l_e)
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
Function WorkFlowWrapper__m_getStoreName_0%(this%)
    Local l_helperClass%, l_method%, l_result%, jt_0%, l_e%, l_error%
    Repeat
        l_helperClass = jr_classNameOf(WorkFlowWrapper__uget_anyType(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_helperClass, jr_str(jls_9cc733130561756b), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_invoke_2__hON(l_method, WorkFlowWrapper__uget_anyType(this), 0)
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
            jm_put_4__hSOSU(WorkFlowWrapper__uget_logUtil(this), jgetf_EXCEPTION(WorkFlowWrapper__uget_commonStrings(this)), this, jr_str(jls_75e857dde0f1ee60), l_e)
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
Function WorkFlowWrapper__m_process_0%(this%)
    Local l_helperClass%, l_method%, l_result%, jt_0%, l_e%, l_error%
    Repeat
        l_helperClass = jr_classNameOf(WorkFlowWrapper__uget_anyType(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_helperClass, jgetf_PROCESS(WorkFlowWrapper__uget_commonStrings(this)), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_invoke_2__hON(l_method, WorkFlowWrapper__uget_anyType(this), 0)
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
            jm_put_4__hSOSU(WorkFlowWrapper__uget_logUtil(this), jgetf_EXCEPTION(WorkFlowWrapper__uget_commonStrings(this)), this, jgetf_PROCESS(WorkFlowWrapper__uget_commonStrings(this)), l_e)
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
; jstr jls_24af3616f1a4bfa7 "getName()"
; jstr jls_32132c89c9b17bc2 "getName"
; jstr jls_75e857dde0f1ee60 "getStoreName()"
; jstr jls_79f26b40f048c6a9 "Reflection Exception"
; jstr jls_9cc733130561756b "getStoreName"

