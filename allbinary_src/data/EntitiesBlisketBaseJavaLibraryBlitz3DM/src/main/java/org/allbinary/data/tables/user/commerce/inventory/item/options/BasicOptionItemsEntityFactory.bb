; jpackage org.allbinary.data.tables.user.commerce.inventory.item.options
; jclass BasicOptionItemsEntityFactory extends Object
; jfield BasicOptionItemsEntityFactory logUtil
Global BasicOptionItemsEntityFactory__sinit% = 0
Global BasicOptionItemsEntityFactory__sv_instance% = 0
Function BasicOptionItemsEntityFactory__sget_instance%()
    BasicOptionItemsEntityFactory__clinit()
    Return BasicOptionItemsEntityFactory__sv_instance
    Return 0
End Function
Function BasicOptionItemsEntityFactory__sset_instance%(v%)
    BasicOptionItemsEntityFactory__clinit()
    BasicOptionItemsEntityFactory__sv_instance = v
    Return v
    Return 0
End Function
Function BasicOptionItemsEntityFactory__clinit%()
    If (BasicOptionItemsEntityFactory__sinit <> 0) Then
        Return 0
    EndIf
    BasicOptionItemsEntityFactory__sinit = 1
    Object__clinit()
    BasicOptionItemsEntityFactory__sv_instance = BasicOptionItemsEntityFactory__new_0()
    Return 0
    Return 0
End Function
Function BasicOptionItemsEntityFactory__initFields%(this%)
    BasicOptionItemsEntityFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicOptionItemsEntityFactory__s_getInstance_0%()
    BasicOptionItemsEntityFactory__clinit()
    Return BasicOptionItemsEntityFactory__sget_instance()
    Return 0
    Return 0
End Function
Function BasicOptionItemsEntityFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicOptionItemsEntityFactory__initFields(this)
    Return 0
    Return 0
End Function
Function BasicOptionItemsEntityFactory__new_0%()
    Local this%
    BasicOptionItemsEntityFactory__clinit()
    this = jnew(jcid_BasicOptionItemsEntityFactory, jsize_BasicOptionItemsEntityFactory)
    BasicOptionItemsEntityFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicOptionItemsEntityFactory__m_getBasicOptionItemsEntityInstance_0%(this%)
    Local jt_0%, l_e%, l_commonStrings%
    Repeat
        Return BasicOptionItemsEntity__new_0()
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
            jm_put_4__hSOSU(BasicOptionItemsEntityFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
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

