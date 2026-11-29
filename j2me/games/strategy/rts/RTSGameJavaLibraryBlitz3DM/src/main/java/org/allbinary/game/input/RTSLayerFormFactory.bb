; jpackage org.allbinary.game.input
; jclass RTSLayerFormFactory extends Object implements RTSLayerFormFactoryInterface
Global RTSLayerFormFactory__sinit% = 0
Function RTSLayerFormFactory__clinit%()
    If (RTSLayerFormFactory__sinit <> 0) Then
        Return 0
    EndIf
    RTSLayerFormFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function RTSLayerFormFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function RTSLayerFormFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return RTSLayerFormFactory__initFields(this)
    Return 0
End Function
Function RTSLayerFormFactory__new_0%()
    Local this%
    RTSLayerFormFactory__clinit()
    this = jnew(jcid_RTSLayerFormFactory, jsize_RTSLayerFormFactory)
    RTSLayerFormFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RTSLayerFormFactory__m_getInstance_1__pO%(this%, p_rtsLayer%)
    Local l_rtsLayer%
    l_rtsLayer = p_rtsLayer
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

