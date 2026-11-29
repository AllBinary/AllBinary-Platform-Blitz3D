; jpackage org.allbinary.data.tables.user.commerce.inventory.item.options
; jclass XmlOptionItemsEntityFactory extends Object
; jfield XmlOptionItemsEntityFactory logUtil
Global XmlOptionItemsEntityFactory__sinit% = 0
Global XmlOptionItemsEntityFactory__sv_instance% = 0
Function XmlOptionItemsEntityFactory__sget_instance%()
    XmlOptionItemsEntityFactory__clinit()
    Return XmlOptionItemsEntityFactory__sv_instance
    Return 0
End Function
Function XmlOptionItemsEntityFactory__sset_instance%(v%)
    XmlOptionItemsEntityFactory__clinit()
    XmlOptionItemsEntityFactory__sv_instance = v
    Return v
    Return 0
End Function
Function XmlOptionItemsEntityFactory__clinit%()
    If (XmlOptionItemsEntityFactory__sinit <> 0) Then
        Return 0
    EndIf
    XmlOptionItemsEntityFactory__sinit = 1
    Object__clinit()
    XmlOptionItemsEntityFactory__sv_instance = XmlOptionItemsEntityFactory__new_0()
    Return 0
    Return 0
End Function
Function XmlOptionItemsEntityFactory__initFields%(this%)
    XmlOptionItemsEntityFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function XmlOptionItemsEntityFactory__s_getInstance_0%()
    XmlOptionItemsEntityFactory__clinit()
    Return XmlOptionItemsEntityFactory__sget_instance()
    Return 0
    Return 0
End Function
Function XmlOptionItemsEntityFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    XmlOptionItemsEntityFactory__initFields(this)
    Return 0
    Return 0
End Function
Function XmlOptionItemsEntityFactory__new_0%()
    Local this%
    XmlOptionItemsEntityFactory__clinit()
    this = jnew(jcid_XmlOptionItemsEntityFactory, jsize_XmlOptionItemsEntityFactory)
    XmlOptionItemsEntityFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function XmlOptionItemsEntityFactory__m_getXmlOptionItemsEntityInstance_0%(this%)
    Local jt_0%, l_e%, l_commonStrings%
    Repeat
        Return XmlOptionItemsEntity__new_0()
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
            jm_put_4__hSOSU(XmlOptionItemsEntityFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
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

