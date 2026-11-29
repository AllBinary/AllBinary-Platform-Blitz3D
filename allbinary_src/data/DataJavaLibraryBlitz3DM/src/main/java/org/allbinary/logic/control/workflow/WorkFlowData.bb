; jpackage org.allbinary.logic.control.workflow
; jclass WorkFlowData extends Object
; jfield WorkFlowData WORKFLOWS WORKFLOW NAME DATA
Global WorkFlowData__sinit% = 0
Global WorkFlowData__sv_instance% = 0
Function WorkFlowData__sget_instance%()
    WorkFlowData__clinit()
    Return WorkFlowData__sv_instance
    Return 0
End Function
Function WorkFlowData__sset_instance%(v%)
    WorkFlowData__clinit()
    WorkFlowData__sv_instance = v
    Return v
    Return 0
End Function
Function WorkFlowData__clinit%()
    If (WorkFlowData__sinit <> 0) Then
        Return 0
    EndIf
    WorkFlowData__sinit = 1
    Object__clinit()
    WorkFlowData__sv_instance = WorkFlowData__new_0()
    Return 0
    Return 0
End Function
Function WorkFlowData__initFields%(this%)
    WorkFlowData__uset_WORKFLOWS(this, jr_str(jls_1d1936ed6bce8d3f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkFlowData__uset_WORKFLOW(this, jr_str(jls_7337e0594a0b1b28))
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkFlowData__uset_NAME(this, jr_str(jls_8c94af4d39541fb5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkFlowData__uset_DATA(this, jr_str(jls_d30aaa2b88e0cde6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkFlowData__s_getInstance_0%()
    WorkFlowData__clinit()
    Return WorkFlowData__sget_instance()
    Return 0
    Return 0
End Function
Function WorkFlowData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkFlowData__initFields(this)
    Return 0
    Return 0
End Function
Function WorkFlowData__new_0%()
    Local this%
    WorkFlowData__clinit()
    this = jnew(jcid_WorkFlowData, jsize_WorkFlowData)
    WorkFlowData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_1d1936ed6bce8d3f "WORKFLOWS"
; jstr jls_7337e0594a0b1b28 "WORKFLOW"
; jstr jls_8c94af4d39541fb5 "WORKFLOW_NAME"
; jstr jls_d30aaa2b88e0cde6 "WORKFLOW_DATA"

