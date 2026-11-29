; jpackage org.allbinary.data.tables.user.commerce.inventory.item.special
; jclass SpecialItemsEntityFactory extends Object
; jfield SpecialItemsEntityFactory logUtil
Global SpecialItemsEntityFactory__sinit% = 0
Global SpecialItemsEntityFactory__sv_instance% = 0
Function SpecialItemsEntityFactory__sget_instance%()
    SpecialItemsEntityFactory__clinit()
    Return SpecialItemsEntityFactory__sv_instance
    Return 0
End Function
Function SpecialItemsEntityFactory__sset_instance%(v%)
    SpecialItemsEntityFactory__clinit()
    SpecialItemsEntityFactory__sv_instance = v
    Return v
    Return 0
End Function
Function SpecialItemsEntityFactory__clinit%()
    If (SpecialItemsEntityFactory__sinit <> 0) Then
        Return 0
    EndIf
    SpecialItemsEntityFactory__sinit = 1
    Object__clinit()
    SpecialItemsEntityFactory__sv_instance = SpecialItemsEntityFactory__new_0()
    Return 0
    Return 0
End Function
Function SpecialItemsEntityFactory__initFields%(this%)
    SpecialItemsEntityFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SpecialItemsEntityFactory__s_getInstance_0%()
    SpecialItemsEntityFactory__clinit()
    Return SpecialItemsEntityFactory__sget_instance()
    Return 0
    Return 0
End Function
Function SpecialItemsEntityFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SpecialItemsEntityFactory__initFields(this)
    Return 0
    Return 0
End Function
Function SpecialItemsEntityFactory__new_0%()
    Local this%
    SpecialItemsEntityFactory__clinit()
    this = jnew(jcid_SpecialItemsEntityFactory, jsize_SpecialItemsEntityFactory)
    SpecialItemsEntityFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SpecialItemsEntityFactory__m_getSpecialItemsEntityInstance_0%(this%)
    Local jt_0%, l_e%, l_commonStrings%
    Repeat
        Return SpecialItemsEntity__new_0()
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
            jm_put_4__hSOSU(SpecialItemsEntityFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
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

