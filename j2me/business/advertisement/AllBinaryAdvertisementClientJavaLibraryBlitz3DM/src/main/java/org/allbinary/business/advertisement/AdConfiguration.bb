; jpackage org.allbinary.business.advertisement
; jclass AdConfiguration extends Object
; jfield AdConfiguration INNERACTIVE LEADBOLT ADMOB
Global AdConfiguration__sinit% = 0
Function AdConfiguration__clinit%()
    If (AdConfiguration__sinit <> 0) Then
        Return 0
    EndIf
    AdConfiguration__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AdConfiguration__initFields%(this%)
    Return 0
    Return 0
End Function
Function AdConfiguration__init_1%(this%, p_advertIdArray%)
    Local l_advertIdArray%
    l_advertIdArray = p_advertIdArray
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdConfiguration__initFields(this)
    AdConfiguration__uset_INNERACTIVE(this, jr_aget(l_advertIdArray, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdConfiguration__uset_ADMOB(this, jr_aget(l_advertIdArray, 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdConfiguration__uset_LEADBOLT(this, jr_aget(l_advertIdArray, 2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdConfiguration__new_1%(p_advertIdArray%)
    Local this%
    AdConfiguration__clinit()
    this = jnew(jcid_AdConfiguration, jsize_AdConfiguration)
    AdConfiguration__init_1(this, p_advertIdArray)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AdConfiguration__m_getValidAdSpots_0%(this%)
    Return jr_newArray(0)
    Return 0
    Return 0
End Function
Function AdConfiguration__m_process_1__pO%(this%, p_gameState%)
    Local l_gameState%
    l_gameState = p_gameState
    Return 0
    Return 0
End Function
Function AdConfiguration__m_processDemo_1__pI%(this%, p_state%)
    Local l_state%
    l_state = p_state
    Return 0
    Return 0
End Function
Function AdConfiguration__m_setShowAds_0%(this%)
    Return 0
    Return 0
End Function
Function AdConfiguration__m_setToggleAds_1__pZ%(this%, p_showAds%)
    Local l_showAds%
    l_showAds = p_showAds
    Return 0
    Return 0
End Function
Function AdConfiguration__m_isShowAds_0%(this%)
    Return 1
    Return 0
    Return 0
End Function

