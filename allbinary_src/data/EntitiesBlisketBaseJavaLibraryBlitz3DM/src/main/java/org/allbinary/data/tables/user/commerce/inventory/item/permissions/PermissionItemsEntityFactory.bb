; jpackage org.allbinary.data.tables.user.commerce.inventory.item.permissions
; jclass PermissionItemsEntityFactory extends Object
; jfield PermissionItemsEntityFactory logUtil
Global PermissionItemsEntityFactory__sinit% = 0
Global PermissionItemsEntityFactory__sv_instance% = 0
Function PermissionItemsEntityFactory__sget_instance%()
    PermissionItemsEntityFactory__clinit()
    Return PermissionItemsEntityFactory__sv_instance
    Return 0
End Function
Function PermissionItemsEntityFactory__sset_instance%(v%)
    PermissionItemsEntityFactory__clinit()
    PermissionItemsEntityFactory__sv_instance = v
    Return v
    Return 0
End Function
Function PermissionItemsEntityFactory__clinit%()
    If (PermissionItemsEntityFactory__sinit <> 0) Then
        Return 0
    EndIf
    PermissionItemsEntityFactory__sinit = 1
    Object__clinit()
    PermissionItemsEntityFactory__sv_instance = PermissionItemsEntityFactory__new_0()
    Return 0
    Return 0
End Function
Function PermissionItemsEntityFactory__initFields%(this%)
    PermissionItemsEntityFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PermissionItemsEntityFactory__s_getInstance_0%()
    PermissionItemsEntityFactory__clinit()
    Return PermissionItemsEntityFactory__sget_instance()
    Return 0
    Return 0
End Function
Function PermissionItemsEntityFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PermissionItemsEntityFactory__initFields(this)
    Return 0
    Return 0
End Function
Function PermissionItemsEntityFactory__new_0%()
    Local this%
    PermissionItemsEntityFactory__clinit()
    this = jnew(jcid_PermissionItemsEntityFactory, jsize_PermissionItemsEntityFactory)
    PermissionItemsEntityFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PermissionItemsEntityFactory__s_getPermissionItemsEntityInstance_0%()
    Local l_logUtil%, jt_0%, l_e%, l_commonStrings%
    PermissionItemsEntityFactory__clinit()
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        Return PermissionItemsEntity__new_0()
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
            jm_put_4__hSSSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), jr_str(jls_c83df75b7816c863), jgetf_GET_INSTANCE(l_commonStrings), l_e)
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
; jstr jls_c83df75b7816c863 "PermissionItemsEntityFactory"

