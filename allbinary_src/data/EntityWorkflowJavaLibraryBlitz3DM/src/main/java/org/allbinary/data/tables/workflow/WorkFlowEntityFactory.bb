; jpackage org.allbinary.data.tables.workflow
; jclass WorkFlowEntityFactory extends Object
; jfield WorkFlowEntityFactory logUtil
Global WorkFlowEntityFactory__sinit% = 0
Global WorkFlowEntityFactory__sv_instance% = 0
Function WorkFlowEntityFactory__sget_instance%()
    WorkFlowEntityFactory__clinit()
    Return WorkFlowEntityFactory__sv_instance
    Return 0
End Function
Function WorkFlowEntityFactory__sset_instance%(v%)
    WorkFlowEntityFactory__clinit()
    WorkFlowEntityFactory__sv_instance = v
    Return v
    Return 0
End Function
Function WorkFlowEntityFactory__clinit%()
    If (WorkFlowEntityFactory__sinit <> 0) Then
        Return 0
    EndIf
    WorkFlowEntityFactory__sinit = 1
    Object__clinit()
    WorkFlowEntityFactory__sv_instance = WorkFlowEntityFactory__new_0()
    Return 0
    Return 0
End Function
Function WorkFlowEntityFactory__initFields%(this%)
    WorkFlowEntityFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkFlowEntityFactory__s_getInstance_0%()
    WorkFlowEntityFactory__clinit()
    Return WorkFlowEntityFactory__sget_instance()
    Return 0
    Return 0
End Function
Function WorkFlowEntityFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkFlowEntityFactory__initFields(this)
    Return 0
    Return 0
End Function
Function WorkFlowEntityFactory__new_0%()
    Local this%
    WorkFlowEntityFactory__clinit()
    this = jnew(jcid_WorkFlowEntityFactory, jsize_WorkFlowEntityFactory)
    WorkFlowEntityFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WorkFlowEntityFactory__m_create2_0%(this%)
    Local jt_0%, l_e%, l_commonStrings%
    Repeat
        Return WorkFlowEntity__new_0()
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_ENTITYFACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(WorkFlowEntityFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

