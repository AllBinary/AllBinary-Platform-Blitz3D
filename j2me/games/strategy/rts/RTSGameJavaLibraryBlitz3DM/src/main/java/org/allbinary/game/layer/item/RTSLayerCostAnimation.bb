; jpackage org.allbinary.game.layer.item
; jclass RTSLayerCostAnimation extends Animation implements TechEventListenerInterface UpdateMyFontInterface
; jfield RTSLayerCostAnimation logUtil primitiveLongUtil DOLLAR image layerInterfaceFactoryInterface myFontProcessor costString len adjustedCostX fontHeight
Global RTSLayerCostAnimation__sinit% = 0
Function RTSLayerCostAnimation__clinit%()
    If (RTSLayerCostAnimation__sinit <> 0) Then
        Return 0
    EndIf
    RTSLayerCostAnimation__sinit = 1
    Animation__clinit()
    Return 0
    Return 0
End Function
Function RTSLayerCostAnimation__initFields%(this%)
    RTSLayerCostAnimation__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayerCostAnimation__uset_primitiveLongUtil(this, PrimitiveLongUtil__s_createPowerOfTen_1__hI(10000))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayerCostAnimation__uset_DOLLAR(this, jr_str(jls_c3e97dd6e97fb512))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayerCostAnimation__uset_myFontProcessor(this, UpdateMyFontProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayerCostAnimation__uset_costString(this, jgetf_NULL_CHAR_ARRAY(NullUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayerCostAnimation__uset_fontHeight(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayerCostAnimation__init_2%(this%, p_image%, p_layerInterfaceFactoryInterface%)
    Local l_image%, l_layerInterfaceFactoryInterface%
    l_image = p_image
    l_layerInterfaceFactoryInterface = p_layerInterfaceFactoryInterface
    Animation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayerCostAnimation__initFields(this)
    RTSLayerCostAnimation__uset_image(this, l_image)
    RTSLayerCostAnimation__uset_layerInterfaceFactoryInterface(this, l_layerInterfaceFactoryInterface)
    jm_update_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayerCostAnimation__new_2%(p_image%, p_layerInterfaceFactoryInterface%)
    Local this%
    RTSLayerCostAnimation__clinit()
    this = jnew(jcid_RTSLayerCostAnimation, jsize_RTSLayerCostAnimation)
    RTSLayerCostAnimation__init_2(this, p_image, p_layerInterfaceFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RTSLayerCostAnimation__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_font%
    l_graphics = p_graphics
    l_font = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayerCostAnimation__uset_fontHeight(this, jm_getHeight_0(l_font))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayerCostAnimation__uset_adjustedCostX(this, jm_stringWidth_1__hS(l_font, RTSLayerCostAnimation__uget_DOLLAR(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayerCostAnimation__uset_myFontProcessor(this, MyFontProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayerCostAnimation__m_onEvent_1__pO%(this%, p_event%)
    Local l_event%
    l_event = p_event
    ForcedLogUtil__s_log_2__hSO(jgetf_PERFORMANCE_MESSAGE(EventStrings__s_getInstance_0()), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayerCostAnimation__m_onTechEvent_1__pO%(this%, p_event%)
    Local l_event%, jt_0%, l_e%, l_commonStrings%
    l_event = p_event
    Repeat
        jm_update_0(this)
        If (jexc <> 0) Then
            Exit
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
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(RTSLayerCostAnimation__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_63a6bff5d5c30af5), l_e)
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
Function RTSLayerCostAnimation__m_update_0%(this%)
    RTSLayerCostAnimation__uset_len(this, 0)
    RTSLayerCostAnimation__uset_costString(this, jm_getCharArray_1__hI(RTSLayerCostAnimation__uget_primitiveLongUtil(this), jm_getCost_0(RTSLayerCostAnimation__uget_layerInterfaceFactoryInterface(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayerCostAnimation__uset_len(this, jm_getCurrentTotalDigits_0(RTSLayerCostAnimation__uget_primitiveLongUtil(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayerCostAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%, l_adjustedCostY%, l_xa%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    jm_process_1__hO__xGraphics(RTSLayerCostAnimation__uget_myFontProcessor(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Animation__m_paintXY_3__hOII__xGraphics_int_int(this, l_graphics, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_adjustedCostY = (jm_getHeight_0(RTSLayerCostAnimation__uget_image(this)) - RTSLayerCostAnimation__uget_fontHeight(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_xa = (l_x + 2)
    jm_drawString_4__hSIII(l_graphics, RTSLayerCostAnimation__uget_DOLLAR(this), l_xa, (l_y + l_adjustedCostY), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawChars_6__hAIIIII(l_graphics, RTSLayerCostAnimation__uget_costString(this), 0, RTSLayerCostAnimation__uget_len(this), (l_x + RTSLayerCostAnimation__uget_adjustedCostX(this)), (l_y + l_adjustedCostY), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_63a6bff5d5c30af5 "onTechEvent"
; jstr jls_c3e97dd6e97fb512 "$"

