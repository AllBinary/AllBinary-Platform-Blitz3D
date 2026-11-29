; jpackage org.allbinary.logic.system.security.licensing
; jclass ThirdPartyInApplicationPurchase extends Object implements ThirdPartyInApplicationPurchaseInterface
Global ThirdPartyInApplicationPurchase__sinit% = 0
Function ThirdPartyInApplicationPurchase__clinit%()
    If (ThirdPartyInApplicationPurchase__sinit <> 0) Then
        Return 0
    EndIf
    ThirdPartyInApplicationPurchase__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ThirdPartyInApplicationPurchase__initFields%(this%)
    Return 0
    Return 0
End Function
Function ThirdPartyInApplicationPurchase__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ThirdPartyInApplicationPurchase__initFields(this)
    Return 0
End Function
Function ThirdPartyInApplicationPurchase__new_0%()
    Local this%
    ThirdPartyInApplicationPurchase__clinit()
    this = jnew(jcid_ThirdPartyInApplicationPurchase, jsize_ThirdPartyInApplicationPurchase)
    ThirdPartyInApplicationPurchase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ThirdPartyInApplicationPurchase__m_isPurchased_1__pO%(this%, p_lockableFeature%)
    Local l_lockableFeature%
    l_lockableFeature = p_lockableFeature
    Return 0
    Return 0
    Return 0
End Function
Function ThirdPartyInApplicationPurchase__m_onCreate_2__pOO%(this%, p_anyType%, p_stateObject%)
    Local l_anyType%, l_stateObject%
    l_anyType = p_anyType
    l_stateObject = p_stateObject
    Return 0
    Return 0
End Function
Function ThirdPartyInApplicationPurchase__m_onDestroy_0%(this%)
    Return 0
    Return 0
End Function
Function ThirdPartyInApplicationPurchase__m_onStart_0%(this%)
    Return 0
    Return 0
End Function
Function ThirdPartyInApplicationPurchase__m_onActivityResult_3__pIIO%(this%, p_requestCode%, p_resultCode%, p_dataObject%)
    Local l_requestCode%, l_resultCode%, l_dataObject%
    l_requestCode = p_requestCode
    l_resultCode = p_resultCode
    l_dataObject = p_dataObject
    Return 0
    Return 0
End Function
Function ThirdPartyInApplicationPurchase__m_onSaveInstanceState_1__pO%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    Return 0
    Return 0
End Function
Function ThirdPartyInApplicationPurchase__m_onStop_0%(this%)
    Return 0
    Return 0
End Function
Function ThirdPartyInApplicationPurchase__m_requestPurchase_1__pO%(this%, p_lockableFeature%)
    Local l_lockableFeature%
    l_lockableFeature = p_lockableFeature
    Return 0
    Return 0
End Function
Function ThirdPartyInApplicationPurchase__m_requestReceipts_0%(this%)
    Return 0
    Return 0
End Function
Function ThirdPartyInApplicationPurchase__m_add_1__pO%(this%, p_lockableFeature%)
    Local l_lockableFeature%
    l_lockableFeature = p_lockableFeature
    Return 0
    Return 0
End Function
Function ThirdPartyInApplicationPurchase__m_getUserName_0%(this%)
    Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function ThirdPartyInApplicationPurchase__m_isEnabled_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function ThirdPartyInApplicationPurchase__m_requestProducts_0%(this%)
    Return 0
    Return 0
End Function

