; jpackage org.allbinary.data.tables.user.commerce.inventory.item
; jclass InventoryEntityFactory extends Object
; jfield InventoryEntityFactory logUtil
Global InventoryEntityFactory__sinit% = 0
Global InventoryEntityFactory__sv_instance% = 0
Function InventoryEntityFactory__sget_instance%()
    InventoryEntityFactory__clinit()
    Return InventoryEntityFactory__sv_instance
    Return 0
End Function
Function InventoryEntityFactory__sset_instance%(v%)
    InventoryEntityFactory__clinit()
    InventoryEntityFactory__sv_instance = v
    Return v
    Return 0
End Function
Function InventoryEntityFactory__clinit%()
    If (InventoryEntityFactory__sinit <> 0) Then
        Return 0
    EndIf
    InventoryEntityFactory__sinit = 1
    Object__clinit()
    InventoryEntityFactory__sv_instance = InventoryEntityFactory__new_0()
    Return 0
    Return 0
End Function
Function InventoryEntityFactory__initFields%(this%)
    InventoryEntityFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InventoryEntityFactory__s_getInstance_0%()
    InventoryEntityFactory__clinit()
    Return InventoryEntityFactory__sget_instance()
    Return 0
    Return 0
End Function
Function InventoryEntityFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventoryEntityFactory__initFields(this)
    Return 0
    Return 0
End Function
Function InventoryEntityFactory__new_0%()
    Local this%
    InventoryEntityFactory__clinit()
    this = jnew(jcid_InventoryEntityFactory, jsize_InventoryEntityFactory)
    InventoryEntityFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InventoryEntityFactory__m_getInventoryEntityInstance_0%(this%)
    Local jt_0%, l_e%, l_commonStrings%
    Repeat
        Return InventoryEntity__new_0()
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
            jm_put_4__hSOSU(InventoryEntityFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_d09348500ce1489d), l_e)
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
; jstr jls_d09348500ce1489d "getInventoryEntityInstance()"

