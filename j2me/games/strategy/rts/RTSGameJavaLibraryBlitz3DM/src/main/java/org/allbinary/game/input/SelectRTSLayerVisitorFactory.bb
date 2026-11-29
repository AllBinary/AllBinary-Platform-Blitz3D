; jpackage org.allbinary.game.input
; jclass SelectRTSLayerVisitorFactory extends Object implements SelectRTSLayerVisitorFactoryInterface
Global SelectRTSLayerVisitorFactory__sinit% = 0
Global SelectRTSLayerVisitorFactory__sv_instance% = 0
Function SelectRTSLayerVisitorFactory__sget_instance%()
    SelectRTSLayerVisitorFactory__clinit()
    Return SelectRTSLayerVisitorFactory__sv_instance
    Return 0
End Function
Function SelectRTSLayerVisitorFactory__sset_instance%(v%)
    SelectRTSLayerVisitorFactory__clinit()
    SelectRTSLayerVisitorFactory__sv_instance = v
    Return v
    Return 0
End Function
Function SelectRTSLayerVisitorFactory__clinit%()
    If (SelectRTSLayerVisitorFactory__sinit <> 0) Then
        Return 0
    EndIf
    SelectRTSLayerVisitorFactory__sinit = 1
    Object__clinit()
    SelectRTSLayerVisitorFactory__sv_instance = SelectRTSLayerVisitorFactory__new_0()
    Return 0
    Return 0
End Function
Function SelectRTSLayerVisitorFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function SelectRTSLayerVisitorFactory__s_getInstance_0%()
    SelectRTSLayerVisitorFactory__clinit()
    Return SelectRTSLayerVisitorFactory__sget_instance()
    Return 0
    Return 0
End Function
Function SelectRTSLayerVisitorFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectRTSLayerVisitorFactory__initFields(this)
    Return 0
    Return 0
End Function
Function SelectRTSLayerVisitorFactory__new_0%()
    Local this%
    SelectRTSLayerVisitorFactory__clinit()
    this = jnew(jcid_SelectRTSLayerVisitorFactory, jsize_SelectRTSLayerVisitorFactory)
    SelectRTSLayerVisitorFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SelectRTSLayerVisitorFactory__m_create_1__pO%(this%, p_selectedRTSLayersPlayerGameInput%)
    Local l_selectedRTSLayersPlayerGameInput%
    l_selectedRTSLayersPlayerGameInput = p_selectedRTSLayersPlayerGameInput
    Return SelectRTSLayerVisitor__new_0()
    Return 0
    Return 0
End Function

