; jpackage org.allbinary.game.configuration.event
; jclass GameInitializedEvent extends AllBinaryEventObject
; jfield GameInitializedEvent resourceLoadingLevel level
Global GameInitializedEvent__sinit% = 0
Function GameInitializedEvent__clinit%()
    If (GameInitializedEvent__sinit <> 0) Then
        Return 0
    EndIf
    GameInitializedEvent__sinit = 1
    AllBinaryEventObject__clinit()
    Return 0
    Return 0
End Function
Function GameInitializedEvent__initFields%(this%)
    GameInitializedEvent__uset_resourceLoadingLevel(this, jgetf_LEVEL(ResourceLoadingLevelFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameInitializedEvent__init_1%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    AllBinaryEventObject__init_1(this, l_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInitializedEvent__initFields(this)
    Return 0
    Return 0
End Function
Function GameInitializedEvent__new_1%(p_anyType%)
    Local this%
    GameInitializedEvent__clinit()
    this = jnew(jcid_GameInitializedEvent, jsize_GameInitializedEvent)
    GameInitializedEvent__init_1(this, p_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameInitializedEvent__m_setLevel_1__pI%(this%, p_level%)
    Local l_level%
    l_level = p_level
    GameInitializedEvent__uset_level(this, l_level)
    GameInitializedEvent__uset_resourceLoadingLevel(this, jgetf_LEVEL(ResourceLoadingLevelFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameInitializedEvent__m_getLevel_0%(this%)
    Return GameInitializedEvent__uget_level(this)
    Return 0
    Return 0
End Function
Function GameInitializedEvent__m_setResourceLoadingLevel_1__pO%(this%, p_resourceLoadingLevel%)
    Local l_resourceLoadingLevel%
    l_resourceLoadingLevel = p_resourceLoadingLevel
    GameInitializedEvent__uset_resourceLoadingLevel(this, l_resourceLoadingLevel)
    GameInitializedEvent__uset_level(this, jm_getLevel_0(GameInitializedEvent__uget_resourceLoadingLevel(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameInitializedEvent__m_getResourceLoadingLevel_0%(this%)
    Return GameInitializedEvent__uget_resourceLoadingLevel(this)
    Return 0
    Return 0
End Function

