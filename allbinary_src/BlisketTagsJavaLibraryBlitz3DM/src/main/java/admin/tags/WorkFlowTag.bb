; jpackage admin.tags
; jclass WorkFlowTag extends TableTag
Global WorkFlowTag__sinit% = 0
Function WorkFlowTag__clinit%()
    If (WorkFlowTag__sinit <> 0) Then
        Return 0
    EndIf
    WorkFlowTag__sinit = 1
    TableTag__clinit()
    Return 0
    Return 0
End Function
Function WorkFlowTag__initFields%(this%)
    Return 0
    Return 0
End Function
Function WorkFlowTag__init_0%(this%)
    TableTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkFlowTag__initFields(this)
    jm_setTagHelperFactory_1__hO(this, WorkFlowHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTagRequestHelperFactory_1__hO(this, WorkFlowHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkFlowTag__new_0%()
    Local this%
    WorkFlowTag__clinit()
    this = jnew(jcid_WorkFlowTag, jsize_WorkFlowTag)
    WorkFlowTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

