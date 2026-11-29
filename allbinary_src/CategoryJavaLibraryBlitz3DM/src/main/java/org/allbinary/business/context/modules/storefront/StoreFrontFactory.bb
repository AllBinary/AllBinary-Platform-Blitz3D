; jpackage org.allbinary.business.context.modules.storefront
; jclass StoreFrontFactory extends Object
Global StoreFrontFactory__sinit% = 0
Function StoreFrontFactory__clinit%()
    If (StoreFrontFactory__sinit <> 0) Then
        Return 0
    EndIf
    StoreFrontFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function StoreFrontFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function StoreFrontFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontFactory__initFields(this)
    Return 0
    Return 0
End Function
Function StoreFrontFactory__new_0%()
    Local this%
    StoreFrontFactory__clinit()
    this = jnew(jcid_StoreFrontFactory, jsize_StoreFrontFactory)
    StoreFrontFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreFrontFactory__s_getInstance_1__pS%(p_storeName%)
    Local l_storeName%, l_logUtil%, l_storeFronts%, jt_0%, l_e%, l_commonStrings%
    StoreFrontFactory__clinit()
    l_storeName = p_storeName
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_storeFronts = jm_getStoreFrontsEntityInstance_0(StoreFrontsEntityFactory__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_getStoreFrontInterface_1__hS(l_storeFronts, l_storeName)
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_FACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSSSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), jr_str(jls_1f16f148f241b079), jgetf_GET_INSTANCE(l_commonStrings), l_e)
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
; jstr jls_1f16f148f241b079 "StoreFrontFactory"

