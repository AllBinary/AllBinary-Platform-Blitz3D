; jpackage org.allbinary.game.input
; jclass ScrollMapPlayerGameInput extends PlayerGameInput
; jfield ScrollMapPlayerGameInput inputProcessorArray border inputList isSingleKeyProcessing geographicMapInterface maxBottom maxRight scrollMapEvent
Global ScrollMapPlayerGameInput__sinit% = 0
Function ScrollMapPlayerGameInput__clinit%()
    If (ScrollMapPlayerGameInput__sinit <> 0) Then
        Return 0
    EndIf
    ScrollMapPlayerGameInput__sinit = 1
    PlayerGameInput__clinit()
    Return 0
    Return 0
End Function
Function ScrollMapPlayerGameInput__initFields%(this%)
    Local jt_0%, jt_1%
    ScrollMapPlayerGameInput__uset_inputProcessorArray(this, jr_newArray(jgetf_MAX(InputFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScrollMapPlayerGameInput__uset_border(this, 150)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = this
    jt_0 = (jm_isFeature_1__hU(Features__s_getInstance_0(), jgetf_SINGLE_KEY_REPEAT_PRESS(InputFeatureFactory__s_getInstance_0())) <> 0)
    If Not jt_0 Then
        jt_0 = (jm_isFeature_1__hU(Features__s_getInstance_0(), jgetf_SINGLE_KEY_PRESS(InputFeatureFactory__s_getInstance_0())) <> 0)
    EndIf
    ScrollMapPlayerGameInput__uset_isSingleKeyProcessing(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScrollMapPlayerGameInput__uset_scrollMapEvent(this, ScrollMapEvent__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ScrollMapPlayerGameInput__init_3%(this%, p_geographicMapInterface%, p_list%, p_playerInputId%)
    Local l_geographicMapInterface%, l_list%, l_playerInputId%
    l_geographicMapInterface = p_geographicMapInterface
    l_list = p_list
    l_playerInputId = p_playerInputId
    PlayerGameInput__init_3(this, l_list, BasicArrayListD__new_0(), l_playerInputId)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScrollMapPlayerGameInput__initFields(this)
    jm_initInputProcessors_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScrollMapPlayerGameInput__uset_geographicMapInterface(this, l_geographicMapInterface)
    ScrollMapPlayerGameInput__uset_inputList(this, l_list)
    jm_init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ScrollMapPlayerGameInput__new_3%(p_geographicMapInterface%, p_list%, p_playerInputId%)
    Local this%
    ScrollMapPlayerGameInput__clinit()
    this = jnew(jcid_ScrollMapPlayerGameInput, jsize_ScrollMapPlayerGameInput)
    ScrollMapPlayerGameInput__init_3(this, p_geographicMapInterface, p_list, p_playerInputId)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ScrollMapPlayerGameInput__m_move_2__pII%(this%, p_dx%, p_dy%)
    Local l_dx%, l_dy%, l_terrainTiledLayer%
    l_dx = p_dx
    l_dy = p_dy
    l_terrainTiledLayer = jm_getAllBinaryTiledLayer_0(ScrollMapPlayerGameInput__uget_geographicMapInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_moveDXY_2__hII(l_terrainTiledLayer, (0 - l_dx), (0 - l_dy))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setDxDy_2__hII(ScrollMapPlayerGameInput__uget_scrollMapEvent(this), (0 - l_dx), (0 - l_dy))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fireEvent_1__hO(ScrollMapEventHandler__s_getInstance_0(), ScrollMapPlayerGameInput__uget_scrollMapEvent(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ScrollMapPlayerGameInput__m_init_0%(this%)
    ScrollMapPlayerGameInput__uset_maxBottom(this, jm_getSpecialHeight_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScrollMapPlayerGameInput__uset_maxRight(this, jm_getSpecialWidth_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ScrollMapPlayerGameInput__m_scrollMiddleX_0%(this%)
    Local l_terrainTiledLayer%, l_displayInfo%, l_diffX%
    l_terrainTiledLayer = jm_getAllBinaryTiledLayer_0(ScrollMapPlayerGameInput__uget_geographicMapInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_displayInfo = DisplayInfoSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_move_2__hII(this, (0 - jm_getXP_0(l_terrainTiledLayer)), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getWidth_0(l_terrainTiledLayer) < jm_getLastWidth_0(l_displayInfo)) Then
        l_diffX = (jishr(((jm_getLastWidth_0(l_displayInfo) - jm_getWidth_0(l_terrainTiledLayer))), 1))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_move_2__hII(this, (0 - l_diffX), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_diffX = (jishr(((jm_getWidth_0(l_terrainTiledLayer) - jm_getLastWidth_0(l_displayInfo))), 1))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_move_2__hII(this, l_diffX, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ScrollMapPlayerGameInput__m_scrollY_1__pI%(this%, p_anchor%)
    Local l_anchor%, l_terrainTiledLayer%, l_displayInfo%, l_diffY%
    l_anchor = p_anchor
    l_terrainTiledLayer = jm_getAllBinaryTiledLayer_0(ScrollMapPlayerGameInput__uget_geographicMapInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_displayInfo = DisplayInfoSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_anchor = Graphics__sget_TOP()) Then
        jm_putF_3__hSOS(ScrollMapPlayerGameInput__uget_logUtil(this), jr_str(jls_a4ffdcf0dc1f31b9), this, jr_str(jls_5a41691dbed51e38))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (l_anchor = Graphics__sget_BOTTOM()) Then
        jm_putF_3__hSOS(ScrollMapPlayerGameInput__uget_logUtil(this), jr_str(jls_2ad9d63b69c4a10a), this, jr_str(jls_5a41691dbed51e38))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_diffY = ((jm_getHeight_0(l_terrainTiledLayer) - jm_getLastHeight_0(l_displayInfo)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_move_2__hII(this, 0, l_diffY)
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (l_anchor = Graphics__sget_VCENTER()) Then
        jm_putF_3__hSOS(ScrollMapPlayerGameInput__uget_logUtil(this), jr_str(jls_4f1f6016fc9f3f23), this, jr_str(jls_5a41691dbed51e38))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_diffY = jidiv(((jm_getHeight_0(l_terrainTiledLayer) - jm_getLastHeight_0(l_displayInfo))), 2)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_move_2__hII(this, 0, l_diffY)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jthrow(Exception__new_1(jr_str(jls_2624d1125f35c296)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ScrollMapPlayerGameInput__m_up_0%(this%)
    Local l_y%
    l_y = (jm_getYP_0(jm_getAllBinaryTiledLayer_0(ScrollMapPlayerGameInput__uget_geographicMapInterface(this))) - 10)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_keepOnMapMinY_1__hI(this, l_y) <> 0) Then
        jm_move_2__hII(this, 0, ($FFFFFFF6))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ScrollMapPlayerGameInput__m_down_0%(this%)
    Local l_y%
    l_y = ((0 - jm_getYP_0(jm_getAllBinaryTiledLayer_0(ScrollMapPlayerGameInput__uget_geographicMapInterface(this)))) + 10)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_keepOnMapMaxY_1__hI(this, l_y) <> 0) Then
        jm_move_2__hII(this, 0, 10)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ScrollMapPlayerGameInput__m_right_0%(this%)
    Local l_x%
    l_x = (jm_getYP_0(jm_getAllBinaryTiledLayer_0(ScrollMapPlayerGameInput__uget_geographicMapInterface(this))) + 10)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_keepOnMapMinX_1__hI(this, l_x) <> 0) Then
        jm_move_2__hII(this, 10, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ScrollMapPlayerGameInput__m_left_0%(this%)
    Local l_x%
    l_x = ((0 - jm_getYP_0(jm_getAllBinaryTiledLayer_0(ScrollMapPlayerGameInput__uget_geographicMapInterface(this)))) - 10)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_keepOnMapMaxX_1__hI(this, l_x) <> 0) Then
        jm_move_2__hII(this, ($FFFFFFF6), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ScrollMapPlayerGameInput__m_initInputProcessors_0%(this%)
    jr_aset(ScrollMapPlayerGameInput__uget_inputProcessorArray(this), Canvas__sget_UP(), ScrollMapUpGameInputProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(ScrollMapPlayerGameInput__uget_inputProcessorArray(this), Canvas__sget_DOWN(), ScrollMapDownGameInputProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(ScrollMapPlayerGameInput__uget_inputProcessorArray(this), Canvas__sget_KEY_NUM9(), ScrollMapRightGameInputProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(ScrollMapPlayerGameInput__uget_inputProcessorArray(this), Canvas__sget_KEY_NUM7(), ScrollMapLeftGameInputProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputProcessorUtil__s_init_1__hA(ScrollMapPlayerGameInput__uget_inputProcessorArray(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ScrollMapPlayerGameInput__m_processInputKey_1__pI%(this%, p_key%)
    Local l_key%
    l_key = p_key
    jm_processEvent_2__hUU(jr_aget(ScrollMapPlayerGameInput__uget_inputProcessorArray(this), l_key), AllBinaryGameLayerManager__s_getNullInstance_0(), GameKeyEvent__sget_NONE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ScrollMapPlayerGameInput__m_processInput_1__pO%(this%, p_layerManager%)
    Local l_layerManager%, l_size%, l_key%, l_index%, jfirst_N81940%, l_gameKeyEvent%, jt_0%
    Local l_e%
    l_layerManager = p_layerManager
    Repeat
        l_size = jm_size_0(ScrollMapPlayerGameInput__uget_inputList(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_key = 0
        l_index = 0
        jfirst_N81940 = 1
        Repeat
            If (Not jfirst_N81940) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N81940 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_gameKeyEvent = jm_get_1__hI(ScrollMapPlayerGameInput__uget_inputList(this), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_key = jm_getKey_0(l_gameKeyEvent)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_processInputKey_1__hI(this, l_key)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        If (ScrollMapPlayerGameInput__uget_isSingleKeyProcessing(this) <> 0) Then
            jm_clear_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_update_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(ScrollMapPlayerGameInput__uget_logUtil(this), jgetf_EXCEPTION(ScrollMapPlayerGameInput__uget_commonStrings(this)), this, jgetf_PROCESS_INPUT(ScrollMapPlayerGameInput__uget_gameInputStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ScrollMapPlayerGameInput__m_getSpecialHeight_0%(this%)
    Local l_terrainTiledLayer%, l_displayInfo%
    l_terrainTiledLayer = jm_getAllBinaryTiledLayer_0(ScrollMapPlayerGameInput__uget_geographicMapInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_displayInfo = DisplayInfoSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getHeight_0(l_terrainTiledLayer) > jm_getLastHeight_0(l_displayInfo)) Then
        Return (jm_getHeight_0(l_terrainTiledLayer) - jm_getLastHeight_0(l_displayInfo))
    Else
        Return ((jm_getLastHeight_0(l_displayInfo) - jm_getHeight_0(l_terrainTiledLayer)) + jm_getCellHeight_0(l_terrainTiledLayer))
    EndIf
    Return 0
    Return 0
End Function
Function ScrollMapPlayerGameInput__m_getSpecialWidth_0%(this%)
    Local l_terrainTiledLayer%, l_displayInfo%
    l_terrainTiledLayer = jm_getAllBinaryTiledLayer_0(ScrollMapPlayerGameInput__uget_geographicMapInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_displayInfo = DisplayInfoSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getWidth_0(l_terrainTiledLayer) > jm_getLastWidth_0(l_displayInfo)) Then
        Return (jm_getWidth_0(l_terrainTiledLayer) - jm_getLastWidth_0(l_displayInfo))
    Else
        Return ((jm_getLastWidth_0(l_displayInfo) - jm_getWidth_0(l_terrainTiledLayer)) + jm_getCellWidth_0(l_terrainTiledLayer))
    EndIf
    Return 0
    Return 0
End Function
Function ScrollMapPlayerGameInput__m_keepOnMapMaxY_1__pI%(this%, p_newY%)
    Local l_newY%, l_y%
    l_newY = p_newY
    l_y = jm_getYP_0(jm_getAllBinaryTiledLayer_0(ScrollMapPlayerGameInput__uget_geographicMapInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_y > (ScrollMapPlayerGameInput__uget_maxBottom(this) + ScrollMapPlayerGameInput__uget_border(this))) Then
        Return 0
    Else
        Return 1
    EndIf
    Return 0
    Return 0
End Function
Function ScrollMapPlayerGameInput__m_keepOnMapMinY_1__pI%(this%, p_newY%)
    Local l_newY%, l_y%
    l_newY = p_newY
    l_y = jm_getYP_0(jm_getAllBinaryTiledLayer_0(ScrollMapPlayerGameInput__uget_geographicMapInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_y < (0 - ScrollMapPlayerGameInput__uget_border(this))) Then
        Return 0
    Else
        Return 1
    EndIf
    Return 0
    Return 0
End Function
Function ScrollMapPlayerGameInput__m_keepOnMapMaxX_1__pI%(this%, p_newX%)
    Local l_newX%, l_x%
    l_newX = p_newX
    l_x = jm_getXP_0(jm_getAllBinaryTiledLayer_0(ScrollMapPlayerGameInput__uget_geographicMapInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_x < ((0 - ScrollMapPlayerGameInput__uget_maxRight(this)) - ScrollMapPlayerGameInput__uget_border(this))) Then
        Return 0
    Else
        Return 1
    EndIf
    Return 0
    Return 0
End Function
Function ScrollMapPlayerGameInput__m_keepOnMapMinX_1__pI%(this%, p_newX%)
    Local l_newX%, l_x%
    l_newX = p_newX
    l_x = jm_getXP_0(jm_getAllBinaryTiledLayer_0(ScrollMapPlayerGameInput__uget_geographicMapInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_x > ScrollMapPlayerGameInput__uget_border(this)) Then
        Return 0
    Else
        Return 1
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_2624d1125f35c296 "No Such Anchor Supported"
; jstr jls_2ad9d63b69c4a10a "Bottom"
; jstr jls_4f1f6016fc9f3f23 "Center"
; jstr jls_5a41691dbed51e38 "scrollY"
; jstr jls_a4ffdcf0dc1f31b9 "Top"

