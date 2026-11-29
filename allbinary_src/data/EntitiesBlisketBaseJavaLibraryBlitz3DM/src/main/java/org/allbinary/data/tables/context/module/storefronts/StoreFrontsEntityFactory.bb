; jpackage org.allbinary.data.tables.context.module.storefronts
; jclass StoreFrontsEntityFactory extends Object
; jfield StoreFrontsEntityFactory logUtil
Global StoreFrontsEntityFactory__sinit% = 0
Global StoreFrontsEntityFactory__sv_instance% = 0
Function StoreFrontsEntityFactory__sget_instance%()
    StoreFrontsEntityFactory__clinit()
    Return StoreFrontsEntityFactory__sv_instance
    Return 0
End Function
Function StoreFrontsEntityFactory__sset_instance%(v%)
    StoreFrontsEntityFactory__clinit()
    StoreFrontsEntityFactory__sv_instance = v
    Return v
    Return 0
End Function
Function StoreFrontsEntityFactory__clinit%()
    If (StoreFrontsEntityFactory__sinit <> 0) Then
        Return 0
    EndIf
    StoreFrontsEntityFactory__sinit = 1
    Object__clinit()
    StoreFrontsEntityFactory__sv_instance = StoreFrontsEntityFactory__new_0()
    Return 0
    Return 0
End Function
Function StoreFrontsEntityFactory__initFields%(this%)
    StoreFrontsEntityFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreFrontsEntityFactory__s_getInstance_0%()
    StoreFrontsEntityFactory__clinit()
    Return StoreFrontsEntityFactory__sget_instance()
    Return 0
    Return 0
End Function
Function StoreFrontsEntityFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontsEntityFactory__initFields(this)
    Return 0
    Return 0
End Function
Function StoreFrontsEntityFactory__new_0%()
    Local this%
    StoreFrontsEntityFactory__clinit()
    this = jnew(jcid_StoreFrontsEntityFactory, jsize_StoreFrontsEntityFactory)
    StoreFrontsEntityFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreFrontsEntityFactory__m_getStoreFrontsEntityInstance_0%(this%)
    Local jt_0%, l_e%, l_commonStrings%
    Repeat
        Return StoreFrontsEntity__new_0()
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
            jm_put_4__hSOSU(StoreFrontsEntityFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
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

