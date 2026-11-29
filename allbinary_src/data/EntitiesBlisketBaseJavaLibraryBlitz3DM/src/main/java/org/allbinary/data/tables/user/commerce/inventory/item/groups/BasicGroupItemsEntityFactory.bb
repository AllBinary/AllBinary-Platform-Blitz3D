; jpackage org.allbinary.data.tables.user.commerce.inventory.item.groups
; jclass BasicGroupItemsEntityFactory extends Object
; jfield BasicGroupItemsEntityFactory logUtil
Global BasicGroupItemsEntityFactory__sinit% = 0
Global BasicGroupItemsEntityFactory__sv_instance% = 0
Function BasicGroupItemsEntityFactory__sget_instance%()
    BasicGroupItemsEntityFactory__clinit()
    Return BasicGroupItemsEntityFactory__sv_instance
    Return 0
End Function
Function BasicGroupItemsEntityFactory__sset_instance%(v%)
    BasicGroupItemsEntityFactory__clinit()
    BasicGroupItemsEntityFactory__sv_instance = v
    Return v
    Return 0
End Function
Function BasicGroupItemsEntityFactory__clinit%()
    If (BasicGroupItemsEntityFactory__sinit <> 0) Then
        Return 0
    EndIf
    BasicGroupItemsEntityFactory__sinit = 1
    Object__clinit()
    BasicGroupItemsEntityFactory__sv_instance = BasicGroupItemsEntityFactory__new_0()
    Return 0
    Return 0
End Function
Function BasicGroupItemsEntityFactory__initFields%(this%)
    BasicGroupItemsEntityFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicGroupItemsEntityFactory__s_getInstance_0%()
    BasicGroupItemsEntityFactory__clinit()
    Return BasicGroupItemsEntityFactory__sget_instance()
    Return 0
    Return 0
End Function
Function BasicGroupItemsEntityFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicGroupItemsEntityFactory__initFields(this)
    Return 0
    Return 0
End Function
Function BasicGroupItemsEntityFactory__new_0%()
    Local this%
    BasicGroupItemsEntityFactory__clinit()
    this = jnew(jcid_BasicGroupItemsEntityFactory, jsize_BasicGroupItemsEntityFactory)
    BasicGroupItemsEntityFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicGroupItemsEntityFactory__m_getBasicGroupItemsEntityInstance_0%(this%)
    Local jt_0%, l_e%, l_commonStrings%
    Repeat
        Return BasicGroupItemsEntity__new_0()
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
            jm_put_4__hSOSU(BasicGroupItemsEntityFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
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

