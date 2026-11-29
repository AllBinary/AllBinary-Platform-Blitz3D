; jpackage org.allbinary.game.input
; jclass SelectAdvancedRTSLayerVisitorFactory extends Object implements SelectRTSLayerVisitorFactoryInterface
Global SelectAdvancedRTSLayerVisitorFactory__sinit% = 0
Global SelectAdvancedRTSLayerVisitorFactory__sv_instance% = 0
Function SelectAdvancedRTSLayerVisitorFactory__sget_instance%()
    SelectAdvancedRTSLayerVisitorFactory__clinit()
    Return SelectAdvancedRTSLayerVisitorFactory__sv_instance
    Return 0
End Function
Function SelectAdvancedRTSLayerVisitorFactory__sset_instance%(v%)
    SelectAdvancedRTSLayerVisitorFactory__clinit()
    SelectAdvancedRTSLayerVisitorFactory__sv_instance = v
    Return v
    Return 0
End Function
Function SelectAdvancedRTSLayerVisitorFactory__clinit%()
    If (SelectAdvancedRTSLayerVisitorFactory__sinit <> 0) Then
        Return 0
    EndIf
    SelectAdvancedRTSLayerVisitorFactory__sinit = 1
    Object__clinit()
    SelectAdvancedRTSLayerVisitorFactory__sv_instance = SelectAdvancedRTSLayerVisitorFactory__new_0()
    Return 0
    Return 0
End Function
Function SelectAdvancedRTSLayerVisitorFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function SelectAdvancedRTSLayerVisitorFactory__s_getInstance_0%()
    SelectAdvancedRTSLayerVisitorFactory__clinit()
    Return SelectAdvancedRTSLayerVisitorFactory__sget_instance()
    Return 0
    Return 0
End Function
Function SelectAdvancedRTSLayerVisitorFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectAdvancedRTSLayerVisitorFactory__initFields(this)
    Return 0
    Return 0
End Function
Function SelectAdvancedRTSLayerVisitorFactory__new_0%()
    Local this%
    SelectAdvancedRTSLayerVisitorFactory__clinit()
    this = jnew(jcid_SelectAdvancedRTSLayerVisitorFactory, jsize_SelectAdvancedRTSLayerVisitorFactory)
    SelectAdvancedRTSLayerVisitorFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SelectAdvancedRTSLayerVisitorFactory__m_create_1__pO%(this%, p_selectedRTSLayersPlayerGameInput%)
    Local l_selectedRTSLayersPlayerGameInput%
    l_selectedRTSLayersPlayerGameInput = p_selectedRTSLayersPlayerGameInput
    Return SelectAdvancedRTSLayerVisitor__new_1(l_selectedRTSLayersPlayerGameInput)
    Return 0
    Return 0
End Function

