; jpackage org.allbinary.business.context.modules.storefronts
; jclass BasicStoreFrontFactory extends Object
; jfield BasicStoreFrontFactory logUtil
Global BasicStoreFrontFactory__sinit% = 0
Global BasicStoreFrontFactory__sv_instance% = 0
Function BasicStoreFrontFactory__sget_instance%()
    BasicStoreFrontFactory__clinit()
    Return BasicStoreFrontFactory__sv_instance
    Return 0
End Function
Function BasicStoreFrontFactory__sset_instance%(v%)
    BasicStoreFrontFactory__clinit()
    BasicStoreFrontFactory__sv_instance = v
    Return v
    Return 0
End Function
Function BasicStoreFrontFactory__clinit%()
    If (BasicStoreFrontFactory__sinit <> 0) Then
        Return 0
    EndIf
    BasicStoreFrontFactory__sinit = 1
    Object__clinit()
    BasicStoreFrontFactory__sv_instance = BasicStoreFrontFactory__new_0()
    Return 0
    Return 0
End Function
Function BasicStoreFrontFactory__initFields%(this%)
    BasicStoreFrontFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicStoreFrontFactory__s_getInstance_0%()
    BasicStoreFrontFactory__clinit()
    Return BasicStoreFrontFactory__sget_instance()
    Return 0
    Return 0
End Function
Function BasicStoreFrontFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicStoreFrontFactory__initFields(this)
    Return 0
    Return 0
End Function
Function BasicStoreFrontFactory__new_0%()
    Local this%
    BasicStoreFrontFactory__clinit()
    this = jnew(jcid_BasicStoreFrontFactory, jsize_BasicStoreFrontFactory)
    BasicStoreFrontFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicStoreFrontFactory__m_getInstance_1__pS%(this%, p_storeName%)
    Local l_storeName%, l_storeFronts%, jt_0%, l_e%, l_commonStrings%
    l_storeName = p_storeName
    Repeat
        l_storeFronts = BasicStoreFrontsEntity__new_0()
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_FACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_commonStrings = CommonStrings__s_getInstance_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSOSU(BasicStoreFrontFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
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

