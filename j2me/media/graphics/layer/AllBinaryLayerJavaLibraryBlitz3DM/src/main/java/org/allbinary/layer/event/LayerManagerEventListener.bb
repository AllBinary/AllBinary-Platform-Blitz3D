; jpackage org.allbinary.layer.event
; jclass LayerManagerEventListener extends Object implements LayerManagerEventListenerInterface
Global LayerManagerEventListener__sinit% = 0
Function LayerManagerEventListener__clinit%()
    If (LayerManagerEventListener__sinit <> 0) Then
        Return 0
    EndIf
    LayerManagerEventListener__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function LayerManagerEventListener__initFields%(this%)
    Return 0
    Return 0
End Function
Function LayerManagerEventListener__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LayerManagerEventListener__initFields(this)
    Return 0
End Function
Function LayerManagerEventListener__new_0%()
    Local this%
    LayerManagerEventListener__clinit()
    this = jnew(jcid_LayerManagerEventListener, jsize_LayerManagerEventListener)
    LayerManagerEventListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LayerManagerEventListener__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    Return 0
    Return 0
End Function
Function LayerManagerEventListener__m_onCreateLayerManagerEvent_1__pO%(this%, p_layerManagerEvent%)
    Local l_layerManagerEvent%
    l_layerManagerEvent = p_layerManagerEvent
    Return 0
    Return 0
End Function
Function LayerManagerEventListener__m_onDeleteLayerManagerEvent_1__pO%(this%, p_layerManagerEvent%)
    Local l_layerManagerEvent%
    l_layerManagerEvent = p_layerManagerEvent
    Return 0
    Return 0
End Function

