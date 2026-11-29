; jpackage org.allbinary.game.layer
; jclass AllBinaryGameLayerManager extends AllBinaryLayerManager
; jfield AllBinaryGameLayerManager backgroundBasicColor foregroundBasicColor gameInfo playerGameInputCompositeInterface
Global AllBinaryGameLayerManager__sinit% = 0
Global AllBinaryGameLayerManager__sv_NULL_ALLBINARY_LAYER_MANAGER% = 0
Function AllBinaryGameLayerManager__sget_NULL_ALLBINARY_LAYER_MANAGER%()
    AllBinaryGameLayerManager__clinit()
    Return AllBinaryGameLayerManager__sv_NULL_ALLBINARY_LAYER_MANAGER
    Return 0
End Function
Function AllBinaryGameLayerManager__sset_NULL_ALLBINARY_LAYER_MANAGER%(v%)
    AllBinaryGameLayerManager__clinit()
    AllBinaryGameLayerManager__sv_NULL_ALLBINARY_LAYER_MANAGER = v
    Return v
    Return 0
End Function
Global AllBinaryGameLayerManager__sv_ID% = 0
Function AllBinaryGameLayerManager__sget_ID%()
    AllBinaryGameLayerManager__clinit()
    Return AllBinaryGameLayerManager__sv_ID
    Return 0
End Function
Function AllBinaryGameLayerManager__sset_ID%(v%)
    AllBinaryGameLayerManager__clinit()
    AllBinaryGameLayerManager__sv_ID = v
    Return v
    Return 0
End Function
Function AllBinaryGameLayerManager__clinit%()
    If (AllBinaryGameLayerManager__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryGameLayerManager__sinit = 1
    AllBinaryLayerManager__clinit()
    AllBinaryGameLayerManager__sv_NULL_ALLBINARY_LAYER_MANAGER = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    AllBinaryGameLayerManager__sv_ID = jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), 22)
    Return 0
    Return 0
End Function
Function AllBinaryGameLayerManager__initFields%(this%)
    AllBinaryGameLayerManager__uset_playerGameInputCompositeInterface(this, NullPlayerGameInputComposite__sget_NULL_PLAYER_GAME_INPUT_COMPOSITE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameLayerManager__s_getNullInstance_0%()
    AllBinaryGameLayerManager__clinit()
    If (AllBinaryGameLayerManager__sget_NULL_ALLBINARY_LAYER_MANAGER() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        AllBinaryGameLayerManager__sset_NULL_ALLBINARY_LAYER_MANAGER(AllBinaryGameLayerManager__new_3(jgetf_BLACK(BasicColorFactory__s_getInstance_0()), jgetf_WHITE(BasicColorFactory__s_getInstance_0()), GameInfo__sget_NONE()))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return AllBinaryGameLayerManager__sget_NULL_ALLBINARY_LAYER_MANAGER()
    Return 0
    Return 0
End Function
Function AllBinaryGameLayerManager__init_3%(this%, p_backgroundBasicColor%, p_foregroundBasicColor%, p_gameInfo%)
    Local l_backgroundBasicColor%, l_foregroundBasicColor%, l_gameInfo%, l_itemColorFactory%
    l_backgroundBasicColor = p_backgroundBasicColor
    l_foregroundBasicColor = p_foregroundBasicColor
    l_gameInfo = p_gameInfo
    AllBinaryLayerManager__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameLayerManager__initFields(this)
    AllBinaryGameLayerManager__uset_backgroundBasicColor(this, l_backgroundBasicColor)
    AllBinaryGameLayerManager__uset_foregroundBasicColor(this, l_foregroundBasicColor)
    l_itemColorFactory = ItemColorFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jsetf_INVERT_PAINT(l_itemColorFactory, jm_intValue_0(AllBinaryGameLayerManager__uget_backgroundBasicColor(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jsetf_PAINT(l_itemColorFactory, jm_intValue_0(AllBinaryGameLayerManager__uget_foregroundBasicColor(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameLayerManager__uset_gameInfo(this, l_gameInfo)
    Return 0
    Return 0
End Function
Function AllBinaryGameLayerManager__new_3%(p_backgroundBasicColor%, p_foregroundBasicColor%, p_gameInfo%)
    Local this%
    AllBinaryGameLayerManager__clinit()
    this = jnew(jcid_AllBinaryGameLayerManager, jsize_AllBinaryGameLayerManager)
    AllBinaryGameLayerManager__init_3(this, p_backgroundBasicColor, p_foregroundBasicColor, p_gameInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinaryGameLayerManager__m_getLayerManager_0%(this%)
    Return this
    Return 0
    Return 0
End Function
Function AllBinaryGameLayerManager__m_init_0%(this%)
    Return 0
    Return 0
End Function
Function AllBinaryGameLayerManager__m_getBackgroundBasicColor_0%(this%)
    Return AllBinaryGameLayerManager__uget_backgroundBasicColor(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameLayerManager__m_setBackgroundBasicColor_1__pO%(this%, p_backgroundBasicColor%)
    Local l_backgroundBasicColor%
    l_backgroundBasicColor = p_backgroundBasicColor
    AllBinaryGameLayerManager__uset_backgroundBasicColor(this, l_backgroundBasicColor)
    jsetf_INVERT_PAINT(ItemColorFactory__s_getInstance_0(), jm_intValue_0(AllBinaryGameLayerManager__uget_backgroundBasicColor(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameLayerManager__m_getForegroundBasicColor_0%(this%)
    Return AllBinaryGameLayerManager__uget_foregroundBasicColor(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameLayerManager__m_setForegroundBasicColor_1__pO%(this%, p_foregroundBasicColor%)
    Local l_foregroundBasicColor%
    l_foregroundBasicColor = p_foregroundBasicColor
    AllBinaryGameLayerManager__uset_foregroundBasicColor(this, l_foregroundBasicColor)
    jsetf_PAINT(ItemColorFactory__s_getInstance_0(), jm_intValue_0(AllBinaryGameLayerManager__uget_foregroundBasicColor(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameLayerManager__m_getGameInfo_0%(this%)
    Return AllBinaryGameLayerManager__uget_gameInfo(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameLayerManager__m_setGameInfo_1__pO%(this%, p_gameInfo%)
    Local l_gameInfo%
    l_gameInfo = p_gameInfo
    AllBinaryGameLayerManager__uset_gameInfo(this, l_gameInfo)
    Return 0
    Return 0
End Function
Function AllBinaryGameLayerManager__m_setLayerProcessorList_1__pO%(this%, p_list%)
    Local l_list%, l_layerProcessorInterfaceArray%, l_size%, l_index%, jfirst_N71323%
    l_list = p_list
    l_layerProcessorInterfaceArray = jr_newArray(jm_size_0(l_list))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_layerProcessorInterfaceArray)
    l_index = 0
    jfirst_N71323 = 1
    Repeat
        If (Not jfirst_N71323) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71323 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jr_aset(l_layerProcessorInterfaceArray, l_index, jr_aget(jgetf_objectArray(l_list), l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayerProcessorArray_1__hA(this, l_layerProcessorInterfaceArray)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameLayerManager__m_setPlayerGameInputCompositeInterface_1__pO%(this%, p_playerGameInputCompositeInterface%)
    Local l_playerGameInputCompositeInterface%
    l_playerGameInputCompositeInterface = p_playerGameInputCompositeInterface
    AllBinaryGameLayerManager__uset_playerGameInputCompositeInterface(this, l_playerGameInputCompositeInterface)
    Return 0
    Return 0
End Function
Function AllBinaryGameLayerManager__m_getPlayerGameInputCompositeInterface_0%(this%)
    Return AllBinaryGameLayerManager__uget_playerGameInputCompositeInterface(this)
    Return 0
    Return 0
End Function

