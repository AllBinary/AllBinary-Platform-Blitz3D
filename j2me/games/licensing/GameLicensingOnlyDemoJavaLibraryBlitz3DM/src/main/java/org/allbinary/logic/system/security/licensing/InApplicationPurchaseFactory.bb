; jpackage org.allbinary.logic.system.security.licensing
; jclass InApplicationPurchaseFactory extends Object
Global InApplicationPurchaseFactory__sinit% = 0
Global InApplicationPurchaseFactory__sv_instance% = 0
Function InApplicationPurchaseFactory__sget_instance%()
    InApplicationPurchaseFactory__clinit()
    Return InApplicationPurchaseFactory__sv_instance
    Return 0
End Function
Function InApplicationPurchaseFactory__sset_instance%(v%)
    InApplicationPurchaseFactory__clinit()
    InApplicationPurchaseFactory__sv_instance = v
    Return v
    Return 0
End Function
Function InApplicationPurchaseFactory__clinit%()
    If (InApplicationPurchaseFactory__sinit <> 0) Then
        Return 0
    EndIf
    InApplicationPurchaseFactory__sinit = 1
    Object__clinit()
    InApplicationPurchaseFactory__sv_instance = InApplicationPurchaseFactory__new_0()
    Return 0
    Return 0
End Function
Function InApplicationPurchaseFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function InApplicationPurchaseFactory__s_getInstance_0%()
    InApplicationPurchaseFactory__clinit()
    Return InApplicationPurchaseFactory__sget_instance()
    Return 0
    Return 0
End Function
Function InApplicationPurchaseFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InApplicationPurchaseFactory__initFields(this)
    Return 0
    Return 0
End Function
Function InApplicationPurchaseFactory__new_0%()
    Local this%
    InApplicationPurchaseFactory__clinit()
    this = jnew(jcid_InApplicationPurchaseFactory, jsize_InApplicationPurchaseFactory)
    InApplicationPurchaseFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InApplicationPurchaseFactory__m_init_2__pOO%(this%, p_anyType%, p_stateObject%)
    Local l_anyType%, l_stateObject%
    l_anyType = p_anyType
    l_stateObject = p_stateObject
    Return 0
    Return 0
End Function
Function InApplicationPurchaseFactory__m_onCreate_2__pOO%(this%, p_anyType%, p_stateObject%)
    Local l_anyType%, l_stateObject%
    l_anyType = p_anyType
    l_stateObject = p_stateObject
    Return 0
    Return 0
End Function
Function InApplicationPurchaseFactory__m_onStart_0%(this%)
    Return 0
    Return 0
End Function
Function InApplicationPurchaseFactory__m_onResult_3__pIIO%(this%, p_requestCode%, p_resultCode%, p_data%)
    Local l_requestCode%, l_resultCode%, l_data%
    l_requestCode = p_requestCode
    l_resultCode = p_resultCode
    l_data = p_data
    Return 0
    Return 0
End Function
Function InApplicationPurchaseFactory__m_onSaveState_1__pO%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    Return 0
    Return 0
End Function
Function InApplicationPurchaseFactory__m_onStop_0%(this%)
    Return 0
    Return 0
End Function
Function InApplicationPurchaseFactory__m_onDestroy_0%(this%)
    Return 0
    Return 0
End Function
Function InApplicationPurchaseFactory__m_purchase_1__pO%(this%, p_lockableFeature%)
    Local l_lockableFeature%
    l_lockableFeature = p_lockableFeature
    Return 0
    Return 0
End Function
Function InApplicationPurchaseFactory__m_isPurchased_1__pO%(this%, p_lockableFeature%)
    Local l_lockableFeature%
    l_lockableFeature = p_lockableFeature
    Return 0
    Return 0
    Return 0
End Function
Function InApplicationPurchaseFactory__m_add_1__pO%(this%, p_lockableFeature%)
    Local l_lockableFeature%
    l_lockableFeature = p_lockableFeature
    Return 0
    Return 0
End Function
Function InApplicationPurchaseFactory__m_getUserName_0%(this%)
    Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function InApplicationPurchaseFactory__m_isEnabled_0%(this%)
    Return 0
    Return 0
    Return 0
End Function

