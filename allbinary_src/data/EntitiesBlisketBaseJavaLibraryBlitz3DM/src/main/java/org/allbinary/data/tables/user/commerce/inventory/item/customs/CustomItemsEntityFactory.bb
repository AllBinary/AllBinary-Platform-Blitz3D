; jpackage org.allbinary.data.tables.user.commerce.inventory.item.customs
; jclass CustomItemsEntityFactory extends Object
; jfield CustomItemsEntityFactory logUtil
Global CustomItemsEntityFactory__sinit% = 0
Global CustomItemsEntityFactory__sv_instance% = 0
Function CustomItemsEntityFactory__sget_instance%()
    CustomItemsEntityFactory__clinit()
    Return CustomItemsEntityFactory__sv_instance
    Return 0
End Function
Function CustomItemsEntityFactory__sset_instance%(v%)
    CustomItemsEntityFactory__clinit()
    CustomItemsEntityFactory__sv_instance = v
    Return v
    Return 0
End Function
Function CustomItemsEntityFactory__clinit%()
    If (CustomItemsEntityFactory__sinit <> 0) Then
        Return 0
    EndIf
    CustomItemsEntityFactory__sinit = 1
    Object__clinit()
    CustomItemsEntityFactory__sv_instance = CustomItemsEntityFactory__new_0()
    Return 0
    Return 0
End Function
Function CustomItemsEntityFactory__initFields%(this%)
    CustomItemsEntityFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomItemsEntityFactory__s_getInstance_0%()
    CustomItemsEntityFactory__clinit()
    Return CustomItemsEntityFactory__sget_instance()
    Return 0
    Return 0
End Function
Function CustomItemsEntityFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomItemsEntityFactory__initFields(this)
    Return 0
    Return 0
End Function
Function CustomItemsEntityFactory__new_0%()
    Local this%
    CustomItemsEntityFactory__clinit()
    this = jnew(jcid_CustomItemsEntityFactory, jsize_CustomItemsEntityFactory)
    CustomItemsEntityFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CustomItemsEntityFactory__m_getCustomItemsEntityInstance_0%(this%)
    Local jt_0%, l_e%, l_commonStrings%
    Repeat
        Return CustomItemsEntity__new_0()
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
            jm_put_4__hSOSU(CustomItemsEntityFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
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

