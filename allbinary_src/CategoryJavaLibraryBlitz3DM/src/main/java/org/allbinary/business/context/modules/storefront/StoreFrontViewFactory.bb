; jpackage org.allbinary.business.context.modules.storefront
; jclass StoreFrontViewFactory extends Object
; jfield StoreFrontViewFactory logUtil
Global StoreFrontViewFactory__sinit% = 0
Function StoreFrontViewFactory__clinit%()
    If (StoreFrontViewFactory__sinit <> 0) Then
        Return 0
    EndIf
    StoreFrontViewFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function StoreFrontViewFactory__initFields%(this%)
    StoreFrontViewFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreFrontViewFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontViewFactory__initFields(this)
    Return 0
    Return 0
End Function
Function StoreFrontViewFactory__new_0%()
    Local this%
    StoreFrontViewFactory__clinit()
    this = jnew(jcid_StoreFrontViewFactory, jsize_StoreFrontViewFactory)
    StoreFrontViewFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreFrontViewFactory__s_getInstance_1__pS%(p_storeName%)
    Local l_storeName%, l_logUtil%, l_storeFronts%, jt_0%, l_e%, l_commonStrings%
    StoreFrontViewFactory__clinit()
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
        Return StoreFrontView__new_1(jm_getStoreFrontInterface_1__hS(l_storeFronts, l_storeName))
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

