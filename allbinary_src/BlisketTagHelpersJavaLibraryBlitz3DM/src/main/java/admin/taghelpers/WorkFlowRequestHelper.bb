; jpackage admin.taghelpers
; jclass WorkFlowRequestHelper extends ModifyTable
; jfield WorkFlowRequestHelper logUtil abeClientInformation workFlowInterface
Global WorkFlowRequestHelper__sinit% = 0
Function WorkFlowRequestHelper__clinit%()
    If (WorkFlowRequestHelper__sinit <> 0) Then
        Return 0
    EndIf
    WorkFlowRequestHelper__sinit = 1
    ModifyTable__clinit()
    Return 0
    Return 0
End Function
Function WorkFlowRequestHelper__initFields%(this%)
    WorkFlowRequestHelper__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkFlowRequestHelper__uset_abeClientInformation(this, ServiceClientInformationInterfaceFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkFlowRequestHelper__init_2%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    ModifyTable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkFlowRequestHelper__initFields(this)
    WorkFlowRequestHelper__uset_workFlowInterface(this, jm_getInstance_3__hOOO(NewWorkFlowFactory__s_getInstance_0(), WorkFlowRequestHelper__uget_abeClientInformation(this), l_hashMap, l_pageContext))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkFlowRequestHelper__new_2%(p_hashMap%, p_pageContext%)
    Local this%
    WorkFlowRequestHelper__clinit()
    this = jnew(jcid_WorkFlowRequestHelper, jsize_WorkFlowRequestHelper)
    WorkFlowRequestHelper__init_2(this, p_hashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WorkFlowRequestHelper__m_delete_0%(this%)
    Local l_stringUtil%, l_success%, jt_0%, l_e%, l_error%, jt_1%, l_e2%
    Repeat
        l_stringUtil = StringUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_delete_2__hSS(jm_create2_0(WorkFlowEntityFactory__s_getInstance_0()), jm_getName_0(WorkFlowRequestHelper__uget_workFlowInterface(this)), jgetf_EMPTY_STRING(l_stringUtil))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_success = jr_concat(jr_concat(jr_concat(jr_concat(jr_str(jls_1d231bc43a0d2d29), jgetf_NAME(WorkFlowData__s_getInstance_0())), jr_str(jls_8e12c91677b3b3df)), jm_getName_0(WorkFlowRequestHelper__uget_workFlowInterface(this))), jr_str(jls_3856cfbe7d1ed254))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(WorkFlowRequestHelper__uget_logUtil(this), l_success, this, jr_str(jls_8afcdafdfdcc2862))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_success
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        Repeat
            l_error = jr_concat(jr_concat(jr_concat(jr_concat(jr_str(jls_1df2980e2ab80c7e), jgetf_NAME(WorkFlowData__s_getInstance_0())), jr_str(jls_8e12c91677b3b3df)), jm_getName_0(WorkFlowRequestHelper__uget_workFlowInterface(this))), jr_str(jls_3856cfbe7d1ed254))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(WorkFlowRequestHelper__uget_logUtil(this), jgetf_EXCEPTION(WorkFlowRequestHelper__uget_commonStrings(this)), this, jr_str(jls_8afcdafdfdcc2862), l_e)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            jthrow(Exception__new_1(l_e))
            If (jexc <> 0) Then
                Exit
            EndIf
            Exit
        Forever
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e2 = jexc
            jexc = 0
            l_error = jr_str(jls_f0d807072ef7541b)
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(WorkFlowRequestHelper__uget_logUtil(this), jgetf_EXCEPTION(WorkFlowRequestHelper__uget_commonStrings(this)), this, jr_str(jls_8afcdafdfdcc2862), l_e2)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            Return l_error
        EndIf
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
Function WorkFlowRequestHelper__m_insert_0%(this%)
    Local l_success%, jt_0%, l_e%, l_error%
    Repeat
        l_success = jr_str(jls_4be441cccad791f6)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(WorkFlowRequestHelper__uget_logUtil(this), l_success, this, jr_str(jls_8e5a2257d61db965))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_success
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_be79f0ae2358e83d)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(WorkFlowRequestHelper__uget_logUtil(this), jgetf_EXCEPTION(WorkFlowRequestHelper__uget_commonStrings(this)), this, jr_str(jls_8e5a2257d61db965), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_error
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkFlowRequestHelper__m_update_0%(this%)
    Local l_success%, jt_0%, l_e%, l_error%
    Repeat
        l_success = jr_str(jls_72fe0aa44e7530a7)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(WorkFlowRequestHelper__uget_logUtil(this), l_success, this, jr_str(jls_f469e410ff8a1f94))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_success
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_dc25fef7d2a30155)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(WorkFlowRequestHelper__uget_logUtil(this), jgetf_EXCEPTION(WorkFlowRequestHelper__uget_commonStrings(this)), this, jr_str(jls_f469e410ff8a1f94), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_error
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_1d231bc43a0d2d29 "Successfully Removed the workflow with "
; jstr jls_1df2980e2ab80c7e "Failed to remove workflow with "
; jstr jls_3856cfbe7d1ed254 " from "
; jstr jls_4be441cccad791f6 "New User Successfully added to the Users Table"
; jstr jls_72fe0aa44e7530a7 "Updated WorkFlow Successfully"
; jstr jls_8afcdafdfdcc2862 "delete()"
; jstr jls_8e12c91677b3b3df "= "
; jstr jls_8e5a2257d61db965 "add()"
; jstr jls_be79f0ae2358e83d "Failed to add User"
; jstr jls_dc25fef7d2a30155 "Failed to update WorkFlow"
; jstr jls_f0d807072ef7541b "Failed to get data from workflowinterface to set error string"
; jstr jls_f469e410ff8a1f94 "update()"

