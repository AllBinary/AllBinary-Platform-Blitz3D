; jpackage org.allbinary.input.automation.actions.script.condition
; jclass ColorAtActionScriptCondition extends BasicProfileActionScriptCondition implements ColorAtActionScriptConditionInterface
; jfield ColorAtActionScriptCondition logUtil colorAtActionScriptConditionJPanel point colorRangeInterface
Global ColorAtActionScriptCondition__sinit% = 0
Global ColorAtActionScriptCondition__sv_NAME% = 0
Function ColorAtActionScriptCondition__sget_NAME%()
    ColorAtActionScriptCondition__clinit()
    Return ColorAtActionScriptCondition__sv_NAME
    Return 0
End Function
Function ColorAtActionScriptCondition__sset_NAME%(v%)
    ColorAtActionScriptCondition__clinit()
    ColorAtActionScriptCondition__sv_NAME = v
    Return v
    Return 0
End Function
Function ColorAtActionScriptCondition__clinit%()
    If (ColorAtActionScriptCondition__sinit <> 0) Then
        Return 0
    EndIf
    ColorAtActionScriptCondition__sinit = 1
    BasicProfileActionScriptCondition__clinit()
    ColorAtActionScriptCondition__sv_NAME = jr_str(jls_bb4914d7b0de05a5)
    Return 0
    Return 0
End Function
Function ColorAtActionScriptCondition__initFields%(this%)
    ColorAtActionScriptCondition__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorAtActionScriptCondition__uset_colorRangeInterface(this, ColorRange__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ColorAtActionScriptCondition__init_1%(this%, p_node%)
    Local l_node%, l_actionNode%, l_nodeList%, l_index%, jfirst_N72220%, l_childNode%, l_locationX%
    Local l_locationY%, l_string%
    l_node = p_node
    BasicProfileActionScriptCondition__init_2(this, ColorAtActionScriptCondition__sget_NAME(), l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorAtActionScriptCondition__initFields(this)
    ColorAtActionScriptCondition__uset_point(this, Point__new_2(0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_actionNode = DomSearchHelper__s_getNode_2__hSU(ColorAtActionScriptConditionData__sget_NAME(), jm_getChildNodes_0(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_actionNode <> 0) Then
        l_nodeList = jm_getChildNodes_0(l_actionNode)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = 0
        jfirst_N72220 = 1
        Repeat
            If (Not jfirst_N72220) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N72220 = 0
            If (Not (l_index < jm_getLength_0(l_nodeList))) Then
                Exit
            EndIf
            l_childNode = jm_item_1__hI(l_nodeList, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_compareTo_1__hS(jm_getNodeName_0(l_childNode), ColorAtActionScriptConditionData__sget_LOCATION_X()) = 0) Then
                l_locationX = DomNodeHelper__s_getTextNodeValue_1__hO(l_childNode)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jsetf_x(ColorAtActionScriptCondition__uget_point(this), Integer__s_valueOfString_1(l_locationX))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getNodeName_0(l_childNode), ColorAtActionScriptConditionData__sget_LOCATION_Y()) = 0) Then
                l_locationY = DomNodeHelper__s_getTextNodeValue_1__hO(l_childNode)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jsetf_y(ColorAtActionScriptCondition__uget_point(this), Integer__s_valueOfString_1(l_locationY))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getNodeName_0(l_childNode), ColorAtActionScriptConditionData__sget_MIN_RED()) = 0) Then
                l_string = DomNodeHelper__s_getTextNodeValue_1__hO(l_childNode)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setMinRed_1__hU(jm_getColorRangeInterface_0(this), Integer__s_valueOfString_1(l_string))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getNodeName_0(l_childNode), ColorAtActionScriptConditionData__sget_MAX_RED()) = 0) Then
                l_string = DomNodeHelper__s_getTextNodeValue_1__hO(l_childNode)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setMaxRed_1__hU(jm_getColorRangeInterface_0(this), Integer__s_valueOfString_1(l_string))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getNodeName_0(l_childNode), ColorAtActionScriptConditionData__sget_MIN_GREEN()) = 0) Then
                l_string = DomNodeHelper__s_getTextNodeValue_1__hO(l_childNode)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setMinGreen_1__hU(jm_getColorRangeInterface_0(this), Integer__s_valueOfString_1(l_string))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getNodeName_0(l_childNode), ColorAtActionScriptConditionData__sget_MAX_GREEN()) = 0) Then
                l_string = DomNodeHelper__s_getTextNodeValue_1__hO(l_childNode)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setMaxGreen_1__hU(jm_getColorRangeInterface_0(this), Integer__s_valueOfString_1(l_string))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getNodeName_0(l_childNode), ColorAtActionScriptConditionData__sget_MIN_BLUE()) = 0) Then
                l_string = DomNodeHelper__s_getTextNodeValue_1__hO(l_childNode)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setMinBlue_1__hU(jm_getColorRangeInterface_0(this), Integer__s_valueOfString_1(l_string))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getNodeName_0(l_childNode), ColorAtActionScriptConditionData__sget_MAX_BLUE()) = 0) Then
                l_string = DomNodeHelper__s_getTextNodeValue_1__hO(l_childNode)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setMaxBlue_1__hU(jm_getColorRangeInterface_0(this), Integer__s_valueOfString_1(l_string))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jthrow(Exception__new_1(jr_str(jls_1a25af230be4cb03)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ColorAtActionScriptCondition__new_1%(p_node%)
    Local this%
    ColorAtActionScriptCondition__clinit()
    this = jnew(jcid_ColorAtActionScriptCondition, jsize_ColorAtActionScriptCondition)
    ColorAtActionScriptCondition__init_1(this, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ColorAtActionScriptCondition__init_0%(this%)
    BasicProfileActionScriptCondition__init_1(this, ColorAtActionScriptCondition__sget_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorAtActionScriptCondition__initFields(this)
    ColorAtActionScriptCondition__uset_point(this, Point__new_2(0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ColorAtActionScriptCondition__new_0%()
    Local this%
    ColorAtActionScriptCondition__clinit()
    this = jnew(jcid_ColorAtActionScriptCondition, jsize_ColorAtActionScriptCondition)
    ColorAtActionScriptCondition__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ColorAtActionScriptCondition__m_init_0%(this%)
    ColorAtActionScriptCondition__uset_colorAtActionScriptConditionJPanel(this, ColorAtActionScriptConditionJPanel__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ColorAtActionScriptCondition__m_getPoint_0%(this%)
    Return ColorAtActionScriptCondition__uget_point(this)
    Return 0
    Return 0
End Function
Function ColorAtActionScriptCondition__m_setPoint_1__pO%(this%, p_point%)
    Local l_point%
    l_point = p_point
    ColorAtActionScriptCondition__uset_point(this, l_point)
    Return 0
    Return 0
End Function
Function ColorAtActionScriptCondition__m_showDialog_0%(this%)
    jm_setVisible_1__hZ(jm_getColorAtActionJDialog_0(ColorAtActionScriptCondition__uget_colorAtActionScriptConditionJPanel(this)), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ColorAtActionScriptCondition__m_toHashMap_0%(this%)
    Local l_hashMap%
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, ColorAtActionScriptConditionData__sget_LOCATION_X(), jr_strOfLong(jgetf_x(jm_getPoint_0(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, ColorAtActionScriptConditionData__sget_LOCATION_Y(), jr_strOfLong(jgetf_y(jm_getPoint_0(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, ColorAtActionScriptConditionData__sget_MIN_RED(), jr_strOfLong(jm_getMinRed_0(jm_getColorRangeInterface_0(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, ColorAtActionScriptConditionData__sget_MAX_RED(), jr_strOfLong(jm_getMaxRed_0(jm_getColorRangeInterface_0(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, ColorAtActionScriptConditionData__sget_MIN_GREEN(), jr_strOfLong(jm_getMinGreen_0(jm_getColorRangeInterface_0(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, ColorAtActionScriptConditionData__sget_MAX_GREEN(), jr_strOfLong(jm_getMaxGreen_0(jm_getColorRangeInterface_0(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, ColorAtActionScriptConditionData__sget_MIN_BLUE(), jr_strOfLong(jm_getMinBlue_0(jm_getColorRangeInterface_0(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, ColorAtActionScriptConditionData__sget_MAX_BLUE(), jr_strOfLong(jm_getMaxBlue_0(jm_getColorRangeInterface_0(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(ColorAtActionScriptCondition__uget_logUtil(this), jr_concat(jr_str(jls_7c65aed59cbd4d22), jm_toString_0(l_hashMap)), this, jr_str(jls_dbbcf098f17cc70c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function ColorAtActionScriptCondition__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%
    l_document = p_document
    l_node = BasicProfileActionScriptCondition__m_toXmlNode_1__hO(this, l_document)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hU(l_node, ModDomHelper__s_createNodeWithValueNodes_3__hOSO(l_document, ColorAtActionScriptConditionData__sget_NAME(), jm_toHashMap_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function
Function ColorAtActionScriptCondition__m_shouldProcess_1__pL%(this%, p_frame%)
    Local l_frame%, l_capturedBufferedImageCacheable%, l_bufferedImage%, l_automaticCacheInterface%
    Local l_colorInteger%, l_colorCacheable%, l_color%
    l_frame = p_frame
    l_capturedBufferedImageCacheable = jm_get_1__hU((CapturedBufferedImagesCacheSingleton__s_getInstance_0()), Long__s_valueOf_1__hL(l_frame))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_bufferedImage = jm_getBufferedImage_0(l_capturedBufferedImageCacheable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_automaticCacheInterface = ColorCacheFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_colorInteger = Integer__s_valueOf_1__hU(jm_getRGB_2__hII(l_bufferedImage, jgetf_x(jm_getPoint_0(this)), jgetf_y(jm_getPoint_0(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_colorCacheable = jm_get_1__hO(l_automaticCacheInterface, l_colorInteger)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_color = jm_getColor_0(l_colorCacheable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isInRange_1__hO(ColorAtActionScriptCondition__uget_colorRangeInterface(this), l_color) <> 0) Then
        Return BasicProfileActionScriptCondition__m_shouldProcess_1__hL(this, l_frame)
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function ColorAtActionScriptCondition__m_log_0%(this%)
    Local l_message%
    l_message = jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_94f528d19e73e803)), jm_toString_0(jm_getPoint_0(this))), jgetf_NEW_LINE(CommonSeps__s_getInstance_0())), jm_toString_0(jm_getColorRangeInterface_0(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(ColorAtActionScriptCondition__uget_logUtil(this), l_message, this, jr_str(jls_dc1d71bbb5c4d2a5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ColorAtActionScriptCondition__m_getColorRangeInterface_0%(this%)
    Return ColorAtActionScriptCondition__uget_colorRangeInterface(this)
    Return 0
    Return 0
End Function
Function ColorAtActionScriptCondition__m_setColorRangeInterface_1__pO%(this%, p_colorRangeInterface%)
    Local l_colorRangeInterface%
    l_colorRangeInterface = p_colorRangeInterface
    ColorAtActionScriptCondition__uset_colorRangeInterface(this, l_colorRangeInterface)
    Return 0
    Return 0
End Function
; jstr jls_1a25af230be4cb03 "Color At Action Script Condition Node Null"
; jstr jls_7c65aed59cbd4d22 "HashMap: "
; jstr jls_94f528d19e73e803 "getPoint(): "
; jstr jls_bb4914d7b0de05a5 "If Color At"
; jstr jls_dbbcf098f17cc70c "toHashMap()"
; jstr jls_dc1d71bbb5c4d2a5 "log"

