; jpackage org.allbinary.game.configuration.event
; jclass GameFeatureEvent extends AllBinaryEventObject
; jfield GameFeatureEvent whatChanged
Global GameFeatureEvent__sinit% = 0
Function GameFeatureEvent__clinit%()
    If (GameFeatureEvent__sinit <> 0) Then
        Return 0
    EndIf
    GameFeatureEvent__sinit = 1
    AllBinaryEventObject__clinit()
    Return 0
    Return 0
End Function
Function GameFeatureEvent__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameFeatureEvent__init_2%(this%, p_anyType%, p_whatChanged%)
    Local l_anyType%, l_whatChanged%
    l_anyType = p_anyType
    l_whatChanged = p_whatChanged
    AllBinaryEventObject__init_1(this, l_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameFeatureEvent__initFields(this)
    GameFeatureEvent__uset_whatChanged(this, l_whatChanged)
    Return 0
    Return 0
End Function
Function GameFeatureEvent__new_2%(p_anyType%, p_whatChanged%)
    Local this%
    GameFeatureEvent__clinit()
    this = jnew(jcid_GameFeatureEvent, jsize_GameFeatureEvent)
    GameFeatureEvent__init_2(this, p_anyType, p_whatChanged)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameFeatureEvent__m_getWhatChanged_0%(this%)
    Return GameFeatureEvent__uget_whatChanged(this)
    Return 0
    Return 0
End Function
Function GameFeatureEvent__m_getGameOption_0%(this%)
    Return jm_getSource_0(this)
    Return 0
    Return 0
End Function

