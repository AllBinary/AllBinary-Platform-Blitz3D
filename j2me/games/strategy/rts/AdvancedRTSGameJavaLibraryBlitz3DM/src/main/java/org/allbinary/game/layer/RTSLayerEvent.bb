; jpackage org.allbinary.game.layer
; jclass RTSLayerEvent extends AllBinaryEventObject
; jfield RTSLayerEvent rtsLayer
Global RTSLayerEvent__sinit% = 0
Function RTSLayerEvent__clinit%()
    If (RTSLayerEvent__sinit <> 0) Then
        Return 0
    EndIf
    RTSLayerEvent__sinit = 1
    AllBinaryEventObject__clinit()
    Return 0
    Return 0
End Function
Function RTSLayerEvent__initFields%(this%)
    RTSLayerEvent__uset_rtsLayer(this, NullPathFindingLayer__sget_NULL_PATH_FINDING_LAYER())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayerEvent__init_1%(this%, p_rtsLayer%)
    Local l_rtsLayer%
    l_rtsLayer = p_rtsLayer
    AllBinaryEventObject__init_1(this, l_rtsLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayerEvent__initFields(this)
    Return 0
    Return 0
End Function
Function RTSLayerEvent__new_1%(p_rtsLayer%)
    Local this%
    RTSLayerEvent__clinit()
    this = jnew(jcid_RTSLayerEvent, jsize_RTSLayerEvent)
    RTSLayerEvent__init_1(this, p_rtsLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RTSLayerEvent__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_2edc97982ba9d5cc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_f80c7a2f0f355ff9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(jm_getRtsLayer_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function RTSLayerEvent__m_getRtsLayer_0%(this%)
    Return RTSLayerEvent__uget_rtsLayer(this)
    Return 0
    Return 0
End Function
Function RTSLayerEvent__m_setRtsLayer_1__pO%(this%, p_rtsLayer%)
    Local l_rtsLayer%
    l_rtsLayer = p_rtsLayer
    RTSLayerEvent__uset_rtsLayer(this, l_rtsLayer)
    Return 0
    Return 0
End Function
; jstr jls_2edc97982ba9d5cc "RTSLayerEvent: ~000A"
; jstr jls_f80c7a2f0f355ff9 "RTSLayer: "

